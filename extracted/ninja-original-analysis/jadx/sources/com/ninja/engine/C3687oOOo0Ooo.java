package com.ninja.engine;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.app.UiModeManager;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.oOOo0Ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3687oOOo0Ooo {
    public static final int[] OooO00o = {C1293ak.OooO0OO.o0O000O};
    public static final OooO0OO OooO0O0;

    @SuppressLint({"PrivateApi"})
    public static final OooO0OO OooO0OO;
    public static final Map<String, OooO0OO> OooO0Oo;
    public static final int OooO0o = 0;
    public static final Map<String, OooO0OO> OooO0o0;
    public static final String OooO0oO;

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0Ooo$OooO00o */
    public class OooO00o implements OooO0OO {
        @Override // com.ninja.engine.C3687oOOo0Ooo.OooO0OO
        public boolean OooO00o() {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0Ooo$OooO0O0 */
    public class OooO0O0 implements OooO0OO {
        public Long OooO00o;

        @Override // com.ninja.engine.C3687oOOo0Ooo.OooO0OO
        public boolean OooO00o() {
            if (this.OooO00o == null) {
                try {
                    Method declaredMethod = Build.class.getDeclaredMethod("getLong", String.class);
                    declaredMethod.setAccessible(true);
                    Long l = (Long) declaredMethod.invoke(null, "ro.build.version.oneui");
                    l.longValue();
                    this.OooO00o = l;
                } catch (Exception unused) {
                    this.OooO00o = -1L;
                }
            }
            return this.OooO00o.longValue() >= 40100;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0Ooo$OooO0OO */
    public interface OooO0OO {
        boolean OooO00o();
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0Ooo$OooO0o */
    public interface OooO0o {
        boolean OooO00o(@InterfaceC1485da Activity activity, @InterfaceC5439ww int i);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0Ooo$OooO0o0, reason: case insensitive filesystem */
    public interface InterfaceC3689OooO0o0 {
        void OooO00o(@InterfaceC1485da Activity activity);
    }

    static {
        OooO00o oooO00o = new OooO00o();
        OooO0O0 = oooO00o;
        OooO0O0 oooO0O0 = new OooO0O0();
        OooO0OO = oooO0O0;
        HashMap map = new HashMap();
        map.put("fcnt", oooO00o);
        map.put("google", oooO00o);
        map.put("hmd global", oooO00o);
        map.put("infinix", oooO00o);
        map.put("infinix mobility limited", oooO00o);
        map.put("itel", oooO00o);
        map.put("kyocera", oooO00o);
        map.put("lenovo", oooO00o);
        map.put(C5510y0.OooO00o, oooO00o);
        map.put(C5510y0.OooO0OO, oooO00o);
        map.put("motorola", oooO00o);
        map.put("nothing", oooO00o);
        map.put("oneplus", oooO00o);
        map.put("oppo", oooO00o);
        map.put("realme", oooO00o);
        map.put("robolectric", oooO00o);
        map.put(C5510y0.OooO0O0, oooO0O0);
        map.put("sharp", oooO00o);
        map.put("shift", oooO00o);
        map.put("sony", oooO00o);
        map.put("tcl", oooO00o);
        map.put("tecno", oooO00o);
        map.put("tecno mobile limited", oooO00o);
        map.put("vivo", oooO00o);
        map.put("wingtech", oooO00o);
        map.put("xiaomi", oooO00o);
        OooO0Oo = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("asus", oooO00o);
        map2.put("jio", oooO00o);
        OooO0o0 = Collections.unmodifiableMap(map2);
        OooO0oO = C3687oOOo0Ooo.class.getSimpleName();
    }

    public static void OooO(@InterfaceC1485da Activity activity) {
        OooOO0(activity, new C3691oOOo0o0.OooO0OO().OooO0o());
    }

    @Deprecated
    public static void OooO00o(@InterfaceC1485da Activity activity) {
        OooO(activity);
    }

    @Deprecated
    public static void OooO0O0(@InterfaceC1485da Activity activity, @InterfaceC5439ww int i) {
        OooOO0(activity, new C3691oOOo0o0.OooO0OO().OooOO0O(i).OooO0o());
    }

    @Deprecated
    public static void OooO0OO(@InterfaceC1485da Activity activity, @InterfaceC1485da OooO0o oooO0o) {
        OooOO0(activity, new C3691oOOo0o0.OooO0OO().OooOO0(oooO0o).OooO0o());
    }

    public static void OooO0Oo(@InterfaceC1485da Application application) {
        OooO0oo(application, new C3691oOOo0o0.OooO0OO().OooO0o());
    }

    @Deprecated
    public static void OooO0o(@InterfaceC1485da Application application, @InterfaceC5439ww int i, @InterfaceC1485da OooO0o oooO0o) {
        OooO0oo(application, new C3691oOOo0o0.OooO0OO().OooOO0O(i).OooOO0(oooO0o).OooO0o());
    }

    @Deprecated
    public static void OooO0o0(@InterfaceC1485da Application application, @InterfaceC5439ww int i) {
        OooO0oo(application, new C3691oOOo0o0.OooO0OO().OooOO0O(i).OooO0o());
    }

    @Deprecated
    public static void OooO0oO(@InterfaceC1485da Application application, @InterfaceC1485da OooO0o oooO0o) {
        OooO0oo(application, new C3691oOOo0o0.OooO0OO().OooOO0(oooO0o).OooO0o());
    }

    public static void OooO0oo(@InterfaceC1485da Application application, @InterfaceC1485da C3691oOOo0o0 c3691oOOo0o0) {
        application.registerActivityLifecycleCallbacks(new C3688OooO0Oo(c3691oOOo0o0));
    }

    public static void OooOO0(@InterfaceC1485da Activity activity, @InterfaceC1485da C3691oOOo0o0 c3691oOOo0o0) {
        int iOooOO0O;
        if (OooOOO0()) {
            if (c3691oOOo0o0.OooO0Oo() == null) {
                iOooOO0O = c3691oOOo0o0.OooO0oO() == 0 ? OooOO0O(activity, OooO00o) : c3691oOOo0o0.OooO0oO();
            } else {
                iOooOO0O = 0;
            }
            if (c3691oOOo0o0.OooO0o().OooO00o(activity, iOooOO0O)) {
                if (c3691oOOo0o0.OooO0Oo() != null) {
                    C0559Eo c0559Eo = new C0559Eo(C4432ooO0O000.OooO0O0(c3691oOOo0o0.OooO0Oo().intValue()), !H1.OooOOo(activity), OooOO0o(activity));
                    InterfaceC3170oO000Ooo interfaceC3170oO000OooOooO00o = C3313oO0OOo0O.OooO00o();
                    if (interfaceC3170oO000OooOooO00o == null || !interfaceC3170oO000OooOooO00o.OooO0O0(activity, G1.OooO00o(c0559Eo))) {
                        return;
                    }
                } else {
                    Sy.OooO00o(activity, iOooOO0O);
                }
                c3691oOOo0o0.OooO0o0().OooO00o(activity);
            }
        }
    }

    public static int OooOO0O(@InterfaceC1485da Context context, int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static float OooOO0o(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        if (uiModeManager == null || Build.VERSION.SDK_INT < 34) {
            return 0.0f;
        }
        return uiModeManager.getContrast();
    }

    @InterfaceC1485da
    public static Context OooOOO(@InterfaceC1485da Context context) {
        return OooOOOO(context, 0);
    }

    @InterfaceC3028o0oo0000(api = 31)
    @SuppressLint({"DefaultLocale"})
    public static boolean OooOOO0() {
        if (Build.VERSION.SDK_INT < 31) {
            return false;
        }
        if (C2802o0Oo0oO0.OooOO0O()) {
            return true;
        }
        Map<String, OooO0OO> map = OooO0Oo;
        String str = Build.MANUFACTURER;
        Locale locale = Locale.ROOT;
        OooO0OO oooO0OO = map.get(str.toLowerCase(locale));
        if (oooO0OO == null) {
            oooO0OO = OooO0o0.get(Build.BRAND.toLowerCase(locale));
        }
        return oooO0OO != null && oooO0OO.OooO00o();
    }

    @InterfaceC1485da
    public static Context OooOOOO(@InterfaceC1485da Context context, @InterfaceC5439ww int i) {
        return OooOOOo(context, new C3691oOOo0o0.OooO0OO().OooOO0O(i).OooO0o());
    }

    @InterfaceC1485da
    public static Context OooOOOo(@InterfaceC1485da Context context, @InterfaceC1485da C3691oOOo0o0 c3691oOOo0o0) {
        if (!OooOOO0()) {
            return context;
        }
        int iOooO0oO = c3691oOOo0o0.OooO0oO();
        if (iOooO0oO == 0) {
            iOooO0oO = OooOO0O(context, OooO00o);
        }
        if (iOooO0oO == 0) {
            return context;
        }
        if (c3691oOOo0o0.OooO0Oo() != null) {
            C0559Eo c0559Eo = new C0559Eo(C4432ooO0O000.OooO0O0(c3691oOOo0o0.OooO0Oo().intValue()), !H1.OooOOo(context), OooOO0o(context));
            InterfaceC3170oO000Ooo interfaceC3170oO000OooOooO00o = C3313oO0OOo0O.OooO00o();
            if (interfaceC3170oO000OooOooO00o != null) {
                return interfaceC3170oO000OooOooO00o.OooO00o(context, G1.OooO00o(c0559Eo));
            }
        }
        return new ContextThemeWrapper(context, iOooO0oO);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0Ooo$OooO0Oo, reason: case insensitive filesystem */
    public static class C3688OooO0Oo implements Application.ActivityLifecycleCallbacks {
        public final C3691oOOo0o0 OooO00o;

        public C3688OooO0Oo(@InterfaceC1485da C3691oOOo0o0 c3691oOOo0o0) {
            this.OooO00o = c3691oOOo0o0;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(@InterfaceC1485da Activity activity, @InterfaceC0711Ka Bundle bundle) {
            C3687oOOo0Ooo.OooOO0(activity, this.OooO00o);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@InterfaceC1485da Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@InterfaceC1485da Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@InterfaceC1485da Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@InterfaceC1485da Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@InterfaceC1485da Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@InterfaceC1485da Activity activity, @InterfaceC0711Ka Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@InterfaceC1485da Activity activity, @InterfaceC1485da Bundle bundle) {
        }
    }
}
