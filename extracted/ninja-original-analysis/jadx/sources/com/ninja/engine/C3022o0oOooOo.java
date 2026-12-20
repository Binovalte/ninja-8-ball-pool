package com.ninja.engine;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.ninja.engine.o0oOooOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4821oooOooO0(name = "CharsetsKt")
public final class C3022o0oOooOo {
    @InterfaceC4629ooOoO0
    public static final Charset OooO00o(String str) {
        C4897ooooo0.OooOOOo(str, "charsetName");
        Charset charsetForName = Charset.forName(str);
        C4897ooooo0.OooOOOO(charsetForName, "forName(...)");
        return charsetForName;
    }
}
