package com.ninja.engine;

import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.Ln, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.IApplicationThread")
public interface InterfaceC0756Ln {
    @InterfaceC2654o0O0o00o
    Method _check_scheduleBindService(IBinder iBinder, Intent intent, boolean z);

    @InterfaceC2654o0O0o00o
    Method _check_scheduleCreateService(IBinder iBinder, ServiceInfo serviceInfo);

    @InterfaceC2654o0O0o00o
    Method _check_scheduleNewIntent(List list, IBinder iBinder);

    @InterfaceC2654o0O0o00o
    Method _check_scheduleServiceArgs(IBinder iBinder, int i, int i2, Intent intent);

    @InterfaceC2654o0O0o00o
    Method _check_scheduleStopService(IBinder iBinder);

    @InterfaceC2654o0O0o00o
    Method _check_scheduleUnbindService(IBinder iBinder, Intent intent);

    Void scheduleBindService(IBinder iBinder, Intent intent, boolean z);

    Void scheduleCreateService(IBinder iBinder, ServiceInfo serviceInfo);

    Void scheduleNewIntent(List list, IBinder iBinder);

    Void scheduleServiceArgs(IBinder iBinder, int i, int i2, Intent intent);

    Void scheduleStopService(IBinder iBinder);

    Void scheduleUnbindService(IBinder iBinder, Intent intent);
}
