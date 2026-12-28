#include <jni.h>
#include <sys/ptrace.h>
#include <sys/wait.h>
#include <unistd.h>

static pid_t g_pid = -1;

extern "C" JNIEXPORT jint JNICALL
Java_com_aungxc_MemoryReader_attach(JNIEnv* env, jobject thiz, jint pid) {
    g_pid = pid;
    if (ptrace(PTRACE_ATTACH, pid, NULL, NULL) != 0) return -1;
    waitpid(pid, NULL, 0);
    return 0;
}

extern "C" JNIEXPORT jbyteArray JNICALL
Java_com_aungxc_MemoryReader_read(JNIEnv* env, jobject thiz, jlong addr, jint size) {
    jbyteArray result = env->NewByteArray(size);
    if (g_pid <= 0) return result;

    jbyte* buf = new jbyte[size];
    for (int i = 0; i < size; i += sizeof(long)) {
        long word = ptrace(PTRACE_PEEKDATA, g_pid, (void*)(addr + i), NULL);
        int chunk = (size - i < (int)sizeof(long)) ? (size - i) : (int)sizeof(long);
        for (int j = 0; j < chunk; j++) {
            buf[i + j] = (jbyte)((word >> (8 * j)) & 0xff);
        }
    }
    env->SetByteArrayRegion(result, 0, size, buf);
    delete[] buf;
    return result;
}

extern "C" JNIEXPORT void JNICALL
Java_com_aungxc_MemoryReader_write(JNIEnv* env, jobject thiz, jlong addr, jbyteArray data) {
    if (g_pid <= 0) return;
    jsize size = env->GetArrayLength(data);
    jbyte* buf = env->GetByteArrayElements(data, NULL);

    for (int i = 0; i < size; i += sizeof(long)) {
        long orig = ptrace(PTRACE_PEEKDATA, g_pid, (void*)(addr + i), NULL);
        long modified = orig;
        int chunk = (size - i < (int)sizeof(long)) ? (size - i) : (int)sizeof(long);
        for (int j = 0; j < chunk; j++) {
            modified &= ~(0xffL << (8 * j));
            modified |= ((long)(buf[i + j] & 0xff) << (8 * j));
        }
        ptrace(PTRACE_POKEDATA, g_pid, (void*)(addr + i), (void*)modified);
    }
    env->ReleaseByteArrayElements(data, buf, 0);
}

extern "C" JNIEXPORT void JNICALL
Java_com_aungxc_MemoryReader_detach(JNIEnv* env, jobject thiz) {
    if (g_pid > 0) {
        ptrace(PTRACE_DETACH, g_pid, NULL, NULL);
        g_pid = -1;
    }
}