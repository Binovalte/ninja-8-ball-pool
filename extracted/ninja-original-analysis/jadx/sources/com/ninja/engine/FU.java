package com.ninja.engine;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.webkit.IWebViewUpdateService")
public interface FU {
    @InterfaceC2654o0O0o00o
    Method _check_getCurrentWebViewPackageName();

    @InterfaceC2654o0O0o00o
    Method _check_waitForAndGetProvider();

    String getCurrentWebViewPackageName();

    Object waitForAndGetProvider();
}
