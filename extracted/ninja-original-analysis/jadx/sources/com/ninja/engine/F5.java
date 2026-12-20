package com.ninja.engine;

import android.text.InputFilter;
import android.text.Spanned;

/* JADX INFO: loaded from: classes.dex */
public class F5 implements InputFilter {
    public int OooO00o;

    public F5(int i) {
        this.OooO00o = i;
    }

    public int OooO00o() {
        return this.OooO00o;
    }

    public void OooO0O0(int i) {
        this.OooO00o = i;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        try {
            StringBuilder sb = new StringBuilder(spanned);
            sb.replace(i3, i4, charSequence.subSequence(i, i2).toString());
            if (Integer.parseInt(sb.toString()) <= this.OooO00o) {
                return null;
            }
            return "";
        } catch (NumberFormatException unused) {
            return "";
        }
    }
}
