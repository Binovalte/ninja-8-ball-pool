package com.ninja.engine;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.ninja.engine.oOOooO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
@InterfaceC1300am(19)
public final class C3744oOOooO00 implements InputFilter {
    public final TextView OooO00o;
    public androidx.emoji2.text.OooO0OO.AbstractC0231OooO0oO OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.oOOooO00$OooO00o */
    @InterfaceC1300am(19)
    public static class OooO00o extends androidx.emoji2.text.OooO0OO.AbstractC0231OooO0oO {
        public final Reference<TextView> OooO00o;
        public final Reference<C3744oOOooO00> OooO0O0;

        public OooO00o(TextView textView, C3744oOOooO00 c3744oOOooO00) {
            this.OooO00o = new WeakReference(textView);
            this.OooO0O0 = new WeakReference(c3744oOOooO00);
        }

        @Override // androidx.emoji2.text.OooO0OO.AbstractC0231OooO0oO
        public void OooO0O0() {
            CharSequence text;
            CharSequence charSequenceOooOo;
            super.OooO0O0();
            TextView textView = this.OooO00o.get();
            if (OooO0OO(textView, this.OooO0O0.get()) && textView.isAttachedToWindow() && text != (charSequenceOooOo = androidx.emoji2.text.OooO0OO.OooO0OO().OooOo((text = textView.getText())))) {
                int selectionStart = Selection.getSelectionStart(charSequenceOooOo);
                int selectionEnd = Selection.getSelectionEnd(charSequenceOooOo);
                textView.setText(charSequenceOooOo);
                if (charSequenceOooOo instanceof Spannable) {
                    C3744oOOooO00.OooO0O0((Spannable) charSequenceOooOo, selectionStart, selectionEnd);
                }
            }
        }

        public final boolean OooO0OO(@InterfaceC0711Ka TextView textView, @InterfaceC0711Ka InputFilter inputFilter) {
            InputFilter[] filters;
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return false;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    return true;
                }
            }
            return false;
        }
    }

    public C3744oOOooO00(@InterfaceC1485da TextView textView) {
        this.OooO00o = textView;
    }

    public static void OooO0O0(Spannable spannable, int i, int i2) {
        if (i >= 0 && i2 >= 0) {
            Selection.setSelection(spannable, i, i2);
        } else if (i >= 0) {
            Selection.setSelection(spannable, i);
        } else if (i2 >= 0) {
            Selection.setSelection(spannable, i2);
        }
    }

    public final androidx.emoji2.text.OooO0OO.AbstractC0231OooO0oO OooO00o() {
        if (this.OooO0O0 == null) {
            this.OooO0O0 = new OooO00o(this.OooO00o, this);
        }
        return this.OooO0O0;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        if (this.OooO00o.isInEditMode()) {
            return charSequence;
        }
        int iOooO = androidx.emoji2.text.OooO0OO.OooO0OO().OooO();
        if (iOooO != 0) {
            if (iOooO == 1) {
                if ((i4 == 0 && i3 == 0 && spanned.length() == 0 && charSequence == this.OooO00o.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i != 0 || i2 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i, i2);
                }
                return androidx.emoji2.text.OooO0OO.OooO0OO().OooOoO0(charSequence, 0, charSequence.length());
            }
            if (iOooO != 3) {
                return charSequence;
            }
        }
        androidx.emoji2.text.OooO0OO.OooO0OO().OooOoo0(OooO00o());
        return charSequence;
    }
}
