package com.ninja.engine;

import android.content.Context;
import android.content.ServiceConnection;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.ninja.engine.oOOoO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.LoadedApk$ServiceDispatcher")
public interface InterfaceC3703oOOoO0o {
    @InterfaceC2646o0O0Ooo0
    Field _check_mConnection();

    @InterfaceC2646o0O0Ooo0
    Field _check_mContext();

    @InterfaceC2647o0O0OooO
    void _set_mConnection(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mContext(Object obj);

    @InterfaceC2645o0O0Ooo
    ServiceConnection mConnection();

    @InterfaceC2645o0O0Ooo
    Context mContext();
}
