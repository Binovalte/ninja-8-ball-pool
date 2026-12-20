package com.ninja.engine;

import android.app.Activity;
import android.app.ActivityThread;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.o000Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public final class C2305o000Oo {
    public static final String OooO00o = "ActivityRecreator";
    public static final Class<?> OooO0O0;
    public static final Field OooO0OO;
    public static final Field OooO0Oo;
    public static final Method OooO0o;
    public static final Method OooO0o0;
    public static final Method OooO0oO;
    public static final Handler OooO0oo = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.ninja.engine.o000Oo$OooO00o */
    public class OooO00o implements Runnable {
        public final /* synthetic */ C2306OooO0Oo OooOOoo;
        public final /* synthetic */ Object OooOo00;

        public OooO00o(C2306OooO0Oo c2306OooO0Oo, Object obj) {
            this.OooOOoo = c2306OooO0Oo;
            this.OooOo00 = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.OooOOoo.OooO00o = this.OooOo00;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oo$OooO0O0 */
    public class OooO0O0 implements Runnable {
        public final /* synthetic */ Application OooOOoo;
        public final /* synthetic */ C2306OooO0Oo OooOo00;

        public OooO0O0(Application application, C2306OooO0Oo c2306OooO0Oo) {
            this.OooOOoo = application;
            this.OooOo00 = c2306OooO0Oo;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.OooOOoo.unregisterActivityLifecycleCallbacks(this.OooOo00);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oo$OooO0OO */
    public class OooO0OO implements Runnable {
        public final /* synthetic */ Object OooOOoo;
        public final /* synthetic */ Object OooOo00;

        public OooO0OO(Object obj, Object obj2) {
            this.OooOOoo = obj;
            this.OooOo00 = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = C2305o000Oo.OooO0o0;
                if (method != null) {
                    method.invoke(this.OooOOoo, this.OooOo00, Boolean.FALSE, "AppCompat recreation");
                } else {
                    C2305o000Oo.OooO0o.invoke(this.OooOOoo, this.OooOo00, Boolean.FALSE);
                }
            } catch (RuntimeException e) {
                if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                    throw e;
                }
            } catch (Throwable unused) {
            }
        }
    }

    static {
        Class<?> clsOooO00o = OooO00o();
        OooO0O0 = clsOooO00o;
        OooO0OO = OooO0O0();
        OooO0Oo = OooO0o();
        OooO0o0 = OooO0Oo(clsOooO00o);
        OooO0o = OooO0OO(clsOooO00o);
        OooO0oO = OooO0o0(clsOooO00o);
    }

    public static boolean OooO(@InterfaceC1485da Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (OooO0oO() && OooO0oO == null) {
            return false;
        }
        if (OooO0o == null && OooO0o0 == null) {
            return false;
        }
        try {
            Object obj2 = OooO0Oo.get(activity);
            if (obj2 == null || (obj = OooO0OO.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            C2306OooO0Oo c2306OooO0Oo = new C2306OooO0Oo(activity);
            application.registerActivityLifecycleCallbacks(c2306OooO0Oo);
            OooO0oo.post(new OooO00o(c2306OooO0Oo, obj2));
            try {
                if (OooO0oO()) {
                    Method method = OooO0oO;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                return true;
            } finally {
                OooO0oo.post(new OooO0O0(application, c2306OooO0Oo));
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    public static Class<?> OooO00o() {
        return ActivityThread.class;
    }

    public static Field OooO0O0() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Method OooO0OO(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Method OooO0Oo(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Field OooO0o() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Method OooO0o0(Class<?> cls) {
        if (OooO0oO() && cls != null) {
            try {
                Class<?> cls2 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls2, Configuration.class, Configuration.class, cls2, cls2);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static boolean OooO0oO() {
        int i = Build.VERSION.SDK_INT;
        return i == 26 || i == 27;
    }

    public static boolean OooO0oo(Object obj, int i, Activity activity) {
        try {
            Object obj2 = OooO0Oo.get(activity);
            if (obj2 == obj && activity.hashCode() == i) {
                OooO0oo.postAtFrontOfQueue(new OooO0OO(OooO0OO.get(activity), obj2));
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oo$OooO0Oo, reason: case insensitive filesystem */
    public static final class C2306OooO0Oo implements Application.ActivityLifecycleCallbacks {
        public Object OooO00o;
        public Activity OooO0O0;
        public final int OooO0OO;
        public boolean OooO0Oo = false;
        public boolean OooO0o0 = false;
        public boolean OooO0o = false;

        public C2306OooO0Oo(@InterfaceC1485da Activity activity) {
            this.OooO0O0 = activity;
            this.OooO0OO = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.OooO0O0 == activity) {
                this.OooO0O0 = null;
                this.OooO0o0 = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.OooO0o0 || this.OooO0o || this.OooO0Oo || !C2305o000Oo.OooO0oo(this.OooO00o, this.OooO0OO, activity)) {
                return;
            }
            this.OooO0o = true;
            this.OooO00o = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.OooO0O0 == activity) {
                this.OooO0Oo = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}
