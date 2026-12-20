package com.ninja.engine;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.o0OOOOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(api = 28)
public final class C2728o0OOOOO implements InterfaceC0478Bm<ImageDecoder.Source, Bitmap> {
    public static final String OooO0O0 = "BitmapImageDecoder";
    public final InterfaceC2734o0OOOo0 OooO00o = new C2736o0OOOo0O();

    @Override // com.ninja.engine.InterfaceC0478Bm
    public /* bridge */ /* synthetic */ InterfaceC5371vm<Bitmap> OooO00o(@InterfaceC1485da ImageDecoder.Source source, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        return OooO0OO(o0OOOOO0.OooO00o(source), i, i2, c0466Bc);
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    public /* bridge */ /* synthetic */ boolean OooO0O0(@InterfaceC1485da ImageDecoder.Source source, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        return OooO0Oo(o0OOOOO0.OooO00o(source), c0466Bc);
    }

    public InterfaceC5371vm<Bitmap> OooO0OO(@InterfaceC1485da ImageDecoder.Source source, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new C3485oOO00oOo(i, i2, c0466Bc));
        if (Log.isLoggable(OooO0O0, 2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Decoded [");
            sb.append(bitmapDecodeBitmap.getWidth());
            sb.append("x");
            sb.append(bitmapDecodeBitmap.getHeight());
            sb.append("] for [");
            sb.append(i);
            sb.append("x");
            sb.append(i2);
            sb.append("]");
        }
        return new C2739o0OOOoO0(bitmapDecodeBitmap, this.OooO00o);
    }

    public boolean OooO0Oo(@InterfaceC1485da ImageDecoder.Source source, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        return true;
    }
}
