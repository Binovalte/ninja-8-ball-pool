package com.ninja.engine;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.AttributeSet;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.Toolbar;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.ninja.engine.o00OoO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2443o00OoO0o {
    public static final boolean OooOOoo = false;

    @Deprecated
    public static final int OooOo = 0;
    public static final String OooOo00 = "AppCompatDelegate";
    public static final String OooOo0O = "androidx.appcompat.app.AppLocalesMetadataHolderService";
    public static final int OooOo0o = -1;
    public static final int OooOoO = 1;

    @Deprecated
    public static final int OooOoO0 = 0;
    public static final int OooOoOO = 2;
    public static final int OooOoo = -100;
    public static final int OooOoo0 = 3;
    public static final int Oooo0o = 109;
    public static final int Oooo0o0 = 108;
    public static final int Oooo0oO = 10;
    public static ExecutorC2444OooO0Oo OooOo0 = new ExecutorC2444OooO0Oo(new ExecutorC2445OooO0o0());
    public static int OooOooO = -100;
    public static oO0000OO OooOooo = null;
    public static oO0000OO Oooo000 = null;
    public static Boolean Oooo00O = null;
    public static boolean Oooo00o = false;
    public static final C2578o00ooooo<WeakReference<AbstractC2443o00OoO0o>> Oooo0 = new C2578o00ooooo<>();
    public static final Object Oooo0O0 = new Object();
    public static final Object Oooo0OO = new Object();

    /* JADX INFO: renamed from: com.ninja.engine.o00OoO0o$OooO00o */
    @InterfaceC1300am(24)
    public static class OooO00o {
        @InterfaceC3578oOOO0o0
        public static LocaleList OooO00o(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoO0o$OooO0O0 */
    @InterfaceC1300am(33)
    public static class OooO0O0 {
        @InterfaceC3578oOOO0o0
        public static LocaleList OooO00o(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        @InterfaceC3578oOOO0o0
        public static void OooO0O0(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoO0o$OooO0OO */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0OO {
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoO0o$OooO0Oo, reason: case insensitive filesystem */
    public static class ExecutorC2444OooO0Oo implements Executor {
        public final Executor OooOo0;
        public Runnable OooOo0O;
        public final Object OooOOoo = new Object();
        public final Queue<Runnable> OooOo00 = new ArrayDeque();

        public ExecutorC2444OooO0Oo(Executor executor) {
            this.OooOo0 = executor;
        }

        public final /* synthetic */ void OooO0O0(Runnable runnable) {
            try {
                runnable.run();
            } finally {
                OooO0OO();
            }
        }

        public void OooO0OO() {
            synchronized (this.OooOOoo) {
                try {
                    Runnable runnablePoll = this.OooOo00.poll();
                    this.OooOo0O = runnablePoll;
                    if (runnablePoll != null) {
                        this.OooOo0.execute(runnablePoll);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(final Runnable runnable) {
            synchronized (this.OooOOoo) {
                try {
                    this.OooOo00.add(new Runnable() { // from class: com.ninja.engine.o00OoO
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.OooOOoo.OooO0O0(runnable);
                        }
                    });
                    if (this.OooOo0O == null) {
                        OooO0OO();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoO0o$OooO0o0, reason: case insensitive filesystem */
    public static class ExecutorC2445OooO0o0 implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    public static void OooO() {
        synchronized (Oooo0O0) {
            try {
                Iterator<WeakReference<AbstractC2443o00OoO0o>> it = Oooo0.iterator();
                while (it.hasNext()) {
                    AbstractC2443o00OoO0o abstractC2443o00OoO0o = it.next().get();
                    if (abstractC2443o00OoO0o != null) {
                        abstractC2443o00OoO0o.OooO0oo();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void OooO0o0(@InterfaceC1485da AbstractC2443o00OoO0o abstractC2443o00OoO0o) {
        synchronized (Oooo0O0) {
            OoooOO0(abstractC2443o00OoO0o);
            Oooo0.add(new WeakReference<>(abstractC2443o00OoO0o));
        }
    }

    public static void OooOO0() {
        Iterator<WeakReference<AbstractC2443o00OoO0o>> it = Oooo0.iterator();
        while (it.hasNext()) {
            AbstractC2443o00OoO0o abstractC2443o00OoO0o = it.next().get();
            if (abstractC2443o00OoO0o != null) {
                abstractC2443o00OoO0o.OooO0oO();
            }
        }
    }

    @InterfaceC1485da
    public static AbstractC2443o00OoO0o OooOOO(@InterfaceC1485da Activity activity, @InterfaceC0711Ka InterfaceC2430o00Oo00 interfaceC2430o00Oo00) {
        return new LayoutInflaterFactory2C2447o00OoOO0(activity, interfaceC2430o00Oo00);
    }

    @InterfaceC1485da
    public static AbstractC2443o00OoO0o OooOOOO(@InterfaceC1485da Dialog dialog, @InterfaceC0711Ka InterfaceC2430o00Oo00 interfaceC2430o00Oo00) {
        return new LayoutInflaterFactory2C2447o00OoOO0(dialog, interfaceC2430o00Oo00);
    }

    @InterfaceC1485da
    public static AbstractC2443o00OoO0o OooOOOo(@InterfaceC1485da Context context, @InterfaceC1485da Activity activity, @InterfaceC0711Ka InterfaceC2430o00Oo00 interfaceC2430o00Oo00) {
        return new LayoutInflaterFactory2C2447o00OoOO0(context, activity, interfaceC2430o00Oo00);
    }

    @InterfaceC1485da
    public static AbstractC2443o00OoO0o OooOOo0(@InterfaceC1485da Context context, @InterfaceC1485da Window window, @InterfaceC0711Ka InterfaceC2430o00Oo00 interfaceC2430o00Oo00) {
        return new LayoutInflaterFactory2C2447o00OoOO0(context, window, interfaceC2430o00Oo00);
    }

    @InterfaceC1485da
    @InterfaceC2410o00OO0OO
    public static oO0000OO OooOo00() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object objOooOoO0 = OooOoO0();
            if (objOooOoO0 != null) {
                return oO0000OO.OooOOOO(OooO0O0.OooO00o(objOooOoO0));
            }
        } else {
            oO0000OO oo0000oo = OooOooo;
            if (oo0000oo != null) {
                return oo0000oo;
            }
        }
        return oO0000OO.OooO0oO();
    }

    public static int OooOo0O() {
        return OooOooO;
    }

    @InterfaceC1300am(33)
    public static Object OooOoO0() {
        Context contextOooOo0;
        Iterator<WeakReference<AbstractC2443o00OoO0o>> it = Oooo0.iterator();
        while (it.hasNext()) {
            AbstractC2443o00OoO0o abstractC2443o00OoO0o = it.next().get();
            if (abstractC2443o00OoO0o != null && (contextOooOo0 = abstractC2443o00OoO0o.OooOo0()) != null) {
                return contextOooOo0.getSystemService("locale");
            }
        }
        return null;
    }

    @InterfaceC0711Ka
    public static oO0000OO OooOoOO() {
        return OooOooo;
    }

    @InterfaceC0711Ka
    public static oO0000OO OooOoo0() {
        return Oooo000;
    }

    public static boolean Oooo00O(Context context) {
        if (Oooo00O == null) {
            try {
                Bundle bundle = ServiceC2540o00oOooO.OooO00o(context).metaData;
                if (bundle != null) {
                    Oooo00O = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Oooo00O = Boolean.FALSE;
            }
        }
        return Oooo00O.booleanValue();
    }

    public static boolean Oooo00o() {
        return NF.OooO0O0();
    }

    public static /* synthetic */ void Oooo0OO(Context context) {
        ooOO(context);
        Oooo00o = true;
    }

    public static void OoooO(@InterfaceC1485da AbstractC2443o00OoO0o abstractC2443o00OoO0o) {
        synchronized (Oooo0O0) {
            OoooOO0(abstractC2443o00OoO0o);
        }
    }

    public static void OoooOO0(@InterfaceC1485da AbstractC2443o00OoO0o abstractC2443o00OoO0o) {
        synchronized (Oooo0O0) {
            try {
                Iterator<WeakReference<AbstractC2443o00OoO0o>> it = Oooo0.iterator();
                while (it.hasNext()) {
                    AbstractC2443o00OoO0o abstractC2443o00OoO0o2 = it.next().get();
                    if (abstractC2443o00OoO0o2 == abstractC2443o00OoO0o || abstractC2443o00OoO0o2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @PH
    public static void OoooOOO() {
        OooOooo = null;
        Oooo000 = null;
    }

    public static void OoooOOo(@InterfaceC1485da oO0000OO oo0000oo) {
        Objects.requireNonNull(oo0000oo);
        if (Build.VERSION.SDK_INT >= 33) {
            Object objOooOoO0 = OooOoO0();
            if (objOooOoO0 != null) {
                OooO0O0.OooO0O0(objOooOoO0, OooO00o.OooO00o(oo0000oo.OooOOO0()));
                return;
            }
            return;
        }
        if (oo0000oo.equals(OooOooo)) {
            return;
        }
        synchronized (Oooo0O0) {
            OooOooo = oo0000oo;
            OooOO0();
        }
    }

    public static void OoooOo0(boolean z) {
        NF.OooO0OO(z);
    }

    public static void Ooooo0o(int i) {
        if ((i == -1 || i == 0 || i == 1 || i == 2 || i == 3) && OooOooO != i) {
            OooOooO = i;
            OooO();
        }
    }

    @PH
    public static void OooooOO(boolean z) {
        Oooo00O = Boolean.valueOf(z);
    }

    public static void o00O0O(final Context context) {
        if (Oooo00O(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (Oooo00o) {
                    return;
                }
                OooOo0.execute(new Runnable() { // from class: com.ninja.engine.o00OoO00
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2443o00OoO0o.Oooo0OO(context);
                    }
                });
                return;
            }
            synchronized (Oooo0OO) {
                try {
                    oO0000OO oo0000oo = OooOooo;
                    if (oo0000oo == null) {
                        if (Oooo000 == null) {
                            Oooo000 = oO0000OO.OooO0OO(C2532o00oOo0O.OooO0O0(context));
                        }
                        if (Oooo000.OooOO0()) {
                        } else {
                            OooOooo = Oooo000;
                        }
                    } else if (!oo0000oo.equals(Oooo000)) {
                        oO0000OO oo0000oo2 = OooOooo;
                        Oooo000 = oo0000oo2;
                        C2532o00oOo0O.OooO00o(context, oo0000oo2.OooOOO0());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void ooOO(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            ComponentName componentName = new ComponentName(context, OooOo0O);
            if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                if (OooOo00().OooOO0()) {
                    String strOooO0O0 = C2532o00oOo0O.OooO0O0(context);
                    Object systemService = context.getSystemService("locale");
                    if (systemService != null) {
                        OooO0O0.OooO0O0(systemService, OooO00o.OooO00o(strOooO0O0));
                    }
                }
                context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
            }
        }
    }

    public abstract void OooO0o(View view, ViewGroup.LayoutParams layoutParams);

    public boolean OooO0oO() {
        return false;
    }

    public abstract boolean OooO0oo();

    public void OooOO0O(final Context context) {
        OooOo0.execute(new Runnable() { // from class: com.ninja.engine.o00OoO0
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2443o00OoO0o.o00O0O(context);
            }
        });
    }

    @InterfaceC1485da
    @InterfaceC2877o0o000O0
    public Context OooOOO0(@InterfaceC1485da Context context) {
        OooOO0o(context);
        return context;
    }

    public abstract View OooOOo(@InterfaceC0711Ka View view, String str, @InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet);

    @InterfaceC0711Ka
    public abstract <T extends View> T OooOOoo(@InterfaceC4558ooOOOoO int i);

    public int OooOo() {
        return -100;
    }

    @InterfaceC0711Ka
    public Context OooOo0() {
        return null;
    }

    @InterfaceC0711Ka
    public abstract C2283o000O0o0.OooO0O0 OooOo0o();

    public abstract MenuInflater OooOoO();

    @InterfaceC0711Ka
    public abstract AbstractC2290o000OO0O OooOoo();

    public abstract boolean OooOooO(int i);

    public abstract void OooOooo();

    public abstract void Oooo();

    public abstract boolean Oooo0();

    public abstract void Oooo000();

    public abstract void Oooo0o(Bundle bundle);

    public abstract void Oooo0o0(Configuration configuration);

    public abstract void Oooo0oO();

    public abstract void Oooo0oo(Bundle bundle);

    public abstract void OoooO0();

    public abstract void OoooO00(Bundle bundle);

    public abstract void OoooO0O();

    public abstract void OoooOoO(@O00O00OO int i);

    public abstract void OoooOoo(View view);

    public abstract void Ooooo00(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void OooooO0(boolean z);

    public abstract void OooooOo(int i);

    public abstract void Oooooo(@InterfaceC0711Ka Toolbar toolbar);

    public abstract void Ooooooo(@InterfaceC0711Ka CharSequence charSequence);

    public abstract boolean o000oOoO(int i);

    @InterfaceC0711Ka
    public abstract AbstractC2274o000O o0OoOo0(@InterfaceC1485da AbstractC2274o000O.OooO00o oooO00o);

    @Deprecated
    public void OooOO0o(Context context) {
    }

    @InterfaceC1300am(33)
    @InterfaceC2877o0o000O0
    public void Oooooo0(@InterfaceC0711Ka OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public void OoooooO(@InterfaceC5439ww int i) {
    }
}
