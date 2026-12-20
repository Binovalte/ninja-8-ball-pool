package com.ninja.engine;

import android.annotation.SuppressLint;
import android.os.Build;
import android.telephony.TelephonyManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.hy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1787hy {
    public static Method OooO00o;
    public static Method OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.hy$OooO00o */
    @InterfaceC1300am(23)
    public static class OooO00o {
        @InterfaceC0711Ka
        @SuppressLint({"MissingPermission"})
        @InterfaceC1635fm("android.permission.READ_PHONE_STATE")
        public static String OooO00o(TelephonyManager telephonyManager, int i) {
            return telephonyManager.getDeviceId(i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.hy$OooO0O0 */
    @InterfaceC1300am(26)
    public static class OooO0O0 {
        @InterfaceC0711Ka
        @SuppressLint({"MissingPermission"})
        @InterfaceC1635fm("android.permission.READ_PHONE_STATE")
        public static String OooO00o(TelephonyManager telephonyManager) {
            return telephonyManager.getImei();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.hy$OooO0OO */
    @InterfaceC1300am(30)
    public static class OooO0OO {
        public static int OooO00o(TelephonyManager telephonyManager) {
            return telephonyManager.getSubscriptionId();
        }
    }

    @InterfaceC0711Ka
    @SuppressLint({"MissingPermission"})
    @InterfaceC1635fm("android.permission.READ_PHONE_STATE")
    public static String OooO00o(@InterfaceC1485da TelephonyManager telephonyManager) {
        int iOooO0O0;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            return OooO0O0.OooO00o(telephonyManager);
        }
        if (i < 22 || (iOooO0O0 = OooO0O0(telephonyManager)) == Integer.MAX_VALUE || iOooO0O0 == -1) {
            return telephonyManager.getDeviceId();
        }
        int iOooO00o = Fw.OooO00o(iOooO0O0);
        if (i >= 23) {
            return OooO00o.OooO00o(telephonyManager, iOooO00o);
        }
        try {
            if (OooO00o == null) {
                Method declaredMethod = TelephonyManager.class.getDeclaredMethod("getDeviceId", Integer.TYPE);
                OooO00o = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            return (String) OooO00o.invoke(telephonyManager, Integer.valueOf(iOooO00o));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    public static int OooO0O0(@InterfaceC1485da TelephonyManager telephonyManager) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            return OooO0OO.OooO00o(telephonyManager);
        }
        if (i < 22) {
            return Integer.MAX_VALUE;
        }
        try {
            if (OooO0O0 == null) {
                Method declaredMethod = TelephonyManager.class.getDeclaredMethod("getSubId", null);
                OooO0O0 = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            Integer num = (Integer) OooO0O0.invoke(telephonyManager, null);
            if (num == null || num.intValue() == -1) {
                return Integer.MAX_VALUE;
            }
            return num.intValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return Integer.MAX_VALUE;
        }
    }
}
