package com.ninja.engine;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.oOooo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3988oOooo0o {

    @InterfaceC1485da
    public final View OooO00o;
    public Qz OooO0Oo;
    public Qz OooO0o;
    public Qz OooO0o0;
    public int OooO0OO = -1;
    public final C2480o00o0000 OooO0O0 = C2480o00o0000.OooO0O0();

    public C3988oOooo0o(@InterfaceC1485da View view) {
        this.OooO00o = view;
    }

    public void OooO(ColorStateList colorStateList) {
        if (this.OooO0o0 == null) {
            this.OooO0o0 = new Qz();
        }
        Qz qz = this.OooO0o0;
        qz.OooO00o = colorStateList;
        qz.OooO0Oo = true;
        OooO0O0();
    }

    public final boolean OooO00o(@InterfaceC1485da Drawable drawable) {
        if (this.OooO0o == null) {
            this.OooO0o = new Qz();
        }
        Qz qz = this.OooO0o;
        qz.OooO00o();
        ColorStateList colorStateListOooo0oo = C1864jG.Oooo0oo(this.OooO00o);
        if (colorStateListOooo0oo != null) {
            qz.OooO0Oo = true;
            qz.OooO00o = colorStateListOooo0oo;
        }
        PorterDuff.Mode modeOooo = C1864jG.Oooo(this.OooO00o);
        if (modeOooo != null) {
            qz.OooO0OO = true;
            qz.OooO0O0 = modeOooo;
        }
        if (!qz.OooO0Oo && !qz.OooO0OO) {
            return false;
        }
        C2480o00o0000.OooOO0(drawable, qz, this.OooO00o.getDrawableState());
        return true;
    }

    public void OooO0O0() {
        Drawable background = this.OooO00o.getBackground();
        if (background != null) {
            if (OooOO0O() && OooO00o(background)) {
                return;
            }
            Qz qz = this.OooO0o0;
            if (qz != null) {
                C2480o00o0000.OooOO0(background, qz, this.OooO00o.getDrawableState());
                return;
            }
            Qz qz2 = this.OooO0Oo;
            if (qz2 != null) {
                C2480o00o0000.OooOO0(background, qz2, this.OooO00o.getDrawableState());
            }
        }
    }

    public ColorStateList OooO0OO() {
        Qz qz = this.OooO0o0;
        if (qz != null) {
            return qz.OooO00o;
        }
        return null;
    }

    public PorterDuff.Mode OooO0Oo() {
        Qz qz = this.OooO0o0;
        if (qz != null) {
            return qz.OooO0O0;
        }
        return null;
    }

    public void OooO0o(Drawable drawable) {
        this.OooO0OO = -1;
        OooO0oo(null);
        OooO0O0();
    }

    public void OooO0o0(@InterfaceC0711Ka AttributeSet attributeSet, int i) {
        Sz szOooo00O = Sz.Oooo00O(this.OooO00o.getContext(), attributeSet, C5554yj.OooOOO0.o0O0OOO, i, 0);
        View view = this.OooO00o;
        C1864jG.o0OoO0o(view, view.getContext(), C5554yj.OooOOO0.o0O0OOO, attributeSet, szOooo00O.OooOoo0(), i, 0);
        try {
            if (szOooo00O.OooOoo(C5554yj.OooOOO0.o0O0OOOo)) {
                this.OooO0OO = szOooo00O.OooOo0(C5554yj.OooOOO0.o0O0OOOo, -1);
                ColorStateList colorStateListOooO0o = this.OooO0O0.OooO0o(this.OooO00o.getContext(), this.OooO0OO);
                if (colorStateListOooO0o != null) {
                    OooO0oo(colorStateListOooO0o);
                }
            }
            if (szOooo00O.OooOoo(C5554yj.OooOOO0.o0O0OOo)) {
                C1864jG.o000Ooo0(this.OooO00o, szOooo00O.OooO0Oo(C5554yj.OooOOO0.o0O0OOo));
            }
            if (szOooo00O.OooOoo(C5554yj.OooOOO0.o0O0OOoO)) {
                C1864jG.o000OooO(this.OooO00o, C3627oOOOoOO.OooO0o0(szOooo00O.OooOOOO(C5554yj.OooOOO0.o0O0OOoO, -1), null));
            }
        } finally {
            szOooo00O.Oooo0();
        }
    }

    public void OooO0oO(int i) {
        this.OooO0OO = i;
        C2480o00o0000 c2480o00o0000 = this.OooO0O0;
        OooO0oo(c2480o00o0000 != null ? c2480o00o0000.OooO0o(this.OooO00o.getContext(), i) : null);
        OooO0O0();
    }

    public void OooO0oo(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.OooO0Oo == null) {
                this.OooO0Oo = new Qz();
            }
            Qz qz = this.OooO0Oo;
            qz.OooO00o = colorStateList;
            qz.OooO0Oo = true;
        } else {
            this.OooO0Oo = null;
        }
        OooO0O0();
    }

    public void OooOO0(PorterDuff.Mode mode) {
        if (this.OooO0o0 == null) {
            this.OooO0o0 = new Qz();
        }
        Qz qz = this.OooO0o0;
        qz.OooO0O0 = mode;
        qz.OooO0OO = true;
        OooO0O0();
    }

    public final boolean OooOO0O() {
        int i = Build.VERSION.SDK_INT;
        if (i > 21) {
            return this.OooO0Oo != null;
        }
        return i == 21;
    }
}
