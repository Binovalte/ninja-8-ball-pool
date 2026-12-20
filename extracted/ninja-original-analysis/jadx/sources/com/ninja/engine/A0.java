package com.ninja.engine;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nMapBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapBuilder.kt\nkotlin/collections/builders/MapBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,727:1\n1#2:728\n*E\n"})
public final class A0<K, V> implements Map<K, V>, Serializable, InterfaceC4861oooo0oo0 {
    public static final int Oooo0 = 2;

    @InterfaceC1993ka
    public static final OooO00o Oooo000 = new OooO00o(null);
    public static final int Oooo00O = -1640531527;
    public static final int Oooo00o = 8;
    public static final int Oooo0O0 = -1;

    @InterfaceC1993ka
    public static final A0 Oooo0OO;

    @InterfaceC1993ka
    public K[] OooOOoo;
    public int OooOo;

    @InterfaceC1993ka
    public int[] OooOo0;

    @InterfaceC0687Ja
    public V[] OooOo00;

    @InterfaceC1993ka
    public int[] OooOo0O;
    public int OooOo0o;
    public int OooOoO;
    public int OooOoO0;
    public int OooOoOO;

    @InterfaceC0687Ja
    public D0<V> OooOoo;

    @InterfaceC0687Ja
    public C0<K> OooOoo0;

    @InterfaceC0687Ja
    public B0<K, V> OooOooO;
    public boolean OooOooo;

    public static final class OooO00o {
        public OooO00o() {
        }

        public final int OooO0OO(int i) {
            return Integer.highestOneBit(C0555Ek.OooOo0(i, 1) * 3);
        }

        public final int OooO0Oo(int i) {
            return Integer.numberOfLeadingZeros(i) + 1;
        }

        @InterfaceC1993ka
        public final A0 OooO0o0() {
            return A0.Oooo0OO;
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public static final class OooO0O0<K, V> extends C0439OooO0Oo<K, V> implements Iterator<Map.Entry<K, V>>, InterfaceC4856oooo0oO {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(@InterfaceC1993ka A0<K, V> a0) {
            super(a0);
            C4897ooooo0.OooOOOo(a0, "map");
        }

        @Override // java.util.Iterator
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public OooO0OO<K, V> next() {
            OooO00o();
            if (OooO0O0() >= OooO0o0().OooOo) {
                throw new NoSuchElementException();
            }
            int iOooO0O0 = OooO0O0();
            OooO0oo(iOooO0O0 + 1);
            OooO(iOooO0O0);
            OooO0OO<K, V> oooO0OO = new OooO0OO<>(OooO0o0(), OooO0OO());
            OooO0oO();
            return oooO0OO;
        }

        public final void OooOO0O(@InterfaceC1993ka StringBuilder sb) {
            C4897ooooo0.OooOOOo(sb, "sb");
            if (OooO0O0() >= OooO0o0().OooOo) {
                throw new NoSuchElementException();
            }
            int iOooO0O0 = OooO0O0();
            OooO0oo(iOooO0O0 + 1);
            OooO(iOooO0O0);
            Object obj = OooO0o0().OooOOoo[OooO0OO()];
            if (obj == OooO0o0()) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = OooO0o0().OooOo00;
            C4897ooooo0.OooOOO0(objArr);
            Object obj2 = objArr[OooO0OO()];
            if (obj2 == OooO0o0()) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            OooO0oO();
        }

        public final int OooOO0o() {
            if (OooO0O0() >= OooO0o0().OooOo) {
                throw new NoSuchElementException();
            }
            int iOooO0O0 = OooO0O0();
            OooO0oo(iOooO0O0 + 1);
            OooO(iOooO0O0);
            Object obj = OooO0o0().OooOOoo[OooO0OO()];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = OooO0o0().OooOo00;
            C4897ooooo0.OooOOO0(objArr);
            Object obj2 = objArr[OooO0OO()];
            int iHashCode2 = iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
            OooO0oO();
            return iHashCode2;
        }
    }

    public static final class OooO0OO<K, V> implements Map.Entry<K, V>, InterfaceC4861oooo0oo0.OooO00o {

        @InterfaceC1993ka
        public final A0<K, V> OooOOoo;
        public final int OooOo00;

        public OooO0OO(@InterfaceC1993ka A0<K, V> a0, int i) {
            C4897ooooo0.OooOOOo(a0, "map");
            this.OooOOoo = a0;
            this.OooOo00 = i;
        }

        @Override // java.util.Map.Entry
        public boolean equals(@InterfaceC0687Ja Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                if (C4897ooooo0.OooO0oO(entry.getKey(), getKey()) && C4897ooooo0.OooO0oO(entry.getValue(), getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return (K) this.OooOOoo.OooOOoo[this.OooOo00];
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            Object[] objArr = this.OooOOoo.OooOo00;
            C4897ooooo0.OooOOO0(objArr);
            return (V) objArr[this.OooOo00];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            V value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            this.OooOOoo.OooOOO();
            Object[] objArrOooOO0o = this.OooOOoo.OooOO0o();
            int i = this.OooOo00;
            V v2 = (V) objArrOooOO0o[i];
            objArrOooOO0o[i] = v;
            return v2;
        }

        @InterfaceC1993ka
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(getKey());
            sb.append('=');
            sb.append(getValue());
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.A0$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nMapBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapBuilder.kt\nkotlin/collections/builders/MapBuilder$Itr\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,727:1\n1#2:728\n*E\n"})
    public static class C0439OooO0Oo<K, V> {

        @InterfaceC1993ka
        public final A0<K, V> OooOOoo;
        public int OooOo0;
        public int OooOo00;
        public int OooOo0O;

        public C0439OooO0Oo(@InterfaceC1993ka A0<K, V> a0) {
            C4897ooooo0.OooOOOo(a0, "map");
            this.OooOOoo = a0;
            this.OooOo0 = -1;
            this.OooOo0O = a0.OooOoO;
            OooO0oO();
        }

        public final void OooO(int i) {
            this.OooOo0 = i;
        }

        public final void OooO00o() {
            if (this.OooOOoo.OooOoO != this.OooOo0O) {
                throw new ConcurrentModificationException();
            }
        }

        public final int OooO0O0() {
            return this.OooOo00;
        }

        public final int OooO0OO() {
            return this.OooOo0;
        }

        @InterfaceC1993ka
        public final A0<K, V> OooO0o0() {
            return this.OooOOoo;
        }

        public final void OooO0oO() {
            while (this.OooOo00 < this.OooOOoo.OooOo) {
                int[] iArr = this.OooOOoo.OooOo0;
                int i = this.OooOo00;
                if (iArr[i] >= 0) {
                    return;
                } else {
                    this.OooOo00 = i + 1;
                }
            }
        }

        public final void OooO0oo(int i) {
            this.OooOo00 = i;
        }

        public final boolean hasNext() {
            return this.OooOo00 < this.OooOOoo.OooOo;
        }

        public final void remove() {
            OooO00o();
            if (this.OooOo0 == -1) {
                throw new IllegalStateException("Call next() before removing element from the iterator.".toString());
            }
            this.OooOOoo.OooOOO();
            this.OooOOoo.Oooo0oo(this.OooOo0);
            this.OooOo0 = -1;
            this.OooOo0O = this.OooOOoo.OooOoO;
        }
    }

    public static final class OooO0o<K, V> extends C0439OooO0Oo<K, V> implements Iterator<V>, InterfaceC4856oooo0oO {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0o(@InterfaceC1993ka A0<K, V> a0) {
            super(a0);
            C4897ooooo0.OooOOOo(a0, "map");
        }

        @Override // java.util.Iterator
        public V next() {
            OooO00o();
            if (OooO0O0() >= OooO0o0().OooOo) {
                throw new NoSuchElementException();
            }
            int iOooO0O0 = OooO0O0();
            OooO0oo(iOooO0O0 + 1);
            OooO(iOooO0O0);
            Object[] objArr = OooO0o0().OooOo00;
            C4897ooooo0.OooOOO0(objArr);
            V v = (V) objArr[OooO0OO()];
            OooO0oO();
            return v;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.A0$OooO0o0, reason: case insensitive filesystem */
    public static final class C0440OooO0o0<K, V> extends C0439OooO0Oo<K, V> implements Iterator<K>, InterfaceC4856oooo0oO {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0440OooO0o0(@InterfaceC1993ka A0<K, V> a0) {
            super(a0);
            C4897ooooo0.OooOOOo(a0, "map");
        }

        @Override // java.util.Iterator
        public K next() {
            OooO00o();
            if (OooO0O0() >= OooO0o0().OooOo) {
                throw new NoSuchElementException();
            }
            int iOooO0O0 = OooO0O0();
            OooO0oo(iOooO0O0 + 1);
            OooO(iOooO0O0);
            K k = (K) OooO0o0().OooOOoo[OooO0OO()];
            OooO0oO();
            return k;
        }
    }

    static {
        A0 a0 = new A0(0);
        a0.OooOooo = true;
        Oooo0OO = a0;
    }

    public A0() {
        this(8);
    }

    private final void OooOOoo(int i) {
        if (i < 0) {
            throw new OutOfMemoryError();
        }
        if (i > OooOo()) {
            int iOooO0o0 = AbstractC0888OooOoo.OooOOoo.OooO0o0(OooOo(), i);
            this.OooOOoo = (K[]) o0OO0O00.OooO0o0(this.OooOOoo, iOooO0o0);
            V[] vArr = this.OooOo00;
            this.OooOo00 = vArr != null ? (V[]) o0OO0O00.OooO0o0(vArr, iOooO0o0) : null;
            int[] iArrCopyOf = Arrays.copyOf(this.OooOo0, iOooO0o0);
            C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(...)");
            this.OooOo0 = iArrCopyOf;
            int iOooO0OO = Oooo000.OooO0OO(iOooO0o0);
            if (iOooO0OO > OooOoO()) {
                Oooo0OO(iOooO0OO);
            }
        }
    }

    private final void OooOo00(int i) {
        if (OoooO00(i)) {
            Oooo0OO(OooOoO());
        } else {
            OooOOoo(this.OooOo + i);
        }
    }

    private final void Oooo0O0() {
        this.OooOoO++;
    }

    private final Object OoooO0O() throws NotSerializableException {
        if (this.OooOooo) {
            return new C2215nq(this);
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    public final int OooOO0O(K k) {
        OooOOO();
        while (true) {
            int iOooOooO = OooOooO(k);
            int iOooOoo0 = C0555Ek.OooOoo0(this.OooOo0o * 2, OooOoO() / 2);
            int i = 0;
            while (true) {
                int i2 = this.OooOo0O[iOooOooO];
                if (i2 <= 0) {
                    if (this.OooOo >= OooOo()) {
                        OooOo00(1);
                        break;
                    }
                    int i3 = this.OooOo;
                    int i4 = i3 + 1;
                    this.OooOo = i4;
                    this.OooOOoo[i3] = k;
                    this.OooOo0[i3] = iOooOooO;
                    this.OooOo0O[iOooOooO] = i4;
                    this.OooOoOO = size() + 1;
                    Oooo0O0();
                    if (i > this.OooOo0o) {
                        this.OooOo0o = i;
                    }
                    return i3;
                }
                if (C4897ooooo0.OooO0oO(this.OooOOoo[i2 - 1], k)) {
                    return -i2;
                }
                i++;
                if (i > iOooOoo0) {
                    Oooo0OO(OooOoO() * 2);
                    break;
                }
                iOooOooO = iOooOooO == 0 ? OooOoO() - 1 : iOooOooO - 1;
            }
        }
    }

    public final V[] OooOO0o() {
        V[] vArr = this.OooOo00;
        if (vArr != null) {
            return vArr;
        }
        V[] vArr2 = (V[]) o0OO0O00.OooO0Oo(OooOo());
        this.OooOo00 = vArr2;
        return vArr2;
    }

    public final void OooOOO() {
        if (this.OooOooo) {
            throw new UnsupportedOperationException();
        }
    }

    @InterfaceC1993ka
    public final Map<K, V> OooOOO0() {
        OooOOO();
        this.OooOooo = true;
        if (size() > 0) {
            return this;
        }
        A0 a0 = Oooo0OO;
        C4897ooooo0.OooOOO(a0, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return a0;
    }

    public final void OooOOOO() {
        int i;
        V[] vArr = this.OooOo00;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.OooOo;
            if (i2 >= i) {
                break;
            }
            if (this.OooOo0[i2] >= 0) {
                K[] kArr = this.OooOOoo;
                kArr[i3] = kArr[i2];
                if (vArr != null) {
                    vArr[i3] = vArr[i2];
                }
                i3++;
            }
            i2++;
        }
        o0OO0O00.OooO0oO(this.OooOOoo, i3, i);
        if (vArr != null) {
            o0OO0O00.OooO0oO(vArr, i3, this.OooOo);
        }
        this.OooOo = i3;
    }

    public final boolean OooOOOo(@InterfaceC1993ka Collection<?> collection) {
        C4897ooooo0.OooOOOo(collection, C1824id.OooO0O0);
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!OooOOo0((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean OooOOo(Map<?, ?> map) {
        return size() == map.size() && OooOOOo(map.entrySet());
    }

    public final boolean OooOOo0(@InterfaceC1993ka Map.Entry<? extends K, ? extends V> entry) {
        C4897ooooo0.OooOOOo(entry, "entry");
        int iOooOo0O = OooOo0O(entry.getKey());
        if (iOooOo0O < 0) {
            return false;
        }
        V[] vArr = this.OooOo00;
        C4897ooooo0.OooOOO0(vArr);
        return C4897ooooo0.OooO0oO(vArr[iOooOo0O], entry.getValue());
    }

    public final int OooOo() {
        return this.OooOOoo.length;
    }

    @InterfaceC1993ka
    public final OooO0O0<K, V> OooOo0() {
        return new OooO0O0<>(this);
    }

    public final int OooOo0O(K k) {
        int iOooOooO = OooOooO(k);
        int i = this.OooOo0o;
        while (true) {
            int i2 = this.OooOo0O[iOooOooO];
            if (i2 == 0) {
                return -1;
            }
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (C4897ooooo0.OooO0oO(this.OooOOoo[i3], k)) {
                    return i3;
                }
            }
            i--;
            if (i < 0) {
                return -1;
            }
            iOooOooO = iOooOooO == 0 ? OooOoO() - 1 : iOooOooO - 1;
        }
    }

    public final int OooOo0o(V v) {
        int i = this.OooOo;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.OooOo0[i] >= 0) {
                V[] vArr = this.OooOo00;
                C4897ooooo0.OooOOO0(vArr);
                if (C4897ooooo0.OooO0oO(vArr[i], v)) {
                    return i;
                }
            }
        }
    }

    public final int OooOoO() {
        return this.OooOo0O.length;
    }

    @InterfaceC1993ka
    public Set<Map.Entry<K, V>> OooOoO0() {
        B0<K, V> b0 = this.OooOooO;
        if (b0 != null) {
            return b0;
        }
        B0<K, V> b1 = new B0<>(this);
        this.OooOooO = b1;
        return b1;
    }

    @InterfaceC1993ka
    public Set<K> OooOoOO() {
        C0<K> c0 = this.OooOoo0;
        if (c0 != null) {
            return c0;
        }
        C0<K> c1 = new C0<>(this);
        this.OooOoo0 = c1;
        return c1;
    }

    @InterfaceC1993ka
    public Collection<V> OooOoo() {
        D0<V> d0 = this.OooOoo;
        if (d0 != null) {
            return d0;
        }
        D0<V> d1 = new D0<>(this);
        this.OooOoo = d1;
        return d1;
    }

    public int OooOoo0() {
        return this.OooOoOO;
    }

    public final int OooOooO(K k) {
        return ((k != null ? k.hashCode() : 0) * (-1640531527)) >>> this.OooOoO0;
    }

    public final boolean OooOooo() {
        return this.OooOooo;
    }

    public final boolean Oooo(V v) {
        OooOOO();
        int iOooOo0o = OooOo0o(v);
        if (iOooOo0o < 0) {
            return false;
        }
        Oooo0oo(iOooOo0o);
        return true;
    }

    public final boolean Oooo0(int i) {
        int iOooOooO = OooOooO(this.OooOOoo[i]);
        int i2 = this.OooOo0o;
        while (true) {
            int[] iArr = this.OooOo0O;
            if (iArr[iOooOooO] == 0) {
                iArr[iOooOooO] = i + 1;
                this.OooOo0[i] = iOooOooO;
                return true;
            }
            i2--;
            if (i2 < 0) {
                return false;
            }
            iOooOooO = iOooOooO == 0 ? OooOoO() - 1 : iOooOooO - 1;
        }
    }

    @InterfaceC1993ka
    public final C0440OooO0o0<K, V> Oooo000() {
        return new C0440OooO0o0<>(this);
    }

    public final boolean Oooo00O(Collection<? extends Map.Entry<? extends K, ? extends V>> collection) {
        boolean z = false;
        if (collection.isEmpty()) {
            return false;
        }
        OooOo00(collection.size());
        Iterator<? extends Map.Entry<? extends K, ? extends V>> it = collection.iterator();
        while (it.hasNext()) {
            if (Oooo00o(it.next())) {
                z = true;
            }
        }
        return z;
    }

    public final boolean Oooo00o(Map.Entry<? extends K, ? extends V> entry) {
        int iOooOO0O = OooOO0O(entry.getKey());
        V[] vArrOooOO0o = OooOO0o();
        if (iOooOO0O >= 0) {
            vArrOooOO0o[iOooOO0O] = entry.getValue();
            return true;
        }
        int i = (-iOooOO0O) - 1;
        if (C4897ooooo0.OooO0oO(entry.getValue(), vArrOooOO0o[i])) {
            return false;
        }
        vArrOooOO0o[i] = entry.getValue();
        return true;
    }

    public final void Oooo0OO(int i) {
        Oooo0O0();
        if (this.OooOo > size()) {
            OooOOOO();
        }
        int i2 = 0;
        if (i != OooOoO()) {
            this.OooOo0O = new int[i];
            this.OooOoO0 = Oooo000.OooO0Oo(i);
        } else {
            C2602o0O000o0.o000Oo00(this.OooOo0O, 0, 0, OooOoO());
        }
        while (i2 < this.OooOo) {
            int i3 = i2 + 1;
            if (!Oooo0(i2)) {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
            i2 = i3;
        }
    }

    public final void Oooo0o(int i) {
        int iOooOoo0 = C0555Ek.OooOoo0(this.OooOo0o * 2, OooOoO() / 2);
        int i2 = 0;
        int i3 = i;
        do {
            i = i == 0 ? OooOoO() - 1 : i - 1;
            i2++;
            if (i2 > this.OooOo0o) {
                this.OooOo0O[i3] = 0;
                return;
            }
            int[] iArr = this.OooOo0O;
            int i4 = iArr[i];
            if (i4 == 0) {
                iArr[i3] = 0;
                return;
            }
            if (i4 < 0) {
                iArr[i3] = -1;
            } else {
                int i5 = i4 - 1;
                if (((OooOooO(this.OooOOoo[i5]) - i) & (OooOoO() - 1)) >= i2) {
                    this.OooOo0O[i3] = i4;
                    this.OooOo0[i5] = i3;
                }
                iOooOoo0--;
            }
            i3 = i;
            i2 = 0;
            iOooOoo0--;
        } while (iOooOoo0 >= 0);
        this.OooOo0O[i3] = -1;
    }

    public final boolean Oooo0o0(@InterfaceC1993ka Map.Entry<? extends K, ? extends V> entry) {
        C4897ooooo0.OooOOOo(entry, "entry");
        OooOOO();
        int iOooOo0O = OooOo0O(entry.getKey());
        if (iOooOo0O < 0) {
            return false;
        }
        V[] vArr = this.OooOo00;
        C4897ooooo0.OooOOO0(vArr);
        if (!C4897ooooo0.OooO0oO(vArr[iOooOo0O], entry.getValue())) {
            return false;
        }
        Oooo0oo(iOooOo0O);
        return true;
    }

    public final int Oooo0oO(K k) {
        OooOOO();
        int iOooOo0O = OooOo0O(k);
        if (iOooOo0O < 0) {
            return -1;
        }
        Oooo0oo(iOooOo0O);
        return iOooOo0O;
    }

    public final void Oooo0oo(int i) {
        o0OO0O00.OooO0o(this.OooOOoo, i);
        Oooo0o(this.OooOo0[i]);
        this.OooOo0[i] = -1;
        this.OooOoOO = size() - 1;
        Oooo0O0();
    }

    @InterfaceC1993ka
    public final OooO0o<K, V> OoooO0() {
        return new OooO0o<>(this);
    }

    public final boolean OoooO00(int i) {
        int iOooOo = OooOo();
        int i2 = this.OooOo;
        int i3 = iOooOo - i2;
        int size = i2 - size();
        return i3 < i && i3 + size >= i && size >= OooOo() / 4;
    }

    @Override // java.util.Map
    public void clear() {
        OooOOO();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(0, this.OooOo - 1).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            int[] iArr = this.OooOo0;
            int i = iArr[iOooO0O0];
            if (i >= 0) {
                this.OooOo0O[i] = 0;
                iArr[iOooO0O0] = -1;
            }
        }
        o0OO0O00.OooO0oO(this.OooOOoo, 0, this.OooOo);
        V[] vArr = this.OooOo00;
        if (vArr != null) {
            o0OO0O00.OooO0oO(vArr, 0, this.OooOo);
        }
        this.OooOoOO = 0;
        this.OooOo = 0;
        Oooo0O0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return OooOo0O(obj) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return OooOo0o(obj) >= 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return OooOoO0();
    }

    @Override // java.util.Map
    public boolean equals(@InterfaceC0687Ja Object obj) {
        return obj == this || ((obj instanceof Map) && OooOOo((Map) obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    @InterfaceC0687Ja
    public V get(Object obj) {
        int iOooOo0O = OooOo0O(obj);
        if (iOooOo0O < 0) {
            return null;
        }
        V[] vArr = this.OooOo00;
        C4897ooooo0.OooOOO0(vArr);
        return vArr[iOooOo0O];
    }

    @Override // java.util.Map
    public int hashCode() {
        OooO0O0<K, V> oooO0O0OooOo0 = OooOo0();
        int iOooOO0o = 0;
        while (oooO0O0OooOo0.hasNext()) {
            iOooOO0o += oooO0O0OooOo0.OooOO0o();
        }
        return iOooOO0o;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return OooOoOO();
    }

    @Override // java.util.Map
    @InterfaceC0687Ja
    public V put(K k, V v) {
        OooOOO();
        int iOooOO0O = OooOO0O(k);
        V[] vArrOooOO0o = OooOO0o();
        if (iOooOO0O >= 0) {
            vArrOooOO0o[iOooOO0O] = v;
            return null;
        }
        int i = (-iOooOO0O) - 1;
        V v2 = vArrOooOO0o[i];
        vArrOooOO0o[i] = v;
        return v2;
    }

    @Override // java.util.Map
    public void putAll(@InterfaceC1993ka Map<? extends K, ? extends V> map) {
        C4897ooooo0.OooOOOo(map, InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO);
        OooOOO();
        Oooo00O(map.entrySet());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    @InterfaceC0687Ja
    public V remove(Object obj) {
        int iOooo0oO = Oooo0oO(obj);
        if (iOooo0oO < 0) {
            return null;
        }
        V[] vArr = this.OooOo00;
        C4897ooooo0.OooOOO0(vArr);
        V v = vArr[iOooo0oO];
        o0OO0O00.OooO0o(vArr, iOooo0oO);
        return v;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return OooOoo0();
    }

    @InterfaceC1993ka
    public String toString() {
        StringBuilder sb = new StringBuilder((size() * 3) + 2);
        sb.append("{");
        OooO0O0<K, V> oooO0O0OooOo0 = OooOo0();
        int i = 0;
        while (oooO0O0OooOo0.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            oooO0O0OooOo0.OooOO0O(sb);
            i++;
        }
        sb.append("}");
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return OooOoo();
    }

    public A0(int i) {
        this(o0OO0O00.OooO0Oo(i), null, new int[i], new int[Oooo000.OooO0OO(i)], 2, 0);
    }

    public A0(K[] kArr, V[] vArr, int[] iArr, int[] iArr2, int i, int i2) {
        this.OooOOoo = kArr;
        this.OooOo00 = vArr;
        this.OooOo0 = iArr;
        this.OooOo0O = iArr2;
        this.OooOo0o = i;
        this.OooOo = i2;
        this.OooOoO0 = Oooo000.OooO0Oo(OooOoO());
    }
}
