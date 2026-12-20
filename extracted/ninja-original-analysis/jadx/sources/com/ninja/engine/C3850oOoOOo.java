package com.ninja.engine;

import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.ninja.engine.oOoOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(27)
public final class C3850oOoOOo implements ImageHeaderParser {
    @Override // com.bumptech.glide.load.ImageHeaderParser
    @InterfaceC1485da
    public ImageHeaderParser.ImageType OooO00o(@InterfaceC1485da ByteBuffer byteBuffer) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int OooO0O0(@InterfaceC1485da InputStream inputStream, @InterfaceC1485da InterfaceC2573o00oooOO interfaceC2573o00oooOO) throws IOException {
        int iOooOO0o = new C3854oOoOOo0o(inputStream).OooOO0o(C3854oOoOOo0o.OooOoo, 1);
        if (iOooOO0o == 0) {
            return -1;
        }
        return iOooOO0o;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @InterfaceC1485da
    public ImageHeaderParser.ImageType OooO0OO(@InterfaceC1485da InputStream inputStream) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int OooO0Oo(@InterfaceC1485da ByteBuffer byteBuffer, @InterfaceC1485da InterfaceC2573o00oooOO interfaceC2573o00oooOO) throws IOException {
        return OooO0O0(C2832o0OoOo.OooO0oO(byteBuffer), interfaceC2573o00oooOO);
    }
}
