package com.ninja.engine;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class o0O0000O extends AbstractC0483Br {

    @InterfaceC1993ka
    public final short[] OooOOoo;
    public int OooOo00;

    public o0O0000O(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "array");
        this.OooOOoo = sArr;
    }

    @Override // com.ninja.engine.AbstractC0483Br
    public short OooO0O0() {
        try {
            short[] sArr = this.OooOOoo;
            int i = this.OooOo00;
            this.OooOo00 = i + 1;
            return sArr[i];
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
