package com.ninja.engine;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class B7 {
    public final List<OooO0O0<?, ?>> OooO00o;
    public final OooO0OO OooO0O0;
    public final Set<OooO0O0<?, ?>> OooO0OO;
    public final C0447Ag.OooO00o<List<Throwable>> OooO0Oo;
    public static final OooO0OO OooO0o0 = new OooO0OO();
    public static final G6<Object, Object> OooO0o = new OooO00o();

    public static class OooO00o implements G6<Object, Object> {
        @Override // com.ninja.engine.G6
        public boolean OooO00o(@InterfaceC1485da Object obj) {
            return false;
        }

        @Override // com.ninja.engine.G6
        @InterfaceC0711Ka
        public G6.OooO00o<Object> OooO0O0(@InterfaceC1485da Object obj, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
            return null;
        }
    }

    public static class OooO0O0<Model, Data> {
        public final Class<Model> OooO00o;
        public final Class<Data> OooO0O0;
        public final H6<? extends Model, ? extends Data> OooO0OO;

        public OooO0O0(@InterfaceC1485da Class<Model> cls, @InterfaceC1485da Class<Data> cls2, @InterfaceC1485da H6<? extends Model, ? extends Data> h6) {
            this.OooO00o = cls;
            this.OooO0O0 = cls2;
            this.OooO0OO = h6;
        }

        public boolean OooO00o(@InterfaceC1485da Class<?> cls) {
            return this.OooO00o.isAssignableFrom(cls);
        }

        public boolean OooO0O0(@InterfaceC1485da Class<?> cls, @InterfaceC1485da Class<?> cls2) {
            return OooO00o(cls) && this.OooO0O0.isAssignableFrom(cls2);
        }
    }

    public static class OooO0OO {
        @InterfaceC1485da
        public <Model, Data> A7<Model, Data> OooO00o(@InterfaceC1485da List<G6<Model, Data>> list, @InterfaceC1485da C0447Ag.OooO00o<List<Throwable>> oooO00o) {
            return new A7<>(list, oooO00o);
        }
    }

    public B7(@InterfaceC1485da C0447Ag.OooO00o<List<Throwable>> oooO00o) {
        this(oooO00o, OooO0o0);
    }

    @InterfaceC1485da
    public static <Model, Data> G6<Model, Data> OooO0o() {
        return (G6<Model, Data>) OooO0o;
    }

    public synchronized <Model, Data> void OooO(@InterfaceC1485da Class<Model> cls, @InterfaceC1485da Class<Data> cls2, @InterfaceC1485da H6<? extends Model, ? extends Data> h6) {
        OooO00o(cls, cls2, h6, false);
    }

    public final <Model, Data> void OooO00o(@InterfaceC1485da Class<Model> cls, @InterfaceC1485da Class<Data> cls2, @InterfaceC1485da H6<? extends Model, ? extends Data> h6, boolean z) {
        OooO0O0<?, ?> oooO0O0 = new OooO0O0<>(cls, cls2, h6);
        List<OooO0O0<?, ?>> list = this.OooO00o;
        list.add(z ? list.size() : 0, oooO0O0);
    }

    public synchronized <Model, Data> void OooO0O0(@InterfaceC1485da Class<Model> cls, @InterfaceC1485da Class<Data> cls2, @InterfaceC1485da H6<? extends Model, ? extends Data> h6) {
        OooO00o(cls, cls2, h6, true);
    }

    @InterfaceC1485da
    public final <Model, Data> G6<Model, Data> OooO0OO(@InterfaceC1485da OooO0O0<?, ?> oooO0O0) {
        return (G6) C1760hh.OooO0o0(oooO0O0.OooO0OO.OooO0o0(this));
    }

    @InterfaceC1485da
    public synchronized <Model, Data> G6<Model, Data> OooO0Oo(@InterfaceC1485da Class<Model> cls, @InterfaceC1485da Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (OooO0O0<?, ?> oooO0O0 : this.OooO00o) {
                if (this.OooO0OO.contains(oooO0O0)) {
                    z = true;
                } else if (oooO0O0.OooO0O0(cls, cls2)) {
                    this.OooO0OO.add(oooO0O0);
                    arrayList.add(OooO0OO(oooO0O0));
                    this.OooO0OO.remove(oooO0O0);
                }
            }
            if (arrayList.size() > 1) {
                return this.OooO0O0.OooO00o(arrayList, this.OooO0Oo);
            }
            if (arrayList.size() == 1) {
                return (G6) arrayList.get(0);
            }
            if (!z) {
                throw new C5302ul.OooO0OO((Class<?>) cls, (Class<?>) cls2);
            }
            return OooO0o();
        } catch (Throwable th) {
            this.OooO0OO.clear();
            throw th;
        }
    }

    @InterfaceC1485da
    public synchronized <Model> List<G6<Model, ?>> OooO0o0(@InterfaceC1485da Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (OooO0O0<?, ?> oooO0O0 : this.OooO00o) {
                if (!this.OooO0OO.contains(oooO0O0) && oooO0O0.OooO00o(cls)) {
                    this.OooO0OO.add(oooO0O0);
                    arrayList.add(OooO0OO(oooO0O0));
                    this.OooO0OO.remove(oooO0O0);
                }
            }
        } catch (Throwable th) {
            this.OooO0OO.clear();
            throw th;
        }
        return arrayList;
    }

    @InterfaceC1485da
    public synchronized List<Class<?>> OooO0oO(@InterfaceC1485da Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (OooO0O0<?, ?> oooO0O0 : this.OooO00o) {
            if (!arrayList.contains(oooO0O0.OooO0O0) && oooO0O0.OooO00o(cls)) {
                arrayList.add(oooO0O0.OooO0O0);
            }
        }
        return arrayList;
    }

    @InterfaceC1485da
    public final <Model, Data> H6<Model, Data> OooO0oo(@InterfaceC1485da OooO0O0<?, ?> oooO0O0) {
        return (H6<Model, Data>) oooO0O0.OooO0OO;
    }

    @InterfaceC1485da
    public synchronized <Model, Data> List<H6<? extends Model, ? extends Data>> OooOO0(@InterfaceC1485da Class<Model> cls, @InterfaceC1485da Class<Data> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<OooO0O0<?, ?>> it = this.OooO00o.iterator();
        while (it.hasNext()) {
            OooO0O0<?, ?> next = it.next();
            if (next.OooO0O0(cls, cls2)) {
                it.remove();
                arrayList.add(OooO0oo(next));
            }
        }
        return arrayList;
    }

    @InterfaceC1485da
    public synchronized <Model, Data> List<H6<? extends Model, ? extends Data>> OooOO0O(@InterfaceC1485da Class<Model> cls, @InterfaceC1485da Class<Data> cls2, @InterfaceC1485da H6<? extends Model, ? extends Data> h6) {
        List<H6<? extends Model, ? extends Data>> listOooOO0;
        listOooOO0 = OooOO0(cls, cls2);
        OooO0O0(cls, cls2, h6);
        return listOooOO0;
    }

    @PH
    public B7(@InterfaceC1485da C0447Ag.OooO00o<List<Throwable>> oooO00o, @InterfaceC1485da OooO0OO oooO0OO) {
        this.OooO00o = new ArrayList();
        this.OooO0OO = new HashSet();
        this.OooO0Oo = oooO00o;
        this.OooO0O0 = oooO0OO;
    }
}
