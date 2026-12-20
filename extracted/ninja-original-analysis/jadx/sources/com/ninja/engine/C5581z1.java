package com.ninja.engine;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.z1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C5581z1 {
    public static final int OooOoO = -1;
    public static final double OooOoOO = Math.cos(Math.toRadians(45.0d));
    public static final int OooOoo = 2;
    public static final float OooOoo0 = 1.5f;
    public static final Drawable OooOooO;
    public static final int OooOooo = 300;

    @InterfaceC0711Ka
    public Drawable OooO;

    @InterfaceC1485da
    public final C5387w1 OooO00o;

    @InterfaceC1485da
    public final C1851j5 OooO0OO;

    @InterfaceC1485da
    public final C1851j5 OooO0Oo;

    @InterfaceC3525oOO0oO00
    public int OooO0o;

    @InterfaceC3525oOO0oO00
    public int OooO0o0;
    public int OooO0oO;

    @InterfaceC3525oOO0oO00
    public int OooO0oo;

    @InterfaceC0711Ka
    public Drawable OooOO0;

    @InterfaceC0711Ka
    public ColorStateList OooOO0O;

    @InterfaceC0711Ka
    public ColorStateList OooOO0o;

    @InterfaceC0711Ka
    public ColorStateList OooOOO;

    @InterfaceC0711Ka
    public C0668Iq OooOOO0;

    @InterfaceC0711Ka
    public Drawable OooOOOO;

    @InterfaceC0711Ka
    public LayerDrawable OooOOOo;

    @InterfaceC0711Ka
    public C1851j5 OooOOo;

    @InterfaceC0711Ka
    public C1851j5 OooOOo0;
    public final int OooOo;

    @InterfaceC0711Ka
    public ValueAnimator OooOo0;
    public boolean OooOo00;
    public final TimeInterpolator OooOo0O;
    public final int OooOo0o;

    @InterfaceC1485da
    public final Rect OooO0O0 = new Rect();
    public boolean OooOOoo = false;
    public float OooOoO0 = 0.0f;

    /* JADX INFO: renamed from: com.ninja.engine.z1$OooO00o */
    public class OooO00o extends InsetDrawable {
        public OooO00o(Drawable drawable, int i, int i2, int i3, int i4) {
            super(drawable, i, i2, i3, i4);
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return -1;
        }

        @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return false;
        }
    }

    static {
        OooOooO = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public C5581z1(@InterfaceC1485da C5387w1 c5387w1, AttributeSet attributeSet, int i, @InterfaceC5439ww int i2) {
        this.OooO00o = c5387w1;
        C1851j5 c1851j5 = new C1851j5(c5387w1.getContext(), attributeSet, i, i2);
        this.OooO0OO = c1851j5;
        c1851j5.OoooOoo(c5387w1.getContext());
        c1851j5.o0ooOoO(-12303292);
        C0668Iq.OooO0O0 oooO0O0OooOo0O = c1851j5.getShapeAppearanceModel().OooOo0O();
        TypedArray typedArrayObtainStyledAttributes = c5387w1.getContext().obtainStyledAttributes(attributeSet, C1293ak.OooOOOO.o0O0o, i, C1293ak.OooOOO.o00o00O0);
        if (typedArrayObtainStyledAttributes.hasValue(C1293ak.OooOOOO.o00ooO0O)) {
            oooO0O0OooOo0O.OooOOOO(typedArrayObtainStyledAttributes.getDimension(C1293ak.OooOOOO.o00ooO0O, 0.0f));
        }
        this.OooO0Oo = new C1851j5();
        OoooOoO(oooO0O0OooOo0O.OooOOO0());
        this.OooOo0O = C5333v7.OooO0oO(c5387w1.getContext(), C1293ak.OooO0OO.o0oo0o, C2399o00O0oOo.OooO00o);
        this.OooOo0o = C5333v7.OooO0o(c5387w1.getContext(), C1293ak.OooO0OO.o0oo00OO, 300);
        this.OooOo = C5333v7.OooO0o(c5387w1.getContext(), C1293ak.OooO0OO.o0oo00O, 300);
        typedArrayObtainStyledAttributes.recycle();
    }

    @InterfaceC1485da
    public final Drawable OooO() {
        if (!C5184sn.OooO00o) {
            return OooO0oo();
        }
        this.OooOOo = OooOO0();
        return new RippleDrawable(this.OooOO0O, null, this.OooOOo);
    }

    public void OooO0O0(boolean z) {
        float f = z ? 1.0f : 0.0f;
        float f2 = z ? 1.0f - this.OooOoO0 : this.OooOoO0;
        ValueAnimator valueAnimator = this.OooOo0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.OooOo0 = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.OooOoO0, f);
        this.OooOo0 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ninja.engine.y1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                this.OooO00o.Oooo0(valueAnimator2);
            }
        });
        this.OooOo0.setInterpolator(this.OooOo0O);
        this.OooOo0.setDuration((long) ((z ? this.OooOo0o : this.OooOo) * f2));
        this.OooOo0.start();
    }

    public final float OooO0OO() {
        return Math.max(Math.max(OooO0Oo(this.OooOOO0.OooOOo0(), this.OooO0OO.OoooO()), OooO0Oo(this.OooOOO0.OooOOoo(), this.OooO0OO.OoooOO0())), Math.max(OooO0Oo(this.OooOOO0.OooOO0O(), this.OooO0OO.OooOo0O()), OooO0Oo(this.OooOOO0.OooO(), this.OooO0OO.OooOo0())));
    }

    public final float OooO0Oo(C3334oO0OoO0 c3334oO0OoO0, float f) {
        if (c3334oO0OoO0 instanceof C5625zn) {
            return (float) ((1.0d - OooOoOO) * ((double) f));
        }
        if (c3334oO0OoO0 instanceof C3395oO0oO0O0) {
            return f / 2.0f;
        }
        return 0.0f;
    }

    public final float OooO0o() {
        return (this.OooO00o.getMaxCardElevation() * 1.5f) + (OooooOO() ? OooO0OO() : 0.0f);
    }

    public final float OooO0o0() {
        return this.OooO00o.getMaxCardElevation() + (OooooOO() ? OooO0OO() : 0.0f);
    }

    public final boolean OooO0oO() {
        return this.OooO0OO.OooooOo();
    }

    @InterfaceC1485da
    public final Drawable OooO0oo() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        C1851j5 c1851j5OooOO0 = OooOO0();
        this.OooOOo0 = c1851j5OooOO0;
        c1851j5OooOO0.o00o0O(this.OooOO0O);
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, this.OooOOo0);
        return stateListDrawable;
    }

    @InterfaceC1485da
    public final C1851j5 OooOO0() {
        return new C1851j5(this.OooOOO0);
    }

    @InterfaceC1300am(api = 23)
    public void OooOO0O() {
        Drawable drawable = this.OooOOOO;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i = bounds.bottom;
            this.OooOOOO.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
            this.OooOOOO.setBounds(bounds.left, bounds.top, bounds.right, i);
        }
    }

    @InterfaceC1485da
    public C1851j5 OooOO0o() {
        return this.OooO0OO;
    }

    public ColorStateList OooOOO() {
        return this.OooO0Oo.OooOoO();
    }

    public ColorStateList OooOOO0() {
        return this.OooO0OO.OooOoO();
    }

    @InterfaceC0711Ka
    public Drawable OooOOOO() {
        return this.OooOO0;
    }

    public int OooOOOo() {
        return this.OooO0oO;
    }

    @InterfaceC3525oOO0oO00
    public int OooOOo() {
        return this.OooO0o;
    }

    @InterfaceC3525oOO0oO00
    public int OooOOo0() {
        return this.OooO0o0;
    }

    @InterfaceC0711Ka
    public ColorStateList OooOOoo() {
        return this.OooOO0o;
    }

    @InterfaceC0711Ka
    public ColorStateList OooOo() {
        return this.OooOO0O;
    }

    public float OooOo0() {
        return this.OooO0OO.OoooO();
    }

    @InterfaceC1485da
    public final Drawable OooOo00() {
        if (this.OooOOOO == null) {
            this.OooOOOO = OooO();
        }
        if (this.OooOOOo == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.OooOOOO, this.OooO0Oo, this.OooOO0});
            this.OooOOOo = layerDrawable;
            layerDrawable.setId(2, C1293ak.C1297OooO0oo.o00OO0O);
        }
        return this.OooOOOo;
    }

    public final float OooOo0O() {
        if (this.OooO00o.getPreventCornerOverlap() && this.OooO00o.getUseCompatPadding()) {
            return (float) ((1.0d - OooOoOO) * ((double) this.OooO00o.getCardViewRadius()));
        }
        return 0.0f;
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
    public float OooOo0o() {
        return this.OooO0OO.OooOoOO();
    }

    @InterfaceC3158oO0000O
    public int OooOoO() {
        ColorStateList colorStateList = this.OooOOO;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public C0668Iq OooOoO0() {
        return this.OooOOO0;
    }

    @InterfaceC0711Ka
    public ColorStateList OooOoOO() {
        return this.OooOOO;
    }

    @InterfaceC1485da
    public Rect OooOoo() {
        return this.OooO0O0;
    }

    @InterfaceC3525oOO0oO00
    public int OooOoo0() {
        return this.OooO0oo;
    }

    @InterfaceC1485da
    public final Drawable OooOooO(Drawable drawable) {
        int iCeil;
        int iCeil2;
        if (this.OooO00o.getUseCompatPadding()) {
            iCeil2 = (int) Math.ceil(OooO0o());
            iCeil = (int) Math.ceil(OooO0o0());
        } else {
            iCeil = 0;
            iCeil2 = 0;
        }
        return new OooO00o(drawable, iCeil, iCeil2, iCeil, iCeil2);
    }

    public boolean OooOooo() {
        return this.OooOOoo;
    }

    public void Oooo(boolean z) {
        OoooO00(z, false);
    }

    public final /* synthetic */ void Oooo0(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.OooOO0.setAlpha((int) (255.0f * fFloatValue));
        this.OooOoO0 = fFloatValue;
    }

    public boolean Oooo000() {
        return this.OooOo00;
    }

    public final boolean Oooo00O() {
        return (this.OooO0oO & 80) == 80;
    }

    public final boolean Oooo00o() {
        return (this.OooO0oO & 8388613) == 8388613;
    }

    public void Oooo0O0(@InterfaceC1485da TypedArray typedArray) {
        ColorStateList colorStateListOooO00o = C1795i5.OooO00o(this.OooO00o.getContext(), typedArray, C1293ak.OooOOOO.oOOO0OOO);
        this.OooOOO = colorStateListOooO00o;
        if (colorStateListOooO00o == null) {
            this.OooOOO = ColorStateList.valueOf(-1);
        }
        this.OooO0oo = typedArray.getDimensionPixelSize(C1293ak.OooOOOO.oOOO0OOo, 0);
        boolean z = typedArray.getBoolean(C1293ak.OooOOOO.oOOO00O, false);
        this.OooOo00 = z;
        this.OooO00o.setLongClickable(z);
        this.OooOO0o = C1795i5.OooO00o(this.OooO00o.getContext(), typedArray, C1293ak.OooOOOO.oOOO0);
        OoooO0(C1795i5.OooO0o0(this.OooO00o.getContext(), typedArray, C1293ak.OooOOOO.oOOO00o0));
        OoooOO0(typedArray.getDimensionPixelSize(C1293ak.OooOOOO.oOOO00oo, 0));
        OoooO(typedArray.getDimensionPixelSize(C1293ak.OooOOOO.oOOO00oO, 0));
        this.OooO0oO = typedArray.getInteger(C1293ak.OooOOOO.oOOO00o, 8388661);
        ColorStateList colorStateListOooO00o2 = C1795i5.OooO00o(this.OooO00o.getContext(), typedArray, C1293ak.OooOOOO.oOOO0O0);
        this.OooOO0O = colorStateListOooO00o2;
        if (colorStateListOooO00o2 == null) {
            this.OooOO0O = ColorStateList.valueOf(H1.OooO0Oo(this.OooO00o, C1293ak.OooO0OO.o00OO0OO));
        }
        Oooo0oO(C1795i5.OooO00o(this.OooO00o.getContext(), typedArray, C1293ak.OooOOOO.oOOO00Oo));
        ooOO();
        OoooooO();
        o00O0O();
        this.OooO00o.setBackgroundInternal(OooOooO(this.OooO0OO));
        Drawable drawableOooOo00 = OooooOo() ? OooOo00() : this.OooO0Oo;
        this.OooO = drawableOooOo00;
        this.OooO00o.setForeground(OooOooO(drawableOooOo00));
    }

    public void Oooo0OO(int i, int i2) {
        int iCeil;
        int iCeil2;
        int i3;
        int i4;
        if (this.OooOOOo != null) {
            if (this.OooO00o.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(OooO0o() * 2.0f);
                iCeil2 = (int) Math.ceil(OooO0o0() * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i5 = Oooo00o() ? ((i - this.OooO0o0) - this.OooO0o) - iCeil2 : this.OooO0o0;
            int i6 = Oooo00O() ? this.OooO0o0 : ((i2 - this.OooO0o0) - this.OooO0o) - iCeil;
            int i7 = Oooo00o() ? this.OooO0o0 : ((i - this.OooO0o0) - this.OooO0o) - iCeil2;
            int i8 = Oooo00O() ? ((i2 - this.OooO0o0) - this.OooO0o) - iCeil : this.OooO0o0;
            if (C1864jG.Ooooo0o(this.OooO00o) == 1) {
                i4 = i7;
                i3 = i5;
            } else {
                i3 = i7;
                i4 = i5;
            }
            this.OooOOOo.setLayerInset(2, i4, i8, i3, i6);
        }
    }

    public void Oooo0o(ColorStateList colorStateList) {
        this.OooO0OO.o00o0O(colorStateList);
    }

    public void Oooo0o0(boolean z) {
        this.OooOOoo = z;
    }

    public void Oooo0oO(@InterfaceC0711Ka ColorStateList colorStateList) {
        C1851j5 c1851j5 = this.OooO0Oo;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        c1851j5.o00o0O(colorStateList);
    }

    public void Oooo0oo(boolean z) {
        this.OooOo00 = z;
    }

    public void OoooO(@InterfaceC3525oOO0oO00 int i) {
        this.OooO0o0 = i;
    }

    public void OoooO0(@InterfaceC0711Ka Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = C3603oOOOOoO.OooOOo(drawable).mutate();
            this.OooOO0 = drawableMutate;
            C3603oOOOOoO.OooOOOO(drawableMutate, this.OooOO0o);
            Oooo(this.OooO00o.isChecked());
        } else {
            this.OooOO0 = OooOooO;
        }
        LayerDrawable layerDrawable = this.OooOOOo;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(C1293ak.C1297OooO0oo.o00OO0O, this.OooOO0);
        }
    }

    public void OoooO00(boolean z, boolean z2) {
        Drawable drawable = this.OooOO0;
        if (drawable != null) {
            if (z2) {
                OooO0O0(z);
            } else {
                drawable.setAlpha(z ? 255 : 0);
                this.OooOoO0 = z ? 1.0f : 0.0f;
            }
        }
    }

    public void OoooO0O(int i) {
        this.OooO0oO = i;
        Oooo0OO(this.OooO00o.getMeasuredWidth(), this.OooO00o.getMeasuredHeight());
    }

    public void OoooOO0(@InterfaceC3525oOO0oO00 int i) {
        this.OooO0o = i;
    }

    public void OoooOOO(float f) {
        OoooOoO(this.OooOOO0.OooOo0o(f));
        this.OooO.invalidateSelf();
        if (OooooOO() || OooooO0()) {
            Oooooo();
        }
        if (OooooOO()) {
            o0OoOo0();
        }
    }

    public void OoooOOo(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        this.OooO0OO.o00ooo(f);
        C1851j5 c1851j5 = this.OooO0Oo;
        if (c1851j5 != null) {
            c1851j5.o00ooo(f);
        }
        C1851j5 c1851j6 = this.OooOOo;
        if (c1851j6 != null) {
            c1851j6.o00ooo(f);
        }
    }

    public void OoooOo0(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOO0O = colorStateList;
        ooOO();
    }

    public void OoooOoO(@InterfaceC1485da C0668Iq c0668Iq) {
        this.OooOOO0 = c0668Iq;
        this.OooO0OO.setShapeAppearanceModel(c0668Iq);
        C1851j5 c1851j5 = this.OooO0OO;
        c1851j5.o0ooOOo(!c1851j5.OooooOo());
        C1851j5 c1851j6 = this.OooO0Oo;
        if (c1851j6 != null) {
            c1851j6.setShapeAppearanceModel(c0668Iq);
        }
        C1851j5 c1851j7 = this.OooOOo;
        if (c1851j7 != null) {
            c1851j7.setShapeAppearanceModel(c0668Iq);
        }
        C1851j5 c1851j8 = this.OooOOo0;
        if (c1851j8 != null) {
            c1851j8.setShapeAppearanceModel(c0668Iq);
        }
    }

    public void OoooOoo(ColorStateList colorStateList) {
        if (this.OooOOO == colorStateList) {
            return;
        }
        this.OooOOO = colorStateList;
        o00O0O();
    }

    public void Ooooo00(@InterfaceC3525oOO0oO00 int i) {
        if (i == this.OooO0oo) {
            return;
        }
        this.OooO0oo = i;
        o00O0O();
    }

    public void Ooooo0o(int i, int i2, int i3, int i4) {
        this.OooO0O0.set(i, i2, i3, i4);
        Oooooo();
    }

    public final boolean OooooO0() {
        return this.OooO00o.getPreventCornerOverlap() && !OooO0oO();
    }

    public final boolean OooooOO() {
        return this.OooO00o.getPreventCornerOverlap() && OooO0oO() && this.OooO00o.getUseCompatPadding();
    }

    public final boolean OooooOo() {
        if (this.OooO00o.isClickable()) {
            return true;
        }
        View view = this.OooO00o;
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    public void Oooooo() {
        int iOooO0OO = (int) (((OooooO0() || OooooOO()) ? OooO0OO() : 0.0f) - OooOo0O());
        C5387w1 c5387w1 = this.OooO00o;
        Rect rect = this.OooO0O0;
        c5387w1.OooOOO0(rect.left + iOooO0OO, rect.top + iOooO0OO, rect.right + iOooO0OO, rect.bottom + iOooO0OO);
    }

    public void Oooooo0() {
        Drawable drawable = this.OooO;
        Drawable drawableOooOo00 = OooooOo() ? OooOo00() : this.OooO0Oo;
        this.OooO = drawableOooOo00;
        if (drawable != drawableOooOo00) {
            Ooooooo(drawableOooOo00);
        }
    }

    public void OoooooO() {
        this.OooO0OO.o00Ooo(this.OooO00o.getCardElevation());
    }

    public final void Ooooooo(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 23 || !(this.OooO00o.getForeground() instanceof InsetDrawable)) {
            this.OooO00o.setForeground(OooOooO(drawable));
        } else {
            ((InsetDrawable) this.OooO00o.getForeground()).setDrawable(drawable);
        }
    }

    public void o000oOoO(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOO0o = colorStateList;
        Drawable drawable = this.OooOO0;
        if (drawable != null) {
            C3603oOOOOoO.OooOOOO(drawable, colorStateList);
        }
    }

    public void o00O0O() {
        this.OooO0Oo.o000000o(this.OooO0oo, this.OooOOO);
    }

    public void o0OoOo0() {
        if (!OooOooo()) {
            this.OooO00o.setBackgroundInternal(OooOooO(this.OooO0OO));
        }
        this.OooO00o.setForeground(OooOooO(this.OooO));
    }

    public final void ooOO() {
        Drawable drawable;
        if (C5184sn.OooO00o && (drawable = this.OooOOOO) != null) {
            ((RippleDrawable) drawable).setColor(this.OooOO0O);
            return;
        }
        C1851j5 c1851j5 = this.OooOOo0;
        if (c1851j5 != null) {
            c1851j5.o00o0O(this.OooOO0O);
        }
    }
}
