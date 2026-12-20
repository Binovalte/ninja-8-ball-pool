package com.ninja.engine;

import android.graphics.Bitmap;
import com.bumptech.glide.integration.webp.WebpImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.ninja.engine.o00O0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2386o00O0o {
    public static final C5293uc<Boolean> OooO0Oo = C5293uc.OooO0oO("com.bumptech.glide.integration.webp.decoder.AnimatedWebpBitmapDecoder.DisableBitmap", Boolean.FALSE);
    public final InterfaceC2573o00oooOO OooO00o;
    public final InterfaceC2734o0OOOo0 OooO0O0;
    public final C4302oo0o000o OooO0OO;

    public C2386o00O0o(InterfaceC2573o00oooOO interfaceC2573o00oooOO, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0) {
        this.OooO00o = interfaceC2573o00oooOO;
        this.OooO0O0 = interfaceC2734o0OOOo0;
        this.OooO0OO = new C4302oo0o000o(interfaceC2734o0OOOo0, interfaceC2573o00oooOO);
    }

    public InterfaceC5371vm<Bitmap> OooO00o(InputStream inputStream, int i, int i2, C0466Bc c0466Bc) throws IOException {
        byte[] bArrOooO0O0 = C1974kF.OooO0O0(inputStream);
        if (bArrOooO0O0 == null) {
            return null;
        }
        return OooO0O0(ByteBuffer.wrap(bArrOooO0O0), i, i2, c0466Bc);
    }

    public InterfaceC5371vm<Bitmap> OooO0O0(ByteBuffer byteBuffer, int i, int i2, C0466Bc c0466Bc) throws IOException {
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.get(bArr, 0, iRemaining);
        WebpImage webpImageCreate = WebpImage.create(bArr);
        C2108mI c2108mI = new C2108mI(this.OooO0OO, webpImageCreate, byteBuffer, C1974kF.OooO00o(webpImageCreate.getWidth(), webpImageCreate.getHeight(), i, i2));
        try {
            c2108mI.OooO0Oo();
            return C2739o0OOOoO0.OooO0o0(c2108mI.OooO0OO(), this.OooO0O0);
        } finally {
            c2108mI.clear();
        }
    }

    public boolean OooO0OO(InputStream inputStream, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        if (((Boolean) c0466Bc.OooO0OO(OooO0Oo)).booleanValue()) {
            return false;
        }
        return com.bumptech.glide.integration.webp.OooO00o.OooO0o(com.bumptech.glide.integration.webp.OooO00o.OooO0O0(inputStream, this.OooO00o));
    }

    public boolean OooO0Oo(ByteBuffer byteBuffer, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        if (((Boolean) c0466Bc.OooO0OO(OooO0Oo)).booleanValue()) {
            return false;
        }
        return com.bumptech.glide.integration.webp.OooO00o.OooO0o(com.bumptech.glide.integration.webp.OooO00o.OooO0OO(byteBuffer));
    }
}
