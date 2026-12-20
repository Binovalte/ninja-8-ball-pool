package com.ninja.engine;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.ninja.engine.o0OoOOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(api = 28)
public final class C2827o0OoOOOo implements InterfaceC0478Bm<ByteBuffer, Bitmap> {
    public final C2728o0OOOOO OooO00o = new C2728o0OOOOO();

    @Override // com.ninja.engine.InterfaceC0478Bm
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public InterfaceC5371vm<Bitmap> OooO00o(@InterfaceC1485da ByteBuffer byteBuffer, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        return this.OooO00o.OooO0OO(ImageDecoder.createSource(byteBuffer), i, i2, c0466Bc);
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO0O0(@InterfaceC1485da ByteBuffer byteBuffer, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        return true;
    }
}
