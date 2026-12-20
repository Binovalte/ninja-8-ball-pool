package com.ninja.engine;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class Iv implements InterfaceC0478Bm<InputStream, C4953pI> {
    public static final C5293uc<Boolean> OooO0OO = C5293uc.OooO0oO("com.bumptech.glide.integration.webp.decoder.StreamWebpDecoder.DisableAnimation", Boolean.FALSE);
    public final InterfaceC0478Bm<ByteBuffer, C4953pI> OooO00o;
    public final InterfaceC2573o00oooOO OooO0O0;

    public Iv(InterfaceC0478Bm<ByteBuffer, C4953pI> interfaceC0478Bm, InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
        this.OooO00o = interfaceC0478Bm;
        this.OooO0O0 = interfaceC2573o00oooOO;
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    @InterfaceC0711Ka
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public InterfaceC5371vm<C4953pI> OooO00o(@InterfaceC1485da InputStream inputStream, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        byte[] bArrOooO0O0 = C1974kF.OooO0O0(inputStream);
        if (bArrOooO0O0 == null) {
            return null;
        }
        return this.OooO00o.OooO00o(ByteBuffer.wrap(bArrOooO0O0), i, i2, c0466Bc);
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO0O0(@InterfaceC1485da InputStream inputStream, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        if (((Boolean) c0466Bc.OooO0OO(OooO0OO)).booleanValue()) {
            return false;
        }
        return com.bumptech.glide.integration.webp.OooO00o.OooO0o(com.bumptech.glide.integration.webp.OooO00o.OooO0O0(inputStream, this.OooO0O0));
    }
}
