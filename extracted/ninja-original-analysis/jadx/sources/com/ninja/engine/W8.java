package com.ninja.engine;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class W8 {
    public static final String OooO00o = "NavUtils";
    public static final String OooO0O0 = "android.support.PARENT_ACTIVITY";

    @InterfaceC0711Ka
    public static Intent OooO00o(@InterfaceC1485da Activity activity) {
        Intent parentActivityIntent = activity.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        String strOooO0Oo = OooO0Oo(activity);
        if (strOooO0Oo == null) {
            return null;
        }
        ComponentName componentName = new ComponentName(activity, strOooO0Oo);
        try {
            return OooO0o0(activity, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
        } catch (PackageManager.NameNotFoundException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append("getParentActivityIntent: bad parentActivityName '");
            sb.append(strOooO0Oo);
            sb.append("' in manifest");
            return null;
        }
    }

    @InterfaceC0711Ka
    public static Intent OooO0O0(@InterfaceC1485da Context context, @InterfaceC1485da ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strOooO0o0 = OooO0o0(context, componentName);
        if (strOooO0o0 == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strOooO0o0);
        return OooO0o0(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    @InterfaceC0711Ka
    public static Intent OooO0OO(@InterfaceC1485da Context context, @InterfaceC1485da Class<?> cls) throws PackageManager.NameNotFoundException {
        String strOooO0o0 = OooO0o0(context, new ComponentName(context, cls));
        if (strOooO0o0 == null) {
            return null;
        }
        ComponentName componentName = new ComponentName(context, strOooO0o0);
        return OooO0o0(context, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
    }

    @InterfaceC0711Ka
    public static String OooO0Oo(@InterfaceC1485da Activity activity) {
        try {
            return OooO0o0(activity, activity.getComponentName());
        } catch (PackageManager.NameNotFoundException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static void OooO0o(@InterfaceC1485da Activity activity) {
        Intent intentOooO00o = OooO00o(activity);
        if (intentOooO00o != null) {
            OooO0oO(activity, intentOooO00o);
            return;
        }
        throw new IllegalArgumentException("Activity " + activity.getClass().getSimpleName() + " does not have a parent activity name specified. (Did you forget to add the android.support.PARENT_ACTIVITY <meta-data>  element in your manifest?)");
    }

    @InterfaceC0711Ka
    public static String OooO0o0(@InterfaceC1485da Context context, @InterfaceC1485da ComponentName componentName) throws PackageManager.NameNotFoundException {
        int i;
        String string;
        PackageManager packageManager = context.getPackageManager();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            i = 269222528;
        } else {
            i = i2 >= 24 ? 787072 : 640;
        }
        ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, i);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString(OooO0O0)) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    @InterfaceC0698Jl(expression = "sourceActivity.navigateUpTo(upIntent)")
    @Deprecated
    public static void OooO0oO(@InterfaceC1485da Activity activity, @InterfaceC1485da Intent intent) {
        activity.navigateUpTo(intent);
    }

    @InterfaceC0698Jl(expression = "sourceActivity.shouldUpRecreateTask(targetIntent)")
    @Deprecated
    public static boolean OooO0oo(@InterfaceC1485da Activity activity, @InterfaceC1485da Intent intent) {
        return activity.shouldUpRecreateTask(intent);
    }
}
