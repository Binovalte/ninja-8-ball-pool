package com.ninja.engine;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;

/* JADX INFO: renamed from: com.ninja.engine.o0OOO0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2720o0OOO0Oo {

    /* JADX INFO: renamed from: com.ninja.engine.o0OOO0Oo$OooO00o */
    @InterfaceC1300am(27)
    public static class OooO00o {
        public static Bitmap OooO00o(Bitmap bitmap) {
            if (bitmap.getConfig() != Bitmap.Config.HARDWARE) {
                return bitmap;
            }
            Bitmap.Config configOooO00o = Bitmap.Config.ARGB_8888;
            if (Build.VERSION.SDK_INT >= 31) {
                configOooO00o = OooO0OO.OooO00o(bitmap);
            }
            return bitmap.copy(configOooO00o, true);
        }

        public static Bitmap OooO0O0(int i, int i2, Bitmap bitmap, boolean z) {
            Bitmap.Config config = bitmap.getConfig();
            ColorSpace colorSpace = bitmap.getColorSpace();
            ColorSpace colorSpace2 = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
            if (z && !bitmap.getColorSpace().equals(colorSpace2)) {
                config = Bitmap.Config.RGBA_F16;
                colorSpace = colorSpace2;
            } else if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                config = Bitmap.Config.ARGB_8888;
                if (Build.VERSION.SDK_INT >= 31) {
                    config = OooO0OO.OooO00o(bitmap);
                }
            }
            return Bitmap.createBitmap(i, i2, config, bitmap.hasAlpha(), colorSpace);
        }

        public static boolean OooO0OO(Bitmap bitmap) {
            return bitmap.getConfig() == Bitmap.Config.RGBA_F16 && bitmap.getColorSpace().equals(ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OOO0Oo$OooO0O0 */
    @InterfaceC1300am(29)
    public static class OooO0O0 {
        public static void OooO00o(Paint paint) {
            paint.setBlendMode(BlendMode.SRC);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OOO0Oo$OooO0OO */
    @InterfaceC1300am(31)
    public static class OooO0OO {
        public static Bitmap.Config OooO00o(Bitmap bitmap) {
            return bitmap.getHardwareBuffer().getFormat() == 22 ? Bitmap.Config.RGBA_F16 : Bitmap.Config.ARGB_8888;
        }
    }

    @InterfaceC1485da
    public static Bitmap OooO00o(@InterfaceC1485da Bitmap bitmap, int i, int i2, @InterfaceC0711Ka Rect rect, boolean z) {
        Paint paint;
        Bitmap bitmap2;
        int i3;
        Rect rect2;
        Bitmap bitmapCreateBitmap;
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("dstW and dstH must be > 0!");
        }
        if (rect != null && (rect.isEmpty() || rect.left < 0 || rect.right > bitmap.getWidth() || rect.top < 0 || rect.bottom > bitmap.getHeight())) {
            throw new IllegalArgumentException("srcRect must be contained by srcBm!");
        }
        int i4 = Build.VERSION.SDK_INT;
        Bitmap bitmapOooO00o = i4 >= 27 ? OooO00o.OooO00o(bitmap) : bitmap;
        int iWidth = rect != null ? rect.width() : bitmap.getWidth();
        int iHeight = rect != null ? rect.height() : bitmap.getHeight();
        float f = i / iWidth;
        float f2 = i2 / iHeight;
        int i5 = rect != null ? rect.left : 0;
        int i6 = rect != null ? rect.top : 0;
        if (i5 == 0 && i6 == 0 && i == bitmap.getWidth() && i2 == bitmap.getHeight()) {
            return (bitmap.isMutable() && bitmap == bitmapOooO00o) ? bitmap.copy(bitmap.getConfig(), true) : bitmapOooO00o;
        }
        Paint paint2 = new Paint(1);
        paint2.setFilterBitmap(true);
        if (i4 >= 29) {
            OooO0O0.OooO00o(paint2);
        } else {
            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        }
        if (iWidth == i && iHeight == i2) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i, i2, bitmapOooO00o.getConfig());
            new Canvas(bitmapCreateBitmap2).drawBitmap(bitmapOooO00o, -i5, -i6, paint2);
            return bitmapCreateBitmap2;
        }
        double dLog = Math.log(2.0d);
        double dLog2 = Math.log(f) / dLog;
        int iCeil = (int) (f > 1.0f ? Math.ceil(dLog2) : Math.floor(dLog2));
        int iCeil2 = (int) (f2 > 1.0f ? Math.ceil(Math.log(f2) / dLog) : Math.floor(Math.log(f2) / dLog));
        if (!z || i4 < 27 || OooO00o.OooO0OO(bitmap)) {
            paint = paint2;
            bitmap2 = null;
            i3 = 0;
        } else {
            Bitmap bitmapOooO0O0 = OooO00o.OooO0O0(iCeil > 0 ? OooO0o0(iWidth, i, 1, iCeil) : iWidth, iCeil2 > 0 ? OooO0o0(iHeight, i2, 1, iCeil2) : iHeight, bitmap, true);
            paint = paint2;
            new Canvas(bitmapOooO0O0).drawBitmap(bitmapOooO00o, -i5, -i6, paint);
            i6 = 0;
            i5 = 0;
            i3 = 1;
            bitmap2 = bitmapOooO00o;
            bitmapOooO00o = bitmapOooO0O0;
        }
        Rect rect3 = new Rect(i5, i6, iWidth, iHeight);
        Rect rect4 = new Rect();
        int i7 = iCeil;
        int i8 = iCeil2;
        while (true) {
            if (i7 == 0 && i8 == 0) {
                break;
            }
            if (i7 < 0) {
                i7++;
            } else if (i7 > 0) {
                i7--;
            }
            if (i8 < 0) {
                i8++;
            } else if (i8 > 0) {
                i8--;
            }
            int i9 = i8;
            Paint paint3 = paint;
            Rect rect5 = rect3;
            rect4.set(0, 0, OooO0o0(iWidth, i, i7, iCeil), OooO0o0(iHeight, i2, i9, iCeil2));
            boolean z2 = i7 == 0 && i9 == 0;
            boolean z3 = bitmap2 != null && bitmap2.getWidth() == i && bitmap2.getHeight() == i2;
            if (bitmap2 == null || bitmap2 == bitmap) {
                rect2 = rect4;
            } else {
                if (z) {
                    rect2 = rect4;
                    if (Build.VERSION.SDK_INT < 27 || OooO00o.OooO0OO(bitmap2)) {
                    }
                    Rect rect6 = rect2;
                    new Canvas(bitmapCreateBitmap).drawBitmap(bitmapOooO00o, rect5, rect6, paint3);
                    rect5.set(rect6);
                    i8 = i9;
                    Bitmap bitmap3 = bitmapOooO00o;
                    bitmapOooO00o = bitmapCreateBitmap;
                    rect4 = rect6;
                    rect3 = rect5;
                    paint = paint3;
                    bitmap2 = bitmap3;
                } else {
                    rect2 = rect4;
                }
                if (!z2 || (z3 && i3 == 0)) {
                    bitmapCreateBitmap = bitmap2;
                }
                Rect rect7 = rect2;
                new Canvas(bitmapCreateBitmap).drawBitmap(bitmapOooO00o, rect5, rect7, paint3);
                rect5.set(rect7);
                i8 = i9;
                Bitmap bitmap4 = bitmapOooO00o;
                bitmapOooO00o = bitmapCreateBitmap;
                rect4 = rect7;
                rect3 = rect5;
                paint = paint3;
                bitmap2 = bitmap4;
            }
            if (bitmap2 != bitmap && bitmap2 != null) {
                bitmap2.recycle();
            }
            int iOooO0o0 = OooO0o0(iWidth, i, i7 > 0 ? i3 : i7, iCeil);
            int iOooO0o1 = OooO0o0(iHeight, i2, i9 > 0 ? i3 : i9, iCeil2);
            if (Build.VERSION.SDK_INT >= 27) {
                bitmapCreateBitmap = OooO00o.OooO0O0(iOooO0o0, iOooO0o1, bitmap, z && !z2);
            } else {
                bitmapCreateBitmap = Bitmap.createBitmap(iOooO0o0, iOooO0o1, bitmapOooO00o.getConfig());
            }
            Rect rect8 = rect2;
            new Canvas(bitmapCreateBitmap).drawBitmap(bitmapOooO00o, rect5, rect8, paint3);
            rect5.set(rect8);
            i8 = i9;
            Bitmap bitmap5 = bitmapOooO00o;
            bitmapOooO00o = bitmapCreateBitmap;
            rect4 = rect8;
            rect3 = rect5;
            paint = paint3;
            bitmap2 = bitmap5;
        }
        if (bitmap2 != bitmap && bitmap2 != null) {
            bitmap2.recycle();
        }
        return bitmapOooO00o;
    }

    @InterfaceC0698Jl(expression = "bitmap.getAllocationByteCount()")
    @Deprecated
    public static int OooO0O0(@InterfaceC1485da Bitmap bitmap) {
        return bitmap.getAllocationByteCount();
    }

    @InterfaceC0698Jl(expression = "bitmap.hasMipMap()")
    @Deprecated
    public static boolean OooO0OO(@InterfaceC1485da Bitmap bitmap) {
        return bitmap.hasMipMap();
    }

    @InterfaceC0698Jl(expression = "bitmap.setHasMipMap(hasMipMap)")
    @Deprecated
    public static void OooO0Oo(@InterfaceC1485da Bitmap bitmap, boolean z) {
        bitmap.setHasMipMap(z);
    }

    @PH
    public static int OooO0o0(int i, int i2, int i3, int i4) {
        if (i3 == 0) {
            return i2;
        }
        return i3 > 0 ? i * (1 << (i4 - i3)) : i2 << ((-i3) - 1);
    }
}
