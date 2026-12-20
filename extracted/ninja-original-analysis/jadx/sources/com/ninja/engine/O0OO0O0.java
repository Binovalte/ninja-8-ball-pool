package com.ninja.engine;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/ListBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,487:1\n1#2:488\n*E\n"})
public final class O0OO0O0<E> extends AbstractC0898Oooo00o<E> implements List<E>, RandomAccess, Serializable, InterfaceC4858oooo0oOO {

    @InterfaceC1993ka
    public static final O0OO0O0 OooOoO;

    @InterfaceC1993ka
    public static final OooO00o OooOoO0 = new OooO00o(null);

    @InterfaceC1993ka
    public E[] OooOOoo;

    @InterfaceC0687Ja
    public final O0OO0O0<E> OooOo;
    public int OooOo0;
    public int OooOo00;
    public boolean OooOo0O;

    @InterfaceC0687Ja
    public final O0OO0O0<E> OooOo0o;

    public static final class OooO00o {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    @InterfaceC1585eu({"SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/ListBuilder$Itr\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,487:1\n1#2:488\n*E\n"})
    public static final class OooO0O0<E> implements ListIterator<E>, InterfaceC4859oooo0oOo {

        @InterfaceC1993ka
        public final O0OO0O0<E> OooOOoo;
        public int OooOo0;
        public int OooOo00;
        public int OooOo0O;

        public OooO0O0(@InterfaceC1993ka O0OO0O0<E> o0oo0o0, int i) {
            C4897ooooo0.OooOOOo(o0oo0o0, "list");
            this.OooOOoo = o0oo0o0;
            this.OooOo00 = i;
            this.OooOo0 = -1;
            this.OooOo0O = ((AbstractList) o0oo0o0).modCount;
        }

        private final void OooO00o() {
            if (((AbstractList) this.OooOOoo).modCount != this.OooOo0O) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public void add(E e) {
            OooO00o();
            O0OO0O0<E> o0oo0o0 = this.OooOOoo;
            int i = this.OooOo00;
            this.OooOo00 = i + 1;
            o0oo0o0.add(i, e);
            this.OooOo0 = -1;
            this.OooOo0O = ((AbstractList) this.OooOOoo).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.OooOo00 < this.OooOOoo.OooOo0;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.OooOo00 > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public E next() {
            OooO00o();
            if (this.OooOo00 >= this.OooOOoo.OooOo0) {
                throw new NoSuchElementException();
            }
            int i = this.OooOo00;
            this.OooOo00 = i + 1;
            this.OooOo0 = i;
            return (E) this.OooOOoo.OooOOoo[this.OooOOoo.OooOo00 + this.OooOo0];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.OooOo00;
        }

        @Override // java.util.ListIterator
        public E previous() {
            OooO00o();
            int i = this.OooOo00;
            if (i <= 0) {
                throw new NoSuchElementException();
            }
            int i2 = i - 1;
            this.OooOo00 = i2;
            this.OooOo0 = i2;
            return (E) this.OooOOoo.OooOOoo[this.OooOOoo.OooOo00 + this.OooOo0];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.OooOo00 - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            OooO00o();
            int i = this.OooOo0;
            if (i == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
            }
            this.OooOOoo.remove(i);
            this.OooOo00 = this.OooOo0;
            this.OooOo0 = -1;
            this.OooOo0O = ((AbstractList) this.OooOOoo).modCount;
        }

        @Override // java.util.ListIterator
        public void set(E e) {
            OooO00o();
            int i = this.OooOo0;
            if (i == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
            }
            this.OooOOoo.set(i, e);
        }
    }

    static {
        O0OO0O0 o0oo0o0 = new O0OO0O0(0);
        o0oo0o0.OooOo0O = true;
        OooOoO = o0oo0o0;
    }

    public O0OO0O0() {
        this(10);
    }

    private final Object OooOo0o() throws NotSerializableException {
        if (OooOOo()) {
            return new C2074lq(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    public final void OooO(int i, Collection<? extends E> collection, int i2) {
        OooOOoo();
        O0OO0O0<E> o0oo0o0 = this.OooOo0o;
        if (o0oo0o0 != null) {
            o0oo0o0.OooO(i, collection, i2);
            this.OooOOoo = this.OooOo0o.OooOOoo;
            this.OooOo0 += i2;
        } else {
            OooOOo0(i, i2);
            Iterator<? extends E> it = collection.iterator();
            for (int i3 = 0; i3 < i2; i3++) {
                this.OooOOoo[i + i3] = it.next();
            }
        }
    }

    @Override // com.ninja.engine.AbstractC0898Oooo00o
    public int OooO00o() {
        OooOO0o();
        return this.OooOo0;
    }

    @Override // com.ninja.engine.AbstractC0898Oooo00o
    public E OooO0O0(int i) {
        OooOOO0();
        OooOO0o();
        AbstractC0888OooOoo.OooOOoo.OooO0O0(i, this.OooOo0);
        return OooOo00(this.OooOo00 + i);
    }

    public final void OooOO0(int i, E e) {
        OooOOoo();
        O0OO0O0<E> o0oo0o0 = this.OooOo0o;
        if (o0oo0o0 == null) {
            OooOOo0(i, 1);
            this.OooOOoo[i] = e;
        } else {
            o0oo0o0.OooOO0(i, e);
            this.OooOOoo = this.OooOo0o.OooOOoo;
            this.OooOo0++;
        }
    }

    @InterfaceC1993ka
    public final List<E> OooOO0O() {
        if (this.OooOo0o != null) {
            throw new IllegalStateException();
        }
        OooOOO0();
        this.OooOo0O = true;
        return this.OooOo0 > 0 ? this : OooOoO;
    }

    public final void OooOO0o() {
        O0OO0O0<E> o0oo0o0 = this.OooOo;
        if (o0oo0o0 != null && ((AbstractList) o0oo0o0).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean OooOOO(List<?> list) {
        return o0OO0O00.OooO0oo(this.OooOOoo, this.OooOo00, this.OooOo0, list);
    }

    public final void OooOOO0() {
        if (OooOOo()) {
            throw new UnsupportedOperationException();
        }
    }

    public final void OooOOOO(int i) {
        if (i < 0) {
            throw new OutOfMemoryError();
        }
        E[] eArr = this.OooOOoo;
        if (i > eArr.length) {
            this.OooOOoo = (E[]) o0OO0O00.OooO0o0(this.OooOOoo, AbstractC0888OooOoo.OooOOoo.OooO0o0(eArr.length, i));
        }
    }

    public final void OooOOOo(int i) {
        OooOOOO(this.OooOo0 + i);
    }

    public final boolean OooOOo() {
        O0OO0O0<E> o0oo0o0;
        return this.OooOo0O || ((o0oo0o0 = this.OooOo) != null && o0oo0o0.OooOo0O);
    }

    public final void OooOOo0(int i, int i2) {
        OooOOOo(i2);
        E[] eArr = this.OooOOoo;
        C2602o0O000o0.o0O0O00(eArr, eArr, i + i2, i, this.OooOo00 + this.OooOo0);
        this.OooOo0 += i2;
    }

    public final void OooOOoo() {
        ((AbstractList) this).modCount++;
    }

    public final void OooOo0(int i, int i2) {
        if (i2 > 0) {
            OooOOoo();
        }
        O0OO0O0<E> o0oo0o0 = this.OooOo0o;
        if (o0oo0o0 != null) {
            o0oo0o0.OooOo0(i, i2);
        } else {
            E[] eArr = this.OooOOoo;
            C2602o0O000o0.o0O0O00(eArr, eArr, i, i + i2, this.OooOo0);
            E[] eArr2 = this.OooOOoo;
            int i3 = this.OooOo0;
            o0OO0O00.OooO0oO(eArr2, i3 - i2, i3);
        }
        this.OooOo0 -= i2;
    }

    public final E OooOo00(int i) {
        OooOOoo();
        O0OO0O0<E> o0oo0o0 = this.OooOo0o;
        if (o0oo0o0 != null) {
            E eOooOo00 = o0oo0o0.OooOo00(i);
            this.OooOo0--;
            return eOooOo00;
        }
        E[] eArr = this.OooOOoo;
        E e = eArr[i];
        C2602o0O000o0.o0O0O00(eArr, eArr, i, i + 1, this.OooOo00 + this.OooOo0);
        o0OO0O00.OooO0o(this.OooOOoo, (this.OooOo00 + this.OooOo0) - 1);
        this.OooOo0--;
        return e;
    }

    public final int OooOo0O(int i, int i2, Collection<? extends E> collection, boolean z) {
        int iOooOo0O;
        O0OO0O0<E> o0oo0o0 = this.OooOo0o;
        if (o0oo0o0 != null) {
            iOooOo0O = o0oo0o0.OooOo0O(i, i2, collection, z);
        } else {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i2) {
                int i5 = i + i3;
                if (collection.contains(this.OooOOoo[i5]) == z) {
                    E[] eArr = this.OooOOoo;
                    i3++;
                    eArr[i4 + i] = eArr[i5];
                    i4++;
                } else {
                    i3++;
                }
            }
            int i6 = i2 - i4;
            E[] eArr2 = this.OooOOoo;
            C2602o0O000o0.o0O0O00(eArr2, eArr2, i + i4, i2 + i, this.OooOo0);
            E[] eArr3 = this.OooOOoo;
            int i7 = this.OooOo0;
            o0OO0O00.OooO0oO(eArr3, i7 - i6, i7);
            iOooOo0O = i6;
        }
        if (iOooOo0O > 0) {
            OooOOoo();
        }
        this.OooOo0 -= iOooOo0O;
        return iOooOo0O;
    }

    @Override // com.ninja.engine.AbstractC0898Oooo00o, java.util.AbstractList, java.util.List
    public void add(int i, E e) {
        OooOOO0();
        OooOO0o();
        AbstractC0888OooOoo.OooOOoo.OooO0OO(i, this.OooOo0);
        OooOO0(this.OooOo00 + i, e);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, @InterfaceC1993ka Collection<? extends E> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        OooOOO0();
        OooOO0o();
        AbstractC0888OooOoo.OooOOoo.OooO0OO(i, this.OooOo0);
        int size = collection.size();
        OooO(this.OooOo00 + i, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        OooOOO0();
        OooOO0o();
        OooOo0(this.OooOo00, this.OooOo0);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(@InterfaceC0687Ja Object obj) {
        OooOO0o();
        return obj == this || ((obj instanceof List) && OooOOO((List) obj));
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        OooOO0o();
        AbstractC0888OooOoo.OooOOoo.OooO0O0(i, this.OooOo0);
        return this.OooOOoo[this.OooOo00 + i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        OooOO0o();
        return o0OO0O00.OooO(this.OooOOoo, this.OooOo00, this.OooOo0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        OooOO0o();
        for (int i = 0; i < this.OooOo0; i++) {
            if (C4897ooooo0.OooO0oO(this.OooOOoo[this.OooOo00 + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        OooOO0o();
        return this.OooOo0 == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @InterfaceC1993ka
    public Iterator<E> iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        OooOO0o();
        for (int i = this.OooOo0 - 1; i >= 0; i--) {
            if (C4897ooooo0.OooO0oO(this.OooOOoo[this.OooOo00 + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    @InterfaceC1993ka
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        OooOOO0();
        OooOO0o();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            remove(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(@InterfaceC1993ka Collection<? extends Object> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        OooOOO0();
        OooOO0o();
        return OooOo0O(this.OooOo00, this.OooOo0, collection, false) > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(@InterfaceC1993ka Collection<? extends Object> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        OooOOO0();
        OooOO0o();
        return OooOo0O(this.OooOo00, this.OooOo0, collection, true) > 0;
    }

    @Override // com.ninja.engine.AbstractC0898Oooo00o, java.util.AbstractList, java.util.List
    public E set(int i, E e) {
        OooOOO0();
        OooOO0o();
        AbstractC0888OooOoo.OooOOoo.OooO0O0(i, this.OooOo0);
        E[] eArr = this.OooOOoo;
        int i2 = this.OooOo00;
        E e2 = eArr[i2 + i];
        eArr[i2 + i] = e;
        return e2;
    }

    @Override // java.util.AbstractList, java.util.List
    @InterfaceC1993ka
    public List<E> subList(int i, int i2) {
        AbstractC0888OooOoo.OooOOoo.OooO0Oo(i, i2, this.OooOo0);
        E[] eArr = this.OooOOoo;
        int i3 = this.OooOo00 + i;
        int i4 = i2 - i;
        boolean z = this.OooOo0O;
        O0OO0O0<E> o0oo0o0 = this.OooOo;
        return new O0OO0O0(eArr, i3, i4, z, this, o0oo0o0 == null ? this : o0oo0o0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @InterfaceC1993ka
    public Object[] toArray() {
        OooOO0o();
        E[] eArr = this.OooOOoo;
        int i = this.OooOo00;
        return C2602o0O000o0.o0000oo0(eArr, i, this.OooOo0 + i);
    }

    @Override // java.util.AbstractCollection
    @InterfaceC1993ka
    public String toString() {
        OooOO0o();
        return o0OO0O00.OooOO0(this.OooOOoo, this.OooOo00, this.OooOo0, this);
    }

    public O0OO0O0(int i) {
        this(o0OO0O00.OooO0Oo(i), 0, 0, false, null, null);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e) {
        OooOOO0();
        OooOO0o();
        OooOO0(this.OooOo00 + this.OooOo0, e);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(@InterfaceC1993ka Collection<? extends E> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        OooOOO0();
        OooOO0o();
        int size = collection.size();
        OooO(this.OooOo00 + this.OooOo0, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    @InterfaceC1993ka
    public ListIterator<E> listIterator(int i) {
        OooOO0o();
        AbstractC0888OooOoo.OooOOoo.OooO0OO(i, this.OooOo0);
        return new OooO0O0(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @InterfaceC1993ka
    public <T> T[] toArray(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "destination");
        OooOO0o();
        int length = tArr.length;
        int i = this.OooOo0;
        if (length >= i) {
            E[] eArr = this.OooOOoo;
            int i2 = this.OooOo00;
            C2602o0O000o0.o0O0O00(eArr, tArr, 0, i2, i + i2);
            return (T[]) C3112o0oooOo.OooOOO(this.OooOo0, tArr);
        }
        E[] eArr2 = this.OooOOoo;
        int i3 = this.OooOo00;
        T[] tArr2 = (T[]) Arrays.copyOfRange(eArr2, i3, i + i3, tArr.getClass());
        C4897ooooo0.OooOOOO(tArr2, "copyOfRange(...)");
        return tArr2;
    }

    public O0OO0O0(E[] eArr, int i, int i2, boolean z, O0OO0O0<E> o0oo0o0, O0OO0O0<E> o0oo0o1) {
        this.OooOOoo = eArr;
        this.OooOo00 = i;
        this.OooOo0 = i2;
        this.OooOo0O = z;
        this.OooOo0o = o0oo0o0;
        this.OooOo = o0oo0o1;
        if (o0oo0o0 != null) {
            ((AbstractList) this).modCount = ((AbstractList) o0oo0o0).modCount;
        }
    }
}
