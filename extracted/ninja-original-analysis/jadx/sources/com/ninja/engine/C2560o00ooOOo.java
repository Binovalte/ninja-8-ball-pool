package com.ninja.engine;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.o00ooOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2560o00ooOOo extends AbstractC4042oo0000O {

    @InterfaceC1993ka
    public final float[] OooOOoo;
    public int OooOo00;

    public C2560o00ooOOo(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "array");
        this.OooOOoo = fArr;
    }

    @Override // com.ninja.engine.AbstractC4042oo0000O
    public float OooO0O0() {
        try {
            float[] fArr = this.OooOOoo;
            int i = this.OooOo00;
            this.OooOo00 = i + 1;
            return fArr[i];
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
