package com.ninja.engine;

import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.Qn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.content.IntentFilter")
public interface InterfaceC0984Qn {
    @InterfaceC2646o0O0Ooo0
    Field _check_mActions();

    @InterfaceC2646o0O0Ooo0
    Field _check_mCategories();

    @InterfaceC2647o0O0OooO
    void _set_mActions(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mCategories(Object obj);

    @InterfaceC2645o0O0Ooo
    List<String> mActions();

    @InterfaceC2645o0O0Ooo
    List<String> mCategories();
}
