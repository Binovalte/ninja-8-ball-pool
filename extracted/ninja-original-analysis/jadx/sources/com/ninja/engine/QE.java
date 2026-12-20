package com.ninja.engine;

import android.content.Context;
import android.os.Build;
import android.os.UserManager;

/* JADX INFO: loaded from: classes.dex */
public class QE {

    @InterfaceC1300am(24)
    public static class OooO00o {
        public static boolean OooO00o(Context context) {
            return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
        }
    }

    public static boolean OooO00o(@InterfaceC1485da Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return OooO00o.OooO00o(context);
        }
        return true;
    }
}
