package com.ninja.engine;

import android.content.res.Configuration;
import android.util.DisplayMetrics;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.content.res.AssetManager")
public interface XR {
    @InterfaceC2654o0O0o00o
    Method _check_addAssetPath(String str);

    @InterfaceC2654o0O0o00o
    Method _check_getConfiguration();

    @InterfaceC2654o0O0o00o
    Method _check_getDisplayMetrics();

    Integer addAssetPath(String str);

    Configuration getConfiguration();

    DisplayMetrics getDisplayMetrics();
}
