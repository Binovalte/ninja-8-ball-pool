package com.ninja.engine;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: renamed from: com.ninja.engine.v1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C5326v1 {

    @InterfaceC3028o0oo0000(api = 21)
    public static final boolean OooOo0;
    public static final boolean OooOo0O;

    @InterfaceC0711Ka
    public PorterDuff.Mode OooO;
    public final MaterialButton OooO00o;

    @InterfaceC1485da
    public C0668Iq OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;
    public int OooO0o;
    public int OooO0o0;
    public int OooO0oO;
    public int OooO0oo;

    @InterfaceC0711Ka
    public ColorStateList OooOO0;

    @InterfaceC0711Ka
    public ColorStateList OooOO0O;

    @InterfaceC0711Ka
    public ColorStateList OooOO0o;

    @InterfaceC0711Ka
    public Drawable OooOOO0;
    public boolean OooOOo0;
    public LayerDrawable OooOOoo;
    public int OooOo00;
    public boolean OooOOO = false;
    public boolean OooOOOO = false;
    public boolean OooOOOo = false;
    public boolean OooOOo = true;

    static {
        int i = Build.VERSION.SDK_INT;
        OooOo0 = true;
        OooOo0O = i <= 22;
    }

    public C5326v1(MaterialButton materialButton, @InterfaceC1485da C0668Iq c0668Iq) {
        this.OooO00o = materialButton;
        this.OooO0O0 = c0668Iq;
    }

    @InterfaceC1485da
    public C0668Iq OooO() {
        return this.OooO0O0;
    }

    public final Drawable OooO00o() {
        C1851j5 c1851j5 = new C1851j5(this.OooO0O0);
        c1851j5.OoooOoo(this.OooO00o.getContext());
        C3603oOOOOoO.OooOOOO(c1851j5, this.OooOO0);
        PorterDuff.Mode mode = this.OooO;
        if (mode != null) {
            C3603oOOOOoO.OooOOOo(c1851j5, mode);
        }
        c1851j5.o000000o(this.OooO0oo, this.OooOO0O);
        C1851j5 c1851j6 = new C1851j5(this.OooO0O0);
        c1851j6.setTint(0);
        c1851j6.o000000O(this.OooO0oo, this.OooOOO ? H1.OooO0Oo(this.OooO00o, C1293ak.OooO0OO.o00OoOO) : 0);
        if (OooOo0) {
            C1851j5 c1851j7 = new C1851j5(this.OooO0O0);
            this.OooOOO0 = c1851j7;
            C3603oOOOOoO.OooOOO(c1851j7, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(C5184sn.OooO0o0(this.OooOO0o), Oooo0o0(new LayerDrawable(new Drawable[]{c1851j6, c1851j5})), this.OooOOO0);
            this.OooOOoo = rippleDrawable;
            return rippleDrawable;
        }
        C5125rn c5125rn = new C5125rn(this.OooO0O0);
        this.OooOOO0 = c5125rn;
        C3603oOOOOoO.OooOOOO(c5125rn, C5184sn.OooO0o0(this.OooOO0o));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{c1851j6, c1851j5, this.OooOOO0});
        this.OooOOoo = layerDrawable;
        return Oooo0o0(layerDrawable);
    }

    public int OooO0O0() {
        return this.OooO0oO;
    }

    public int OooO0OO() {
        return this.OooO0o;
    }

    public int OooO0Oo() {
        return this.OooO0o0;
    }

    @InterfaceC0711Ka
    public C1851j5 OooO0o() {
        return OooO0oO(false);
    }

    @InterfaceC0711Ka
    public InterfaceC1436cr OooO0o0() {
        LayerDrawable layerDrawable = this.OooOOoo;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return (InterfaceC1436cr) (this.OooOOoo.getNumberOfLayers() > 2 ? this.OooOOoo.getDrawable(2) : this.OooOOoo.getDrawable(1));
    }

    @InterfaceC0711Ka
    public final C1851j5 OooO0oO(boolean z) {
        LayerDrawable layerDrawable = this.OooOOoo;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (C1851j5) (OooOo0 ? (LayerDrawable) ((InsetDrawable) this.OooOOoo.getDrawable(0)).getDrawable() : this.OooOOoo).getDrawable(!z ? 1 : 0);
    }

    @InterfaceC0711Ka
    public ColorStateList OooO0oo() {
        return this.OooOO0o;
    }

    @InterfaceC0711Ka
    public ColorStateList OooOO0() {
        return this.OooOO0O;
    }

    public int OooOO0O() {
        return this.OooO0oo;
    }

    public ColorStateList OooOO0o() {
        return this.OooOO0;
    }

    @InterfaceC0711Ka
    public final C1851j5 OooOOO() {
        return OooO0oO(true);
    }

    public PorterDuff.Mode OooOOO0() {
        return this.OooO;
    }

    public boolean OooOOOO() {
        return this.OooOOOO;
    }

    public boolean OooOOOo() {
        return this.OooOOo0;
    }

    public void OooOOo(@InterfaceC1485da TypedArray typedArray) {
        this.OooO0OO = typedArray.getDimensionPixelOffset(C1293ak.OooOOOO.oOO0OOO, 0);
        this.OooO0Oo = typedArray.getDimensionPixelOffset(C1293ak.OooOOOO.oOO0OOOO, 0);
        this.OooO0o0 = typedArray.getDimensionPixelOffset(C1293ak.OooOOOO.oOO0OOOo, 0);
        this.OooO0o = typedArray.getDimensionPixelOffset(C1293ak.OooOOOO.oOO0OOo, 0);
        if (typedArray.hasValue(C1293ak.OooOOOO.oOO0Oo0)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(C1293ak.OooOOOO.oOO0Oo0, -1);
            this.OooO0oO = dimensionPixelSize;
            OooOoO(this.OooO0O0.OooOo0o(dimensionPixelSize));
            this.OooOOOo = true;
        }
        this.OooO0oo = typedArray.getDimensionPixelSize(C1293ak.OooOOOO.oOO0o0oO, 0);
        this.OooO = C5013qH.OooOo0(typedArray.getInt(C1293ak.OooOOOO.oOO0Oo00, -1), PorterDuff.Mode.SRC_IN);
        this.OooOO0 = C1795i5.OooO00o(this.OooO00o.getContext(), typedArray, C1293ak.OooOOOO.oOO0OOoo);
        this.OooOO0O = C1795i5.OooO00o(this.OooO00o.getContext(), typedArray, C1293ak.OooOOOO.oOO0o0o);
        this.OooOO0o = C1795i5.OooO00o(this.OooO00o.getContext(), typedArray, C1293ak.OooOOOO.oOO0o0Oo);
        this.OooOOo0 = typedArray.getBoolean(C1293ak.OooOOOO.oOO0OOoO, false);
        this.OooOo00 = typedArray.getDimensionPixelSize(C1293ak.OooOOOO.oOO0Oo0O, 0);
        this.OooOOo = typedArray.getBoolean(C1293ak.OooOOOO.oOO0o0oo, true);
        int iO00Oo0 = C1864jG.o00Oo0(this.OooO00o);
        int paddingTop = this.OooO00o.getPaddingTop();
        int iO00O0O = C1864jG.o00O0O(this.OooO00o);
        int paddingBottom = this.OooO00o.getPaddingBottom();
        if (typedArray.hasValue(C1293ak.OooOOOO.oOO0OO)) {
            OooOo00();
        } else {
            Oooo00o();
        }
        C1864jG.o000ooO(this.OooO00o, iO00Oo0 + this.OooO0OO, paddingTop + this.OooO0o0, iO00O0O + this.OooO0Oo, paddingBottom + this.OooO0o);
    }

    public boolean OooOOo0() {
        return this.OooOOo;
    }

    public void OooOOoo(int i) {
        if (OooO0o() != null) {
            OooO0o().setTint(i);
        }
    }

    public void OooOo(@InterfaceC3525oOO0oO00 int i) {
        Oooo00O(i, this.OooO0o);
    }

    public void OooOo0(boolean z) {
        this.OooOOo0 = z;
    }

    public void OooOo00() {
        this.OooOOOO = true;
        this.OooO00o.setSupportBackgroundTintList(this.OooOO0);
        this.OooO00o.setSupportBackgroundTintMode(this.OooO);
    }

    public void OooOo0O(int i) {
        if (this.OooOOOo && this.OooO0oO == i) {
            return;
        }
        this.OooO0oO = i;
        this.OooOOOo = true;
        OooOoO(this.OooO0O0.OooOo0o(i));
    }

    public void OooOo0o(@InterfaceC3525oOO0oO00 int i) {
        Oooo00O(this.OooO0o0, i);
    }

    public void OooOoO(@InterfaceC1485da C0668Iq c0668Iq) {
        this.OooO0O0 = c0668Iq;
        Oooo0(c0668Iq);
    }

    public void OooOoO0(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.OooOO0o != colorStateList) {
            this.OooOO0o = colorStateList;
            boolean z = OooOo0;
            if (z && (this.OooO00o.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.OooO00o.getBackground()).setColor(C5184sn.OooO0o0(colorStateList));
            } else {
                if (z || !(this.OooO00o.getBackground() instanceof C5125rn)) {
                    return;
                }
                ((C5125rn) this.OooO00o.getBackground()).setTintList(C5184sn.OooO0o0(colorStateList));
            }
        }
    }

    public void OooOoOO(boolean z) {
        this.OooOOO = z;
        Oooo0OO();
    }

    public void OooOoo(int i) {
        if (this.OooO0oo != i) {
            this.OooO0oo = i;
            Oooo0OO();
        }
    }

    public void OooOoo0(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.OooOO0O != colorStateList) {
            this.OooOO0O = colorStateList;
            Oooo0OO();
        }
    }

    public void OooOooO(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.OooOO0 != colorStateList) {
            this.OooOO0 = colorStateList;
            if (OooO0o() != null) {
                C3603oOOOOoO.OooOOOO(OooO0o(), this.OooOO0);
            }
        }
    }

    public void OooOooo(@InterfaceC0711Ka PorterDuff.Mode mode) {
        if (this.OooO != mode) {
            this.OooO = mode;
            if (OooO0o() == null || this.OooO == null) {
                return;
            }
            C3603oOOOOoO.OooOOOo(OooO0o(), this.OooO);
        }
    }

    public final void Oooo0(@InterfaceC1485da C0668Iq c0668Iq) {
        if (OooOo0O && !this.OooOOOO) {
            int iO00Oo0 = C1864jG.o00Oo0(this.OooO00o);
            int paddingTop = this.OooO00o.getPaddingTop();
            int iO00O0O = C1864jG.o00O0O(this.OooO00o);
            int paddingBottom = this.OooO00o.getPaddingBottom();
            Oooo00o();
            C1864jG.o000ooO(this.OooO00o, iO00Oo0, paddingTop, iO00O0O, paddingBottom);
            return;
        }
        if (OooO0o() != null) {
            OooO0o().setShapeAppearanceModel(c0668Iq);
        }
        if (OooOOO() != null) {
            OooOOO().setShapeAppearanceModel(c0668Iq);
        }
        if (OooO0o0() != null) {
            OooO0o0().setShapeAppearanceModel(c0668Iq);
        }
    }

    public void Oooo000(boolean z) {
        this.OooOOo = z;
    }

    public final void Oooo00O(@InterfaceC3525oOO0oO00 int i, @InterfaceC3525oOO0oO00 int i2) {
        int iO00Oo0 = C1864jG.o00Oo0(this.OooO00o);
        int paddingTop = this.OooO00o.getPaddingTop();
        int iO00O0O = C1864jG.o00O0O(this.OooO00o);
        int paddingBottom = this.OooO00o.getPaddingBottom();
        int i3 = this.OooO0o0;
        int i4 = this.OooO0o;
        this.OooO0o = i2;
        this.OooO0o0 = i;
        if (!this.OooOOOO) {
            Oooo00o();
        }
        C1864jG.o000ooO(this.OooO00o, iO00Oo0, (paddingTop + i) - i3, iO00O0O, (paddingBottom + i2) - i4);
    }

    public final void Oooo00o() {
        this.OooO00o.setInternalBackground(OooO00o());
        C1851j5 c1851j5OooO0o = OooO0o();
        if (c1851j5OooO0o != null) {
            c1851j5OooO0o.o00Ooo(this.OooOo00);
            c1851j5OooO0o.setState(this.OooO00o.getDrawableState());
        }
    }

    public void Oooo0O0(int i, int i2) {
        Drawable drawable = this.OooOOO0;
        if (drawable != null) {
            drawable.setBounds(this.OooO0OO, this.OooO0o0, i2 - this.OooO0Oo, i - this.OooO0o);
        }
    }

    public final void Oooo0OO() {
        C1851j5 c1851j5OooO0o = OooO0o();
        C1851j5 c1851j5OooOOO = OooOOO();
        if (c1851j5OooO0o != null) {
            c1851j5OooO0o.o000000o(this.OooO0oo, this.OooOO0O);
            if (c1851j5OooOOO != null) {
                c1851j5OooOOO.o000000O(this.OooO0oo, this.OooOOO ? H1.OooO0Oo(this.OooO00o, C1293ak.OooO0OO.o00OoOO) : 0);
            }
        }
    }

    @InterfaceC1485da
    public final InsetDrawable Oooo0o0(Drawable drawable) {
        return new InsetDrawable(drawable, this.OooO0OO, this.OooO0o0, this.OooO0Oo, this.OooO0o);
    }
}
