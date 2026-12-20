package com.ninja.engine;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.OooOo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nAbstractCollection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractCollection.kt\nkotlin/collections/AbstractCollection\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,50:1\n1747#2,3:51\n1726#2,3:54\n*S KotlinDebug\n*F\n+ 1 AbstractCollection.kt\nkotlin/collections/AbstractCollection\n*L\n19#1:51,3\n22#1:54,3\n*E\n"})
@InterfaceC5048qt(version = "1.1")
public abstract class AbstractC0883OooOo0O<E> implements Collection<E>, InterfaceC4855oooo0o0o {

    /* JADX INFO: renamed from: com.ninja.engine.OooOo0O$OooO00o */
    public static final class OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<E, CharSequence> {
        public final /* synthetic */ AbstractC0883OooOo0O<E> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(AbstractC0883OooOo0O<? extends E> abstractC0883OooOo0O) {
            super(1);
            this.OooOo00 = abstractC0883OooOo0O;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final CharSequence OooOoO(E e) {
            return e == this.OooOo00 ? "(this Collection)" : String.valueOf(e);
        }
    }

    public abstract int OooO00o();

    @Override // java.util.Collection
    public boolean add(E e) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(E e) {
        if (isEmpty()) {
            return false;
        }
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            if (C4897ooooo0.OooO0oO(it.next(), e)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Collection
    public boolean containsAll(@InterfaceC1993ka Collection<? extends Object> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        Collection<? extends Object> collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    @InterfaceC1993ka
    public abstract Iterator<E> iterator();

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return OooO00o();
    }

    @Override // java.util.Collection
    @InterfaceC1993ka
    public Object[] toArray() {
        return C3107o0oooO0O.OooO00o(this);
    }

    @InterfaceC1993ka
    public String toString() {
        return C3124o0ooooo0.o00OO00o(this, ", ", "[", "]", 0, null, new OooO00o(this), 24, null);
    }

    @Override // java.util.Collection
    @InterfaceC1993ka
    public <T> T[] toArray(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "array");
        return (T[]) C3107o0oooO0O.OooO0O0(this, tArr);
    }
}
