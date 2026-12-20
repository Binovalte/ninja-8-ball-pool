package com.ninja.engine;

import android.os.IInterface;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.ninja.engine.Ji, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.ActivityThread$ProviderClientRecord")
public interface InterfaceC0695Ji {
    @InterfaceC2646o0O0Ooo0
    Field _check_mNames();

    @InterfaceC2646o0O0Ooo0
    Field _check_mProvider();

    @InterfaceC2647o0O0OooO
    void _set_mNames(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mProvider(Object obj);

    @InterfaceC2645o0O0Ooo
    String[] mNames();

    @InterfaceC2645o0O0Ooo
    IInterface mProvider();
}
