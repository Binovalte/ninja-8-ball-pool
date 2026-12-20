package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0oOoOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3013o0oOoOoO extends AbstractC5552yh<char[]> {

    @InterfaceC1993ka
    public final char[] OooO0Oo;

    public C3013o0oOoOoO(int i) {
        super(i);
        this.OooO0Oo = new char[i];
    }

    @Override // com.ninja.engine.AbstractC5552yh
    /* JADX INFO: renamed from: OooO, reason: merged with bridge method [inline-methods] */
    public int OooO0OO(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return cArr.length;
    }

    public final void OooO0oo(char c) {
        char[] cArr = this.OooO0Oo;
        int iOooO0O0 = OooO0O0();
        OooO0o0(iOooO0O0 + 1);
        cArr[iOooO0O0] = c;
    }

    @InterfaceC1993ka
    public final char[] OooOO0() {
        return OooO0oO(this.OooO0Oo, new char[OooO0o()]);
    }
}
