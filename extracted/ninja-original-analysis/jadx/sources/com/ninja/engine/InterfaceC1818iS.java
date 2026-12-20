package com.ninja.engine;

import java.io.File;

/* JADX INFO: renamed from: com.ninja.engine.iS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("com.android.internal.content.NativeLibraryHelper")
public interface InterfaceC1818iS {

    /* JADX INFO: renamed from: com.ninja.engine.iS$OooO00o */
    @InterfaceC2648o0O0Oooo("com.android.internal.content.NativeLibraryHelper$Handle")
    public interface OooO00o {
        @InterfaceC2665o0O0oO0o
        Object create(File file);

        @InterfaceC2644o0O0OoOo
        boolean extractNativeLibs();
    }

    @InterfaceC2665o0O0oO0o
    Integer copyNativeBinaries(OooO00o oooO00o, File file, String str);

    @InterfaceC2665o0O0oO0o
    Integer findSupportedAbi(OooO00o oooO00o, @InterfaceC2663o0O0oO0("[Ljava.lang.String;") String[] strArr);
}
