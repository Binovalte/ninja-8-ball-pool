package com.ninja.engine;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.ooOOO00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4535ooOOO00o extends oOOO0O00 {
    public final long OooOOoo;
    public boolean OooOo0;
    public final long OooOo00;
    public long OooOo0O;

    public C4535ooOOO00o(long j, long j2, long j3) {
        this.OooOOoo = j3;
        this.OooOo00 = j2;
        boolean z = false;
        if (j3 <= 0 ? j >= j2 : j <= j2) {
            z = true;
        }
        this.OooOo0 = z;
        this.OooOo0O = z ? j : j2;
    }

    @Override // com.ninja.engine.oOOO0O00
    public long OooO0O0() {
        long j = this.OooOo0O;
        if (j != this.OooOo00) {
            this.OooOo0O = this.OooOOoo + j;
        } else {
            if (!this.OooOo0) {
                throw new NoSuchElementException();
            }
            this.OooOo0 = false;
        }
        return j;
    }

    public final long OooO0OO() {
        return this.OooOOoo;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.OooOo0;
    }
}
