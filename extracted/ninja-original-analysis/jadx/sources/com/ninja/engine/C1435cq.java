package com.ninja.engine;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.cq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1435cq<T> extends AbstractC1505dq<T> implements Iterator<T>, InterfaceC3787oOo00OOO<C1736hE>, InterfaceC4855oooo0o0o {
    public int OooOOoo;

    @InterfaceC0687Ja
    public Iterator<? extends T> OooOo0;

    @InterfaceC0687Ja
    public T OooOo00;

    @InterfaceC0687Ja
    public InterfaceC3787oOo00OOO<? super C1736hE> OooOo0O;

    @Override // com.ninja.engine.InterfaceC3787oOo00OOO
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO OooO() {
        return C3750oOOooOo.OooOOoo;
    }

    @Override // com.ninja.engine.AbstractC1505dq
    @InterfaceC0687Ja
    public Object OooO00o(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        this.OooOo00 = t;
        this.OooOOoo = 3;
        this.OooOo0O = interfaceC3787oOo00OOO;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        if (objOooOO0o == C4721oooO00O0.OooOO0o()) {
            C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
        }
        return objOooOO0o == C4721oooO00O0.OooOO0o() ? objOooOO0o : C1736hE.OooO00o;
    }

    @Override // com.ninja.engine.AbstractC1505dq
    @InterfaceC0687Ja
    public Object OooO0oo(@InterfaceC1993ka Iterator<? extends T> it, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        if (!it.hasNext()) {
            return C1736hE.OooO00o;
        }
        this.OooOo0 = it;
        this.OooOOoo = 2;
        this.OooOo0O = interfaceC3787oOo00OOO;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        if (objOooOO0o == C4721oooO00O0.OooOO0o()) {
            C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
        }
        return objOooOO0o == C4721oooO00O0.OooOO0o() ? objOooOO0o : C1736hE.OooO00o;
    }

    public final Throwable OooOO0() {
        int i = this.OooOOoo;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.OooOOoo);
    }

    @InterfaceC0687Ja
    public final InterfaceC3787oOo00OOO<C1736hE> OooOO0O() {
        return this.OooOo0O;
    }

    public final T OooOO0o() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    public final void OooOOOO(@InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        this.OooOo0O = interfaceC3787oOo00OOO;
    }

    @Override // com.ninja.engine.InterfaceC3787oOo00OOO
    public void OooOo0O(@InterfaceC1993ka Object obj) {
        C1301an.OooOOO(obj);
        this.OooOOoo = 4;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i = this.OooOOoo;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw OooOO0();
                }
                Iterator<? extends T> it = this.OooOo0;
                C4897ooooo0.OooOOO0(it);
                if (it.hasNext()) {
                    this.OooOOoo = 2;
                    return true;
                }
                this.OooOo0 = null;
            }
            this.OooOOoo = 5;
            InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO = this.OooOo0O;
            C4897ooooo0.OooOOO0(interfaceC3787oOo00OOO);
            this.OooOo0O = null;
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            interfaceC3787oOo00OOO.OooOo0O(C1241Zm.OooO0O0(C1736hE.OooO00o));
        }
    }

    @Override // java.util.Iterator
    public T next() throws Throwable {
        int i = this.OooOOoo;
        if (i == 0 || i == 1) {
            return OooOO0o();
        }
        if (i == 2) {
            this.OooOOoo = 1;
            Iterator<? extends T> it = this.OooOo0;
            C4897ooooo0.OooOOO0(it);
            return it.next();
        }
        if (i != 3) {
            throw OooOO0();
        }
        this.OooOOoo = 0;
        T t = this.OooOo00;
        this.OooOo00 = null;
        return t;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
