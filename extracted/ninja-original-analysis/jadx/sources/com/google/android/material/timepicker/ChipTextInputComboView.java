package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.chip.Chip;
import com.google.android.material.textfield.TextInputLayout;
import com.ninja.engine.C0918OoooOOo;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C5013qH;
import com.ninja.engine.C5637zz;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.PH;
import com.ninja.engine.Qy;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class ChipTextInputComboView extends FrameLayout implements Checkable {
    public final Chip OooOOoo;
    public final EditText OooOo0;
    public final TextInputLayout OooOo00;
    public TextWatcher OooOo0O;
    public TextView OooOo0o;

    public class OooO0O0 extends Qy {
        public static final String OooOo00 = "00";

        public OooO0O0() {
        }

        @Override // com.ninja.engine.Qy, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.OooOOoo.setText(ChipTextInputComboView.this.OooO0Oo(OooOo00));
                return;
            }
            String strOooO0Oo = ChipTextInputComboView.this.OooO0Oo(editable);
            Chip chip = ChipTextInputComboView.this.OooOOoo;
            if (TextUtils.isEmpty(strOooO0Oo)) {
                strOooO0Oo = ChipTextInputComboView.this.OooO0Oo(OooOo00);
            }
            chip.setText(strOooO0Oo);
        }
    }

    public ChipTextInputComboView(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public void OooO(CharSequence charSequence) {
        this.OooOo0o.setText(charSequence);
    }

    public void OooO0OO(InputFilter inputFilter) {
        InputFilter[] filters = this.OooOo0.getFilters();
        InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
        inputFilterArr[filters.length] = inputFilter;
        this.OooOo0.setFilters(inputFilterArr);
    }

    public final String OooO0Oo(CharSequence charSequence) {
        return C5637zz.OooO00o(getResources(), charSequence);
    }

    public TextInputLayout OooO0o() {
        return this.OooOo00;
    }

    @PH
    public CharSequence OooO0o0() {
        return this.OooOOoo.getText();
    }

    public void OooO0oO(C0918OoooOOo c0918OoooOOo) {
        C1864jG.o000OOO(this.OooOOoo, c0918OoooOOo);
    }

    public void OooO0oo(boolean z) {
        this.OooOo0.setCursorVisible(z);
    }

    public void OooOO0(CharSequence charSequence) {
        String strOooO0Oo = OooO0Oo(charSequence);
        this.OooOOoo.setText(strOooO0Oo);
        if (TextUtils.isEmpty(strOooO0Oo)) {
            return;
        }
        this.OooOo0.removeTextChangedListener(this.OooOo0O);
        this.OooOo0.setText(strOooO0Oo);
        this.OooOo0.addTextChangedListener(this.OooOo0O);
    }

    public final void OooOO0O() {
        if (Build.VERSION.SDK_INT >= 24) {
            this.OooOo0.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.OooOOoo.isChecked();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        OooOO0O();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        this.OooOOoo.setChecked(z);
        this.OooOo0.setVisibility(z ? 0 : 4);
        this.OooOOoo.setVisibility(z ? 8 : 0);
        if (isChecked()) {
            C5013qH.OooOoO(this.OooOo0, false);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(@InterfaceC0711Ka View.OnClickListener onClickListener) {
        this.OooOOoo.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        this.OooOOoo.setTag(i, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.OooOOoo.toggle();
    }

    public ChipTextInputComboView(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ChipTextInputComboView(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Chip chip = (Chip) layoutInflaterFrom.inflate(C1293ak.OooOO0O.OoooooO, (ViewGroup) this, false);
        this.OooOOoo = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) layoutInflaterFrom.inflate(C1293ak.OooOO0O.Ooooooo, (ViewGroup) this, false);
        this.OooOo00 = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.OooOo0 = editText;
        editText.setVisibility(4);
        OooO0O0 oooO0O0 = new OooO0O0();
        this.OooOo0O = oooO0O0;
        editText.addTextChangedListener(oooO0O0);
        OooOO0O();
        addView(chip);
        addView(textInputLayout);
        this.OooOo0o = (TextView) findViewById(C1293ak.C1297OooO0oo.o00O0O0O);
        editText.setId(C1864jG.OooOooO());
        C1864jG.o000o0oO(this.OooOo0o, editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }
}
