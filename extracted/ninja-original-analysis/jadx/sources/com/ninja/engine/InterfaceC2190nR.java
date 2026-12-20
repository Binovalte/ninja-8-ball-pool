package com.ninja.engine;

import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.nR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("com.android.internal.net.VpnConfig")
public interface InterfaceC2190nR {
    @InterfaceC2646o0O0Ooo0
    Field _check_allowedApplications();

    @InterfaceC2646o0O0Ooo0
    Field _check_disallowedApplications();

    @InterfaceC2646o0O0Ooo0
    Field _check_user();

    @InterfaceC2647o0O0OooO
    void _set_allowedApplications(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_disallowedApplications(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_user(Object obj);

    @InterfaceC2645o0O0Ooo
    List<String> allowedApplications();

    @InterfaceC2645o0O0Ooo
    List<String> disallowedApplications();

    @InterfaceC2645o0O0Ooo
    String user();
}
