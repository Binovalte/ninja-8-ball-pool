package com.ninja.engine;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3153oO<Transcode> {
    public C0466Bc OooO;
    public final List<G6.OooO00o<?>> OooO00o = new ArrayList();
    public final List<InterfaceC4889ooooOoO> OooO0O0 = new ArrayList();
    public com.bumptech.glide.OooO0OO OooO0OO;
    public Object OooO0Oo;
    public int OooO0o;
    public int OooO0o0;
    public Class<?> OooO0oO;
    public RunnableC3459oOO0000.InterfaceC3461OooO0o0 OooO0oo;
    public Map<Class<?>, EA<?>> OooOO0;
    public Class<Transcode> OooOO0O;
    public boolean OooOO0o;
    public InterfaceC4889ooooOoO OooOOO;
    public boolean OooOOO0;
    public EnumC0594Gh OooOOOO;
    public AbstractC3541oOO0oo0o OooOOOo;
    public boolean OooOOo;
    public boolean OooOOo0;

    public Class<?> OooO() {
        return this.OooO0Oo.getClass();
    }

    public void OooO00o() {
        this.OooO0OO = null;
        this.OooO0Oo = null;
        this.OooOOO = null;
        this.OooO0oO = null;
        this.OooOO0O = null;
        this.OooO = null;
        this.OooOOOO = null;
        this.OooOO0 = null;
        this.OooOOOo = null;
        this.OooO00o.clear();
        this.OooOO0o = false;
        this.OooO0O0.clear();
        this.OooOOO0 = false;
    }

    public InterfaceC2573o00oooOO OooO0O0() {
        return this.OooO0OO.OooO0O0();
    }

    public List<InterfaceC4889ooooOoO> OooO0OO() {
        if (!this.OooOOO0) {
            this.OooOOO0 = true;
            this.OooO0O0.clear();
            List<G6.OooO00o<?>> listOooO0oO = OooO0oO();
            int size = listOooO0oO.size();
            for (int i = 0; i < size; i++) {
                G6.OooO00o<?> oooO00o = listOooO0oO.get(i);
                if (!this.OooO0O0.contains(oooO00o.OooO00o)) {
                    this.OooO0O0.add(oooO00o.OooO00o);
                }
                for (int i2 = 0; i2 < oooO00o.OooO0O0.size(); i2++) {
                    if (!this.OooO0O0.contains(oooO00o.OooO0O0.get(i2))) {
                        this.OooO0O0.add(oooO00o.OooO0O0.get(i2));
                    }
                }
            }
        }
        return this.OooO0O0;
    }

    public InterfaceC3538oOO0oo0 OooO0Oo() {
        return this.OooO0oo.OooO00o();
    }

    public int OooO0o() {
        return this.OooO0o;
    }

    public AbstractC3541oOO0oo0o OooO0o0() {
        return this.OooOOOo;
    }

    public List<G6.OooO00o<?>> OooO0oO() {
        if (!this.OooOO0o) {
            this.OooOO0o = true;
            this.OooO00o.clear();
            List listOooO = this.OooO0OO.OooO().OooO(this.OooO0Oo);
            int size = listOooO.size();
            for (int i = 0; i < size; i++) {
                G6.OooO00o<?> oooO00oOooO0O0 = ((G6) listOooO.get(i)).OooO0O0(this.OooO0Oo, this.OooO0o0, this.OooO0o, this.OooO);
                if (oooO00oOooO0O0 != null) {
                    this.OooO00o.add(oooO00oOooO0O0);
                }
            }
        }
        return this.OooO00o;
    }

    public <Data> O0oOOO<Data, ?, Transcode> OooO0oo(Class<Data> cls) {
        return this.OooO0OO.OooO().OooO0oo(cls, this.OooO0oO, this.OooOO0O);
    }

    public List<G6<File, ?>> OooOO0(File file) throws C5302ul.OooO0OO {
        return this.OooO0OO.OooO().OooO(file);
    }

    public C0466Bc OooOO0O() {
        return this.OooO;
    }

    public EnumC0594Gh OooOO0o() {
        return this.OooOOOO;
    }

    public <Z> InterfaceC0557Em<Z> OooOOO(InterfaceC5371vm<Z> interfaceC5371vm) {
        return this.OooO0OO.OooO().OooOO0O(interfaceC5371vm);
    }

    public List<Class<?>> OooOOO0() {
        return this.OooO0OO.OooO().OooOO0(this.OooO0Oo.getClass(), this.OooO0oO, this.OooOO0O);
    }

    public <T> com.bumptech.glide.load.data.OooO00o<T> OooOOOO(T t) {
        return this.OooO0OO.OooO().OooOO0o(t);
    }

    public InterfaceC4889ooooOoO OooOOOo() {
        return this.OooOOO;
    }

    public Class<?> OooOOo() {
        return this.OooOO0O;
    }

    public <X> InterfaceC3767oOo0000<X> OooOOo0(X x) throws C5302ul.C5304OooO0o0 {
        return this.OooO0OO.OooO().OooOOO0(x);
    }

    public <Z> EA<Z> OooOOoo(Class<Z> cls) {
        EA<Z> ea = (EA) this.OooOO0.get(cls);
        if (ea == null) {
            for (Map.Entry<Class<?>, EA<?>> entry : this.OooOO0.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    ea = (EA) entry.getValue();
                    break;
                }
            }
        }
        if (ea != null) {
            return ea;
        }
        if (!this.OooOO0.isEmpty() || !this.OooOOo0) {
            return C2104mE.OooO0OO();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    public boolean OooOo() {
        return this.OooOOo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean OooOo0(Class<?> cls) {
        return OooO0oo(cls) != null;
    }

    public int OooOo00() {
        return this.OooO0o0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <R> void OooOo0O(com.bumptech.glide.OooO0OO oooO0OO, Object obj, InterfaceC4889ooooOoO interfaceC4889ooooOoO, int i, int i2, AbstractC3541oOO0oo0o abstractC3541oOO0oo0o, Class<?> cls, Class<R> cls2, EnumC0594Gh enumC0594Gh, C0466Bc c0466Bc, Map<Class<?>, EA<?>> map, boolean z, boolean z2, RunnableC3459oOO0000.InterfaceC3461OooO0o0 interfaceC3461OooO0o0) {
        this.OooO0OO = oooO0OO;
        this.OooO0Oo = obj;
        this.OooOOO = interfaceC4889ooooOoO;
        this.OooO0o0 = i;
        this.OooO0o = i2;
        this.OooOOOo = abstractC3541oOO0oo0o;
        this.OooO0oO = cls;
        this.OooO0oo = interfaceC3461OooO0o0;
        this.OooOO0O = cls2;
        this.OooOOOO = enumC0594Gh;
        this.OooO = c0466Bc;
        this.OooOO0 = map;
        this.OooOOo0 = z;
        this.OooOOo = z2;
    }

    public boolean OooOo0o(InterfaceC5371vm<?> interfaceC5371vm) {
        return this.OooO0OO.OooO().OooOOO(interfaceC5371vm);
    }

    public boolean OooOoO0(InterfaceC4889ooooOoO interfaceC4889ooooOoO) {
        List<G6.OooO00o<?>> listOooO0oO = OooO0oO();
        int size = listOooO0oO.size();
        for (int i = 0; i < size; i++) {
            if (listOooO0oO.get(i).OooO00o.equals(interfaceC4889ooooOoO)) {
                return true;
            }
        }
        return false;
    }
}
