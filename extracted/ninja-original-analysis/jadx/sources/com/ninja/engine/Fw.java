package com.ninja.engine;

import android.os.Build;
import android.telephony.SubscriptionManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(22)
public class Fw {
    public static Method OooO00o;

    @InterfaceC1300am(29)
    public static class OooO00o {
        public static int OooO00o(int i) {
            return SubscriptionManager.getSlotIndex(i);
        }
    }

    public static int OooO00o(int i) {
        if (i == -1) {
            return -1;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            return OooO00o.OooO00o(i);
        }
        try {
            if (OooO00o == null) {
                OooO00o = i2 >= 26 ? C3812oOo0o0oO.OooO00o().getDeclaredMethod("getSlotIndex", Integer.TYPE) : C3812oOo0o0oO.OooO00o().getDeclaredMethod("getSlotId", Integer.TYPE);
                OooO00o.setAccessible(true);
            }
            Integer num = (Integer) OooO00o.invoke(null, Integer.valueOf(i));
            if (num != null) {
                return num.intValue();
            }
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return -1;
    }
}
