package com.ninja.engine;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.ninja.engine.o0oOO0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2958o0oOO0Oo extends o0OO0oO0 {
    public C2958o0oOO0Oo OooO0o(int i, ByteBuffer byteBuffer) {
        OooO0O0(i, 1, byteBuffer);
        return this;
    }

    public byte OooO0oO(int i) {
        return this.OooO0Oo.get(OooO00o(i));
    }

    public int OooO0oo(int i) {
        return OooO0oO(i) & 255;
    }
}
