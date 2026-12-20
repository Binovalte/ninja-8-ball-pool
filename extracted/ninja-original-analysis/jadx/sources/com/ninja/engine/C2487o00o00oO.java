package com.ninja.engine;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.ninja.engine.o00o00oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C2487o00o00oO {

    @InterfaceC1485da
    public final ImageView OooO00o;
    public Qz OooO0O0;
    public Qz OooO0OO;
    public Qz OooO0Oo;
    public int OooO0o0 = 0;

    public C2487o00o00oO(@InterfaceC1485da ImageView imageView) {
        this.OooO00o = imageView;
    }

    public void OooO(int i) {
        if (i != 0) {
            Drawable drawableOooO0O0 = C2503o00o0o0O.OooO0O0(this.OooO00o.getContext(), i);
            if (drawableOooO0O0 != null) {
                C3627oOOOoOO.OooO0O0(drawableOooO0O0);
            }
            this.OooO00o.setImageDrawable(drawableOooO0O0);
        } else {
            this.OooO00o.setImageDrawable(null);
        }
        OooO0OO();
    }

    public final boolean OooO00o(@InterfaceC1485da Drawable drawable) {
        if (this.OooO0Oo == null) {
            this.OooO0Oo = new Qz();
        }
        Qz qz = this.OooO0Oo;
        qz.OooO00o();
        ColorStateList colorStateListOooO00o = C4595ooOOoo0o.OooO00o(this.OooO00o);
        if (colorStateListOooO00o != null) {
            qz.OooO0Oo = true;
            qz.OooO00o = colorStateListOooO00o;
        }
        PorterDuff.Mode modeOooO0O0 = C4595ooOOoo0o.OooO0O0(this.OooO00o);
        if (modeOooO0O0 != null) {
            qz.OooO0OO = true;
            qz.OooO0O0 = modeOooO0O0;
        }
        if (!qz.OooO0Oo && !qz.OooO0OO) {
            return false;
        }
        C2480o00o0000.OooOO0(drawable, qz, this.OooO00o.getDrawableState());
        return true;
    }

    public void OooO0O0() {
        if (this.OooO00o.getDrawable() != null) {
            this.OooO00o.getDrawable().setLevel(this.OooO0o0);
        }
    }

    public void OooO0OO() {
        Drawable drawable = this.OooO00o.getDrawable();
        if (drawable != null) {
            C3627oOOOoOO.OooO0O0(drawable);
        }
        if (drawable != null) {
            if (OooOOO0() && OooO00o(drawable)) {
                return;
            }
            Qz qz = this.OooO0OO;
            if (qz != null) {
                C2480o00o0000.OooOO0(drawable, qz, this.OooO00o.getDrawableState());
                return;
            }
            Qz qz2 = this.OooO0O0;
            if (qz2 != null) {
                C2480o00o0000.OooOO0(drawable, qz2, this.OooO00o.getDrawableState());
            }
        }
    }

    public ColorStateList OooO0Oo() {
        Qz qz = this.OooO0OO;
        if (qz != null) {
            return qz.OooO00o;
        }
        return null;
    }

    public boolean OooO0o() {
        return !(this.OooO00o.getBackground() instanceof RippleDrawable);
    }

    public PorterDuff.Mode OooO0o0() {
        Qz qz = this.OooO0OO;
        if (qz != null) {
            return qz.OooO0O0;
        }
        return null;
    }

    public void OooO0oO(AttributeSet attributeSet, int i) {
        int iOooOo0;
        Sz szOooo00O = Sz.Oooo00O(this.OooO00o.getContext(), attributeSet, C5554yj.OooOOO0.OooooO0, i, 0);
        ImageView imageView = this.OooO00o;
        C1864jG.o0OoO0o(imageView, imageView.getContext(), C5554yj.OooOOO0.OooooO0, attributeSet, szOooo00O.OooOoo0(), i, 0);
        try {
            Drawable drawable = this.OooO00o.getDrawable();
            if (drawable == null && (iOooOo0 = szOooo00O.OooOo0(C5554yj.OooOOO0.OooooOo, -1)) != -1 && (drawable = C2503o00o0o0O.OooO0O0(this.OooO00o.getContext(), iOooOo0)) != null) {
                this.OooO00o.setImageDrawable(drawable);
            }
            if (drawable != null) {
                C3627oOOOoOO.OooO0O0(drawable);
            }
            if (szOooo00O.OooOoo(C5554yj.OooOOO0.Oooooo0)) {
                C4595ooOOoo0o.OooO0OO(this.OooO00o, szOooo00O.OooO0Oo(C5554yj.OooOOO0.Oooooo0));
            }
            if (szOooo00O.OooOoo(C5554yj.OooOOO0.Oooooo)) {
                C4595ooOOoo0o.OooO0Oo(this.OooO00o, C3627oOOOoOO.OooO0o0(szOooo00O.OooOOOO(C5554yj.OooOOO0.Oooooo, -1), null));
            }
        } finally {
            szOooo00O.Oooo0();
        }
    }

    public void OooO0oo(@InterfaceC1485da Drawable drawable) {
        this.OooO0o0 = drawable.getLevel();
    }

    public void OooOO0(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.OooO0O0 == null) {
                this.OooO0O0 = new Qz();
            }
            Qz qz = this.OooO0O0;
            qz.OooO00o = colorStateList;
            qz.OooO0Oo = true;
        } else {
            this.OooO0O0 = null;
        }
        OooO0OO();
    }

    public void OooOO0O(ColorStateList colorStateList) {
        if (this.OooO0OO == null) {
            this.OooO0OO = new Qz();
        }
        Qz qz = this.OooO0OO;
        qz.OooO00o = colorStateList;
        qz.OooO0Oo = true;
        OooO0OO();
    }

    public void OooOO0o(PorterDuff.Mode mode) {
        if (this.OooO0OO == null) {
            this.OooO0OO = new Qz();
        }
        Qz qz = this.OooO0OO;
        qz.OooO0O0 = mode;
        qz.OooO0OO = true;
        OooO0OO();
    }

    public final boolean OooOOO0() {
        int i = Build.VERSION.SDK_INT;
        if (i > 21) {
            return this.OooO0O0 != null;
        }
        return i == 21;
    }
}
