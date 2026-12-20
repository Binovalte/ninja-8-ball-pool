package com.ninja.engine;

import android.graphics.Bitmap;
import android.net.Uri;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.content.pm.PackageInstaller$SessionParams")
public interface RP {
    @InterfaceC2646o0O0Ooo0
    Field _check_abiOverride();

    @InterfaceC2646o0O0Ooo0
    Field _check_appIcon();

    @InterfaceC2646o0O0Ooo0
    Field _check_appIconLastModified();

    @InterfaceC2646o0O0Ooo0
    Field _check_appLabel();

    @InterfaceC2646o0O0Ooo0
    Field _check_appPackageName();

    @InterfaceC2646o0O0Ooo0
    Field _check_grantedRuntimePermissions();

    @InterfaceC2646o0O0Ooo0
    Field _check_installFlags();

    @InterfaceC2646o0O0Ooo0
    Field _check_installLocation();

    @InterfaceC2646o0O0Ooo0
    Field _check_mode();

    @InterfaceC2646o0O0Ooo0
    Field _check_originatingUri();

    @InterfaceC2646o0O0Ooo0
    Field _check_referrerUri();

    @InterfaceC2646o0O0Ooo0
    Field _check_sizeBytes();

    @InterfaceC2646o0O0Ooo0
    Field _check_volumeUuid();

    @InterfaceC2647o0O0OooO
    void _set_abiOverride(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_appIcon(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_appIconLastModified(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_appLabel(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_appPackageName(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_grantedRuntimePermissions(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_installFlags(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_installLocation(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mode(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_originatingUri(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_referrerUri(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_sizeBytes(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_volumeUuid(Object obj);

    @InterfaceC2645o0O0Ooo
    String abiOverride();

    @InterfaceC2645o0O0Ooo
    Bitmap appIcon();

    @InterfaceC2645o0O0Ooo
    Long appIconLastModified();

    @InterfaceC2645o0O0Ooo
    String appLabel();

    @InterfaceC2645o0O0Ooo
    String appPackageName();

    @InterfaceC2645o0O0Ooo
    String[] grantedRuntimePermissions();

    @InterfaceC2645o0O0Ooo
    Integer installFlags();

    @InterfaceC2645o0O0Ooo
    Integer installLocation();

    @InterfaceC2645o0O0Ooo
    Integer mode();

    @InterfaceC2645o0O0Ooo
    Uri originatingUri();

    @InterfaceC2645o0O0Ooo
    Uri referrerUri();

    @InterfaceC2645o0O0Ooo
    Long sizeBytes();

    @InterfaceC2645o0O0Ooo
    String volumeUuid();
}
