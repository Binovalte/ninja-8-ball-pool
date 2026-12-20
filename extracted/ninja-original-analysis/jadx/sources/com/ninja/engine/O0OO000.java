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
public final class O0OO000<K, V> extends AbstractMap<K, V> implements Serializable {
    public static final Comparator<Comparable> OooOoOO = new OooO00o();
    public static final /* synthetic */ boolean OooOoo0 = false;
    public Comparator<? super K> OooOOoo;
    public int OooOo;
    public final C0828OooO0oO<K, V> OooOo0;
    public C0828OooO0oO<K, V>[] OooOo00;
    public int OooOo0O;
    public int OooOo0o;
    public O0OO000<K, V>.C0827OooO0o0 OooOoO;
    public O0OO000<K, V>.C0826OooO0Oo OooOoO0;

    public class OooO00o implements Comparator<Comparable> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    public static final class OooO0O0<K, V> {
        public C0828OooO0oO<K, V> OooO00o;
        public int OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;

        public void OooO00o(C0828OooO0oO<K, V> c0828OooO0oO) {
            c0828OooO0oO.OooOo0 = null;
            c0828OooO0oO.OooOOoo = null;
            c0828OooO0oO.OooOo00 = null;
            c0828OooO0oO.OooOoOO = 1;
            int i = this.OooO0O0;
            if (i > 0) {
                int i2 = this.OooO0Oo;
                if ((i2 & 1) == 0) {
                    this.OooO0Oo = i2 + 1;
                    this.OooO0O0 = i - 1;
                    this.OooO0OO++;
                }
            }
            c0828OooO0oO.OooOOoo = this.OooO00o;
            this.OooO00o = c0828OooO0oO;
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
                    C0828OooO0oO<K, V> c0828OooO0oO2 = this.OooO00o;
                    C0828OooO0oO<K, V> c0828OooO0oO3 = c0828OooO0oO2.OooOOoo;
                    C0828OooO0oO<K, V> c0828OooO0oO4 = c0828OooO0oO3.OooOOoo;
                    c0828OooO0oO3.OooOOoo = c0828OooO0oO4.OooOOoo;
                    this.OooO00o = c0828OooO0oO3;
                    c0828OooO0oO3.OooOo00 = c0828OooO0oO4;
                    c0828OooO0oO3.OooOo0 = c0828OooO0oO2;
                    c0828OooO0oO3.OooOoOO = c0828OooO0oO2.OooOoOO + 1;
                    c0828OooO0oO4.OooOOoo = c0828OooO0oO3;
                    c0828OooO0oO2.OooOOoo = c0828OooO0oO3;
                } else {
                    if (i8 == 1) {
                        C0828OooO0oO<K, V> c0828OooO0oO5 = this.OooO00o;
                        C0828OooO0oO<K, V> c0828OooO0oO6 = c0828OooO0oO5.OooOOoo;
                        this.OooO00o = c0828OooO0oO6;
                        c0828OooO0oO6.OooOo0 = c0828OooO0oO5;
                        c0828OooO0oO6.OooOoOO = c0828OooO0oO5.OooOoOO + 1;
                        c0828OooO0oO5.OooOOoo = c0828OooO0oO6;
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

        public C0828OooO0oO<K, V> OooO0OO() {
            C0828OooO0oO<K, V> c0828OooO0oO = this.OooO00o;
            if (c0828OooO0oO.OooOOoo == null) {
                return c0828OooO0oO;
            }
            throw new IllegalStateException();
        }
    }

    public static class OooO0OO<K, V> {
        public C0828OooO0oO<K, V> OooO00o;

        public C0828OooO0oO<K, V> OooO00o() {
            C0828OooO0oO<K, V> c0828OooO0oO = this.OooO00o;
            if (c0828OooO0oO == null) {
                return null;
            }
            C0828OooO0oO<K, V> c0828OooO0oO2 = c0828OooO0oO.OooOOoo;
            c0828OooO0oO.OooOOoo = null;
            C0828OooO0oO<K, V> c0828OooO0oO3 = c0828OooO0oO.OooOo0;
            while (true) {
                C0828OooO0oO<K, V> c0828OooO0oO4 = c0828OooO0oO2;
                c0828OooO0oO2 = c0828OooO0oO3;
                if (c0828OooO0oO2 == null) {
                    this.OooO00o = c0828OooO0oO4;
                    return c0828OooO0oO;
                }
                c0828OooO0oO2.OooOOoo = c0828OooO0oO4;
                c0828OooO0oO3 = c0828OooO0oO2.OooOo00;
            }
        }

        public void OooO0O0(C0828OooO0oO<K, V> c0828OooO0oO) {
            C0828OooO0oO<K, V> c0828OooO0oO2 = null;
            while (c0828OooO0oO != null) {
                c0828OooO0oO.OooOOoo = c0828OooO0oO2;
                c0828OooO0oO2 = c0828OooO0oO;
                c0828OooO0oO = c0828OooO0oO.OooOo00;
            }
            this.OooO00o = c0828OooO0oO2;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.O0OO000$OooO0Oo, reason: case insensitive filesystem */
    public final class C0826OooO0Oo extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: com.ninja.engine.O0OO000$OooO0Oo$OooO00o */
        public class OooO00o extends O0OO000<K, V>.OooO0o<Map.Entry<K, V>> {
            public OooO00o() {
                super();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return OooO00o();
            }
        }

        public C0826OooO0Oo() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            O0OO000.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && O0OO000.this.OooO0oO((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new OooO00o();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            C0828OooO0oO<K, V> c0828OooO0oOOooO0oO;
            if (!(obj instanceof Map.Entry) || (c0828OooO0oOOooO0oO = O0OO000.this.OooO0oO((Map.Entry) obj)) == null) {
                return false;
            }
            O0OO000.this.OooOO0(c0828OooO0oOOooO0oO, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return O0OO000.this.OooOo0O;
        }
    }

    public abstract class OooO0o<T> implements Iterator<T> {
        public C0828OooO0oO<K, V> OooOOoo;
        public int OooOo0;
        public C0828OooO0oO<K, V> OooOo00 = null;

        public OooO0o() {
            this.OooOOoo = O0OO000.this.OooOo0.OooOo0O;
            this.OooOo0 = O0OO000.this.OooOo0o;
        }

        public final C0828OooO0oO<K, V> OooO00o() {
            C0828OooO0oO<K, V> c0828OooO0oO = this.OooOOoo;
            O0OO000 o0oo000 = O0OO000.this;
            if (c0828OooO0oO == o0oo000.OooOo0) {
                throw new NoSuchElementException();
            }
            if (o0oo000.OooOo0o != this.OooOo0) {
                throw new ConcurrentModificationException();
            }
            this.OooOOoo = c0828OooO0oO.OooOo0O;
            this.OooOo00 = c0828OooO0oO;
            return c0828OooO0oO;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.OooOOoo != O0OO000.this.OooOo0;
        }

        @Override // java.util.Iterator
        public final void remove() {
            C0828OooO0oO<K, V> c0828OooO0oO = this.OooOo00;
            if (c0828OooO0oO == null) {
                throw new IllegalStateException();
            }
            O0OO000.this.OooOO0(c0828OooO0oO, true);
            this.OooOo00 = null;
            this.OooOo0 = O0OO000.this.OooOo0o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.O0OO000$OooO0o0, reason: case insensitive filesystem */
    public final class C0827OooO0o0 extends AbstractSet<K> {

        /* JADX INFO: renamed from: com.ninja.engine.O0OO000$OooO0o0$OooO00o */
        public class OooO00o extends O0OO000<K, V>.OooO0o<K> {
            public OooO00o() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return OooO00o().OooOo;
            }
        }

        public C0827OooO0o0() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            O0OO000.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return O0OO000.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new OooO00o();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return O0OO000.this.OooOO0O(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return O0OO000.this.OooOo0O;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.O0OO000$OooO0oO, reason: case insensitive filesystem */
    public static final class C0828OooO0oO<K, V> implements Map.Entry<K, V> {
        public C0828OooO0oO<K, V> OooOOoo;
        public final K OooOo;
        public C0828OooO0oO<K, V> OooOo0;
        public C0828OooO0oO<K, V> OooOo00;
        public C0828OooO0oO<K, V> OooOo0O;
        public C0828OooO0oO<K, V> OooOo0o;
        public V OooOoO;
        public final int OooOoO0;
        public int OooOoOO;

        public C0828OooO0oO() {
            this.OooOo = null;
            this.OooOoO0 = -1;
            this.OooOo0o = this;
            this.OooOo0O = this;
        }

        public C0828OooO0oO<K, V> OooO00o() {
            C0828OooO0oO<K, V> c0828OooO0oO = this;
            for (C0828OooO0oO<K, V> c0828OooO0oO2 = this.OooOo00; c0828OooO0oO2 != null; c0828OooO0oO2 = c0828OooO0oO2.OooOo00) {
                c0828OooO0oO = c0828OooO0oO2;
            }
            return c0828OooO0oO;
        }

        public C0828OooO0oO<K, V> OooO0O0() {
            C0828OooO0oO<K, V> c0828OooO0oO = this;
            for (C0828OooO0oO<K, V> c0828OooO0oO2 = this.OooOo0; c0828OooO0oO2 != null; c0828OooO0oO2 = c0828OooO0oO2.OooOo0) {
                c0828OooO0oO = c0828OooO0oO2;
            }
            return c0828OooO0oO;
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

        public C0828OooO0oO(C0828OooO0oO<K, V> c0828OooO0oO, K k, int i, C0828OooO0oO<K, V> c0828OooO0oO2, C0828OooO0oO<K, V> c0828OooO0oO3) {
            this.OooOOoo = c0828OooO0oO;
            this.OooOo = k;
            this.OooOoO0 = i;
            this.OooOoOO = 1;
            this.OooOo0O = c0828OooO0oO2;
            this.OooOo0o = c0828OooO0oO3;
            c0828OooO0oO3.OooOo0O = this;
            c0828OooO0oO2.OooOo0o = this;
        }
    }

    public O0OO000() {
        this(null);
    }

    public static <K, V> C0828OooO0oO<K, V>[] OooO0O0(C0828OooO0oO<K, V>[] c0828OooO0oOArr) {
        int length = c0828OooO0oOArr.length;
        C0828OooO0oO<K, V>[] c0828OooO0oOArr2 = new C0828OooO0oO[length * 2];
        OooO0OO oooO0OO = new OooO0OO();
        OooO0O0 oooO0O0 = new OooO0O0();
        OooO0O0 oooO0O1 = new OooO0O0();
        for (int i = 0; i < length; i++) {
            C0828OooO0oO<K, V> c0828OooO0oO = c0828OooO0oOArr[i];
            if (c0828OooO0oO != null) {
                oooO0OO.OooO0O0(c0828OooO0oO);
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    C0828OooO0oO<K, V> c0828OooO0oOOooO00o = oooO0OO.OooO00o();
                    if (c0828OooO0oOOooO00o == null) {
                        break;
                    }
                    if ((c0828OooO0oOOooO00o.OooOoO0 & length) == 0) {
                        i2++;
                    } else {
                        i3++;
                    }
                }
                oooO0O0.OooO0O0(i2);
                oooO0O1.OooO0O0(i3);
                oooO0OO.OooO0O0(c0828OooO0oO);
                while (true) {
                    C0828OooO0oO<K, V> c0828OooO0oOOooO00o2 = oooO0OO.OooO00o();
                    if (c0828OooO0oOOooO00o2 == null) {
                        break;
                    }
                    if ((c0828OooO0oOOooO00o2.OooOoO0 & length) == 0) {
                        oooO0O0.OooO00o(c0828OooO0oOOooO00o2);
                    } else {
                        oooO0O1.OooO00o(c0828OooO0oOOooO00o2);
                    }
                }
                c0828OooO0oOArr2[i] = i2 > 0 ? oooO0O0.OooO0OO() : null;
                c0828OooO0oOArr2[i + length] = i3 > 0 ? oooO0O1.OooO0OO() : null;
            }
        }
        return c0828OooO0oOArr2;
    }

    public static int OooOOOO(int i) {
        int i2 = i ^ ((i >>> 20) ^ (i >>> 12));
        return (i2 >>> 4) ^ ((i2 >>> 7) ^ i2);
    }

    public final void OooO(C0828OooO0oO<K, V> c0828OooO0oO, boolean z) {
        while (c0828OooO0oO != null) {
            C0828OooO0oO<K, V> c0828OooO0oO2 = c0828OooO0oO.OooOo00;
            C0828OooO0oO<K, V> c0828OooO0oO3 = c0828OooO0oO.OooOo0;
            int i = c0828OooO0oO2 != null ? c0828OooO0oO2.OooOoOO : 0;
            int i2 = c0828OooO0oO3 != null ? c0828OooO0oO3.OooOoOO : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                C0828OooO0oO<K, V> c0828OooO0oO4 = c0828OooO0oO3.OooOo00;
                C0828OooO0oO<K, V> c0828OooO0oO5 = c0828OooO0oO3.OooOo0;
                int i4 = (c0828OooO0oO4 != null ? c0828OooO0oO4.OooOoOO : 0) - (c0828OooO0oO5 != null ? c0828OooO0oO5.OooOoOO : 0);
                if (i4 != -1 && (i4 != 0 || z)) {
                    OooOOO(c0828OooO0oO3);
                }
                OooOOO0(c0828OooO0oO);
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                C0828OooO0oO<K, V> c0828OooO0oO6 = c0828OooO0oO2.OooOo00;
                C0828OooO0oO<K, V> c0828OooO0oO7 = c0828OooO0oO2.OooOo0;
                int i5 = (c0828OooO0oO6 != null ? c0828OooO0oO6.OooOoOO : 0) - (c0828OooO0oO7 != null ? c0828OooO0oO7.OooOoOO : 0);
                if (i5 != 1 && (i5 != 0 || z)) {
                    OooOOO0(c0828OooO0oO2);
                }
                OooOOO(c0828OooO0oO);
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                c0828OooO0oO.OooOoOO = i + 1;
                if (z) {
                    return;
                }
            } else {
                c0828OooO0oO.OooOoOO = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            c0828OooO0oO = c0828OooO0oO.OooOOoo;
        }
    }

    public final void OooO00o() {
        C0828OooO0oO<K, V>[] c0828OooO0oOArrOooO0O0 = OooO0O0(this.OooOo00);
        this.OooOo00 = c0828OooO0oOArrOooO0O0;
        this.OooOo = (c0828OooO0oOArrOooO0O0.length / 2) + (c0828OooO0oOArrOooO0O0.length / 4);
    }

    public final boolean OooO0OO(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public C0828OooO0oO<K, V> OooO0o0(K k, boolean z) {
        C0828OooO0oO<K, V> c0828OooO0oO;
        int i;
        C0828OooO0oO<K, V> c0828OooO0oO2;
        Comparator<? super K> comparator = this.OooOOoo;
        C0828OooO0oO<K, V>[] c0828OooO0oOArr = this.OooOo00;
        int iOooOOOO = OooOOOO(k.hashCode());
        int length = (c0828OooO0oOArr.length - 1) & iOooOOOO;
        C0828OooO0oO<K, V> c0828OooO0oO3 = c0828OooO0oOArr[length];
        if (c0828OooO0oO3 != null) {
            Comparable comparable = comparator == OooOoOO ? (Comparable) k : null;
            while (true) {
                K k2 = c0828OooO0oO3.OooOo;
                int iCompareTo = comparable != null ? comparable.compareTo(k2) : comparator.compare(k, k2);
                if (iCompareTo == 0) {
                    return c0828OooO0oO3;
                }
                C0828OooO0oO<K, V> c0828OooO0oO4 = iCompareTo < 0 ? c0828OooO0oO3.OooOo00 : c0828OooO0oO3.OooOo0;
                if (c0828OooO0oO4 == null) {
                    c0828OooO0oO = c0828OooO0oO3;
                    i = iCompareTo;
                    break;
                }
                c0828OooO0oO3 = c0828OooO0oO4;
            }
        } else {
            c0828OooO0oO = c0828OooO0oO3;
            i = 0;
        }
        if (!z) {
            return null;
        }
        C0828OooO0oO<K, V> c0828OooO0oO5 = this.OooOo0;
        if (c0828OooO0oO != null) {
            c0828OooO0oO2 = new C0828OooO0oO<>(c0828OooO0oO, k, iOooOOOO, c0828OooO0oO5, c0828OooO0oO5.OooOo0o);
            if (i < 0) {
                c0828OooO0oO.OooOo00 = c0828OooO0oO2;
            } else {
                c0828OooO0oO.OooOo0 = c0828OooO0oO2;
            }
            OooO(c0828OooO0oO, true);
        } else {
            if (comparator == OooOoOO && !(k instanceof Comparable)) {
                throw new ClassCastException(k.getClass().getName() + " is not Comparable");
            }
            c0828OooO0oO2 = new C0828OooO0oO<>(c0828OooO0oO, k, iOooOOOO, c0828OooO0oO5, c0828OooO0oO5.OooOo0o);
            c0828OooO0oOArr[length] = c0828OooO0oO2;
        }
        int i2 = this.OooOo0O;
        this.OooOo0O = i2 + 1;
        if (i2 > this.OooOo) {
            OooO00o();
        }
        this.OooOo0o++;
        return c0828OooO0oO2;
    }

    public C0828OooO0oO<K, V> OooO0oO(Map.Entry<?, ?> entry) {
        C0828OooO0oO<K, V> c0828OooO0oOOooO0oo = OooO0oo(entry.getKey());
        if (c0828OooO0oOOooO0oo == null || !OooO0OO(c0828OooO0oOOooO0oo.OooOoO, entry.getValue())) {
            return null;
        }
        return c0828OooO0oOOooO0oo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0828OooO0oO<K, V> OooO0oo(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return OooO0o0(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public void OooOO0(C0828OooO0oO<K, V> c0828OooO0oO, boolean z) {
        int i;
        if (z) {
            C0828OooO0oO<K, V> c0828OooO0oO2 = c0828OooO0oO.OooOo0o;
            c0828OooO0oO2.OooOo0O = c0828OooO0oO.OooOo0O;
            c0828OooO0oO.OooOo0O.OooOo0o = c0828OooO0oO2;
            c0828OooO0oO.OooOo0o = null;
            c0828OooO0oO.OooOo0O = null;
        }
        C0828OooO0oO<K, V> c0828OooO0oO3 = c0828OooO0oO.OooOo00;
        C0828OooO0oO<K, V> c0828OooO0oO4 = c0828OooO0oO.OooOo0;
        C0828OooO0oO<K, V> c0828OooO0oO5 = c0828OooO0oO.OooOOoo;
        int i2 = 0;
        if (c0828OooO0oO3 == null || c0828OooO0oO4 == null) {
            if (c0828OooO0oO3 != null) {
                OooOO0o(c0828OooO0oO, c0828OooO0oO3);
                c0828OooO0oO.OooOo00 = null;
            } else if (c0828OooO0oO4 != null) {
                OooOO0o(c0828OooO0oO, c0828OooO0oO4);
                c0828OooO0oO.OooOo0 = null;
            } else {
                OooOO0o(c0828OooO0oO, null);
            }
            OooO(c0828OooO0oO5, false);
            this.OooOo0O--;
            this.OooOo0o++;
            return;
        }
        C0828OooO0oO<K, V> c0828OooO0oOOooO0O0 = c0828OooO0oO3.OooOoOO > c0828OooO0oO4.OooOoOO ? c0828OooO0oO3.OooO0O0() : c0828OooO0oO4.OooO00o();
        OooOO0(c0828OooO0oOOooO0O0, false);
        C0828OooO0oO<K, V> c0828OooO0oO6 = c0828OooO0oO.OooOo00;
        if (c0828OooO0oO6 != null) {
            i = c0828OooO0oO6.OooOoOO;
            c0828OooO0oOOooO0O0.OooOo00 = c0828OooO0oO6;
            c0828OooO0oO6.OooOOoo = c0828OooO0oOOooO0O0;
            c0828OooO0oO.OooOo00 = null;
        } else {
            i = 0;
        }
        C0828OooO0oO<K, V> c0828OooO0oO7 = c0828OooO0oO.OooOo0;
        if (c0828OooO0oO7 != null) {
            i2 = c0828OooO0oO7.OooOoOO;
            c0828OooO0oOOooO0O0.OooOo0 = c0828OooO0oO7;
            c0828OooO0oO7.OooOOoo = c0828OooO0oOOooO0O0;
            c0828OooO0oO.OooOo0 = null;
        }
        c0828OooO0oOOooO0O0.OooOoOO = Math.max(i, i2) + 1;
        OooOO0o(c0828OooO0oO, c0828OooO0oOOooO0O0);
    }

    public C0828OooO0oO<K, V> OooOO0O(Object obj) {
        C0828OooO0oO<K, V> c0828OooO0oOOooO0oo = OooO0oo(obj);
        if (c0828OooO0oOOooO0oo != null) {
            OooOO0(c0828OooO0oOOooO0oo, true);
        }
        return c0828OooO0oOOooO0oo;
    }

    public final void OooOO0o(C0828OooO0oO<K, V> c0828OooO0oO, C0828OooO0oO<K, V> c0828OooO0oO2) {
        C0828OooO0oO<K, V> c0828OooO0oO3 = c0828OooO0oO.OooOOoo;
        c0828OooO0oO.OooOOoo = null;
        if (c0828OooO0oO2 != null) {
            c0828OooO0oO2.OooOOoo = c0828OooO0oO3;
        }
        if (c0828OooO0oO3 == null) {
            int i = c0828OooO0oO.OooOoO0;
            C0828OooO0oO<K, V>[] c0828OooO0oOArr = this.OooOo00;
            c0828OooO0oOArr[i & (c0828OooO0oOArr.length - 1)] = c0828OooO0oO2;
        } else if (c0828OooO0oO3.OooOo00 == c0828OooO0oO) {
            c0828OooO0oO3.OooOo00 = c0828OooO0oO2;
        } else {
            c0828OooO0oO3.OooOo0 = c0828OooO0oO2;
        }
    }

    public final void OooOOO(C0828OooO0oO<K, V> c0828OooO0oO) {
        C0828OooO0oO<K, V> c0828OooO0oO2 = c0828OooO0oO.OooOo00;
        C0828OooO0oO<K, V> c0828OooO0oO3 = c0828OooO0oO.OooOo0;
        C0828OooO0oO<K, V> c0828OooO0oO4 = c0828OooO0oO2.OooOo00;
        C0828OooO0oO<K, V> c0828OooO0oO5 = c0828OooO0oO2.OooOo0;
        c0828OooO0oO.OooOo00 = c0828OooO0oO5;
        if (c0828OooO0oO5 != null) {
            c0828OooO0oO5.OooOOoo = c0828OooO0oO;
        }
        OooOO0o(c0828OooO0oO, c0828OooO0oO2);
        c0828OooO0oO2.OooOo0 = c0828OooO0oO;
        c0828OooO0oO.OooOOoo = c0828OooO0oO2;
        int iMax = Math.max(c0828OooO0oO3 != null ? c0828OooO0oO3.OooOoOO : 0, c0828OooO0oO5 != null ? c0828OooO0oO5.OooOoOO : 0) + 1;
        c0828OooO0oO.OooOoOO = iMax;
        c0828OooO0oO2.OooOoOO = Math.max(iMax, c0828OooO0oO4 != null ? c0828OooO0oO4.OooOoOO : 0) + 1;
    }

    public final void OooOOO0(C0828OooO0oO<K, V> c0828OooO0oO) {
        C0828OooO0oO<K, V> c0828OooO0oO2 = c0828OooO0oO.OooOo00;
        C0828OooO0oO<K, V> c0828OooO0oO3 = c0828OooO0oO.OooOo0;
        C0828OooO0oO<K, V> c0828OooO0oO4 = c0828OooO0oO3.OooOo00;
        C0828OooO0oO<K, V> c0828OooO0oO5 = c0828OooO0oO3.OooOo0;
        c0828OooO0oO.OooOo0 = c0828OooO0oO4;
        if (c0828OooO0oO4 != null) {
            c0828OooO0oO4.OooOOoo = c0828OooO0oO;
        }
        OooOO0o(c0828OooO0oO, c0828OooO0oO3);
        c0828OooO0oO3.OooOo00 = c0828OooO0oO;
        c0828OooO0oO.OooOOoo = c0828OooO0oO3;
        int iMax = Math.max(c0828OooO0oO2 != null ? c0828OooO0oO2.OooOoOO : 0, c0828OooO0oO4 != null ? c0828OooO0oO4.OooOoOO : 0) + 1;
        c0828OooO0oO.OooOoOO = iMax;
        c0828OooO0oO3.OooOoOO = Math.max(iMax, c0828OooO0oO5 != null ? c0828OooO0oO5.OooOoOO : 0) + 1;
    }

    public final Object OooOOOo() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.OooOo00, (Object) null);
        this.OooOo0O = 0;
        this.OooOo0o++;
        C0828OooO0oO<K, V> c0828OooO0oO = this.OooOo0;
        C0828OooO0oO<K, V> c0828OooO0oO2 = c0828OooO0oO.OooOo0O;
        while (c0828OooO0oO2 != c0828OooO0oO) {
            C0828OooO0oO<K, V> c0828OooO0oO3 = c0828OooO0oO2.OooOo0O;
            c0828OooO0oO2.OooOo0o = null;
            c0828OooO0oO2.OooOo0O = null;
            c0828OooO0oO2 = c0828OooO0oO3;
        }
        c0828OooO0oO.OooOo0o = c0828OooO0oO;
        c0828OooO0oO.OooOo0O = c0828OooO0oO;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return OooO0oo(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        O0OO000<K, V>.C0826OooO0Oo c0826OooO0Oo = this.OooOoO0;
        if (c0826OooO0Oo != null) {
            return c0826OooO0Oo;
        }
        O0OO000<K, V>.C0826OooO0Oo c0826OooO0Oo2 = new C0826OooO0Oo();
        this.OooOoO0 = c0826OooO0Oo2;
        return c0826OooO0Oo2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        C0828OooO0oO<K, V> c0828OooO0oOOooO0oo = OooO0oo(obj);
        if (c0828OooO0oOOooO0oo != null) {
            return c0828OooO0oOOooO0oo.OooOoO;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        O0OO000<K, V>.C0827OooO0o0 c0827OooO0o0 = this.OooOoO;
        if (c0827OooO0o0 != null) {
            return c0827OooO0o0;
        }
        O0OO000<K, V>.C0827OooO0o0 c0827OooO0o1 = new C0827OooO0o0();
        this.OooOoO = c0827OooO0o1;
        return c0827OooO0o1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        C0828OooO0oO<K, V> c0828OooO0oOOooO0o0 = OooO0o0(k, true);
        V v2 = c0828OooO0oOOooO0o0.OooOoO;
        c0828OooO0oOOooO0o0.OooOoO = v;
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        C0828OooO0oO<K, V> c0828OooO0oOOooOO0O = OooOO0O(obj);
        if (c0828OooO0oOOooOO0O != null) {
            return c0828OooO0oOOooOO0O.OooOoO;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.OooOo0O;
    }

    public O0OO000(Comparator<? super K> comparator) {
        this.OooOo0O = 0;
        this.OooOo0o = 0;
        this.OooOOoo = comparator == null ? OooOoOO : comparator;
        this.OooOo0 = new C0828OooO0oO<>();
        C0828OooO0oO<K, V>[] c0828OooO0oOArr = new C0828OooO0oO[16];
        this.OooOo00 = c0828OooO0oOArr;
        this.OooOo = (c0828OooO0oOArr.length / 2) + (c0828OooO0oOArr.length / 4);
    }
}
