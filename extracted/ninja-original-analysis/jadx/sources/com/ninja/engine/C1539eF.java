package com.ninja.engine;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.ninja.engine.eF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1539eF {
    public static final Charset OooO00o = Charset.forName(InterfaceC4889ooooOoO.OooO00o);

    public static boolean OooO00o(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    public static void OooO0O0(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException(String.format("size=%s offset=%s byteCount=%s", Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3)));
        }
    }

    public static int OooO0OO(int i) {
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    public static long OooO0Oo(long j) {
        return ((j & 255) << 56) | (((-72057594037927936L) & j) >>> 56) | ((71776119061217280L & j) >>> 40) | ((280375465082880L & j) >>> 24) | ((1095216660480L & j) >>> 8) | ((4278190080L & j) << 8) | ((16711680 & j) << 24) | ((65280 & j) << 40);
    }

    public static void OooO0o(Throwable th) throws Throwable {
        OooO0oO(th);
    }

    public static short OooO0o0(short s) {
        return (short) (((s & 255) << 8) | ((65280 & s) >>> 8));
    }

    public static <T extends Throwable> void OooO0oO(Throwable th) throws Throwable {
        throw th;
    }
}
