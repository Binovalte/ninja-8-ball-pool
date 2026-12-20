package com.ninja.engine;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Trace;
import android.text.Layout;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: com.ninja.engine.Vg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1123Vg implements Spannable {
    public static final Object OooOo = new Object();
    public static final char OooOo0o = '\n';

    @InterfaceC4385oo0ooo("sLock")
    @InterfaceC1485da
    public static Executor OooOoO0;

    @InterfaceC1485da
    public final Spannable OooOOoo;

    @InterfaceC1485da
    public final int[] OooOo0;

    @InterfaceC1485da
    public final OooO0O0 OooOo00;

    @InterfaceC0711Ka
    public final PrecomputedText OooOo0O;

    /* JADX INFO: renamed from: com.ninja.engine.Vg$OooO0O0 */
    public static final class OooO0O0 {

        @InterfaceC1485da
        public final TextPaint OooO00o;

        @InterfaceC0711Ka
        public final TextDirectionHeuristic OooO0O0;
        public final int OooO0OO;
        public final int OooO0Oo;
        public final PrecomputedText.Params OooO0o0;

        /* JADX INFO: renamed from: com.ninja.engine.Vg$OooO0O0$OooO00o */
        public static class OooO00o {

            @InterfaceC1485da
            public final TextPaint OooO00o;
            public TextDirectionHeuristic OooO0O0;
            public int OooO0OO;
            public int OooO0Oo;

            public OooO00o(@InterfaceC1485da TextPaint textPaint) {
                this.OooO00o = textPaint;
                if (Build.VERSION.SDK_INT >= 23) {
                    this.OooO0OO = 1;
                    this.OooO0Oo = 1;
                } else {
                    this.OooO0Oo = 0;
                    this.OooO0OO = 0;
                }
                this.OooO0O0 = TextDirectionHeuristics.FIRSTSTRONG_LTR;
            }

            @InterfaceC1485da
            public OooO0O0 OooO00o() {
                return new OooO0O0(this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0Oo);
            }

            @InterfaceC1300am(23)
            public OooO00o OooO0O0(int i) {
                this.OooO0OO = i;
                return this;
            }

            @InterfaceC1300am(23)
            public OooO00o OooO0OO(int i) {
                this.OooO0Oo = i;
                return this;
            }

            public OooO00o OooO0Oo(@InterfaceC1485da TextDirectionHeuristic textDirectionHeuristic) {
                this.OooO0O0 = textDirectionHeuristic;
                return this;
            }
        }

        @InterfaceC1300am(28)
        public OooO0O0(@InterfaceC1485da PrecomputedText.Params params) {
            this.OooO00o = params.getTextPaint();
            this.OooO0O0 = params.getTextDirection();
            this.OooO0OO = params.getBreakStrategy();
            this.OooO0Oo = params.getHyphenationFrequency();
            this.OooO0o0 = Build.VERSION.SDK_INT < 29 ? null : params;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public boolean OooO00o(@InterfaceC1485da OooO0O0 oooO0O0) {
            int i = Build.VERSION.SDK_INT;
            if ((i >= 23 && (this.OooO0OO != oooO0O0.OooO0O0() || this.OooO0Oo != oooO0O0.OooO0OO())) || this.OooO00o.getTextSize() != oooO0O0.OooO0o0().getTextSize() || this.OooO00o.getTextScaleX() != oooO0O0.OooO0o0().getTextScaleX() || this.OooO00o.getTextSkewX() != oooO0O0.OooO0o0().getTextSkewX() || this.OooO00o.getLetterSpacing() != oooO0O0.OooO0o0().getLetterSpacing() || !TextUtils.equals(this.OooO00o.getFontFeatureSettings(), oooO0O0.OooO0o0().getFontFeatureSettings()) || this.OooO00o.getFlags() != oooO0O0.OooO0o0().getFlags()) {
                return false;
            }
            if (i >= 24) {
                if (!this.OooO00o.getTextLocales().equals(oooO0O0.OooO0o0().getTextLocales())) {
                    return false;
                }
            } else if (!this.OooO00o.getTextLocale().equals(oooO0O0.OooO0o0().getTextLocale())) {
                return false;
            }
            if (this.OooO00o.getTypeface() == null) {
                return oooO0O0.OooO0o0().getTypeface() == null;
            }
            return this.OooO00o.getTypeface().equals(oooO0O0.OooO0o0().getTypeface());
        }

        @InterfaceC1300am(23)
        public int OooO0O0() {
            return this.OooO0OO;
        }

        @InterfaceC1300am(23)
        public int OooO0OO() {
            return this.OooO0Oo;
        }

        @InterfaceC0711Ka
        public TextDirectionHeuristic OooO0Oo() {
            return this.OooO0O0;
        }

        @InterfaceC1485da
        public TextPaint OooO0o0() {
            return this.OooO00o;
        }

        public boolean equals(@InterfaceC0711Ka Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof OooO0O0)) {
                return false;
            }
            OooO0O0 oooO0O0 = (OooO0O0) obj;
            return OooO00o(oooO0O0) && this.OooO0O0 == oooO0O0.OooO0Oo();
        }

        public int hashCode() {
            return Build.VERSION.SDK_INT >= 24 ? C5360vb.OooO0O0(Float.valueOf(this.OooO00o.getTextSize()), Float.valueOf(this.OooO00o.getTextScaleX()), Float.valueOf(this.OooO00o.getTextSkewX()), Float.valueOf(this.OooO00o.getLetterSpacing()), Integer.valueOf(this.OooO00o.getFlags()), this.OooO00o.getTextLocales(), this.OooO00o.getTypeface(), Boolean.valueOf(this.OooO00o.isElegantTextHeight()), this.OooO0O0, Integer.valueOf(this.OooO0OO), Integer.valueOf(this.OooO0Oo)) : C5360vb.OooO0O0(Float.valueOf(this.OooO00o.getTextSize()), Float.valueOf(this.OooO00o.getTextScaleX()), Float.valueOf(this.OooO00o.getTextSkewX()), Float.valueOf(this.OooO00o.getLetterSpacing()), Integer.valueOf(this.OooO00o.getFlags()), this.OooO00o.getTextLocale(), this.OooO00o.getTypeface(), Boolean.valueOf(this.OooO00o.isElegantTextHeight()), this.OooO0O0, Integer.valueOf(this.OooO0OO), Integer.valueOf(this.OooO0Oo));
        }

        public String toString() {
            StringBuilder sb;
            Object textLocale;
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.OooO00o.getTextSize());
            sb2.append(", textScaleX=" + this.OooO00o.getTextScaleX());
            sb2.append(", textSkewX=" + this.OooO00o.getTextSkewX());
            int i = Build.VERSION.SDK_INT;
            sb2.append(", letterSpacing=" + this.OooO00o.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + this.OooO00o.isElegantTextHeight());
            if (i >= 24) {
                sb = new StringBuilder();
                sb.append(", textLocale=");
                textLocale = this.OooO00o.getTextLocales();
            } else {
                sb = new StringBuilder();
                sb.append(", textLocale=");
                textLocale = this.OooO00o.getTextLocale();
            }
            sb.append(textLocale);
            sb2.append(sb.toString());
            sb2.append(", typeface=" + this.OooO00o.getTypeface());
            if (i >= 26) {
                sb2.append(", variationSettings=" + this.OooO00o.getFontVariationSettings());
            }
            sb2.append(", textDir=" + this.OooO0O0);
            sb2.append(", breakStrategy=" + this.OooO0OO);
            sb2.append(", hyphenationFrequency=" + this.OooO0Oo);
            sb2.append("}");
            return sb2.toString();
        }

        public OooO0O0(@InterfaceC1485da TextPaint textPaint, @InterfaceC1485da TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
            this.OooO0o0 = Build.VERSION.SDK_INT >= 29 ? C1168Xg.OooO00o(textPaint).setBreakStrategy(i).setHyphenationFrequency(i2).setTextDirection(textDirectionHeuristic).build() : null;
            this.OooO00o = textPaint;
            this.OooO0O0 = textDirectionHeuristic;
            this.OooO0OO = i;
            this.OooO0Oo = i2;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Vg$OooO0OO */
    public static class OooO0OO extends FutureTask<C1123Vg> {

        /* JADX INFO: renamed from: com.ninja.engine.Vg$OooO0OO$OooO00o */
        public static class OooO00o implements Callable<C1123Vg> {
            public OooO0O0 OooO00o;
            public CharSequence OooO0O0;

            public OooO00o(@InterfaceC1485da OooO0O0 oooO0O0, @InterfaceC1485da CharSequence charSequence) {
                this.OooO00o = oooO0O0;
                this.OooO0O0 = charSequence;
            }

            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public C1123Vg call() throws Exception {
                return C1123Vg.OooO00o(this.OooO0O0, this.OooO00o);
            }
        }

        public OooO0OO(@InterfaceC1485da OooO0O0 oooO0O0, @InterfaceC1485da CharSequence charSequence) {
            super(new OooO00o(oooO0O0, charSequence));
        }
    }

    @InterfaceC1300am(28)
    public C1123Vg(@InterfaceC1485da PrecomputedText precomputedText, @InterfaceC1485da OooO0O0 oooO0O0) {
        this.OooOOoo = OooO00o.OooO00o(precomputedText);
        this.OooOo00 = oooO0O0;
        this.OooOo0 = null;
        this.OooOo0O = Build.VERSION.SDK_INT < 29 ? null : precomputedText;
    }

    @SuppressLint({"WrongConstant"})
    public static C1123Vg OooO00o(@InterfaceC1485da CharSequence charSequence, @InterfaceC1485da OooO0O0 oooO0O0) {
        PrecomputedText.Params params;
        C1827ih.OooOO0o(charSequence);
        C1827ih.OooOO0o(oooO0O0);
        try {
            Trace.beginSection("PrecomputedText");
            if (Build.VERSION.SDK_INT >= 29 && (params = oooO0O0.OooO0o0) != null) {
                return new C1123Vg(PrecomputedText.create(charSequence, params), oooO0O0);
            }
            ArrayList arrayList = new ArrayList();
            int length = charSequence.length();
            int i = 0;
            while (i < length) {
                int iIndexOf = TextUtils.indexOf(charSequence, '\n', i, length);
                i = iIndexOf < 0 ? length : iIndexOf + 1;
                arrayList.add(Integer.valueOf(i));
            }
            int[] iArr = new int[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
            }
            if (Build.VERSION.SDK_INT >= 23) {
                StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), oooO0O0.OooO0o0(), Integer.MAX_VALUE).setBreakStrategy(oooO0O0.OooO0O0()).setHyphenationFrequency(oooO0O0.OooO0OO()).setTextDirection(oooO0O0.OooO0Oo()).build();
            } else {
                new StaticLayout(charSequence, oooO0O0.OooO0o0(), Integer.MAX_VALUE, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            return new C1123Vg(charSequence, oooO0O0, iArr);
        } finally {
            Trace.endSection();
        }
    }

    @XD
    public static Future<C1123Vg> OooO0oO(@InterfaceC1485da CharSequence charSequence, @InterfaceC1485da OooO0O0 oooO0O0, @InterfaceC0711Ka Executor executor) {
        OooO0OO oooO0OO = new OooO0OO(oooO0O0, charSequence);
        if (executor == null) {
            synchronized (OooOo) {
                try {
                    if (OooOoO0 == null) {
                        OooOoO0 = Executors.newFixedThreadPool(1);
                    }
                    executor = OooOoO0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        executor.execute(oooO0OO);
        return oooO0OO;
    }

    @InterfaceC4663ooOoOooO(from = 0)
    public int OooO0O0() {
        return Build.VERSION.SDK_INT >= 29 ? this.OooOo0O.getParagraphCount() : this.OooOo0.length;
    }

    @InterfaceC4663ooOoOooO(from = 0)
    public int OooO0OO(@InterfaceC4663ooOoOooO(from = 0) int i) {
        C1827ih.OooO0oO(i, 0, OooO0O0(), "paraIndex");
        return Build.VERSION.SDK_INT >= 29 ? this.OooOo0O.getParagraphEnd(i) : this.OooOo0[i];
    }

    @InterfaceC4663ooOoOooO(from = 0)
    public int OooO0Oo(@InterfaceC4663ooOoOooO(from = 0) int i) {
        C1827ih.OooO0oO(i, 0, OooO0O0(), "paraIndex");
        if (Build.VERSION.SDK_INT >= 29) {
            return this.OooOo0O.getParagraphStart(i);
        }
        if (i == 0) {
            return 0;
        }
        return this.OooOo0[i - 1];
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC1300am(28)
    @InterfaceC0711Ka
    public PrecomputedText OooO0o() {
        if (C0977Qg.OooO00o(this.OooOOoo)) {
            return C0998Rg.OooO00o(this.OooOOoo);
        }
        return null;
    }

    @InterfaceC1485da
    public OooO0O0 OooO0o0() {
        return this.OooOo00;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.OooOOoo.charAt(i);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.OooOOoo.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.OooOOoo.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.OooOOoo.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        return Build.VERSION.SDK_INT >= 29 ? (T[]) this.OooOo0O.getSpans(i, i2, cls) : (T[]) this.OooOOoo.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.OooOOoo.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        return this.OooOOoo.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.OooOo0O.removeSpan(obj);
        } else {
            this.OooOOoo.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i, int i2, int i3) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.OooOo0O.setSpan(obj, i, i2, i3);
        } else {
            this.OooOOoo.setSpan(obj, i, i2, i3);
        }
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return this.OooOOoo.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    @InterfaceC1485da
    public String toString() {
        return this.OooOOoo.toString();
    }

    public C1123Vg(@InterfaceC1485da CharSequence charSequence, @InterfaceC1485da OooO0O0 oooO0O0, @InterfaceC1485da int[] iArr) {
        this.OooOOoo = new SpannableString(charSequence);
        this.OooOo00 = oooO0O0;
        this.OooOo0 = iArr;
        this.OooOo0O = null;
    }

    /* JADX INFO: renamed from: com.ninja.engine.Vg$OooO00o */
    @InterfaceC1300am(28)
    public static class OooO00o {
        public static Spannable OooO00o(PrecomputedText precomputedText) {
            return precomputedText;
        }
    }
}
