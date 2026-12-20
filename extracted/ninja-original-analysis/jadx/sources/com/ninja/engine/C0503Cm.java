package com.ninja.engine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.Cm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0503Cm {
    public final List<String> OooO00o = new ArrayList();
    public final Map<String, List<OooO00o<?, ?>>> OooO0O0 = new HashMap();

    /* JADX INFO: renamed from: com.ninja.engine.Cm$OooO00o */
    public static class OooO00o<T, R> {
        public final Class<T> OooO00o;
        public final Class<R> OooO0O0;
        public final InterfaceC0478Bm<T, R> OooO0OO;

        public OooO00o(@InterfaceC1485da Class<T> cls, @InterfaceC1485da Class<R> cls2, InterfaceC0478Bm<T, R> interfaceC0478Bm) {
            this.OooO00o = cls;
            this.OooO0O0 = cls2;
            this.OooO0OO = interfaceC0478Bm;
        }

        public boolean OooO00o(@InterfaceC1485da Class<?> cls, @InterfaceC1485da Class<?> cls2) {
            return this.OooO00o.isAssignableFrom(cls) && cls2.isAssignableFrom(this.OooO0O0);
        }
    }

    public synchronized <T, R> void OooO00o(@InterfaceC1485da String str, @InterfaceC1485da InterfaceC0478Bm<T, R> interfaceC0478Bm, @InterfaceC1485da Class<T> cls, @InterfaceC1485da Class<R> cls2) {
        OooO0OO(str).add(new OooO00o<>(cls, cls2, interfaceC0478Bm));
    }

    @InterfaceC1485da
    public synchronized <T, R> List<InterfaceC0478Bm<T, R>> OooO0O0(@InterfaceC1485da Class<T> cls, @InterfaceC1485da Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.OooO00o.iterator();
        while (it.hasNext()) {
            List<OooO00o<?, ?>> list = this.OooO0O0.get(it.next());
            if (list != null) {
                for (OooO00o<?, ?> oooO00o : list) {
                    if (oooO00o.OooO00o(cls, cls2)) {
                        arrayList.add(oooO00o.OooO0OO);
                    }
                }
            }
        }
        return arrayList;
    }

    @InterfaceC1485da
    public final synchronized List<OooO00o<?, ?>> OooO0OO(@InterfaceC1485da String str) {
        List<OooO00o<?, ?>> arrayList;
        try {
            if (!this.OooO00o.contains(str)) {
                this.OooO00o.add(str);
            }
            arrayList = this.OooO0O0.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.OooO0O0.put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    @InterfaceC1485da
    public synchronized <T, R> List<Class<R>> OooO0Oo(@InterfaceC1485da Class<T> cls, @InterfaceC1485da Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.OooO00o.iterator();
        while (it.hasNext()) {
            List<OooO00o<?, ?>> list = this.OooO0O0.get(it.next());
            if (list != null) {
                for (OooO00o<?, ?> oooO00o : list) {
                    if (oooO00o.OooO00o(cls, cls2) && !arrayList.contains(oooO00o.OooO0O0)) {
                        arrayList.add(oooO00o.OooO0O0);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized void OooO0o(@InterfaceC1485da List<String> list) {
        try {
            ArrayList<String> arrayList = new ArrayList(this.OooO00o);
            this.OooO00o.clear();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.OooO00o.add(it.next());
            }
            for (String str : arrayList) {
                if (!list.contains(str)) {
                    this.OooO00o.add(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized <T, R> void OooO0o0(@InterfaceC1485da String str, @InterfaceC1485da InterfaceC0478Bm<T, R> interfaceC0478Bm, @InterfaceC1485da Class<T> cls, @InterfaceC1485da Class<R> cls2) {
        OooO0OO(str).add(0, new OooO00o<>(cls, cls2, interfaceC0478Bm));
    }
}
