package com.ninja.engine;

import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.oOooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3940oOooO extends IOException {

    @InterfaceC1993ka
    public final File OooOOoo;

    @InterfaceC0687Ja
    public final String OooOo0;

    @InterfaceC0687Ja
    public final File OooOo00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3940oOooO(@InterfaceC1993ka File file, @InterfaceC0687Ja File file2, @InterfaceC0687Ja String str) {
        super(C3841oOoOOO0O.OooO0O0(file, file2, str));
        C4897ooooo0.OooOOOo(file, "file");
        this.OooOOoo = file;
        this.OooOo00 = file2;
        this.OooOo0 = str;
    }

    @InterfaceC1993ka
    public final File OooO00o() {
        return this.OooOOoo;
    }

    @InterfaceC0687Ja
    public final File OooO0O0() {
        return this.OooOo00;
    }

    @InterfaceC0687Ja
    public final String OooO0OO() {
        return this.OooOo0;
    }

    public /* synthetic */ C3940oOooO(File file, File file2, String str, int i, C3469oOO000oo c3469oOO000oo) {
        this(file, (i & 2) != 0 ? null : file2, (i & 4) != 0 ? null : str);
    }
}
