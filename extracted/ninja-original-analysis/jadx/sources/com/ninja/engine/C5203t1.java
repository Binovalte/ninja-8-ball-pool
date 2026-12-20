package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.ninja.engine.t1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C5203t1 extends AbstractC3128o1<View> {
    public final float OooOO0O;
    public final float OooOO0o;

    /* JADX INFO: renamed from: com.ninja.engine.t1$OooO00o */
    public class OooO00o extends AnimatorListenerAdapter {
        public OooO00o() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C5203t1.this.OooO0O0.setTranslationY(0.0f);
            C5203t1.this.OooOO0O(0.0f);
        }
    }

    public C5203t1(@InterfaceC1485da View view) {
        super(view);
        Resources resources = view.getResources();
        this.OooOO0O = resources.getDimension(C1293ak.OooO0o.o000ooo);
        this.OooOO0o = resources.getDimension(C1293ak.OooO0o.o000oooO);
    }

    public void OooO(@InterfaceC1485da C2667o0O0oOO0 c2667o0O0oOO0, @InterfaceC0711Ka Animator.AnimatorListener animatorListener) {
        Animator animatorOooO0oO = OooO0oO();
        animatorOooO0oO.setDuration(C2399o00O0oOo.OooO0OO(this.OooO0OO, this.OooO0Oo, c2667o0O0oOO0.OooO00o()));
        if (animatorListener != null) {
            animatorOooO0oO.addListener(animatorListener);
        }
        animatorOooO0oO.start();
    }

    public void OooO0o() {
        if (super.OooO0O0() == null) {
            return;
        }
        Animator animatorOooO0oO = OooO0oO();
        animatorOooO0oO.setDuration(this.OooO0o0);
        animatorOooO0oO.start();
    }

    public final Animator OooO0oO() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.OooO0O0, (Property<V, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.OooO0O0, (Property<V, Float>) View.SCALE_Y, 1.0f));
        V v = this.OooO0O0;
        if (v instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setInterpolator(new C3928oOoo0o00());
        return animatorSet;
    }

    public void OooO0oo(@InterfaceC1485da C2667o0O0oOO0 c2667o0O0oOO0, @InterfaceC0711Ka Animator.AnimatorListener animatorListener) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.OooO0O0, (Property<V, Float>) View.TRANSLATION_Y, this.OooO0O0.getHeight() * this.OooO0O0.getScaleY());
        objectAnimatorOfFloat.setInterpolator(new C3928oOoo0o00());
        objectAnimatorOfFloat.setDuration(C2399o00O0oOo.OooO0OO(this.OooO0OO, this.OooO0Oo, c2667o0O0oOO0.OooO00o()));
        objectAnimatorOfFloat.addListener(new OooO00o());
        if (animatorListener != null) {
            objectAnimatorOfFloat.addListener(animatorListener);
        }
        objectAnimatorOfFloat.start();
    }

    public void OooOO0(@InterfaceC1485da C2667o0O0oOO0 c2667o0O0oOO0) {
        super.OooO0Oo(c2667o0O0oOO0);
    }

    @PH
    public void OooOO0O(float f) {
        float fOooO00o = OooO00o(f);
        float width = this.OooO0O0.getWidth();
        float height = this.OooO0O0.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f2 = this.OooOO0O / width;
        float f3 = this.OooOO0o / height;
        float fOooO00o2 = 1.0f - C2399o00O0oOo.OooO00o(0.0f, f2, fOooO00o);
        float fOooO00o3 = 1.0f - C2399o00O0oOo.OooO00o(0.0f, f3, fOooO00o);
        this.OooO0O0.setScaleX(fOooO00o2);
        this.OooO0O0.setPivotY(height);
        this.OooO0O0.setScaleY(fOooO00o3);
        V v = this.OooO0O0;
        if (v instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                childAt.setPivotY(-childAt.getTop());
                childAt.setScaleY(fOooO00o3 != 0.0f ? fOooO00o2 / fOooO00o3 : 1.0f);
            }
        }
    }

    public void OooOO0o(@InterfaceC1485da C2667o0O0oOO0 c2667o0O0oOO0) {
        if (super.OooO0o0(c2667o0O0oOO0) == null) {
            return;
        }
        OooOO0O(c2667o0O0oOO0.OooO00o());
    }
}
