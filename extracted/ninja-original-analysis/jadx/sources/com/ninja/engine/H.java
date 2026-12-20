package com.ninja.engine;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class H implements InterfaceC2573o00oooOO {

    @PH
    public static final int OooO = 8;
    public static final int OooO0oo = 4194304;
    public static final int OooOO0 = 2;
    public final C4707ooo0oooO<OooO00o, Object> OooO0O0;
    public final OooO0O0 OooO0OO;
    public final Map<Class<?>, NavigableMap<Integer, Integer>> OooO0Oo;
    public final int OooO0o;
    public final Map<Class<?>, InterfaceC2649o0O0o<?>> OooO0o0;
    public int OooO0oO;

    public static final class OooO00o implements InterfaceC5365vg {
        public final OooO0O0 OooO00o;
        public int OooO0O0;
        public Class<?> OooO0OO;

        public OooO00o(OooO0O0 oooO0O0) {
            this.OooO00o = oooO0O0;
        }

        @Override // com.ninja.engine.InterfaceC5365vg
        public void OooO00o() {
            this.OooO00o.OooO0OO(this);
        }

        public void OooO0O0(int i, Class<?> cls) {
            this.OooO0O0 = i;
            this.OooO0OO = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof OooO00o)) {
                return false;
            }
            OooO00o oooO00o = (OooO00o) obj;
            return this.OooO0O0 == oooO00o.OooO0O0 && this.OooO0OO == oooO00o.OooO0OO;
        }

        public int hashCode() {
            int i = this.OooO0O0 * 31;
            Class<?> cls = this.OooO0OO;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.OooO0O0 + "array=" + this.OooO0OO + '}';
        }
    }

    public static final class OooO0O0 extends AbstractC4374oo0ooO<OooO00o> {
        @Override // com.ninja.engine.AbstractC4374oo0ooO
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public OooO00o OooO00o() {
            return new OooO00o(this);
        }

        public OooO00o OooO0o0(int i, Class<?> cls) {
            OooO00o oooO00oOooO0O0 = OooO0O0();
            oooO00oOooO0O0.OooO0O0(i, cls);
            return oooO00oOooO0O0;
        }
    }

    @PH
    public H() {
        this.OooO0O0 = new C4707ooo0oooO<>();
        this.OooO0OO = new OooO0O0();
        this.OooO0Oo = new HashMap();
        this.OooO0o0 = new HashMap();
        this.OooO0o = 4194304;
    }

    public final void OooO(int i) {
        while (this.OooO0oO > i) {
            Object objOooO0o = this.OooO0O0.OooO0o();
            C1760hh.OooO0o0(objOooO0o);
            InterfaceC2649o0O0o interfaceC2649o0O0oOooOO0 = OooOO0(objOooO0o);
            this.OooO0oO -= interfaceC2649o0O0oOooOO0.OooO0OO(objOooO0o) * interfaceC2649o0O0oOooOO0.OooO00o();
            OooO0oO(interfaceC2649o0O0oOooOO0.OooO0OO(objOooO0o), objOooO0o.getClass());
            if (Log.isLoggable(interfaceC2649o0O0oOooOO0.OooO0O0(), 2)) {
                interfaceC2649o0O0oOooOO0.OooO0O0();
                StringBuilder sb = new StringBuilder();
                sb.append("evicted: ");
                sb.append(interfaceC2649o0O0oOooOO0.OooO0OO(objOooO0o));
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC2573o00oooOO
    public synchronized void OooO00o(int i) {
        try {
            if (i >= 40) {
                OooO0O0();
            } else if (i >= 20 || i == 15) {
                OooO(this.OooO0o / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.ninja.engine.InterfaceC2573o00oooOO
    public synchronized void OooO0O0() {
        OooO(0);
    }

    @Override // com.ninja.engine.InterfaceC2573o00oooOO
    public synchronized <T> T OooO0OO(int i, Class<T> cls) {
        return (T) OooOOO(this.OooO0OO.OooO0o0(i, cls), cls);
    }

    @Override // com.ninja.engine.InterfaceC2573o00oooOO
    public synchronized <T> void OooO0Oo(T t) {
        Class<?> cls = t.getClass();
        InterfaceC2649o0O0o<T> interfaceC2649o0O0oOooOO0O = OooOO0O(cls);
        int iOooO0OO = interfaceC2649o0O0oOooOO0O.OooO0OO(t);
        int iOooO00o = interfaceC2649o0O0oOooOO0O.OooO00o() * iOooO0OO;
        if (OooOOo0(iOooO00o)) {
            OooO00o oooO00oOooO0o0 = this.OooO0OO.OooO0o0(iOooO0OO, cls);
            this.OooO0O0.OooO0Oo(oooO00oOooO0o0, t);
            NavigableMap<Integer, Integer> navigableMapOooOOOO = OooOOOO(cls);
            Integer num = navigableMapOooOOOO.get(Integer.valueOf(oooO00oOooO0o0.OooO0O0));
            Integer numValueOf = Integer.valueOf(oooO00oOooO0o0.OooO0O0);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapOooOOOO.put(numValueOf, Integer.valueOf(iIntValue));
            this.OooO0oO += iOooO00o;
            OooO0oo();
        }
    }

    @Override // com.ninja.engine.InterfaceC2573o00oooOO
    public synchronized <T> T OooO0o(int i, Class<T> cls) {
        Integer numCeilingKey;
        try {
            numCeilingKey = OooOOOO(cls).ceilingKey(Integer.valueOf(i));
        } catch (Throwable th) {
            throw th;
        }
        return (T) OooOOO(OooOOo(i, numCeilingKey) ? this.OooO0OO.OooO0o0(numCeilingKey.intValue(), cls) : this.OooO0OO.OooO0o0(i, cls), cls);
    }

    @Override // com.ninja.engine.InterfaceC2573o00oooOO
    @Deprecated
    public <T> void OooO0o0(T t, Class<T> cls) {
        OooO0Oo(t);
    }

    public final void OooO0oO(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapOooOOOO = OooOOOO(cls);
        Integer num = navigableMapOooOOOO.get(Integer.valueOf(i));
        if (num == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
        }
        int iIntValue = num.intValue();
        Integer numValueOf = Integer.valueOf(i);
        if (iIntValue == 1) {
            navigableMapOooOOOO.remove(numValueOf);
        } else {
            navigableMapOooOOOO.put(numValueOf, Integer.valueOf(num.intValue() - 1));
        }
    }

    public final void OooO0oo() {
        OooO(this.OooO0o);
    }

    public final <T> InterfaceC2649o0O0o<T> OooOO0(T t) {
        return OooOO0O(t.getClass());
    }

    public final <T> InterfaceC2649o0O0o<T> OooOO0O(Class<T> cls) {
        InterfaceC2649o0O0o<T> c2821o0OoOO = (InterfaceC2649o0O0o) this.OooO0o0.get(cls);
        if (c2821o0OoOO == null) {
            if (cls.equals(int[].class)) {
                c2821o0OoOO = new C4669ooOoo00O();
            } else {
                if (!cls.equals(byte[].class)) {
                    throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
                }
                c2821o0OoOO = new C2821o0OoOO();
            }
            this.OooO0o0.put(cls, c2821o0OoOO);
        }
        return c2821o0OoOO;
    }

    @InterfaceC0711Ka
    public final <T> T OooOO0o(OooO00o oooO00o) {
        return (T) this.OooO0O0.OooO00o(oooO00o);
    }

    public final <T> T OooOOO(OooO00o oooO00o, Class<T> cls) {
        InterfaceC2649o0O0o<T> interfaceC2649o0O0oOooOO0O = OooOO0O(cls);
        T t = (T) OooOO0o(oooO00o);
        if (t != null) {
            this.OooO0oO -= interfaceC2649o0O0oOooOO0O.OooO0OO(t) * interfaceC2649o0O0oOooOO0O.OooO00o();
            OooO0oO(interfaceC2649o0O0oOooOO0O.OooO0OO(t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(interfaceC2649o0O0oOooOO0O.OooO0O0(), 2)) {
            interfaceC2649o0O0oOooOO0O.OooO0O0();
            StringBuilder sb = new StringBuilder();
            sb.append("Allocated ");
            sb.append(oooO00o.OooO0O0);
            sb.append(" bytes");
        }
        return interfaceC2649o0O0oOooOO0O.newArray(oooO00o.OooO0O0);
    }

    public int OooOOO0() {
        int iIntValue = 0;
        for (Class<?> cls : this.OooO0Oo.keySet()) {
            for (Integer num : this.OooO0Oo.get(cls).keySet()) {
                iIntValue += num.intValue() * this.OooO0Oo.get(cls).get(num).intValue() * OooOO0O(cls).OooO00o();
            }
        }
        return iIntValue;
    }

    public final NavigableMap<Integer, Integer> OooOOOO(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.OooO0Oo.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.OooO0Oo.put(cls, treeMap);
        return treeMap;
    }

    public final boolean OooOOOo() {
        int i = this.OooO0oO;
        return i == 0 || this.OooO0o / i >= 2;
    }

    public final boolean OooOOo(int i, Integer num) {
        return num != null && (OooOOOo() || num.intValue() <= i * 8);
    }

    public final boolean OooOOo0(int i) {
        return i <= this.OooO0o / 2;
    }

    public H(int i) {
        this.OooO0O0 = new C4707ooo0oooO<>();
        this.OooO0OO = new OooO0O0();
        this.OooO0Oo = new HashMap();
        this.OooO0o0 = new HashMap();
        this.OooO0o = i;
    }
}
