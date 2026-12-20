package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.so, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5185so {
    public float OooO00o;
    public float OooO0O0;

    public C5185so() {
        this(1.0f, 1.0f);
    }

    public boolean OooO00o(float f, float f2) {
        return this.OooO00o == f && this.OooO0O0 == f2;
    }

    public float OooO0O0() {
        return this.OooO00o;
    }

    public float OooO0OO() {
        return this.OooO0O0;
    }

    public void OooO0Oo(float f, float f2) {
        this.OooO00o = f;
        this.OooO0O0 = f2;
    }

    public String toString() {
        return OooO0O0() + "x" + OooO0OO();
    }

    public C5185so(float f, float f2) {
        this.OooO00o = f;
        this.OooO0O0 = f2;
    }
}
