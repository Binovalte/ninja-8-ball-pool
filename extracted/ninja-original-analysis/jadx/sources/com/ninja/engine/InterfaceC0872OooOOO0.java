package com.ninja.engine;

import android.content.BroadcastReceiver;
import android.content.IIntentReceiver;
import android.os.IInterface;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.OooOOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.LoadedApk$ReceiverDispatcher")
public interface InterfaceC0872OooOOO0 {
    @InterfaceC2654o0O0o00o
    Method _check_getIIntentReceiver();

    @InterfaceC2646o0O0Ooo0
    Field _check_mIIntentReceiver();

    @InterfaceC2646o0O0Ooo0
    Field _check_mReceiver();

    @InterfaceC2647o0O0OooO
    void _set_mIIntentReceiver(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mReceiver(Object obj);

    IInterface getIIntentReceiver();

    @InterfaceC2645o0O0Ooo
    IIntentReceiver mIIntentReceiver();

    @InterfaceC2645o0O0Ooo
    BroadcastReceiver mReceiver();
}
