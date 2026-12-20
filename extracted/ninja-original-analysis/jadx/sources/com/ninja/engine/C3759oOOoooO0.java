package com.ninja.engine;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.oOOoooO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3759oOOoooO0 implements Set, Serializable, InterfaceC4855oooo0o0o {

    @InterfaceC1993ka
    public static final C3759oOOoooO0 OooOOoo = new C3759oOOoooO0();
    public static final long OooOo00 = 3406603774387020532L;

    private final Object OooO0o0() {
        return OooOOoo;
    }

    public boolean OooO00o(Void r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean OooO0O0(@InterfaceC1993ka Void r2) {
        C4897ooooo0.OooOOOo(r2, "element");
        return false;
    }

    public int OooO0OO() {
        return 0;
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Void) {
            return OooO0O0((Void) obj);
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(@InterfaceC1993ka Collection collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        return collection.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean equals(@InterfaceC0687Ja Object obj) {
        return (obj instanceof Set) && ((Set) obj).isEmpty();
    }

    @Override // java.util.Set, java.util.Collection
    public int hashCode() {
        return 0;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return true;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    @InterfaceC1993ka
    public Iterator iterator() {
        return C3753oOOooOoo.OooOOoo;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return OooO0OO();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return C3107o0oooO0O.OooO00o(this);
    }

    @InterfaceC1993ka
    public String toString() {
        return "[]";
    }

    @Override // java.util.Set, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "array");
        return (T[]) C3107o0oooO0O.OooO0O0(this, tArr);
    }
}
