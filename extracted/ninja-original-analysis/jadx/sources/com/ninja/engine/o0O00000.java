package com.ninja.engine;

import androidx.lifecycle.C0269OooOOo;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class o0O00000 {
    public static final int OooO00o = 4;

    public static final <E> boolean OooO(@InterfaceC1993ka C2578o00ooooo<E> c2578o00ooooo, @InterfaceC1993ka Collection<? extends E> collection) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "<this>");
        C4897ooooo0.OooOOOo(collection, "elements");
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            if (!c2578o00ooooo.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static final <E> void OooO00o(@InterfaceC1993ka C2578o00ooooo<E> c2578o00ooooo, @InterfaceC1993ka C2578o00ooooo<? extends E> c2578o00ooooo2) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "<this>");
        C4897ooooo0.OooOOOo(c2578o00ooooo2, "array");
        int iOooO0oo = c2578o00ooooo2.OooO0oo();
        c2578o00ooooo.OooO0O0(c2578o00ooooo.OooO0oo() + iOooO0oo);
        if (c2578o00ooooo.OooO0oo() != 0) {
            for (int i = 0; i < iOooO0oo; i++) {
                c2578o00ooooo.add(c2578o00ooooo2.OooOOO(i));
            }
            return;
        }
        if (iOooO0oo > 0) {
            C2602o0O000o0.o00000O(c2578o00ooooo2.OooO0o0(), c2578o00ooooo.OooO0o0(), 0, 0, iOooO0oo, 6, null);
            C2602o0O000o0.o00000Oo(c2578o00ooooo2.OooO0OO(), c2578o00ooooo.OooO0OO(), 0, 0, iOooO0oo, 6, null);
            if (c2578o00ooooo.OooO0oo() != 0) {
                throw new ConcurrentModificationException();
            }
            c2578o00ooooo.OooOOO0(iOooO0oo);
        }
    }

    public static final <E> boolean OooO0O0(@InterfaceC1993ka C2578o00ooooo<E> c2578o00ooooo, @InterfaceC1993ka Collection<? extends E> collection) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "<this>");
        C4897ooooo0.OooOOOo(collection, "elements");
        c2578o00ooooo.OooO0O0(c2578o00ooooo.OooO0oo() + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= c2578o00ooooo.add(it.next());
        }
        return zAdd;
    }

    public static final <E> boolean OooO0OO(@InterfaceC1993ka C2578o00ooooo<E> c2578o00ooooo, E e) {
        int i;
        int iOooOOO;
        C4897ooooo0.OooOOOo(c2578o00ooooo, "<this>");
        int iOooO0oo = c2578o00ooooo.OooO0oo();
        if (e == null) {
            iOooOOO = OooOOOo(c2578o00ooooo);
            i = 0;
        } else {
            int iHashCode = e.hashCode();
            i = iHashCode;
            iOooOOO = OooOOO(c2578o00ooooo, e, iHashCode);
        }
        if (iOooOOO >= 0) {
            return false;
        }
        int i2 = ~iOooOOO;
        if (iOooO0oo >= c2578o00ooooo.OooO0o0().length) {
            int i3 = 8;
            if (iOooO0oo >= 8) {
                i3 = (iOooO0oo >> 1) + iOooO0oo;
            } else if (iOooO0oo < 4) {
                i3 = 4;
            }
            int[] iArrOooO0o0 = c2578o00ooooo.OooO0o0();
            Object[] objArrOooO0OO = c2578o00ooooo.OooO0OO();
            OooO0Oo(c2578o00ooooo, i3);
            if (iOooO0oo != c2578o00ooooo.OooO0oo()) {
                throw new ConcurrentModificationException();
            }
            if (!(c2578o00ooooo.OooO0o0().length == 0)) {
                C2602o0O000o0.o00000O(iArrOooO0o0, c2578o00ooooo.OooO0o0(), 0, 0, iArrOooO0o0.length, 6, null);
                C2602o0O000o0.o00000Oo(objArrOooO0OO, c2578o00ooooo.OooO0OO(), 0, 0, objArrOooO0OO.length, 6, null);
            }
        }
        if (i2 < iOooO0oo) {
            int i4 = i2 + 1;
            C2602o0O000o0.o0OO00O(c2578o00ooooo.OooO0o0(), c2578o00ooooo.OooO0o0(), i4, i2, iOooO0oo);
            C2602o0O000o0.o0O0O00(c2578o00ooooo.OooO0OO(), c2578o00ooooo.OooO0OO(), i4, i2, iOooO0oo);
        }
        if (iOooO0oo != c2578o00ooooo.OooO0oo() || i2 >= c2578o00ooooo.OooO0o0().length) {
            throw new ConcurrentModificationException();
        }
        c2578o00ooooo.OooO0o0()[i2] = i;
        c2578o00ooooo.OooO0OO()[i2] = e;
        c2578o00ooooo.OooOOO0(c2578o00ooooo.OooO0oo() + 1);
        return true;
    }

    public static final <E> void OooO0Oo(@InterfaceC1993ka C2578o00ooooo<E> c2578o00ooooo, int i) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "<this>");
        c2578o00ooooo.OooOO0o(new int[i]);
        c2578o00ooooo.OooOO0O(new Object[i]);
    }

    @InterfaceC1993ka
    public static final <T> C2578o00ooooo<T> OooO0o(@InterfaceC1993ka T... tArr) {
        C4897ooooo0.OooOOOo(tArr, C0269OooOOo.OooO0oO);
        C2578o00ooooo<T> c2578o00ooooo = new C2578o00ooooo<>(tArr.length);
        for (T t : tArr) {
            c2578o00ooooo.add(t);
        }
        return c2578o00ooooo;
    }

    @InterfaceC1993ka
    public static final <T> C2578o00ooooo<T> OooO0o0() {
        return new C2578o00ooooo<>(0, 1, null);
    }

    public static final <E> int OooO0oO(@InterfaceC1993ka C2578o00ooooo<E> c2578o00ooooo, int i) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "<this>");
        try {
            return C4554ooOOOOoO.OooO00o(c2578o00ooooo.OooO0o0(), c2578o00ooooo.OooO0oo(), i);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static final <E> void OooO0oo(@InterfaceC1993ka C2578o00ooooo<E> c2578o00ooooo) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "<this>");
        if (c2578o00ooooo.OooO0oo() != 0) {
            c2578o00ooooo.OooOO0o(C4554ooOOOOoO.OooO00o);
            c2578o00ooooo.OooOO0O(C4554ooOOOOoO.OooO0OO);
            c2578o00ooooo.OooOOO0(0);
        }
        if (c2578o00ooooo.OooO0oo() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    public static final <E> boolean OooOO0(@InterfaceC1993ka C2578o00ooooo<E> c2578o00ooooo, E e) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "<this>");
        return c2578o00ooooo.indexOf(e) >= 0;
    }

    public static final <E> void OooOO0O(@InterfaceC1993ka C2578o00ooooo<E> c2578o00ooooo, int i) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "<this>");
        int iOooO0oo = c2578o00ooooo.OooO0oo();
        if (c2578o00ooooo.OooO0o0().length < i) {
            int[] iArrOooO0o0 = c2578o00ooooo.OooO0o0();
            Object[] objArrOooO0OO = c2578o00ooooo.OooO0OO();
            OooO0Oo(c2578o00ooooo, i);
            if (c2578o00ooooo.OooO0oo() > 0) {
                C2602o0O000o0.o00000O(iArrOooO0o0, c2578o00ooooo.OooO0o0(), 0, 0, c2578o00ooooo.OooO0oo(), 6, null);
                C2602o0O000o0.o00000Oo(objArrOooO0OO, c2578o00ooooo.OooO0OO(), 0, 0, c2578o00ooooo.OooO0oo(), 6, null);
            }
        }
        if (c2578o00ooooo.OooO0oo() != iOooO0oo) {
            throw new ConcurrentModificationException();
        }
    }

    public static final <E> boolean OooOO0o(@InterfaceC1993ka C2578o00ooooo<E> c2578o00ooooo, @InterfaceC0687Ja Object obj) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "<this>");
        if (c2578o00ooooo == obj) {
            return true;
        }
        if (!(obj instanceof Set) || c2578o00ooooo.size() != ((Set) obj).size()) {
            return false;
        }
        try {
            int iOooO0oo = c2578o00ooooo.OooO0oo();
            for (int i = 0; i < iOooO0oo; i++) {
                if (!((Set) obj).contains(c2578o00ooooo.OooOOO(i))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static final <E> int OooOOO(@InterfaceC1993ka C2578o00ooooo<E> c2578o00ooooo, @InterfaceC0687Ja Object obj, int i) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "<this>");
        int iOooO0oo = c2578o00ooooo.OooO0oo();
        if (iOooO0oo == 0) {
            return -1;
        }
        int iOooO0oO = OooO0oO(c2578o00ooooo, i);
        if (iOooO0oO < 0 || C4897ooooo0.OooO0oO(obj, c2578o00ooooo.OooO0OO()[iOooO0oO])) {
            return iOooO0oO;
        }
        int i2 = iOooO0oO + 1;
        while (i2 < iOooO0oo && c2578o00ooooo.OooO0o0()[i2] == i) {
            if (C4897ooooo0.OooO0oO(obj, c2578o00ooooo.OooO0OO()[i2])) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iOooO0oO - 1; i3 >= 0 && c2578o00ooooo.OooO0o0()[i3] == i; i3--) {
            if (C4897ooooo0.OooO0oO(obj, c2578o00ooooo.OooO0OO()[i3])) {
                return i3;
            }
        }
        return ~i2;
    }

    public static final <E> int OooOOO0(@InterfaceC1993ka C2578o00ooooo<E> c2578o00ooooo) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "<this>");
        int[] iArrOooO0o0 = c2578o00ooooo.OooO0o0();
        int iOooO0oo = c2578o00ooooo.OooO0oo();
        int i = 0;
        for (int i2 = 0; i2 < iOooO0oo; i2++) {
            i += iArrOooO0o0[i2];
        }
        return i;
    }

    public static final <E> int OooOOOO(@InterfaceC1993ka C2578o00ooooo<E> c2578o00ooooo, @InterfaceC0687Ja Object obj) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "<this>");
        return obj == null ? OooOOOo(c2578o00ooooo) : OooOOO(c2578o00ooooo, obj, obj.hashCode());
    }

    public static final <E> int OooOOOo(@InterfaceC1993ka C2578o00ooooo<E> c2578o00ooooo) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "<this>");
        return OooOOO(c2578o00ooooo, null, 0);
    }

    public static final <E> boolean OooOOo(@InterfaceC1993ka C2578o00ooooo<E> c2578o00ooooo, @InterfaceC1993ka C2578o00ooooo<? extends E> c2578o00ooooo2) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "<this>");
        C4897ooooo0.OooOOOo(c2578o00ooooo2, "array");
        int iOooO0oo = c2578o00ooooo2.OooO0oo();
        int iOooO0oo2 = c2578o00ooooo.OooO0oo();
        for (int i = 0; i < iOooO0oo; i++) {
            c2578o00ooooo.remove(c2578o00ooooo2.OooOOO(i));
        }
        return iOooO0oo2 != c2578o00ooooo.OooO0oo();
    }

    public static final <E> boolean OooOOo0(@InterfaceC1993ka C2578o00ooooo<E> c2578o00ooooo) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "<this>");
        return c2578o00ooooo.OooO0oo() <= 0;
    }

    public static final <E> boolean OooOOoo(@InterfaceC1993ka C2578o00ooooo<E> c2578o00ooooo, @InterfaceC1993ka Collection<? extends E> collection) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "<this>");
        C4897ooooo0.OooOOOo(collection, "elements");
        Iterator<? extends E> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= c2578o00ooooo.remove(it.next());
        }
        return zRemove;
    }

    public static final <E> E OooOo(@InterfaceC1993ka C2578o00ooooo<E> c2578o00ooooo, int i) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "<this>");
        return (E) c2578o00ooooo.OooO0OO()[i];
    }

    public static final <E> boolean OooOo0(@InterfaceC1993ka C2578o00ooooo<E> c2578o00ooooo, E e) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "<this>");
        int iIndexOf = c2578o00ooooo.indexOf(e);
        if (iIndexOf < 0) {
            return false;
        }
        c2578o00ooooo.OooOO0(iIndexOf);
        return true;
    }

    public static final <E> E OooOo00(@InterfaceC1993ka C2578o00ooooo<E> c2578o00ooooo, int i) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "<this>");
        int iOooO0oo = c2578o00ooooo.OooO0oo();
        E e = (E) c2578o00ooooo.OooO0OO()[i];
        if (iOooO0oo <= 1) {
            c2578o00ooooo.clear();
        } else {
            int i2 = iOooO0oo - 1;
            if (c2578o00ooooo.OooO0o0().length <= 8 || c2578o00ooooo.OooO0oo() >= c2578o00ooooo.OooO0o0().length / 3) {
                if (i < i2) {
                    int i3 = i + 1;
                    C2602o0O000o0.o0OO00O(c2578o00ooooo.OooO0o0(), c2578o00ooooo.OooO0o0(), i, i3, iOooO0oo);
                    C2602o0O000o0.o0O0O00(c2578o00ooooo.OooO0OO(), c2578o00ooooo.OooO0OO(), i, i3, iOooO0oo);
                }
                c2578o00ooooo.OooO0OO()[i2] = null;
            } else {
                int iOooO0oo2 = c2578o00ooooo.OooO0oo() > 8 ? c2578o00ooooo.OooO0oo() + (c2578o00ooooo.OooO0oo() >> 1) : 8;
                int[] iArrOooO0o0 = c2578o00ooooo.OooO0o0();
                Object[] objArrOooO0OO = c2578o00ooooo.OooO0OO();
                OooO0Oo(c2578o00ooooo, iOooO0oo2);
                if (i > 0) {
                    C2602o0O000o0.o00000O(iArrOooO0o0, c2578o00ooooo.OooO0o0(), 0, 0, i, 6, null);
                    C2602o0O000o0.o00000Oo(objArrOooO0OO, c2578o00ooooo.OooO0OO(), 0, 0, i, 6, null);
                }
                if (i < i2) {
                    int i4 = i + 1;
                    C2602o0O000o0.o0OO00O(iArrOooO0o0, c2578o00ooooo.OooO0o0(), i, i4, iOooO0oo);
                    C2602o0O000o0.o0O0O00(objArrOooO0OO, c2578o00ooooo.OooO0OO(), i, i4, iOooO0oo);
                }
            }
            if (iOooO0oo != c2578o00ooooo.OooO0oo()) {
                throw new ConcurrentModificationException();
            }
            c2578o00ooooo.OooOOO0(i2);
        }
        return e;
    }

    public static final <E> boolean OooOo0O(@InterfaceC1993ka C2578o00ooooo<E> c2578o00ooooo, @InterfaceC1993ka Collection<? extends E> collection) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "<this>");
        C4897ooooo0.OooOOOo(collection, "elements");
        boolean z = false;
        for (int iOooO0oo = c2578o00ooooo.OooO0oo() - 1; -1 < iOooO0oo; iOooO0oo--) {
            if (!C3124o0ooooo0.o000o00o(collection, c2578o00ooooo.OooO0OO()[iOooO0oo])) {
                c2578o00ooooo.OooOO0(iOooO0oo);
                z = true;
            }
        }
        return z;
    }

    @InterfaceC1993ka
    public static final <E> String OooOo0o(@InterfaceC1993ka C2578o00ooooo<E> c2578o00ooooo) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "<this>");
        if (c2578o00ooooo.isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(c2578o00ooooo.OooO0oo() * 14);
        sb.append('{');
        int iOooO0oo = c2578o00ooooo.OooO0oo();
        for (int i = 0; i < iOooO0oo; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            E eOooOOO = c2578o00ooooo.OooOOO(i);
            if (eOooOOO != c2578o00ooooo) {
                sb.append(eOooOOO);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }
}
