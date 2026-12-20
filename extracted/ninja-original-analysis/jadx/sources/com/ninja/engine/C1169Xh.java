package com.ninja.engine;

import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.Xh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public class C1169Xh {
    public static final int OooO0oo = 24;
    public static final byte[] OooO00o = {48, 49, 53, 0};
    public static final byte[] OooO0O0 = {48, 49, 48, 0};
    public static final byte[] OooO0OO = {48, 48, 57, 0};
    public static final byte[] OooO0Oo = {48, 48, 53, 0};
    public static final byte[] OooO0o0 = {48, 48, 49, 0};
    public static final byte[] OooO0o = {48, 48, 49, 0};
    public static final byte[] OooO0oO = {48, 48, 50, 0};

    public static String OooO00o(byte[] bArr) {
        return (Arrays.equals(bArr, OooO0o0) || Arrays.equals(bArr, OooO0Oo)) ? ":" : "!";
    }
}
