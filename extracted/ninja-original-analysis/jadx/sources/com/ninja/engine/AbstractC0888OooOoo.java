package com.ninja.engine;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.ninja.engine.OooOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nAbstractList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractList.kt\nkotlin/collections/AbstractList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,170:1\n350#2,7:171\n378#2,7:178\n*S KotlinDebug\n*F\n+ 1 AbstractList.kt\nkotlin/collections/AbstractList\n*L\n27#1:171,7\n29#1:178,7\n*E\n"})
@InterfaceC5048qt(version = "1.1")
public abstract class AbstractC0888OooOoo<E> extends AbstractC0883OooOo0O<E> implements List<E>, InterfaceC4855oooo0o0o {

    @InterfaceC1993ka
    public static final OooO00o OooOOoo = new OooO00o(null);
    public static final int OooOo00 = 2147483639;

    /* JADX INFO: renamed from: com.ninja.engine.OooOoo$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final void OooO00o(int i, int i2, int i3) {
            if (i < 0 || i2 > i3) {
                throw new IndexOutOfBoundsException("startIndex: " + i + ", endIndex: " + i2 + ", size: " + i3);
            }
            if (i <= i2) {
                return;
            }
            throw new IllegalArgumentException("startIndex: " + i + " > endIndex: " + i2);
        }

        public final void OooO0O0(int i, int i2) {
            if (i < 0 || i >= i2) {
                throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
            }
        }

        public final void OooO0OO(int i, int i2) {
            if (i < 0 || i > i2) {
                throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
            }
        }

        public final void OooO0Oo(int i, int i2, int i3) {
            if (i < 0 || i2 > i3) {
                throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2 + ", size: " + i3);
            }
            if (i <= i2) {
                return;
            }
            throw new IllegalArgumentException("fromIndex: " + i + " > toIndex: " + i2);
        }

        public final boolean OooO0o(@InterfaceC1993ka Collection<?> collection, @InterfaceC1993ka Collection<?> collection2) {
            C4897ooooo0.OooOOOo(collection, "c");
            C4897ooooo0.OooOOOo(collection2, "other");
            if (collection.size() != collection2.size()) {
                return false;
            }
            Iterator<?> it = collection2.iterator();
            Iterator<?> it2 = collection.iterator();
            while (it2.hasNext()) {
                if (!C4897ooooo0.OooO0oO(it2.next(), it.next())) {
                    return false;
                }
            }
            return true;
        }

        public final int OooO0o0(int i, int i2) {
            int i3 = i + (i >> 1);
            if (i3 - i2 < 0) {
                i3 = i2;
            }
            if (i3 - AbstractC0888OooOoo.OooOo00 <= 0) {
                return i3;
            }
            if (i2 > 2147483639) {
                return Integer.MAX_VALUE;
            }
            return AbstractC0888OooOoo.OooOo00;
        }

        public final int OooO0oO(@InterfaceC1993ka Collection<?> collection) {
            C4897ooooo0.OooOOOo(collection, "c");
            Iterator<?> it = collection.iterator();
            int iHashCode = 1;
            while (it.hasNext()) {
                Object next = it.next();
                iHashCode = (iHashCode * 31) + (next != null ? next.hashCode() : 0);
            }
            return iHashCode;
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooOoo$OooO0O0 */
    public class OooO0O0 implements Iterator<E>, InterfaceC4855oooo0o0o {
        public int OooOOoo;

        public OooO0O0() {
        }

        public final int OooO00o() {
            return this.OooOOoo;
        }

        public final void OooO0O0(int i) {
            this.OooOOoo = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOOoo < AbstractC0888OooOoo.this.size();
        }

        @Override // java.util.Iterator
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            AbstractC0888OooOoo<E> abstractC0888OooOoo = AbstractC0888OooOoo.this;
            int i = this.OooOOoo;
            this.OooOOoo = i + 1;
            return abstractC0888OooOoo.get(i);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooOoo$OooO0OO */
    public class OooO0OO extends AbstractC0888OooOoo<E>.OooO0O0 implements ListIterator<E>, InterfaceC4855oooo0o0o {
        public OooO0OO(int i) {
            super();
            AbstractC0888OooOoo.OooOOoo.OooO0OO(i, AbstractC0888OooOoo.this.size());
            OooO0O0(i);
        }

        @Override // java.util.ListIterator
        public void add(E e) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return OooO00o() > 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return OooO00o();
        }

        @Override // java.util.ListIterator
        public E previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            AbstractC0888OooOoo<E> abstractC0888OooOoo = AbstractC0888OooOoo.this;
            OooO0O0(OooO00o() - 1);
            return abstractC0888OooOoo.get(OooO00o());
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return OooO00o() - 1;
        }

        @Override // java.util.ListIterator
        public void set(E e) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooOoo$OooO0Oo, reason: case insensitive filesystem */
    public static final class C0889OooO0Oo<E> extends AbstractC0888OooOoo<E> implements RandomAccess {

        @InterfaceC1993ka
        public final AbstractC0888OooOoo<E> OooOo0;
        public final int OooOo0O;
        public int OooOo0o;

        /* JADX WARN: Multi-variable type inference failed */
        public C0889OooO0Oo(@InterfaceC1993ka AbstractC0888OooOoo<? extends E> abstractC0888OooOoo, int i, int i2) {
            C4897ooooo0.OooOOOo(abstractC0888OooOoo, "list");
            this.OooOo0 = abstractC0888OooOoo;
            this.OooOo0O = i;
            AbstractC0888OooOoo.OooOOoo.OooO0Oo(i, i2, abstractC0888OooOoo.size());
            this.OooOo0o = i2 - i;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, com.ninja.engine.AbstractC0883OooOo0O
        public int OooO00o() {
            return this.OooOo0o;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        public E get(int i) {
            AbstractC0888OooOoo.OooOOoo.OooO0O0(i, this.OooOo0o);
            return this.OooOo0.get(this.OooOo0O + i);
        }
    }

    @Override // com.ninja.engine.AbstractC0883OooOo0O
    public abstract int OooO00o();

    @Override // java.util.List
    public void add(int i, E e) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            return OooOOoo.OooO0o(this, (Collection) obj);
        }
        return false;
    }

    @Override // java.util.List
    public abstract E get(int i);

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return OooOOoo.OooO0oO(this);
    }

    @Override // java.util.List
    public int indexOf(E e) {
        Iterator<E> it = iterator();
        int i = 0;
        while (it.hasNext()) {
            if (C4897ooooo0.OooO0oO(it.next(), e)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection, java.lang.Iterable
    @InterfaceC1993ka
    public Iterator<E> iterator() {
        return new OooO0O0();
    }

    @Override // java.util.List
    public int lastIndexOf(E e) {
        ListIterator<E> listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (C4897ooooo0.OooO0oO(listIterator.previous(), e)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    @InterfaceC1993ka
    public ListIterator<E> listIterator() {
        return new OooO0OO(0);
    }

    @Override // java.util.List
    public E remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public E set(int i, E e) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    @InterfaceC1993ka
    public List<E> subList(int i, int i2) {
        return new C0889OooO0Oo(this, i, i2);
    }

    @Override // java.util.List
    @InterfaceC1993ka
    public ListIterator<E> listIterator(int i) {
        return new OooO0OO(i);
    }
}
