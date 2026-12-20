package com.ninja.engine;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;

/* JADX INFO: renamed from: com.ninja.engine.o0oOoooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3026o0oOoooo {

    /* JADX INFO: renamed from: com.ninja.engine.o0oOoooo$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        @InterfaceC0711Ka
        public static ColorStateList OooO00o(@InterfaceC1485da CheckedTextView checkedTextView) {
            return checkedTextView.getCheckMarkTintList();
        }

        @InterfaceC0711Ka
        public static PorterDuff.Mode OooO0O0(@InterfaceC1485da CheckedTextView checkedTextView) {
            return checkedTextView.getCheckMarkTintMode();
        }

        public static void OooO0OO(@InterfaceC1485da CheckedTextView checkedTextView, @InterfaceC0711Ka ColorStateList colorStateList) {
            checkedTextView.setCheckMarkTintList(colorStateList);
        }

        public static void OooO0Oo(@InterfaceC1485da CheckedTextView checkedTextView, @InterfaceC0711Ka PorterDuff.Mode mode) {
            checkedTextView.setCheckMarkTintMode(mode);
        }
    }

    @InterfaceC0698Jl(expression = "textView.getCheckMarkDrawable()")
    @InterfaceC0711Ka
    @Deprecated
    public static Drawable OooO00o(@InterfaceC1485da CheckedTextView checkedTextView) {
        return checkedTextView.getCheckMarkDrawable();
    }

    @InterfaceC0711Ka
    public static ColorStateList OooO0O0(@InterfaceC1485da CheckedTextView checkedTextView) {
        return OooO00o.OooO00o(checkedTextView);
    }

    @InterfaceC0711Ka
    public static PorterDuff.Mode OooO0OO(@InterfaceC1485da CheckedTextView checkedTextView) {
        return OooO00o.OooO0O0(checkedTextView);
    }

    public static void OooO0Oo(@InterfaceC1485da CheckedTextView checkedTextView, @InterfaceC0711Ka ColorStateList colorStateList) {
        OooO00o.OooO0OO(checkedTextView, colorStateList);
    }

    public static void OooO0o0(@InterfaceC1485da CheckedTextView checkedTextView, @InterfaceC0711Ka PorterDuff.Mode mode) {
        OooO00o.OooO0Oo(checkedTextView, mode);
    }
}
