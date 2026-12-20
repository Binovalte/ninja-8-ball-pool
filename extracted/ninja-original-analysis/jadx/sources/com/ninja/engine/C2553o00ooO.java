package com.ninja.engine;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.o00ooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2553o00ooO extends AbstractC3008o0oOoOO0 {

    @InterfaceC1993ka
    public final char[] OooOOoo;
    public int OooOo00;

    public C2553o00ooO(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "array");
        this.OooOOoo = cArr;
    }

    @Override // com.ninja.engine.AbstractC3008o0oOoOO0
    public char OooO0O0() {
        try {
            char[] cArr = this.OooOOoo;
            int i = this.OooOo00;
            this.OooOo00 = i + 1;
            return cArr[i];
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
