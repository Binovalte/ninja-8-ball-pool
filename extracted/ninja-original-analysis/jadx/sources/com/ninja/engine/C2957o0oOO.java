package com.ninja.engine;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;

/* JADX INFO: renamed from: com.ninja.engine.o0oOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public class C2957o0oOO {

    @InterfaceC1485da
    public final CheckedTextView OooO00o;
    public boolean OooO0o;
    public ColorStateList OooO0O0 = null;
    public PorterDuff.Mode OooO0OO = null;
    public boolean OooO0Oo = false;
    public boolean OooO0o0 = false;

    public C2957o0oOO(@InterfaceC1485da CheckedTextView checkedTextView) {
        this.OooO00o = checkedTextView;
    }

    public void OooO00o() {
        Drawable drawableOooO00o = C3026o0oOoooo.OooO00o(this.OooO00o);
        if (drawableOooO00o != null) {
            if (this.OooO0Oo || this.OooO0o0) {
                Drawable drawableMutate = C3603oOOOOoO.OooOOo(drawableOooO00o).mutate();
                if (this.OooO0Oo) {
                    C3603oOOOOoO.OooOOOO(drawableMutate, this.OooO0O0);
                }
                if (this.OooO0o0) {
                    C3603oOOOOoO.OooOOOo(drawableMutate, this.OooO0OO);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.OooO00o.getDrawableState());
                }
                this.OooO00o.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    public ColorStateList OooO0O0() {
        return this.OooO0O0;
    }

    public PorterDuff.Mode OooO0OO() {
        return this.OooO0OO;
    }

    public void OooO0Oo(@InterfaceC0711Ka AttributeSet attributeSet, int i) {
        int iOooOo0;
        int iOooOo1;
        Sz szOooo00O = Sz.Oooo00O(this.OooO00o.getContext(), attributeSet, C5554yj.OooOOO0.o00OO0o, i, 0);
        CheckedTextView checkedTextView = this.OooO00o;
        C1864jG.o0OoO0o(checkedTextView, checkedTextView.getContext(), C5554yj.OooOOO0.o00OO0o, attributeSet, szOooo00O.OooOoo0(), i, 0);
        try {
            if (szOooo00O.OooOoo(C5554yj.OooOOO0.o00OO0oo) && (iOooOo1 = szOooo00O.OooOo0(C5554yj.OooOOO0.o00OO0oo, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.OooO00o;
                    checkedTextView2.setCheckMarkDrawable(C2503o00o0o0O.OooO0O0(checkedTextView2.getContext(), iOooOo1));
                } catch (Resources.NotFoundException unused) {
                    if (szOooo00O.OooOoo(C5554yj.OooOOO0.o00OO0oO)) {
                        CheckedTextView checkedTextView3 = this.OooO00o;
                        checkedTextView3.setCheckMarkDrawable(C2503o00o0o0O.OooO0O0(checkedTextView3.getContext(), iOooOo0));
                    }
                }
            } else if (szOooo00O.OooOoo(C5554yj.OooOOO0.o00OO0oO) && (iOooOo0 = szOooo00O.OooOo0(C5554yj.OooOOO0.o00OO0oO, 0)) != 0) {
                CheckedTextView checkedTextView4 = this.OooO00o;
                checkedTextView4.setCheckMarkDrawable(C2503o00o0o0O.OooO0O0(checkedTextView4.getContext(), iOooOo0));
            }
            if (szOooo00O.OooOoo(C5554yj.OooOOO0.oo0O)) {
                C3026o0oOoooo.OooO0Oo(this.OooO00o, szOooo00O.OooO0Oo(C5554yj.OooOOO0.oo0O));
            }
            if (szOooo00O.OooOoo(C5554yj.OooOOO0.o00OO)) {
                C3026o0oOoooo.OooO0o0(this.OooO00o, C3627oOOOoOO.OooO0o0(szOooo00O.OooOOOO(C5554yj.OooOOO0.o00OO, -1), null));
            }
        } finally {
            szOooo00O.Oooo0();
        }
    }

    public void OooO0o(ColorStateList colorStateList) {
        this.OooO0O0 = colorStateList;
        this.OooO0Oo = true;
        OooO00o();
    }

    public void OooO0o0() {
        if (this.OooO0o) {
            this.OooO0o = false;
        } else {
            this.OooO0o = true;
            OooO00o();
        }
    }

    public void OooO0oO(@InterfaceC0711Ka PorterDuff.Mode mode) {
        this.OooO0OO = mode;
        this.OooO0o0 = true;
        OooO00o();
    }
}
