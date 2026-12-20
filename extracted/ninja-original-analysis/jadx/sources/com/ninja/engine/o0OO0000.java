package com.ninja.engine;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class o0OO0000<K, V> extends AbstractMap<K, V> implements Serializable {
    public static final Comparator<Comparable> OooOoOO = new OooO0OO();
    public static final /* synthetic */ boolean OooOoo0 = false;
    public Comparator<? super K> OooOOoo;
    public int OooOo;
    public final C2691OooO0oO<K, V> OooOo0;
    public C2691OooO0oO<K, V>[] OooOo00;
    public int OooOo0O;
    public int OooOo0o;
    public o0OO0000<K, V>.OooO0O0 OooOoO;
    public o0OO0000<K, V>.OooO00o OooOoO0;

    public final class OooO00o extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: com.ninja.engine.o0OO0000$OooO00o$OooO00o, reason: collision with other inner class name */
        public class C0087OooO00o extends o0OO0000<K, V>.OooO0o<Map.Entry<K, V>> {
            public C0087OooO00o() {
                super();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return OooO00o();
            }
        }

        public OooO00o() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            o0OO0000.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && o0OO0000.this.OooO0oO((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new C0087OooO00o();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            C2691OooO0oO<K, V> c2691OooO0oOOooO0oO;
            if (!(obj instanceof Map.Entry) || (c2691OooO0oOOooO0oO = o0OO0000.this.OooO0oO((Map.Entry) obj)) == null) {
                return false;
            }
            o0OO0000.this.OooOO0(c2691OooO0oOOooO0oO, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return o0OO0000.this.OooOo0O;
        }
    }

    public final class OooO0O0 extends AbstractSet<K> {

        public class OooO00o extends o0OO0000<K, V>.OooO0o<K> {
            public OooO00o() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return OooO00o().OooOo;
            }
        }

        public OooO0O0() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            o0OO0000.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return o0OO0000.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new OooO00o();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return o0OO0000.this.OooOO0O(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return o0OO0000.this.OooOo0O;
        }
    }

    public static class OooO0OO implements Comparator<Comparable> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OO0000$OooO0Oo, reason: case insensitive filesystem */
    public static final class C2689OooO0Oo<K, V> {
        public C2691OooO0oO<K, V> OooO00o;
        public int OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;

        public void OooO00o(C2691OooO0oO<K, V> c2691OooO0oO) {
            c2691OooO0oO.OooOo0 = null;
            c2691OooO0oO.OooOOoo = null;
            c2691OooO0oO.OooOo00 = null;
            c2691OooO0oO.OooOoOO = 1;
            int i = this.OooO0O0;
            if (i > 0) {
                int i2 = this.OooO0Oo;
                if ((i2 & 1) == 0) {
                    this.OooO0Oo = i2 + 1;
                    this.OooO0O0 = i - 1;
                    this.OooO0OO++;
                }
            }
            c2691OooO0oO.OooOOoo = this.OooO00o;
            this.OooO00o = c2691OooO0oO;
            int i3 = this.OooO0Oo;
            int i4 = i3 + 1;
            this.OooO0Oo = i4;
            int i5 = this.OooO0O0;
            if (i5 > 0 && (i4 & 1) == 0) {
                this.OooO0Oo = i3 + 2;
                this.OooO0O0 = i5 - 1;
                this.OooO0OO++;
            }
            int i6 = 4;
            while (true) {
                int i7 = i6 - 1;
                if ((this.OooO0Oo & i7) != i7) {
                    return;
                }
                int i8 = this.OooO0OO;
                if (i8 == 0) {
                    C2691OooO0oO<K, V> c2691OooO0oO2 = this.OooO00o;
                    C2691OooO0oO<K, V> c2691OooO0oO3 = c2691OooO0oO2.OooOOoo;
                    C2691OooO0oO<K, V> c2691OooO0oO4 = c2691OooO0oO3.OooOOoo;
                    c2691OooO0oO3.OooOOoo = c2691OooO0oO4.OooOOoo;
                    this.OooO00o = c2691OooO0oO3;
                    c2691OooO0oO3.OooOo00 = c2691OooO0oO4;
                    c2691OooO0oO3.OooOo0 = c2691OooO0oO2;
                    c2691OooO0oO3.OooOoOO = c2691OooO0oO2.OooOoOO + 1;
                    c2691OooO0oO4.OooOOoo = c2691OooO0oO3;
                    c2691OooO0oO2.OooOOoo = c2691OooO0oO3;
                } else {
                    if (i8 == 1) {
                        C2691OooO0oO<K, V> c2691OooO0oO5 = this.OooO00o;
                        C2691OooO0oO<K, V> c2691OooO0oO6 = c2691OooO0oO5.OooOOoo;
                        this.OooO00o = c2691OooO0oO6;
                        c2691OooO0oO6.OooOo0 = c2691OooO0oO5;
                        c2691OooO0oO6.OooOoOO = c2691OooO0oO5.OooOoOO + 1;
                        c2691OooO0oO5.OooOOoo = c2691OooO0oO6;
                    } else if (i8 == 2) {
                    }
                    this.OooO0OO = 0;
                }
                i6 *= 2;
            }
        }

        public void OooO0O0(int i) {
            this.OooO0O0 = ((Integer.highestOneBit(i) * 2) - 1) - i;
            this.OooO0Oo = 0;
            this.OooO0OO = 0;
            this.OooO00o = null;
        }

        public C2691OooO0oO<K, V> OooO0OO() {
            C2691OooO0oO<K, V> c2691OooO0oO = this.OooO00o;
            if (c2691OooO0oO.OooOOoo == null) {
                return c2691OooO0oO;
            }
            throw new IllegalStateException();
        }
    }

    public abstract class OooO0o<T> implements Iterator<T> {
        public C2691OooO0oO<K, V> OooOOoo;
        public int OooOo0;
        public C2691OooO0oO<K, V> OooOo00 = null;

        public OooO0o() {
            this.OooOOoo = o0OO0000.this.OooOo0.OooOo0O;
            this.OooOo0 = o0OO0000.this.OooOo0o;
        }

        public final C2691OooO0oO<K, V> OooO00o() {
            C2691OooO0oO<K, V> c2691OooO0oO = this.OooOOoo;
            o0OO0000 o0oo0000 = o0OO0000.this;
            if (c2691OooO0oO == o0oo0000.OooOo0) {
                throw new NoSuchElementException();
            }
            if (o0oo0000.OooOo0o != this.OooOo0) {
                throw new ConcurrentModificationException();
            }
            this.OooOOoo = c2691OooO0oO.OooOo0O;
            this.OooOo00 = c2691OooO0oO;
            return c2691OooO0oO;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.OooOOoo != o0OO0000.this.OooOo0;
        }

        @Override // java.util.Iterator
        public final void remove() {
            C2691OooO0oO<K, V> c2691OooO0oO = this.OooOo00;
            if (c2691OooO0oO == null) {
                throw new IllegalStateException();
            }
            o0OO0000.this.OooOO0(c2691OooO0oO, true);
            this.OooOo00 = null;
            this.OooOo0 = o0OO0000.this.OooOo0o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OO0000$OooO0o0, reason: case insensitive filesystem */
    public static class C2690OooO0o0<K, V> {
        public C2691OooO0oO<K, V> OooO00o;

        public C2691OooO0oO<K, V> OooO00o() {
            C2691OooO0oO<K, V> c2691OooO0oO = this.OooO00o;
            if (c2691OooO0oO == null) {
                return null;
            }
            C2691OooO0oO<K, V> c2691OooO0oO2 = c2691OooO0oO.OooOOoo;
            c2691OooO0oO.OooOOoo = null;
            C2691OooO0oO<K, V> c2691OooO0oO3 = c2691OooO0oO.OooOo0;
            while (true) {
                C2691OooO0oO<K, V> c2691OooO0oO4 = c2691OooO0oO2;
                c2691OooO0oO2 = c2691OooO0oO3;
                if (c2691OooO0oO2 == null) {
                    this.OooO00o = c2691OooO0oO4;
                    return c2691OooO0oO;
                }
                c2691OooO0oO2.OooOOoo = c2691OooO0oO4;
                c2691OooO0oO3 = c2691OooO0oO2.OooOo00;
            }
        }

        public void OooO0O0(C2691OooO0oO<K, V> c2691OooO0oO) {
            C2691OooO0oO<K, V> c2691OooO0oO2 = null;
            while (c2691OooO0oO != null) {
                c2691OooO0oO.OooOOoo = c2691OooO0oO2;
                c2691OooO0oO2 = c2691OooO0oO;
                c2691OooO0oO = c2691OooO0oO.OooOo00;
            }
            this.OooO00o = c2691OooO0oO2;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OO0000$OooO0oO, reason: case insensitive filesystem */
    public static final class C2691OooO0oO<K, V> implements Map.Entry<K, V> {
        public C2691OooO0oO<K, V> OooOOoo;
        public final K OooOo;
        public C2691OooO0oO<K, V> OooOo0;
        public C2691OooO0oO<K, V> OooOo00;
        public C2691OooO0oO<K, V> OooOo0O;
        public C2691OooO0oO<K, V> OooOo0o;
        public V OooOoO;
        public final int OooOoO0;
        public int OooOoOO;

        public C2691OooO0oO() {
            this.OooOo = null;
            this.OooOoO0 = -1;
            this.OooOo0o = this;
            this.OooOo0O = this;
        }

        public C2691OooO0oO<K, V> OooO00o() {
            C2691OooO0oO<K, V> c2691OooO0oO = this;
            for (C2691OooO0oO<K, V> c2691OooO0oO2 = this.OooOo00; c2691OooO0oO2 != null; c2691OooO0oO2 = c2691OooO0oO2.OooOo00) {
                c2691OooO0oO = c2691OooO0oO2;
            }
            return c2691OooO0oO;
        }

        public C2691OooO0oO<K, V> OooO0O0() {
            C2691OooO0oO<K, V> c2691OooO0oO = this;
            for (C2691OooO0oO<K, V> c2691OooO0oO2 = this.OooOo0; c2691OooO0oO2 != null; c2691OooO0oO2 = c2691OooO0oO2.OooOo0) {
                c2691OooO0oO = c2691OooO0oO2;
            }
            return c2691OooO0oO;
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
            V v = this.OooOoO;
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
            return this.OooOoO;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.OooOo;
            int iHashCode = k == null ? 0 : k.hashCode();
            V v = this.OooOoO;
            return iHashCode ^ (v != null ? v.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.OooOoO;
            this.OooOoO = v;
            return v2;
        }

        public String toString() {
            return this.OooOo + "=" + this.OooOoO;
        }

        public C2691OooO0oO(C2691OooO0oO<K, V> c2691OooO0oO, K k, int i, C2691OooO0oO<K, V> c2691OooO0oO2, C2691OooO0oO<K, V> c2691OooO0oO3) {
            this.OooOOoo = c2691OooO0oO;
            this.OooOo = k;
            this.OooOoO0 = i;
            this.OooOoOO = 1;
            this.OooOo0O = c2691OooO0oO2;
            this.OooOo0o = c2691OooO0oO3;
            c2691OooO0oO3.OooOo0O = this;
            c2691OooO0oO2.OooOo0o = this;
        }
    }

    public o0OO0000() {
        this(OooOoOO);
    }

    public static <K, V> C2691OooO0oO<K, V>[] OooO0O0(C2691OooO0oO<K, V>[] c2691OooO0oOArr) {
        int length = c2691OooO0oOArr.length;
        C2691OooO0oO<K, V>[] c2691OooO0oOArr2 = new C2691OooO0oO[length * 2];
        C2690OooO0o0 c2690OooO0o0 = new C2690OooO0o0();
        C2689OooO0Oo c2689OooO0Oo = new C2689OooO0Oo();
        C2689OooO0Oo c2689OooO0Oo2 = new C2689OooO0Oo();
        for (int i = 0; i < length; i++) {
            C2691OooO0oO<K, V> c2691OooO0oO = c2691OooO0oOArr[i];
            if (c2691OooO0oO != null) {
                c2690OooO0o0.OooO0O0(c2691OooO0oO);
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    C2691OooO0oO<K, V> c2691OooO0oOOooO00o = c2690OooO0o0.OooO00o();
                    if (c2691OooO0oOOooO00o == null) {
                        break;
                    }
                    if ((c2691OooO0oOOooO00o.OooOoO0 & length) == 0) {
                        i2++;
                    } else {
                        i3++;
                    }
                }
                c2689OooO0Oo.OooO0O0(i2);
                c2689OooO0Oo2.OooO0O0(i3);
                c2690OooO0o0.OooO0O0(c2691OooO0oO);
                while (true) {
                    C2691OooO0oO<K, V> c2691OooO0oOOooO00o2 = c2690OooO0o0.OooO00o();
                    if (c2691OooO0oOOooO00o2 == null) {
                        break;
                    }
                    if ((c2691OooO0oOOooO00o2.OooOoO0 & length) == 0) {
                        c2689OooO0Oo.OooO00o(c2691OooO0oOOooO00o2);
                    } else {
                        c2689OooO0Oo2.OooO00o(c2691OooO0oOOooO00o2);
                    }
                }
                c2691OooO0oOArr2[i] = i2 > 0 ? c2689OooO0Oo.OooO0OO() : null;
                c2691OooO0oOArr2[i + length] = i3 > 0 ? c2689OooO0Oo2.OooO0OO() : null;
            }
        }
        return c2691OooO0oOArr2;
    }

    public static int OooOOOO(int i) {
        int i2 = i ^ ((i >>> 20) ^ (i >>> 12));
        return (i2 >>> 4) ^ ((i2 >>> 7) ^ i2);
    }

    public final void OooO(C2691OooO0oO<K, V> c2691OooO0oO, boolean z) {
        while (c2691OooO0oO != null) {
            C2691OooO0oO<K, V> c2691OooO0oO2 = c2691OooO0oO.OooOo00;
            C2691OooO0oO<K, V> c2691OooO0oO3 = c2691OooO0oO.OooOo0;
            int i = c2691OooO0oO2 != null ? c2691OooO0oO2.OooOoOO : 0;
            int i2 = c2691OooO0oO3 != null ? c2691OooO0oO3.OooOoOO : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                C2691OooO0oO<K, V> c2691OooO0oO4 = c2691OooO0oO3.OooOo00;
                C2691OooO0oO<K, V> c2691OooO0oO5 = c2691OooO0oO3.OooOo0;
                int i4 = (c2691OooO0oO4 != null ? c2691OooO0oO4.OooOoOO : 0) - (c2691OooO0oO5 != null ? c2691OooO0oO5.OooOoOO : 0);
                if (i4 != -1 && (i4 != 0 || z)) {
                    OooOOO(c2691OooO0oO3);
                }
                OooOOO0(c2691OooO0oO);
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                C2691OooO0oO<K, V> c2691OooO0oO6 = c2691OooO0oO2.OooOo00;
                C2691OooO0oO<K, V> c2691OooO0oO7 = c2691OooO0oO2.OooOo0;
                int i5 = (c2691OooO0oO6 != null ? c2691OooO0oO6.OooOoOO : 0) - (c2691OooO0oO7 != null ? c2691OooO0oO7.OooOoOO : 0);
                if (i5 != 1 && (i5 != 0 || z)) {
                    OooOOO0(c2691OooO0oO2);
                }
                OooOOO(c2691OooO0oO);
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                c2691OooO0oO.OooOoOO = i + 1;
                if (z) {
                    return;
                }
            } else {
                c2691OooO0oO.OooOoOO = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            c2691OooO0oO = c2691OooO0oO.OooOOoo;
        }
    }

    public final void OooO00o() {
        C2691OooO0oO<K, V>[] c2691OooO0oOArrOooO0O0 = OooO0O0(this.OooOo00);
        this.OooOo00 = c2691OooO0oOArrOooO0O0;
        this.OooOo = (c2691OooO0oOArrOooO0O0.length / 2) + (c2691OooO0oOArrOooO0O0.length / 4);
    }

    public final boolean OooO0OO(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public C2691OooO0oO<K, V> OooO0o0(K k, boolean z) {
        C2691OooO0oO<K, V> c2691OooO0oO;
        int i;
        C2691OooO0oO<K, V> c2691OooO0oO2;
        Comparator<? super K> comparator = this.OooOOoo;
        C2691OooO0oO<K, V>[] c2691OooO0oOArr = this.OooOo00;
        int iOooOOOO = OooOOOO(k.hashCode());
        int length = (c2691OooO0oOArr.length - 1) & iOooOOOO;
        C2691OooO0oO<K, V> c2691OooO0oO3 = c2691OooO0oOArr[length];
        if (c2691OooO0oO3 != null) {
            Comparable comparable = comparator == OooOoOO ? (Comparable) k : null;
            while (true) {
                K k2 = c2691OooO0oO3.OooOo;
                int iCompareTo = comparable != null ? comparable.compareTo(k2) : comparator.compare(k, k2);
                if (iCompareTo == 0) {
                    return c2691OooO0oO3;
                }
                C2691OooO0oO<K, V> c2691OooO0oO4 = iCompareTo < 0 ? c2691OooO0oO3.OooOo00 : c2691OooO0oO3.OooOo0;
                if (c2691OooO0oO4 == null) {
                    c2691OooO0oO = c2691OooO0oO3;
                    i = iCompareTo;
                    break;
                }
                c2691OooO0oO3 = c2691OooO0oO4;
            }
        } else {
            c2691OooO0oO = c2691OooO0oO3;
            i = 0;
        }
        if (!z) {
            return null;
        }
        C2691OooO0oO<K, V> c2691OooO0oO5 = this.OooOo0;
        if (c2691OooO0oO != null) {
            c2691OooO0oO2 = new C2691OooO0oO<>(c2691OooO0oO, k, iOooOOOO, c2691OooO0oO5, c2691OooO0oO5.OooOo0o);
            if (i < 0) {
                c2691OooO0oO.OooOo00 = c2691OooO0oO2;
            } else {
                c2691OooO0oO.OooOo0 = c2691OooO0oO2;
            }
            OooO(c2691OooO0oO, true);
        } else {
            if (comparator == OooOoOO && !(k instanceof Comparable)) {
                throw new ClassCastException(k.getClass().getName() + " is not Comparable");
            }
            c2691OooO0oO2 = new C2691OooO0oO<>(c2691OooO0oO, k, iOooOOOO, c2691OooO0oO5, c2691OooO0oO5.OooOo0o);
            c2691OooO0oOArr[length] = c2691OooO0oO2;
        }
        int i2 = this.OooOo0O;
        this.OooOo0O = i2 + 1;
        if (i2 > this.OooOo) {
            OooO00o();
        }
        this.OooOo0o++;
        return c2691OooO0oO2;
    }

    public C2691OooO0oO<K, V> OooO0oO(Map.Entry<?, ?> entry) {
        C2691OooO0oO<K, V> c2691OooO0oOOooO0oo = OooO0oo(entry.getKey());
        if (c2691OooO0oOOooO0oo == null || !OooO0OO(c2691OooO0oOOooO0oo.OooOoO, entry.getValue())) {
            return null;
        }
        return c2691OooO0oOOooO0oo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2691OooO0oO<K, V> OooO0oo(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return OooO0o0(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public void OooOO0(C2691OooO0oO<K, V> c2691OooO0oO, boolean z) {
        int i;
        if (z) {
            C2691OooO0oO<K, V> c2691OooO0oO2 = c2691OooO0oO.OooOo0o;
            c2691OooO0oO2.OooOo0O = c2691OooO0oO.OooOo0O;
            c2691OooO0oO.OooOo0O.OooOo0o = c2691OooO0oO2;
            c2691OooO0oO.OooOo0o = null;
            c2691OooO0oO.OooOo0O = null;
        }
        C2691OooO0oO<K, V> c2691OooO0oO3 = c2691OooO0oO.OooOo00;
        C2691OooO0oO<K, V> c2691OooO0oO4 = c2691OooO0oO.OooOo0;
        C2691OooO0oO<K, V> c2691OooO0oO5 = c2691OooO0oO.OooOOoo;
        int i2 = 0;
        if (c2691OooO0oO3 == null || c2691OooO0oO4 == null) {
            if (c2691OooO0oO3 != null) {
                OooOO0o(c2691OooO0oO, c2691OooO0oO3);
                c2691OooO0oO.OooOo00 = null;
            } else if (c2691OooO0oO4 != null) {
                OooOO0o(c2691OooO0oO, c2691OooO0oO4);
                c2691OooO0oO.OooOo0 = null;
            } else {
                OooOO0o(c2691OooO0oO, null);
            }
            OooO(c2691OooO0oO5, false);
            this.OooOo0O--;
            this.OooOo0o++;
            return;
        }
        C2691OooO0oO<K, V> c2691OooO0oOOooO0O0 = c2691OooO0oO3.OooOoOO > c2691OooO0oO4.OooOoOO ? c2691OooO0oO3.OooO0O0() : c2691OooO0oO4.OooO00o();
        OooOO0(c2691OooO0oOOooO0O0, false);
        C2691OooO0oO<K, V> c2691OooO0oO6 = c2691OooO0oO.OooOo00;
        if (c2691OooO0oO6 != null) {
            i = c2691OooO0oO6.OooOoOO;
            c2691OooO0oOOooO0O0.OooOo00 = c2691OooO0oO6;
            c2691OooO0oO6.OooOOoo = c2691OooO0oOOooO0O0;
            c2691OooO0oO.OooOo00 = null;
        } else {
            i = 0;
        }
        C2691OooO0oO<K, V> c2691OooO0oO7 = c2691OooO0oO.OooOo0;
        if (c2691OooO0oO7 != null) {
            i2 = c2691OooO0oO7.OooOoOO;
            c2691OooO0oOOooO0O0.OooOo0 = c2691OooO0oO7;
            c2691OooO0oO7.OooOOoo = c2691OooO0oOOooO0O0;
            c2691OooO0oO.OooOo0 = null;
        }
        c2691OooO0oOOooO0O0.OooOoOO = Math.max(i, i2) + 1;
        OooOO0o(c2691OooO0oO, c2691OooO0oOOooO0O0);
    }

    public C2691OooO0oO<K, V> OooOO0O(Object obj) {
        C2691OooO0oO<K, V> c2691OooO0oOOooO0oo = OooO0oo(obj);
        if (c2691OooO0oOOooO0oo != null) {
            OooOO0(c2691OooO0oOOooO0oo, true);
        }
        return c2691OooO0oOOooO0oo;
    }

    public final void OooOO0o(C2691OooO0oO<K, V> c2691OooO0oO, C2691OooO0oO<K, V> c2691OooO0oO2) {
        C2691OooO0oO<K, V> c2691OooO0oO3 = c2691OooO0oO.OooOOoo;
        c2691OooO0oO.OooOOoo = null;
        if (c2691OooO0oO2 != null) {
            c2691OooO0oO2.OooOOoo = c2691OooO0oO3;
        }
        if (c2691OooO0oO3 == null) {
            int i = c2691OooO0oO.OooOoO0;
            C2691OooO0oO<K, V>[] c2691OooO0oOArr = this.OooOo00;
            c2691OooO0oOArr[i & (c2691OooO0oOArr.length - 1)] = c2691OooO0oO2;
        } else if (c2691OooO0oO3.OooOo00 == c2691OooO0oO) {
            c2691OooO0oO3.OooOo00 = c2691OooO0oO2;
        } else {
            c2691OooO0oO3.OooOo0 = c2691OooO0oO2;
        }
    }

    public final void OooOOO(C2691OooO0oO<K, V> c2691OooO0oO) {
        C2691OooO0oO<K, V> c2691OooO0oO2 = c2691OooO0oO.OooOo00;
        C2691OooO0oO<K, V> c2691OooO0oO3 = c2691OooO0oO.OooOo0;
        C2691OooO0oO<K, V> c2691OooO0oO4 = c2691OooO0oO2.OooOo00;
        C2691OooO0oO<K, V> c2691OooO0oO5 = c2691OooO0oO2.OooOo0;
        c2691OooO0oO.OooOo00 = c2691OooO0oO5;
        if (c2691OooO0oO5 != null) {
            c2691OooO0oO5.OooOOoo = c2691OooO0oO;
        }
        OooOO0o(c2691OooO0oO, c2691OooO0oO2);
        c2691OooO0oO2.OooOo0 = c2691OooO0oO;
        c2691OooO0oO.OooOOoo = c2691OooO0oO2;
        int iMax = Math.max(c2691OooO0oO3 != null ? c2691OooO0oO3.OooOoOO : 0, c2691OooO0oO5 != null ? c2691OooO0oO5.OooOoOO : 0) + 1;
        c2691OooO0oO.OooOoOO = iMax;
        c2691OooO0oO2.OooOoOO = Math.max(iMax, c2691OooO0oO4 != null ? c2691OooO0oO4.OooOoOO : 0) + 1;
    }

    public final void OooOOO0(C2691OooO0oO<K, V> c2691OooO0oO) {
        C2691OooO0oO<K, V> c2691OooO0oO2 = c2691OooO0oO.OooOo00;
        C2691OooO0oO<K, V> c2691OooO0oO3 = c2691OooO0oO.OooOo0;
        C2691OooO0oO<K, V> c2691OooO0oO4 = c2691OooO0oO3.OooOo00;
        C2691OooO0oO<K, V> c2691OooO0oO5 = c2691OooO0oO3.OooOo0;
        c2691OooO0oO.OooOo0 = c2691OooO0oO4;
        if (c2691OooO0oO4 != null) {
            c2691OooO0oO4.OooOOoo = c2691OooO0oO;
        }
        OooOO0o(c2691OooO0oO, c2691OooO0oO3);
        c2691OooO0oO3.OooOo00 = c2691OooO0oO;
        c2691OooO0oO.OooOOoo = c2691OooO0oO3;
        int iMax = Math.max(c2691OooO0oO2 != null ? c2691OooO0oO2.OooOoOO : 0, c2691OooO0oO4 != null ? c2691OooO0oO4.OooOoOO : 0) + 1;
        c2691OooO0oO.OooOoOO = iMax;
        c2691OooO0oO3.OooOoOO = Math.max(iMax, c2691OooO0oO5 != null ? c2691OooO0oO5.OooOoOO : 0) + 1;
    }

    public final Object OooOOOo() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.OooOo00, (Object) null);
        this.OooOo0O = 0;
        this.OooOo0o++;
        C2691OooO0oO<K, V> c2691OooO0oO = this.OooOo0;
        C2691OooO0oO<K, V> c2691OooO0oO2 = c2691OooO0oO.OooOo0O;
        while (c2691OooO0oO2 != c2691OooO0oO) {
            C2691OooO0oO<K, V> c2691OooO0oO3 = c2691OooO0oO2.OooOo0O;
            c2691OooO0oO2.OooOo0o = null;
            c2691OooO0oO2.OooOo0O = null;
            c2691OooO0oO2 = c2691OooO0oO3;
        }
        c2691OooO0oO.OooOo0o = c2691OooO0oO;
        c2691OooO0oO.OooOo0O = c2691OooO0oO;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return OooO0oo(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        o0OO0000<K, V>.OooO00o oooO00o = this.OooOoO0;
        if (oooO00o != null) {
            return oooO00o;
        }
        o0OO0000<K, V>.OooO00o oooO00o2 = new OooO00o();
        this.OooOoO0 = oooO00o2;
        return oooO00o2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        C2691OooO0oO<K, V> c2691OooO0oOOooO0oo = OooO0oo(obj);
        if (c2691OooO0oOOooO0oo != null) {
            return c2691OooO0oOOooO0oo.OooOoO;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        o0OO0000<K, V>.OooO0O0 oooO0O0 = this.OooOoO;
        if (oooO0O0 != null) {
            return oooO0O0;
        }
        o0OO0000<K, V>.OooO0O0 oooO0O1 = new OooO0O0();
        this.OooOoO = oooO0O1;
        return oooO0O1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        C2691OooO0oO<K, V> c2691OooO0oOOooO0o0 = OooO0o0(k, true);
        V v2 = c2691OooO0oOOooO0o0.OooOoO;
        c2691OooO0oOOooO0o0.OooOoO = v;
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        C2691OooO0oO<K, V> c2691OooO0oOOooOO0O = OooOO0O(obj);
        if (c2691OooO0oOOooOO0O != null) {
            return c2691OooO0oOOooOO0O.OooOoO;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.OooOo0O;
    }

    public o0OO0000(Comparator<? super K> comparator) {
        this.OooOo0O = 0;
        this.OooOo0o = 0;
        this.OooOOoo = comparator == null ? OooOoOO : comparator;
        this.OooOo0 = new C2691OooO0oO<>();
        C2691OooO0oO<K, V>[] c2691OooO0oOArr = new C2691OooO0oO[16];
        this.OooOo00 = c2691OooO0oOArr;
        this.OooOo = (c2691OooO0oOArr.length / 2) + (c2691OooO0oOArr.length / 4);
    }
}
