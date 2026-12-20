package com.ninja.engine;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.IBinder;

/* JADX INFO: renamed from: com.ninja.engine.o00oOooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceC2540o00oOooO extends Service {

    /* JADX INFO: renamed from: com.ninja.engine.o00oOooO$OooO00o */
    @InterfaceC1300am(24)
    public static class OooO00o {
        @InterfaceC3578oOOO0o0
        public static int OooO00o() {
            return 512;
        }
    }

    @InterfaceC1485da
    public static ServiceInfo OooO00o(@InterfaceC1485da Context context) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) ServiceC2540o00oOooO.class), Build.VERSION.SDK_INT >= 24 ? OooO00o.OooO00o() | 128 : 640);
    }

    @Override // android.app.Service
    @InterfaceC1485da
    public IBinder onBind(@InterfaceC1485da Intent intent) {
        throw new UnsupportedOperationException();
    }
}
