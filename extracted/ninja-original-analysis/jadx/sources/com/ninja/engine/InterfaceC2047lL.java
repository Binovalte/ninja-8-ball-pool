package com.ninja.engine;

import android.content.pm.ApplicationInfo;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.lL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.widget.RemoteViews")
public interface InterfaceC2047lL {
    @InterfaceC2646o0O0Ooo0
    Field _check_mActions();

    @InterfaceC2646o0O0Ooo0
    Field _check_mApplication();

    @InterfaceC2646o0O0Ooo0
    Field _check_mPackage();

    @InterfaceC2647o0O0OooO
    void _set_mActions(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mApplication(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mPackage(Object obj);

    @InterfaceC2645o0O0Ooo
    ArrayList<Object> mActions();

    @InterfaceC2645o0O0Ooo
    ApplicationInfo mApplication();

    @InterfaceC2645o0O0Ooo
    String mPackage();
}
