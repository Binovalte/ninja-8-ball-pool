package com.ninja.engine;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.ninja.engine.oOO00Oo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3475oOO00Oo0 implements ImageHeaderParser {
    public static final String OooO0O0 = "DfltImageHeaderParser";
    public static final int OooO0OO = 4671814;
    public static final int OooO0Oo = -1991225785;
    public static final int OooO0o = 19789;
    public static final int OooO0o0 = 65496;
    public static final int OooO0oO = 18761;
    public static final int OooOO0 = 218;
    public static final int OooOO0O = 217;
    public static final int OooOO0o = 255;
    public static final int OooOOO = 274;
    public static final int OooOOO0 = 225;
    public static final int OooOOOo = 1380533830;
    public static final int OooOOo = 1448097792;
    public static final int OooOOo0 = 1464156752;
    public static final int OooOOoo = -256;
    public static final int OooOo = 16;
    public static final int OooOo0 = 88;
    public static final int OooOo00 = 255;
    public static final int OooOo0O = 76;
    public static final int OooOo0o = 2;
    public static final int OooOoO = 1718909296;
    public static final int OooOoO0 = 8;
    public static final int OooOoOO = 1635150182;
    public static final int OooOoo0 = 1635150195;
    public static final String OooO0oo = "Exif\u0000\u0000";
    public static final byte[] OooO = OooO0oo.getBytes(Charset.forName(InterfaceC4889ooooOoO.OooO00o));
    public static final int[] OooOOOO = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* JADX INFO: renamed from: com.ninja.engine.oOO00Oo0$OooO00o */
    public static final class OooO00o implements OooO0OO {
        public final ByteBuffer OooO00o;

        public OooO00o(ByteBuffer byteBuffer) {
            this.OooO00o = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.ninja.engine.C3475oOO00Oo0.OooO0OO
        public int OooO00o() throws OooO0OO.OooO00o {
            return (OooO0OO() << 8) | OooO0OO();
        }

        @Override // com.ninja.engine.C3475oOO00Oo0.OooO0OO
        public int OooO0O0(byte[] bArr, int i) {
            int iMin = Math.min(i, this.OooO00o.remaining());
            if (iMin == 0) {
                return -1;
            }
            this.OooO00o.get(bArr, 0, iMin);
            return iMin;
        }

        @Override // com.ninja.engine.C3475oOO00Oo0.OooO0OO
        public short OooO0OO() throws OooO0OO.OooO00o {
            if (this.OooO00o.remaining() >= 1) {
                return (short) (this.OooO00o.get() & 255);
            }
            throw new OooO0OO.OooO00o();
        }

        @Override // com.ninja.engine.C3475oOO00Oo0.OooO0OO
        public long skip(long j) {
            int iMin = (int) Math.min(this.OooO00o.remaining(), j);
            ByteBuffer byteBuffer = this.OooO00o;
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO00Oo0$OooO0O0 */
    public static final class OooO0O0 {
        public final ByteBuffer OooO00o;

        public OooO0O0(byte[] bArr, int i) {
            this.OooO00o = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        public short OooO00o(int i) {
            if (OooO0OO(i, 2)) {
                return this.OooO00o.getShort(i);
            }
            return (short) -1;
        }

        public int OooO0O0(int i) {
            if (OooO0OO(i, 4)) {
                return this.OooO00o.getInt(i);
            }
            return -1;
        }

        public final boolean OooO0OO(int i, int i2) {
            return this.OooO00o.remaining() - i >= i2;
        }

        public int OooO0Oo() {
            return this.OooO00o.remaining();
        }

        public void OooO0o0(ByteOrder byteOrder) {
            this.OooO00o.order(byteOrder);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO00Oo0$OooO0OO */
    public interface OooO0OO {

        /* JADX INFO: renamed from: com.ninja.engine.oOO00Oo0$OooO0OO$OooO00o */
        public static final class OooO00o extends IOException {
            public static final long OooOOoo = 1;

            public OooO00o() {
                super("Unexpectedly reached end of a file");
            }
        }

        int OooO00o() throws IOException;

        int OooO0O0(byte[] bArr, int i) throws IOException;

        short OooO0OO() throws IOException;

        long skip(long j) throws IOException;
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO00Oo0$OooO0Oo, reason: case insensitive filesystem */
    public static final class C3476OooO0Oo implements OooO0OO {
        public final InputStream OooO00o;

        public C3476OooO0Oo(InputStream inputStream) {
            this.OooO00o = inputStream;
        }

        @Override // com.ninja.engine.C3475oOO00Oo0.OooO0OO
        public int OooO00o() throws IOException {
            return (OooO0OO() << 8) | OooO0OO();
        }

        @Override // com.ninja.engine.C3475oOO00Oo0.OooO0OO
        public int OooO0O0(byte[] bArr, int i) throws IOException {
            int i2 = 0;
            int i3 = 0;
            while (i2 < i && (i3 = this.OooO00o.read(bArr, i2, i - i2)) != -1) {
                i2 += i3;
            }
            if (i2 == 0 && i3 == -1) {
                throw new OooO0OO.OooO00o();
            }
            return i2;
        }

        @Override // com.ninja.engine.C3475oOO00Oo0.OooO0OO
        public short OooO0OO() throws IOException {
            int i = this.OooO00o.read();
            if (i != -1) {
                return (short) i;
            }
            throw new OooO0OO.OooO00o();
        }

        @Override // com.ninja.engine.C3475oOO00Oo0.OooO0OO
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

    public static int OooO0o0(int i, int i2) {
        return i + 2 + (i2 * 12);
    }

    public static boolean OooO0oo(int i) {
        return (i & OooO0o0) == 65496 || i == 19789 || i == 18761;
    }

    public static int OooOO0O(OooO0O0 oooO0O0) {
        ByteOrder byteOrder;
        StringBuilder sb;
        String str;
        short sOooO00o = oooO0O0.OooO00o(6);
        if (sOooO00o != 18761) {
            if (sOooO00o != 19789 && Log.isLoggable(OooO0O0, 3)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Unknown endianness = ");
                sb2.append((int) sOooO00o);
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        oooO0O0.OooO0o0(byteOrder);
        int iOooO0O0 = oooO0O0.OooO0O0(10) + 6;
        short sOooO00o2 = oooO0O0.OooO00o(iOooO0O0);
        for (int i = 0; i < sOooO00o2; i++) {
            int iOooO0o0 = OooO0o0(iOooO0O0, i);
            short sOooO00o3 = oooO0O0.OooO00o(iOooO0o0);
            if (sOooO00o3 == 274) {
                short sOooO00o4 = oooO0O0.OooO00o(iOooO0o0 + 2);
                if (sOooO00o4 >= 1 && sOooO00o4 <= 12) {
                    int iOooO0O1 = oooO0O0.OooO0O0(iOooO0o0 + 4);
                    if (iOooO0O1 < 0) {
                        Log.isLoggable(OooO0O0, 3);
                    } else {
                        if (Log.isLoggable(OooO0O0, 3)) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("Got tagIndex=");
                            sb3.append(i);
                            sb3.append(" tagType=");
                            sb3.append((int) sOooO00o3);
                            sb3.append(" formatCode=");
                            sb3.append((int) sOooO00o4);
                            sb3.append(" componentCount=");
                            sb3.append(iOooO0O1);
                        }
                        int i2 = iOooO0O1 + OooOOOO[sOooO00o4];
                        if (i2 <= 4) {
                            int i3 = iOooO0o0 + 8;
                            if (i3 >= 0 && i3 <= oooO0O0.OooO0Oo()) {
                                if (i2 >= 0 && i2 + i3 <= oooO0O0.OooO0Oo()) {
                                    return oooO0O0.OooO00o(i3);
                                }
                                if (Log.isLoggable(OooO0O0, 3)) {
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append("Illegal number of bytes for TI tag data tagType=");
                                    sb4.append((int) sOooO00o3);
                                }
                            } else if (Log.isLoggable(OooO0O0, 3)) {
                                StringBuilder sb5 = new StringBuilder();
                                sb5.append("Illegal tagValueOffset=");
                                sb5.append(i3);
                                sb5.append(" tagType=");
                                sb5.append((int) sOooO00o3);
                            }
                        } else if (Log.isLoggable(OooO0O0, 3)) {
                            sb = new StringBuilder();
                            str = "Got byte count > 4, not orientation, continuing, formatCode=";
                            sb.append(str);
                            sb.append((int) sOooO00o4);
                        }
                    }
                } else if (Log.isLoggable(OooO0O0, 3)) {
                    sb = new StringBuilder();
                    str = "Got invalid format code = ";
                    sb.append(str);
                    sb.append((int) sOooO00o4);
                }
            }
        }
        return -1;
    }

    public final boolean OooO(byte[] bArr, int i) {
        boolean z = bArr != null && i > OooO.length;
        if (z) {
            int i2 = 0;
            while (true) {
                byte[] bArr2 = OooO;
                if (i2 >= bArr2.length) {
                    break;
                }
                if (bArr[i2] != bArr2[i2]) {
                    return false;
                }
                i2++;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @InterfaceC1485da
    public ImageHeaderParser.ImageType OooO00o(@InterfaceC1485da ByteBuffer byteBuffer) throws IOException {
        return OooO0oO(new OooO00o((ByteBuffer) C1760hh.OooO0o0(byteBuffer)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int OooO0O0(@InterfaceC1485da InputStream inputStream, @InterfaceC1485da InterfaceC2573o00oooOO interfaceC2573o00oooOO) throws IOException {
        return OooO0o(new C3476OooO0Oo((InputStream) C1760hh.OooO0o0(inputStream)), (InterfaceC2573o00oooOO) C1760hh.OooO0o0(interfaceC2573o00oooOO));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @InterfaceC1485da
    public ImageHeaderParser.ImageType OooO0OO(@InterfaceC1485da InputStream inputStream) throws IOException {
        return OooO0oO(new C3476OooO0Oo((InputStream) C1760hh.OooO0o0(inputStream)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int OooO0Oo(@InterfaceC1485da ByteBuffer byteBuffer, @InterfaceC1485da InterfaceC2573o00oooOO interfaceC2573o00oooOO) throws IOException {
        return OooO0o(new OooO00o((ByteBuffer) C1760hh.OooO0o0(byteBuffer)), (InterfaceC2573o00oooOO) C1760hh.OooO0o0(interfaceC2573o00oooOO));
    }

    public final int OooO0o(OooO0OO oooO0OO, InterfaceC2573o00oooOO interfaceC2573o00oooOO) throws IOException {
        try {
            int iOooO00o = oooO0OO.OooO00o();
            if (!OooO0oo(iOooO00o)) {
                if (Log.isLoggable(OooO0O0, 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Parser doesn't handle magic number: ");
                    sb.append(iOooO00o);
                }
                return -1;
            }
            int iOooOO0 = OooOO0(oooO0OO);
            if (iOooOO0 == -1) {
                Log.isLoggable(OooO0O0, 3);
                return -1;
            }
            byte[] bArr = (byte[]) interfaceC2573o00oooOO.OooO0o(iOooOO0, byte[].class);
            try {
                return OooOO0o(oooO0OO, bArr, iOooOO0);
            } finally {
                interfaceC2573o00oooOO.OooO0Oo(bArr);
            }
        } catch (OooO0OO.OooO00o unused) {
            return -1;
        }
    }

    @InterfaceC1485da
    public final ImageHeaderParser.ImageType OooO0oO(OooO0OO oooO0OO) throws IOException {
        try {
            int iOooO00o = oooO0OO.OooO00o();
            if (iOooO00o == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int iOooO0OO = (iOooO00o << 8) | oooO0OO.OooO0OO();
            if (iOooO0OO == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int iOooO0OO2 = (iOooO0OO << 8) | oooO0OO.OooO0OO();
            if (iOooO0OO2 == -1991225785) {
                oooO0OO.skip(21L);
                try {
                    return oooO0OO.OooO0OO() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (OooO0OO.OooO00o unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            }
            if (iOooO0OO2 != 1380533830) {
                return OooOOO0(oooO0OO, iOooO0OO2);
            }
            oooO0OO.skip(4L);
            if (((oooO0OO.OooO00o() << 16) | oooO0OO.OooO00o()) != 1464156752) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int iOooO00o2 = (oooO0OO.OooO00o() << 16) | oooO0OO.OooO00o();
            if ((iOooO00o2 & (-256)) != 1448097792) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int i = iOooO00o2 & 255;
            if (i != 88) {
                if (i != 76) {
                    return ImageHeaderParser.ImageType.WEBP;
                }
                oooO0OO.skip(4L);
                return (oooO0OO.OooO0OO() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
            }
            oooO0OO.skip(4L);
            short sOooO0OO = oooO0OO.OooO0OO();
            if ((sOooO0OO & 2) != 0) {
                return ImageHeaderParser.ImageType.ANIMATED_WEBP;
            }
            return (sOooO0OO & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
        } catch (OooO0OO.OooO00o unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    public final int OooOO0(OooO0OO oooO0OO) throws IOException {
        short sOooO0OO;
        int iOooO00o;
        long j;
        long jSkip;
        do {
            short sOooO0OO2 = oooO0OO.OooO0OO();
            if (sOooO0OO2 != 255) {
                if (Log.isLoggable(OooO0O0, 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Unknown segmentId=");
                    sb.append((int) sOooO0OO2);
                }
                return -1;
            }
            sOooO0OO = oooO0OO.OooO0OO();
            if (sOooO0OO == 218) {
                return -1;
            }
            if (sOooO0OO == 217) {
                Log.isLoggable(OooO0O0, 3);
                return -1;
            }
            iOooO00o = oooO0OO.OooO00o() - 2;
            if (sOooO0OO == 225) {
                return iOooO00o;
            }
            j = iOooO00o;
            jSkip = oooO0OO.skip(j);
        } while (jSkip == j);
        if (Log.isLoggable(OooO0O0, 3)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Unable to skip enough data, type: ");
            sb2.append((int) sOooO0OO);
            sb2.append(", wanted to skip: ");
            sb2.append(iOooO00o);
            sb2.append(", but actually skipped: ");
            sb2.append(jSkip);
        }
        return -1;
    }

    public final int OooOO0o(OooO0OO oooO0OO, byte[] bArr, int i) throws IOException {
        int iOooO0O0 = oooO0OO.OooO0O0(bArr, i);
        if (iOooO0O0 == i) {
            if (OooO(bArr, i)) {
                return OooOO0O(new OooO0O0(bArr, i));
            }
            Log.isLoggable(OooO0O0, 3);
            return -1;
        }
        if (Log.isLoggable(OooO0O0, 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Unable to read exif segment data, length: ");
            sb.append(i);
            sb.append(", actually read: ");
            sb.append(iOooO0O0);
        }
        return -1;
    }

    public final ImageHeaderParser.ImageType OooOOO0(OooO0OO oooO0OO, int i) throws IOException {
        if (((oooO0OO.OooO00o() << 16) | oooO0OO.OooO00o()) != 1718909296) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        int iOooO00o = (oooO0OO.OooO00o() << 16) | oooO0OO.OooO00o();
        if (iOooO00o == 1635150195) {
            return ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        int i2 = 0;
        boolean z = iOooO00o == 1635150182;
        oooO0OO.skip(4L);
        int i3 = i - 16;
        if (i3 % 4 == 0) {
            while (i2 < 5 && i3 > 0) {
                int iOooO00o2 = (oooO0OO.OooO00o() << 16) | oooO0OO.OooO00o();
                if (iOooO00o2 == 1635150195) {
                    return ImageHeaderParser.ImageType.ANIMATED_AVIF;
                }
                if (iOooO00o2 == 1635150182) {
                    z = true;
                }
                i2++;
                i3 -= 4;
            }
        }
        return z ? ImageHeaderParser.ImageType.AVIF : ImageHeaderParser.ImageType.UNKNOWN;
    }
}
