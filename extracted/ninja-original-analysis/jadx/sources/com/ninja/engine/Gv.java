package com.ninja.engine;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Gv implements InterfaceC0478Bm<InputStream, C4304oo0o00O0> {
    public static final String OooO0Oo = "StreamGifDecoder";
    public final List<ImageHeaderParser> OooO00o;
    public final InterfaceC0478Bm<ByteBuffer, C4304oo0o00O0> OooO0O0;
    public final InterfaceC2573o00oooOO OooO0OO;

    public Gv(List<ImageHeaderParser> list, InterfaceC0478Bm<ByteBuffer, C4304oo0o00O0> interfaceC0478Bm, InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
        this.OooO00o = list;
        this.OooO0O0 = interfaceC0478Bm;
        this.OooO0OO = interfaceC2573o00oooOO;
    }

    public static byte[] OooO0o0(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (IOException unused) {
            Log.isLoggable(OooO0Oo, 5);
            return null;
        }
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public InterfaceC5371vm<C4304oo0o00O0> OooO00o(@InterfaceC1485da InputStream inputStream, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        byte[] bArrOooO0o0 = OooO0o0(inputStream);
        if (bArrOooO0o0 == null) {
            return null;
        }
        return this.OooO0O0.OooO00o(ByteBuffer.wrap(bArrOooO0o0), i, i2, c0466Bc);
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO0O0(@InterfaceC1485da InputStream inputStream, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        return !((Boolean) c0466Bc.OooO0OO(C4325oo0o0o.OooO0O0)).booleanValue() && com.bumptech.glide.load.OooO00o.OooO0o(this.OooO00o, inputStream, this.OooO0OO) == ImageHeaderParser.ImageType.GIF;
    }
}
