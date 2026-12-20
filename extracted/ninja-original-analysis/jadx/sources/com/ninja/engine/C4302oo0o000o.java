package com.ninja.engine;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.ninja.engine.oo0o000o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4302oo0o000o implements InterfaceC4298oo0o00.OooO00o {
    public final InterfaceC2734o0OOOo0 OooO00o;

    @InterfaceC0711Ka
    public final InterfaceC2573o00oooOO OooO0O0;

    public C4302oo0o000o(InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0) {
        this(interfaceC2734o0OOOo0, null);
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00.OooO00o
    @InterfaceC1485da
    public Bitmap OooO00o(int i, int i2, @InterfaceC1485da Bitmap.Config config) {
        return this.OooO00o.OooO0oO(i, i2, config);
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00.OooO00o
    @InterfaceC1485da
    public int[] OooO0O0(int i) {
        InterfaceC2573o00oooOO interfaceC2573o00oooOO = this.OooO0O0;
        return interfaceC2573o00oooOO == null ? new int[i] : (int[]) interfaceC2573o00oooOO.OooO0o(i, int[].class);
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00.OooO00o
    public void OooO0OO(@InterfaceC1485da Bitmap bitmap) {
        this.OooO00o.OooO0Oo(bitmap);
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00.OooO00o
    public void OooO0Oo(@InterfaceC1485da byte[] bArr) {
        InterfaceC2573o00oooOO interfaceC2573o00oooOO = this.OooO0O0;
        if (interfaceC2573o00oooOO == null) {
            return;
        }
        interfaceC2573o00oooOO.OooO0Oo(bArr);
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00.OooO00o
    public void OooO0o(@InterfaceC1485da int[] iArr) {
        InterfaceC2573o00oooOO interfaceC2573o00oooOO = this.OooO0O0;
        if (interfaceC2573o00oooOO == null) {
            return;
        }
        interfaceC2573o00oooOO.OooO0Oo(iArr);
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00.OooO00o
    @InterfaceC1485da
    public byte[] OooO0o0(int i) {
        InterfaceC2573o00oooOO interfaceC2573o00oooOO = this.OooO0O0;
        return interfaceC2573o00oooOO == null ? new byte[i] : (byte[]) interfaceC2573o00oooOO.OooO0o(i, byte[].class);
    }

    public C4302oo0o000o(InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, @InterfaceC0711Ka InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
        this.OooO00o = interfaceC2734o0OOOo0;
        this.OooO0O0 = interfaceC2573o00oooOO;
    }
}
