package com.ninja.engine;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.ninja.engine.oOOooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
@InterfaceC1300am(19)
public final class C3742oOOooO implements TextWatcher {
    public final EditText OooOOoo;
    public androidx.emoji2.text.OooO0OO.AbstractC0231OooO0oO OooOo0;
    public final boolean OooOo00;
    public int OooOo0O = Integer.MAX_VALUE;
    public int OooOo0o = 0;
    public boolean OooOo = true;

    /* JADX INFO: renamed from: com.ninja.engine.oOOooO$OooO00o */
    @InterfaceC1300am(19)
    public static class OooO00o extends androidx.emoji2.text.OooO0OO.AbstractC0231OooO0oO {
        public final Reference<EditText> OooO00o;

        public OooO00o(EditText editText) {
            this.OooO00o = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.OooO0OO.AbstractC0231OooO0oO
        public void OooO0O0() {
            super.OooO0O0();
            C3742oOOooO.OooO0o0(this.OooO00o.get(), 1);
        }
    }

    public C3742oOOooO(EditText editText, boolean z) {
        this.OooOOoo = editText;
        this.OooOo00 = z;
    }

    public static void OooO0o0(@InterfaceC0711Ka EditText editText, int i) {
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.OooO0OO.OooO0OO().OooOo(editableText);
            C3744oOOooO00.OooO0O0(editableText, selectionStart, selectionEnd);
        }
    }

    public final boolean OooO() {
        return (this.OooOo && (this.OooOo00 || androidx.emoji2.text.OooO0OO.OooOOo0())) ? false : true;
    }

    public int OooO00o() {
        return this.OooOo0o;
    }

    public final androidx.emoji2.text.OooO0OO.AbstractC0231OooO0oO OooO0O0() {
        if (this.OooOo0 == null) {
            this.OooOo0 = new OooO00o(this.OooOOoo);
        }
        return this.OooOo0;
    }

    public int OooO0OO() {
        return this.OooOo0O;
    }

    public boolean OooO0Oo() {
        return this.OooOo;
    }

    public void OooO0o(int i) {
        this.OooOo0o = i;
    }

    public void OooO0oO(boolean z) {
        if (this.OooOo != z) {
            if (this.OooOo0 != null) {
                androidx.emoji2.text.OooO0OO.OooO0OO().Oooo000(this.OooOo0);
            }
            this.OooOo = z;
            if (z) {
                OooO0o0(this.OooOOoo, androidx.emoji2.text.OooO0OO.OooO0OO().OooO());
            }
        }
    }

    public void OooO0oo(int i) {
        this.OooOo0O = i;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (this.OooOOoo.isInEditMode() || OooO() || i2 > i3 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iOooO = androidx.emoji2.text.OooO0OO.OooO0OO().OooO();
        if (iOooO != 0) {
            if (iOooO == 1) {
                androidx.emoji2.text.OooO0OO.OooO0OO().OooOoOO((Spannable) charSequence, i, i + i3, this.OooOo0O, this.OooOo0o);
                return;
            } else if (iOooO != 3) {
                return;
            }
        }
        androidx.emoji2.text.OooO0OO.OooO0OO().OooOoo0(OooO0O0());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
