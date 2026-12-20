package com.ninja.engine;

import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("android.app.IActivityManager")
public interface IO {

    @InterfaceC2648o0O0Oooo("android.app.IActivityManager$ContentProviderHolder")
    public interface OooO00o {
        @InterfaceC2644o0O0OoOo
        ProviderInfo info();

        @InterfaceC2644o0O0OoOo
        boolean noReleaseNeeded();

        @InterfaceC2644o0O0OoOo
        IInterface provider();
    }

    @InterfaceC2648o0O0Oooo("android.app.IActivityManager$ContentProviderHolder")
    public interface OooO0O0 {
        @InterfaceC2644o0O0OoOo
        ProviderInfo info();

        @InterfaceC2644o0O0OoOo
        boolean noReleaseNeeded();

        @InterfaceC2644o0O0OoOo
        IInterface provider();

        @InterfaceC2644o0O0OoOo
        boolean waitProcessStart();
    }

    @InterfaceC2653o0O0o00O
    Integer getTaskForActivity(IBinder iBinder, boolean z);

    @InterfaceC2653o0O0o00O
    void overridePendingTransition(IBinder iBinder, String str, int i, int i2);

    @InterfaceC2653o0O0o00O
    void setRequestedOrientation(IBinder iBinder, int i);

    @InterfaceC2653o0O0o00O
    Integer startActivities();

    @InterfaceC2653o0O0o00O
    Integer startActivity(@InterfaceC2663o0O0oO0("android.app.IApplicationThread") Object obj, String str, Intent intent, String str2, IBinder iBinder, String str3, int i, int i2, @InterfaceC2663o0O0oO0("android.app.ProfilerInfo") Object obj2, Bundle bundle);
}
