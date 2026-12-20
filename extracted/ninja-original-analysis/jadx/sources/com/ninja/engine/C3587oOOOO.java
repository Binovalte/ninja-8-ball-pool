package com.ninja.engine;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.oOOOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3587oOOOO {
    public static final String OooO0o = "Downsampler";
    public static final C5293uc<Boolean> OooOO0;
    public static final C5293uc<Boolean> OooOO0O;
    public static final String OooOO0o = "image/vnd.wap.wbmp";
    public static final Set<String> OooOOO;
    public static final String OooOOO0 = "image/x-ico";
    public static final OooO0O0 OooOOOO;
    public static final Set<ImageHeaderParser.ImageType> OooOOOo;
    public static final Queue<BitmapFactory.Options> OooOOo0;
    public final InterfaceC2734o0OOOo0 OooO00o;
    public final DisplayMetrics OooO0O0;
    public final InterfaceC2573o00oooOO OooO0OO;
    public final List<ImageHeaderParser> OooO0Oo;
    public final C4420ooO00o0O OooO0o0 = C4420ooO00o0O.OooO0OO();
    public static final C5293uc<EnumC3454oO0ooooo> OooO0oO = C5293uc.OooO0oO("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", EnumC3454oO0ooooo.OooOo0);
    public static final C5293uc<EnumC5298uh> OooO0oo = C5293uc.OooO0o("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");

    @Deprecated
    public static final C5293uc<AbstractC3591oOOOO0Oo> OooO = AbstractC3591oOOOO0Oo.OooO0oo;

    /* JADX INFO: renamed from: com.ninja.engine.oOOOO$OooO0O0 */
    public interface OooO0O0 {
        void OooO00o();

        void OooO0O0(InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, Bitmap bitmap) throws IOException;
    }

    static {
        Boolean bool = Boolean.FALSE;
        OooOO0 = C5293uc.OooO0oO("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        OooOO0O = C5293uc.OooO0oO("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        OooOOO = Collections.unmodifiableSet(new HashSet(Arrays.asList(OooOO0o, OooOOO0)));
        OooOOOO = new OooO00o();
        OooOOOo = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        OooOOo0 = C1465dF.OooO0oO(0);
    }

    public C3587oOOOO(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
        this.OooO0Oo = list;
        this.OooO0O0 = (DisplayMetrics) C1760hh.OooO0o0(displayMetrics);
        this.OooO00o = (InterfaceC2734o0OOOo0) C1760hh.OooO0o0(interfaceC2734o0OOOo0);
        this.OooO0OO = (InterfaceC2573o00oooOO) C1760hh.OooO0o0(interfaceC2573o00oooOO);
    }

    public static int OooO00o(double d) {
        int iOooOOOO = OooOOOO(d);
        int iOooOoOO = OooOoOO(((double) iOooOOOO) * d);
        return OooOoOO((d / ((double) (iOooOoOO / iOooOOOO))) * ((double) iOooOoOO));
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c5  */
    public static void OooO0OO(ImageHeaderParser.ImageType imageType, InterfaceC4592ooOOoo0O interfaceC4592ooOOoo0O, OooO0O0 oooO0O0, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, AbstractC3591oOOOO0Oo abstractC3591oOOOO0Oo, int i, int i2, int i3, int i4, int i5, BitmapFactory.Options options) throws IOException {
        int i6;
        int i7;
        int i8;
        int iFloor;
        int iFloor2;
        if (i2 <= 0 || i3 <= 0) {
            if (Log.isLoggable(OooO0o, 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Unable to determine dimensions for: ");
                sb.append(imageType);
                sb.append(" with target [");
                sb.append(i4);
                sb.append("x");
                sb.append(i5);
                sb.append("]");
                return;
            }
            return;
        }
        if (OooOo0(i)) {
            i7 = i2;
            i6 = i3;
        } else {
            i6 = i2;
            i7 = i3;
        }
        float fOooO0O0 = abstractC3591oOOOO0Oo.OooO0O0(i6, i7, i4, i5);
        if (fOooO0O0 <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fOooO0O0 + " from: " + abstractC3591oOOOO0Oo + ", source: [" + i2 + "x" + i3 + "], target: [" + i4 + "x" + i5 + "]");
        }
        AbstractC3591oOOOO0Oo.EnumC3594OooO0oO enumC3594OooO0oOOooO00o = abstractC3591oOOOO0Oo.OooO00o(i6, i7, i4, i5);
        if (enumC3594OooO0oOOooO00o == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f = i6;
        float f2 = i7;
        int iOooOoOO = i6 / OooOoOO(fOooO0O0 * f);
        int iOooOoOO2 = i7 / OooOoOO(fOooO0O0 * f2);
        AbstractC3591oOOOO0Oo.EnumC3594OooO0oO enumC3594OooO0oO = AbstractC3591oOOOO0Oo.EnumC3594OooO0oO.MEMORY;
        int iMax = enumC3594OooO0oOOooO00o == enumC3594OooO0oO ? Math.max(iOooOoOO, iOooOoOO2) : Math.min(iOooOoOO, iOooOoOO2);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 > 23 || !OooOOO.contains(options.outMimeType)) {
            int iMax2 = Math.max(1, Integer.highestOneBit(iMax));
            if (enumC3594OooO0oOOooO00o == enumC3594OooO0oO && iMax2 < 1.0f / fOooO0O0) {
                iMax2 <<= 1;
            }
            i8 = iMax2;
        } else {
            i8 = 1;
        }
        options.inSampleSize = i8;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(i8, 8);
            iFloor = (int) Math.ceil(f / fMin);
            iFloor2 = (int) Math.ceil(f2 / fMin);
            int i10 = i8 / 8;
            if (i10 > 0) {
                iFloor /= i10;
                iFloor2 /= i10;
            }
        } else if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
            float f3 = i8;
            iFloor = (int) Math.floor(f / f3);
            iFloor2 = (int) Math.floor(f2 / f3);
        } else if (imageType.isWebp()) {
            if (i9 >= 24) {
                float f4 = i8;
                iFloor = Math.round(f / f4);
                iFloor2 = Math.round(f2 / f4);
            } else {
                float f5 = i8;
                iFloor = (int) Math.floor(f / f5);
                iFloor2 = (int) Math.floor(f2 / f5);
            }
        } else if (i6 % i8 == 0 && i7 % i8 == 0) {
            iFloor = i6 / i8;
            iFloor2 = i7 / i8;
        } else {
            int[] iArrOooOOOo = OooOOOo(interfaceC4592ooOOoo0O, options, oooO0O0, interfaceC2734o0OOOo0);
            iFloor = iArrOooOOOo[0];
            iFloor2 = iArrOooOOOo[1];
        }
        double dOooO0O0 = abstractC3591oOOOO0Oo.OooO0O0(iFloor, iFloor2, i4, i5);
        options.inTargetDensity = OooO00o(dOooO0O0);
        options.inDensity = OooOOOO(dOooO0O0);
        if (OooOo0O(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = 0;
            options.inDensity = 0;
        }
        if (Log.isLoggable(OooO0o, 2)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Calculate scaling, source: [");
            sb2.append(i2);
            sb2.append("x");
            sb2.append(i3);
            sb2.append("], degreesToRotate: ");
            sb2.append(i);
            sb2.append(", target: [");
            sb2.append(i4);
            sb2.append("x");
            sb2.append(i5);
            sb2.append("], power of two scaled: [");
            sb2.append(iFloor);
            sb2.append("x");
            sb2.append(iFloor2);
            sb2.append("], exact scale factor: ");
            sb2.append(fOooO0O0);
            sb2.append(", power of 2 sample size: ");
            sb2.append(i8);
            sb2.append(", adjusted scale factor: ");
            sb2.append(dOooO0O0);
            sb2.append(", target density: ");
            sb2.append(options.inTargetDensity);
            sb2.append(", density: ");
            sb2.append(options.inDensity);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:?, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap OooOO0o(InterfaceC4592ooOOoo0O interfaceC4592ooOOoo0O, BitmapFactory.Options options, OooO0O0 oooO0O0, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0) throws IOException {
        if (!options.inJustDecodeBounds) {
            oooO0O0.OooO00o();
            interfaceC4592ooOOoo0O.OooO0OO();
        }
        int i = options.outWidth;
        int i2 = options.outHeight;
        String str = options.outMimeType;
        IA.OooO().lock();
        try {
            try {
                Bitmap bitmapOooO0O0 = interfaceC4592ooOOoo0O.OooO0O0(options);
                IA.OooO().unlock();
                return bitmapOooO0O0;
            } catch (IllegalArgumentException e) {
                IOException iOExceptionOooOo = OooOo(e, i, i2, str, options);
                Log.isLoggable(OooO0o, 3);
                Bitmap bitmap = options.inBitmap;
                if (bitmap == null) {
                    throw iOExceptionOooOo;
                }
                try {
                    interfaceC2734o0OOOo0.OooO0Oo(bitmap);
                    options.inBitmap = null;
                    Bitmap bitmapOooOO0o = OooOO0o(interfaceC4592ooOOoo0O, options, oooO0O0, interfaceC2734o0OOOo0);
                    IA.OooO().unlock();
                    return bitmapOooOO0o;
                } catch (IOException unused) {
                    throw iOExceptionOooOo;
                }
            }
        } catch (Throwable th) {
            IA.OooO().unlock();
            throw th;
        }
    }

    public static synchronized BitmapFactory.Options OooOOO() {
        BitmapFactory.Options optionsPoll;
        Queue<BitmapFactory.Options> queue = OooOOo0;
        synchronized (queue) {
            optionsPoll = queue.poll();
        }
        if (optionsPoll == null) {
            optionsPoll = new BitmapFactory.Options();
            OooOoO(optionsPoll);
        }
        return optionsPoll;
    }

    @InterfaceC0711Ka
    @TargetApi(19)
    public static String OooOOO0(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + C5333v7.OooO0Oo);
    }

    public static int OooOOOO(double d) {
        if (d > 1.0d) {
            d = 1.0d / d;
        }
        return (int) Math.round(d * 2.147483647E9d);
    }

    public static int[] OooOOOo(InterfaceC4592ooOOoo0O interfaceC4592ooOOoo0O, BitmapFactory.Options options, OooO0O0 oooO0O0, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0) throws IOException {
        options.inJustDecodeBounds = true;
        OooOO0o(interfaceC4592ooOOoo0O, options, oooO0O0, interfaceC2734o0OOOo0);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    public static String OooOOo0(BitmapFactory.Options options) {
        return OooOOO0(options.inBitmap);
    }

    public static IOException OooOo(IllegalArgumentException illegalArgumentException, int i, int i2, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i + ", outHeight: " + i2 + ", outMimeType: " + str + ", inBitmap: " + OooOOo0(options), illegalArgumentException);
    }

    public static boolean OooOo0(int i) {
        return i == 90 || i == 270;
    }

    public static boolean OooOo0O(BitmapFactory.Options options) {
        int i;
        int i2 = options.inTargetDensity;
        return i2 > 0 && (i = options.inDensity) > 0 && i2 != i;
    }

    public static void OooOo0o(int i, int i2, String str, BitmapFactory.Options options, Bitmap bitmap, int i3, int i4, long j) {
        StringBuilder sb = new StringBuilder();
        sb.append("Decoded ");
        sb.append(OooOOO0(bitmap));
        sb.append(" from [");
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        sb.append("] ");
        sb.append(str);
        sb.append(" with inBitmap ");
        sb.append(OooOOo0(options));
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

    public static void OooOoO(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public static void OooOoO0(BitmapFactory.Options options) {
        OooOoO(options);
        Queue<BitmapFactory.Options> queue = OooOOo0;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    public static int OooOoOO(double d) {
        return (int) (d + 0.5d);
    }

    @TargetApi(26)
    public static void OooOoo0(BitmapFactory.Options options, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, int i, int i2) {
        Bitmap.Config config;
        if (Build.VERSION.SDK_INT < 26) {
            config = null;
        } else if (options.inPreferredConfig == Bitmap.Config.HARDWARE) {
            return;
        } else {
            config = options.outConfig;
        }
        if (config == null) {
            config = options.inPreferredConfig;
        }
        options.inBitmap = interfaceC2734o0OOOo0.OooO0oO(i, i2, config);
    }

    @PH
    public void OooO(File file, int i, int i2, C0466Bc c0466Bc) throws IOException {
        OooO0o0(new InterfaceC4592ooOOoo0O.OooO0OO(file, this.OooO0Oo, this.OooO0OO), i, i2, c0466Bc, OooOOOO);
    }

    public final void OooO0O0(InterfaceC4592ooOOoo0O interfaceC4592ooOOoo0O, EnumC3454oO0ooooo enumC3454oO0ooooo, boolean z, boolean z2, BitmapFactory.Options options, int i, int i2) {
        boolean zHasAlpha;
        if (this.OooO0o0.OooO0oo(i, i2, options, z, z2)) {
            return;
        }
        if (enumC3454oO0ooooo == EnumC3454oO0ooooo.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = interfaceC4592ooOOoo0O.OooO0Oo().hasAlpha();
        } catch (IOException unused) {
            if (Log.isLoggable(OooO0o, 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Cannot determine whether the image has alpha or not from header, format ");
                sb.append(enumC3454oO0ooooo);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    @InterfaceC1300am(21)
    public InterfaceC5371vm<Bitmap> OooO0Oo(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, C0466Bc c0466Bc) throws IOException {
        return OooO0o0(new InterfaceC4592ooOOoo0O.C4594OooO0o0(parcelFileDescriptor, this.OooO0Oo, this.OooO0OO), i, i2, c0466Bc, OooOOOO);
    }

    public InterfaceC5371vm<Bitmap> OooO0o(InputStream inputStream, int i, int i2, C0466Bc c0466Bc) throws IOException {
        return OooO0oO(inputStream, i, i2, c0466Bc, OooOOOO);
    }

    public final InterfaceC5371vm<Bitmap> OooO0o0(InterfaceC4592ooOOoo0O interfaceC4592ooOOoo0O, int i, int i2, C0466Bc c0466Bc, OooO0O0 oooO0O0) throws IOException {
        byte[] bArr = (byte[]) this.OooO0OO.OooO0o(65536, byte[].class);
        BitmapFactory.Options optionsOooOOO = OooOOO();
        optionsOooOOO.inTempStorage = bArr;
        EnumC3454oO0ooooo enumC3454oO0ooooo = (EnumC3454oO0ooooo) c0466Bc.OooO0OO(OooO0oO);
        EnumC5298uh enumC5298uh = (EnumC5298uh) c0466Bc.OooO0OO(OooO0oo);
        AbstractC3591oOOOO0Oo abstractC3591oOOOO0Oo = (AbstractC3591oOOOO0Oo) c0466Bc.OooO0OO(AbstractC3591oOOOO0Oo.OooO0oo);
        boolean zBooleanValue = ((Boolean) c0466Bc.OooO0OO(OooOO0)).booleanValue();
        C5293uc<Boolean> c5293uc = OooOO0O;
        try {
            return C2739o0OOOoO0.OooO0o0(OooOO0O(interfaceC4592ooOOoo0O, optionsOooOOO, abstractC3591oOOOO0Oo, enumC3454oO0ooooo, enumC5298uh, c0466Bc.OooO0OO(c5293uc) != null && ((Boolean) c0466Bc.OooO0OO(c5293uc)).booleanValue(), i, i2, zBooleanValue, oooO0O0), this.OooO00o);
        } finally {
            OooOoO0(optionsOooOOO);
            this.OooO0OO.OooO0Oo(bArr);
        }
    }

    public InterfaceC5371vm<Bitmap> OooO0oO(InputStream inputStream, int i, int i2, C0466Bc c0466Bc, OooO0O0 oooO0O0) throws IOException {
        return OooO0o0(new InterfaceC4592ooOOoo0O.C4593OooO0Oo(inputStream, this.OooO0Oo, this.OooO0OO), i, i2, c0466Bc, oooO0O0);
    }

    public InterfaceC5371vm<Bitmap> OooO0oo(ByteBuffer byteBuffer, int i, int i2, C0466Bc c0466Bc) throws IOException {
        return OooO0o0(new InterfaceC4592ooOOoo0O.OooO0O0(byteBuffer, this.OooO0Oo, this.OooO0OO), i, i2, c0466Bc, OooOOOO);
    }

    @PH
    public void OooOO0(byte[] bArr, int i, int i2, C0466Bc c0466Bc) throws IOException {
        OooO0o0(new InterfaceC4592ooOOoo0O.OooO00o(bArr, this.OooO0Oo, this.OooO0OO), i, i2, c0466Bc, OooOOOO);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x016d, code lost:
    
        if (r0 >= 26) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap OooOO0O(InterfaceC4592ooOOoo0O interfaceC4592ooOOoo0O, BitmapFactory.Options options, AbstractC3591oOOOO0Oo abstractC3591oOOOO0Oo, EnumC3454oO0ooooo enumC3454oO0ooooo, EnumC5298uh enumC5298uh, boolean z, int i, int i2, boolean z2, OooO0O0 oooO0O0) throws IOException {
        int i3;
        int i4;
        int i5;
        String str;
        ColorSpace.Named named;
        int iRound;
        int i6;
        long jOooO0O0 = C4699ooo00O0.OooO0O0();
        int[] iArrOooOOOo = OooOOOo(interfaceC4592ooOOoo0O, options, oooO0O0, this.OooO00o);
        int i7 = iArrOooOOOo[0];
        int i8 = iArrOooOOOo[1];
        String str2 = options.outMimeType;
        boolean z3 = (i7 == -1 || i8 == -1) ? false : z;
        int iOooO00o = interfaceC4592ooOOoo0O.OooO00o();
        int iOooOO0 = IA.OooOO0(iOooO00o);
        boolean zOooOOO0 = IA.OooOOO0(iOooO00o);
        if (i == Integer.MIN_VALUE) {
            i3 = i2;
            i4 = OooOo0(iOooOO0) ? i8 : i7;
        } else {
            i3 = i2;
            i4 = i;
        }
        if (i3 == Integer.MIN_VALUE) {
            i5 = OooOo0(iOooOO0) ? i7 : i8;
        } else {
            i5 = i3;
        }
        ImageHeaderParser.ImageType imageTypeOooO0Oo = interfaceC4592ooOOoo0O.OooO0Oo();
        OooO0OO(imageTypeOooO0Oo, interfaceC4592ooOOoo0O, oooO0O0, this.OooO00o, abstractC3591oOOOO0Oo, iOooOO0, i7, i8, i4, i5, options);
        OooO0O0(interfaceC4592ooOOoo0O, enumC3454oO0ooooo, z3, zOooOOO0, options, i4, i5);
        int i9 = Build.VERSION.SDK_INT;
        if (OooOoo(imageTypeOooO0Oo)) {
            if (i7 < 0 || i8 < 0 || !z2) {
                float f = OooOo0O(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i10 = options.inSampleSize;
                float f2 = i10;
                int iCeil = (int) Math.ceil(i7 / f2);
                int iCeil2 = (int) Math.ceil(i8 / f2);
                int iRound2 = Math.round(iCeil * f);
                iRound = Math.round(iCeil2 * f);
                str = OooO0o;
                if (Log.isLoggable(str, 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Calculated target [");
                    sb.append(iRound2);
                    sb.append("x");
                    sb.append(iRound);
                    sb.append("] for source [");
                    sb.append(i7);
                    sb.append("x");
                    sb.append(i8);
                    sb.append("], sampleSize: ");
                    sb.append(i10);
                    sb.append(", targetDensity: ");
                    sb.append(options.inTargetDensity);
                    sb.append(", density: ");
                    sb.append(options.inDensity);
                    sb.append(", density multiplier: ");
                    sb.append(f);
                }
                i6 = iRound2;
            } else {
                str = OooO0o;
                i6 = i4;
                iRound = i5;
            }
            if (i6 > 0 && iRound > 0) {
                OooOoo0(options, this.OooO00o, i6, iRound);
            }
        } else {
            str = OooO0o;
        }
        if (enumC5298uh != null) {
            if (i9 >= 28) {
                if (enumC5298uh == EnumC5298uh.DISPLAY_P3 && options.outColorSpace != null && options.outColorSpace.isWideGamut()) {
                    named = ColorSpace.Named.DISPLAY_P3;
                }
                options.inPreferredColorSpace = ColorSpace.get(named);
            }
            named = ColorSpace.Named.SRGB;
            options.inPreferredColorSpace = ColorSpace.get(named);
        }
        Bitmap bitmapOooOO0o = OooOO0o(interfaceC4592ooOOoo0O, options, oooO0O0, this.OooO00o);
        oooO0O0.OooO0O0(this.OooO00o, bitmapOooOO0o);
        if (Log.isLoggable(str, 2)) {
            OooOo0o(i7, i8, str2, options, bitmapOooOO0o, i, i2, jOooO0O0);
        }
        if (bitmapOooOO0o == null) {
            return null;
        }
        bitmapOooOO0o.setDensity(this.OooO0O0.densityDpi);
        Bitmap bitmapOooOOOO = IA.OooOOOO(this.OooO00o, bitmapOooOO0o, iOooO00o);
        if (bitmapOooOO0o.equals(bitmapOooOOOO)) {
            return bitmapOooOOOO;
        }
        this.OooO00o.OooO0Oo(bitmapOooOO0o);
        return bitmapOooOOOO;
    }

    public boolean OooOOo(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.OooO00o();
    }

    public boolean OooOOoo(InputStream inputStream) {
        return true;
    }

    public boolean OooOo00(ByteBuffer byteBuffer) {
        return true;
    }

    public final boolean OooOoo(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOO$OooO00o */
    public class OooO00o implements OooO0O0 {
        @Override // com.ninja.engine.C3587oOOOO.OooO0O0
        public void OooO00o() {
        }

        @Override // com.ninja.engine.C3587oOOOO.OooO0O0
        public void OooO0O0(InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, Bitmap bitmap) {
        }
    }
}
