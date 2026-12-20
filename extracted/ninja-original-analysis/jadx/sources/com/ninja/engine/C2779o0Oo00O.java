package com.ninja.engine;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.o0Oo00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2779o0Oo00O<K, V> extends AbstractMap<K, V> implements Serializable {
    public static final Comparator<Comparable> OooOoO = new OooO00o();
    public static final /* synthetic */ boolean OooOoOO = false;
    public Comparator<? super K> OooOOoo;
    public C2779o0Oo00O<K, V>.OooO0O0 OooOo;
    public int OooOo0;
    public C2781OooO0o0<K, V> OooOo00;
    public int OooOo0O;
    public final C2781OooO0o0<K, V> OooOo0o;
    public C2779o0Oo00O<K, V>.OooO0OO OooOoO0;

    /* JADX INFO: renamed from: com.ninja.engine.o0Oo00O$OooO00o */
    public static class OooO00o implements Comparator<Comparable> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0Oo00O$OooO0O0 */
    public class OooO0O0 extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: com.ninja.engine.o0Oo00O$OooO0O0$OooO00o */
        public class OooO00o extends C2779o0Oo00O<K, V>.AbstractC2780OooO0Oo<Map.Entry<K, V>> {
            public OooO00o() {
                super();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return OooO00o();
            }
        }

        public OooO0O0() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C2779o0Oo00O.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && C2779o0Oo00O.this.OooO0OO((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new OooO00o();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            C2781OooO0o0<K, V> c2781OooO0o0OooO0OO;
            if (!(obj instanceof Map.Entry) || (c2781OooO0o0OooO0OO = C2779o0Oo00O.this.OooO0OO((Map.Entry) obj)) == null) {
                return false;
            }
            C2779o0Oo00O.this.OooO0oo(c2781OooO0o0OooO0OO, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C2779o0Oo00O.this.OooOo0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0Oo00O$OooO0OO */
    public final class OooO0OO extends AbstractSet<K> {

        /* JADX INFO: renamed from: com.ninja.engine.o0Oo00O$OooO0OO$OooO00o */
        public class OooO00o extends C2779o0Oo00O<K, V>.AbstractC2780OooO0Oo<K> {
            public OooO00o() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return OooO00o().OooOo;
            }
        }

        public OooO0OO() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C2779o0Oo00O.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C2779o0Oo00O.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new OooO00o();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return C2779o0Oo00O.this.OooO(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C2779o0Oo00O.this.OooOo0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0Oo00O$OooO0Oo, reason: case insensitive filesystem */
    public abstract class AbstractC2780OooO0Oo<T> implements Iterator<T> {
        public C2781OooO0o0<K, V> OooOOoo;
        public int OooOo0;
        public C2781OooO0o0<K, V> OooOo00 = null;

        public AbstractC2780OooO0Oo() {
            this.OooOOoo = C2779o0Oo00O.this.OooOo0o.OooOo0O;
            this.OooOo0 = C2779o0Oo00O.this.OooOo0O;
        }

        public final C2781OooO0o0<K, V> OooO00o() {
            C2781OooO0o0<K, V> c2781OooO0o0 = this.OooOOoo;
            C2779o0Oo00O c2779o0Oo00O = C2779o0Oo00O.this;
            if (c2781OooO0o0 == c2779o0Oo00O.OooOo0o) {
                throw new NoSuchElementException();
            }
            if (c2779o0Oo00O.OooOo0O != this.OooOo0) {
                throw new ConcurrentModificationException();
            }
            this.OooOOoo = c2781OooO0o0.OooOo0O;
            this.OooOo00 = c2781OooO0o0;
            return c2781OooO0o0;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.OooOOoo != C2779o0Oo00O.this.OooOo0o;
        }

        @Override // java.util.Iterator
        public final void remove() {
            C2781OooO0o0<K, V> c2781OooO0o0 = this.OooOo00;
            if (c2781OooO0o0 == null) {
                throw new IllegalStateException();
            }
            C2779o0Oo00O.this.OooO0oo(c2781OooO0o0, true);
            this.OooOo00 = null;
            this.OooOo0 = C2779o0Oo00O.this.OooOo0O;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0Oo00O$OooO0o0, reason: case insensitive filesystem */
    public static final class C2781OooO0o0<K, V> implements Map.Entry<K, V> {
        public C2781OooO0o0<K, V> OooOOoo;
        public final K OooOo;
        public C2781OooO0o0<K, V> OooOo0;
        public C2781OooO0o0<K, V> OooOo00;
        public C2781OooO0o0<K, V> OooOo0O;
        public C2781OooO0o0<K, V> OooOo0o;
        public int OooOoO;
        public V OooOoO0;

        public C2781OooO0o0() {
            this.OooOo = null;
            this.OooOo0o = this;
            this.OooOo0O = this;
        }

        public C2781OooO0o0<K, V> OooO00o() {
            C2781OooO0o0<K, V> c2781OooO0o0 = this;
            for (C2781OooO0o0<K, V> c2781OooO0o1 = this.OooOo00; c2781OooO0o1 != null; c2781OooO0o1 = c2781OooO0o1.OooOo00) {
                c2781OooO0o0 = c2781OooO0o1;
            }
            return c2781OooO0o0;
        }

        public C2781OooO0o0<K, V> OooO0O0() {
            C2781OooO0o0<K, V> c2781OooO0o0 = this;
            for (C2781OooO0o0<K, V> c2781OooO0o1 = this.OooOo0; c2781OooO0o1 != null; c2781OooO0o1 = c2781OooO0o1.OooOo0) {
                c2781OooO0o0 = c2781OooO0o1;
            }
            return c2781OooO0o0;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k = this.OooOo;
            if (k == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k.equals(entry.getKey())) {
                return false;
            }
            V v = this.OooOoO0;
            Object value = entry.getValue();
            if (v == null) {
                if (value != null) {
                    return false;
                }
            } else if (!v.equals(value)) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.OooOo;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.OooOoO0;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.OooOo;
            int iHashCode = k == null ? 0 : k.hashCode();
            V v = this.OooOoO0;
            return iHashCode ^ (v != null ? v.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.OooOoO0;
            this.OooOoO0 = v;
            return v2;
        }

        public String toString() {
            return this.OooOo + "=" + this.OooOoO0;
        }

        public C2781OooO0o0(C2781OooO0o0<K, V> c2781OooO0o0, K k, C2781OooO0o0<K, V> c2781OooO0o1, C2781OooO0o0<K, V> c2781OooO0o2) {
            this.OooOOoo = c2781OooO0o0;
            this.OooOo = k;
            this.OooOoO = 1;
            this.OooOo0O = c2781OooO0o1;
            this.OooOo0o = c2781OooO0o2;
            c2781OooO0o2.OooOo0O = this;
            c2781OooO0o1.OooOo0o = this;
        }
    }

    public C2779o0Oo00O() {
        this(OooOoO);
    }

    public C2781OooO0o0<K, V> OooO(Object obj) {
        C2781OooO0o0<K, V> c2781OooO0o0OooO0o0 = OooO0o0(obj);
        if (c2781OooO0o0OooO0o0 != null) {
            OooO0oo(c2781OooO0o0OooO0o0, true);
        }
        return c2781OooO0o0OooO0o0;
    }

    public final boolean OooO00o(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public C2781OooO0o0<K, V> OooO0O0(K k, boolean z) {
        int iCompareTo;
        C2781OooO0o0<K, V> c2781OooO0o0;
        Comparator<? super K> comparator = this.OooOOoo;
        C2781OooO0o0<K, V> c2781OooO0o1 = this.OooOo00;
        if (c2781OooO0o1 != null) {
            Comparable comparable = comparator == OooOoO ? (Comparable) k : null;
            while (true) {
                K k2 = c2781OooO0o1.OooOo;
                iCompareTo = comparable != null ? comparable.compareTo(k2) : comparator.compare(k, k2);
                if (iCompareTo == 0) {
                    return c2781OooO0o1;
                }
                C2781OooO0o0<K, V> c2781OooO0o2 = iCompareTo < 0 ? c2781OooO0o1.OooOo00 : c2781OooO0o1.OooOo0;
                if (c2781OooO0o2 == null) {
                    break;
                }
                c2781OooO0o1 = c2781OooO0o2;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z) {
            return null;
        }
        C2781OooO0o0<K, V> c2781OooO0o3 = this.OooOo0o;
        if (c2781OooO0o1 != null) {
            c2781OooO0o0 = new C2781OooO0o0<>(c2781OooO0o1, k, c2781OooO0o3, c2781OooO0o3.OooOo0o);
            if (iCompareTo < 0) {
                c2781OooO0o1.OooOo00 = c2781OooO0o0;
            } else {
                c2781OooO0o1.OooOo0 = c2781OooO0o0;
            }
            OooO0oO(c2781OooO0o1, true);
        } else {
            if (comparator == OooOoO && !(k instanceof Comparable)) {
                throw new ClassCastException(k.getClass().getName() + " is not Comparable");
            }
            c2781OooO0o0 = new C2781OooO0o0<>(c2781OooO0o1, k, c2781OooO0o3, c2781OooO0o3.OooOo0o);
            this.OooOo00 = c2781OooO0o0;
        }
        this.OooOo0++;
        this.OooOo0O++;
        return c2781OooO0o0;
    }

    public C2781OooO0o0<K, V> OooO0OO(Map.Entry<?, ?> entry) {
        C2781OooO0o0<K, V> c2781OooO0o0OooO0o0 = OooO0o0(entry.getKey());
        if (c2781OooO0o0OooO0o0 == null || !OooO00o(c2781OooO0o0OooO0o0.OooOoO0, entry.getValue())) {
            return null;
        }
        return c2781OooO0o0OooO0o0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2781OooO0o0<K, V> OooO0o0(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return OooO0O0(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public final void OooO0oO(C2781OooO0o0<K, V> c2781OooO0o0, boolean z) {
        while (c2781OooO0o0 != null) {
            C2781OooO0o0<K, V> c2781OooO0o1 = c2781OooO0o0.OooOo00;
            C2781OooO0o0<K, V> c2781OooO0o2 = c2781OooO0o0.OooOo0;
            int i = c2781OooO0o1 != null ? c2781OooO0o1.OooOoO : 0;
            int i2 = c2781OooO0o2 != null ? c2781OooO0o2.OooOoO : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                C2781OooO0o0<K, V> c2781OooO0o3 = c2781OooO0o2.OooOo00;
                C2781OooO0o0<K, V> c2781OooO0o4 = c2781OooO0o2.OooOo0;
                int i4 = (c2781OooO0o3 != null ? c2781OooO0o3.OooOoO : 0) - (c2781OooO0o4 != null ? c2781OooO0o4.OooOoO : 0);
                if (i4 != -1 && (i4 != 0 || z)) {
                    OooOO0o(c2781OooO0o2);
                }
                OooOO0O(c2781OooO0o0);
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                C2781OooO0o0<K, V> c2781OooO0o5 = c2781OooO0o1.OooOo00;
                C2781OooO0o0<K, V> c2781OooO0o6 = c2781OooO0o1.OooOo0;
                int i5 = (c2781OooO0o5 != null ? c2781OooO0o5.OooOoO : 0) - (c2781OooO0o6 != null ? c2781OooO0o6.OooOoO : 0);
                if (i5 != 1 && (i5 != 0 || z)) {
                    OooOO0O(c2781OooO0o1);
                }
                OooOO0o(c2781OooO0o0);
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                c2781OooO0o0.OooOoO = i + 1;
                if (z) {
                    return;
                }
            } else {
                c2781OooO0o0.OooOoO = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            c2781OooO0o0 = c2781OooO0o0.OooOOoo;
        }
    }

    public void OooO0oo(C2781OooO0o0<K, V> c2781OooO0o0, boolean z) {
        int i;
        if (z) {
            C2781OooO0o0<K, V> c2781OooO0o1 = c2781OooO0o0.OooOo0o;
            c2781OooO0o1.OooOo0O = c2781OooO0o0.OooOo0O;
            c2781OooO0o0.OooOo0O.OooOo0o = c2781OooO0o1;
        }
        C2781OooO0o0<K, V> c2781OooO0o2 = c2781OooO0o0.OooOo00;
        C2781OooO0o0<K, V> c2781OooO0o3 = c2781OooO0o0.OooOo0;
        C2781OooO0o0<K, V> c2781OooO0o4 = c2781OooO0o0.OooOOoo;
        int i2 = 0;
        if (c2781OooO0o2 == null || c2781OooO0o3 == null) {
            if (c2781OooO0o2 != null) {
                OooOO0(c2781OooO0o0, c2781OooO0o2);
                c2781OooO0o0.OooOo00 = null;
            } else if (c2781OooO0o3 != null) {
                OooOO0(c2781OooO0o0, c2781OooO0o3);
                c2781OooO0o0.OooOo0 = null;
            } else {
                OooOO0(c2781OooO0o0, null);
            }
            OooO0oO(c2781OooO0o4, false);
            this.OooOo0--;
            this.OooOo0O++;
            return;
        }
        C2781OooO0o0<K, V> c2781OooO0o0OooO0O0 = c2781OooO0o2.OooOoO > c2781OooO0o3.OooOoO ? c2781OooO0o2.OooO0O0() : c2781OooO0o3.OooO00o();
        OooO0oo(c2781OooO0o0OooO0O0, false);
        C2781OooO0o0<K, V> c2781OooO0o5 = c2781OooO0o0.OooOo00;
        if (c2781OooO0o5 != null) {
            i = c2781OooO0o5.OooOoO;
            c2781OooO0o0OooO0O0.OooOo00 = c2781OooO0o5;
            c2781OooO0o5.OooOOoo = c2781OooO0o0OooO0O0;
            c2781OooO0o0.OooOo00 = null;
        } else {
            i = 0;
        }
        C2781OooO0o0<K, V> c2781OooO0o6 = c2781OooO0o0.OooOo0;
        if (c2781OooO0o6 != null) {
            i2 = c2781OooO0o6.OooOoO;
            c2781OooO0o0OooO0O0.OooOo0 = c2781OooO0o6;
            c2781OooO0o6.OooOOoo = c2781OooO0o0OooO0O0;
            c2781OooO0o0.OooOo0 = null;
        }
        c2781OooO0o0OooO0O0.OooOoO = Math.max(i, i2) + 1;
        OooOO0(c2781OooO0o0, c2781OooO0o0OooO0O0);
    }

    public final void OooOO0(C2781OooO0o0<K, V> c2781OooO0o0, C2781OooO0o0<K, V> c2781OooO0o1) {
        C2781OooO0o0<K, V> c2781OooO0o2 = c2781OooO0o0.OooOOoo;
        c2781OooO0o0.OooOOoo = null;
        if (c2781OooO0o1 != null) {
            c2781OooO0o1.OooOOoo = c2781OooO0o2;
        }
        if (c2781OooO0o2 == null) {
            this.OooOo00 = c2781OooO0o1;
        } else if (c2781OooO0o2.OooOo00 == c2781OooO0o0) {
            c2781OooO0o2.OooOo00 = c2781OooO0o1;
        } else {
            c2781OooO0o2.OooOo0 = c2781OooO0o1;
        }
    }

    public final void OooOO0O(C2781OooO0o0<K, V> c2781OooO0o0) {
        C2781OooO0o0<K, V> c2781OooO0o1 = c2781OooO0o0.OooOo00;
        C2781OooO0o0<K, V> c2781OooO0o2 = c2781OooO0o0.OooOo0;
        C2781OooO0o0<K, V> c2781OooO0o3 = c2781OooO0o2.OooOo00;
        C2781OooO0o0<K, V> c2781OooO0o4 = c2781OooO0o2.OooOo0;
        c2781OooO0o0.OooOo0 = c2781OooO0o3;
        if (c2781OooO0o3 != null) {
            c2781OooO0o3.OooOOoo = c2781OooO0o0;
        }
        OooOO0(c2781OooO0o0, c2781OooO0o2);
        c2781OooO0o2.OooOo00 = c2781OooO0o0;
        c2781OooO0o0.OooOOoo = c2781OooO0o2;
        int iMax = Math.max(c2781OooO0o1 != null ? c2781OooO0o1.OooOoO : 0, c2781OooO0o3 != null ? c2781OooO0o3.OooOoO : 0) + 1;
        c2781OooO0o0.OooOoO = iMax;
        c2781OooO0o2.OooOoO = Math.max(iMax, c2781OooO0o4 != null ? c2781OooO0o4.OooOoO : 0) + 1;
    }

    public final void OooOO0o(C2781OooO0o0<K, V> c2781OooO0o0) {
        C2781OooO0o0<K, V> c2781OooO0o1 = c2781OooO0o0.OooOo00;
        C2781OooO0o0<K, V> c2781OooO0o2 = c2781OooO0o0.OooOo0;
        C2781OooO0o0<K, V> c2781OooO0o3 = c2781OooO0o1.OooOo00;
        C2781OooO0o0<K, V> c2781OooO0o4 = c2781OooO0o1.OooOo0;
        c2781OooO0o0.OooOo00 = c2781OooO0o4;
        if (c2781OooO0o4 != null) {
            c2781OooO0o4.OooOOoo = c2781OooO0o0;
        }
        OooOO0(c2781OooO0o0, c2781OooO0o1);
        c2781OooO0o1.OooOo0 = c2781OooO0o0;
        c2781OooO0o0.OooOOoo = c2781OooO0o1;
        int iMax = Math.max(c2781OooO0o2 != null ? c2781OooO0o2.OooOoO : 0, c2781OooO0o4 != null ? c2781OooO0o4.OooOoO : 0) + 1;
        c2781OooO0o0.OooOoO = iMax;
        c2781OooO0o1.OooOoO = Math.max(iMax, c2781OooO0o3 != null ? c2781OooO0o3.OooOoO : 0) + 1;
    }

    public final Object OooOOO0() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.OooOo00 = null;
        this.OooOo0 = 0;
        this.OooOo0O++;
        C2781OooO0o0<K, V> c2781OooO0o0 = this.OooOo0o;
        c2781OooO0o0.OooOo0o = c2781OooO0o0;
        c2781OooO0o0.OooOo0O = c2781OooO0o0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return OooO0o0(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        C2779o0Oo00O<K, V>.OooO0O0 oooO0O0 = this.OooOo;
        if (oooO0O0 != null) {
            return oooO0O0;
        }
        C2779o0Oo00O<K, V>.OooO0O0 oooO0O1 = new OooO0O0();
        this.OooOo = oooO0O1;
        return oooO0O1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        C2781OooO0o0<K, V> c2781OooO0o0OooO0o0 = OooO0o0(obj);
        if (c2781OooO0o0OooO0o0 != null) {
            return c2781OooO0o0OooO0o0.OooOoO0;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        C2779o0Oo00O<K, V>.OooO0OO oooO0OO = this.OooOoO0;
        if (oooO0OO != null) {
            return oooO0OO;
        }
        C2779o0Oo00O<K, V>.OooO0OO oooO0OO2 = new OooO0OO();
        this.OooOoO0 = oooO0OO2;
        return oooO0OO2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        C2781OooO0o0<K, V> c2781OooO0o0OooO0O0 = OooO0O0(k, true);
        V v2 = c2781OooO0o0OooO0O0.OooOoO0;
        c2781OooO0o0OooO0O0.OooOoO0 = v;
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        C2781OooO0o0<K, V> c2781OooO0o0OooO = OooO(obj);
        if (c2781OooO0o0OooO != null) {
            return c2781OooO0o0OooO.OooOoO0;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.OooOo0;
    }

    public C2779o0Oo00O(Comparator<? super K> comparator) {
        this.OooOo0 = 0;
        this.OooOo0O = 0;
        this.OooOo0o = new C2781OooO0o0<>();
        this.OooOOoo = comparator == null ? OooOoO : comparator;
    }
}
