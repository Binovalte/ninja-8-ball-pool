package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.ooOo0o00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4620ooOo0o00<T> implements InterfaceC1367bq<C4615ooOo0Oo<? extends T>> {

    @InterfaceC1993ka
    public final InterfaceC1367bq<T> OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.ooOo0o00$OooO00o */
    public static final class OooO00o implements Iterator<C4615ooOo0Oo<? extends T>>, InterfaceC4855oooo0o0o {

        @InterfaceC1993ka
        public final Iterator<T> OooOOoo;
        public int OooOo00;

        public OooO00o(C4620ooOo0o00<T> c4620ooOo0o00) {
            this.OooOOoo = c4620ooOo0o00.OooO00o.iterator();
        }

        public final int OooO00o() {
            return this.OooOo00;
        }

        @InterfaceC1993ka
        public final Iterator<T> OooO0O0() {
            return this.OooOOoo;
        }

        @Override // java.util.Iterator
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public C4615ooOo0Oo<T> next() {
            int i = this.OooOo00;
            this.OooOo00 = i + 1;
            if (i < 0) {
                C3114o0oooOoO.OoooOoO();
            }
            return new C4615ooOo0Oo<>(i, this.OooOOoo.next());
        }

        public final void OooO0o0(int i) {
            this.OooOo00 = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOOoo.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4620ooOo0o00(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "sequence");
        this.OooO00o = interfaceC1367bq;
    }

    @Override // com.ninja.engine.InterfaceC1367bq
    @InterfaceC1993ka
    public Iterator<C4615ooOo0Oo<T>> iterator() {
        return new OooO00o(this);
    }
}
