package com.ninja.engine;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.uD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.3")
public final class C5273uD implements Iterator<C4948pD>, InterfaceC4855oooo0o0o {
    public final int OooOOoo;
    public final int OooOo0;
    public boolean OooOo00;
    public int OooOo0O;

    public C5273uD(int i, int i2, int i3) {
        this.OooOOoo = i2;
        boolean z = false;
        int iCompare = Integer.compare(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE);
        if (i3 <= 0 ? iCompare >= 0 : iCompare <= 0) {
            z = true;
        }
        this.OooOo00 = z;
        this.OooOo0 = C4948pD.OooOO0o(i3);
        this.OooOo0O = this.OooOo00 ? i : i2;
    }

    public int OooO00o() {
        int i = this.OooOo0O;
        if (i != this.OooOOoo) {
            this.OooOo0O = C4948pD.OooOO0o(this.OooOo0 + i);
        } else {
            if (!this.OooOo00) {
                throw new NoSuchElementException();
            }
            this.OooOo00 = false;
        }
        return i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.OooOo00;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ C4948pD next() {
        return C4948pD.OooO0Oo(OooO00o());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* synthetic */ C5273uD(int i, int i2, int i3, C3469oOO000oo c3469oOO000oo) {
        this(i, i2, i3);
    }
}
