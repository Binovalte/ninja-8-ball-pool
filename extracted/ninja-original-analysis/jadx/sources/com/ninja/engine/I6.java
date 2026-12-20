package com.ninja.engine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class I6 {
    public final B7 OooO00o;
    public final OooO00o OooO0O0;

    public static class OooO00o {
        public final Map<Class<?>, C0068OooO00o<?>> OooO00o = new HashMap();

        /* JADX INFO: renamed from: com.ninja.engine.I6$OooO00o$OooO00o, reason: collision with other inner class name */
        public static class C0068OooO00o<Model> {
            public final List<G6<Model, ?>> OooO00o;

            public C0068OooO00o(List<G6<Model, ?>> list) {
                this.OooO00o = list;
            }
        }

        public void OooO00o() {
            this.OooO00o.clear();
        }

        @InterfaceC0711Ka
        public <Model> List<G6<Model, ?>> OooO0O0(Class<Model> cls) {
            C0068OooO00o<?> c0068OooO00o = this.OooO00o.get(cls);
            if (c0068OooO00o == null) {
                return null;
            }
            return (List<G6<Model, ?>>) c0068OooO00o.OooO00o;
        }

        public <Model> void OooO0OO(Class<Model> cls, List<G6<Model, ?>> list) {
            if (this.OooO00o.put(cls, new C0068OooO00o<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public I6(@InterfaceC1485da B7 b7) {
        this.OooO0O0 = new OooO00o();
        this.OooO00o = b7;
    }

    @InterfaceC1485da
    public static <A> Class<A> OooO0OO(@InterfaceC1485da A a) {
        return (Class<A>) a.getClass();
    }

    public synchronized <Model, Data> void OooO(@InterfaceC1485da Class<Model> cls, @InterfaceC1485da Class<Data> cls2, @InterfaceC1485da H6<? extends Model, ? extends Data> h6) {
        OooOO0(this.OooO00o.OooOO0O(cls, cls2, h6));
        this.OooO0O0.OooO00o();
    }

    public synchronized <Model, Data> void OooO00o(@InterfaceC1485da Class<Model> cls, @InterfaceC1485da Class<Data> cls2, @InterfaceC1485da H6<? extends Model, ? extends Data> h6) {
        this.OooO00o.OooO0O0(cls, cls2, h6);
        this.OooO0O0.OooO00o();
    }

    public synchronized <Model, Data> G6<Model, Data> OooO0O0(@InterfaceC1485da Class<Model> cls, @InterfaceC1485da Class<Data> cls2) {
        return this.OooO00o.OooO0Oo(cls, cls2);
    }

    @InterfaceC1485da
    public synchronized List<Class<?>> OooO0Oo(@InterfaceC1485da Class<?> cls) {
        return this.OooO00o.OooO0oO(cls);
    }

    @InterfaceC1485da
    public final synchronized <A> List<G6<A, ?>> OooO0o(@InterfaceC1485da Class<A> cls) {
        List<G6<A, ?>> listOooO0O0;
        listOooO0O0 = this.OooO0O0.OooO0O0(cls);
        if (listOooO0O0 == null) {
            listOooO0O0 = Collections.unmodifiableList(this.OooO00o.OooO0o0(cls));
            this.OooO0O0.OooO0OO(cls, listOooO0O0);
        }
        return listOooO0O0;
    }

    @InterfaceC1485da
    public <A> List<G6<A, ?>> OooO0o0(@InterfaceC1485da A a) {
        List<G6<A, ?>> listOooO0o = OooO0o(OooO0OO(a));
        if (listOooO0o.isEmpty()) {
            throw new C5302ul.OooO0OO(a);
        }
        int size = listOooO0o.size();
        List<G6<A, ?>> listEmptyList = Collections.emptyList();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            G6<A, ?> g6 = listOooO0o.get(i);
            if (g6.OooO00o(a)) {
                if (z) {
                    listEmptyList = new ArrayList<>(size - i);
                    z = false;
                }
                listEmptyList.add(g6);
            }
        }
        if (listEmptyList.isEmpty()) {
            throw new C5302ul.OooO0OO(a, listOooO0o);
        }
        return listEmptyList;
    }

    public synchronized <Model, Data> void OooO0oO(@InterfaceC1485da Class<Model> cls, @InterfaceC1485da Class<Data> cls2, @InterfaceC1485da H6<? extends Model, ? extends Data> h6) {
        this.OooO00o.OooO(cls, cls2, h6);
        this.OooO0O0.OooO00o();
    }

    public synchronized <Model, Data> void OooO0oo(@InterfaceC1485da Class<Model> cls, @InterfaceC1485da Class<Data> cls2) {
        OooOO0(this.OooO00o.OooOO0(cls, cls2));
        this.OooO0O0.OooO00o();
    }

    public final <Model, Data> void OooOO0(@InterfaceC1485da List<H6<? extends Model, ? extends Data>> list) {
        Iterator<H6<? extends Model, ? extends Data>> it = list.iterator();
        while (it.hasNext()) {
            it.next().OooO0Oo();
        }
    }

    public I6(@InterfaceC1485da C0447Ag.OooO00o<List<Throwable>> oooO00o) {
        this(new B7(oooO00o));
    }
}
