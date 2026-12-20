package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oOOOoooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3652oOOOoooO<T> implements InterfaceC1367bq<T> {

    @InterfaceC1993ka
    public final InterfaceC1367bq<T> OooO00o;

    @InterfaceC1993ka
    public final InterfaceC4234oo0OO00<T, Boolean> OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoooO$OooO00o */
    public static final class OooO00o implements Iterator<T>, InterfaceC4855oooo0o0o {

        @InterfaceC1993ka
        public final Iterator<T> OooOOoo;

        @InterfaceC0687Ja
        public T OooOo0;
        public int OooOo00 = -1;
        public final /* synthetic */ C3652oOOOoooO<T> OooOo0O;

        public OooO00o(C3652oOOOoooO<T> c3652oOOOoooO) {
            this.OooOo0O = c3652oOOOoooO;
            this.OooOOoo = c3652oOOOoooO.OooO00o.iterator();
        }

        private final void OooO00o() {
            int i;
            while (this.OooOOoo.hasNext()) {
                T next = this.OooOOoo.next();
                if (!((Boolean) this.OooOo0O.OooO0O0.OooOoO(next)).booleanValue()) {
                    this.OooOo0 = next;
                    i = 1;
                    this.OooOo00 = i;
                }
            }
            i = 0;
            this.OooOo00 = i;
        }

        public final int OooO0O0() {
            return this.OooOo00;
        }

        @InterfaceC1993ka
        public final Iterator<T> OooO0OO() {
            return this.OooOOoo;
        }

        @InterfaceC0687Ja
        public final T OooO0o0() {
            return this.OooOo0;
        }

        public final void OooO0oO(int i) {
            this.OooOo00 = i;
        }

        public final void OooO0oo(@InterfaceC0687Ja T t) {
            this.OooOo0 = t;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.OooOo00 == -1) {
                OooO00o();
            }
            return this.OooOo00 == 1 || this.OooOOoo.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.OooOo00 == -1) {
                OooO00o();
            }
            if (this.OooOo00 != 1) {
                return this.OooOOoo.next();
            }
            T t = this.OooOo0;
            this.OooOo0 = null;
            this.OooOo00 = 0;
            return t;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3652oOOOoooO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "sequence");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        this.OooO00o = interfaceC1367bq;
        this.OooO0O0 = interfaceC4234oo0OO00;
    }

    @Override // com.ninja.engine.InterfaceC1367bq
    @InterfaceC1993ka
    public Iterator<T> iterator() {
        return new OooO00o(this);
    }
}
