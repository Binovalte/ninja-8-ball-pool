package com.ninja.engine;

import androidx.lifecycle.C0269OooOOo;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.o00oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nCollections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Collections.kt\nkotlin/collections/ArrayAsCollection\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,522:1\n1726#2,3:523\n*S KotlinDebug\n*F\n+ 1 Collections.kt\nkotlin/collections/ArrayAsCollection\n*L\n62#1:523,3\n*E\n"})
public final class C2542o00oo<T> implements Collection<T>, InterfaceC4855oooo0o0o {

    @InterfaceC1993ka
    public final T[] OooOOoo;
    public final boolean OooOo00;

    public C2542o00oo(@InterfaceC1993ka T[] tArr, boolean z) {
        C4897ooooo0.OooOOOo(tArr, C0269OooOOo.OooO0oO);
        this.OooOOoo = tArr;
        this.OooOo00 = z;
    }

    public int OooO00o() {
        return this.OooOOoo.length;
    }

    @InterfaceC1993ka
    public final T[] OooO0O0() {
        return this.OooOOoo;
    }

    public final boolean OooO0OO() {
        return this.OooOo00;
    }

    @Override // java.util.Collection
    public boolean add(T t) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends T> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return C2585o0O000o.o0OO0OoO(this.OooOOoo, obj);
    }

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
        return this.OooOOoo.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    @InterfaceC1993ka
    public Iterator<T> iterator() {
        return C2564o00ooOoo.OooO00o(this.OooOOoo);
    }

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
    public final Object[] toArray() {
        return C3112o0oooOo.OooO0oo(this.OooOOoo, this.OooOo00);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "array");
        return (T[]) C3107o0oooO0O.OooO0O0(this, tArr);
    }
}
