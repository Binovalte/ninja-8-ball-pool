package com.ninja.engine;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* JADX INFO: renamed from: com.ninja.engine.o00o0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2501o00o0o extends C2495o00o0OOO {
    public boolean OooO;
    public final SeekBar OooO0Oo;
    public ColorStateList OooO0o;
    public Drawable OooO0o0;
    public PorterDuff.Mode OooO0oO;
    public boolean OooO0oo;

    public C2501o00o0o(SeekBar seekBar) {
        super(seekBar);
        this.OooO0o = null;
        this.OooO0oO = null;
        this.OooO0oo = false;
        this.OooO = false;
        this.OooO0Oo = seekBar;
    }

    @InterfaceC0711Ka
    public Drawable OooO() {
        return this.OooO0o0;
    }

    @Override // com.ninja.engine.C2495o00o0OOO
    public void OooO0OO(AttributeSet attributeSet, int i) {
        super.OooO0OO(attributeSet, i);
        Sz szOooo00O = Sz.Oooo00O(this.OooO0Oo.getContext(), attributeSet, C5554yj.OooOOO0.OoooooO, i, 0);
        SeekBar seekBar = this.OooO0Oo;
        C1864jG.o0OoO0o(seekBar, seekBar.getContext(), C5554yj.OooOOO0.OoooooO, attributeSet, szOooo00O.OooOoo0(), i, 0);
        Drawable drawableOooO = szOooo00O.OooO(C5554yj.OooOOO0.Ooooooo);
        if (drawableOooO != null) {
            this.OooO0Oo.setThumb(drawableOooO);
        }
        OooOOO0(szOooo00O.OooO0oo(C5554yj.OooOOO0.o0OoOo0));
        if (szOooo00O.OooOoo(C5554yj.OooOOO0.o00O0O)) {
            this.OooO0oO = C3627oOOOoOO.OooO0o0(szOooo00O.OooOOOO(C5554yj.OooOOO0.o00O0O, -1), this.OooO0oO);
            this.OooO = true;
        }
        if (szOooo00O.OooOoo(C5554yj.OooOOO0.ooOO)) {
            this.OooO0o = szOooo00O.OooO0Oo(C5554yj.OooOOO0.ooOO);
            this.OooO0oo = true;
        }
        szOooo00O.Oooo0();
        OooO0o();
    }

    public final void OooO0o() {
        Drawable drawable = this.OooO0o0;
        if (drawable != null) {
            if (this.OooO0oo || this.OooO) {
                Drawable drawableOooOOo = C3603oOOOOoO.OooOOo(drawable.mutate());
                this.OooO0o0 = drawableOooOOo;
                if (this.OooO0oo) {
                    C3603oOOOOoO.OooOOOO(drawableOooOOo, this.OooO0o);
                }
                if (this.OooO) {
                    C3603oOOOOoO.OooOOOo(this.OooO0o0, this.OooO0oO);
                }
                if (this.OooO0o0.isStateful()) {
                    this.OooO0o0.setState(this.OooO0Oo.getDrawableState());
                }
            }
        }
    }

    public void OooO0oO(Canvas canvas) {
        if (this.OooO0o0 != null) {
            int max = this.OooO0Oo.getMax();
            if (max > 1) {
                int intrinsicWidth = this.OooO0o0.getIntrinsicWidth();
                int intrinsicHeight = this.OooO0o0.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.OooO0o0.setBounds(-i, -i2, i, i2);
                float width = ((this.OooO0Oo.getWidth() - this.OooO0Oo.getPaddingLeft()) - this.OooO0Oo.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.OooO0Oo.getPaddingLeft(), this.OooO0Oo.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.OooO0o0.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    public void OooO0oo() {
        Drawable drawable = this.OooO0o0;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.OooO0Oo.getDrawableState())) {
            this.OooO0Oo.invalidateDrawable(drawable);
        }
    }

    @InterfaceC0711Ka
    public ColorStateList OooOO0() {
        return this.OooO0o;
    }

    @InterfaceC0711Ka
    public PorterDuff.Mode OooOO0O() {
        return this.OooO0oO;
    }

    public void OooOO0o() {
        Drawable drawable = this.OooO0o0;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    public void OooOOO(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooO0o = colorStateList;
        this.OooO0oo = true;
        OooO0o();
    }

    public void OooOOO0(@InterfaceC0711Ka Drawable drawable) {
        Drawable drawable2 = this.OooO0o0;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.OooO0o0 = drawable;
        if (drawable != null) {
            drawable.setCallback(this.OooO0Oo);
            C3603oOOOOoO.OooOOO0(drawable, this.OooO0Oo.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.OooO0Oo.getDrawableState());
            }
            OooO0o();
        }
        this.OooO0Oo.invalidate();
    }

    public void OooOOOO(@InterfaceC0711Ka PorterDuff.Mode mode) {
        this.OooO0oO = mode;
        this.OooO = true;
        OooO0o();
    }
}
