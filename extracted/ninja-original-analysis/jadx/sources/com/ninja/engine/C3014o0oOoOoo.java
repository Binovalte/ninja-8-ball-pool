package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0oOoOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3014o0oOoOoo implements InterfaceC5371vm<byte[]> {
    public final byte[] OooOOoo;

    public C3014o0oOoOoo(byte[] bArr) {
        this.OooOOoo = (byte[]) C1760hh.OooO0o0(bArr);
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    public int OooO0O0() {
        return this.OooOOoo.length;
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    @InterfaceC1485da
    public Class<byte[]> OooO0OO() {
        return byte[].class;
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.OooOOoo;
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    public void OooO00o() {
    }
}
