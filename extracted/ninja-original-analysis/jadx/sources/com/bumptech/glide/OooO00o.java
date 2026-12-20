package com.bumptech.glide;

import android.app.Activity;
import android.app.Fragment;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import com.ninja.engine.AbstractC2528o00oOOo0;
import com.ninja.engine.AbstractC5150sB;
import com.ninja.engine.ActivityC4194oo0O0000;
import com.ninja.engine.C0622Hg;
import com.ninja.engine.C1133Vl;
import com.ninja.engine.C1465dF;
import com.ninja.engine.C1760hh;
import com.ninja.engine.C2733o0OOOo;
import com.ninja.engine.C3587oOOOO;
import com.ninja.engine.C3784oOo00OO;
import com.ninja.engine.C4420ooO00o0O;
import com.ninja.engine.C4597ooOOooO0;
import com.ninja.engine.C5302ul;
import com.ninja.engine.C5444x0;
import com.ninja.engine.ComponentCallbacks2C1054Sl;
import com.ninja.engine.EnumC3454oO0ooooo;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1008Rl;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2573o00oooOO;
import com.ninja.engine.InterfaceC2734o0OOOo0;
import com.ninja.engine.InterfaceC4323oo0o0OoO;
import com.ninja.engine.InterfaceC4385oo0ooo;
import com.ninja.engine.Nx;
import com.ninja.engine.PH;
import com.ninja.engine.T5;
import com.ninja.engine.V5;
import com.ninja.engine.oO0OOO0O;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class OooO00o implements ComponentCallbacks2 {
    public static final String OooOooO = "image_manager_disk_cache";
    public static final String OooOooo = "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).";
    public static final String Oooo000 = "Glide";

    @InterfaceC4385oo0ooo("Glide.class")
    public static volatile OooO00o Oooo00O;
    public static volatile boolean Oooo00o;
    public final C3784oOo00OO OooOOoo;
    public final com.bumptech.glide.manager.OooO0O0 OooOo;
    public final T5 OooOo0;
    public final InterfaceC2734o0OOOo0 OooOo00;
    public final OooO0OO OooOo0O;
    public final InterfaceC2573o00oooOO OooOo0o;
    public final oO0OOO0O OooOoO0;
    public final InterfaceC0038OooO00o OooOoOO;

    @InterfaceC4385oo0ooo("this")
    @InterfaceC0711Ka
    public C2733o0OOOo OooOoo;

    @InterfaceC4385oo0ooo("managers")
    public final List<ComponentCallbacks2C1054Sl> OooOoO = new ArrayList();
    public V5 OooOoo0 = V5.NORMAL;

    /* JADX INFO: renamed from: com.bumptech.glide.OooO00o$OooO00o, reason: collision with other inner class name */
    public interface InterfaceC0038OooO00o {
        @InterfaceC1485da
        C1133Vl OooO00o();
    }

    public OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da C3784oOo00OO c3784oOo00OO, @InterfaceC1485da T5 t5, @InterfaceC1485da InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, @InterfaceC1485da InterfaceC2573o00oooOO interfaceC2573o00oooOO, @InterfaceC1485da com.bumptech.glide.manager.OooO0O0 oooO0O0, @InterfaceC1485da oO0OOO0O oo0ooo0o, int i, @InterfaceC1485da InterfaceC0038OooO00o interfaceC0038OooO00o, @InterfaceC1485da Map<Class<?>, AbstractC5150sB<?, ?>> map, @InterfaceC1485da List<InterfaceC1008Rl<Object>> list, @InterfaceC1485da List<InterfaceC4323oo0o0OoO> list2, @InterfaceC0711Ka AbstractC2528o00oOOo0 abstractC2528o00oOOo0, @InterfaceC1485da C0349OooO0Oo c0349OooO0Oo) {
        this.OooOOoo = c3784oOo00OO;
        this.OooOo00 = interfaceC2734o0OOOo0;
        this.OooOo0o = interfaceC2573o00oooOO;
        this.OooOo0 = t5;
        this.OooOo = oooO0O0;
        this.OooOoO0 = oo0ooo0o;
        this.OooOoOO = interfaceC0038OooO00o;
        this.OooOo0O = new OooO0OO(context, interfaceC2573o00oooOO, C0350OooO0o0.OooO0Oo(this, list2, abstractC2528o00oOOo0), new C4597ooOOooO0(), interfaceC0038OooO00o, map, list, c3784oOo00OO, c0349OooO0Oo, i);
    }

    @PH
    @InterfaceC4385oo0ooo("Glide.class")
    public static void OooO00o(@InterfaceC1485da Context context, @InterfaceC0711Ka GeneratedAppGlideModule generatedAppGlideModule) {
        if (Oooo00o) {
            throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
        }
        Oooo00o = true;
        try {
            OooOOoo(context, generatedAppGlideModule);
        } finally {
            Oooo00o = false;
        }
    }

    @PH
    public static void OooO0Oo() {
        C4420ooO00o0O.OooO0OO().OooO();
    }

    @InterfaceC0711Ka
    public static GeneratedAppGlideModule OooO0o(Context context) {
        try {
            return (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            Log.isLoggable("Glide", 5);
            return null;
        } catch (IllegalAccessException e) {
            e = e;
            OooOoOO(e);
            return null;
        } catch (InstantiationException e2) {
            e = e2;
            OooOoOO(e);
            return null;
        } catch (NoSuchMethodException e3) {
            e = e3;
            OooOoOO(e);
            return null;
        } catch (InvocationTargetException e4) {
            e = e4;
            OooOoOO(e);
            return null;
        }
    }

    @InterfaceC1485da
    public static OooO00o OooO0o0(@InterfaceC1485da Context context) {
        if (Oooo00O == null) {
            GeneratedAppGlideModule generatedAppGlideModuleOooO0o = OooO0o(context.getApplicationContext());
            synchronized (OooO00o.class) {
                try {
                    if (Oooo00O == null) {
                        OooO00o(context, generatedAppGlideModuleOooO0o);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Oooo00O;
    }

    @InterfaceC0711Ka
    public static File OooOO0o(@InterfaceC1485da Context context) {
        return OooOOO0(context, "image_manager_disk_cache");
    }

    @InterfaceC0711Ka
    public static File OooOOO0(@InterfaceC1485da Context context, @InterfaceC1485da String str) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            Log.isLoggable("Glide", 6);
            return null;
        }
        File file = new File(cacheDir, str);
        if (file.isDirectory() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    @InterfaceC1485da
    public static com.bumptech.glide.manager.OooO0O0 OooOOOo(@InterfaceC0711Ka Context context) {
        C1760hh.OooO0o(context, OooOooo);
        return OooO0o0(context).OooOOOO();
    }

    @PH
    @Deprecated
    public static synchronized void OooOOo(OooO00o oooO00o) {
        try {
            if (Oooo00O != null) {
                OooOoO();
            }
            Oooo00O = oooO00o;
        } catch (Throwable th) {
            throw th;
        }
    }

    @PH
    public static void OooOOo0(@InterfaceC1485da Context context, @InterfaceC1485da OooO0O0 oooO0O0) {
        GeneratedAppGlideModule generatedAppGlideModuleOooO0o = OooO0o(context);
        synchronized (OooO00o.class) {
            try {
                if (Oooo00O != null) {
                    OooOoO();
                }
                OooOo00(context, oooO0O0, generatedAppGlideModuleOooO0o);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @InterfaceC4385oo0ooo("Glide.class")
    public static void OooOOoo(@InterfaceC1485da Context context, @InterfaceC0711Ka GeneratedAppGlideModule generatedAppGlideModule) {
        OooOo00(context, new OooO0O0(), generatedAppGlideModule);
    }

    @PH
    public static synchronized boolean OooOo0() {
        return Oooo00O != null;
    }

    @InterfaceC4385oo0ooo("Glide.class")
    public static void OooOo00(@InterfaceC1485da Context context, @InterfaceC1485da OooO0O0 oooO0O0, @InterfaceC0711Ka GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<InterfaceC4323oo0o0OoO> listEmptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.OooO0OO()) {
            listEmptyList = new C5444x0(applicationContext).OooO0O0();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.OooO0Oo().isEmpty()) {
            Set<Class<?>> setOooO0Oo = generatedAppGlideModule.OooO0Oo();
            Iterator<InterfaceC4323oo0o0OoO> it = listEmptyList.iterator();
            while (it.hasNext()) {
                InterfaceC4323oo0o0OoO next = it.next();
                if (setOooO0Oo.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("AppGlideModule excludes manifest GlideModule: ");
                        sb.append(next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            for (InterfaceC4323oo0o0OoO interfaceC4323oo0o0OoO : listEmptyList) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Discovered GlideModule from manifest: ");
                sb2.append(interfaceC4323oo0o0OoO.getClass());
            }
        }
        oooO0O0.OooOo0(generatedAppGlideModule != null ? generatedAppGlideModule.OooO0o0() : null);
        Iterator<InterfaceC4323oo0o0OoO> it2 = listEmptyList.iterator();
        while (it2.hasNext()) {
            it2.next().OooO00o(applicationContext, oooO0O0);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.OooO00o(applicationContext, oooO0O0);
        }
        OooO00o oooO00oOooO0O0 = oooO0O0.OooO0O0(applicationContext, listEmptyList, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(oooO00oOooO0O0);
        Oooo00O = oooO00oOooO0O0;
    }

    @PH
    public static void OooOoO() {
        synchronized (OooO00o.class) {
            try {
                if (Oooo00O != null) {
                    Oooo00O.OooOO0().getApplicationContext().unregisterComponentCallbacks(Oooo00O);
                    Oooo00O.OooOOoo.OooOOO0();
                }
                Oooo00O = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void OooOoOO(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    @InterfaceC1485da
    @Deprecated
    public static ComponentCallbacks2C1054Sl OooOooO(@InterfaceC1485da Activity activity) {
        return Oooo000(activity.getApplicationContext());
    }

    @InterfaceC1485da
    @Deprecated
    public static ComponentCallbacks2C1054Sl OooOooo(@InterfaceC1485da Fragment fragment) {
        Activity activity = fragment.getActivity();
        C1760hh.OooO0o(activity, OooOooo);
        return Oooo000(activity.getApplicationContext());
    }

    @InterfaceC1485da
    public static ComponentCallbacks2C1054Sl Oooo0(@InterfaceC1485da ActivityC4194oo0O0000 activityC4194oo0O0000) {
        return OooOOOo(activityC4194oo0O0000).OooOO0O(activityC4194oo0O0000);
    }

    @InterfaceC1485da
    public static ComponentCallbacks2C1054Sl Oooo000(@InterfaceC1485da Context context) {
        return OooOOOo(context).OooO0oo(context);
    }

    @InterfaceC1485da
    public static ComponentCallbacks2C1054Sl Oooo00O(@InterfaceC1485da View view) {
        return OooOOOo(view.getContext()).OooO(view);
    }

    @InterfaceC1485da
    public static ComponentCallbacks2C1054Sl Oooo00o(@InterfaceC1485da androidx.fragment.app.Fragment fragment) {
        return OooOOOo(fragment.OooOOoo()).OooOO0(fragment);
    }

    public oO0OOO0O OooO() {
        return this.OooOoO0;
    }

    public void OooO0O0() {
        C1465dF.OooO00o();
        this.OooOOoo.OooO0o0();
    }

    public void OooO0OO() {
        C1465dF.OooO0O0();
        this.OooOo0.OooO0O0();
        this.OooOo00.OooO0O0();
        this.OooOo0o.OooO0O0();
    }

    @InterfaceC1485da
    public InterfaceC2573o00oooOO OooO0oO() {
        return this.OooOo0o;
    }

    @InterfaceC1485da
    public InterfaceC2734o0OOOo0 OooO0oo() {
        return this.OooOo00;
    }

    @InterfaceC1485da
    public Context OooOO0() {
        return this.OooOo0O.getBaseContext();
    }

    @InterfaceC1485da
    public OooO0OO OooOO0O() {
        return this.OooOo0O;
    }

    @InterfaceC1485da
    public C5302ul OooOOO() {
        return this.OooOo0O.OooO();
    }

    @InterfaceC1485da
    public com.bumptech.glide.manager.OooO0O0 OooOOOO() {
        return this.OooOo;
    }

    public boolean OooOo(@InterfaceC1485da Nx<?> nx) {
        synchronized (this.OooOoO) {
            try {
                Iterator<ComponentCallbacks2C1054Sl> it = this.OooOoO.iterator();
                while (it.hasNext()) {
                    if (it.next().OooooOO(nx)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void OooOo0O(@InterfaceC1485da C0622Hg.OooO00o... oooO00oArr) {
        try {
            if (this.OooOoo == null) {
                this.OooOoo = new C2733o0OOOo(this.OooOo0, this.OooOo00, (EnumC3454oO0ooooo) this.OooOoOO.OooO00o().OoooO0O().OooO0OO(C3587oOOOO.OooO0oO));
            }
            this.OooOoo.OooO0OO(oooO00oArr);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void OooOo0o(ComponentCallbacks2C1054Sl componentCallbacks2C1054Sl) {
        synchronized (this.OooOoO) {
            try {
                if (this.OooOoO.contains(componentCallbacks2C1054Sl)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.OooOoO.add(componentCallbacks2C1054Sl);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @InterfaceC1485da
    public V5 OooOoO0(@InterfaceC1485da V5 v5) {
        C1465dF.OooO0O0();
        this.OooOo0.OooO0OO(v5.OooO0Oo());
        this.OooOo00.OooO0OO(v5.OooO0Oo());
        V5 v6 = this.OooOoo0;
        this.OooOoo0 = v5;
        return v6;
    }

    public void OooOoo(ComponentCallbacks2C1054Sl componentCallbacks2C1054Sl) {
        synchronized (this.OooOoO) {
            try {
                if (!this.OooOoO.contains(componentCallbacks2C1054Sl)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.OooOoO.remove(componentCallbacks2C1054Sl);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void OooOoo0(int i) {
        C1465dF.OooO0O0();
        synchronized (this.OooOoO) {
            try {
                Iterator<ComponentCallbacks2C1054Sl> it = this.OooOoO.iterator();
                while (it.hasNext()) {
                    it.next().onTrimMemory(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.OooOo0.OooO00o(i);
        this.OooOo00.OooO00o(i);
        this.OooOo0o.OooO00o(i);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        OooO0OO();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        OooOoo0(i);
    }
}
