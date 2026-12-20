package com.ninja.engine;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.o00ooO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2555o00ooO00 extends AbstractC2773o0OOooOo {

    @InterfaceC1993ka
    public final boolean[] OooOOoo;
    public int OooOo00;

    public C2555o00ooO00(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "array");
        this.OooOOoo = zArr;
    }

    @Override // com.ninja.engine.AbstractC2773o0OOooOo
    public boolean OooO0O0() {
        try {
            boolean[] zArr = this.OooOOoo;
            int i = this.OooOo00;
            this.OooOo00 = i + 1;
            return zArr[i];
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
