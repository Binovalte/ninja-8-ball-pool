package com.ninja.engine;

import java.io.File;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.os.storage.StorageVolume")
public interface DO {
    @InterfaceC2646o0O0Ooo0
    Field _check_mInternalPath();

    @InterfaceC2646o0O0Ooo0
    Field _check_mPath();

    @InterfaceC2647o0O0OooO
    void _set_mInternalPath(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mPath(Object obj);

    @InterfaceC2645o0O0Ooo
    File mInternalPath();

    @InterfaceC2645o0O0Ooo
    File mPath();
}
