package com.ninja.engine;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: com.ninja.engine.oO00o0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3223oO00o0O<K, V> extends AbstractC0895Oooo0<K, V> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater OooOo00 = AtomicIntegerFieldUpdater.newUpdater(C3223oO00o0O.class, "_size");

    @InterfaceC0687Ja
    public final ReferenceQueue<K> OooOOoo;

    @InterfaceC1993ka
    private volatile /* synthetic */ int _size;

    @InterfaceC1993ka
    volatile /* synthetic */ Object core;

    /* JADX INFO: renamed from: com.ninja.engine.oO00o0O$OooO00o */
    public final class OooO00o {
        public static final /* synthetic */ AtomicIntegerFieldUpdater OooO0oO = AtomicIntegerFieldUpdater.newUpdater(OooO00o.class, "load");
        public final int OooO00o;
        public final int OooO0O0;
        public final int OooO0OO;

        @InterfaceC1993ka
        public /* synthetic */ AtomicReferenceArray OooO0Oo;

        @InterfaceC1993ka
        public /* synthetic */ AtomicReferenceArray OooO0o0;

        @InterfaceC1993ka
        private volatile /* synthetic */ int load = 0;

        /* JADX INFO: renamed from: com.ninja.engine.oO00o0O$OooO00o$OooO00o, reason: collision with other inner class name */
        public final class C0104OooO00o<E> implements Iterator<E>, InterfaceC4856oooo0oO {

            @InterfaceC1993ka
            public final InterfaceC4244oo0OO0oo<K, V, E> OooOOoo;
            public K OooOo0;
            public int OooOo00 = -1;
            public V OooOo0O;

            /* JADX WARN: Multi-variable type inference failed */
            public C0104OooO00o(InterfaceC4244oo0OO0oo<? super K, ? super V, ? extends E> interfaceC4244oo0OO0oo) {
                this.OooOOoo = interfaceC4244oo0OO0oo;
                OooO00o();
            }

            public final void OooO00o() {
                K k;
                while (true) {
                    int i = this.OooOo00 + 1;
                    this.OooOo00 = i;
                    if (i >= OooO00o.this.OooO00o) {
                        return;
                    }
                    C4426ooO00oo0 c4426ooO00oo0 = (C4426ooO00oo0) OooO00o.this.OooO0Oo.get(this.OooOo00);
                    if (c4426ooO00oo0 != null && (k = (K) c4426ooO00oo0.get()) != null) {
                        this.OooOo0 = k;
                        Object obj = (V) OooO00o.this.OooO0o0.get(this.OooOo00);
                        if (obj instanceof S0) {
                            obj = (V) ((S0) obj).OooO00o;
                        }
                        if (obj != null) {
                            this.OooOo0O = (V) obj;
                            return;
                        }
                    }
                }
            }

            @Override // java.util.Iterator
            @InterfaceC1993ka
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public Void remove() {
                oO0OOOOo.OooO0o0();
                throw new O000000O();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.OooOo00 < OooO00o.this.OooO00o;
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
            @Override // java.util.Iterator
            public E next() {
                if (this.OooOo00 >= OooO00o.this.OooO00o) {
                    throw new NoSuchElementException();
                }
                InterfaceC4244oo0OO0oo<K, V, E> interfaceC4244oo0OO0oo = this.OooOOoo;
                K k = this.OooOo0;
                if (k == false) {
                    C4897ooooo0.OoooO0O(C1167Xf.OooOO0);
                    k = (K) C1736hE.OooO00o;
                }
                V v = this.OooOo0O;
                if (v == false) {
                    C4897ooooo0.OoooO0O("value");
                    v = (V) C1736hE.OooO00o;
                }
                E e = (E) interfaceC4244oo0OO0oo.Ooooo00(k, v);
                OooO00o();
                return e;
            }
        }

        public OooO00o(int i) {
            this.OooO00o = i;
            this.OooO0O0 = Integer.numberOfLeadingZeros(i) + 1;
            this.OooO0OO = (i * 2) / 3;
            this.OooO0Oo = new AtomicReferenceArray(i);
            this.OooO0o0 = new AtomicReferenceArray(i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object OooO0oO(OooO00o oooO00o, Object obj, Object obj2, C4426ooO00oo0 c4426ooO00oo0, int i, Object obj3) {
            if ((i & 4) != 0) {
                c4426ooO00oo0 = null;
            }
            return oooO00o.OooO0o(obj, obj2, c4426ooO00oo0);
        }

        public final void OooO(int i) {
            Object obj;
            do {
                obj = this.OooO0o0.get(i);
                if (obj == null || (obj instanceof S0)) {
                    return;
                }
            } while (!C3226oO00o0O0.OooO00o(this.OooO0o0, i, obj, null));
            C3223oO00o0O.this.OooOO0();
        }

        public final void OooO0O0(@InterfaceC1993ka C4426ooO00oo0<?> c4426ooO00oo0) {
            int iOooO0Oo = OooO0Oo(c4426ooO00oo0.OooO00o);
            while (true) {
                C4426ooO00oo0<?> c4426ooO00oo1 = (C4426ooO00oo0) this.OooO0Oo.get(iOooO0Oo);
                if (c4426ooO00oo1 == null) {
                    return;
                }
                if (c4426ooO00oo1 == c4426ooO00oo0) {
                    OooO(iOooO0Oo);
                    return;
                } else {
                    if (iOooO0Oo == 0) {
                        iOooO0Oo = this.OooO00o;
                    }
                    iOooO0Oo--;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @InterfaceC0687Ja
        public final V OooO0OO(@InterfaceC1993ka K k) {
            int iOooO0Oo = OooO0Oo(k.hashCode());
            while (true) {
                C4426ooO00oo0 c4426ooO00oo0 = (C4426ooO00oo0) this.OooO0Oo.get(iOooO0Oo);
                if (c4426ooO00oo0 == null) {
                    return null;
                }
                T t = c4426ooO00oo0.get();
                if (C4897ooooo0.OooO0oO(k, t)) {
                    V v = (V) this.OooO0o0.get(iOooO0Oo);
                    return v instanceof S0 ? (V) ((S0) v).OooO00o : v;
                }
                if (t == 0) {
                    OooO(iOooO0Oo);
                }
                if (iOooO0Oo == 0) {
                    iOooO0Oo = this.OooO00o;
                }
                iOooO0Oo--;
            }
        }

        public final int OooO0Oo(int i) {
            return (i * (-1640531527)) >>> this.OooO0O0;
        }

        @InterfaceC0687Ja
        public final Object OooO0o(@InterfaceC1993ka K k, @InterfaceC0687Ja V v, @InterfaceC0687Ja C4426ooO00oo0<K> c4426ooO00oo0) {
            int i;
            Object obj;
            int iOooO0Oo = OooO0Oo(k.hashCode());
            boolean z = false;
            while (true) {
                C4426ooO00oo0 c4426ooO00oo1 = (C4426ooO00oo0) this.OooO0Oo.get(iOooO0Oo);
                if (c4426ooO00oo1 != null) {
                    T t = c4426ooO00oo1.get();
                    if (C4897ooooo0.OooO0oO(k, t)) {
                        if (!z) {
                            break;
                        }
                        OooO0oO.decrementAndGet(this);
                        break;
                    }
                    if (t == 0) {
                        OooO(iOooO0Oo);
                    }
                    if (iOooO0Oo == 0) {
                        iOooO0Oo = this.OooO00o;
                    }
                    iOooO0Oo--;
                } else if (v != null) {
                    if (!z) {
                        do {
                            i = this.load;
                            if (i >= this.OooO0OO) {
                                return oO0OOOOo.OooO0OO;
                            }
                        } while (!OooO0oO.compareAndSet(this, i, i + 1));
                        z = true;
                    }
                    if (c4426ooO00oo0 == null) {
                        c4426ooO00oo0 = new C4426ooO00oo0<>(k, C3223oO00o0O.this.OooOOoo);
                    }
                    if (C3226oO00o0O0.OooO00o(this.OooO0Oo, iOooO0Oo, null, c4426ooO00oo0)) {
                        break;
                    }
                } else {
                    return null;
                }
            }
            do {
                obj = this.OooO0o0.get(iOooO0Oo);
                if (obj instanceof S0) {
                    return oO0OOOOo.OooO0OO;
                }
            } while (!C3226oO00o0O0.OooO00o(this.OooO0o0, iOooO0Oo, obj, v));
            return obj;
        }

        @InterfaceC1993ka
        public final <E> Iterator<E> OooO0o0(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super V, ? extends E> interfaceC4244oo0OO0oo) {
            return new C0104OooO00o(interfaceC4244oo0OO0oo);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @InterfaceC1993ka
        public final C3223oO00o0O<K, V>.OooO00o OooO0oo() {
            Object obj;
            while (true) {
                C3223oO00o0O<K, V>.OooO00o oooO00o = (C3223oO00o0O<K, V>.OooO00o) C3223oO00o0O.this.new OooO00o(Integer.highestOneBit(C0555Ek.OooOo0(C3223oO00o0O.this.size(), 4)) * 4);
                int i = this.OooO00o;
                for (int i2 = 0; i2 < i; i2++) {
                    C4426ooO00oo0 c4426ooO00oo0 = (C4426ooO00oo0) this.OooO0Oo.get(i2);
                    Object obj2 = c4426ooO00oo0 != null ? c4426ooO00oo0.get() : null;
                    if (c4426ooO00oo0 != null && obj2 == null) {
                        OooO(i2);
                    }
                    do {
                        obj = this.OooO0o0.get(i2);
                        if (obj instanceof S0) {
                            obj = ((S0) obj).OooO00o;
                            break;
                        }
                    } while (!C3226oO00o0O0.OooO00o(this.OooO0o0, i2, obj, oO0OOOOo.OooO0Oo(obj)));
                    if (obj2 == null || obj == null || oooO00o.OooO0o(obj2, obj, c4426ooO00oo0) != oO0OOOOo.OooO0OO) {
                    }
                }
                return oooO00o;
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00o0O$OooO0O0 */
    public static final class OooO0O0<K, V> implements Map.Entry<K, V>, InterfaceC4861oooo0oo0.OooO00o {
        public final K OooOOoo;
        public final V OooOo00;

        public OooO0O0(K k, V v) {
            this.OooOOoo = k;
            this.OooOo00 = v;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.OooOOoo;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.OooOo00;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            oO0OOOOo.OooO0o0();
            throw new O000000O();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00o0O$OooO0OO */
    public final class OooO0OO<E> extends AbstractC0899Oooo0O0<E> {

        @InterfaceC1993ka
        public final InterfaceC4244oo0OO0oo<K, V, E> OooOOoo;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(InterfaceC4244oo0OO0oo<? super K, ? super V, ? extends E> interfaceC4244oo0OO0oo) {
            this.OooOOoo = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.AbstractC0899Oooo0O0
        public int OooO00o() {
            return C3223oO00o0O.this.size();
        }

        @Override // com.ninja.engine.AbstractC0899Oooo0O0, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(E e) {
            oO0OOOOo.OooO0o0();
            throw new O000000O();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        @InterfaceC1993ka
        public Iterator<E> iterator() {
            return ((OooO00o) C3223oO00o0O.this.core).OooO0o0(this.OooOOoo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00o0O$OooO0Oo, reason: case insensitive filesystem */
    public static final class C3224OooO0Oo extends O000OO0O implements InterfaceC4244oo0OO0oo<K, V, Map.Entry<K, V>> {
        public static final C3224OooO0Oo OooOo00 = new C3224OooO0Oo();

        public C3224OooO0Oo() {
            super(2);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Map.Entry<K, V> Ooooo00(@InterfaceC1993ka K k, @InterfaceC1993ka V v) {
            return new OooO0O0(k, v);
        }
    }

    public C3223oO00o0O() {
        this(false, 1, null);
    }

    public final void OooO(C4426ooO00oo0<?> c4426ooO00oo0) {
        ((OooO00o) this.core).OooO0O0(c4426ooO00oo0);
    }

    @Override // com.ninja.engine.AbstractC0895Oooo0
    @InterfaceC1993ka
    public Set<Map.Entry<K, V>> OooO00o() {
        return new OooO0OO(C3224OooO0Oo.OooOo00);
    }

    @Override // com.ninja.engine.AbstractC0895Oooo0
    @InterfaceC1993ka
    public Set<K> OooO0O0() {
        return new OooO0OO(C3225OooO0o0.OooOo00);
    }

    @Override // com.ninja.engine.AbstractC0895Oooo0
    public int OooO0OO() {
        return this._size;
    }

    public final void OooOO0() {
        OooOo00.decrementAndGet(this);
    }

    public final synchronized V OooOO0O(K k, V v) {
        V v2;
        OooO00o oooO00oOooO0oo = (OooO00o) this.core;
        while (true) {
            v2 = (V) OooO00o.OooO0oO(oooO00oOooO0oo, k, v, null, 4, null);
            if (v2 == oO0OOOOo.OooO0OO) {
                oooO00oOooO0oo = oooO00oOooO0oo.OooO0oo();
                this.core = oooO00oOooO0oo;
            }
        }
        return v2;
    }

    public final void OooOO0o() {
        if (this.OooOOoo == null) {
            throw new IllegalStateException("Must be created with weakRefQueue = true".toString());
        }
        while (true) {
            try {
                Reference<? extends K> referenceRemove = this.OooOOoo.remove();
                if (referenceRemove == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.debug.internal.HashedWeakRef<*>");
                }
                OooO((C4426ooO00oo0) referenceRemove);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Iterator<K> it = keySet().iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    @InterfaceC0687Ja
    public V get(@InterfaceC0687Ja Object obj) {
        if (obj == null) {
            return null;
        }
        return (V) ((OooO00o) this.core).OooO0OO(obj);
    }

    @Override // com.ninja.engine.AbstractC0895Oooo0, java.util.AbstractMap, java.util.Map
    @InterfaceC0687Ja
    public V put(@InterfaceC1993ka K k, @InterfaceC1993ka V v) {
        V vOooOO0O = (V) OooO00o.OooO0oO((OooO00o) this.core, k, v, null, 4, null);
        if (vOooOO0O == oO0OOOOo.OooO0OO) {
            vOooOO0O = OooOO0O(k, v);
        }
        if (vOooOO0O == null) {
            OooOo00.incrementAndGet(this);
        }
        return vOooOO0O;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    @InterfaceC0687Ja
    public V remove(@InterfaceC0687Ja Object obj) {
        if (obj == 0) {
            return null;
        }
        V vOooOO0O = (V) OooO00o.OooO0oO((OooO00o) this.core, obj, null, null, 4, null);
        if (vOooOO0O == oO0OOOOo.OooO0OO) {
            vOooOO0O = OooOO0O(obj, null);
        }
        if (vOooOO0O != null) {
            OooOo00.decrementAndGet(this);
        }
        return vOooOO0O;
    }

    public C3223oO00o0O(boolean z) {
        this._size = 0;
        this.core = new OooO00o(16);
        this.OooOOoo = z ? new ReferenceQueue<>() : null;
    }

    public /* synthetic */ C3223oO00o0O(boolean z, int i, C3469oOO000oo c3469oOO000oo) {
        this((i & 1) != 0 ? false : z);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00o0O$OooO0o0, reason: case insensitive filesystem */
    public static final class C3225OooO0o0 extends O000OO0O implements InterfaceC4244oo0OO0oo<K, V, K> {
        public static final C3225OooO0o0 OooOo00 = new C3225OooO0o0();

        public C3225OooO0o0() {
            super(2);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC1993ka
        public final K Ooooo00(@InterfaceC1993ka K k, @InterfaceC1993ka V v) {
            return k;
        }
    }
}
