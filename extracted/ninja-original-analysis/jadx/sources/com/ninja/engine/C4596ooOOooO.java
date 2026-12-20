package com.ninja.engine;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.ninja.engine.ooOOooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4596ooOOooO {
    public static boolean OooO00o = true;
    public static Field OooO0O0;
    public static boolean OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.ooOOooO$OooO00o */
    @InterfaceC1300am(29)
    public static class OooO00o {
        @InterfaceC3578oOOO0o0
        public static void OooO00o(ImageView imageView, Matrix matrix) {
            imageView.animateTransform(matrix);
        }
    }

    public static void OooO00o(@InterfaceC1485da ImageView imageView, @InterfaceC0711Ka Matrix matrix) {
        if (Build.VERSION.SDK_INT >= 29) {
            OooO00o.OooO00o(imageView, matrix);
            return;
        }
        if (matrix != null) {
            OooO0OO(imageView, matrix);
            return;
        }
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setBounds(0, 0, (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight(), (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom());
            imageView.invalidate();
        }
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    public static void OooO0O0() {
        if (OooO0OO) {
            return;
        }
        try {
            Field declaredField = ImageView.class.getDeclaredField("mDrawMatrix");
            OooO0O0 = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException unused) {
        }
        OooO0OO = true;
    }

    @InterfaceC1300am(21)
    @SuppressLint({"NewApi"})
    public static void OooO0OO(@InterfaceC1485da ImageView imageView, @InterfaceC0711Ka Matrix matrix) {
        if (OooO00o) {
            try {
                OooO00o.OooO00o(imageView, matrix);
            } catch (NoSuchMethodError unused) {
                OooO00o = false;
            }
        }
    }
}
