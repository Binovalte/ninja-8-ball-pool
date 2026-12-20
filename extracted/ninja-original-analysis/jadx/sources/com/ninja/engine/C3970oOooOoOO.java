package com.ninja.engine;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.oOooOoOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3970oOooOoOO<T> implements InterfaceC1367bq<T> {

    @InterfaceC1993ka
    public final InterfaceC1367bq<T> OooO00o;
    public final boolean OooO0O0;

    @InterfaceC1993ka
    public final InterfaceC4234oo0OO00<T, Boolean> OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.oOooOoOO$OooO00o */
    public static final class OooO00o implements Iterator<T>, InterfaceC4855oooo0o0o {

        @InterfaceC1993ka
        public final Iterator<T> OooOOoo;

        @InterfaceC0687Ja
        public T OooOo0;
        public int OooOo00 = -1;
        public final /* synthetic */ C3970oOooOoOO<T> OooOo0O;

        public OooO00o(C3970oOooOoOO<T> c3970oOooOoOO) {
            this.OooOo0O = c3970oOooOoOO;
            this.OooOOoo = c3970oOooOoOO.OooO00o.iterator();
        }

        public final void OooO00o() {
            int i;
            while (this.OooOOoo.hasNext()) {
                T next = this.OooOOoo.next();
                if (((Boolean) this.OooOo0O.OooO0OO.OooOoO(next)).booleanValue() == this.OooOo0O.OooO0O0) {
                    this.OooOo0 = next;
                    i = 1;
                    this.OooOo00 = i;
                }
            }
            i = 0;
            this.OooOo00 = i;
        }

        @InterfaceC1993ka
        public final Iterator<T> OooO0O0() {
            return this.OooOOoo;
        }

        @InterfaceC0687Ja
        public final T OooO0OO() {
            return this.OooOo0;
        }

        public final int OooO0o0() {
            return this.OooOo00;
        }

        public final void OooO0oO(@InterfaceC0687Ja T t) {
            this.OooOo0 = t;
        }

        public final void OooO0oo(int i) {
            this.OooOo00 = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.OooOo00 == -1) {
                OooO00o();
            }
            return this.OooOo00 == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.OooOo00 == -1) {
                OooO00o();
            }
            if (this.OooOo00 == 0) {
                throw new NoSuchElementException();
            }
            T t = this.OooOo0;
            this.OooOo0 = null;
            this.OooOo00 = -1;
            return t;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3970oOooOoOO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, boolean z, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "sequence");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        this.OooO00o = interfaceC1367bq;
        this.OooO0O0 = z;
        this.OooO0OO = interfaceC4234oo0OO00;
    }

    @Override // com.ninja.engine.InterfaceC1367bq
    @InterfaceC1993ka
    public Iterator<T> iterator() {
        return new OooO00o(this);
    }

    public /* synthetic */ C3970oOooOoOO(InterfaceC1367bq interfaceC1367bq, boolean z, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, C3469oOO000oo c3469oOO000oo) {
        this(interfaceC1367bq, (i & 2) != 0 ? true : z, interfaceC4234oo0OO00);
    }
}
