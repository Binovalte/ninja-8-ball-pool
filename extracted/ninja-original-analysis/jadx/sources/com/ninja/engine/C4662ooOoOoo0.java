package com.ninja.engine;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.ooOoOoo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4662ooOoOoo0 extends AbstractC4652ooOoOOoO {
    public final int OooOOoo;
    public boolean OooOo0;
    public final int OooOo00;
    public int OooOo0O;

    public C4662ooOoOoo0(int i, int i2, int i3) {
        this.OooOOoo = i3;
        this.OooOo00 = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.OooOo0 = z;
        this.OooOo0O = z ? i : i2;
    }

    @Override // com.ninja.engine.AbstractC4652ooOoOOoO
    public int OooO0O0() {
        int i = this.OooOo0O;
        if (i != this.OooOo00) {
            this.OooOo0O = this.OooOOoo + i;
        } else {
            if (!this.OooOo0) {
                throw new NoSuchElementException();
            }
            this.OooOo0 = false;
        }
        return i;
    }

    public final int OooO0OO() {
        return this.OooOOoo;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.OooOo0;
    }
}
