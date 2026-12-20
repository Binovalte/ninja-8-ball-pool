package com.ninja.engine;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.o00O0Ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(28)
public final class C2385o00O0Ooo {
    public final List<ImageHeaderParser> OooO00o;
    public final InterfaceC2573o00oooOO OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.o00O0Ooo$OooO00o */
    public static final class OooO00o implements InterfaceC5371vm<Drawable> {
        public static final int OooOo00 = 2;
        public final AnimatedImageDrawable OooOOoo;

        public OooO00o(AnimatedImageDrawable animatedImageDrawable) {
            this.OooOOoo = animatedImageDrawable;
        }

        @Override // com.ninja.engine.InterfaceC5371vm
        public void OooO00o() {
            this.OooOOoo.stop();
            this.OooOOoo.clearAnimationCallbacks();
        }

        @Override // com.ninja.engine.InterfaceC5371vm
        public int OooO0O0() {
            return this.OooOOoo.getIntrinsicWidth() * this.OooOOoo.getIntrinsicHeight() * C1465dF.OooOO0(Bitmap.Config.ARGB_8888) * 2;
        }

        @Override // com.ninja.engine.InterfaceC5371vm
        @InterfaceC1485da
        public Class<Drawable> OooO0OO() {
            return Drawable.class;
        }

        @Override // com.ninja.engine.InterfaceC5371vm
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public AnimatedImageDrawable get() {
            return this.OooOOoo;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O0Ooo$OooO0O0 */
    public static final class OooO0O0 implements InterfaceC0478Bm<ByteBuffer, Drawable> {
        public final C2385o00O0Ooo OooO00o;

        public OooO0O0(C2385o00O0Ooo c2385o00O0Ooo) {
            this.OooO00o = c2385o00O0Ooo;
        }

        @Override // com.ninja.engine.InterfaceC0478Bm
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public InterfaceC5371vm<Drawable> OooO00o(@InterfaceC1485da ByteBuffer byteBuffer, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
            return this.OooO00o.OooO0O0(ImageDecoder.createSource(byteBuffer), i, i2, c0466Bc);
        }

        @Override // com.ninja.engine.InterfaceC0478Bm
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public boolean OooO0O0(@InterfaceC1485da ByteBuffer byteBuffer, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
            return this.OooO00o.OooO0Oo(byteBuffer);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O0Ooo$OooO0OO */
    public static final class OooO0OO implements InterfaceC0478Bm<InputStream, Drawable> {
        public final C2385o00O0Ooo OooO00o;

        public OooO0OO(C2385o00O0Ooo c2385o00O0Ooo) {
            this.OooO00o = c2385o00O0Ooo;
        }

        @Override // com.ninja.engine.InterfaceC0478Bm
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public InterfaceC5371vm<Drawable> OooO00o(@InterfaceC1485da InputStream inputStream, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
            return this.OooO00o.OooO0O0(ImageDecoder.createSource(C2832o0OoOo.OooO0O0(inputStream)), i, i2, c0466Bc);
        }

        @Override // com.ninja.engine.InterfaceC0478Bm
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public boolean OooO0O0(@InterfaceC1485da InputStream inputStream, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
            return this.OooO00o.OooO0OO(inputStream);
        }
    }

    public C2385o00O0Ooo(List<ImageHeaderParser> list, InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
        this.OooO00o = list;
        this.OooO0O0 = interfaceC2573o00oooOO;
    }

    public static InterfaceC0478Bm<ByteBuffer, Drawable> OooO00o(List<ImageHeaderParser> list, InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
        return new OooO0O0(new C2385o00O0Ooo(list, interfaceC2573o00oooOO));
    }

    public static InterfaceC0478Bm<InputStream, Drawable> OooO0o(List<ImageHeaderParser> list, InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
        return new OooO0OO(new C2385o00O0Ooo(list, interfaceC2573o00oooOO));
    }

    public InterfaceC5371vm<Drawable> OooO0O0(@InterfaceC1485da ImageDecoder.Source source, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new C3485oOO00oOo(i, i2, c0466Bc));
        if (C2380o00O0OOO.OooO00o(drawableDecodeDrawable)) {
            return new OooO00o(C2381o00O0OOo.OooO00o(drawableDecodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }

    public boolean OooO0OO(InputStream inputStream) throws IOException {
        return OooO0o0(com.bumptech.glide.load.OooO00o.OooO0o(this.OooO00o, inputStream, this.OooO0O0));
    }

    public boolean OooO0Oo(ByteBuffer byteBuffer) throws IOException {
        return OooO0o0(com.bumptech.glide.load.OooO00o.OooO0oO(this.OooO00o, byteBuffer));
    }

    public final boolean OooO0o0(ImageHeaderParser.ImageType imageType) {
        return imageType == ImageHeaderParser.ImageType.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && imageType == ImageHeaderParser.ImageType.ANIMATED_AVIF);
    }
}
