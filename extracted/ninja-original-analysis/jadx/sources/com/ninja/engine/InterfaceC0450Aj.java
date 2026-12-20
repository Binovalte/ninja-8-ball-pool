package com.ninja.engine;

import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.Aj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("android.app.IApplicationThread")
public interface InterfaceC0450Aj {
    @InterfaceC2653o0O0o00O
    void scheduleBindService(IBinder iBinder, Intent intent, boolean z);

    @InterfaceC2653o0O0o00O
    void scheduleCreateService(IBinder iBinder, ServiceInfo serviceInfo);

    @InterfaceC2653o0O0o00O
    void scheduleNewIntent(List list, IBinder iBinder);

    @InterfaceC2653o0O0o00O
    void scheduleServiceArgs(IBinder iBinder, int i, int i2, Intent intent);

    @InterfaceC2653o0O0o00O
    void scheduleStopService(IBinder iBinder);

    @InterfaceC2653o0O0o00O
    void scheduleUnbindService(IBinder iBinder, Intent intent);
}
