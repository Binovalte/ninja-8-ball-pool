package com.ninja.engine;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.ninja.engine.o0oOooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3019o0oOooO {

    @InterfaceC0687Ja
    public static volatile Charset OooO;

    @InterfaceC1993ka
    public static final C3019o0oOooO OooO00o = new C3019o0oOooO();

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final Charset OooO0O0;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final Charset OooO0OO;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final Charset OooO0Oo;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final Charset OooO0o;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final Charset OooO0o0;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final Charset OooO0oO;

    @InterfaceC0687Ja
    public static volatile Charset OooO0oo;

    @InterfaceC0687Ja
    public static volatile Charset OooOO0;

    static {
        Charset charsetForName = Charset.forName(InterfaceC4889ooooOoO.OooO00o);
        C4897ooooo0.OooOOOO(charsetForName, "forName(...)");
        OooO0O0 = charsetForName;
        Charset charsetForName2 = Charset.forName("UTF-16");
        C4897ooooo0.OooOOOO(charsetForName2, "forName(...)");
        OooO0OO = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16BE");
        C4897ooooo0.OooOOOO(charsetForName3, "forName(...)");
        OooO0Oo = charsetForName3;
        Charset charsetForName4 = Charset.forName("UTF-16LE");
        C4897ooooo0.OooOOOO(charsetForName4, "forName(...)");
        OooO0o0 = charsetForName4;
        Charset charsetForName5 = Charset.forName("US-ASCII");
        C4897ooooo0.OooOOOO(charsetForName5, "forName(...)");
        OooO0o = charsetForName5;
        Charset charsetForName6 = Charset.forName("ISO-8859-1");
        C4897ooooo0.OooOOOO(charsetForName6, "forName(...)");
        OooO0oO = charsetForName6;
    }

    @InterfaceC4821oooOooO0(name = "UTF32")
    @InterfaceC1993ka
    public final Charset OooO00o() {
        Charset charset = OooO0oo;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32");
        C4897ooooo0.OooOOOO(charsetForName, "forName(...)");
        OooO0oo = charsetForName;
        return charsetForName;
    }

    @InterfaceC4821oooOooO0(name = "UTF32_BE")
    @InterfaceC1993ka
    public final Charset OooO0O0() {
        Charset charset = OooOO0;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32BE");
        C4897ooooo0.OooOOOO(charsetForName, "forName(...)");
        OooOO0 = charsetForName;
        return charsetForName;
    }

    @InterfaceC4821oooOooO0(name = "UTF32_LE")
    @InterfaceC1993ka
    public final Charset OooO0OO() {
        Charset charset = OooO;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32LE");
        C4897ooooo0.OooOOOO(charsetForName, "forName(...)");
        OooO = charsetForName;
        return charsetForName;
    }
}
