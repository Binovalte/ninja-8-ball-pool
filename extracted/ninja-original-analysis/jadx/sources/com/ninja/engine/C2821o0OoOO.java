package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0OoOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2821o0OoOO implements InterfaceC2649o0O0o<byte[]> {
    public static final String OooO00o = "ByteArrayPool";

    @Override // com.ninja.engine.InterfaceC2649o0O0o
    public int OooO00o() {
        return 1;
    }

    @Override // com.ninja.engine.InterfaceC2649o0O0o
    public String OooO0O0() {
        return OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC2649o0O0o
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public int OooO0OO(byte[] bArr) {
        return bArr.length;
    }

    @Override // com.ninja.engine.InterfaceC2649o0O0o
    /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
    public byte[] newArray(int i) {
        return new byte[i];
    }
}
