package com.ninja.engine;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Point;
import android.graphics.PointF;

/* JADX INFO: renamed from: com.ninja.engine.o0OOOo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2735o0OOOo00 {
    @InterfaceC1993ka
    public static final Bitmap OooO(@InterfaceC1993ka Bitmap bitmap, int i, int i2, boolean z) {
        return Bitmap.createScaledBitmap(bitmap, i, i2, z);
    }

    @InterfaceC1993ka
    public static final Bitmap OooO00o(@InterfaceC1993ka Bitmap bitmap, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Canvas, C1736hE> interfaceC4234oo0OO00) {
        interfaceC4234oo0OO00.OooOoO(new Canvas(bitmap));
        return bitmap;
    }

    public static final boolean OooO0O0(@InterfaceC1993ka Bitmap bitmap, @InterfaceC1993ka Point point) {
        int i;
        int width = bitmap.getWidth();
        int i2 = point.x;
        return i2 >= 0 && i2 < width && (i = point.y) >= 0 && i < bitmap.getHeight();
    }

    public static final boolean OooO0OO(@InterfaceC1993ka Bitmap bitmap, @InterfaceC1993ka PointF pointF) {
        float f = pointF.x;
        if (f >= 0.0f && f < bitmap.getWidth()) {
            float f2 = pointF.y;
            if (f2 >= 0.0f && f2 < bitmap.getHeight()) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1993ka
    public static final Bitmap OooO0Oo(int i, int i2, @InterfaceC1993ka Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    public static /* synthetic */ Bitmap OooO0o(int i, int i2, Bitmap.Config config, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            config = Bitmap.Config.ARGB_8888;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @InterfaceC1300am(26)
    @InterfaceC1993ka
    @SuppressLint({"ClassVerificationFailure"})
    public static final Bitmap OooO0o0(int i, int i2, @InterfaceC1993ka Bitmap.Config config, boolean z, @InterfaceC1993ka ColorSpace colorSpace) {
        return Bitmap.createBitmap(i, i2, config, z, colorSpace);
    }

    public static /* synthetic */ Bitmap OooO0oO(int i, int i2, Bitmap.Config config, boolean z, ColorSpace colorSpace, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            config = Bitmap.Config.ARGB_8888;
        }
        if ((i3 & 8) != 0) {
            z = true;
        }
        if ((i3 & 16) != 0) {
            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        }
        return Bitmap.createBitmap(i, i2, config, z, colorSpace);
    }

    public static final int OooO0oo(@InterfaceC1993ka Bitmap bitmap, int i, int i2) {
        return bitmap.getPixel(i, i2);
    }

    public static /* synthetic */ Bitmap OooOO0(Bitmap bitmap, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z = true;
        }
        return Bitmap.createScaledBitmap(bitmap, i, i2, z);
    }

    public static final void OooOO0O(@InterfaceC1993ka Bitmap bitmap, int i, int i2, @InterfaceC3158oO0000O int i3) {
        bitmap.setPixel(i, i2, i3);
    }
}
