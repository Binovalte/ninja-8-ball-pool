package com.ninja.engine;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.o00ooO0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2556o00ooO0O extends AbstractC2843o0OoOooO {

    @InterfaceC1993ka
    public final byte[] OooOOoo;
    public int OooOo00;

    public C2556o00ooO0O(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "array");
        this.OooOOoo = bArr;
    }

    @Override // com.ninja.engine.AbstractC2843o0OoOooO
    public byte OooO0O0() {
        try {
            byte[] bArr = this.OooOOoo;
            int i = this.OooOo00;
            this.OooOo00 = i + 1;
            return bArr[i];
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
