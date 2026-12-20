package com.ninja.engine;

import android.app.ActivityThread;
import android.app.Application;
import android.content.Context;
import android.os.IBinder;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.oQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.Service")
public interface InterfaceC4009oQ {
    @InterfaceC2654o0O0o00o
    Method _check_attach(Context context, @InterfaceC4761oooOO0(ActivityThread.class) Object obj, String str, IBinder iBinder, Application application, Object obj2);

    Void attach(Context context, @InterfaceC4761oooOO0(ActivityThread.class) Object obj, String str, IBinder iBinder, Application application, Object obj2);
}
