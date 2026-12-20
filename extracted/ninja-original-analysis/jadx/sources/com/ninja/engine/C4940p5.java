package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.p5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4940p5 extends C1311ax {
    public int[] o00000;

    @InterfaceC0711Ka
    public ColorStateList o000000;

    @InterfaceC1485da
    public PorterDuff.Mode o000000O;
    public int[] o000000o;

    @InterfaceC0711Ka
    public ColorStateList o000OOo;

    @InterfaceC1485da
    public PorterDuff.Mode o0O0O00;

    @InterfaceC0711Ka
    public ColorStateList o0OO00O;

    @InterfaceC0711Ka
    public Drawable o0OOO0o;

    @InterfaceC0711Ka
    public Drawable o0Oo0oo;

    @InterfaceC0711Ka
    public Drawable o0ooOO0;

    @InterfaceC0711Ka
    public Drawable o0ooOOo;

    @InterfaceC5553yi
    public int o0ooOoO;

    @InterfaceC0711Ka
    public ColorStateList oo0o0Oo;
    public static final int o00000O0 = C1293ak.OooOOO.ooOOooOo;
    public static final int[] o00000O = {C1293ak.OooO0OO.oO0OOOoO};

    public C4940p5(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public static void OooOo00(@InterfaceC0711Ka Drawable drawable, @InterfaceC0711Ka ColorStateList colorStateList, @InterfaceC1485da int[] iArr, @InterfaceC1485da int[] iArr2, float f) {
        if (drawable == null || colorStateList == null) {
            return;
        }
        C3603oOOOOoO.OooOOO(drawable, C3179oO000o0o.OooOO0(colorStateList.getColorForState(iArr, 0), colorStateList.getColorForState(iArr2, 0), f));
    }

    public final void OooOOo() {
        this.o0ooOO0 = C3630oOOOoOOo.OooO0OO(this.o0ooOO0, this.o0OO00O, getThumbTintMode());
        this.o0ooOOo = C3630oOOOoOOo.OooO0OO(this.o0ooOOo, this.oo0o0Oo, this.o0O0O00);
        OooOo0();
        Drawable drawable = this.o0ooOO0;
        Drawable drawable2 = this.o0ooOOo;
        int i = this.o0ooOoO;
        super.setThumbDrawable(C3630oOOOoOOo.OooO0O0(drawable, drawable2, i, i));
        refreshDrawableState();
    }

    public final void OooOOoo() {
        this.o0OOO0o = C3630oOOOoOOo.OooO0OO(this.o0OOO0o, this.o000OOo, getTrackTintMode());
        this.o0Oo0oo = C3630oOOOoOOo.OooO0OO(this.o0Oo0oo, this.o000000, this.o000000O);
        OooOo0();
        Drawable layerDrawable = this.o0OOO0o;
        if (layerDrawable != null && this.o0Oo0oo != null) {
            layerDrawable = new LayerDrawable(new Drawable[]{this.o0OOO0o, this.o0Oo0oo});
        } else if (layerDrawable == null) {
            layerDrawable = this.o0Oo0oo;
        }
        if (layerDrawable != null) {
            setSwitchMinWidth(layerDrawable.getIntrinsicWidth());
        }
        super.setTrackDrawable(layerDrawable);
    }

    public final void OooOo0() {
        if (this.o0OO00O == null && this.oo0o0Oo == null && this.o000OOo == null && this.o000000 == null) {
            return;
        }
        float thumbPosition = getThumbPosition();
        ColorStateList colorStateList = this.o0OO00O;
        if (colorStateList != null) {
            OooOo00(this.o0ooOO0, colorStateList, this.o000000o, this.o00000, thumbPosition);
        }
        ColorStateList colorStateList2 = this.oo0o0Oo;
        if (colorStateList2 != null) {
            OooOo00(this.o0ooOOo, colorStateList2, this.o000000o, this.o00000, thumbPosition);
        }
        ColorStateList colorStateList3 = this.o000OOo;
        if (colorStateList3 != null) {
            OooOo00(this.o0OOO0o, colorStateList3, this.o000000o, this.o00000, thumbPosition);
        }
        ColorStateList colorStateList4 = this.o000000;
        if (colorStateList4 != null) {
            OooOo00(this.o0Oo0oo, colorStateList4, this.o000000o, this.o00000, thumbPosition);
        }
    }

    @Override // com.ninja.engine.C1311ax
    @InterfaceC0711Ka
    public Drawable getThumbDrawable() {
        return this.o0ooOO0;
    }

    @InterfaceC0711Ka
    public Drawable getThumbIconDrawable() {
        return this.o0ooOOo;
    }

    @InterfaceC5553yi
    public int getThumbIconSize() {
        return this.o0ooOoO;
    }

    @InterfaceC0711Ka
    public ColorStateList getThumbIconTintList() {
        return this.oo0o0Oo;
    }

    @InterfaceC1485da
    public PorterDuff.Mode getThumbIconTintMode() {
        return this.o0O0O00;
    }

    @Override // com.ninja.engine.C1311ax
    @InterfaceC0711Ka
    public ColorStateList getThumbTintList() {
        return this.o0OO00O;
    }

    @InterfaceC0711Ka
    public Drawable getTrackDecorationDrawable() {
        return this.o0Oo0oo;
    }

    @InterfaceC0711Ka
    public ColorStateList getTrackDecorationTintList() {
        return this.o000000;
    }

    @InterfaceC1485da
    public PorterDuff.Mode getTrackDecorationTintMode() {
        return this.o000000O;
    }

    @Override // com.ninja.engine.C1311ax
    @InterfaceC0711Ka
    public Drawable getTrackDrawable() {
        return this.o0OOO0o;
    }

    @Override // com.ninja.engine.C1311ax
    @InterfaceC0711Ka
    public ColorStateList getTrackTintList() {
        return this.o000OOo;
    }

    @Override // android.view.View
    public void invalidate() {
        OooOo0();
        super.invalidate();
    }

    @Override // com.ninja.engine.C1311ax, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (this.o0ooOOo != null) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, o00000O);
        }
        this.o000000o = C3630oOOOoOOo.OooOO0(iArrOnCreateDrawableState);
        this.o00000 = C3630oOOOoOOo.OooO0o(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    @Override // com.ninja.engine.C1311ax
    public void setThumbDrawable(@InterfaceC0711Ka Drawable drawable) {
        this.o0ooOO0 = drawable;
        OooOOo();
    }

    public void setThumbIconDrawable(@InterfaceC0711Ka Drawable drawable) {
        this.o0ooOOo = drawable;
        OooOOo();
    }

    public void setThumbIconResource(@InterfaceC3612oOOOo00 int i) {
        setThumbIconDrawable(C2503o00o0o0O.OooO0O0(getContext(), i));
    }

    public void setThumbIconSize(@InterfaceC5553yi int i) {
        if (this.o0ooOoO != i) {
            this.o0ooOoO = i;
            OooOOo();
        }
    }

    public void setThumbIconTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.oo0o0Oo = colorStateList;
        OooOOo();
    }

    public void setThumbIconTintMode(@InterfaceC1485da PorterDuff.Mode mode) {
        this.o0O0O00 = mode;
        OooOOo();
    }

    @Override // com.ninja.engine.C1311ax
    public void setThumbTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.o0OO00O = colorStateList;
        OooOOo();
    }

    @Override // com.ninja.engine.C1311ax
    public void setThumbTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        super.setThumbTintMode(mode);
        OooOOo();
    }

    public void setTrackDecorationDrawable(@InterfaceC0711Ka Drawable drawable) {
        this.o0Oo0oo = drawable;
        OooOOoo();
    }

    public void setTrackDecorationResource(@InterfaceC3612oOOOo00 int i) {
        setTrackDecorationDrawable(C2503o00o0o0O.OooO0O0(getContext(), i));
    }

    public void setTrackDecorationTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.o000000 = colorStateList;
        OooOOoo();
    }

    public void setTrackDecorationTintMode(@InterfaceC1485da PorterDuff.Mode mode) {
        this.o000000O = mode;
        OooOOoo();
    }

    @Override // com.ninja.engine.C1311ax
    public void setTrackDrawable(@InterfaceC0711Ka Drawable drawable) {
        this.o0OOO0o = drawable;
        OooOOoo();
    }

    @Override // com.ninja.engine.C1311ax
    public void setTrackTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.o000OOo = colorStateList;
        OooOOoo();
    }

    @Override // com.ninja.engine.C1311ax
    public void setTrackTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        super.setTrackTintMode(mode);
        OooOOoo();
    }

    public C4940p5(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o0o0Oo0O);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C4940p5(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        int i2 = o00000O0;
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        this.o0ooOoO = -1;
        Context context2 = getContext();
        this.o0ooOO0 = super.getThumbDrawable();
        this.o0OO00O = super.getThumbTintList();
        super.setThumbTintList(null);
        this.o0OOO0o = super.getTrackDrawable();
        this.o000OOo = super.getTrackTintList();
        super.setTrackTintList(null);
        Sz szOooOO0o = Ry.OooOO0o(context2, attributeSet, C1293ak.OooOOOO.oOOOO0oo, i, i2, new int[0]);
        this.o0ooOOo = szOooOO0o.OooO0oo(C1293ak.OooOOOO.oOo0o);
        this.o0ooOoO = szOooOO0o.OooO0oO(C1293ak.OooOOOO.oOOOO, -1);
        this.oo0o0Oo = szOooOO0o.OooO0Oo(C1293ak.OooOOOO.oOOOOOoo);
        int iOooOOOO = szOooOO0o.OooOOOO(C1293ak.OooOOOO.oOOOOo00, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.o0O0O00 = C5013qH.OooOo0(iOooOOOO, mode);
        this.o0Oo0oo = szOooOO0o.OooO0oo(C1293ak.OooOOOO.oOOOOo0);
        this.o000000 = szOooOO0o.OooO0Oo(C1293ak.OooOOOO.oOOOOo0O);
        this.o000000O = C5013qH.OooOo0(szOooOO0o.OooOOOO(C1293ak.OooOOOO.oOOOOo0o, -1), mode);
        szOooOO0o.Oooo0();
        setEnforceSwitchWidth(false);
        OooOOo();
        OooOOoo();
    }
}
