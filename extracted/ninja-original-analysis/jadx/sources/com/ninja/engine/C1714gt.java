package com.ninja.engine;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.gt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nSimpleArrayMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleArrayMap.kt\nandroidx/collection/SimpleArrayMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,769:1\n297#1,5:770\n297#1,5:775\n1#2:780\n*S KotlinDebug\n*F\n+ 1 SimpleArrayMap.kt\nandroidx/collection/SimpleArrayMap\n*L\n276#1:770,5\n291#1:775,5\n*E\n"})
public class C1714gt<K, V> {

    @InterfaceC1993ka
    public int[] OooOOoo;
    public int OooOo0;

    @InterfaceC1993ka
    public Object[] OooOo00;

    @InterfaceC4823oooOooOo
    public C1714gt() {
        this(0, 1, null);
    }

    public K OooO(int i) {
        if (i >= 0 && i < this.OooOo0) {
            return (K) this.OooOo00[i << 1];
        }
        throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i).toString());
    }

    @InterfaceC4821oooOooO0(name = "__restricted$indexOfValue")
    public final int OooO00o(V v) {
        int i = this.OooOo0 * 2;
        Object[] objArr = this.OooOo00;
        if (v == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (C4897ooooo0.OooO0oO(v, objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public void OooO0O0(int i) {
        int i2 = this.OooOo0;
        int[] iArr = this.OooOOoo;
        if (iArr.length < i) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i);
            C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(this, newSize)");
            this.OooOOoo = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.OooOo00, i * 2);
            C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(this, newSize)");
            this.OooOo00 = objArrCopyOf;
        }
        if (this.OooOo0 != i2) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends V> T OooO0OO(Object obj, T t) {
        int iOooO0oO = OooO0oO(obj);
        return iOooO0oO >= 0 ? (T) this.OooOo00[(iOooO0oO << 1) + 1] : t;
    }

    public final int OooO0o0(K k, int i) {
        int i2 = this.OooOo0;
        if (i2 == 0) {
            return -1;
        }
        int iOooO00o = C4554ooOOOOoO.OooO00o(this.OooOOoo, i2, i);
        if (iOooO00o < 0 || C4897ooooo0.OooO0oO(k, this.OooOo00[iOooO00o << 1])) {
            return iOooO00o;
        }
        int i3 = iOooO00o + 1;
        while (i3 < i2 && this.OooOOoo[i3] == i) {
            if (C4897ooooo0.OooO0oO(k, this.OooOo00[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iOooO00o - 1; i4 >= 0 && this.OooOOoo[i4] == i; i4--) {
            if (C4897ooooo0.OooO0oO(k, this.OooOo00[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public int OooO0oO(K k) {
        return k == null ? OooO0oo() : OooO0o0(k, k.hashCode());
    }

    public final int OooO0oo() {
        int i = this.OooOo0;
        if (i == 0) {
            return -1;
        }
        int iOooO00o = C4554ooOOOOoO.OooO00o(this.OooOOoo, i, 0);
        if (iOooO00o < 0 || this.OooOo00[iOooO00o << 1] == null) {
            return iOooO00o;
        }
        int i2 = iOooO00o + 1;
        while (i2 < i && this.OooOOoo[i2] == 0) {
            if (this.OooOo00[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iOooO00o - 1; i3 >= 0 && this.OooOOoo[i3] == 0; i3--) {
            if (this.OooOo00[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public void OooOO0(@InterfaceC1993ka C1714gt<? extends K, ? extends V> c1714gt) {
        C4897ooooo0.OooOOOo(c1714gt, "map");
        int i = c1714gt.OooOo0;
        OooO0O0(this.OooOo0 + i);
        if (this.OooOo0 != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(c1714gt.OooO(i2), c1714gt.OooOOO0(i2));
            }
        } else if (i > 0) {
            C2602o0O000o0.o0OO00O(c1714gt.OooOOoo, this.OooOOoo, 0, 0, i);
            C2602o0O000o0.o0O0O00(c1714gt.OooOo00, this.OooOo00, 0, 0, i << 1);
            this.OooOo0 = i;
        }
    }

    public V OooOO0O(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.OooOo0)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i).toString());
        }
        Object[] objArr = this.OooOo00;
        int i3 = i << 1;
        V v = (V) objArr[i3 + 1];
        if (i2 <= 1) {
            clear();
        } else {
            int i4 = i2 - 1;
            int[] iArr = this.OooOOoo;
            if (iArr.length <= 8 || i2 >= iArr.length / 3) {
                if (i < i4) {
                    int i5 = i + 1;
                    C2602o0O000o0.o0OO00O(iArr, iArr, i, i5, i2);
                    Object[] objArr2 = this.OooOo00;
                    C2602o0O000o0.o0O0O00(objArr2, objArr2, i3, i5 << 1, i2 << 1);
                }
                Object[] objArr3 = this.OooOo00;
                int i6 = i4 << 1;
                objArr3[i6] = null;
                objArr3[i6 + 1] = null;
            } else {
                int i7 = i2 > 8 ? i2 + (i2 >> 1) : 8;
                int[] iArrCopyOf = Arrays.copyOf(iArr, i7);
                C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(this, newSize)");
                this.OooOOoo = iArrCopyOf;
                Object[] objArrCopyOf = Arrays.copyOf(this.OooOo00, i7 << 1);
                C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(this, newSize)");
                this.OooOo00 = objArrCopyOf;
                if (i2 != this.OooOo0) {
                    throw new ConcurrentModificationException();
                }
                if (i > 0) {
                    C2602o0O000o0.o0OO00O(iArr, this.OooOOoo, 0, 0, i);
                    C2602o0O000o0.o0O0O00(objArr, this.OooOo00, 0, 0, i3);
                }
                if (i < i4) {
                    int i8 = i + 1;
                    C2602o0O000o0.o0OO00O(iArr, this.OooOOoo, i, i8, i2);
                    C2602o0O000o0.o0O0O00(objArr, this.OooOo00, i3, i8 << 1, i2 << 1);
                }
            }
            if (i2 != this.OooOo0) {
                throw new ConcurrentModificationException();
            }
            this.OooOo0 = i4;
        }
        return v;
    }

    public V OooOO0o(int i, V v) {
        if (i < 0 || i >= this.OooOo0) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i).toString());
        }
        int i2 = (i << 1) + 1;
        Object[] objArr = this.OooOo00;
        V v2 = (V) objArr[i2];
        objArr[i2] = v;
        return v2;
    }

    public V OooOOO0(int i) {
        if (i >= 0 && i < this.OooOo0) {
            return (V) this.OooOo00[(i << 1) + 1];
        }
        throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i).toString());
    }

    public void clear() {
        if (this.OooOo0 > 0) {
            this.OooOOoo = C4554ooOOOOoO.OooO00o;
            this.OooOo00 = C4554ooOOOOoO.OooO0OO;
            this.OooOo0 = 0;
        }
        if (this.OooOo0 > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(K k) {
        return OooO0oO(k) >= 0;
    }

    public boolean containsValue(V v) {
        return OooO00o(v) >= 0;
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof C1714gt) {
                if (size() != ((C1714gt) obj).size()) {
                    return false;
                }
                C1714gt c1714gt = (C1714gt) obj;
                int i = this.OooOo0;
                for (int i2 = 0; i2 < i; i2++) {
                    K kOooO = OooO(i2);
                    V vOooOOO0 = OooOOO0(i2);
                    Object obj2 = c1714gt.get(kOooO);
                    if (vOooOOO0 == null) {
                        if (obj2 != null || !c1714gt.containsKey(kOooO)) {
                            return false;
                        }
                    } else if (!C4897ooooo0.OooO0oO(vOooOOO0, obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || size() != ((Map) obj).size()) {
                return false;
            }
            int i3 = this.OooOo0;
            for (int i4 = 0; i4 < i3; i4++) {
                K kOooO2 = OooO(i4);
                V vOooOOO1 = OooOOO0(i4);
                Object obj3 = ((Map) obj).get(kOooO2);
                if (vOooOOO1 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(kOooO2)) {
                        return false;
                    }
                } else if (!C4897ooooo0.OooO0oO(vOooOOO1, obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    @InterfaceC0687Ja
    public V get(K k) {
        int iOooO0oO = OooO0oO(k);
        if (iOooO0oO >= 0) {
            return (V) this.OooOo00[(iOooO0oO << 1) + 1];
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public V getOrDefault(@InterfaceC0687Ja Object obj, V v) {
        int iOooO0oO = OooO0oO(obj);
        return iOooO0oO >= 0 ? (V) this.OooOo00[(iOooO0oO << 1) + 1] : v;
    }

    public int hashCode() {
        int[] iArr = this.OooOOoo;
        Object[] objArr = this.OooOo00;
        int i = this.OooOo0;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public boolean isEmpty() {
        return this.OooOo0 <= 0;
    }

    @InterfaceC0687Ja
    public V put(K k, V v) {
        int i = this.OooOo0;
        int iHashCode = k != null ? k.hashCode() : 0;
        int iOooO0o0 = k != null ? OooO0o0(k, iHashCode) : OooO0oo();
        if (iOooO0o0 >= 0) {
            int i2 = (iOooO0o0 << 1) + 1;
            Object[] objArr = this.OooOo00;
            V v2 = (V) objArr[i2];
            objArr[i2] = v;
            return v2;
        }
        int i3 = ~iOooO0o0;
        int[] iArr = this.OooOOoo;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i4);
            C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(this, newSize)");
            this.OooOOoo = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.OooOo00, i4 << 1);
            C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(this, newSize)");
            this.OooOo00 = objArrCopyOf;
            if (i != this.OooOo0) {
                throw new ConcurrentModificationException();
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.OooOOoo;
            int i5 = i3 + 1;
            C2602o0O000o0.o0OO00O(iArr2, iArr2, i5, i3, i);
            Object[] objArr2 = this.OooOo00;
            C2602o0O000o0.o0O0O00(objArr2, objArr2, i5 << 1, i3 << 1, this.OooOo0 << 1);
        }
        int i6 = this.OooOo0;
        if (i == i6) {
            int[] iArr3 = this.OooOOoo;
            if (i3 < iArr3.length) {
                iArr3[i3] = iHashCode;
                Object[] objArr3 = this.OooOo00;
                int i7 = i3 << 1;
                objArr3[i7] = k;
                objArr3[i7 + 1] = v;
                this.OooOo0 = i6 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    @InterfaceC0687Ja
    public V putIfAbsent(K k, V v) {
        V v2 = get(k);
        return v2 == null ? put(k, v) : v2;
    }

    @InterfaceC0687Ja
    public V remove(K k) {
        int iOooO0oO = OooO0oO(k);
        if (iOooO0oO >= 0) {
            return OooOO0O(iOooO0oO);
        }
        return null;
    }

    @InterfaceC0687Ja
    public V replace(K k, V v) {
        int iOooO0oO = OooO0oO(k);
        if (iOooO0oO >= 0) {
            return OooOO0o(iOooO0oO, v);
        }
        return null;
    }

    public int size() {
        return this.OooOo0;
    }

    @InterfaceC1993ka
    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.OooOo0 * 28);
        sb.append('{');
        int i = this.OooOo0;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            K kOooO = OooO(i2);
            if (kOooO != sb) {
                sb.append(kOooO);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V vOooOOO0 = OooOOO0(i2);
            if (vOooOOO0 != sb) {
                sb.append(vOooOOO0);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    @InterfaceC4823oooOooOo
    public C1714gt(int i) {
        this.OooOOoo = i == 0 ? C4554ooOOOOoO.OooO00o : new int[i];
        this.OooOo00 = i == 0 ? C4554ooOOOOoO.OooO0OO : new Object[i << 1];
    }

    public boolean remove(K k, V v) {
        int iOooO0oO = OooO0oO(k);
        if (iOooO0oO < 0 || !C4897ooooo0.OooO0oO(v, OooOOO0(iOooO0oO))) {
            return false;
        }
        OooOO0O(iOooO0oO);
        return true;
    }

    public boolean replace(K k, V v, V v2) {
        int iOooO0oO = OooO0oO(k);
        if (iOooO0oO < 0 || !C4897ooooo0.OooO0oO(v, OooOOO0(iOooO0oO))) {
            return false;
        }
        OooOO0o(iOooO0oO, v2);
        return true;
    }

    public /* synthetic */ C1714gt(int i, int i2, C3469oOO000oo c3469oOO000oo) {
        this((i2 & 1) != 0 ? 0 : i);
    }

    public C1714gt(@InterfaceC0687Ja C1714gt<? extends K, ? extends V> c1714gt) {
        this(0, 1, null);
        if (c1714gt != null) {
            OooOO0(c1714gt);
        }
    }
}
