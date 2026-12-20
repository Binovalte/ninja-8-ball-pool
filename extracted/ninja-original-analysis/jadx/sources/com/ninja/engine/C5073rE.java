package com.ninja.engine;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.stream.IntStream;

/* JADX INFO: renamed from: com.ninja.engine.rE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5073rE implements Spannable {
    public boolean OooOOoo = false;

    @InterfaceC1485da
    public Spannable OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.rE$OooO00o */
    @InterfaceC1300am(24)
    public static class OooO00o {
        public static IntStream OooO00o(CharSequence charSequence) {
            return charSequence.chars();
        }

        public static IntStream OooO0O0(CharSequence charSequence) {
            return charSequence.codePoints();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.rE$OooO0O0 */
    public static class OooO0O0 {
        public boolean OooO00o(CharSequence charSequence) {
            return charSequence instanceof C1123Vg;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.rE$OooO0OO */
    @InterfaceC1300am(28)
    public static class OooO0OO extends OooO0O0 {
        @Override // com.ninja.engine.C5073rE.OooO0O0
        public boolean OooO00o(CharSequence charSequence) {
            return C0977Qg.OooO00o(charSequence) || (charSequence instanceof C1123Vg);
        }
    }

    public C5073rE(@InterfaceC1485da Spannable spannable) {
        this.OooOo00 = spannable;
    }

    public static OooO0O0 OooO0OO() {
        return Build.VERSION.SDK_INT < 28 ? new OooO0O0() : new OooO0OO();
    }

    public final void OooO00o() {
        Spannable spannable = this.OooOo00;
        if (!this.OooOOoo && OooO0OO().OooO00o(spannable)) {
            this.OooOo00 = new SpannableString(spannable);
        }
        this.OooOOoo = true;
    }

    public Spannable OooO0O0() {
        return this.OooOo00;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.OooOo00.charAt(i);
    }

    @Override // java.lang.CharSequence
    @InterfaceC1300am(api = 24)
    @InterfaceC1485da
    public IntStream chars() {
        return OooO00o.OooO00o(this.OooOo00);
    }

    @Override // java.lang.CharSequence
    @InterfaceC1300am(api = 24)
    @InterfaceC1485da
    public IntStream codePoints() {
        return OooO00o.OooO0O0(this.OooOo00);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.OooOo00.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.OooOo00.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.OooOo00.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        return (T[]) this.OooOo00.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.OooOo00.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        return this.OooOo00.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        OooO00o();
        this.OooOo00.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i, int i2, int i3) {
        OooO00o();
        this.OooOo00.setSpan(obj, i, i2, i3);
    }

    @Override // java.lang.CharSequence
    @InterfaceC1485da
    public CharSequence subSequence(int i, int i2) {
        return this.OooOo00.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    @InterfaceC1485da
    public String toString() {
        return this.OooOo00.toString();
    }

    public C5073rE(@InterfaceC1485da Spanned spanned) {
        this.OooOo00 = new SpannableString(spanned);
    }

    public C5073rE(@InterfaceC1485da CharSequence charSequence) {
        this.OooOo00 = new SpannableString(charSequence);
    }
}
