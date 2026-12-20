package com.ninja.engine;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.oOoooO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3995oOoooO0o<T, R, E> implements InterfaceC1367bq<E> {

    @InterfaceC1993ka
    public final InterfaceC1367bq<T> OooO00o;

    @InterfaceC1993ka
    public final InterfaceC4234oo0OO00<T, R> OooO0O0;

    @InterfaceC1993ka
    public final InterfaceC4234oo0OO00<R, Iterator<E>> OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.oOoooO0o$OooO00o */
    public static final class OooO00o implements Iterator<E>, InterfaceC4855oooo0o0o {

        @InterfaceC1993ka
        public final Iterator<T> OooOOoo;
        public final /* synthetic */ C3995oOoooO0o<T, R, E> OooOo0;

        @InterfaceC0687Ja
        public Iterator<? extends E> OooOo00;

        public OooO00o(C3995oOoooO0o<T, R, E> c3995oOoooO0o) {
            this.OooOo0 = c3995oOoooO0o;
            this.OooOOoo = c3995oOoooO0o.OooO00o.iterator();
        }

        public final boolean OooO00o() {
            Iterator<? extends E> it = this.OooOo00;
            if (it != null && !it.hasNext()) {
                this.OooOo00 = null;
            }
            while (this.OooOo00 == null) {
                if (!this.OooOOoo.hasNext()) {
                    return false;
                }
                Iterator<? extends E> it2 = (Iterator) this.OooOo0.OooO0OO.OooOoO(this.OooOo0.OooO0O0.OooOoO(this.OooOOoo.next()));
                if (it2.hasNext()) {
                    this.OooOo00 = it2;
                    break;
                }
            }
            return true;
        }

        @InterfaceC0687Ja
        public final Iterator<E> OooO0O0() {
            return this.OooOo00;
        }

        @InterfaceC1993ka
        public final Iterator<T> OooO0OO() {
            return this.OooOOoo;
        }

        public final void OooO0o0(@InterfaceC0687Ja Iterator<? extends E> it) {
            this.OooOo00 = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return OooO00o();
        }

        @Override // java.util.Iterator
        public E next() {
            if (!OooO00o()) {
                throw new NoSuchElementException();
            }
            Iterator<? extends E> it = this.OooOo00;
            C4897ooooo0.OooOOO0(it);
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3995oOoooO0o(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super R, ? extends Iterator<? extends E>> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "sequence");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transformer");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "iterator");
        this.OooO00o = interfaceC1367bq;
        this.OooO0O0 = interfaceC4234oo0OO00;
        this.OooO0OO = interfaceC4234oo0OO01;
    }

    @Override // com.ninja.engine.InterfaceC1367bq
    @InterfaceC1993ka
    public Iterator<E> iterator() {
        return new OooO00o(this);
    }
}
