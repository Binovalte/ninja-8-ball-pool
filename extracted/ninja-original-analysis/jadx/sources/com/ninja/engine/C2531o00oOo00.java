package com.ninja.engine;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.ninja.engine.o00oOo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class C2531o00oOo00 {
    public static final String OooO00o = "android.support.AppLaunchChecker";
    public static final String OooO0O0 = "startedFromLauncher";

    @Deprecated
    public C2531o00oOo00() {
    }

    public static boolean OooO00o(@InterfaceC1485da Context context) {
        return context.getSharedPreferences(OooO00o, 0).getBoolean(OooO0O0, false);
    }

    public static void OooO0O0(@InterfaceC1485da Activity activity) {
        Intent intent;
        SharedPreferences sharedPreferences = activity.getSharedPreferences(OooO00o, 0);
        if (sharedPreferences.getBoolean(OooO0O0, false) || (intent = activity.getIntent()) == null || !"android.intent.action.MAIN".equals(intent.getAction())) {
            return;
        }
        if (intent.hasCategory("android.intent.category.LAUNCHER") || intent.hasCategory(C4672ooOoo0OO.OooO0o0)) {
            sharedPreferences.edit().putBoolean(OooO0O0, true).apply();
        }
    }
}
