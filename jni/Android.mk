LOCAL_PATH := $(call my-dir)

include $(CLEAR_VARS)
LOCAL_MODULE := memreader
LOCAL_SRC_FILES := memreader.cpp
include $(BUILD_SHARED_LIBRARY)