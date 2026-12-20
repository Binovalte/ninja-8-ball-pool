package com.ninja.engine;

import android.graphics.Bitmap;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.content.pm.PackageInstaller$SessionInfo")
public interface AO {
    @InterfaceC2646o0O0Ooo0
    Field _check_active();

    @InterfaceC2646o0O0Ooo0
    Field _check_appIcon();

    @InterfaceC2646o0O0Ooo0
    Field _check_appLabel();

    @InterfaceC2646o0O0Ooo0
    Field _check_appPackageName();

    @InterfaceC2646o0O0Ooo0
    Field _check_installerPackageName();

    @InterfaceC2646o0O0Ooo0
    Field _check_mode();

    @InterfaceC2646o0O0Ooo0
    Field _check_progress();

    @InterfaceC2646o0O0Ooo0
    Field _check_resolvedBaseCodePath();

    @InterfaceC2646o0O0Ooo0
    Field _check_sealed();

    @InterfaceC2646o0O0Ooo0
    Field _check_sessionId();

    @InterfaceC2646o0O0Ooo0
    Field _check_sizeBytes();

    @InterfaceC2647o0O0OooO
    void _set_active(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_appIcon(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_appLabel(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_appPackageName(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_installerPackageName(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mode(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_progress(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_resolvedBaseCodePath(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_sealed(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_sessionId(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_sizeBytes(Object obj);

    @InterfaceC2645o0O0Ooo
    Boolean active();

    @InterfaceC2645o0O0Ooo
    Bitmap appIcon();

    @InterfaceC2645o0O0Ooo
    CharSequence appLabel();

    @InterfaceC2645o0O0Ooo
    String appPackageName();

    @InterfaceC2645o0O0Ooo
    String installerPackageName();

    @InterfaceC2645o0O0Ooo
    Integer mode();

    @InterfaceC2645o0O0Ooo
    Float progress();

    @InterfaceC2645o0O0Ooo
    String resolvedBaseCodePath();

    @InterfaceC2645o0O0Ooo
    Boolean sealed();

    @InterfaceC2645o0O0Ooo
    Integer sessionId();

    @InterfaceC2645o0O0Ooo
    Long sizeBytes();
}
