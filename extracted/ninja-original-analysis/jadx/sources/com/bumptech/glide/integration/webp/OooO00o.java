package com.bumptech.glide.integration.webp;

import com.ninja.engine.C1634fl;
import com.ninja.engine.C1760hh;
import com.ninja.engine.InterfaceC2573o00oooOO;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class OooO00o {
    public static final int OooO = 8;
    public static final int OooO00o = 21;
    public static final int OooO0O0 = 1380533830;
    public static final int OooO0OO = 1464156752;
    public static final int OooO0Oo = 1448097824;
    public static final int OooO0o = 1448097880;
    public static final int OooO0o0 = 1448097868;
    public static final int OooO0oO = 16;
    public static final int OooO0oo = 2;
    public static final String OooOO0 = "UklGRkoAAABXRUJQVlA4WAoAAAAQAAAAAAAAAAAAQUxQSAwAAAARBxAR/Q9ERP8DAABWUDggGAAAABQBAJ0BKgEAAQAAAP4AAA3AAP7mtQAAAA==";
    public static final boolean OooOO0O = OooO0oO();

    /* JADX INFO: renamed from: com.bumptech.glide.integration.webp.OooO00o$OooO00o, reason: collision with other inner class name */
    public static final class C0040OooO00o implements OooO0OO {
        public final byte[] OooO00o;
        public final int OooO0O0;
        public final int OooO0OO;
        public int OooO0Oo;

        public C0040OooO00o(byte[] bArr, int i, int i2) {
            this.OooO00o = bArr;
            this.OooO0O0 = i;
            this.OooO0OO = i2;
            this.OooO0Oo = i;
        }

        @Override // com.bumptech.glide.integration.webp.OooO00o.OooO0OO
        public int OooO00o() throws IOException {
            return ((OooO0Oo() << 8) & 65280) | (OooO0Oo() & 255);
        }

        @Override // com.bumptech.glide.integration.webp.OooO00o.OooO0OO
        public int OooO0O0(byte[] bArr, int i) throws IOException {
            int iMin = Math.min((this.OooO0O0 + this.OooO0OO) - this.OooO0Oo, i);
            if (iMin == 0) {
                return -1;
            }
            System.arraycopy(this.OooO00o, this.OooO0Oo, bArr, 0, iMin);
            return iMin;
        }

        @Override // com.bumptech.glide.integration.webp.OooO00o.OooO0OO
        public short OooO0OO() throws IOException {
            return (short) (OooO0Oo() & 255);
        }

        @Override // com.bumptech.glide.integration.webp.OooO00o.OooO0OO
        public int OooO0Oo() throws IOException {
            int i = this.OooO0Oo;
            if (i >= this.OooO0O0 + this.OooO0OO) {
                return -1;
            }
            byte[] bArr = this.OooO00o;
            this.OooO0Oo = i + 1;
            return bArr[i];
        }

        @Override // com.bumptech.glide.integration.webp.OooO00o.OooO0OO
        public long skip(long j) throws IOException {
            int iMin = (int) Math.min((this.OooO0O0 + this.OooO0OO) - this.OooO0Oo, j);
            this.OooO0Oo += iMin;
            return iMin;
        }
    }

    public static final class OooO0O0 implements OooO0OO {
        public final ByteBuffer OooO00o;

        public OooO0O0(ByteBuffer byteBuffer) {
            this.OooO00o = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.integration.webp.OooO00o.OooO0OO
        public int OooO00o() throws IOException {
            return ((OooO0Oo() << 8) & 65280) | (OooO0Oo() & 255);
        }

        @Override // com.bumptech.glide.integration.webp.OooO00o.OooO0OO
        public int OooO0O0(byte[] bArr, int i) throws IOException {
            int iMin = Math.min(i, this.OooO00o.remaining());
            if (iMin == 0) {
                return -1;
            }
            this.OooO00o.get(bArr, 0, iMin);
            return iMin;
        }

        @Override // com.bumptech.glide.integration.webp.OooO00o.OooO0OO
        public short OooO0OO() throws IOException {
            return (short) (OooO0Oo() & 255);
        }

        @Override // com.bumptech.glide.integration.webp.OooO00o.OooO0OO
        public int OooO0Oo() throws IOException {
            if (this.OooO00o.remaining() < 1) {
                return -1;
            }
            return this.OooO00o.get();
        }

        @Override // com.bumptech.glide.integration.webp.OooO00o.OooO0OO
        public long skip(long j) throws IOException {
            int iMin = (int) Math.min(this.OooO00o.remaining(), j);
            ByteBuffer byteBuffer = this.OooO00o;
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }
    }

    public interface OooO0OO {
        int OooO00o() throws IOException;

        int OooO0O0(byte[] bArr, int i) throws IOException;

        short OooO0OO() throws IOException;

        int OooO0Oo() throws IOException;

        long skip(long j) throws IOException;
    }

    /* JADX INFO: renamed from: com.bumptech.glide.integration.webp.OooO00o$OooO0Oo, reason: case insensitive filesystem */
    public static final class C0351OooO0Oo implements OooO0OO {
        public final InputStream OooO00o;

        public C0351OooO0Oo(InputStream inputStream) {
            this.OooO00o = inputStream;
        }

        @Override // com.bumptech.glide.integration.webp.OooO00o.OooO0OO
        public int OooO00o() throws IOException {
            return ((this.OooO00o.read() << 8) & 65280) | (this.OooO00o.read() & 255);
        }

        @Override // com.bumptech.glide.integration.webp.OooO00o.OooO0OO
        public int OooO0O0(byte[] bArr, int i) throws IOException {
            int i2 = i;
            while (i2 > 0) {
                int i3 = this.OooO00o.read(bArr, i - i2, i2);
                if (i3 == -1) {
                    break;
                }
                i2 -= i3;
            }
            return i - i2;
        }

        @Override // com.bumptech.glide.integration.webp.OooO00o.OooO0OO
        public short OooO0OO() throws IOException {
            return (short) (this.OooO00o.read() & 255);
        }

        @Override // com.bumptech.glide.integration.webp.OooO00o.OooO0OO
        public int OooO0Oo() throws IOException {
            return this.OooO00o.read();
        }

        @Override // com.bumptech.glide.integration.webp.OooO00o.OooO0OO
        public long skip(long j) throws IOException {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long jSkip = this.OooO00o.skip(j2);
                if (jSkip <= 0) {
                    if (this.OooO00o.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j2 -= jSkip;
            }
            return j - j2;
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.integration.webp.OooO00o$OooO0o0, reason: case insensitive filesystem */
    public enum EnumC0352OooO0o0 {
        WEBP_SIMPLE(false, false),
        WEBP_LOSSLESS(false, false),
        WEBP_LOSSLESS_WITH_ALPHA(true, false),
        WEBP_EXTENDED(false, false),
        WEBP_EXTENDED_WITH_ALPHA(true, false),
        WEBP_EXTENDED_ANIMATED(false, true),
        NONE_WEBP(false, false);

        public final boolean OooOOoo;
        public final boolean OooOo00;

        EnumC0352OooO0o0(boolean z, boolean z2) {
            this.OooOOoo = z;
            this.OooOo00 = z2;
        }

        public boolean OooO0OO() {
            return this.OooOOoo;
        }

        public boolean OooO0Oo() {
            return this.OooOo00;
        }
    }

    public static boolean OooO(EnumC0352OooO0o0 enumC0352OooO0o0) {
        return enumC0352OooO0o0 == EnumC0352OooO0o0.WEBP_SIMPLE || enumC0352OooO0o0 == EnumC0352OooO0o0.WEBP_LOSSLESS || enumC0352OooO0o0 == EnumC0352OooO0o0.WEBP_LOSSLESS_WITH_ALPHA || enumC0352OooO0o0 == EnumC0352OooO0o0.WEBP_EXTENDED || enumC0352OooO0o0 == EnumC0352OooO0o0.WEBP_EXTENDED_WITH_ALPHA;
    }

    public static EnumC0352OooO0o0 OooO00o(OooO0OO oooO0OO) throws IOException {
        if ((((oooO0OO.OooO00o() << 16) & (-65536)) | (oooO0OO.OooO00o() & 65535)) != 1380533830) {
            return EnumC0352OooO0o0.NONE_WEBP;
        }
        oooO0OO.skip(4L);
        if ((((oooO0OO.OooO00o() << 16) & (-65536)) | (oooO0OO.OooO00o() & 65535)) != 1464156752) {
            return EnumC0352OooO0o0.NONE_WEBP;
        }
        int iOooO00o = ((oooO0OO.OooO00o() << 16) & (-65536)) | (oooO0OO.OooO00o() & 65535);
        if (iOooO00o == 1448097824) {
            return EnumC0352OooO0o0.WEBP_SIMPLE;
        }
        if (iOooO00o == 1448097868) {
            oooO0OO.skip(4L);
            return (oooO0OO.OooO0Oo() & 8) != 0 ? EnumC0352OooO0o0.WEBP_LOSSLESS_WITH_ALPHA : EnumC0352OooO0o0.WEBP_LOSSLESS;
        }
        if (iOooO00o != 1448097880) {
            return EnumC0352OooO0o0.NONE_WEBP;
        }
        oooO0OO.skip(4L);
        int iOooO0Oo = oooO0OO.OooO0Oo();
        if ((iOooO0Oo & 2) != 0) {
            return EnumC0352OooO0o0.WEBP_EXTENDED_ANIMATED;
        }
        return (iOooO0Oo & 16) != 0 ? EnumC0352OooO0o0.WEBP_EXTENDED_WITH_ALPHA : EnumC0352OooO0o0.WEBP_EXTENDED;
    }

    public static EnumC0352OooO0o0 OooO0O0(InputStream inputStream, InterfaceC2573o00oooOO interfaceC2573o00oooOO) throws IOException {
        if (inputStream == null) {
            return EnumC0352OooO0o0.NONE_WEBP;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C1634fl(inputStream, interfaceC2573o00oooOO);
        }
        inputStream.mark(21);
        try {
            return OooO00o(new C0351OooO0Oo((InputStream) C1760hh.OooO0o0(inputStream)));
        } finally {
            inputStream.reset();
        }
    }

    public static EnumC0352OooO0o0 OooO0OO(ByteBuffer byteBuffer) throws IOException {
        return byteBuffer == null ? EnumC0352OooO0o0.NONE_WEBP : OooO00o(new OooO0O0((ByteBuffer) C1760hh.OooO0o0(byteBuffer)));
    }

    public static EnumC0352OooO0o0 OooO0Oo(byte[] bArr) throws IOException {
        return OooO0o0(bArr, 0, bArr.length);
    }

    public static boolean OooO0o(EnumC0352OooO0o0 enumC0352OooO0o0) {
        return enumC0352OooO0o0 == EnumC0352OooO0o0.WEBP_EXTENDED_ANIMATED;
    }

    public static EnumC0352OooO0o0 OooO0o0(byte[] bArr, int i, int i2) throws IOException {
        return OooO00o(new C0040OooO00o(bArr, i, i2));
    }

    public static boolean OooO0oO() {
        return true;
    }

    public static boolean OooO0oo(EnumC0352OooO0o0 enumC0352OooO0o0) {
        return (enumC0352OooO0o0 == EnumC0352OooO0o0.NONE_WEBP || enumC0352OooO0o0 == EnumC0352OooO0o0.WEBP_SIMPLE) ? false : true;
    }
}
