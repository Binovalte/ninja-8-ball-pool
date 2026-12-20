package com.ninja.engine;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.StateSet;

/* JADX INFO: renamed from: com.ninja.engine.sn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C5184sn {

    @PH
    public static final String OooOOO0 = "Use a non-transparent color for the default color as it will be used to finish ripple animations.";

    @InterfaceC3028o0oo0000(api = 21)
    public static final boolean OooO00o = true;
    public static final int[] OooO0O0 = {android.R.attr.state_pressed};
    public static final int[] OooO0OO = {android.R.attr.state_hovered, android.R.attr.state_focused};
    public static final int[] OooO0Oo = {android.R.attr.state_focused};
    public static final int[] OooO0o0 = {android.R.attr.state_hovered};
    public static final int[] OooO0o = {android.R.attr.state_selected, android.R.attr.state_pressed};
    public static final int[] OooO0oO = {android.R.attr.state_selected, android.R.attr.state_hovered, android.R.attr.state_focused};
    public static final int[] OooO0oo = {android.R.attr.state_selected, android.R.attr.state_focused};
    public static final int[] OooO = {android.R.attr.state_selected, android.R.attr.state_hovered};
    public static final int[] OooOO0 = {android.R.attr.state_selected};
    public static final int[] OooOO0O = {android.R.attr.state_enabled, android.R.attr.state_pressed};

    @PH
    public static final String OooOO0o = C5184sn.class.getSimpleName();

    /* JADX INFO: renamed from: com.ninja.engine.sn$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        /* JADX INFO: Access modifiers changed from: private */
        @InterfaceC3578oOOO0o0
        public static Drawable OooO0O0(@InterfaceC1485da Context context, @InterfaceC5553yi int i) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setShape(1);
            return new RippleDrawable(H1.OooOO0O(context, C1293ak.OooO0OO.o00OO0OO, ColorStateList.valueOf(0)), null, new InsetDrawable((Drawable) gradientDrawable, i, i, i, i));
        }
    }

    @InterfaceC1485da
    public static ColorStateList OooO00o(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (OooO00o) {
            int[] iArr = OooO0Oo;
            return new ColorStateList(new int[][]{OooOO0, iArr, StateSet.NOTHING}, new int[]{OooO0Oo(colorStateList, OooO0o), OooO0Oo(colorStateList, iArr), OooO0Oo(colorStateList, OooO0O0)});
        }
        int[] iArr2 = OooO0o;
        int[] iArr3 = OooO0oO;
        int[] iArr4 = OooO0oo;
        int[] iArr5 = OooO;
        int[] iArr6 = OooO0O0;
        int[] iArr7 = OooO0OO;
        int[] iArr8 = OooO0Oo;
        int[] iArr9 = OooO0o0;
        return new ColorStateList(new int[][]{iArr2, iArr3, iArr4, iArr5, OooOO0, iArr6, iArr7, iArr8, iArr9, StateSet.NOTHING}, new int[]{OooO0Oo(colorStateList, iArr2), OooO0Oo(colorStateList, iArr3), OooO0Oo(colorStateList, iArr4), OooO0Oo(colorStateList, iArr5), 0, OooO0Oo(colorStateList, iArr6), OooO0Oo(colorStateList, iArr7), OooO0Oo(colorStateList, iArr8), OooO0Oo(colorStateList, iArr9), 0});
    }

    @InterfaceC1300am(21)
    @InterfaceC1485da
    public static Drawable OooO0O0(@InterfaceC1485da Context context, @InterfaceC5553yi int i) {
        return OooO00o.OooO0O0(context, i);
    }

    @InterfaceC3158oO0000O
    @TargetApi(21)
    public static int OooO0OO(@InterfaceC3158oO0000O int i) {
        return C3179oO000o0o.OooOooO(i, Math.min(Color.alpha(i) * 2, 255));
    }

    @InterfaceC3158oO0000O
    public static int OooO0Oo(@InterfaceC0711Ka ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return OooO00o ? OooO0OO(colorForState) : colorForState;
    }

    public static boolean OooO0o(@InterfaceC1485da int[] iArr) {
        boolean z = false;
        boolean z2 = false;
        for (int i : iArr) {
            if (i == 16842910) {
                z = true;
            } else if (i == 16842908 || i == 16842919 || i == 16843623) {
                z2 = true;
            }
        }
        return z && z2;
    }

    @InterfaceC1485da
    public static ColorStateList OooO0o0(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 22 && i <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0) {
            Color.alpha(colorStateList.getColorForState(OooOO0O, 0));
        }
        return colorStateList;
    }
}
