package com.google.android.material.timepicker;

import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;
import com.ninja.engine.C5637zz;

/* JADX INFO: renamed from: com.google.android.material.timepicker.OooO0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class ViewOnKeyListenerC0432OooO0Oo implements TextView.OnEditorActionListener, View.OnKeyListener {
    public final ChipTextInputComboView OooOOoo;
    public final C5637zz OooOo0;
    public final ChipTextInputComboView OooOo00;
    public boolean OooOo0O = false;

    public ViewOnKeyListenerC0432OooO0Oo(ChipTextInputComboView chipTextInputComboView, ChipTextInputComboView chipTextInputComboView2, C5637zz c5637zz) {
        this.OooOOoo = chipTextInputComboView;
        this.OooOo00 = chipTextInputComboView2;
        this.OooOo0 = c5637zz;
    }

    public void OooO00o() {
        TextInputLayout textInputLayoutOooO0o = this.OooOOoo.OooO0o();
        TextInputLayout textInputLayoutOooO0o2 = this.OooOo00.OooO0o();
        EditText editText = textInputLayoutOooO0o.getEditText();
        EditText editText2 = textInputLayoutOooO0o2.getEditText();
        editText.setImeOptions(268435461);
        editText2.setImeOptions(268435462);
        editText.setOnEditorActionListener(this);
        editText.setOnKeyListener(this);
        editText2.setOnKeyListener(this);
    }

    public final void OooO0O0(EditText editText) {
        if (editText.getSelectionStart() == 0 && editText.length() == 2) {
            editText.getText().clear();
        }
    }

    public final void OooO0OO(int i) {
        this.OooOo00.setChecked(i == 12);
        this.OooOOoo.setChecked(i == 10);
        this.OooOo0.OooOo = i;
    }

    public final boolean OooO0Oo(int i, KeyEvent keyEvent, EditText editText) {
        Editable text = editText.getText();
        if (text == null) {
            return false;
        }
        if (i >= 7 && i <= 16 && keyEvent.getAction() == 1 && editText.getSelectionStart() == 2 && text.length() == 2) {
            OooO0OO(12);
            return true;
        }
        OooO0O0(editText);
        return false;
    }

    public final boolean OooO0o0(int i, KeyEvent keyEvent, EditText editText) {
        if (i == 67 && keyEvent.getAction() == 0 && TextUtils.isEmpty(editText.getText())) {
            OooO0OO(10);
            return true;
        }
        OooO0O0(editText);
        return false;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        boolean z = i == 5;
        if (z) {
            OooO0OO(12);
        }
        return z;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (this.OooOo0O) {
            return false;
        }
        this.OooOo0O = true;
        EditText editText = (EditText) view;
        boolean zOooO0o0 = this.OooOo0.OooOo == 12 ? OooO0o0(i, keyEvent, editText) : OooO0Oo(i, keyEvent, editText);
        this.OooOo0O = false;
        return zOooO0o0;
    }
}
