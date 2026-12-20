package com.ninja.engine;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.ninja.engine.o0O0ooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2683o0O0ooo0 {
    @InterfaceC5048qt(version = "1.8")
    @InterfaceC4543ooOOO0oo
    @InterfaceC4629ooOoO0
    public static final byte[] OooO00o(C2680o0O0ooO0 c2680o0O0ooO0, CharSequence charSequence, int i, int i2) {
        C4897ooooo0.OooOOOo(c2680o0O0ooO0, "<this>");
        C4897ooooo0.OooOOOo(charSequence, ExecutorServiceC4317oo0o0OOO.OooOo00);
        if (!(charSequence instanceof String)) {
            return c2680o0O0ooO0.OooO0o0(charSequence, i, i2);
        }
        c2680o0O0ooO0.OooO0oO(charSequence.length(), i, i2);
        String strSubstring = ((String) charSequence).substring(i, i2);
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        Charset charset = C3019o0oOooO.OooO0oO;
        C4897ooooo0.OooOOO(strSubstring, "null cannot be cast to non-null type java.lang.String");
        byte[] bytes = strSubstring.getBytes(charset);
        C4897ooooo0.OooOOOO(bytes, "getBytes(...)");
        return bytes;
    }

    @InterfaceC5048qt(version = "1.8")
    @InterfaceC4543ooOOO0oo
    @InterfaceC4629ooOoO0
    public static final int OooO0O0(C2680o0O0ooO0 c2680o0O0ooO0, byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        C4897ooooo0.OooOOOo(c2680o0O0ooO0, "<this>");
        C4897ooooo0.OooOOOo(bArr, ExecutorServiceC4317oo0o0OOO.OooOo00);
        C4897ooooo0.OooOOOo(bArr2, "destination");
        return c2680o0O0ooO0.OooOo0O(bArr, bArr2, i, i2, i3);
    }

    @InterfaceC5048qt(version = "1.8")
    @InterfaceC4543ooOOO0oo
    @InterfaceC4629ooOoO0
    public static final byte[] OooO0OO(C2680o0O0ooO0 c2680o0O0ooO0, byte[] bArr, int i, int i2) {
        C4897ooooo0.OooOOOo(c2680o0O0ooO0, "<this>");
        C4897ooooo0.OooOOOo(bArr, ExecutorServiceC4317oo0o0OOO.OooOo00);
        return c2680o0O0ooO0.OooOoo0(bArr, i, i2);
    }

    @InterfaceC5048qt(version = "1.8")
    @InterfaceC4543ooOOO0oo
    @InterfaceC4629ooOoO0
    public static final String OooO0Oo(C2680o0O0ooO0 c2680o0O0ooO0, byte[] bArr, int i, int i2) {
        C4897ooooo0.OooOOOo(c2680o0O0ooO0, "<this>");
        C4897ooooo0.OooOOOo(bArr, ExecutorServiceC4317oo0o0OOO.OooOo00);
        return new String(c2680o0O0ooO0.OooOoo0(bArr, i, i2), C3019o0oOooO.OooO0oO);
    }
}
