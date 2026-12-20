package com.ninja.engine;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.vQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.IActivityManager")
public interface InterfaceC5354vQ {
    @InterfaceC2654o0O0o00o
    Method _check_getTaskForActivity(IBinder iBinder, boolean z);

    @InterfaceC2654o0O0o00o
    Method _check_overridePendingTransition(IBinder iBinder, String str, int i, int i2);

    @InterfaceC2654o0O0o00o
    Method _check_setRequestedOrientation(IBinder iBinder, int i);

    @InterfaceC2654o0O0o00o
    Method _check_startActivities();

    @InterfaceC2654o0O0o00o
    Method _check_startActivity(@InterfaceC2663o0O0oO0("android.app.IApplicationThread") Object obj, String str, Intent intent, String str2, IBinder iBinder, String str3, int i, int i2, @InterfaceC2663o0O0oO0("android.app.ProfilerInfo") Object obj2, Bundle bundle);

    Integer getTaskForActivity(IBinder iBinder, boolean z);

    Void overridePendingTransition(IBinder iBinder, String str, int i, int i2);

    Void setRequestedOrientation(IBinder iBinder, int i);

    Integer startActivities();

    Integer startActivity(@InterfaceC2663o0O0oO0("android.app.IApplicationThread") Object obj, String str, Intent intent, String str2, IBinder iBinder, String str3, int i, int i2, @InterfaceC2663o0O0oO0("android.app.ProfilerInfo") Object obj2, Bundle bundle);
}
