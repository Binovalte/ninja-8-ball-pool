package com.ninja.engine;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.ooOOoo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4592ooOOoo0O {

    /* JADX INFO: renamed from: com.ninja.engine.ooOOoo0O$OooO0Oo, reason: case insensitive filesystem */
    public static final class C4593OooO0Oo implements InterfaceC4592ooOOoo0O {
        public final com.bumptech.glide.load.data.OooO0OO OooO00o;
        public final InterfaceC2573o00oooOO OooO0O0;
        public final List<ImageHeaderParser> OooO0OO;

        public C4593OooO0Oo(InputStream inputStream, List<ImageHeaderParser> list, InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
            this.OooO0O0 = (InterfaceC2573o00oooOO) C1760hh.OooO0o0(interfaceC2573o00oooOO);
            this.OooO0OO = (List) C1760hh.OooO0o0(list);
            this.OooO00o = new com.bumptech.glide.load.data.OooO0OO(inputStream, interfaceC2573o00oooOO);
        }

        @Override // com.ninja.engine.InterfaceC4592ooOOoo0O
        public int OooO00o() throws IOException {
            return com.bumptech.glide.load.OooO00o.OooO0O0(this.OooO0OO, this.OooO00o.OooO0OO(), this.OooO0O0);
        }

        @Override // com.ninja.engine.InterfaceC4592ooOOoo0O
        @InterfaceC0711Ka
        public Bitmap OooO0O0(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeStream(this.OooO00o.OooO0OO(), null, options);
        }

        @Override // com.ninja.engine.InterfaceC4592ooOOoo0O
        public void OooO0OO() {
            this.OooO00o.OooO00o();
        }

        @Override // com.ninja.engine.InterfaceC4592ooOOoo0O
        public ImageHeaderParser.ImageType OooO0Oo() throws IOException {
            return com.bumptech.glide.load.OooO00o.OooO0o(this.OooO0OO, this.OooO00o.OooO0OO(), this.OooO0O0);
        }
    }

    int OooO00o() throws IOException;

    @InterfaceC0711Ka
    Bitmap OooO0O0(BitmapFactory.Options options) throws IOException;

    void OooO0OO();

    ImageHeaderParser.ImageType OooO0Oo() throws IOException;

    /* JADX INFO: renamed from: com.ninja.engine.ooOOoo0O$OooO00o */
    public static final class OooO00o implements InterfaceC4592ooOOoo0O {
        public final byte[] OooO00o;
        public final List<ImageHeaderParser> OooO0O0;
        public final InterfaceC2573o00oooOO OooO0OO;

        public OooO00o(byte[] bArr, List<ImageHeaderParser> list, InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
            this.OooO00o = bArr;
            this.OooO0O0 = list;
            this.OooO0OO = interfaceC2573o00oooOO;
        }

        @Override // com.ninja.engine.InterfaceC4592ooOOoo0O
        public int OooO00o() throws IOException {
            return com.bumptech.glide.load.OooO00o.OooO0OO(this.OooO0O0, ByteBuffer.wrap(this.OooO00o), this.OooO0OO);
        }

        @Override // com.ninja.engine.InterfaceC4592ooOOoo0O
        @InterfaceC0711Ka
        public Bitmap OooO0O0(BitmapFactory.Options options) {
            byte[] bArr = this.OooO00o;
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        }

        @Override // com.ninja.engine.InterfaceC4592ooOOoo0O
        public ImageHeaderParser.ImageType OooO0Oo() throws IOException {
            return com.bumptech.glide.load.OooO00o.OooO0oO(this.OooO0O0, ByteBuffer.wrap(this.OooO00o));
        }

        @Override // com.ninja.engine.InterfaceC4592ooOOoo0O
        public void OooO0OO() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOOoo0O$OooO0O0 */
    public static final class OooO0O0 implements InterfaceC4592ooOOoo0O {
        public final ByteBuffer OooO00o;
        public final List<ImageHeaderParser> OooO0O0;
        public final InterfaceC2573o00oooOO OooO0OO;

        public OooO0O0(ByteBuffer byteBuffer, List<ImageHeaderParser> list, InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
            this.OooO00o = byteBuffer;
            this.OooO0O0 = list;
            this.OooO0OO = interfaceC2573o00oooOO;
        }

        @Override // com.ninja.engine.InterfaceC4592ooOOoo0O
        public int OooO00o() throws IOException {
            return com.bumptech.glide.load.OooO00o.OooO0OO(this.OooO0O0, C2832o0OoOo.OooO0Oo(this.OooO00o), this.OooO0OO);
        }

        @Override // com.ninja.engine.InterfaceC4592ooOOoo0O
        @InterfaceC0711Ka
        public Bitmap OooO0O0(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(OooO0o0(), null, options);
        }

        @Override // com.ninja.engine.InterfaceC4592ooOOoo0O
        public ImageHeaderParser.ImageType OooO0Oo() throws IOException {
            return com.bumptech.glide.load.OooO00o.OooO0oO(this.OooO0O0, C2832o0OoOo.OooO0Oo(this.OooO00o));
        }

        public final InputStream OooO0o0() {
            return C2832o0OoOo.OooO0oO(C2832o0OoOo.OooO0Oo(this.OooO00o));
        }

        @Override // com.ninja.engine.InterfaceC4592ooOOoo0O
        public void OooO0OO() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOOoo0O$OooO0OO */
    public static final class OooO0OO implements InterfaceC4592ooOOoo0O {
        public final File OooO00o;
        public final List<ImageHeaderParser> OooO0O0;
        public final InterfaceC2573o00oooOO OooO0OO;

        public OooO0OO(File file, List<ImageHeaderParser> list, InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
            this.OooO00o = file;
            this.OooO0O0 = list;
            this.OooO0OO = interfaceC2573o00oooOO;
        }

        @Override // com.ninja.engine.InterfaceC4592ooOOoo0O
        public int OooO00o() throws Throwable {
            C1634fl c1634fl;
            Throwable th;
            try {
                c1634fl = new C1634fl(new FileInputStream(this.OooO00o), this.OooO0OO);
                try {
                    int iOooO0O0 = com.bumptech.glide.load.OooO00o.OooO0O0(this.OooO0O0, c1634fl, this.OooO0OO);
                    try {
                        c1634fl.close();
                    } catch (IOException unused) {
                    }
                    return iOooO0O0;
                } catch (Throwable th2) {
                    th = th2;
                    if (c1634fl != null) {
                        try {
                            c1634fl.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                c1634fl = null;
                th = th3;
            }
        }

        @Override // com.ninja.engine.InterfaceC4592ooOOoo0O
        @InterfaceC0711Ka
        public Bitmap OooO0O0(BitmapFactory.Options options) throws Throwable {
            C1634fl c1634fl = null;
            try {
                C1634fl c1634fl2 = new C1634fl(new FileInputStream(this.OooO00o), this.OooO0OO);
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(c1634fl2, null, options);
                    try {
                        c1634fl2.close();
                    } catch (IOException unused) {
                    }
                    return bitmapDecodeStream;
                } catch (Throwable th) {
                    th = th;
                    c1634fl = c1634fl2;
                    if (c1634fl != null) {
                        try {
                            c1634fl.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // com.ninja.engine.InterfaceC4592ooOOoo0O
        public ImageHeaderParser.ImageType OooO0Oo() throws Throwable {
            C1634fl c1634fl;
            Throwable th;
            try {
                c1634fl = new C1634fl(new FileInputStream(this.OooO00o), this.OooO0OO);
                try {
                    ImageHeaderParser.ImageType imageTypeOooO0o = com.bumptech.glide.load.OooO00o.OooO0o(this.OooO0O0, c1634fl, this.OooO0OO);
                    try {
                        c1634fl.close();
                    } catch (IOException unused) {
                    }
                    return imageTypeOooO0o;
                } catch (Throwable th2) {
                    th = th2;
                    if (c1634fl != null) {
                        try {
                            c1634fl.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                c1634fl = null;
                th = th3;
            }
        }

        @Override // com.ninja.engine.InterfaceC4592ooOOoo0O
        public void OooO0OO() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOOoo0O$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1300am(21)
    public static final class C4594OooO0o0 implements InterfaceC4592ooOOoo0O {
        public final InterfaceC2573o00oooOO OooO00o;
        public final List<ImageHeaderParser> OooO0O0;
        public final ParcelFileDescriptorRewinder OooO0OO;

        public C4594OooO0o0(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
            this.OooO00o = (InterfaceC2573o00oooOO) C1760hh.OooO0o0(interfaceC2573o00oooOO);
            this.OooO0O0 = (List) C1760hh.OooO0o0(list);
            this.OooO0OO = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.ninja.engine.InterfaceC4592ooOOoo0O
        public int OooO00o() throws IOException {
            return com.bumptech.glide.load.OooO00o.OooO00o(this.OooO0O0, this.OooO0OO, this.OooO00o);
        }

        @Override // com.ninja.engine.InterfaceC4592ooOOoo0O
        @InterfaceC0711Ka
        public Bitmap OooO0O0(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeFileDescriptor(this.OooO0OO.OooO0OO().getFileDescriptor(), null, options);
        }

        @Override // com.ninja.engine.InterfaceC4592ooOOoo0O
        public ImageHeaderParser.ImageType OooO0Oo() throws IOException {
            return com.bumptech.glide.load.OooO00o.OooO0o0(this.OooO0O0, this.OooO0OO, this.OooO00o);
        }

        @Override // com.ninja.engine.InterfaceC4592ooOOoo0O
        public void OooO0OO() {
        }
    }
}
