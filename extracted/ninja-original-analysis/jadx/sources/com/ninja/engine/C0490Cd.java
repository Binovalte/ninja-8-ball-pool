package com.ninja.engine;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;

/* JADX INFO: renamed from: com.ninja.engine.Cd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0490Cd extends AbstractC3780oOo00O0 {

    @InterfaceC0711Ka
    public EditText OooO0o;
    public int OooO0o0;
    public final View.OnClickListener OooO0oO;

    public C0490Cd(@InterfaceC1485da com.google.android.material.textfield.OooO00o oooO00o, @InterfaceC3612oOOOo00 int i) {
        super(oooO00o);
        this.OooO0o0 = C1293ak.C1296OooO0oO.o00000oo;
        this.OooO0oO = new View.OnClickListener() { // from class: com.ninja.engine.Bd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.OooOOoo.OooOoO0(view);
            }
        };
        if (i != 0) {
            this.OooO0o0 = i;
        }
    }

    public static boolean OooOo(EditText editText) {
        return editText != null && (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void OooOoO0(View view) {
        EditText editText;
        PasswordTransformationMethod passwordTransformationMethod;
        EditText editText2 = this.OooO0o;
        if (editText2 == null) {
            return;
        }
        int selectionEnd = editText2.getSelectionEnd();
        if (OooOo0o()) {
            editText = this.OooO0o;
            passwordTransformationMethod = null;
        } else {
            editText = this.OooO0o;
            passwordTransformationMethod = PasswordTransformationMethod.getInstance();
        }
        editText.setTransformationMethod(passwordTransformationMethod);
        if (selectionEnd >= 0) {
            this.OooO0o.setSelection(selectionEnd);
        }
        OooOOo();
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public void OooO0O0(CharSequence charSequence, int i, int i2, int i3) {
        OooOOo();
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    @InterfaceC1513dw
    public int OooO0OO() {
        return C1293ak.OooOOO0.oooo00o;
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    @InterfaceC3612oOOOo00
    public int OooO0Oo() {
        return this.OooO0o0;
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public View.OnClickListener OooO0o() {
        return this.OooO0oO;
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public boolean OooOO0o() {
        return true;
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public void OooOOO(@InterfaceC0711Ka EditText editText) {
        this.OooO0o = editText;
        OooOOo();
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public boolean OooOOO0() {
        return !OooOo0o();
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public void OooOOoo() {
        if (OooOo(this.OooO0o)) {
            this.OooO0o.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public void OooOo0() {
        EditText editText = this.OooO0o;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    public final boolean OooOo0o() {
        EditText editText = this.OooO0o;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }
}
