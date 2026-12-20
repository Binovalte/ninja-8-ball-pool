package com.ninja.engine;

/* JADX INFO: loaded from: classes.dex */
public class L5 {
    public float OooO00o;
    public int OooO0O0;

    public void OooO00o(float f) {
        float f2 = this.OooO00o + f;
        this.OooO00o = f2;
        int i = this.OooO0O0 + 1;
        this.OooO0O0 = i;
        if (i == Integer.MAX_VALUE) {
            this.OooO00o = f2 / 2.0f;
            this.OooO0O0 = i / 2;
        }
    }

    public float OooO0O0() {
        int i = this.OooO0O0;
        if (i == 0) {
            return 0.0f;
        }
        return this.OooO00o / i;
    }
}
