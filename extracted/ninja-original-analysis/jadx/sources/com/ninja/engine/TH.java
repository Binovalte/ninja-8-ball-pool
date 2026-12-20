package com.ninja.engine;

import android.content.pm.ProviderInfo;
import android.os.IInterface;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.ContentProviderHolder")
public interface TH {
    @InterfaceC2646o0O0Ooo0
    Field _check_info();

    @InterfaceC2646o0O0Ooo0
    Field _check_noReleaseNeeded();

    @InterfaceC2646o0O0Ooo0
    Field _check_provider();

    @InterfaceC2647o0O0OooO
    void _set_info(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_noReleaseNeeded(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_provider(Object obj);

    @InterfaceC2645o0O0Ooo
    ProviderInfo info();

    @InterfaceC2645o0O0Ooo
    Boolean noReleaseNeeded();

    @InterfaceC2645o0O0Ooo
    IInterface provider();
}
