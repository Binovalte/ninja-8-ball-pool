package com.bumptech.glide.load;

import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2573o00oooOO;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface ImageHeaderParser {
    public static final int OooO00o = -1;

    public enum ImageType {
        GIF(true),
        JPEG(false),
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        ANIMATED_WEBP(true),
        AVIF(true),
        ANIMATED_AVIF(true),
        UNKNOWN(false);

        public final boolean OooOOoo;

        ImageType(boolean z) {
            this.OooOOoo = z;
        }

        public boolean hasAlpha() {
            return this.OooOOoo;
        }

        public boolean isWebp() {
            int i = OooO00o.OooO00o[ordinal()];
            return i == 1 || i == 2 || i == 3;
        }
    }

    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[ImageType.values().length];
            OooO00o = iArr;
            try {
                iArr[ImageType.WEBP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[ImageType.WEBP_A.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[ImageType.ANIMATED_WEBP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @InterfaceC1485da
    ImageType OooO00o(@InterfaceC1485da ByteBuffer byteBuffer) throws IOException;

    int OooO0O0(@InterfaceC1485da InputStream inputStream, @InterfaceC1485da InterfaceC2573o00oooOO interfaceC2573o00oooOO) throws IOException;

    @InterfaceC1485da
    ImageType OooO0OO(@InterfaceC1485da InputStream inputStream) throws IOException;

    int OooO0Oo(@InterfaceC1485da ByteBuffer byteBuffer, @InterfaceC1485da InterfaceC2573o00oooOO interfaceC2573o00oooOO) throws IOException;
}
