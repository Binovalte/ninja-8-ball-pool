package com.ninja.engine;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.integration.webp.WebpImage;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.ninja.engine.o0OoOoo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2842o0OoOoo0 implements InterfaceC0478Bm<ByteBuffer, C4953pI> {
    public static final C5293uc<Boolean> OooO0Oo = C5293uc.OooO0oO("com.bumptech.glide.integration.webp.decoder.ByteBufferWebpDecoder.DisableAnimation", Boolean.FALSE);
    public final Context OooO00o;
    public final InterfaceC2734o0OOOo0 OooO0O0;
    public final C4302oo0o000o OooO0OO;

    public C2842o0OoOoo0(Context context) {
        this(context, com.bumptech.glide.OooO00o.OooO0o0(context).OooO0oO(), com.bumptech.glide.OooO00o.OooO0o0(context).OooO0oo());
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    @InterfaceC0711Ka
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public InterfaceC5371vm<C4953pI> OooO00o(@InterfaceC1485da ByteBuffer byteBuffer, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.get(bArr, 0, iRemaining);
        WebpImage webpImageCreate = WebpImage.create(bArr);
        C2108mI c2108mI = new C2108mI(this.OooO0OO, webpImageCreate, byteBuffer, C1974kF.OooO00o(webpImageCreate.getWidth(), webpImageCreate.getHeight(), i, i2), (C5220tI) c0466Bc.OooO0OO(C5344vI.OooOo00));
        c2108mI.OooO0Oo();
        Bitmap bitmapOooO0OO = c2108mI.OooO0OO();
        if (bitmapOooO0OO == null) {
            return null;
        }
        return new C5077rI(new C4953pI(this.OooO00o, c2108mI, this.OooO0O0, C2104mE.OooO0OO(), i, i2, bitmapOooO0OO));
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO0O0(@InterfaceC1485da ByteBuffer byteBuffer, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        if (((Boolean) c0466Bc.OooO0OO(OooO0Oo)).booleanValue()) {
            return false;
        }
        return com.bumptech.glide.integration.webp.OooO00o.OooO0o(com.bumptech.glide.integration.webp.OooO00o.OooO0OO(byteBuffer));
    }

    public C2842o0OoOoo0(Context context, InterfaceC2573o00oooOO interfaceC2573o00oooOO, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0) {
        this.OooO00o = context.getApplicationContext();
        this.OooO0O0 = interfaceC2734o0OOOo0;
        this.OooO0OO = new C4302oo0o000o(interfaceC2734o0OOOo0, interfaceC2573o00oooOO);
    }
}
