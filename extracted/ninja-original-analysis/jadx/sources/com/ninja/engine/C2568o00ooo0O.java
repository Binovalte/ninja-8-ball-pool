package com.ninja.engine;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.o00ooo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2568o00ooo0O extends oOOO0O00 {

    @InterfaceC1993ka
    public final long[] OooOOoo;
    public int OooOo00;

    public C2568o00ooo0O(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "array");
        this.OooOOoo = jArr;
    }

    @Override // com.ninja.engine.oOOO0O00
    public long OooO0O0() {
        try {
            long[] jArr = this.OooOOoo;
            int i = this.OooOo00;
            this.OooOo00 = i + 1;
            return jArr[i];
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
