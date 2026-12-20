package com.ninja.engine;

import android.content.pm.Signature;
import android.os.Bundle;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.content.pm.PackageParser$Package")
public interface O00oo0oO {
    @InterfaceC2646o0O0Ooo0
    Field _check_activities();

    @InterfaceC2646o0O0Ooo0
    Field _check_mAppMetaData();

    @InterfaceC2646o0O0Ooo0
    Field _check_mSharedUserId();

    @InterfaceC2646o0O0Ooo0
    Field _check_mSignatures();

    @InterfaceC2646o0O0Ooo0
    Field _check_mSigningDetails();

    @InterfaceC2646o0O0Ooo0
    Field _check_mVersionCode();

    @InterfaceC2646o0O0Ooo0
    Field _check_packageName();

    @InterfaceC2646o0O0Ooo0
    Field _check_permissionGroups();

    @InterfaceC2646o0O0Ooo0
    Field _check_permissions();

    @InterfaceC2646o0O0Ooo0
    Field _check_protectedBroadcasts();

    @InterfaceC2646o0O0Ooo0
    Field _check_providers();

    @InterfaceC2646o0O0Ooo0
    Field _check_receivers();

    @InterfaceC2646o0O0Ooo0
    Field _check_requestedPermissions();

    @InterfaceC2646o0O0Ooo0
    Field _check_services();

    @InterfaceC2647o0O0OooO
    void _set_activities(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mAppMetaData(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mSharedUserId(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mSignatures(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mSigningDetails(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mVersionCode(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_packageName(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_permissionGroups(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_permissions(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_protectedBroadcasts(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_providers(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_receivers(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_requestedPermissions(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_services(Object obj);

    @InterfaceC2645o0O0Ooo
    List activities();

    @InterfaceC2645o0O0Ooo
    Bundle mAppMetaData();

    @InterfaceC2645o0O0Ooo
    String mSharedUserId();

    @InterfaceC2645o0O0Ooo
    Signature[] mSignatures();

    @InterfaceC2645o0O0Ooo
    Object mSigningDetails();

    @InterfaceC2645o0O0Ooo
    Integer mVersionCode();

    @InterfaceC2645o0O0Ooo
    String packageName();

    @InterfaceC2645o0O0Ooo
    List permissionGroups();

    @InterfaceC2645o0O0Ooo
    List permissions();

    @InterfaceC2645o0O0Ooo
    List<String> protectedBroadcasts();

    @InterfaceC2645o0O0Ooo
    List providers();

    @InterfaceC2645o0O0Ooo
    List receivers();

    @InterfaceC2645o0O0Ooo
    List<String> requestedPermissions();

    @InterfaceC2645o0O0Ooo
    List services();
}
