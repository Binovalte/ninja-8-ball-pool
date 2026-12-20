package com.ninja.engine;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LruCache.kt\nandroidx/collection/LruCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 LockExt.kt\nandroidx/collection/internal/LockExtKt\n+ 4 Lock.jvm.kt\nandroidx/collection/internal/Lock\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,355:1\n1#2:356\n23#3,3:357\n23#3,3:361\n23#3,3:365\n23#3,3:369\n23#3,3:373\n23#3,3:377\n23#3,3:381\n23#3,3:385\n23#3,3:389\n23#3,3:393\n23#3,3:397\n23#3,3:401\n23#3,3:405\n23#3,3:409\n23#3,3:415\n26#4:360\n26#4:364\n26#4:368\n26#4:372\n26#4:376\n26#4:380\n26#4:384\n26#4:388\n26#4:392\n26#4:396\n26#4:400\n26#4:404\n26#4:408\n26#4:412\n26#4:418\n1855#5,2:413\n*S KotlinDebug\n*F\n+ 1 LruCache.kt\nandroidx/collection/LruCache\n*L\n65#1:357,3\n78#1:361,3\n95#1:365,3\n122#1:369,3\n151#1:373,3\n180#1:377,3\n255#1:381,3\n262#1:385,3\n268#1:389,3\n274#1:393,3\n279#1:397,3\n284#1:401,3\n289#1:405,3\n299#1:409,3\n308#1:415,3\n65#1:360\n78#1:364\n95#1:368\n122#1:372\n151#1:376\n180#1:380\n255#1:384\n262#1:388\n268#1:392\n274#1:396\n279#1:400\n284#1:404\n289#1:408\n299#1:412\n308#1:418\n300#1:413,2\n*E\n"})
public class K<K, V> {
    public int OooO;
    public int OooO00o;

    @InterfaceC1993ka
    public final N<K, V> OooO0O0;

    @InterfaceC1993ka
    public final C3352oO0Oooo0 OooO0OO;
    public int OooO0Oo;
    public int OooO0o;
    public int OooO0o0;
    public int OooO0oO;
    public int OooO0oo;

    public K(@InterfaceC4663ooOoOooO(from = 1, to = Long.MAX_VALUE) int i) {
        this.OooO00o = i;
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0".toString());
        }
        this.OooO0O0 = new N<>(0, 0.75f);
        this.OooO0OO = new C3352oO0Oooo0();
    }

    public final int OooO() {
        int i;
        synchronized (this.OooO0OO) {
            i = this.OooO;
        }
        return i;
    }

    @InterfaceC0687Ja
    public V OooO00o(@InterfaceC1993ka K k) {
        C4897ooooo0.OooOOOo(k, C1167Xf.OooOO0);
        return null;
    }

    public final int OooO0O0() {
        int i;
        synchronized (this.OooO0OO) {
            i = this.OooO0o;
        }
        return i;
    }

    public void OooO0OO(boolean z, @InterfaceC1993ka K k, @InterfaceC1993ka V v, @InterfaceC0687Ja V v2) {
        C4897ooooo0.OooOOOo(k, C1167Xf.OooOO0);
        C4897ooooo0.OooOOOo(v, "oldValue");
    }

    public final void OooO0Oo() {
        OooOOo(-1);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @InterfaceC0687Ja
    public final V OooO0o(@InterfaceC1993ka K k) {
        V v;
        C4897ooooo0.OooOOOo(k, C1167Xf.OooOO0);
        synchronized (this.OooO0OO) {
            V vOooO00o = this.OooO0O0.OooO00o(k);
            if (vOooO00o != null) {
                this.OooO0oo++;
                return vOooO00o;
            }
            this.OooO++;
            V vOooO00o2 = OooO00o(k);
            if (vOooO00o2 == null) {
                return null;
            }
            synchronized (this.OooO0OO) {
                try {
                    this.OooO0o++;
                    v = (V) this.OooO0O0.OooO0Oo(k, vOooO00o2);
                    if (v != null) {
                        this.OooO0O0.OooO0Oo(k, v);
                    } else {
                        this.OooO0Oo += OooOOO(k, vOooO00o2);
                        C1736hE c1736hE = C1736hE.OooO00o;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (v != null) {
                OooO0OO(false, k, vOooO00o2, v);
                return v;
            }
            OooOOo(this.OooO00o);
            return vOooO00o2;
        }
    }

    public final int OooO0o0() {
        int i;
        synchronized (this.OooO0OO) {
            i = this.OooO0oO;
        }
        return i;
    }

    public final int OooO0oO() {
        int i;
        synchronized (this.OooO0OO) {
            i = this.OooO0oo;
        }
        return i;
    }

    public final int OooO0oo() {
        int i;
        synchronized (this.OooO0OO) {
            i = this.OooO00o;
        }
        return i;
    }

    @InterfaceC0687Ja
    public final V OooOO0(@InterfaceC1993ka K k, @InterfaceC1993ka V v) {
        V vOooO0Oo;
        C4897ooooo0.OooOOOo(k, C1167Xf.OooOO0);
        C4897ooooo0.OooOOOo(v, "value");
        synchronized (this.OooO0OO) {
            try {
                this.OooO0o0++;
                this.OooO0Oo += OooOOO(k, v);
                vOooO0Oo = this.OooO0O0.OooO0Oo(k, v);
                if (vOooO0Oo != null) {
                    this.OooO0Oo -= OooOOO(k, vOooO0Oo);
                }
                C1736hE c1736hE = C1736hE.OooO00o;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (vOooO0Oo != null) {
            OooO0OO(false, k, vOooO0Oo, v);
        }
        OooOOo(this.OooO00o);
        return vOooO0Oo;
    }

    public final int OooOO0O() {
        int i;
        synchronized (this.OooO0OO) {
            i = this.OooO0o0;
        }
        return i;
    }

    @InterfaceC0687Ja
    public final V OooOO0o(@InterfaceC1993ka K k) {
        V vOooO0o0;
        C4897ooooo0.OooOOOo(k, C1167Xf.OooOO0);
        synchronized (this.OooO0OO) {
            try {
                vOooO0o0 = this.OooO0O0.OooO0o0(k);
                if (vOooO0o0 != null) {
                    this.OooO0Oo -= OooOOO(k, vOooO0o0);
                }
                C1736hE c1736hE = C1736hE.OooO00o;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (vOooO0o0 != null) {
            OooO0OO(false, k, vOooO0o0, null);
        }
        return vOooO0o0;
    }

    public final int OooOOO(K k, V v) {
        int iOooOOOo = OooOOOo(k, v);
        if (iOooOOOo >= 0) {
            return iOooOOOo;
        }
        throw new IllegalStateException(("Negative size: " + k + '=' + v).toString());
    }

    public void OooOOO0(@InterfaceC4663ooOoOooO(from = 1, to = Long.MAX_VALUE) int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0".toString());
        }
        synchronized (this.OooO0OO) {
            this.OooO00o = i;
            C1736hE c1736hE = C1736hE.OooO00o;
        }
        OooOOo(i);
    }

    public final int OooOOOO() {
        int i;
        synchronized (this.OooO0OO) {
            i = this.OooO0Oo;
        }
        return i;
    }

    public int OooOOOo(@InterfaceC1993ka K k, @InterfaceC1993ka V v) {
        C4897ooooo0.OooOOOo(k, C1167Xf.OooOO0);
        C4897ooooo0.OooOOOo(v, "value");
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void OooOOo(int i) {
        Object key;
        Object value;
        while (true) {
            synchronized (this.OooO0OO) {
                try {
                    if (this.OooO0Oo < 0 || (this.OooO0O0.OooO0OO() && this.OooO0Oo != 0)) {
                        break;
                    }
                    if (this.OooO0Oo > i && !this.OooO0O0.OooO0OO()) {
                        Map.Entry entry = (Map.Entry) C3124o0ooooo0.o00O00o0(this.OooO0O0.OooO0O0());
                        if (entry == null) {
                            return;
                        }
                        key = entry.getKey();
                        value = entry.getValue();
                        this.OooO0O0.OooO0o0((K) key);
                        this.OooO0Oo -= OooOOO(key, value);
                        this.OooO0oO++;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
            OooO0OO(true, key, value, null);
        }
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!".toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public final Map<K, V> OooOOo0() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (this.OooO0OO) {
            try {
                Iterator<T> it = this.OooO0O0.OooO0O0().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                C1736hE c1736hE = C1736hE.OooO00o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public String toString() {
        String str;
        synchronized (this.OooO0OO) {
            try {
                int i = this.OooO0oo;
                int i2 = this.OooO + i;
                str = "LruCache[maxSize=" + this.OooO00o + ",hits=" + this.OooO0oo + ",misses=" + this.OooO + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
