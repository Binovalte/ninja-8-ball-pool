package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.ninja.engine.bd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1351bd {

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static final String OooO00o = "PackageManagerCompat";

    @SuppressLint({"ActionValue"})
    public static final String OooO0O0 = "android.intent.action.AUTO_REVOKE_PERMISSIONS";

    /* JADX INFO: renamed from: com.ninja.engine.bd$OooO00o */
    @InterfaceC1300am(30)
    public static class OooO00o {
        public static boolean OooO00o(@InterfaceC1485da Context context) {
            return !context.getPackageManager().isAutoRevokeWhitelisted();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.bd$OooO0O0 */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0O0 {
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static boolean OooO00o(@InterfaceC1485da PackageManager packageManager) {
        int i = Build.VERSION.SDK_INT;
        return (i >= 30) || ((i >= 23 && i < 30) && (OooO0O0(packageManager) != null));
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC0711Ka
    public static String OooO0O0(@InterfaceC1485da PackageManager packageManager) {
        String str = null;
        Iterator<ResolveInfo> it = packageManager.queryIntentActivities(new Intent(OooO0O0).setData(Uri.fromParts("package", "com.example", null)), 0).iterator();
        while (it.hasNext()) {
            String str2 = it.next().activityInfo.packageName;
            if (packageManager.checkPermission("android.permission.PACKAGE_VERIFICATION_AGENT", str2) == 0) {
                if (str != null) {
                    return str;
                }
                str = str2;
            }
        }
        return str;
    }

    @InterfaceC1485da
    public static o0OOO000<Integer> OooO0OO(@InterfaceC1485da Context context) {
        int iValueOf;
        C5305um<Integer> c5305umOooOo0O = C5305um.OooOo0O();
        if (!QE.OooO00o(context)) {
            c5305umOooOo0O.OooOOo0(0);
            return c5305umOooOo0O;
        }
        if (!OooO00o(context.getPackageManager())) {
            c5305umOooOo0O.OooOOo0(1);
            return c5305umOooOo0O;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        if (i < 30) {
            c5305umOooOo0O.OooOOo0(0);
            return c5305umOooOo0O;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            if (OooO00o.OooO00o(context)) {
                iValueOf = Integer.valueOf(i >= 31 ? 5 : 4);
            } else {
                iValueOf = 2;
            }
            c5305umOooOo0O.OooOOo0(iValueOf);
            return c5305umOooOo0O;
        }
        if (i2 == 30) {
            c5305umOooOo0O.OooOOo0(Integer.valueOf(OooO00o.OooO00o(context) ? 4 : 2));
            return c5305umOooOo0O;
        }
        final ServiceConnectionC5594zE serviceConnectionC5594zE = new ServiceConnectionC5594zE(context);
        c5305umOooOo0O.OooO0OO(new Runnable() { // from class: com.ninja.engine.ad
            @Override // java.lang.Runnable
            public final void run() {
                serviceConnectionC5594zE.OooO0O0();
            }
        }, Executors.newSingleThreadExecutor());
        serviceConnectionC5594zE.OooO00o(c5305umOooOo0O);
        return c5305umOooOo0O;
    }
}
