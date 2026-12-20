package com.ninja.engine;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.ninja.engine.ooOOoo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4595ooOOoo0o {

    /* JADX INFO: renamed from: com.ninja.engine.ooOOoo0o$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        public static ColorStateList OooO00o(ImageView imageView) {
            return imageView.getImageTintList();
        }

        public static PorterDuff.Mode OooO0O0(ImageView imageView) {
            return imageView.getImageTintMode();
        }

        public static void OooO0OO(ImageView imageView, ColorStateList colorStateList) {
            imageView.setImageTintList(colorStateList);
        }

        public static void OooO0Oo(ImageView imageView, PorterDuff.Mode mode) {
            imageView.setImageTintMode(mode);
        }
    }

    @InterfaceC0711Ka
    public static ColorStateList OooO00o(@InterfaceC1485da ImageView imageView) {
        return OooO00o.OooO00o(imageView);
    }

    @InterfaceC0711Ka
    public static PorterDuff.Mode OooO0O0(@InterfaceC1485da ImageView imageView) {
        return OooO00o.OooO0O0(imageView);
    }

    public static void OooO0OO(@InterfaceC1485da ImageView imageView, @InterfaceC0711Ka ColorStateList colorStateList) {
        Drawable drawable;
        int i = Build.VERSION.SDK_INT;
        OooO00o.OooO0OO(imageView, colorStateList);
        if (i != 21 || (drawable = imageView.getDrawable()) == null || OooO00o.OooO00o(imageView) == null) {
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(imageView.getDrawableState());
        }
        imageView.setImageDrawable(drawable);
    }

    public static void OooO0Oo(@InterfaceC1485da ImageView imageView, @InterfaceC0711Ka PorterDuff.Mode mode) {
        Drawable drawable;
        int i = Build.VERSION.SDK_INT;
        OooO00o.OooO0Oo(imageView, mode);
        if (i != 21 || (drawable = imageView.getDrawable()) == null || OooO00o.OooO00o(imageView) == null) {
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(imageView.getDrawableState());
        }
        imageView.setImageDrawable(drawable);
    }
}
