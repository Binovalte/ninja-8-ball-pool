package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ooO00o0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4421ooO00o0o {
    public static final int[] OooO0OO = {C1293ak.OooO0OO.o00OO0o, C1293ak.OooO0OO.o00OOO00, C1293ak.OooO0OO.o00OO0oO, C1293ak.OooO0OO.o00OOO0};
    public final int[] OooO00o;

    @InterfaceC5439ww
    public final int OooO0O0;

    public C4421ooO00o0o(@InterfaceC1485da @InterfaceC2615o0O00Ooo int[] iArr, @InterfaceC5439ww int i) {
        if (i != 0 && iArr.length == 0) {
            throw new IllegalArgumentException("Theme overlay should be used with the accompanying int[] attributes.");
        }
        this.OooO00o = iArr;
        this.OooO0O0 = i;
    }

    @InterfaceC1485da
    public static C4421ooO00o0o OooO00o(@InterfaceC1485da @InterfaceC2615o0O00Ooo int[] iArr) {
        return new C4421ooO00o0o(iArr, 0);
    }

    @InterfaceC1485da
    public static C4421ooO00o0o OooO0O0(@InterfaceC1485da @InterfaceC2615o0O00Ooo int[] iArr, @InterfaceC5439ww int i) {
        return new C4421ooO00o0o(iArr, i);
    }

    @InterfaceC1485da
    public static C4421ooO00o0o OooO0OO() {
        return OooO0O0(OooO0OO, C1293ak.OooOOO.o0ooO0O0);
    }

    @InterfaceC1485da
    public int[] OooO0Oo() {
        return this.OooO00o;
    }

    @InterfaceC5439ww
    public int OooO0o0() {
        return this.OooO0O0;
    }
}
