package com.ninja.engine;

import android.annotation.TargetApi;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaDataSource;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.dG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1466dG<T> implements InterfaceC0478Bm<T, Bitmap> {
    public static final String OooO0Oo = "VideoDecoder";

    @PH
    public static final int OooO0o = 2;
    public static final long OooO0o0 = -1;
    public static final String OooOO0O = "video/webm";
    public final InterfaceC1468OooO0o0<T> OooO00o;
    public final InterfaceC2734o0OOOo0 OooO0O0;
    public final OooO0o OooO0OO;
    public static final C5293uc<Long> OooO0oO = C5293uc.OooO0O0("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new OooO00o());
    public static final C5293uc<Integer> OooO0oo = C5293uc.OooO0O0("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new OooO0O0());
    public static final OooO0o OooO = new OooO0o();
    public static final List<String> OooOO0 = Collections.unmodifiableList(Arrays.asList("TP1A", "TD1A.220804.031"));

    /* JADX INFO: renamed from: com.ninja.engine.dG$OooO00o */
    public class OooO00o implements C5293uc.OooO0O0<Long> {
        public final ByteBuffer OooO00o = ByteBuffer.allocate(8);

        @Override // com.ninja.engine.C5293uc.OooO0O0
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void OooO00o(@InterfaceC1485da byte[] bArr, @InterfaceC1485da Long l, @InterfaceC1485da MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.OooO00o) {
                this.OooO00o.position(0);
                messageDigest.update(this.OooO00o.putLong(l.longValue()).array());
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.dG$OooO0O0 */
    public class OooO0O0 implements C5293uc.OooO0O0<Integer> {
        public final ByteBuffer OooO00o = ByteBuffer.allocate(4);

        @Override // com.ninja.engine.C5293uc.OooO0O0
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void OooO00o(@InterfaceC1485da byte[] bArr, @InterfaceC1485da Integer num, @InterfaceC1485da MessageDigest messageDigest) {
            if (num == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.OooO00o) {
                this.OooO00o.position(0);
                messageDigest.update(this.OooO00o.putInt(num.intValue()).array());
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.dG$OooO0OO */
    @InterfaceC1300am(16)
    public static final class OooO0OO implements InterfaceC1468OooO0o0<AssetFileDescriptor> {
        public OooO0OO() {
        }

        @Override // com.ninja.engine.C1466dG.InterfaceC1468OooO0o0
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public void OooO00o(MediaExtractor mediaExtractor, AssetFileDescriptor assetFileDescriptor) throws IOException {
            mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }

        @Override // com.ninja.engine.C1466dG.InterfaceC1468OooO0o0
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public void OooO0O0(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }

        public /* synthetic */ OooO0OO(OooO00o oooO00o) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.dG$OooO0o */
    @PH
    public static class OooO0o {
        public MediaMetadataRetriever OooO00o() {
            return new MediaMetadataRetriever();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.dG$OooO0o0, reason: case insensitive filesystem */
    @PH
    public interface InterfaceC1468OooO0o0<T> {
        @InterfaceC1300am(16)
        void OooO00o(MediaExtractor mediaExtractor, T t) throws IOException;

        void OooO0O0(MediaMetadataRetriever mediaMetadataRetriever, T t);
    }

    /* JADX INFO: renamed from: com.ninja.engine.dG$OooO0oO, reason: case insensitive filesystem */
    public static final class C1469OooO0oO implements InterfaceC1468OooO0o0<ParcelFileDescriptor> {
        @Override // com.ninja.engine.C1466dG.InterfaceC1468OooO0o0
        @InterfaceC1300am(16)
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public void OooO00o(MediaExtractor mediaExtractor, ParcelFileDescriptor parcelFileDescriptor) throws IOException {
            mediaExtractor.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }

        @Override // com.ninja.engine.C1466dG.InterfaceC1468OooO0o0
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public void OooO0O0(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.dG$OooO0oo, reason: case insensitive filesystem */
    public static final class C1470OooO0oo extends RuntimeException {
        public static final long OooOOoo = -2556382523004027815L;

        public C1470OooO0oo() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    public C1466dG(InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, InterfaceC1468OooO0o0<T> interfaceC1468OooO0o0) {
        this(interfaceC2734o0OOOo0, interfaceC1468OooO0o0, OooO);
    }

    @InterfaceC1300am(30)
    public static boolean OooO(MediaMetadataRetriever mediaMetadataRetriever) throws NumberFormatException {
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(36);
        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(35);
        int i = Integer.parseInt(strExtractMetadata);
        return (i == 7 || i == 6) && Integer.parseInt(strExtractMetadata2) == 6;
    }

    @InterfaceC1300am(16)
    public static InterfaceC0478Bm<AssetFileDescriptor, Bitmap> OooO0OO(InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0) {
        return new C1466dG(interfaceC2734o0OOOo0, new OooO0OO(null));
    }

    @InterfaceC1300am(api = 23)
    public static InterfaceC0478Bm<ByteBuffer, Bitmap> OooO0Oo(InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0) {
        return new C1466dG(interfaceC2734o0OOOo0, new C1467OooO0Oo());
    }

    @TargetApi(30)
    public static Bitmap OooO0o0(MediaMetadataRetriever mediaMetadataRetriever, Bitmap bitmap) {
        if (!OooOO0()) {
            return bitmap;
        }
        try {
            if (OooO(mediaMetadataRetriever) && Math.abs(Integer.parseInt(mediaMetadataRetriever.extractMetadata(24))) == 180) {
                Log.isLoggable(OooO0Oo, 3);
                Matrix matrix = new Matrix();
                matrix.postRotate(180.0f, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
                return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            }
        } catch (NumberFormatException unused) {
            Log.isLoggable(OooO0Oo, 3);
        }
        return bitmap;
    }

    public static Bitmap OooO0oO(MediaMetadataRetriever mediaMetadataRetriever, long j, int i) {
        return mediaMetadataRetriever.getFrameAtTime(j, i);
    }

    @InterfaceC0711Ka
    @TargetApi(27)
    public static Bitmap OooO0oo(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, AbstractC3591oOOOO0Oo abstractC3591oOOOO0Oo) {
        try {
            int i4 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int i5 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int i6 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (i6 == 90 || i6 == 270) {
                i5 = i4;
                i4 = i5;
            }
            float fOooO0O0 = abstractC3591oOOOO0Oo.OooO0O0(i4, i5, i2, i3);
            return mediaMetadataRetriever.getScaledFrameAtTime(j, i, Math.round(i4 * fOooO0O0), Math.round(fOooO0O0 * i5));
        } catch (Throwable unused) {
            Log.isLoggable(OooO0Oo, 3);
            return null;
        }
    }

    @PH
    public static boolean OooOO0() {
        if (Build.MODEL.startsWith("Pixel") && Build.VERSION.SDK_INT == 33) {
            return OooOO0O();
        }
        int i = Build.VERSION.SDK_INT;
        return i >= 30 && i < 33;
    }

    public static boolean OooOO0O() {
        Iterator<String> it = OooOO0.iterator();
        while (it.hasNext()) {
            if (Build.ID.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static InterfaceC0478Bm<ParcelFileDescriptor, Bitmap> OooOOO0(InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0) {
        return new C1466dG(interfaceC2734o0OOOo0, new C1469OooO0oO());
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    public InterfaceC5371vm<Bitmap> OooO00o(@InterfaceC1485da T t, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        long jLongValue = ((Long) c0466Bc.OooO0OO(OooO0oO)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + jLongValue);
        }
        Integer num = (Integer) c0466Bc.OooO0OO(OooO0oo);
        if (num == null) {
            num = 2;
        }
        AbstractC3591oOOOO0Oo abstractC3591oOOOO0Oo = (AbstractC3591oOOOO0Oo) c0466Bc.OooO0OO(AbstractC3591oOOOO0Oo.OooO0oo);
        if (abstractC3591oOOOO0Oo == null) {
            abstractC3591oOOOO0Oo = AbstractC3591oOOOO0Oo.OooO0oO;
        }
        AbstractC3591oOOOO0Oo abstractC3591oOOOO0Oo2 = abstractC3591oOOOO0Oo;
        MediaMetadataRetriever mediaMetadataRetrieverOooO00o = this.OooO0OO.OooO00o();
        try {
            this.OooO00o.OooO0O0(mediaMetadataRetrieverOooO00o, t);
            return C2739o0OOOoO0.OooO0o0(OooO0o(t, mediaMetadataRetrieverOooO00o, jLongValue, num.intValue(), i, i2, abstractC3591oOOOO0Oo2), this.OooO0O0);
        } finally {
            if (Build.VERSION.SDK_INT >= 29) {
                mediaMetadataRetrieverOooO00o.release();
            } else {
                mediaMetadataRetrieverOooO00o.release();
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    public boolean OooO0O0(@InterfaceC1485da T t, @InterfaceC1485da C0466Bc c0466Bc) {
        return true;
    }

    @InterfaceC0711Ka
    public final Bitmap OooO0o(@InterfaceC1485da T t, MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, AbstractC3591oOOOO0Oo abstractC3591oOOOO0Oo) {
        if (OooOO0o(t, mediaMetadataRetriever)) {
            throw new IllegalStateException("Cannot decode VP8 video on CrOS.");
        }
        Bitmap bitmapOooO0oo = (Build.VERSION.SDK_INT < 27 || i2 == Integer.MIN_VALUE || i3 == Integer.MIN_VALUE || abstractC3591oOOOO0Oo == AbstractC3591oOOOO0Oo.OooO0o) ? null : OooO0oo(mediaMetadataRetriever, j, i, i2, i3, abstractC3591oOOOO0Oo);
        if (bitmapOooO0oo == null) {
            bitmapOooO0oo = OooO0oO(mediaMetadataRetriever, j, i);
        }
        Bitmap bitmapOooO0o0 = OooO0o0(mediaMetadataRetriever, bitmapOooO0oo);
        if (bitmapOooO0o0 != null) {
            return bitmapOooO0o0;
        }
        throw new C1470OooO0oo();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0056 A[DONT_GENERATE] */
    public final boolean OooOO0o(@InterfaceC1485da T t, MediaMetadataRetriever mediaMetadataRetriever) {
        String str = Build.DEVICE;
        if (str == null || !str.matches(".+_cheets|cheets_.+")) {
            return false;
        }
        MediaExtractor mediaExtractor = null;
        try {
            try {
                if (!OooOO0O.equals(mediaMetadataRetriever.extractMetadata(12))) {
                    return false;
                }
                MediaExtractor mediaExtractor2 = new MediaExtractor();
                try {
                    this.OooO00o.OooO00o(mediaExtractor2, t);
                    int trackCount = mediaExtractor2.getTrackCount();
                    for (int i = 0; i < trackCount; i++) {
                        if ("video/x-vnd.on2.vp8".equals(mediaExtractor2.getTrackFormat(i).getString("mime"))) {
                            mediaExtractor2.release();
                            return true;
                        }
                    }
                    mediaExtractor2.release();
                } catch (Throwable unused) {
                    mediaExtractor = mediaExtractor2;
                    Log.isLoggable(OooO0Oo, 3);
                }
                return false;
            } catch (Throwable unused2) {
            }
            Log.isLoggable(OooO0Oo, 3);
            return false;
        } finally {
            if (mediaExtractor != null) {
                mediaExtractor.release();
            }
        }
    }

    @PH
    public C1466dG(InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, InterfaceC1468OooO0o0<T> interfaceC1468OooO0o0, OooO0o oooO0o) {
        this.OooO0O0 = interfaceC2734o0OOOo0;
        this.OooO00o = interfaceC1468OooO0o0;
        this.OooO0OO = oooO0o;
    }

    /* JADX INFO: renamed from: com.ninja.engine.dG$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(23)
    public static final class C1467OooO0Oo implements InterfaceC1468OooO0o0<ByteBuffer> {
        public final MediaDataSource OooO0OO(ByteBuffer byteBuffer) {
            return new OooO00o(byteBuffer);
        }

        @Override // com.ninja.engine.C1466dG.InterfaceC1468OooO0o0
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public void OooO00o(MediaExtractor mediaExtractor, ByteBuffer byteBuffer) throws IOException {
            mediaExtractor.setDataSource(OooO0OO(byteBuffer));
        }

        @Override // com.ninja.engine.C1466dG.InterfaceC1468OooO0o0
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public void OooO0O0(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
            mediaMetadataRetriever.setDataSource(OooO0OO(byteBuffer));
        }

        /* JADX INFO: renamed from: com.ninja.engine.dG$OooO0Oo$OooO00o */
        public class OooO00o extends MediaDataSource {
            public final /* synthetic */ ByteBuffer OooOOoo;

            public OooO00o(ByteBuffer byteBuffer) {
                this.OooOOoo = byteBuffer;
            }

            @Override // android.media.MediaDataSource
            public long getSize() {
                return this.OooOOoo.limit();
            }

            @Override // android.media.MediaDataSource
            public int readAt(long j, byte[] bArr, int i, int i2) {
                if (j >= this.OooOOoo.limit()) {
                    return -1;
                }
                this.OooOOoo.position((int) j);
                int iMin = Math.min(i2, this.OooOOoo.remaining());
                this.OooOOoo.get(bArr, i, iMin);
                return iMin;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }
        }
    }
}
