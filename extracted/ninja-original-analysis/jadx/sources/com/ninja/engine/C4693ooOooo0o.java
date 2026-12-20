package com.ninja.engine;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.ninja.engine.ooOooo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4693ooOooo0o extends o0OO0oO0 {
    public C4693ooOooo0o OooO0o(int i, ByteBuffer byteBuffer) {
        OooO0O0(i, 4, byteBuffer);
        return this;
    }

    public int OooO0oO(int i) {
        return this.OooO0Oo.getInt(OooO00o(i));
    }

    public long OooO0oo(int i) {
        return ((long) OooO0oO(i)) & 4294967295L;
    }
}
