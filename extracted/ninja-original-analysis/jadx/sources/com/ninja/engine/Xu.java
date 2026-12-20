package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public class Xu extends LinearLayout {
    public final TextInputLayout OooOOoo;
    public PorterDuff.Mode OooOo;

    @InterfaceC0711Ka
    public CharSequence OooOo0;
    public final TextView OooOo00;
    public final CheckableImageButton OooOo0O;
    public ColorStateList OooOo0o;

    @InterfaceC1485da
    public ImageView.ScaleType OooOoO;
    public int OooOoO0;
    public View.OnLongClickListener OooOoOO;
    public boolean OooOoo0;

    public Xu(TextInputLayout textInputLayout, Sz sz) {
        super(textInputLayout.getContext());
        this.OooOOoo = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, C4373oo0oo0oo.OooO0O0));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(C1293ak.OooOO0O.OoooO0, (ViewGroup) this, false);
        this.OooOo0O = checkableImageButton;
        C4548ooOOOO0o.OooO0o0(checkableImageButton);
        C2515o00oO000 c2515o00oO000 = new C2515o00oO000(getContext());
        this.OooOo00 = c2515o00oO000;
        OooOO0(sz);
        OooO(sz);
        addView(checkableImageButton);
        addView(c2515o00oO000);
    }

    public final void OooO(Sz sz) {
        this.OooOo00.setVisibility(8);
        this.OooOo00.setId(C1293ak.C1297OooO0oo.o00ooo0O);
        this.OooOo00.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        C1864jG.o000OOoO(this.OooOo00, 1);
        OooOOOo(sz.OooOo0(C1293ak.OooOOOO.oo0Oo000, 0));
        if (sz.OooOoo(C1293ak.OooOOOO.oo0Oo00)) {
            OooOOo0(sz.OooO0Oo(C1293ak.OooOOOO.oo0Oo00));
        }
        OooOOOO(sz.OooOo(C1293ak.OooOOOO.oo0OOooo));
    }

    @InterfaceC0711Ka
    public CharSequence OooO00o() {
        return this.OooOo0;
    }

    @InterfaceC0711Ka
    public ColorStateList OooO0O0() {
        return this.OooOo00.getTextColors();
    }

    public int OooO0OO() {
        return C1864jG.o00Oo0(this) + C1864jG.o00Oo0(this.OooOo00) + (OooOO0o() ? this.OooOo0O.getMeasuredWidth() + Q0.OooO0O0((ViewGroup.MarginLayoutParams) this.OooOo0O.getLayoutParams()) : 0);
    }

    @InterfaceC1485da
    public TextView OooO0Oo() {
        return this.OooOo00;
    }

    @InterfaceC0711Ka
    public Drawable OooO0o() {
        return this.OooOo0O.getDrawable();
    }

    @InterfaceC0711Ka
    public CharSequence OooO0o0() {
        return this.OooOo0O.getContentDescription();
    }

    public int OooO0oO() {
        return this.OooOoO0;
    }

    @InterfaceC1485da
    public ImageView.ScaleType OooO0oo() {
        return this.OooOoO;
    }

    public final void OooOO0(Sz sz) {
        if (C1795i5.OooOO0(getContext())) {
            Q0.OooO0oO((ViewGroup.MarginLayoutParams) this.OooOo0O.getLayoutParams(), 0);
        }
        OooOo0O(null);
        OooOo0o(null);
        if (sz.OooOoo(C1293ak.OooOOOO.oo0Oo0oO)) {
            this.OooOo0o = C1795i5.OooO0O0(getContext(), sz, C1293ak.OooOOOO.oo0Oo0oO);
        }
        if (sz.OooOoo(C1293ak.OooOOOO.oo0Oo0oo)) {
            this.OooOo = C5013qH.OooOo0(sz.OooOOOO(C1293ak.OooOOOO.oo0Oo0oo, -1), null);
        }
        if (sz.OooOoo(C1293ak.OooOOOO.oo0Oo0Oo)) {
            OooOo00(sz.OooO0oo(C1293ak.OooOOOO.oo0Oo0Oo));
            if (sz.OooOoo(C1293ak.OooOOOO.oo0Oo0OO)) {
                OooOOoo(sz.OooOo(C1293ak.OooOOOO.oo0Oo0OO));
            }
            OooOOo(sz.OooO00o(C1293ak.OooOOOO.oo0Oo0O0, true));
        }
        OooOo0(sz.OooO0oO(C1293ak.OooOOOO.oo0Oo0o0, getResources().getDimensionPixelSize(C1293ak.OooO0o.oO0Oo)));
        if (sz.OooOoo(C1293ak.OooOOOO.oo0Oo0o)) {
            OooOo(C4548ooOOOO0o.OooO0O0(sz.OooOOOO(C1293ak.OooOOOO.oo0Oo0o, -1)));
        }
    }

    public boolean OooOO0O() {
        return this.OooOo0O.OooO00o();
    }

    public boolean OooOO0o() {
        return this.OooOo0O.getVisibility() == 0;
    }

    public void OooOOO() {
        C4548ooOOOO0o.OooO0Oo(this.OooOOoo, this.OooOo0O, this.OooOo0o);
    }

    public void OooOOO0(boolean z) {
        this.OooOoo0 = z;
        OooOooO();
    }

    public void OooOOOO(@InterfaceC0711Ka CharSequence charSequence) {
        this.OooOo0 = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.OooOo00.setText(charSequence);
        OooOooO();
    }

    public void OooOOOo(@InterfaceC5439ww int i) {
        Ny.OooOooO(this.OooOo00, i);
    }

    public void OooOOo(boolean z) {
        this.OooOo0O.setCheckable(z);
    }

    public void OooOOo0(@InterfaceC1485da ColorStateList colorStateList) {
        this.OooOo00.setTextColor(colorStateList);
    }

    public void OooOOoo(@InterfaceC0711Ka CharSequence charSequence) {
        if (OooO0o0() != charSequence) {
            this.OooOo0O.setContentDescription(charSequence);
        }
    }

    public void OooOo(@InterfaceC1485da ImageView.ScaleType scaleType) {
        this.OooOoO = scaleType;
        C4548ooOOOO0o.OooOO0(this.OooOo0O, scaleType);
    }

    public void OooOo0(@InterfaceC5553yi int i) {
        if (i < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i != this.OooOoO0) {
            this.OooOoO0 = i;
            C4548ooOOOO0o.OooO0oO(this.OooOo0O, i);
        }
    }

    public void OooOo00(@InterfaceC0711Ka Drawable drawable) {
        this.OooOo0O.setImageDrawable(drawable);
        if (drawable != null) {
            C4548ooOOOO0o.OooO00o(this.OooOOoo, this.OooOo0O, this.OooOo0o, this.OooOo);
            OooOoOO(true);
            OooOOO();
        } else {
            OooOoOO(false);
            OooOo0O(null);
            OooOo0o(null);
            OooOOoo(null);
        }
    }

    public void OooOo0O(@InterfaceC0711Ka View.OnClickListener onClickListener) {
        C4548ooOOOO0o.OooO0oo(this.OooOo0O, onClickListener, this.OooOoOO);
    }

    public void OooOo0o(@InterfaceC0711Ka View.OnLongClickListener onLongClickListener) {
        this.OooOoOO = onLongClickListener;
        C4548ooOOOO0o.OooO(this.OooOo0O, onLongClickListener);
    }

    public void OooOoO(@InterfaceC0711Ka PorterDuff.Mode mode) {
        if (this.OooOo != mode) {
            this.OooOo = mode;
            C4548ooOOOO0o.OooO00o(this.OooOOoo, this.OooOo0O, this.OooOo0o, mode);
        }
    }

    public void OooOoO0(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.OooOo0o != colorStateList) {
            this.OooOo0o = colorStateList;
            C4548ooOOOO0o.OooO00o(this.OooOOoo, this.OooOo0O, colorStateList, this.OooOo);
        }
    }

    public void OooOoOO(boolean z) {
        if (OooOO0o() != z) {
            this.OooOo0O.setVisibility(z ? 0 : 8);
            OooOoo();
            OooOooO();
        }
    }

    public void OooOoo() {
        EditText editText = this.OooOOoo.OooOo0O;
        if (editText == null) {
            return;
        }
        C1864jG.o000ooO(this.OooOo00, OooOO0o() ? 0 : C1864jG.o00Oo0(editText), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(C1293ak.OooO0o.o0Oo0O), editText.getCompoundPaddingBottom());
    }

    public void OooOoo0(@InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
        View view;
        if (this.OooOo00.getVisibility() == 0) {
            c2247o0000OOO.o000O(this.OooOo00);
            view = this.OooOo00;
        } else {
            view = this.OooOo0O;
        }
        c2247o0000OOO.o000oo0O(view);
    }

    public final void OooOooO() {
        int i = (this.OooOo0 == null || this.OooOoo0) ? 8 : 0;
        setVisibility((this.OooOo0O.getVisibility() == 0 || i == 0) ? 0 : 8);
        this.OooOo00.setVisibility(i);
        this.OooOOoo.o00000O();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        OooOoo();
    }
}
