package com.ninja.engine;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.qq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5045qq<E> extends AbstractC0899Oooo0O0<E> implements Set<E>, Serializable, InterfaceC4885ooooOOoO {

    @InterfaceC1993ka
    public final A0<E, ?> OooOOoo;

    @InterfaceC1993ka
    public static final OooO00o OooOo00 = new OooO00o(null);

    @InterfaceC1993ka
    public static final C5045qq OooOo0 = new C5045qq(A0.Oooo000.OooO0o0());

    /* JADX INFO: renamed from: com.ninja.engine.qq$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public C5045qq() {
        this(new A0());
    }

    private final Object OooO0OO() throws NotSerializableException {
        if (this.OooOOoo.OooOooo()) {
            return new C2074lq(this, 1);
        }
        throw new NotSerializableException("The set cannot be serialized while it is being built.");
    }

    @Override // com.ninja.engine.AbstractC0899Oooo0O0
    public int OooO00o() {
        return this.OooOOoo.size();
    }

    @InterfaceC1993ka
    public final Set<E> OooO0O0() {
        this.OooOOoo.OooOOO0();
        return size() > 0 ? this : OooOo0;
    }

    @Override // com.ninja.engine.AbstractC0899Oooo0O0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e) {
        return this.OooOOoo.OooOO0O(e) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(@InterfaceC1993ka Collection<? extends E> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        this.OooOOoo.OooOOO();
        return super.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.OooOOoo.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.OooOOoo.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.OooOOoo.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @InterfaceC1993ka
    public Iterator<E> iterator() {
        return this.OooOOoo.Oooo000();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        return this.OooOOoo.Oooo0oO(obj) >= 0;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(@InterfaceC1993ka Collection<? extends Object> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        this.OooOOoo.OooOOO();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(@InterfaceC1993ka Collection<? extends Object> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        this.OooOOoo.OooOOO();
        return super.retainAll(collection);
    }

    public C5045qq(int i) {
        this(new A0(i));
    }

    public C5045qq(@InterfaceC1993ka A0<E, ?> a0) {
        C4897ooooo0.OooOOOo(a0, "backing");
        this.OooOOoo = a0;
    }
}
