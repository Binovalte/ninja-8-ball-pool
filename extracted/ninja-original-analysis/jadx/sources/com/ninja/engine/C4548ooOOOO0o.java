package com.ninja.engine;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.ooOOOO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4548ooOOOO0o {
    public static void OooO(@InterfaceC1485da CheckableImageButton checkableImageButton, @InterfaceC0711Ka View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        OooO0o(checkableImageButton, onLongClickListener);
    }

    public static void OooO00o(@InterfaceC1485da TextInputLayout textInputLayout, @InterfaceC1485da CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = C3603oOOOOoO.OooOOo(drawable).mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                C3603oOOOOoO.OooOOOO(drawable, colorStateList);
            } else {
                C3603oOOOOoO.OooOOOO(drawable, ColorStateList.valueOf(colorStateList.getColorForState(OooO0OO(textInputLayout, checkableImageButton), colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                C3603oOOOOoO.OooOOOo(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static ImageView.ScaleType OooO0O0(int i) {
        if (i == 0) {
            return ImageView.ScaleType.FIT_XY;
        }
        if (i == 1) {
            return ImageView.ScaleType.FIT_START;
        }
        if (i == 2) {
            return ImageView.ScaleType.FIT_CENTER;
        }
        if (i == 3) {
            return ImageView.ScaleType.FIT_END;
        }
        if (i != 5) {
            return i != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE;
        }
        return ImageView.ScaleType.CENTER_CROP;
    }

    public static int[] OooO0OO(@InterfaceC1485da TextInputLayout textInputLayout, @InterfaceC1485da CheckableImageButton checkableImageButton) {
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        return iArrCopyOf;
    }

    public static void OooO0Oo(@InterfaceC1485da TextInputLayout textInputLayout, @InterfaceC1485da CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int colorForState = colorStateList.getColorForState(OooO0OO(textInputLayout, checkableImageButton), colorStateList.getDefaultColor());
        Drawable drawableMutate = C3603oOOOOoO.OooOOo(drawable).mutate();
        C3603oOOOOoO.OooOOOO(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public static void OooO0o(@InterfaceC1485da CheckableImageButton checkableImageButton, @InterfaceC0711Ka View.OnLongClickListener onLongClickListener) {
        boolean zO00000oO = C1864jG.o00000oO(checkableImageButton);
        boolean z = onLongClickListener != null;
        boolean z2 = zO00000oO || z;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(zO00000oO);
        checkableImageButton.setPressable(zO00000oO);
        checkableImageButton.setLongClickable(z);
        C1864jG.o000o0O(checkableImageButton, z2 ? 1 : 2);
    }

    public static void OooO0o0(@InterfaceC1485da CheckableImageButton checkableImageButton) {
        if (Build.VERSION.SDK_INT <= 22) {
            checkableImageButton.setBackground(C5184sn.OooO0O0(checkableImageButton.getContext(), (int) C5013qH.OooO(checkableImageButton.getContext(), 4)));
        }
    }

    public static void OooO0oO(@InterfaceC1485da CheckableImageButton checkableImageButton, @InterfaceC5553yi int i) {
        checkableImageButton.setMinimumWidth(i);
        checkableImageButton.setMinimumHeight(i);
    }

    public static void OooO0oo(@InterfaceC1485da CheckableImageButton checkableImageButton, @InterfaceC0711Ka View.OnClickListener onClickListener, @InterfaceC0711Ka View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        OooO0o(checkableImageButton, onLongClickListener);
    }

    public static void OooOO0(@InterfaceC1485da CheckableImageButton checkableImageButton, @InterfaceC1485da ImageView.ScaleType scaleType) {
        checkableImageButton.setScaleType(scaleType);
    }
}
