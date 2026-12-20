package com.ninja.engine;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.o00ooOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2562o00ooOo0 extends AbstractC4652ooOoOOoO {

    @InterfaceC1993ka
    public final int[] OooOOoo;
    public int OooOo00;

    public C2562o00ooOo0(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "array");
        this.OooOOoo = iArr;
    }

    @Override // com.ninja.engine.AbstractC4652ooOoOOoO
    public int OooO0O0() {
        try {
            int[] iArr = this.OooOOoo;
            int i = this.OooOo00;
            this.OooOo00 = i + 1;
            return iArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.OooOo00--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.OooOo00 < this.OooOOoo.length;
    }
}
