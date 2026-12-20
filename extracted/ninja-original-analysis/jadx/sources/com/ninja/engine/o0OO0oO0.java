package com.ninja.engine;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class o0OO0oO0 {
    public int OooO00o;
    public int OooO0O0;
    public int OooO0OO;
    public ByteBuffer OooO0Oo;

    public int OooO00o(int i) {
        return this.OooO00o + (i * this.OooO0OO);
    }

    public void OooO0O0(int i, int i2, ByteBuffer byteBuffer) {
        this.OooO0Oo = byteBuffer;
        if (byteBuffer != null) {
            this.OooO00o = i;
            this.OooO0O0 = byteBuffer.getInt(i - 4);
            this.OooO0OO = i2;
        } else {
            this.OooO00o = 0;
            this.OooO0O0 = 0;
            this.OooO0OO = 0;
        }
    }

    public int OooO0OO() {
        return this.OooO00o;
    }

    public int OooO0Oo() {
        return this.OooO0O0;
    }

    public void OooO0o0() {
        OooO0O0(0, 0, null);
    }
}
