package com.ninja.engine;

import java.io.File;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.ContextImpl")
public interface HN {
    @InterfaceC2646o0O0Ooo0
    Field _check_mExternalCacheDir();

    @InterfaceC2646o0O0Ooo0
    Field _check_mExternalFilesDir();

    @InterfaceC2647o0O0OooO
    void _set_mExternalCacheDir(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mExternalFilesDir(Object obj);

    @InterfaceC2645o0O0Ooo
    File mExternalCacheDir();

    @InterfaceC2645o0O0Ooo
    File mExternalFilesDir();
}
