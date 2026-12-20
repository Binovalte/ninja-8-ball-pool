package com.ninja.engine;

import android.app.Activity;
import android.app.Application;
import android.app.Instrumentation;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.view.Window;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("android.app.ActivityThread")
public interface OooO0OO {

    @InterfaceC2648o0O0Oooo("android.app.ActivityThread$ActivityClientRecord")
    public interface OooO00o {
        @InterfaceC2644o0O0OoOo
        Activity activity();

        @InterfaceC2644o0O0OoOo
        ActivityInfo activityInfo();

        @InterfaceC2644o0O0OoOo
        Intent intent();

        @InterfaceC2644o0O0OoOo
        Boolean isTopResumedActivity();

        @InterfaceC2644o0O0OoOo
        boolean mPreserveWindow();

        @InterfaceC2644o0O0OoOo
        Object packageInfo();

        @InterfaceC2653o0O0o00O
        String toString();

        @InterfaceC2644o0O0OoOo
        IBinder token();

        @InterfaceC2644o0O0OoOo
        Window window();
    }

    @InterfaceC2648o0O0Oooo("android.app.ActivityThread$AppBindData")
    public interface OooO0O0 {
        @InterfaceC2644o0O0OoOo
        ApplicationInfo appInfo();

        @InterfaceC2644o0O0OoOo
        Object info();

        @InterfaceC2644o0O0OoOo
        ComponentName instrumentationName();

        @InterfaceC2644o0O0OoOo
        String processName();

        @InterfaceC2644o0O0OoOo
        List<ProviderInfo> providers();
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooO0OO$OooO0OO, reason: collision with other inner class name */
    @InterfaceC2648o0O0Oooo("android.app.ActivityThread$CreateServiceData")
    public interface InterfaceC0073OooO0OO {
        @InterfaceC2644o0O0OoOo
        Object compatInfo();

        @InterfaceC2644o0O0OoOo
        ServiceInfo info();

        @InterfaceC2644o0O0OoOo
        Intent intent();

        @InterfaceC2644o0O0OoOo
        IBinder token();
    }

    @InterfaceC2648o0O0Oooo("android.app.ActivityThread$H")
    public interface OooO0Oo {
        @InterfaceC2664o0O0oO0O
        int CREATE_SERVICE();

        @InterfaceC2664o0O0oO0O
        int EXECUTE_TRANSACTION();

        @InterfaceC2664o0O0oO0O
        int LAUNCH_ACTIVITY();

        @InterfaceC2664o0O0oO0O
        int SCHEDULE_CRASH();
    }

    @InterfaceC2648o0O0Oooo("android.app.ActivityThread$ProviderClientRecord")
    public interface OooO0o {
        @InterfaceC2644o0O0OoOo
        Object mHolder();

        @InterfaceC2644o0O0OoOo
        IInterface mProvider();
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooO0OO$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC2648o0O0Oooo("android.app.ActivityThread$ProviderClientRecord")
    public interface InterfaceC0861OooO0o0 {
        @InterfaceC4258oo0OOoo
        InterfaceC0861OooO0o0 _new();

        @InterfaceC2644o0O0OoOo
        String mName();

        @InterfaceC2644o0O0OoOo
        IInterface mProvider();
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooO0OO$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC2648o0O0Oooo("android.app.ActivityThread$ProviderClientRecord")
    public interface InterfaceC0862OooO0oO {
        @InterfaceC4258oo0OOoo
        InterfaceC0862OooO0oO _new();

        @InterfaceC2644o0O0OoOo
        String[] mNames();

        @InterfaceC2644o0O0OoOo
        IInterface mProvider();
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooO0OO$OooO0oo, reason: case insensitive filesystem */
    @InterfaceC2648o0O0Oooo("android.app.ActivityThread$ProviderKey")
    public interface InterfaceC0863OooO0oo {
        @InterfaceC4258oo0OOoo
        InterfaceC0863OooO0oo _new(String str, int i);
    }

    @InterfaceC2665o0O0oO0o
    Object currentActivityThread();

    @InterfaceC2665o0O0oO0o
    Application currentApplication();

    @InterfaceC2665o0O0oO0o
    String currentPackageName();

    @InterfaceC2653o0O0o00O
    Object getActivityClient(IBinder iBinder);

    @InterfaceC2653o0O0o00O
    IBinder getApplicationThread();

    @InterfaceC2653o0O0o00O
    Handler getHandler();

    @InterfaceC2653o0O0o00O
    Object getLaunchingActivity(IBinder iBinder);

    @InterfaceC2653o0O0o00O
    Object getPackageInfo(ApplicationInfo applicationInfo, @InterfaceC2663o0O0oO0("android.content.res.CompatibilityInfo") Object obj, int i);

    @InterfaceC2653o0O0o00O
    String getProcessName();

    @InterfaceC2653o0O0o00O
    Object getSystemContext();

    @InterfaceC2644o0O0OoOo
    Map<IBinder, Object> mActivities();

    @InterfaceC2644o0O0OoOo
    Object mAppThread();

    @InterfaceC2644o0O0OoOo
    Object mBoundApplication();

    @InterfaceC2644o0O0OoOo
    Handler mH();

    @InterfaceC2644o0O0OoOo
    Application mInitialApplication();

    @InterfaceC2644o0O0OoOo
    Instrumentation mInstrumentation();

    @InterfaceC2644o0O0OoOo
    Map<?, ?> mLocalProvidersByName();

    @InterfaceC2644o0O0OoOo
    Map<String, WeakReference<?>> mPackages();

    @InterfaceC2644o0O0OoOo
    Map<?, ?> mProviderMap();

    @InterfaceC2653o0O0o00O
    void performNewIntents(IBinder iBinder, List list);

    @InterfaceC2664o0O0oO0O
    IInterface sPackageManager();

    @InterfaceC2664o0O0oO0O
    IInterface sPermissionManager();

    @InterfaceC2653o0O0o00O
    void sendActivityResult(IBinder iBinder, String str, int i, int i2, Intent intent);
}
