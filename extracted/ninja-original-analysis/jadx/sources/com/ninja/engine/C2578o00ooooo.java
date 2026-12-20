package com.ninja.engine;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.o00ooooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nArraySet.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArraySet.jvm.kt\nandroidx/collection/ArraySet\n+ 2 ArraySet.kt\nandroidx/collection/ArraySetKt\n*L\n1#1,300:1\n304#2,10:301\n317#2,14:311\n334#2:325\n339#2:326\n345#2:327\n350#2:328\n355#2,61:329\n420#2,17:390\n440#2,6:407\n450#2,60:413\n518#2,9:473\n531#2,22:482\n557#2,7:504\n568#2,19:511\n591#2,6:530\n601#2,6:536\n611#2,5:542\n620#2,8:547\n*S KotlinDebug\n*F\n+ 1 ArraySet.jvm.kt\nandroidx/collection/ArraySet\n*L\n98#1:301,10\n108#1:311,14\n118#1:325\n128#1:326\n138#1:327\n145#1:328\n157#1:329,61\n167#1:390,17\n177#1:407,6\n188#1:413,60\n197#1:473,9\n224#1:482,22\n231#1:504,7\n240#1:511,19\n267#1:530,6\n276#1:536,6\n286#1:542,5\n297#1:547,8\n*E\n"})
public final class C2578o00ooooo<E> implements Collection<E>, Set<E>, InterfaceC4852oooo0o, InterfaceC4885ooooOOoO {

    @InterfaceC1993ka
    public int[] OooOOoo;
    public int OooOo0;

    @InterfaceC1993ka
    public Object[] OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.o00ooooo$OooO00o */
    public final class OooO00o extends AbstractC4616ooOo0Oo0<E> {
        public OooO00o() {
            super(C2578o00ooooo.this.OooO0oo());
        }

        @Override // com.ninja.engine.AbstractC4616ooOo0Oo0
        public E OooO00o(int i) {
            return C2578o00ooooo.this.OooOOO(i);
        }

        @Override // com.ninja.engine.AbstractC4616ooOo0Oo0
        public void OooO0O0(int i) {
            C2578o00ooooo.this.OooOO0(i);
        }
    }

    @InterfaceC4823oooOooOo
    public C2578o00ooooo() {
        this(0, 1, null);
    }

    public final boolean OooO(@InterfaceC1993ka C2578o00ooooo<? extends E> c2578o00ooooo) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "array");
        int iOooO0oo = c2578o00ooooo.OooO0oo();
        int iOooO0oo2 = OooO0oo();
        for (int i = 0; i < iOooO0oo; i++) {
            remove(c2578o00ooooo.OooOOO(i));
        }
        return iOooO0oo2 != OooO0oo();
    }

    public final void OooO00o(@InterfaceC1993ka C2578o00ooooo<? extends E> c2578o00ooooo) {
        C4897ooooo0.OooOOOo(c2578o00ooooo, "array");
        int iOooO0oo = c2578o00ooooo.OooO0oo();
        OooO0O0(OooO0oo() + iOooO0oo);
        if (OooO0oo() != 0) {
            for (int i = 0; i < iOooO0oo; i++) {
                add(c2578o00ooooo.OooOOO(i));
            }
            return;
        }
        if (iOooO0oo > 0) {
            C2602o0O000o0.o00000O(c2578o00ooooo.OooO0o0(), OooO0o0(), 0, 0, iOooO0oo, 6, null);
            C2602o0O000o0.o00000Oo(c2578o00ooooo.OooO0OO(), OooO0OO(), 0, 0, iOooO0oo, 6, null);
            if (OooO0oo() != 0) {
                throw new ConcurrentModificationException();
            }
            OooOOO0(iOooO0oo);
        }
    }

    public final void OooO0O0(int i) {
        int iOooO0oo = OooO0oo();
        if (OooO0o0().length < i) {
            int[] iArrOooO0o0 = OooO0o0();
            Object[] objArrOooO0OO = OooO0OO();
            o0O00000.OooO0Oo(this, i);
            if (OooO0oo() > 0) {
                C2602o0O000o0.o00000O(iArrOooO0o0, OooO0o0(), 0, 0, OooO0oo(), 6, null);
                C2602o0O000o0.o00000Oo(objArrOooO0OO, OooO0OO(), 0, 0, OooO0oo(), 6, null);
            }
        }
        if (OooO0oo() != iOooO0oo) {
            throw new ConcurrentModificationException();
        }
    }

    @InterfaceC1993ka
    public final Object[] OooO0OO() {
        return this.OooOo00;
    }

    @InterfaceC1993ka
    public final int[] OooO0o0() {
        return this.OooOOoo;
    }

    public int OooO0oO() {
        return this.OooOo0;
    }

    public final int OooO0oo() {
        return this.OooOo0;
    }

    public final E OooOO0(int i) {
        int iOooO0oo = OooO0oo();
        E e = (E) OooO0OO()[i];
        if (iOooO0oo <= 1) {
            clear();
        } else {
            int i2 = iOooO0oo - 1;
            if (OooO0o0().length <= 8 || OooO0oo() >= OooO0o0().length / 3) {
                if (i < i2) {
                    int i3 = i + 1;
                    C2602o0O000o0.o0OO00O(OooO0o0(), OooO0o0(), i, i3, iOooO0oo);
                    C2602o0O000o0.o0O0O00(OooO0OO(), OooO0OO(), i, i3, iOooO0oo);
                }
                OooO0OO()[i2] = null;
            } else {
                int iOooO0oo2 = OooO0oo() > 8 ? OooO0oo() + (OooO0oo() >> 1) : 8;
                int[] iArrOooO0o0 = OooO0o0();
                Object[] objArrOooO0OO = OooO0OO();
                o0O00000.OooO0Oo(this, iOooO0oo2);
                if (i > 0) {
                    C2602o0O000o0.o00000O(iArrOooO0o0, OooO0o0(), 0, 0, i, 6, null);
                    C2602o0O000o0.o00000Oo(objArrOooO0OO, OooO0OO(), 0, 0, i, 6, null);
                }
                if (i < i2) {
                    int i4 = i + 1;
                    C2602o0O000o0.o0OO00O(iArrOooO0o0, OooO0o0(), i, i4, iOooO0oo);
                    C2602o0O000o0.o0O0O00(objArrOooO0OO, OooO0OO(), i, i4, iOooO0oo);
                }
            }
            if (iOooO0oo != OooO0oo()) {
                throw new ConcurrentModificationException();
            }
            OooOOO0(i2);
        }
        return e;
    }

    public final void OooOO0O(@InterfaceC1993ka Object[] objArr) {
        C4897ooooo0.OooOOOo(objArr, "<set-?>");
        this.OooOo00 = objArr;
    }

    public final void OooOO0o(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<set-?>");
        this.OooOOoo = iArr;
    }

    public final E OooOOO(int i) {
        return (E) OooO0OO()[i];
    }

    public final void OooOOO0(int i) {
        this.OooOo0 = i;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e) {
        int i;
        int iOooOOO;
        int iOooO0oo = OooO0oo();
        if (e == null) {
            iOooOOO = o0O00000.OooOOOo(this);
            i = 0;
        } else {
            int iHashCode = e.hashCode();
            i = iHashCode;
            iOooOOO = o0O00000.OooOOO(this, e, iHashCode);
        }
        if (iOooOOO >= 0) {
            return false;
        }
        int i2 = ~iOooOOO;
        if (iOooO0oo >= OooO0o0().length) {
            int i3 = 8;
            if (iOooO0oo >= 8) {
                i3 = (iOooO0oo >> 1) + iOooO0oo;
            } else if (iOooO0oo < 4) {
                i3 = 4;
            }
            int[] iArrOooO0o0 = OooO0o0();
            Object[] objArrOooO0OO = OooO0OO();
            o0O00000.OooO0Oo(this, i3);
            if (iOooO0oo != OooO0oo()) {
                throw new ConcurrentModificationException();
            }
            if (!(OooO0o0().length == 0)) {
                C2602o0O000o0.o00000O(iArrOooO0o0, OooO0o0(), 0, 0, iArrOooO0o0.length, 6, null);
                C2602o0O000o0.o00000Oo(objArrOooO0OO, OooO0OO(), 0, 0, objArrOooO0OO.length, 6, null);
            }
        }
        if (i2 < iOooO0oo) {
            int i4 = i2 + 1;
            C2602o0O000o0.o0OO00O(OooO0o0(), OooO0o0(), i4, i2, iOooO0oo);
            C2602o0O000o0.o0O0O00(OooO0OO(), OooO0OO(), i4, i2, iOooO0oo);
        }
        if (iOooO0oo != OooO0oo() || i2 >= OooO0o0().length) {
            throw new ConcurrentModificationException();
        }
        OooO0o0()[i2] = i;
        OooO0OO()[i2] = e;
        OooOOO0(OooO0oo() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(@InterfaceC1993ka Collection<? extends E> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        OooO0O0(OooO0oo() + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (OooO0oo() != 0) {
            OooOO0o(C4554ooOOOOoO.OooO00o);
            OooOO0O(C4554ooOOOOoO.OooO0OO);
            OooOOO0(0);
        }
        if (OooO0oo() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(@InterfaceC1993ka Collection<? extends Object> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        Iterator<? extends Object> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Set) && size() == ((Set) obj).size()) {
            try {
                int iOooO0oo = OooO0oo();
                for (int i = 0; i < iOooO0oo; i++) {
                    if (((Set) obj).contains(OooOOO(i))) {
                    }
                }
                return true;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArrOooO0o0 = OooO0o0();
        int iOooO0oo = OooO0oo();
        int i = 0;
        for (int i2 = 0; i2 < iOooO0oo; i2++) {
            i += iArrOooO0o0[i2];
        }
        return i;
    }

    public final int indexOf(@InterfaceC0687Ja Object obj) {
        return obj == null ? o0O00000.OooOOOo(this) : o0O00000.OooOOO(this, obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return OooO0oo() <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    @InterfaceC1993ka
    public Iterator<E> iterator() {
        return new OooO00o();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        OooOO0(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(@InterfaceC1993ka Collection<? extends Object> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        Iterator<? extends Object> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(@InterfaceC1993ka Collection<? extends Object> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        boolean z = false;
        for (int iOooO0oo = OooO0oo() - 1; -1 < iOooO0oo; iOooO0oo--) {
            if (!C3124o0ooooo0.o000o00o(collection, OooO0OO()[iOooO0oo])) {
                OooOO0(iOooO0oo);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return OooO0oO();
    }

    @Override // java.util.Collection, java.util.Set
    @InterfaceC1993ka
    public final Object[] toArray() {
        return C2602o0O000o0.o0000oo0(this.OooOo00, 0, this.OooOo0);
    }

    @InterfaceC1993ka
    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(OooO0oo() * 14);
        sb.append('{');
        int iOooO0oo = OooO0oo();
        for (int i = 0; i < iOooO0oo; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            E eOooOOO = OooOOO(i);
            if (eOooOOO != this) {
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

    @InterfaceC4823oooOooOo
    public C2578o00ooooo(int i) {
        this.OooOOoo = C4554ooOOOOoO.OooO00o;
        this.OooOo00 = C4554ooOOOOoO.OooO0OO;
        if (i > 0) {
            o0O00000.OooO0Oo(this, i);
        }
    }

    @Override // java.util.Collection, java.util.Set
    @InterfaceC1993ka
    public final <T> T[] toArray(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "array");
        T[] tArr2 = (T[]) C2226o0.OooO00o(tArr, this.OooOo0);
        C2602o0O000o0.o0O0O00(this.OooOo00, tArr2, 0, 0, this.OooOo0);
        C4897ooooo0.OooOOOO(tArr2, "result");
        return tArr2;
    }

    public /* synthetic */ C2578o00ooooo(int i, int i2, C3469oOO000oo c3469oOO000oo) {
        this((i2 & 1) != 0 ? 0 : i);
    }

    public C2578o00ooooo(@InterfaceC0687Ja C2578o00ooooo<? extends E> c2578o00ooooo) {
        this(0);
        if (c2578o00ooooo != null) {
            OooO00o(c2578o00ooooo);
        }
    }

    public C2578o00ooooo(@InterfaceC0687Ja Collection<? extends E> collection) {
        this(0);
        if (collection != null) {
            addAll(collection);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2578o00ooooo(@InterfaceC0687Ja E[] eArr) {
        this(0);
        if (eArr != null) {
            Iterator itOooO00o = C2564o00ooOoo.OooO00o(eArr);
            while (itOooO00o.hasNext()) {
                add(itOooO00o.next());
            }
        }
    }
}
