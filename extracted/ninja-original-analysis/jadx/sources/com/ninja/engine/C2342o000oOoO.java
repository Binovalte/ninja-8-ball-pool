package com.ninja.engine;

import java.io.File;

/* JADX INFO: renamed from: com.ninja.engine.o000oOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2342o000oOoO extends C3940oOooO {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2342o000oOoO(@InterfaceC1993ka File file, @InterfaceC0687Ja File file2, @InterfaceC0687Ja String str) {
        super(file, file2, str);
        C4897ooooo0.OooOOOo(file, "file");
    }

    public /* synthetic */ C2342o000oOoO(File file, File file2, String str, int i, C3469oOO000oo c3469oOO000oo) {
        this(file, (i & 2) != 0 ? null : file2, (i & 4) != 0 ? null : str);
    }
}
