package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.ninja.engine.n5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C2162n5 extends AbstractC3128o1<View> {
    public final float OooOO0O;
    public final float OooOO0o;
    public final float OooOOO0;

    /* JADX INFO: renamed from: com.ninja.engine.n5$OooO00o */
    public class OooO00o extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean OooO00o;
        public final /* synthetic */ int OooO0O0;

        public OooO00o(boolean z, int i) {
            this.OooO00o = z;
            this.OooO0O0 = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C2162n5.this.OooO0O0.setTranslationX(0.0f);
            C2162n5.this.OooOO0O(0.0f, this.OooO00o, this.OooO0O0);
        }
    }

    public C2162n5(@InterfaceC1485da View view) {
        super(view);
        Resources resources = view.getResources();
        this.OooOO0O = resources.getDimension(C1293ak.OooO0o.o0O0ooO);
        this.OooOO0o = resources.getDimension(C1293ak.OooO0o.o00O0000);
        this.OooOOO0 = resources.getDimension(C1293ak.OooO0o.o00oOoo);
    }

    public final int OooO(boolean z) {
        ViewGroup.LayoutParams layoutParams = this.OooO0O0.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return z ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
    }

    public void OooO0o() {
        if (super.OooO0O0() == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.OooO0O0, (Property<V, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.OooO0O0, (Property<V, Float>) View.SCALE_Y, 1.0f));
        V v = this.OooO0O0;
        if (v instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(this.OooO0o0);
        animatorSet.start();
    }

    public final boolean OooO0oO(@InterfaceC4361oo0oo int i, @InterfaceC4361oo0oo int i2) {
        return (C4373oo0oo0oo.OooO0Oo(i, C1864jG.Ooooo0o(this.OooO0O0)) & i2) == i2;
    }

    public void OooO0oo(@InterfaceC1485da C2667o0O0oOO0 c2667o0O0oOO0, @InterfaceC4361oo0oo int i, @InterfaceC0711Ka Animator.AnimatorListener animatorListener, @InterfaceC0711Ka ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        boolean z = c2667o0O0oOO0.OooO0O0() == 0;
        boolean zOooO0oO = OooO0oO(i, 3);
        float width = (this.OooO0O0.getWidth() * this.OooO0O0.getScaleX()) + OooO(zOooO0oO);
        V v = this.OooO0O0;
        Property property = View.TRANSLATION_X;
        if (zOooO0oO) {
            width = -width;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, (Property<V, Float>) property, width);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        objectAnimatorOfFloat.setInterpolator(new C3928oOoo0o00());
        objectAnimatorOfFloat.setDuration(C2399o00O0oOo.OooO0OO(this.OooO0OO, this.OooO0Oo, c2667o0O0oOO0.OooO00o()));
        objectAnimatorOfFloat.addListener(new OooO00o(z, i));
        if (animatorListener != null) {
            objectAnimatorOfFloat.addListener(animatorListener);
        }
        objectAnimatorOfFloat.start();
    }

    public void OooOO0(@InterfaceC1485da C2667o0O0oOO0 c2667o0O0oOO0) {
        super.OooO0Oo(c2667o0O0oOO0);
    }

    @PH
    public void OooOO0O(float f, boolean z, @InterfaceC4361oo0oo int i) {
        float fOooO00o = OooO00o(f);
        boolean zOooO0oO = OooO0oO(i, 3);
        boolean z2 = z == zOooO0oO;
        int width = this.OooO0O0.getWidth();
        int height = this.OooO0O0.getHeight();
        float f2 = width;
        if (f2 > 0.0f) {
            float f3 = height;
            if (f3 <= 0.0f) {
                return;
            }
            float f4 = this.OooOO0O / f2;
            float f5 = this.OooOO0o / f2;
            float f6 = this.OooOOO0 / f3;
            V v = this.OooO0O0;
            if (zOooO0oO) {
                f2 = 0.0f;
            }
            v.setPivotX(f2);
            if (!z2) {
                f5 = -f4;
            }
            float fOooO00o2 = C2399o00O0oOo.OooO00o(0.0f, f5, fOooO00o);
            float f7 = fOooO00o2 + 1.0f;
            this.OooO0O0.setScaleX(f7);
            float fOooO00o3 = 1.0f - C2399o00O0oOo.OooO00o(0.0f, f6, fOooO00o);
            this.OooO0O0.setScaleY(fOooO00o3);
            V v2 = this.OooO0O0;
            if (v2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) v2;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    childAt.setPivotX(zOooO0oO ? (width - childAt.getRight()) + childAt.getWidth() : -childAt.getLeft());
                    childAt.setPivotY(-childAt.getTop());
                    float f8 = z2 ? 1.0f - fOooO00o2 : 1.0f;
                    float f9 = fOooO00o3 != 0.0f ? (f7 / fOooO00o3) * f8 : 1.0f;
                    childAt.setScaleX(f8);
                    childAt.setScaleY(f9);
                }
            }
        }
    }

    public void OooOO0o(@InterfaceC1485da C2667o0O0oOO0 c2667o0O0oOO0, @InterfaceC4361oo0oo int i) {
        if (super.OooO0o0(c2667o0O0oOO0) == null) {
            return;
        }
        OooOO0O(c2667o0O0oOO0.OooO00o(), c2667o0O0oOO0.OooO0O0() == 0, i);
    }
}
