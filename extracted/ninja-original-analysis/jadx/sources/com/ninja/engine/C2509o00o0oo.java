package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: renamed from: com.ninja.engine.o00o0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2509o00o0oo {
    public static final int OooOOO = -1;
    public static final int OooOOOO = 1;
    public static final int OooOOOo = 2;
    public static final int OooOOo0 = 3;

    @InterfaceC1485da
    public final C2517o00oO00O OooO;

    @InterfaceC1485da
    public final TextView OooO00o;
    public Qz OooO0O0;
    public Qz OooO0OO;
    public Qz OooO0Oo;
    public Qz OooO0o;
    public Qz OooO0o0;
    public Qz OooO0oO;
    public Qz OooO0oo;
    public int OooOO0 = 0;
    public int OooOO0O = -1;
    public Typeface OooOO0o;
    public boolean OooOOO0;

    /* JADX INFO: renamed from: com.ninja.engine.o00o0oo$OooO0O0 */
    public class OooO0O0 implements Runnable {
        public final /* synthetic */ TextView OooOOoo;
        public final /* synthetic */ int OooOo0;
        public final /* synthetic */ Typeface OooOo00;

        public OooO0O0(TextView textView, Typeface typeface, int i) {
            this.OooOOoo = textView;
            this.OooOo00 = typeface;
            this.OooOo0 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.OooOOoo.setTypeface(this.OooOo00, this.OooOo0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00o0oo$OooO0OO */
    @InterfaceC1300am(21)
    public static class OooO0OO {
        @InterfaceC3578oOOO0o0
        public static Locale OooO00o(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00o0oo$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(24)
    public static class C2510OooO0Oo {
        @InterfaceC3578oOOO0o0
        public static LocaleList OooO00o(String str) {
            return LocaleList.forLanguageTags(str);
        }

        @InterfaceC3578oOOO0o0
        public static void OooO0O0(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00o0oo$OooO0o */
    @InterfaceC1300am(28)
    public static class OooO0o {
        @InterfaceC3578oOOO0o0
        public static Typeface OooO00o(Typeface typeface, int i, boolean z) {
            return Typeface.create(typeface, i, z);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00o0oo$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1300am(26)
    public static class C2511OooO0o0 {
        @InterfaceC3578oOOO0o0
        public static int OooO00o(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        @InterfaceC3578oOOO0o0
        public static void OooO0O0(TextView textView, int i, int i2, int i3, int i4) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
        }

        @InterfaceC3578oOOO0o0
        public static void OooO0OO(TextView textView, int[] iArr, int i) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
        }

        @InterfaceC3578oOOO0o0
        public static boolean OooO0Oo(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    public C2509o00o0oo(@InterfaceC1485da TextView textView) {
        this.OooO00o = textView;
        this.OooO = new C2517o00oO00O(textView);
    }

    public static Qz OooO0Oo(Context context, C2480o00o0000 c2480o00o0000, int i) {
        ColorStateList colorStateListOooO0o = c2480o00o0000.OooO0o(context, i);
        if (colorStateListOooO0o == null) {
            return null;
        }
        Qz qz = new Qz();
        qz.OooO0Oo = true;
        qz.OooO00o = colorStateListOooO0o;
        return qz;
    }

    public int OooO() {
        return this.OooO.OooOO0();
    }

    public final void OooO00o(Drawable drawable, Qz qz) {
        if (drawable == null || qz == null) {
            return;
        }
        C2480o00o0000.OooOO0(drawable, qz, this.OooO00o.getDrawableState());
    }

    public void OooO0O0() {
        if (this.OooO0O0 != null || this.OooO0OO != null || this.OooO0Oo != null || this.OooO0o0 != null) {
            Drawable[] compoundDrawables = this.OooO00o.getCompoundDrawables();
            OooO00o(compoundDrawables[0], this.OooO0O0);
            OooO00o(compoundDrawables[1], this.OooO0OO);
            OooO00o(compoundDrawables[2], this.OooO0Oo);
            OooO00o(compoundDrawables[3], this.OooO0o0);
        }
        if (this.OooO0o == null && this.OooO0oO == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.OooO00o.getCompoundDrawablesRelative();
        OooO00o(compoundDrawablesRelative[0], this.OooO0o);
        OooO00o(compoundDrawablesRelative[2], this.OooO0oO);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OooO0OO() {
        this.OooO.OooO00o();
    }

    public int OooO0o() {
        return this.OooO.OooO0oO();
    }

    public int OooO0o0() {
        return this.OooO.OooO0o();
    }

    public int OooO0oO() {
        return this.OooO.OooO0oo();
    }

    public int[] OooO0oo() {
        return this.OooO.OooO();
    }

    @InterfaceC0711Ka
    public ColorStateList OooOO0() {
        Qz qz = this.OooO0oo;
        if (qz != null) {
            return qz.OooO00o;
        }
        return null;
    }

    @InterfaceC0711Ka
    public PorterDuff.Mode OooOO0O() {
        Qz qz = this.OooO0oo;
        if (qz != null) {
            return qz.OooO0O0;
        }
        return null;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public boolean OooOO0o() {
        return this.OooO.OooOOO();
    }

    public void OooOOO(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.OooOOO0) {
            this.OooOO0o = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new OooO0O0(textView, typeface, this.OooOO0));
                } else {
                    textView.setTypeface(typeface, this.OooOO0);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:163:0x034f  */
    /* JADX WARN: Code duplicated, block: B:165:0x0356  */
    /* JADX WARN: Code duplicated, block: B:168:0x035f  */
    /* JADX WARN: Code duplicated, block: B:170:0x0363  */
    /* JADX WARN: Code duplicated, block: B:171:0x0368  */
    /* JADX WARN: Code duplicated, block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0118  */
    /* JADX WARN: Code duplicated, block: B:46:0x011f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0131  */
    @SuppressLint({"NewApi"})
    public void OooOOO0(@InterfaceC0711Ka AttributeSet attributeSet, int i) {
        String strOooOo0o;
        ColorStateList colorStateListOooO0Oo;
        boolean zOooO00o;
        boolean z;
        ColorStateList colorStateListOooO0Oo2;
        ColorStateList colorStateListOooO0Oo3;
        String strOooOo0o2;
        boolean z2;
        int i2;
        int i3;
        float fOooO0oO;
        int i4;
        TextView textView;
        Context context = this.OooO00o.getContext();
        C2480o00o0000 c2480o00o0000OooO0O0 = C2480o00o0000.OooO0O0();
        Sz szOooo00O = Sz.Oooo00O(context, attributeSet, C5554yj.OooOOO0.o00Oo0, i, 0);
        TextView textView2 = this.OooO00o;
        C1864jG.o0OoO0o(textView2, textView2.getContext(), C5554yj.OooOOO0.o00Oo0, attributeSet, szOooo00O.OooOoo0(), i, 0);
        int iOooOo0 = szOooo00O.OooOo0(C5554yj.OooOOO0.o00Ooo, -1);
        if (szOooo00O.OooOoo(C5554yj.OooOOO0.oo000o)) {
            this.OooO0O0 = OooO0Oo(context, c2480o00o0000OooO0O0, szOooo00O.OooOo0(C5554yj.OooOOO0.oo000o, 0));
        }
        if (szOooo00O.OooOoo(C5554yj.OooOOO0.o00o0O)) {
            this.OooO0OO = OooO0Oo(context, c2480o00o0000OooO0O0, szOooo00O.OooOo0(C5554yj.OooOOO0.o00o0O, 0));
        }
        if (szOooo00O.OooOoo(C5554yj.OooOOO0.o00oO0o)) {
            this.OooO0Oo = OooO0Oo(context, c2480o00o0000OooO0O0, szOooo00O.OooOo0(C5554yj.OooOOO0.o00oO0o, 0));
        }
        if (szOooo00O.OooOoo(C5554yj.OooOOO0.o00ooo)) {
            this.OooO0o0 = OooO0Oo(context, c2480o00o0000OooO0O0, szOooo00O.OooOo0(C5554yj.OooOOO0.o00ooo, 0));
        }
        if (szOooo00O.OooOoo(C5554yj.OooOOO0.o00oO0O)) {
            this.OooO0o = OooO0Oo(context, c2480o00o0000OooO0O0, szOooo00O.OooOo0(C5554yj.OooOOO0.o00oO0O, 0));
        }
        if (szOooo00O.OooOoo(C5554yj.OooOOO0.o0ooOO0)) {
            this.OooO0oO = OooO0Oo(context, c2480o00o0000OooO0O0, szOooo00O.OooOo0(C5554yj.OooOOO0.o0ooOO0, 0));
        }
        szOooo00O.Oooo0();
        boolean z3 = this.OooO00o.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (iOooOo0 != -1) {
            Sz szOooOooo = Sz.OooOooo(context, iOooOo0, C5554yj.OooOOO0.o00ooOoo);
            if (z3 || !szOooOooo.OooOoo(C5554yj.OooOOO0.o0O0000o)) {
                zOooO00o = false;
                z = false;
            } else {
                zOooO00o = szOooOooo.OooO00o(C5554yj.OooOOO0.o0O0000o, false);
                z = true;
            }
            OooOoo(context, szOooOooo);
            int i5 = Build.VERSION.SDK_INT;
            if (i5 < 23) {
                colorStateListOooO0Oo = szOooOooo.OooOoo(C5554yj.OooOOO0.o00ooo0o) ? szOooOooo.OooO0Oo(C5554yj.OooOOO0.o00ooo0o) : null;
                colorStateListOooO0Oo2 = szOooOooo.OooOoo(C5554yj.OooOOO0.o00oooO) ? szOooOooo.OooO0Oo(C5554yj.OooOOO0.o00oooO) : null;
                colorStateListOooO0Oo3 = szOooOooo.OooOoo(C5554yj.OooOOO0.o00oooOO) ? szOooOooo.OooO0Oo(C5554yj.OooOOO0.o00oooOO) : null;
                if (szOooOooo.OooOoo(C5554yj.OooOOO0.o0O000)) {
                    strOooOo0o = szOooOooo.OooOo0o(C5554yj.OooOOO0.o0O000);
                } else {
                    strOooOo0o = null;
                }
                if (i5 >= 26 || !szOooOooo.OooOoo(C5554yj.OooOOO0.o0O0000O)) {
                    strOooOo0o2 = null;
                } else {
                    strOooOo0o2 = szOooOooo.OooOo0o(C5554yj.OooOOO0.o0O0000O);
                }
                szOooOooo.Oooo0();
            } else {
                colorStateListOooO0Oo = null;
                colorStateListOooO0Oo2 = null;
            }
            if (szOooOooo.OooOoo(C5554yj.OooOOO0.o0O000)) {
                strOooOo0o = szOooOooo.OooOo0o(C5554yj.OooOOO0.o0O000);
            } else {
                strOooOo0o = null;
            }
            if (i5 >= 26) {
                strOooOo0o2 = null;
            } else {
                strOooOo0o2 = null;
            }
            szOooOooo.Oooo0();
        } else {
            strOooOo0o = null;
            colorStateListOooO0Oo = null;
            zOooO00o = false;
            z = false;
            colorStateListOooO0Oo2 = null;
            colorStateListOooO0Oo3 = null;
            strOooOo0o2 = null;
        }
        Sz szOooo00O2 = Sz.Oooo00O(context, attributeSet, C5554yj.OooOOO0.o00ooOoo, i, 0);
        if (z3 || !szOooo00O2.OooOoo(C5554yj.OooOOO0.o0O0000o)) {
            z2 = z;
        } else {
            zOooO00o = szOooo00O2.OooO00o(C5554yj.OooOOO0.o0O0000o, false);
            z2 = true;
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 23) {
            if (szOooo00O2.OooOoo(C5554yj.OooOOO0.o00ooo0o)) {
                colorStateListOooO0Oo = szOooo00O2.OooO0Oo(C5554yj.OooOOO0.o00ooo0o);
            }
            if (szOooo00O2.OooOoo(C5554yj.OooOOO0.o00oooO)) {
                colorStateListOooO0Oo2 = szOooo00O2.OooO0Oo(C5554yj.OooOOO0.o00oooO);
            }
            if (szOooo00O2.OooOoo(C5554yj.OooOOO0.o00oooOO)) {
                colorStateListOooO0Oo3 = szOooo00O2.OooO0Oo(C5554yj.OooOOO0.o00oooOO);
            }
        }
        if (szOooo00O2.OooOoo(C5554yj.OooOOO0.o0O000)) {
            strOooOo0o = szOooo00O2.OooOo0o(C5554yj.OooOOO0.o0O000);
        }
        if (i6 >= 26 && szOooo00O2.OooOoo(C5554yj.OooOOO0.o0O0000O)) {
            strOooOo0o2 = szOooo00O2.OooOo0o(C5554yj.OooOOO0.o0O0000O);
        }
        if (i6 >= 28 && szOooo00O2.OooOoo(C5554yj.OooOOO0.o00ooo00) && szOooo00O2.OooO0oO(C5554yj.OooOOO0.o00ooo00, -1) == 0) {
            this.OooO00o.setTextSize(0, 0.0f);
        }
        OooOoo(context, szOooo00O2);
        szOooo00O2.Oooo0();
        if (colorStateListOooO0Oo != null) {
            this.OooO00o.setTextColor(colorStateListOooO0Oo);
        }
        if (colorStateListOooO0Oo2 != null) {
            this.OooO00o.setHintTextColor(colorStateListOooO0Oo2);
        }
        if (colorStateListOooO0Oo3 != null) {
            this.OooO00o.setLinkTextColor(colorStateListOooO0Oo3);
        }
        if (!z3 && z2) {
            OooOOoo(zOooO00o);
        }
        Typeface typeface = this.OooOO0o;
        if (typeface != null) {
            if (this.OooOO0O == -1) {
                this.OooO00o.setTypeface(typeface, this.OooOO0);
            } else {
                this.OooO00o.setTypeface(typeface);
            }
        }
        if (strOooOo0o2 != null) {
            C2511OooO0o0.OooO0Oo(this.OooO00o, strOooOo0o2);
        }
        if (strOooOo0o != null) {
            if (i6 >= 24) {
                C2510OooO0Oo.OooO0O0(this.OooO00o, C2510OooO0Oo.OooO00o(strOooOo0o));
            } else {
                this.OooO00o.setTextLocale(OooO0OO.OooO00o(strOooOo0o.split(",")[0]));
            }
        }
        this.OooO.OooOOOO(attributeSet, i);
        if (C5076rH.OooO0Oo && this.OooO.OooOO0() != 0) {
            int[] iArrOooO = this.OooO.OooO();
            if (iArrOooO.length > 0) {
                if (C2511OooO0o0.OooO00o(this.OooO00o) != -1.0f) {
                    C2511OooO0o0.OooO0O0(this.OooO00o, this.OooO.OooO0oO(), this.OooO.OooO0o(), this.OooO.OooO0oo(), 0);
                } else {
                    C2511OooO0o0.OooO0OO(this.OooO00o, iArrOooO, 0);
                }
            }
        }
        Sz szOooo000 = Sz.Oooo000(context, attributeSet, C5554yj.OooOOO0.o0ooOOo);
        int iOooOo1 = szOooo000.OooOo0(C5554yj.OooOOO0.o000000O, -1);
        Drawable drawableOooO0OO = iOooOo1 != -1 ? c2480o00o0000OooO0O0.OooO0OO(context, iOooOo1) : null;
        int iOooOo2 = szOooo000.OooOo0(C5554yj.OooOOO0.o00000OO, -1);
        Drawable drawableOooO0OO2 = iOooOo2 != -1 ? c2480o00o0000OooO0O0.OooO0OO(context, iOooOo2) : null;
        int iOooOo3 = szOooo000.OooOo0(C5554yj.OooOOO0.o000000o, -1);
        Drawable drawableOooO0OO3 = iOooOo3 != -1 ? c2480o00o0000OooO0O0.OooO0OO(context, iOooOo3) : null;
        int iOooOo4 = szOooo000.OooOo0(C5554yj.OooOOO0.o000OOo, -1);
        Drawable drawableOooO0OO4 = iOooOo4 != -1 ? c2480o00o0000OooO0O0.OooO0OO(context, iOooOo4) : null;
        int iOooOo5 = szOooo000.OooOo0(C5554yj.OooOOO0.o00000, -1);
        Drawable drawableOooO0OO5 = iOooOo5 != -1 ? c2480o00o0000OooO0O0.OooO0OO(context, iOooOo5) : null;
        int iOooOo6 = szOooo000.OooOo0(C5554yj.OooOOO0.o000000, -1);
        OooOoO0(drawableOooO0OO, drawableOooO0OO2, drawableOooO0OO3, drawableOooO0OO4, drawableOooO0OO5, iOooOo6 != -1 ? c2480o00o0000OooO0O0.OooO0OO(context, iOooOo6) : null);
        if (szOooo000.OooOoo(C5554yj.OooOOO0.o00000O0)) {
            Ny.OooOOoo(this.OooO00o, szOooo000.OooO0Oo(C5554yj.OooOOO0.o00000O0));
        }
        if (szOooo000.OooOoo(C5554yj.OooOOO0.o00000O)) {
            i2 = -1;
            Ny.OooOo00(this.OooO00o, C3627oOOOoOO.OooO0o0(szOooo000.OooOOOO(C5554yj.OooOOO0.o00000O, -1), null));
        } else {
            i2 = -1;
        }
        int iOooO0oO = szOooo000.OooO0oO(C5554yj.OooOOO0.o00000o0, i2);
        int iOooO0oO2 = szOooo000.OooO0oO(C5554yj.OooOOO0.o00000oo, i2);
        if (szOooo000.OooOoo(C5554yj.OooOOO0.o0000)) {
            TypedValue typedValueOooo00o = szOooo000.Oooo00o(C5554yj.OooOOO0.o0000);
            if (typedValueOooo00o == null || typedValueOooo00o.type != 5) {
                i3 = -1;
                fOooO0oO = szOooo000.OooO0oO(C5554yj.OooOOO0.o0000, -1);
            } else {
                int iOooO0OO = C1802iC.OooO0OO(typedValueOooo00o.data);
                fOooO0oO = TypedValue.complexToFloat(typedValueOooo00o.data);
                i4 = iOooO0OO;
                i3 = -1;
            }
            szOooo000.Oooo0();
            if (iOooO0oO != i3) {
                Ny.OooOoO0(this.OooO00o, iOooO0oO);
            }
            if (iOooO0oO2 != i3) {
                Ny.OooOoO(this.OooO00o, iOooO0oO2);
            }
            if (fOooO0oO != -1.0f) {
                textView = this.OooO00o;
                if (i4 == i3) {
                    Ny.OooOoOO(textView, (int) fOooO0oO);
                } else {
                    Ny.OooOoo0(textView, i4, fOooO0oO);
                }
            }
        }
        i3 = -1;
        fOooO0oO = -1.0f;
        i4 = -1;
        szOooo000.Oooo0();
        if (iOooO0oO != i3) {
            Ny.OooOoO0(this.OooO00o, iOooO0oO);
        }
        if (iOooO0oO2 != i3) {
            Ny.OooOoO(this.OooO00o, iOooO0oO2);
        }
        if (fOooO0oO != -1.0f) {
            textView = this.OooO00o;
            if (i4 == i3) {
                Ny.OooOoOO(textView, (int) fOooO0oO);
            } else {
                Ny.OooOoo0(textView, i4, fOooO0oO);
            }
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OooOOOO(boolean z, int i, int i2, int i3, int i4) {
        if (C5076rH.OooO0Oo) {
            return;
        }
        OooO0OO();
    }

    public void OooOOOo() {
        OooO0O0();
    }

    public void OooOOo(@InterfaceC1485da TextView textView, @InterfaceC0711Ka InputConnection inputConnection, @InterfaceC1485da EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        C3726oOOoOoo.OooOO0O(editorInfo, textView.getText());
    }

    public void OooOOo0(Context context, int i) {
        String strOooOo0o;
        ColorStateList colorStateListOooO0Oo;
        ColorStateList colorStateListOooO0Oo2;
        ColorStateList colorStateListOooO0Oo3;
        Sz szOooOooo = Sz.OooOooo(context, i, C5554yj.OooOOO0.o00ooOoo);
        if (szOooOooo.OooOoo(C5554yj.OooOOO0.o0O0000o)) {
            OooOOoo(szOooOooo.OooO00o(C5554yj.OooOOO0.o0O0000o, false));
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 23) {
            if (szOooOooo.OooOoo(C5554yj.OooOOO0.o00ooo0o) && (colorStateListOooO0Oo3 = szOooOooo.OooO0Oo(C5554yj.OooOOO0.o00ooo0o)) != null) {
                this.OooO00o.setTextColor(colorStateListOooO0Oo3);
            }
            if (szOooOooo.OooOoo(C5554yj.OooOOO0.o00oooOO) && (colorStateListOooO0Oo2 = szOooOooo.OooO0Oo(C5554yj.OooOOO0.o00oooOO)) != null) {
                this.OooO00o.setLinkTextColor(colorStateListOooO0Oo2);
            }
            if (szOooOooo.OooOoo(C5554yj.OooOOO0.o00oooO) && (colorStateListOooO0Oo = szOooOooo.OooO0Oo(C5554yj.OooOOO0.o00oooO)) != null) {
                this.OooO00o.setHintTextColor(colorStateListOooO0Oo);
            }
        }
        if (szOooOooo.OooOoo(C5554yj.OooOOO0.o00ooo00) && szOooOooo.OooO0oO(C5554yj.OooOOO0.o00ooo00, -1) == 0) {
            this.OooO00o.setTextSize(0, 0.0f);
        }
        OooOoo(context, szOooOooo);
        if (i2 >= 26 && szOooOooo.OooOoo(C5554yj.OooOOO0.o0O0000O) && (strOooOo0o = szOooOooo.OooOo0o(C5554yj.OooOOO0.o0O0000O)) != null) {
            C2511OooO0o0.OooO0Oo(this.OooO00o, strOooOo0o);
        }
        szOooOooo.Oooo0();
        Typeface typeface = this.OooOO0o;
        if (typeface != null) {
            this.OooO00o.setTypeface(typeface, this.OooOO0);
        }
    }

    public void OooOOoo(boolean z) {
        this.OooO00o.setAllCaps(z);
    }

    public void OooOo(@InterfaceC0711Ka PorterDuff.Mode mode) {
        if (this.OooO0oo == null) {
            this.OooO0oo = new Qz();
        }
        Qz qz = this.OooO0oo;
        qz.OooO0O0 = mode;
        qz.OooO0OO = mode != null;
        OooOoO();
    }

    public void OooOo0(@InterfaceC1485da int[] iArr, int i) throws IllegalArgumentException {
        this.OooO.OooOOo0(iArr, i);
    }

    public void OooOo00(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        this.OooO.OooOOOo(i, i2, i3, i4);
    }

    public void OooOo0O(int i) {
        this.OooO.OooOOo(i);
    }

    public void OooOo0o(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.OooO0oo == null) {
            this.OooO0oo = new Qz();
        }
        Qz qz = this.OooO0oo;
        qz.OooO00o = colorStateList;
        qz.OooO0Oo = colorStateList != null;
        OooOoO();
    }

    public final void OooOoO() {
        Qz qz = this.OooO0oo;
        this.OooO0O0 = qz;
        this.OooO0OO = qz;
        this.OooO0Oo = qz;
        this.OooO0o0 = qz;
        this.OooO0o = qz;
        this.OooO0oO = qz;
    }

    public final void OooOoO0(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.OooO00o.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.OooO00o;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.OooO00o.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.OooO00o.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.OooO00o.getCompoundDrawables();
        TextView textView2 = this.OooO00o;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OooOoOO(int i, float f) {
        if (C5076rH.OooO0Oo || OooOO0o()) {
            return;
        }
        OooOoo0(i, f);
    }

    public final void OooOoo(Context context, Sz sz) {
        String strOooOo0o;
        Typeface typefaceCreate;
        Typeface typeface;
        this.OooOO0 = sz.OooOOOO(C5554yj.OooOOO0.o00ooo0O, this.OooOO0);
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            int iOooOOOO = sz.OooOOOO(C5554yj.OooOOO0.o0, -1);
            this.OooOO0O = iOooOOOO;
            if (iOooOOOO != -1) {
                this.OooOO0 &= 2;
            }
        }
        if (!sz.OooOoo(C5554yj.OooOOO0.o00ooooo) && !sz.OooOoo(C5554yj.OooOOO0.o0O00000)) {
            if (sz.OooOoo(C5554yj.OooOOO0.o00ooo0)) {
                this.OooOOO0 = false;
                int iOooOOOO2 = sz.OooOOOO(C5554yj.OooOOO0.o00ooo0, 1);
                if (iOooOOOO2 == 1) {
                    typeface = Typeface.SANS_SERIF;
                } else if (iOooOOOO2 == 2) {
                    typeface = Typeface.SERIF;
                } else if (iOooOOOO2 != 3) {
                    return;
                } else {
                    typeface = Typeface.MONOSPACE;
                }
                this.OooOO0o = typeface;
                return;
            }
            return;
        }
        this.OooOO0o = null;
        int i2 = sz.OooOoo(C5554yj.OooOOO0.o0O00000) ? C5554yj.OooOOO0.o0O00000 : C5554yj.OooOOO0.o00ooooo;
        int i3 = this.OooOO0O;
        int i4 = this.OooOO0;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceOooOO0O = sz.OooOO0O(i2, this.OooOO0, new OooO00o(i3, i4, new WeakReference(this.OooO00o)));
                if (typefaceOooOO0O != null) {
                    if (i >= 28 && this.OooOO0O != -1) {
                        typefaceOooOO0O = OooO0o.OooO00o(Typeface.create(typefaceOooOO0O, 0), this.OooOO0O, (this.OooOO0 & 2) != 0);
                    }
                    this.OooOO0o = typefaceOooOO0O;
                }
                this.OooOOO0 = this.OooOO0o == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.OooOO0o != null || (strOooOo0o = sz.OooOo0o(i2)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.OooOO0O == -1) {
            typefaceCreate = Typeface.create(strOooOo0o, this.OooOO0);
        } else {
            typefaceCreate = OooO0o.OooO00o(Typeface.create(strOooOo0o, 0), this.OooOO0O, (this.OooOO0 & 2) != 0);
        }
        this.OooOO0o = typefaceCreate;
    }

    public final void OooOoo0(int i, float f) {
        this.OooO.OooOo00(i, f);
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00o0oo$OooO00o */
    public class OooO00o extends C0752Lm.OooO0o {
        public final /* synthetic */ int OooO00o;
        public final /* synthetic */ int OooO0O0;
        public final /* synthetic */ WeakReference OooO0OO;

        public OooO00o(int i, int i2, WeakReference weakReference) {
            this.OooO00o = i;
            this.OooO0O0 = i2;
            this.OooO0OO = weakReference;
        }

        @Override // com.ninja.engine.C0752Lm.OooO0o
        /* JADX INFO: renamed from: OooO */
        public void OooO0oO(@InterfaceC1485da Typeface typeface) {
            int i;
            if (Build.VERSION.SDK_INT >= 28 && (i = this.OooO00o) != -1) {
                typeface = OooO0o.OooO00o(typeface, i, (this.OooO0O0 & 2) != 0);
            }
            C2509o00o0oo.this.OooOOO(this.OooO0OO, typeface);
        }

        @Override // com.ninja.engine.C0752Lm.OooO0o
        /* JADX INFO: renamed from: OooO0oo */
        public void OooO0o(int i) {
        }
    }
}
