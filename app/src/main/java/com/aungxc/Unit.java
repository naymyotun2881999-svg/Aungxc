package com.aungxc;

public class Unit {
    public long base;
    public float x, y, z;
    public float hp, maxHp;
    public int team;
    public boolean visible;

    public Unit(long base, float x, float y, float z, float hp, float maxHp, int team) {
        this.base = base;
        this.x = x;
        this.y = y;
        this.z = z;
        this.hp = hp;
        this.maxHp = maxHp;
        this.team = team;
        this.visible = hp > 0;
    }
}