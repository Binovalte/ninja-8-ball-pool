package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ooOoo00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4669ooOoo00O implements InterfaceC2649o0O0o<int[]> {
    public static final String OooO00o = "IntegerArrayPool";

    @Override // com.ninja.engine.InterfaceC2649o0O0o
    public int OooO00o() {
        return 4;
    }

    @Override // com.ninja.engine.InterfaceC2649o0O0o
    public String OooO0O0() {
        return OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC2649o0O0o
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public int OooO0OO(int[] iArr) {
        return iArr.length;
    }

    @Override // com.ninja.engine.InterfaceC2649o0O0o
    /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
    public int[] newArray(int i) {
        return new int[i];
    }
}
