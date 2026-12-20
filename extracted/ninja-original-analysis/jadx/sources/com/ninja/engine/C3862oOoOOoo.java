package com.ninja.engine;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.ninja.engine.oOoOOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3862oOoOOoo extends FrameLayout {
    public static final String OooOoOO = "super_state";
    public static final int OooOoo = 0;
    public static final String OooOoo0 = "expansion";
    public static final int OooOooO = 1;
    public static final int OooOooo = 300;
    public int OooOOoo;
    public Interpolator OooOo;
    public float OooOo0;
    public float OooOo00;
    public int OooOo0O;
    public int OooOo0o;
    public OooO0OO OooOoO;
    public ValueAnimator OooOoO0;

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOoo$OooO00o */
    public class OooO00o implements ValueAnimator.AnimatorUpdateListener {
        public OooO00o() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C3862oOoOOoo.this.setExpansion(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOoo$OooO0OO */
    public interface OooO0OO {
        void OooO00o(float f, int i);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOoo$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC3863OooO0Oo {
        public static final int OooO00o = 0;
        public static final int OooO0O0 = 1;
        public static final int OooO0OO = 2;
        public static final int OooO0Oo = 3;
    }

    public C3862oOoOOoo(Context context) {
        this(context, null);
    }

    public void OooO() {
        OooOO0(true);
    }

    public final void OooO0O0(int i) {
        ValueAnimator valueAnimator = this.OooOoO0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.OooOoO0 = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.OooOo0, i);
        this.OooOoO0 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(this.OooOo);
        this.OooOoO0.setDuration(this.OooOOoo);
        this.OooOoO0.addUpdateListener(new OooO00o());
        this.OooOoO0.addListener(new OooO0O0(i));
        this.OooOoO0.start();
    }

    public void OooO0OO() {
        OooO0Oo(true);
    }

    public void OooO0Oo(boolean z) {
        OooO0oo(false, z);
    }

    public void OooO0o(boolean z) {
        OooO0oo(true, z);
    }

    public void OooO0o0() {
        OooO0o(true);
    }

    public boolean OooO0oO() {
        int i = this.OooOo0o;
        return i == 2 || i == 3;
    }

    public void OooO0oo(boolean z, boolean z2) {
        if (z == OooO0oO()) {
            return;
        }
        if (z2) {
            OooO0O0(z ? 1 : 0);
        } else {
            setExpansion(z ? 1.0f : 0.0f);
        }
    }

    public void OooOO0(boolean z) {
        if (OooO0oO()) {
            OooO0Oo(z);
        } else {
            OooO0o(z);
        }
    }

    public int getDuration() {
        return this.OooOOoo;
    }

    public float getExpansion() {
        return this.OooOo0;
    }

    public int getOrientation() {
        return this.OooOo0O;
    }

    public float getParallax() {
        return this.OooOo00;
    }

    public int getState() {
        return this.OooOo0o;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        ValueAnimator valueAnimator = this.OooOoO0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int i3 = this.OooOo0O == 0 ? measuredWidth : measuredHeight;
        setVisibility((this.OooOo0 == 0.0f && i3 == 0) ? 8 : 0);
        int iRound = i3 - Math.round(i3 * this.OooOo0);
        float f = this.OooOo00;
        if (f > 0.0f) {
            float f2 = iRound * f;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                View childAt = getChildAt(i4);
                if (this.OooOo0O == 0) {
                    childAt.setTranslationX((getLayoutDirection() != 1 ? -1 : 1) * f2);
                } else {
                    childAt.setTranslationY(-f2);
                }
            }
        }
        if (this.OooOo0O == 0) {
            measuredWidth -= iRound;
        } else {
            measuredHeight -= iRound;
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Bundle bundle = (Bundle) parcelable;
        float f = bundle.getFloat(OooOoo0);
        this.OooOo0 = f;
        this.OooOo0o = f == 1.0f ? 3 : 0;
        super.onRestoreInstanceState(bundle.getParcelable(OooOoOO));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        float f = OooO0oO() ? 1.0f : 0.0f;
        this.OooOo0 = f;
        bundle.putFloat(OooOoo0, f);
        bundle.putParcelable(OooOoOO, parcelableOnSaveInstanceState);
        return bundle;
    }

    public void setDuration(int i) {
        this.OooOOoo = i;
    }

    public void setExpanded(boolean z) {
        OooO0oo(z, true);
    }

    public void setExpansion(float f) {
        int i;
        float f2 = this.OooOo0;
        if (f2 == f) {
            return;
        }
        float f3 = f - f2;
        if (f == 0.0f) {
            this.OooOo0o = 0;
        } else {
            if (f == 1.0f) {
                i = 3;
            } else if (f3 < 0.0f) {
                i = 1;
            } else if (f3 > 0.0f) {
                i = 2;
            }
            this.OooOo0o = i;
        }
        setVisibility(this.OooOo0o == 0 ? 8 : 0);
        this.OooOo0 = f;
        requestLayout();
        OooO0OO oooO0OO = this.OooOoO;
        if (oooO0OO != null) {
            oooO0OO.OooO00o(f, this.OooOo0o);
        }
    }

    public void setInterpolator(Interpolator interpolator) {
        this.OooOo = interpolator;
    }

    public void setOnExpansionUpdateListener(OooO0OO oooO0OO) {
        this.OooOoO = oooO0OO;
    }

    public void setOrientation(int i) {
        if (i < 0 || i > 1) {
            throw new IllegalArgumentException("Orientation must be either 0 (horizontal) or 1 (vertical)");
        }
        this.OooOo0O = i;
    }

    public void setParallax(float f) {
        this.OooOo00 = Math.min(1.0f, Math.max(0.0f, f));
    }

    public C3862oOoOOoo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOOoo = 300;
        this.OooOo = new C3925oOoo0OoO();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C2003kk.OooO0O0.OooO00o);
            this.OooOOoo = typedArrayObtainStyledAttributes.getInt(C2003kk.OooO0O0.OooO0OO, 300);
            this.OooOo0 = typedArrayObtainStyledAttributes.getBoolean(C2003kk.OooO0O0.OooO0Oo, false) ? 1.0f : 0.0f;
            this.OooOo0O = typedArrayObtainStyledAttributes.getInt(C2003kk.OooO0O0.OooO0O0, 1);
            this.OooOo00 = typedArrayObtainStyledAttributes.getFloat(C2003kk.OooO0O0.OooO0o0, 1.0f);
            typedArrayObtainStyledAttributes.recycle();
            this.OooOo0o = this.OooOo0 != 0.0f ? 3 : 0;
            setParallax(this.OooOo00);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOoo$OooO0O0 */
    public class OooO0O0 implements Animator.AnimatorListener {
        public int OooO00o;
        public boolean OooO0O0;

        public OooO0O0(int i) {
            this.OooO00o = i;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.OooO0O0 = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.OooO0O0) {
                return;
            }
            C3862oOoOOoo.this.OooOo0o = this.OooO00o == 0 ? 0 : 3;
            C3862oOoOOoo.this.setExpansion(this.OooO00o);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C3862oOoOOoo.this.OooOo0o = this.OooO00o == 0 ? 1 : 2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }
}
