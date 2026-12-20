package com.ninja.engine;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.o0oOoOOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3009o0oOoOOO extends AbstractC3008o0oOoOO0 {
    public final int OooOOoo;
    public boolean OooOo0;
    public final int OooOo00;
    public int OooOo0O;

    public C3009o0oOoOOO(char c, char c2, int i) {
        this.OooOOoo = i;
        this.OooOo00 = c2;
        boolean z = false;
        if (i <= 0 ? C4897ooooo0.OooOo00(c, c2) >= 0 : C4897ooooo0.OooOo00(c, c2) <= 0) {
            z = true;
        }
        this.OooOo0 = z;
        this.OooOo0O = z ? c : c2;
    }

    @Override // com.ninja.engine.AbstractC3008o0oOoOO0
    public char OooO0O0() {
        int i = this.OooOo0O;
        if (i != this.OooOo00) {
            this.OooOo0O = this.OooOOoo + i;
        } else {
            if (!this.OooOo0) {
                throw new NoSuchElementException();
            }
            this.OooOo0 = false;
        }
        return (char) i;
    }

    public final int OooO0OO() {
        return this.OooOOoo;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.OooOo0;
    }
}
