package com.ninja.engine;

import java.io.File;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.aU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("com.android.internal.content.NativeLibraryHelper")
public interface InterfaceC1282aU {
    @InterfaceC2654o0O0o00o
    Method _check_copyNativeBinaries(InterfaceC1818iS.OooO00o oooO00o, File file, String str);

    @InterfaceC2654o0O0o00o
    Method _check_findSupportedAbi(InterfaceC1818iS.OooO00o oooO00o, @InterfaceC2663o0O0oO0("[Ljava.lang.String;") String[] strArr);

    Integer copyNativeBinaries(InterfaceC1818iS.OooO00o oooO00o, File file, String str);

    Integer findSupportedAbi(InterfaceC1818iS.OooO00o oooO00o, @InterfaceC2663o0O0oO0("[Ljava.lang.String;") String[] strArr);
}
