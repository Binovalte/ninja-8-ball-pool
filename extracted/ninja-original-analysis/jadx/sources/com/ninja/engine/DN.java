package com.ninja.engine;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.usage.StorageStats")
public interface DN {
    @InterfaceC2646o0O0Ooo0
    Field _check_cacheBytes();

    @InterfaceC2646o0O0Ooo0
    Field _check_codeBytes();

    @InterfaceC2646o0O0Ooo0
    Field _check_dataBytes();

    @InterfaceC2647o0O0OooO
    void _set_cacheBytes(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_codeBytes(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_dataBytes(Object obj);

    @InterfaceC2645o0O0Ooo
    Long cacheBytes();

    @InterfaceC2645o0O0Ooo
    Long codeBytes();

    @InterfaceC2645o0O0Ooo
    Long dataBytes();
}
