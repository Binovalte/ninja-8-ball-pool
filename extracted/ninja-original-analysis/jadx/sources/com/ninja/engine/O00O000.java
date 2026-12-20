package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes.dex */
public class O00O000 extends androidx.constraintlayout.widget.OooO0OO {
    public static final String OoooOO0 = "Layer";
    public float OooOoo;
    public float OooOooO;
    public float OooOooo;
    public View[] Oooo;
    public float Oooo0;
    public ConstraintLayout Oooo000;
    public float Oooo00O;
    public float Oooo00o;
    public float Oooo0O0;
    public float Oooo0OO;
    public float Oooo0o;
    public float Oooo0o0;
    public float Oooo0oO;
    public boolean Oooo0oo;
    public boolean OoooO;
    public float OoooO0;
    public float OoooO00;
    public boolean OoooO0O;

    public O00O000(Context context) {
        super(context);
        this.OooOoo = Float.NaN;
        this.OooOooO = Float.NaN;
        this.OooOooo = Float.NaN;
        this.Oooo00O = 1.0f;
        this.Oooo00o = 1.0f;
        this.Oooo0 = Float.NaN;
        this.Oooo0O0 = Float.NaN;
        this.Oooo0OO = Float.NaN;
        this.Oooo0o0 = Float.NaN;
        this.Oooo0o = Float.NaN;
        this.Oooo0oO = Float.NaN;
        this.Oooo0oo = true;
        this.Oooo = null;
        this.OoooO00 = 0.0f;
        this.OoooO0 = 0.0f;
    }

    @Override // androidx.constraintlayout.widget.OooO0OO
    public void OooOOoo(ConstraintLayout constraintLayout) {
        OooOOo(constraintLayout);
    }

    @Override // androidx.constraintlayout.widget.OooO0OO
    public void OooOoO(AttributeSet attributeSet) {
        super.OooOoO(attributeSet);
        this.OooOo0o = false;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.OooOO0O.OooO0OO.o000OOO);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o000OoOO) {
                    this.OoooO0O = true;
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o000o0oO) {
                    this.OoooO = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.OooO0OO
    public void Oooo000(ConstraintLayout constraintLayout) {
        Oooo0o();
        this.Oooo0 = Float.NaN;
        this.Oooo0O0 = Float.NaN;
        C3243oO00oOO0 c3243oO00oOO0OooO0O0 = ((ConstraintLayout.OooO0O0) getLayoutParams()).OooO0O0();
        c3243oO00oOO0OooO0O0.o000o0o(0);
        c3243oO00oOO0OooO0O0.o000O0O0(0);
        Oooo0o0();
        layout(((int) this.Oooo0o) - getPaddingLeft(), ((int) this.Oooo0oO) - getPaddingTop(), ((int) this.Oooo0OO) + getPaddingRight(), ((int) this.Oooo0o0) + getPaddingBottom());
        Oooo0oO();
    }

    @Override // androidx.constraintlayout.widget.OooO0OO
    public void Oooo00o(ConstraintLayout constraintLayout) {
        this.Oooo000 = constraintLayout;
        float rotation = getRotation();
        if (rotation == 0.0f && Float.isNaN(this.OooOooo)) {
            return;
        }
        this.OooOooo = rotation;
    }

    public final void Oooo0o() {
        int i;
        if (this.Oooo000 == null || (i = this.OooOo00) == 0) {
            return;
        }
        View[] viewArr = this.Oooo;
        if (viewArr == null || viewArr.length != i) {
            this.Oooo = new View[i];
        }
        for (int i2 = 0; i2 < this.OooOo00; i2++) {
            this.Oooo[i2] = this.Oooo000.OooOo0o(this.OooOOoo[i2]);
        }
    }

    public void Oooo0o0() {
        if (this.Oooo000 == null) {
            return;
        }
        if (this.Oooo0oo || Float.isNaN(this.Oooo0) || Float.isNaN(this.Oooo0O0)) {
            if (!Float.isNaN(this.OooOoo) && !Float.isNaN(this.OooOooO)) {
                this.Oooo0O0 = this.OooOooO;
                this.Oooo0 = this.OooOoo;
                return;
            }
            View[] viewArrOooOo = OooOo(this.Oooo000);
            int left = viewArrOooOo[0].getLeft();
            int top = viewArrOooOo[0].getTop();
            int right = viewArrOooOo[0].getRight();
            int bottom = viewArrOooOo[0].getBottom();
            for (int i = 0; i < this.OooOo00; i++) {
                View view = viewArrOooOo[i];
                left = Math.min(left, view.getLeft());
                top = Math.min(top, view.getTop());
                right = Math.max(right, view.getRight());
                bottom = Math.max(bottom, view.getBottom());
            }
            this.Oooo0OO = right;
            this.Oooo0o0 = bottom;
            this.Oooo0o = left;
            this.Oooo0oO = top;
            this.Oooo0 = Float.isNaN(this.OooOoo) ? (left + right) / 2 : this.OooOoo;
            this.Oooo0O0 = Float.isNaN(this.OooOooO) ? (top + bottom) / 2 : this.OooOooO;
        }
    }

    public final void Oooo0oO() {
        if (this.Oooo000 == null) {
            return;
        }
        if (this.Oooo == null) {
            Oooo0o();
        }
        Oooo0o0();
        double radians = Float.isNaN(this.OooOooo) ? 0.0d : Math.toRadians(this.OooOooo);
        float fSin = (float) Math.sin(radians);
        float fCos = (float) Math.cos(radians);
        float f = this.Oooo00O;
        float f2 = f * fCos;
        float f3 = this.Oooo00o;
        float f4 = (-f3) * fSin;
        float f5 = f * fSin;
        float f6 = f3 * fCos;
        for (int i = 0; i < this.OooOo00; i++) {
            View view = this.Oooo[i];
            int left = (view.getLeft() + view.getRight()) / 2;
            int top = (view.getTop() + view.getBottom()) / 2;
            float f7 = left - this.Oooo0;
            float f8 = top - this.Oooo0O0;
            float f9 = (((f2 * f7) + (f4 * f8)) - f7) + this.OoooO00;
            float f10 = (((f7 * f5) + (f6 * f8)) - f8) + this.OoooO0;
            view.setTranslationX(f9);
            view.setTranslationY(f10);
            view.setScaleY(this.Oooo00o);
            view.setScaleX(this.Oooo00O);
            if (!Float.isNaN(this.OooOooo)) {
                view.setRotation(this.OooOooo);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.OooO0OO, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Oooo000 = (ConstraintLayout) getParent();
        if (this.OoooO0O || this.OoooO) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i = 0; i < this.OooOo00; i++) {
                View viewOooOo0o = this.Oooo000.OooOo0o(this.OooOOoo[i]);
                if (viewOooOo0o != null) {
                    if (this.OoooO0O) {
                        viewOooOo0o.setVisibility(visibility);
                    }
                    if (this.OoooO && elevation > 0.0f) {
                        viewOooOo0o.setTranslationZ(viewOooOo0o.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        OooOOo0();
    }

    @Override // android.view.View
    public void setPivotX(float f) {
        this.OooOoo = f;
        Oooo0oO();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        this.OooOooO = f;
        Oooo0oO();
    }

    @Override // android.view.View
    public void setRotation(float f) {
        this.OooOooo = f;
        Oooo0oO();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        this.Oooo00O = f;
        Oooo0oO();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        this.Oooo00o = f;
        Oooo0oO();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        this.OoooO00 = f;
        Oooo0oO();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        this.OoooO0 = f;
        Oooo0oO();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        OooOOo0();
    }

    public O00O000(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOoo = Float.NaN;
        this.OooOooO = Float.NaN;
        this.OooOooo = Float.NaN;
        this.Oooo00O = 1.0f;
        this.Oooo00o = 1.0f;
        this.Oooo0 = Float.NaN;
        this.Oooo0O0 = Float.NaN;
        this.Oooo0OO = Float.NaN;
        this.Oooo0o0 = Float.NaN;
        this.Oooo0o = Float.NaN;
        this.Oooo0oO = Float.NaN;
        this.Oooo0oo = true;
        this.Oooo = null;
        this.OoooO00 = 0.0f;
        this.OoooO0 = 0.0f;
    }

    public O00O000(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOoo = Float.NaN;
        this.OooOooO = Float.NaN;
        this.OooOooo = Float.NaN;
        this.Oooo00O = 1.0f;
        this.Oooo00o = 1.0f;
        this.Oooo0 = Float.NaN;
        this.Oooo0O0 = Float.NaN;
        this.Oooo0OO = Float.NaN;
        this.Oooo0o0 = Float.NaN;
        this.Oooo0o = Float.NaN;
        this.Oooo0oO = Float.NaN;
        this.Oooo0oo = true;
        this.Oooo = null;
        this.OoooO00 = 0.0f;
        this.OoooO0 = 0.0f;
    }
}
