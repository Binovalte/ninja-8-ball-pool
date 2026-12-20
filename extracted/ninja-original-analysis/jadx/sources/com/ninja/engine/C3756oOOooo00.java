package com.ninja.engine;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.ninja.engine.oOOooo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3756oOOooo00 implements List, Serializable, RandomAccess, InterfaceC4855oooo0o0o {

    @InterfaceC1993ka
    public static final C3756oOOooo00 OooOOoo = new C3756oOOooo00();
    public static final long OooOo00 = -7390468764508069838L;

    public int OooO(@InterfaceC1993ka Void r2) {
        C4897ooooo0.OooOOOo(r2, "element");
        return -1;
    }

    public void OooO00o(int i, Void r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean OooO0O0(Void r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean OooO0OO(@InterfaceC1993ka Void r2) {
        C4897ooooo0.OooOOOo(r2, "element");
        return false;
    }

    @Override // java.util.List
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
    public Void get(int i) {
        throw new IndexOutOfBoundsException("Empty list doesn't contain element at index " + i + '.');
    }

    public int OooO0oO() {
        return 0;
    }

    public int OooO0oo(@InterfaceC1993ka Void r2) {
        C4897ooooo0.OooOOOo(r2, "element");
        return -1;
    }

    public final Object OooOO0() {
        return OooOOoo;
    }

    public Void OooOO0O(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public Void OooOO0o(int i, Void r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Void) {
            return OooO0OO((Void) obj);
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(@InterfaceC1993ka Collection collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        return collection.isEmpty();
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(@InterfaceC0687Ja Object obj) {
        return (obj instanceof List) && ((List) obj).isEmpty();
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return 1;
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Void) {
            return OooO0oo((Void) obj);
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return true;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    @InterfaceC1993ka
    public Iterator iterator() {
        return C3753oOOooOoo.OooOOoo;
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Void) {
            return OooO((Void) obj);
        }
        return -1;
    }

    @Override // java.util.List
    @InterfaceC1993ka
    public ListIterator listIterator() {
        return C3753oOOooOoo.OooOOoo;
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Object remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return OooO0oO();
    }

    @Override // java.util.List
    @InterfaceC1993ka
    public List subList(int i, int i2) {
        if (i == 0 && i2 == 0) {
            return this;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return C3107o0oooO0O.OooO00o(this);
    }

    @InterfaceC1993ka
    public String toString() {
        return "[]";
    }

    @Override // java.util.List, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    @InterfaceC1993ka
    public ListIterator listIterator(int i) {
        if (i == 0) {
            return C3753oOOooOoo.OooOOoo;
        }
        throw new IndexOutOfBoundsException("Index: " + i);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "array");
        return (T[]) C3107o0oooO0O.OooO0O0(this, tArr);
    }
}
