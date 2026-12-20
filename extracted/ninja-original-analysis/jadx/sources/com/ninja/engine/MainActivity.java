package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity {

    @SuppressLint({"StaticFieldLeak"})
    public static Context OooO00o;
    public static SharedPreferences OooO0O0;

    static {
        System.loadLibrary("native-lib");
    }

    public static void OooO00o(Context context) {
        Context applicationContext = context.getApplicationContext();
        OooO00o = applicationContext;
        OooO0O0 = applicationContext.getSharedPreferences(oO000000.OooO00o, 0);
    }

    public static native String generateTokenKey();

    public static native String getApplicationInfo(int i);

    public static native String getURL(int i);
}
