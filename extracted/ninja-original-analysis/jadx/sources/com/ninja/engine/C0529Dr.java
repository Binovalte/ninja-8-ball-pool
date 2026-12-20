package com.ninja.engine;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.ninja.engine.Dr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0529Dr extends o0OO0oO0 {
    public C0529Dr OooO0o(int i, ByteBuffer byteBuffer) {
        OooO0O0(i, 2, byteBuffer);
        return this;
    }

    public short OooO0oO(int i) {
        return this.OooO0Oo.getShort(OooO00o(i));
    }

    public int OooO0oo(int i) {
        return OooO0oO(i) & MD.OooOo0O;
    }
}
