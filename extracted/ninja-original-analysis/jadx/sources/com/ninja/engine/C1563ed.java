package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ed, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1563ed {
    public static final long OooO00o(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final long OooO0O0(int i, int i2) {
        return (((long) i2) & 4294967295L) | (((long) i) << 32);
    }
}
