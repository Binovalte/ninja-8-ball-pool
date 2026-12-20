package com.ninja.engine;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.startup.InitializationProvider;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.o00oOOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2529o00oOOoO {
    public static final String OooO0Oo = "Startup";
    public static final Object OooO0o = new Object();
    public static volatile C2529o00oOOoO OooO0o0;

    @InterfaceC1485da
    public final Context OooO0OO;

    @InterfaceC1485da
    public final Set<Class<? extends InterfaceC4624ooOo0oOO<?>>> OooO0O0 = new HashSet();

    @InterfaceC1485da
    public final Map<Class<?>, Object> OooO00o = new HashMap();

    public C2529o00oOOoO(@InterfaceC1485da Context context) {
        this.OooO0OO = context.getApplicationContext();
    }

    @InterfaceC1485da
    public static C2529o00oOOoO OooO0o0(@InterfaceC1485da Context context) {
        if (OooO0o0 == null) {
            synchronized (OooO0o) {
                try {
                    if (OooO0o0 == null) {
                        OooO0o0 = new C2529o00oOOoO(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return OooO0o0;
    }

    public static void OooO0oo(@InterfaceC1485da C2529o00oOOoO c2529o00oOOoO) {
        synchronized (OooO0o) {
            OooO0o0 = c2529o00oOOoO;
        }
    }

    public void OooO00o() {
        try {
            try {
                C5396wA.OooO0OO(OooO0Oo);
                OooO0O0(this.OooO0OO.getPackageManager().getProviderInfo(new ComponentName(this.OooO0OO.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
                C5396wA.OooO0o();
            } catch (PackageManager.NameNotFoundException e) {
                throw new C1372bv(e);
            }
        } catch (Throwable th) {
            C5396wA.OooO0o();
            throw th;
        }
    }

    public void OooO0O0(@InterfaceC0711Ka Bundle bundle) {
        String string = this.OooO0OO.getString(C0659Ij.OooO00o.OooO00o);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (InterfaceC4624ooOo0oOO.class.isAssignableFrom(cls)) {
                            this.OooO0O0.add((Class<? extends InterfaceC4624ooOo0oOO<?>>) cls);
                        }
                    }
                }
                Iterator<Class<? extends InterfaceC4624ooOo0oOO<?>>> it = this.OooO0O0.iterator();
                while (it.hasNext()) {
                    OooO0Oo(it.next(), hashSet);
                }
            } catch (ClassNotFoundException e) {
                throw new C1372bv(e);
            }
        }
    }

    @InterfaceC1485da
    public <T> T OooO0OO(@InterfaceC1485da Class<? extends InterfaceC4624ooOo0oOO<?>> cls) {
        T t;
        synchronized (OooO0o) {
            try {
                t = (T) this.OooO00o.get(cls);
                if (t == null) {
                    t = (T) OooO0Oo(cls, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t;
    }

    @InterfaceC1485da
    public final <T> T OooO0Oo(@InterfaceC1485da Class<? extends InterfaceC4624ooOo0oOO<?>> cls, @InterfaceC1485da Set<Class<?>> set) {
        T t;
        if (C5396wA.OooO()) {
            try {
                C5396wA.OooO0OO(cls.getSimpleName());
            } catch (Throwable th) {
                C5396wA.OooO0o();
                throw th;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.OooO00o.containsKey(cls)) {
            t = (T) this.OooO00o.get(cls);
        } else {
            set.add(cls);
            try {
                InterfaceC4624ooOo0oOO<?> interfaceC4624ooOo0oOONewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                List<Class<? extends InterfaceC4624ooOo0oOO<?>>> listOooO00o = interfaceC4624ooOo0oOONewInstance.OooO00o();
                if (!listOooO00o.isEmpty()) {
                    for (Class<? extends InterfaceC4624ooOo0oOO<?>> cls2 : listOooO00o) {
                        if (!this.OooO00o.containsKey(cls2)) {
                            OooO0Oo(cls2, set);
                        }
                    }
                }
                t = (T) interfaceC4624ooOo0oOONewInstance.OooO0O0(this.OooO0OO);
                set.remove(cls);
                this.OooO00o.put(cls, t);
            } catch (Throwable th2) {
                throw new C1372bv(th2);
            }
        }
        C5396wA.OooO0o();
        return t;
    }

    @InterfaceC1485da
    public <T> T OooO0o(@InterfaceC1485da Class<? extends InterfaceC4624ooOo0oOO<T>> cls) {
        return (T) OooO0OO(cls);
    }

    public boolean OooO0oO(@InterfaceC1485da Class<? extends InterfaceC4624ooOo0oOO<?>> cls) {
        return this.OooO0O0.contains(cls);
    }
}
