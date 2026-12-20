package com.ninja.engine;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.o00ooOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2558o00ooOO extends AbstractC3584oOOO0oo0 {

    @InterfaceC1993ka
    public final double[] OooOOoo;
    public int OooOo00;

    public C2558o00ooOO(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "array");
        this.OooOOoo = dArr;
    }

    @Override // com.ninja.engine.AbstractC3584oOOO0oo0
    public double OooO0O0() {
        try {
            double[] dArr = this.OooOOoo;
            int i = this.OooOo00;
            this.OooOo00 = i + 1;
            return dArr[i];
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
