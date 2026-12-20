package com.ninja.engine;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("android.app.ContextImpl")
public interface IM {
    @InterfaceC2665o0O0oO0o
    Object createAppContext();

    @InterfaceC2653o0O0o00O
    Object getAttributionSource();

    @InterfaceC2653o0O0o00O
    PackageManager getPackageManager();

    @InterfaceC2653o0O0o00O
    Context getReceiverRestrictedContext();

    @InterfaceC2644o0O0OoOo
    String mBasePackageName();

    @InterfaceC2644o0O0OoOo
    ContentResolver mContentResolver();

    @InterfaceC2644o0O0OoOo
    Object mPackageInfo();

    @InterfaceC2644o0O0OoOo
    PackageManager mPackageManager();

    @InterfaceC2653o0O0o00O
    void setOuterContext(Context context);
}
