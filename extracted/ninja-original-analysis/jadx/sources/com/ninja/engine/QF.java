package com.ninja.engine;

import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class QF {
    public static Map<VelocityTracker, RF> OooO00o = Collections.synchronizedMap(new WeakHashMap());

    @InterfaceC1300am(34)
    public static class OooO00o {
        public static float OooO00o(VelocityTracker velocityTracker, int i) {
            return velocityTracker.getAxisVelocity(i);
        }

        public static float OooO0O0(VelocityTracker velocityTracker, int i, int i2) {
            return velocityTracker.getAxisVelocity(i, i2);
        }

        public static boolean OooO0OO(VelocityTracker velocityTracker, int i) {
            return velocityTracker.isAxisSupported(i);
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0O0 {
    }

    @InterfaceC0698Jl(expression = "tracker.getYVelocity(pointerId)")
    @Deprecated
    public static float OooO(VelocityTracker velocityTracker, int i) {
        return velocityTracker.getYVelocity(i);
    }

    public static void OooO00o(@InterfaceC1485da VelocityTracker velocityTracker, @InterfaceC1485da MotionEvent motionEvent) {
        velocityTracker.addMovement(motionEvent);
        if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
            if (!OooO00o.containsKey(velocityTracker)) {
                OooO00o.put(velocityTracker, new RF());
            }
            OooO00o.get(velocityTracker).OooO00o(motionEvent);
        }
    }

    public static void OooO0O0(@InterfaceC1485da VelocityTracker velocityTracker) {
        velocityTracker.clear();
        OooOO0o(velocityTracker);
    }

    public static void OooO0OO(@InterfaceC1485da VelocityTracker velocityTracker, int i) {
        OooO0Oo(velocityTracker, i, Float.MAX_VALUE);
    }

    public static void OooO0Oo(@InterfaceC1485da VelocityTracker velocityTracker, int i, float f) {
        velocityTracker.computeCurrentVelocity(i, f);
        RF rfOooO0oO = OooO0oO(velocityTracker);
        if (rfOooO0oO != null) {
            rfOooO0oO.OooO0Oo(i, f);
        }
    }

    public static float OooO0o(@InterfaceC1485da VelocityTracker velocityTracker, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 34) {
            return OooO00o.OooO0O0(velocityTracker, i, i2);
        }
        if (i == 0) {
            return velocityTracker.getXVelocity(i2);
        }
        if (i == 1) {
            return velocityTracker.getYVelocity(i2);
        }
        return 0.0f;
    }

    public static float OooO0o0(@InterfaceC1485da VelocityTracker velocityTracker, int i) {
        if (Build.VERSION.SDK_INT >= 34) {
            return OooO00o.OooO00o(velocityTracker, i);
        }
        if (i == 0) {
            return velocityTracker.getXVelocity();
        }
        if (i == 1) {
            return velocityTracker.getYVelocity();
        }
        RF rfOooO0oO = OooO0oO(velocityTracker);
        if (rfOooO0oO != null) {
            return rfOooO0oO.OooO0o0(i);
        }
        return 0.0f;
    }

    @InterfaceC0711Ka
    public static RF OooO0oO(VelocityTracker velocityTracker) {
        return OooO00o.get(velocityTracker);
    }

    @InterfaceC0698Jl(expression = "tracker.getXVelocity(pointerId)")
    @Deprecated
    public static float OooO0oo(VelocityTracker velocityTracker, int i) {
        return velocityTracker.getXVelocity(i);
    }

    public static boolean OooOO0(@InterfaceC1485da VelocityTracker velocityTracker, int i) {
        if (Build.VERSION.SDK_INT >= 34) {
            return OooO00o.OooO0OO(velocityTracker, i);
        }
        return i == 26 || i == 0 || i == 1;
    }

    public static void OooOO0O(@InterfaceC1485da VelocityTracker velocityTracker) {
        velocityTracker.recycle();
        OooOO0o(velocityTracker);
    }

    public static void OooOO0o(VelocityTracker velocityTracker) {
        OooO00o.remove(velocityTracker);
    }
}
