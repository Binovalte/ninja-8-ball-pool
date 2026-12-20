package com.ninja.engine;

import android.app.Application;
import android.app.IServiceConnection;
import android.app.Instrumentation;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IIntentReceiver;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.os.Handler;
import android.os.IInterface;
import java.io.File;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("android.app.LoadedApk")
public interface BQ {

    @InterfaceC2648o0O0Oooo("android.app.LoadedApk$ReceiverDispatcher")
    public interface OooO00o {

        /* JADX INFO: renamed from: com.ninja.engine.BQ$OooO00o$OooO00o, reason: collision with other inner class name */
        @InterfaceC2648o0O0Oooo("android.app.LoadedApk$ReceiverDispatcher$InnerReceiver")
        public interface InterfaceC0064OooO00o {
            @InterfaceC2644o0O0OoOo
            WeakReference<?> mDispatcher();
        }

        @InterfaceC2653o0O0o00O
        IInterface getIIntentReceiver();

        @InterfaceC2644o0O0OoOo
        IIntentReceiver mIIntentReceiver();

        @InterfaceC2644o0O0OoOo
        BroadcastReceiver mReceiver();
    }

    @InterfaceC2648o0O0Oooo("android.app.LoadedApk$ServiceDispatcher")
    public interface OooO0O0 {

        @InterfaceC2648o0O0Oooo("android.app.LoadedApk$ServiceDispatcher$InnerConnection")
        public interface OooO00o {
            @InterfaceC2644o0O0OoOo
            WeakReference<?> mDispatcher();
        }

        @InterfaceC2644o0O0OoOo
        ServiceConnection mConnection();

        @InterfaceC2644o0O0OoOo
        Context mContext();
    }

    @InterfaceC2653o0O0o00O
    IServiceConnection forgetServiceDispatcher(Context context, ServiceConnection serviceConnection);

    @InterfaceC2653o0O0o00O
    ClassLoader getClassLoader();

    @InterfaceC2653o0O0o00O
    Object getResources();

    @InterfaceC2653o0O0o00O
    IServiceConnection getServiceDispatcher(ServiceConnection serviceConnection, Context context, Handler handler, int i);

    @InterfaceC2644o0O0OoOo
    Application mApplication();

    @InterfaceC2644o0O0OoOo
    ApplicationInfo mApplicationInfo();

    @InterfaceC2644o0O0OoOo
    File mCredentialProtectedDataDirFile();

    @InterfaceC2644o0O0OoOo
    String mDataDir();

    @InterfaceC2644o0O0OoOo
    File mDataDirFile();

    @InterfaceC2644o0O0OoOo
    File mDeviceProtectedDataDirFile();

    @InterfaceC2644o0O0OoOo
    String mLibDir();

    @InterfaceC2644o0O0OoOo
    boolean mPackageName();

    @InterfaceC2644o0O0OoOo
    boolean mSecurityViolation();

    @InterfaceC2653o0O0o00O
    Application makeApplication(boolean z, Instrumentation instrumentation);
}
