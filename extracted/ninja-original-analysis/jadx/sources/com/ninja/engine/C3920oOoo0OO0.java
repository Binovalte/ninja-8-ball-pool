package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.ninja.engine.oOoo0OO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public final class C3920oOoo0OO0 implements LH {
    public static final float OooO0O0 = 0.35f;
    public float OooO00o = 0.35f;

    /* JADX INFO: renamed from: com.ninja.engine.oOoo0OO0$OooO00o */
    public class OooO00o implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ View OooO00o;
        public final /* synthetic */ float OooO0O0;
        public final /* synthetic */ float OooO0OO;
        public final /* synthetic */ float OooO0Oo;
        public final /* synthetic */ float OooO0o0;

        public OooO00o(View view, float f, float f2, float f3, float f4) {
            this.OooO00o = view;
            this.OooO0O0 = f;
            this.OooO0OO = f2;
            this.OooO0Oo = f3;
            this.OooO0o0 = f4;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.OooO00o.setAlpha(AB.OooOOO(this.OooO0O0, this.OooO0OO, this.OooO0Oo, this.OooO0o0, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoo0OO0$OooO0O0 */
    public class OooO0O0 extends AnimatorListenerAdapter {
        public final /* synthetic */ View OooO00o;
        public final /* synthetic */ float OooO0O0;

        public OooO0O0(View view, float f) {
            this.OooO00o = view;
            this.OooO0O0 = f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.OooO00o.setAlpha(this.OooO0O0);
        }
    }

    public static Animator OooO0OO(View view, float f, float f2, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f3, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f4, float f5) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new OooO00o(view, f, f2, f3, f4));
        valueAnimatorOfFloat.addListener(new OooO0O0(view, f5));
        return valueAnimatorOfFloat;
    }

    @Override // com.ninja.engine.LH
    @InterfaceC0711Ka
    public Animator OooO00o(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view) {
        float alpha = view.getAlpha() == 0.0f ? 1.0f : view.getAlpha();
        return OooO0OO(view, 0.0f, alpha, this.OooO00o, 1.0f, alpha);
    }

    @Override // com.ninja.engine.LH
    @InterfaceC0711Ka
    public Animator OooO0O0(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view) {
        float alpha = view.getAlpha() == 0.0f ? 1.0f : view.getAlpha();
        return OooO0OO(view, alpha, 0.0f, 0.0f, this.OooO00o, alpha);
    }

    public float OooO0Oo() {
        return this.OooO00o;
    }

    public void OooO0o0(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        this.OooO00o = f;
    }
}
