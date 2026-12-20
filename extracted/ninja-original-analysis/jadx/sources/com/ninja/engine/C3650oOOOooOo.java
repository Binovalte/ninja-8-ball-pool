package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oOOOooOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/DropSequence\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,680:1\n1#2:681\n*E\n"})
public final class C3650oOOOooOo<T> implements InterfaceC1367bq<T>, InterfaceC3651oOOOooo0<T> {

    @InterfaceC1993ka
    public final InterfaceC1367bq<T> OooO00o;
    public final int OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.oOOOooOo$OooO00o */
    public static final class OooO00o implements Iterator<T>, InterfaceC4855oooo0o0o {

        @InterfaceC1993ka
        public final Iterator<T> OooOOoo;
        public int OooOo00;

        public OooO00o(C3650oOOOooOo<T> c3650oOOOooOo) {
            this.OooOOoo = c3650oOOOooOo.OooO00o.iterator();
            this.OooOo00 = c3650oOOOooOo.OooO0O0;
        }

        public final void OooO00o() {
            while (this.OooOo00 > 0 && this.OooOOoo.hasNext()) {
                this.OooOOoo.next();
                this.OooOo00--;
            }
        }

        @InterfaceC1993ka
        public final Iterator<T> OooO0O0() {
            return this.OooOOoo;
        }

        public final int OooO0OO() {
            return this.OooOo00;
        }

        public final void OooO0o0(int i) {
            this.OooOo00 = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            OooO00o();
            return this.OooOOoo.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            OooO00o();
            return this.OooOOoo.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3650oOOOooOo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, int i) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "sequence");
        this.OooO00o = interfaceC1367bq;
        this.OooO0O0 = i;
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
    }

    @Override // com.ninja.engine.InterfaceC3651oOOOooo0
    @InterfaceC1993ka
    public InterfaceC1367bq<T> OooO00o(int i) {
        int i2 = this.OooO0O0;
        int i3 = i2 + i;
        return i3 < 0 ? new Kx(this, i) : new Aw(this.OooO00o, i2, i3);
    }

    @Override // com.ninja.engine.InterfaceC3651oOOOooo0
    @InterfaceC1993ka
    public InterfaceC1367bq<T> OooO0O0(int i) {
        int i2 = this.OooO0O0 + i;
        return i2 < 0 ? new C3650oOOOooOo(this, i) : new C3650oOOOooOo(this.OooO00o, i2);
    }

    @Override // com.ninja.engine.InterfaceC1367bq
    @InterfaceC1993ka
    public Iterator<T> iterator() {
        return new OooO00o(this);
    }
}
