package com.bumptech.glide.load;

import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.ninja.engine.C1634fl;
import com.ninja.engine.C2832o0OoOo;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2573o00oooOO;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class OooO00o {
    public static final int OooO00o = 5242880;

    /* JADX INFO: renamed from: com.bumptech.glide.load.OooO00o$OooO00o, reason: collision with other inner class name */
    public class C0041OooO00o implements InterfaceC0356OooO0oo {
        public final /* synthetic */ InputStream OooO00o;

        public C0041OooO00o(InputStream inputStream) {
            this.OooO00o = inputStream;
        }

        @Override // com.bumptech.glide.load.OooO00o.InterfaceC0356OooO0oo
        public ImageHeaderParser.ImageType OooO00o(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.OooO0OO(this.OooO00o);
            } finally {
                this.OooO00o.reset();
            }
        }
    }

    public class OooO0O0 implements InterfaceC0356OooO0oo {
        public final /* synthetic */ ByteBuffer OooO00o;

        public OooO0O0(ByteBuffer byteBuffer) {
            this.OooO00o = byteBuffer;
        }

        @Override // com.bumptech.glide.load.OooO00o.InterfaceC0356OooO0oo
        public ImageHeaderParser.ImageType OooO00o(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.OooO00o(this.OooO00o);
            } finally {
                C2832o0OoOo.OooO0Oo(this.OooO00o);
            }
        }
    }

    public class OooO0OO implements InterfaceC0356OooO0oo {
        public final /* synthetic */ ParcelFileDescriptorRewinder OooO00o;
        public final /* synthetic */ InterfaceC2573o00oooOO OooO0O0;

        public OooO0OO(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
            this.OooO00o = parcelFileDescriptorRewinder;
            this.OooO0O0 = interfaceC2573o00oooOO;
        }

        @Override // com.bumptech.glide.load.OooO00o.InterfaceC0356OooO0oo
        public ImageHeaderParser.ImageType OooO00o(ImageHeaderParser imageHeaderParser) throws Throwable {
            C1634fl c1634fl = null;
            try {
                C1634fl c1634fl2 = new C1634fl(new FileInputStream(this.OooO00o.OooO0OO().getFileDescriptor()), this.OooO0O0);
                try {
                    ImageHeaderParser.ImageType imageTypeOooO0OO = imageHeaderParser.OooO0OO(c1634fl2);
                    c1634fl2.OooO0OO();
                    this.OooO00o.OooO0OO();
                    return imageTypeOooO0OO;
                } catch (Throwable th) {
                    th = th;
                    c1634fl = c1634fl2;
                    if (c1634fl != null) {
                        c1634fl.OooO0OO();
                    }
                    this.OooO00o.OooO0OO();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.OooO00o$OooO0Oo, reason: case insensitive filesystem */
    public class C0353OooO0Oo implements InterfaceC0355OooO0oO {
        public final /* synthetic */ ByteBuffer OooO00o;
        public final /* synthetic */ InterfaceC2573o00oooOO OooO0O0;

        public C0353OooO0Oo(ByteBuffer byteBuffer, InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
            this.OooO00o = byteBuffer;
            this.OooO0O0 = interfaceC2573o00oooOO;
        }

        @Override // com.bumptech.glide.load.OooO00o.InterfaceC0355OooO0oO
        public int OooO00o(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.OooO0Oo(this.OooO00o, this.OooO0O0);
            } finally {
                C2832o0OoOo.OooO0Oo(this.OooO00o);
            }
        }
    }

    public class OooO0o implements InterfaceC0355OooO0oO {
        public final /* synthetic */ ParcelFileDescriptorRewinder OooO00o;
        public final /* synthetic */ InterfaceC2573o00oooOO OooO0O0;

        public OooO0o(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
            this.OooO00o = parcelFileDescriptorRewinder;
            this.OooO0O0 = interfaceC2573o00oooOO;
        }

        @Override // com.bumptech.glide.load.OooO00o.InterfaceC0355OooO0oO
        public int OooO00o(ImageHeaderParser imageHeaderParser) throws Throwable {
            C1634fl c1634fl = null;
            try {
                C1634fl c1634fl2 = new C1634fl(new FileInputStream(this.OooO00o.OooO0OO().getFileDescriptor()), this.OooO0O0);
                try {
                    int iOooO0O0 = imageHeaderParser.OooO0O0(c1634fl2, this.OooO0O0);
                    c1634fl2.OooO0OO();
                    this.OooO00o.OooO0OO();
                    return iOooO0O0;
                } catch (Throwable th) {
                    th = th;
                    c1634fl = c1634fl2;
                    if (c1634fl != null) {
                        c1634fl.OooO0OO();
                    }
                    this.OooO00o.OooO0OO();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.OooO00o$OooO0o0, reason: case insensitive filesystem */
    public class C0354OooO0o0 implements InterfaceC0355OooO0oO {
        public final /* synthetic */ InputStream OooO00o;
        public final /* synthetic */ InterfaceC2573o00oooOO OooO0O0;

        public C0354OooO0o0(InputStream inputStream, InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
            this.OooO00o = inputStream;
            this.OooO0O0 = interfaceC2573o00oooOO;
        }

        @Override // com.bumptech.glide.load.OooO00o.InterfaceC0355OooO0oO
        public int OooO00o(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.OooO0O0(this.OooO00o, this.OooO0O0);
            } finally {
                this.OooO00o.reset();
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.OooO00o$OooO0oO, reason: case insensitive filesystem */
    public interface InterfaceC0355OooO0oO {
        int OooO00o(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.OooO00o$OooO0oo, reason: case insensitive filesystem */
    public interface InterfaceC0356OooO0oo {
        ImageHeaderParser.ImageType OooO00o(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    @InterfaceC1300am(21)
    public static int OooO00o(@InterfaceC1485da List<ImageHeaderParser> list, @InterfaceC1485da ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, @InterfaceC1485da InterfaceC2573o00oooOO interfaceC2573o00oooOO) throws IOException {
        return OooO0Oo(list, new OooO0o(parcelFileDescriptorRewinder, interfaceC2573o00oooOO));
    }

    public static int OooO0O0(@InterfaceC1485da List<ImageHeaderParser> list, @InterfaceC0711Ka InputStream inputStream, @InterfaceC1485da InterfaceC2573o00oooOO interfaceC2573o00oooOO) throws IOException {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C1634fl(inputStream, interfaceC2573o00oooOO);
        }
        inputStream.mark(5242880);
        return OooO0Oo(list, new C0354OooO0o0(inputStream, interfaceC2573o00oooOO));
    }

    public static int OooO0OO(@InterfaceC1485da List<ImageHeaderParser> list, @InterfaceC0711Ka ByteBuffer byteBuffer, @InterfaceC1485da InterfaceC2573o00oooOO interfaceC2573o00oooOO) throws IOException {
        if (byteBuffer == null) {
            return -1;
        }
        return OooO0Oo(list, new C0353OooO0Oo(byteBuffer, interfaceC2573o00oooOO));
    }

    public static int OooO0Oo(@InterfaceC1485da List<ImageHeaderParser> list, InterfaceC0355OooO0oO interfaceC0355OooO0oO) throws IOException {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int iOooO00o = interfaceC0355OooO0oO.OooO00o(list.get(i));
            if (iOooO00o != -1) {
                return iOooO00o;
            }
        }
        return -1;
    }

    @InterfaceC1485da
    public static ImageHeaderParser.ImageType OooO0o(@InterfaceC1485da List<ImageHeaderParser> list, @InterfaceC0711Ka InputStream inputStream, @InterfaceC1485da InterfaceC2573o00oooOO interfaceC2573o00oooOO) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C1634fl(inputStream, interfaceC2573o00oooOO);
        }
        inputStream.mark(5242880);
        return OooO0oo(list, new C0041OooO00o(inputStream));
    }

    @InterfaceC1300am(21)
    @InterfaceC1485da
    public static ImageHeaderParser.ImageType OooO0o0(@InterfaceC1485da List<ImageHeaderParser> list, @InterfaceC1485da ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, @InterfaceC1485da InterfaceC2573o00oooOO interfaceC2573o00oooOO) throws IOException {
        return OooO0oo(list, new OooO0OO(parcelFileDescriptorRewinder, interfaceC2573o00oooOO));
    }

    @InterfaceC1485da
    public static ImageHeaderParser.ImageType OooO0oO(@InterfaceC1485da List<ImageHeaderParser> list, @InterfaceC0711Ka ByteBuffer byteBuffer) throws IOException {
        return byteBuffer == null ? ImageHeaderParser.ImageType.UNKNOWN : OooO0oo(list, new OooO0O0(byteBuffer));
    }

    @InterfaceC1485da
    public static ImageHeaderParser.ImageType OooO0oo(@InterfaceC1485da List<ImageHeaderParser> list, InterfaceC0356OooO0oo interfaceC0356OooO0oo) throws IOException {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ImageHeaderParser.ImageType imageTypeOooO00o = interfaceC0356OooO0oo.OooO00o(list.get(i));
            if (imageTypeOooO00o != ImageHeaderParser.ImageType.UNKNOWN) {
                return imageTypeOooO00o;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
