package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class FB {

    public static class OooO00o extends AnimatorListenerAdapter implements VA.OooOO0 {
        public final View OooO00o;
        public final View OooO0O0;
        public int[] OooO0OO;
        public float OooO0Oo;
        public final float OooO0o;
        public float OooO0o0;
        public final float OooO0oO;
        public boolean OooO0oo;

        public OooO00o(View view, View view2, float f, float f2) {
            this.OooO0O0 = view;
            this.OooO00o = view2;
            this.OooO0o = f;
            this.OooO0oO = f2;
            int[] iArr = (int[]) view2.getTag(C0749Lj.OooO00o.OooOO0O);
            this.OooO0OO = iArr;
            if (iArr != null) {
                view2.setTag(C0749Lj.OooO00o.OooOO0O, null);
            }
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO00o(@InterfaceC1485da VA va) {
            this.OooO0O0.setTranslationX(this.OooO0Oo);
            this.OooO0O0.setTranslationY(this.OooO0o0);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public /* synthetic */ void OooO0O0(VA va, boolean z) {
            ZA.OooO0O0(this, va, z);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO0OO(@InterfaceC1485da VA va) {
            this.OooO0oo = true;
            this.OooO0O0.setTranslationX(this.OooO0o);
            this.OooO0O0.setTranslationY(this.OooO0oO);
        }

        public final void OooO0Oo() {
            if (this.OooO0OO == null) {
                this.OooO0OO = new int[2];
            }
            this.OooO0O0.getLocationOnScreen(this.OooO0OO);
            this.OooO00o.setTag(C0749Lj.OooO00o.OooOO0O, this.OooO0OO);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooOOOO(@InterfaceC1485da VA va) {
            OooO0Oo();
            this.OooO0Oo = this.OooO0O0.getTranslationX();
            this.OooO0o0 = this.OooO0O0.getTranslationY();
            this.OooO0O0.setTranslationX(this.OooO0o);
            this.OooO0O0.setTranslationY(this.OooO0oO);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooOOo0(@InterfaceC1485da VA va) {
            OooOo00(va, false);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooOo00(@InterfaceC1485da VA va, boolean z) {
            if (this.OooO0oo) {
                return;
            }
            this.OooO00o.setTag(C0749Lj.OooO00o.OooOO0O, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.OooO0oo = true;
            this.OooO0O0.setTranslationX(this.OooO0o);
            this.OooO0O0.setTranslationY(this.OooO0oO);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@InterfaceC1485da Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@InterfaceC1485da Animator animator, boolean z) {
            if (z) {
                return;
            }
            this.OooO0O0.setTranslationX(this.OooO0o);
            this.OooO0O0.setTranslationY(this.OooO0oO);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO0o0(@InterfaceC1485da VA va) {
        }
    }

    @InterfaceC0711Ka
    public static Animator OooO00o(@InterfaceC1485da View view, @InterfaceC1485da DB db, int i, int i2, float f, float f2, float f3, float f4, @InterfaceC0711Ka TimeInterpolator timeInterpolator, @InterfaceC1485da VA va) {
        float f5;
        float f6;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) db.OooO0O0.getTag(C0749Lj.OooO00o.OooOO0O);
        if (iArr != null) {
            f5 = (iArr[0] - i) + translationX;
            f6 = (iArr[1] - i2) + translationY;
        } else {
            f5 = f;
            f6 = f2;
        }
        view.setTranslationX(f5);
        view.setTranslationY(f6);
        if (f5 == f3 && f6 == f4) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f5, f3), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f6, f4));
        OooO00o oooO00o = new OooO00o(view, db.OooO0O0, translationX, translationY);
        va.OooO0o0(oooO00o);
        objectAnimatorOfPropertyValuesHolder.addListener(oooO00o);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }
}
