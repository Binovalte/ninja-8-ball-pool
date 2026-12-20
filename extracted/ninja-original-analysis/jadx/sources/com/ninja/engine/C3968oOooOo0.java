package com.ninja.engine;

import java.io.File;

/* JADX INFO: renamed from: com.ninja.engine.oOooOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3968oOooOo0 extends C3965oOooOOo {
    @InterfaceC1993ka
    public static final C3957oOooOO00 Oooo0O0(@InterfaceC1993ka File file, @InterfaceC1993ka EnumC3962oOooOOO0 enumC3962oOooOOO0) {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(enumC3962oOooOOO0, "direction");
        return new C3957oOooOO00(file, enumC3962oOooOOO0);
    }

    public static /* synthetic */ C3957oOooOO00 Oooo0OO(File file, EnumC3962oOooOOO0 enumC3962oOooOOO0, int i, Object obj) {
        if ((i & 1) != 0) {
            enumC3962oOooOOO0 = EnumC3962oOooOOO0.TOP_DOWN;
        }
        return Oooo0O0(file, enumC3962oOooOOO0);
    }

    @InterfaceC1993ka
    public static final C3957oOooOO00 Oooo0o(@InterfaceC1993ka File file) {
        C4897ooooo0.OooOOOo(file, "<this>");
        return Oooo0O0(file, EnumC3962oOooOOO0.TOP_DOWN);
    }

    @InterfaceC1993ka
    public static final C3957oOooOO00 Oooo0o0(@InterfaceC1993ka File file) {
        C4897ooooo0.OooOOOo(file, "<this>");
        return Oooo0O0(file, EnumC3962oOooOOO0.BOTTOM_UP);
    }
}
