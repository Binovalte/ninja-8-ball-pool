package com.ninja.engine;

import android.app.Activity;
import android.app.Application;
import android.app.UiModeManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.o0oooooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3127o0oooooo {
    public static final float OooO00o = 0.33333334f;
    public static final float OooO0O0 = 0.6666667f;

    public static void OooO00o(@InterfaceC1485da Application application, @InterfaceC1485da C2225o c2225o) {
        if (OooO0Oo()) {
            application.registerActivityLifecycleCallbacks(new OooO00o(c2225o));
        }
    }

    public static void OooO0O0(@InterfaceC1485da Activity activity, @InterfaceC1485da C2225o c2225o) {
        int iOooO0OO;
        if (OooO0Oo() && (iOooO0OO = OooO0OO(activity, c2225o)) != 0) {
            Sy.OooO00o(activity, iOooO0OO);
        }
    }

    public static int OooO0OO(Context context, C2225o c2225o) {
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        if (OooO0Oo() && uiModeManager != null) {
            float contrast = uiModeManager.getContrast();
            int iOooO0O0 = c2225o.OooO0O0();
            int iOooO00o = c2225o.OooO00o();
            if (contrast >= 0.6666667f) {
                return iOooO00o == 0 ? iOooO0O0 : iOooO00o;
            }
            if (contrast >= 0.33333334f) {
                return iOooO0O0 == 0 ? iOooO00o : iOooO0O0;
            }
        }
        return 0;
    }

    @InterfaceC3028o0oo0000(api = 34)
    public static boolean OooO0Oo() {
        return Build.VERSION.SDK_INT >= 34;
    }

    @InterfaceC1485da
    public static Context OooO0o0(@InterfaceC1485da Context context, @InterfaceC1485da C2225o c2225o) {
        int iOooO0OO;
        return (OooO0Oo() && (iOooO0OO = OooO0OO(context, c2225o)) != 0) ? new ContextThemeWrapper(context, iOooO0OO) : context;
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oooooo$OooO00o */
    @InterfaceC1300am(34)
    public static class OooO00o implements Application.ActivityLifecycleCallbacks {
        public final Set<Activity> OooO00o = new LinkedHashSet();
        public final C2225o OooO0O0;

        @InterfaceC0711Ka
        public UiModeManager.ContrastChangeListener OooO0OO;

        /* JADX INFO: renamed from: com.ninja.engine.o0oooooo$OooO00o$OooO00o, reason: collision with other inner class name */
        public class C0095OooO00o implements UiModeManager.ContrastChangeListener {
            public C0095OooO00o() {
            }

            @Override // android.app.UiModeManager.ContrastChangeListener
            public void onContrastChanged(float f) {
                Iterator it = OooO00o.this.OooO00o.iterator();
                while (it.hasNext()) {
                    ((Activity) it.next()).recreate();
                }
            }
        }

        public OooO00o(C2225o c2225o) {
            this.OooO0O0 = c2225o;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@InterfaceC1485da Activity activity) {
            this.OooO00o.remove(activity);
            UiModeManager uiModeManager = (UiModeManager) activity.getSystemService("uimode");
            if (uiModeManager == null || this.OooO0OO == null || !this.OooO00o.isEmpty()) {
                return;
            }
            uiModeManager.removeContrastChangeListener(this.OooO0OO);
            this.OooO0OO = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(@InterfaceC1485da Activity activity, @InterfaceC0711Ka Bundle bundle) {
            UiModeManager uiModeManager = (UiModeManager) activity.getSystemService("uimode");
            if (uiModeManager != null && this.OooO00o.isEmpty() && this.OooO0OO == null) {
                this.OooO0OO = new C0095OooO00o();
                uiModeManager.addContrastChangeListener(C3284oO0O0oO.OooOOOO(activity.getApplicationContext()), this.OooO0OO);
            }
            this.OooO00o.add(activity);
            if (uiModeManager != null) {
                C3127o0oooooo.OooO0O0(activity, this.OooO0O0);
            }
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
