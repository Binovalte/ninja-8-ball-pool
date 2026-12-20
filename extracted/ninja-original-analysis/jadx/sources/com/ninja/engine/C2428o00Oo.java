package com.ninja.engine;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;

/* JADX INFO: renamed from: com.ninja.engine.o00Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2428o00Oo {

    @InterfaceC1485da
    public final CompoundButton OooO00o;
    public boolean OooO0o;
    public ColorStateList OooO0O0 = null;
    public PorterDuff.Mode OooO0OO = null;
    public boolean OooO0Oo = false;
    public boolean OooO0o0 = false;

    public C2428o00Oo(@InterfaceC1485da CompoundButton compoundButton) {
        this.OooO00o = compoundButton;
    }

    public void OooO00o() {
        Drawable drawableOooO00o = C3220oO00o000.OooO00o(this.OooO00o);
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
                this.OooO00o.setButtonDrawable(drawableMutate);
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
        Sz szOooo00O = Sz.Oooo00O(this.OooO00o.getContext(), attributeSet, C5554yj.OooOOO0.o00OOO00, i, 0);
        CompoundButton compoundButton = this.OooO00o;
        C1864jG.o0OoO0o(compoundButton, compoundButton.getContext(), C5554yj.OooOOO0.o00OOO00, attributeSet, szOooo00O.OooOoo0(), i, 0);
        try {
            if (szOooo00O.OooOoo(C5554yj.OooOOO0.o00OOO0O) && (iOooOo1 = szOooo00O.OooOo0(C5554yj.OooOOO0.o00OOO0O, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.OooO00o;
                    compoundButton2.setButtonDrawable(C2503o00o0o0O.OooO0O0(compoundButton2.getContext(), iOooOo1));
                } catch (Resources.NotFoundException unused) {
                    if (szOooo00O.OooOoo(C5554yj.OooOOO0.o00OOO0)) {
                        CompoundButton compoundButton3 = this.OooO00o;
                        compoundButton3.setButtonDrawable(C2503o00o0o0O.OooO0O0(compoundButton3.getContext(), iOooOo0));
                    }
                }
            } else if (szOooo00O.OooOoo(C5554yj.OooOOO0.o00OOO0) && (iOooOo0 = szOooo00O.OooOo0(C5554yj.OooOOO0.o00OOO0, 0)) != 0) {
                CompoundButton compoundButton4 = this.OooO00o;
                compoundButton4.setButtonDrawable(C2503o00o0o0O.OooO0O0(compoundButton4.getContext(), iOooOo0));
            }
            if (szOooo00O.OooOoo(C5554yj.OooOOO0.o0o0Oo)) {
                C3220oO00o000.OooO0Oo(this.OooO00o, szOooo00O.OooO0Oo(C5554yj.OooOOO0.o0o0Oo));
            }
            if (szOooo00O.OooOoo(C5554yj.OooOOO0.o00OOO)) {
                C3220oO00o000.OooO0o0(this.OooO00o, C3627oOOOoOO.OooO0o0(szOooo00O.OooOOOO(C5554yj.OooOOO0.o00OOO, -1), null));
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
