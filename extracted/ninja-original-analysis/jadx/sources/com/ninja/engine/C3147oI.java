package com.ninja.engine;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.integration.webp.WebpBitmapFactory;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* JADX INFO: renamed from: com.ninja.engine.oI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3147oI {
    public static final String OooO0o0 = "WebpDownsampler";
    public static final int OooOO0 = 10485760;
    public static final int OooOO0O = 1000000000;
    public final InterfaceC2734o0OOOo0 OooO00o;
    public final DisplayMetrics OooO0O0;
    public final InterfaceC2573o00oooOO OooO0OO;
    public final List<ImageHeaderParser> OooO0Oo;
    public static final C5293uc<Boolean> OooO0o = C5293uc.OooO0oO("com.bumptech.glide.integration.webp.decoder.WebpDownsampler.DisableDecoder", Boolean.FALSE);
    public static final C5293uc<Boolean> OooO0oO = C5293uc.OooO0oO("com.bumptech.glide.integration.webp.decoder.WebpDownsampler.SystemDecoder", Boolean.TRUE);
    public static final C3587oOOOO.OooO0O0 OooO0oo = new OooO00o();
    public static final Queue<BitmapFactory.Options> OooO = C1465dF.OooO0oO(0);

    public C3147oI(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
        this.OooO0Oo = list;
        this.OooO0O0 = (DisplayMetrics) C1760hh.OooO0o0(displayMetrics);
        this.OooO00o = (InterfaceC2734o0OOOo0) C1760hh.OooO0o0(interfaceC2734o0OOOo0);
        this.OooO0OO = (InterfaceC2573o00oooOO) C1760hh.OooO0o0(interfaceC2573o00oooOO);
    }

    public static synchronized BitmapFactory.Options OooO() {
        BitmapFactory.Options optionsPoll;
        Queue<BitmapFactory.Options> queue = OooO;
        synchronized (queue) {
            optionsPoll = queue.poll();
        }
        if (optionsPoll == null) {
            optionsPoll = new BitmapFactory.Options();
            OooOOo(optionsPoll);
        }
        return optionsPoll;
    }

    public static int OooO00o(double d) {
        int iOooOOoo = OooOOoo(1.0E9d * d);
        return OooOOoo((d / ((double) (iOooOOoo / 1.0E9f))) * ((double) iOooOOoo));
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d2  */
    public static void OooO0OO(ImageHeaderParser.ImageType imageType, InputStream inputStream, C3587oOOOO.OooO0O0 oooO0O0, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, AbstractC3591oOOOO0Oo abstractC3591oOOOO0Oo, int i, int i2, int i3, int i4, int i5, BitmapFactory.Options options) throws IOException {
        int iFloor;
        int iFloor2;
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        float fOooO0O0 = (i == 90 || i == 270) ? abstractC3591oOOOO0Oo.OooO0O0(i3, i2, i4, i5) : abstractC3591oOOOO0Oo.OooO0O0(i2, i3, i4, i5);
        if (fOooO0O0 <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fOooO0O0 + " from: " + abstractC3591oOOOO0Oo + ", source: [" + i2 + "x" + i3 + "], target: [" + i4 + "x" + i5 + "]");
        }
        AbstractC3591oOOOO0Oo.EnumC3594OooO0oO enumC3594OooO0oOOooO00o = abstractC3591oOOOO0Oo.OooO00o(i2, i3, i4, i5);
        if (enumC3594OooO0oOOooO00o == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f = i2;
        float f2 = i3;
        int iOooOOoo = i2 / OooOOoo(fOooO0O0 * f);
        int iOooOOoo2 = i3 / OooOOoo(fOooO0O0 * f2);
        AbstractC3591oOOOO0Oo.EnumC3594OooO0oO enumC3594OooO0oO = AbstractC3591oOOOO0Oo.EnumC3594OooO0oO.MEMORY;
        int iMax = Math.max(1, Integer.highestOneBit(enumC3594OooO0oOOooO00o == enumC3594OooO0oO ? Math.max(iOooOOoo, iOooOOoo2) : Math.min(iOooOOoo, iOooOOoo2)));
        if (enumC3594OooO0oOOooO00o == enumC3594OooO0oO && iMax < 1.0f / fOooO0O0) {
            iMax <<= 1;
        }
        options.inSampleSize = iMax;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(iMax, 8);
            iFloor = (int) Math.ceil(f / fMin);
            iFloor2 = (int) Math.ceil(f2 / fMin);
            int i6 = iMax / 8;
            if (i6 > 0) {
                iFloor /= i6;
                iFloor2 /= i6;
            }
        } else if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
            float f3 = iMax;
            iFloor = (int) Math.floor(f / f3);
            iFloor2 = (int) Math.floor(f2 / f3);
        } else if (imageType == ImageHeaderParser.ImageType.WEBP || imageType == ImageHeaderParser.ImageType.WEBP_A) {
            if (Build.VERSION.SDK_INT >= 24) {
                float f4 = iMax;
                iFloor = Math.round(f / f4);
                iFloor2 = Math.round(f2 / f4);
            } else {
                float f5 = iMax;
                iFloor = (int) Math.floor(f / f5);
                iFloor2 = (int) Math.floor(f2 / f5);
            }
        } else if (i2 % iMax == 0 && i3 % iMax == 0) {
            iFloor = i2 / iMax;
            iFloor2 = i3 / iMax;
        } else {
            int[] iArrOooOO0 = OooOO0(inputStream, options, oooO0O0, interfaceC2734o0OOOo0);
            iFloor = iArrOooOO0[0];
            iFloor2 = iArrOooOO0[1];
        }
        double dOooO0O0 = abstractC3591oOOOO0Oo.OooO0O0(iFloor, iFloor2, i4, i5);
        options.inTargetDensity = OooO00o(dOooO0O0);
        options.inDensity = 1000000000;
        if (OooOOO(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = 0;
            options.inDensity = 0;
        }
        if (Log.isLoggable(OooO0o0, 2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculate scaling, source: [");
            sb.append(i2);
            sb.append("x");
            sb.append(i3);
            sb.append("], target: [");
            sb.append(i4);
            sb.append("x");
            sb.append(i5);
            sb.append("], power of two scaled: [");
            sb.append(iFloor);
            sb.append("x");
            sb.append(iFloor2);
            sb.append("], exact scale factor: ");
            sb.append(fOooO0O0);
            sb.append(", power of 2 sample size: ");
            sb.append(iMax);
            sb.append(", adjusted scale factor: ");
            sb.append(dOooO0O0);
            sb.append(", target density: ");
            sb.append(options.inTargetDensity);
            sb.append(", density: ");
            sb.append(options.inDensity);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap OooO0oO(InputStream inputStream, BitmapFactory.Options options, C3587oOOOO.OooO0O0 oooO0O0, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0) throws IOException {
        if (options.inJustDecodeBounds) {
            inputStream.mark(OooOO0);
        } else {
            oooO0O0.OooO00o();
        }
        int i = options.outWidth;
        int i2 = options.outHeight;
        String str = options.outMimeType;
        IA.OooO().lock();
        try {
            try {
                Bitmap bitmapDecodeStream = WebpBitmapFactory.decodeStream(inputStream, null, options);
                IA.OooO().unlock();
                if (options.inJustDecodeBounds) {
                    inputStream.reset();
                }
                return bitmapDecodeStream;
            } catch (IllegalArgumentException e) {
                IOException iOExceptionOooOOOo = OooOOOo(e, i, i2, str, options);
                Log.isLoggable(OooO0o0, 3);
                if (options.inBitmap == null) {
                    throw iOExceptionOooOOOo;
                }
                try {
                    inputStream.reset();
                    interfaceC2734o0OOOo0.OooO0Oo(options.inBitmap);
                    options.inBitmap = null;
                    Bitmap bitmapOooO0oO = OooO0oO(inputStream, options, oooO0O0, interfaceC2734o0OOOo0);
                    IA.OooO().unlock();
                    return bitmapOooO0oO;
                } catch (IOException unused) {
                    throw iOExceptionOooOOOo;
                }
            }
        } catch (Throwable th) {
            IA.OooO().unlock();
            throw th;
        }
    }

    @InterfaceC0711Ka
    @TargetApi(19)
    public static String OooO0oo(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + C5333v7.OooO0Oo);
    }

    public static int[] OooOO0(InputStream inputStream, BitmapFactory.Options options, C3587oOOOO.OooO0O0 oooO0O0, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0) throws IOException {
        options.inJustDecodeBounds = true;
        OooO0oO(inputStream, options, oooO0O0, interfaceC2734o0OOOo0);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    public static String OooOO0O(BitmapFactory.Options options) {
        return OooO0oo(options.inBitmap);
    }

    public static boolean OooOOO(BitmapFactory.Options options) {
        int i;
        int i2 = options.inTargetDensity;
        return i2 > 0 && (i = options.inDensity) > 0 && i2 != i;
    }

    public static void OooOOOO(int i, int i2, String str, BitmapFactory.Options options, Bitmap bitmap, int i3, int i4, long j) {
        StringBuilder sb = new StringBuilder();
        sb.append("Decoded ");
        sb.append(OooO0oo(bitmap));
        sb.append(" from [");
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        sb.append("] ");
        sb.append(str);
        sb.append(" with inBitmap ");
        sb.append(OooOO0O(options));
        sb.append(" for [");
        sb.append(i3);
        sb.append("x");
        sb.append(i4);
        sb.append("], sample size: ");
        sb.append(options.inSampleSize);
        sb.append(", density: ");
        sb.append(options.inDensity);
        sb.append(", target density: ");
        sb.append(options.inTargetDensity);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        sb.append(", duration: ");
        sb.append(C4699ooo00O0.OooO00o(j));
    }

    public static IOException OooOOOo(IllegalArgumentException illegalArgumentException, int i, int i2, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i + ", outHeight: " + i2 + ", outMimeType: " + str + ", inBitmap: " + OooOO0O(options), illegalArgumentException);
    }

    public static void OooOOo(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public static void OooOOo0(BitmapFactory.Options options) {
        OooOOo(options);
        Queue<BitmapFactory.Options> queue = OooO;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    public static int OooOOoo(double d) {
        return (int) (d + 0.5d);
    }

    @TargetApi(26)
    public static void OooOo00(BitmapFactory.Options options, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, int i, int i2) {
        if (Build.VERSION.SDK_INT < 26 || options.inPreferredConfig != Bitmap.Config.HARDWARE) {
            options.inBitmap = interfaceC2734o0OOOo0.OooO0oO(i, i2, options.inPreferredConfig);
        }
    }

    public final void OooO0O0(InputStream inputStream, EnumC3454oO0ooooo enumC3454oO0ooooo, boolean z, boolean z2, BitmapFactory.Options options, int i, int i2) throws IOException {
        boolean zHasAlpha;
        if (enumC3454oO0ooooo == EnumC3454oO0ooooo.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = com.bumptech.glide.load.OooO00o.OooO0o(this.OooO0Oo, inputStream, this.OooO0OO).hasAlpha();
        } catch (IOException unused) {
            if (Log.isLoggable(OooO0o0, 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Cannot determine whether the image has alpha or not from header, format ");
                sb.append(enumC3454oO0ooooo);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_4444 || config == Bitmap.Config.ALPHA_8) {
            options.inDither = true;
        }
    }

    public InterfaceC5371vm<Bitmap> OooO0Oo(InputStream inputStream, int i, int i2, C0466Bc c0466Bc) throws IOException {
        return OooO0o0(inputStream, i, i2, c0466Bc, OooO0oo);
    }

    public final Bitmap OooO0o(InputStream inputStream, BitmapFactory.Options options, AbstractC3591oOOOO0Oo abstractC3591oOOOO0Oo, EnumC3454oO0ooooo enumC3454oO0ooooo, boolean z, int i, int i2, boolean z2, C3587oOOOO.OooO0O0 oooO0O0) throws IOException {
        int iRound;
        int iRound2;
        long jOooO0O0 = C4699ooo00O0.OooO0O0();
        int[] iArrOooOO0 = OooOO0(inputStream, options, oooO0O0, this.OooO00o);
        int i3 = iArrOooOO0[0];
        int i4 = iArrOooOO0[1];
        String str = options.outMimeType;
        boolean z3 = (i3 == -1 || i4 == -1) ? false : z;
        int iOooO0O0 = com.bumptech.glide.load.OooO00o.OooO0O0(this.OooO0Oo, inputStream, this.OooO0OO);
        int iOooOO0 = IA.OooOO0(iOooO0O0);
        boolean zOooOOO0 = IA.OooOOO0(iOooO0O0);
        int i5 = i == Integer.MIN_VALUE ? i3 : i;
        int i6 = i2 == Integer.MIN_VALUE ? i4 : i2;
        ImageHeaderParser.ImageType imageTypeOooO0o = com.bumptech.glide.load.OooO00o.OooO0o(this.OooO0Oo, inputStream, this.OooO0OO);
        OooO0OO(imageTypeOooO0o, inputStream, oooO0O0, this.OooO00o, abstractC3591oOOOO0Oo, iOooOO0, i3, i4, i5, i6, options);
        OooO0O0(inputStream, enumC3454oO0ooooo, z3, zOooOOO0, options, i5, i6);
        if (OooOo0(imageTypeOooO0o)) {
            if (z2) {
                iRound = i5;
                iRound2 = i6;
            } else {
                float f = OooOOO(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i7 = options.inSampleSize;
                float f2 = i7;
                int iCeil = (int) Math.ceil(i3 / f2);
                int iCeil2 = (int) Math.ceil(i4 / f2);
                iRound = Math.round(iCeil * f);
                iRound2 = Math.round(iCeil2 * f);
                if (Log.isLoggable(OooO0o0, 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Calculated target [");
                    sb.append(iRound);
                    sb.append("x");
                    sb.append(iRound2);
                    sb.append("] for source [");
                    sb.append(i3);
                    sb.append("x");
                    sb.append(i4);
                    sb.append("], sampleSize: ");
                    sb.append(i7);
                    sb.append(", targetDensity: ");
                    sb.append(options.inTargetDensity);
                    sb.append(", density: ");
                    sb.append(options.inDensity);
                    sb.append(", density multiplier: ");
                    sb.append(f);
                }
            }
            if (iRound > 0 && iRound2 > 0) {
                OooOo00(options, this.OooO00o, iRound, iRound2);
            }
        }
        Bitmap bitmapOooO0oO = OooO0oO(inputStream, options, oooO0O0, this.OooO00o);
        oooO0O0.OooO0O0(this.OooO00o, bitmapOooO0oO);
        if (Log.isLoggable(OooO0o0, 2)) {
            OooOOOO(i3, i4, str, options, bitmapOooO0oO, i, i2, jOooO0O0);
        }
        if (bitmapOooO0oO == null) {
            return null;
        }
        bitmapOooO0oO.setDensity(this.OooO0O0.densityDpi);
        Bitmap bitmapOooOOOO = IA.OooOOOO(this.OooO00o, bitmapOooO0oO, iOooO0O0);
        if (bitmapOooO0oO.equals(bitmapOooOOOO)) {
            return bitmapOooOOOO;
        }
        this.OooO00o.OooO0Oo(bitmapOooO0oO);
        return bitmapOooOOOO;
    }

    public InterfaceC5371vm<Bitmap> OooO0o0(InputStream inputStream, int i, int i2, C0466Bc c0466Bc, C3587oOOOO.OooO0O0 oooO0O0) throws IOException {
        C1760hh.OooO0O0(inputStream.markSupported(), "You must provide an InputStream that supports mark()");
        byte[] bArr = (byte[]) this.OooO0OO.OooO0o(65536, byte[].class);
        BitmapFactory.Options optionsOooO = OooO();
        optionsOooO.inTempStorage = bArr;
        EnumC3454oO0ooooo enumC3454oO0ooooo = (EnumC3454oO0ooooo) c0466Bc.OooO0OO(C3587oOOOO.OooO0oO);
        AbstractC3591oOOOO0Oo abstractC3591oOOOO0Oo = (AbstractC3591oOOOO0Oo) c0466Bc.OooO0OO(C3587oOOOO.OooO);
        boolean zBooleanValue = ((Boolean) c0466Bc.OooO0OO(C3587oOOOO.OooOO0)).booleanValue();
        C5293uc<Boolean> c5293uc = C3587oOOOO.OooOO0O;
        try {
            return C2739o0OOOoO0.OooO0o0(OooO0o(inputStream, optionsOooO, abstractC3591oOOOO0Oo, enumC3454oO0ooooo, c0466Bc.OooO0OO(c5293uc) != null && ((Boolean) c0466Bc.OooO0OO(c5293uc)).booleanValue(), i, i2, zBooleanValue, oooO0O0), this.OooO00o);
        } finally {
            OooOOo0(optionsOooO);
            this.OooO0OO.OooO0o0(bArr, byte[].class);
        }
    }

    public boolean OooOO0o(InputStream inputStream, C0466Bc c0466Bc) throws IOException {
        if (((Boolean) c0466Bc.OooO0OO(OooO0o)).booleanValue()) {
            return false;
        }
        if (!((Boolean) c0466Bc.OooO0OO(OooO0oO)).booleanValue()) {
            return com.bumptech.glide.integration.webp.OooO00o.OooO(com.bumptech.glide.integration.webp.OooO00o.OooO0O0(inputStream, this.OooO0OO));
        }
        if (com.bumptech.glide.integration.webp.OooO00o.OooOO0O) {
            return false;
        }
        com.bumptech.glide.integration.webp.OooO00o.EnumC0352OooO0o0 enumC0352OooO0o0OooO0O0 = com.bumptech.glide.integration.webp.OooO00o.OooO0O0(inputStream, this.OooO0OO);
        return com.bumptech.glide.integration.webp.OooO00o.OooO(enumC0352OooO0o0OooO0O0) && enumC0352OooO0o0OooO0O0 != com.bumptech.glide.integration.webp.OooO00o.EnumC0352OooO0o0.WEBP_SIMPLE;
    }

    public boolean OooOOO0(ByteBuffer byteBuffer, C0466Bc c0466Bc) throws IOException {
        if (((Boolean) c0466Bc.OooO0OO(OooO0o)).booleanValue()) {
            return false;
        }
        if (!((Boolean) c0466Bc.OooO0OO(OooO0oO)).booleanValue()) {
            return com.bumptech.glide.integration.webp.OooO00o.OooO(com.bumptech.glide.integration.webp.OooO00o.OooO0OO(byteBuffer));
        }
        if (com.bumptech.glide.integration.webp.OooO00o.OooOO0O) {
            return false;
        }
        com.bumptech.glide.integration.webp.OooO00o.EnumC0352OooO0o0 enumC0352OooO0o0OooO0OO = com.bumptech.glide.integration.webp.OooO00o.OooO0OO(byteBuffer);
        return com.bumptech.glide.integration.webp.OooO00o.OooO(enumC0352OooO0o0OooO0OO) && enumC0352OooO0o0OooO0OO != com.bumptech.glide.integration.webp.OooO00o.EnumC0352OooO0o0.WEBP_SIMPLE;
    }

    public final boolean OooOo0(ImageHeaderParser.ImageType imageType) throws IOException {
        return true;
    }

    /* JADX INFO: renamed from: com.ninja.engine.oI$OooO00o */
    public static class OooO00o implements C3587oOOOO.OooO0O0 {
        @Override // com.ninja.engine.C3587oOOOO.OooO0O0
        public void OooO00o() {
        }

        @Override // com.ninja.engine.C3587oOOOO.OooO0O0
        public void OooO0O0(InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, Bitmap bitmap) throws IOException {
        }
    }
}
