package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;

/* JADX INFO: renamed from: com.ninja.engine.o0oo0Ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3051o0oo0Ooo {

    /* JADX INFO: renamed from: com.ninja.engine.o0oo0Ooo$OooO00o */
    public class OooO00o extends AnimatorListenerAdapter {
        public final /* synthetic */ InterfaceC3059o0oo0oOo OooO00o;

        public OooO00o(InterfaceC3059o0oo0oOo interfaceC3059o0oo0oOo) {
            this.OooO00o = interfaceC3059o0oo0oOo;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.OooO00o.OooO0O0();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.OooO00o.OooO00o();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1485da
    public static Animator OooO00o(@InterfaceC1485da InterfaceC3059o0oo0oOo interfaceC3059o0oo0oOo, float f, float f2, float f3) {
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(interfaceC3059o0oo0oOo, (Property<InterfaceC3059o0oo0oOo, V>) InterfaceC3059o0oo0oOo.OooO0OO.OooO00o, (TypeEvaluator) InterfaceC3059o0oo0oOo.OooO0O0.OooO0O0, (Object[]) new InterfaceC3059o0oo0oOo.C3061OooO0o0[]{new InterfaceC3059o0oo0oOo.C3061OooO0o0(f, f2, f3)});
        InterfaceC3059o0oo0oOo.C3061OooO0o0 revealInfo = interfaceC3059o0oo0oOo.getRevealInfo();
        if (revealInfo == null) {
            throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
        }
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal((View) interfaceC3059o0oo0oOo, (int) f, (int) f2, revealInfo.OooO0OO, f3);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfObject, animatorCreateCircularReveal);
        return animatorSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1485da
    public static Animator OooO0O0(InterfaceC3059o0oo0oOo interfaceC3059o0oo0oOo, float f, float f2, float f3, float f4) {
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(interfaceC3059o0oo0oOo, (Property<InterfaceC3059o0oo0oOo, V>) InterfaceC3059o0oo0oOo.OooO0OO.OooO00o, (TypeEvaluator) InterfaceC3059o0oo0oOo.OooO0O0.OooO0O0, (Object[]) new InterfaceC3059o0oo0oOo.C3061OooO0o0[]{new InterfaceC3059o0oo0oOo.C3061OooO0o0(f, f2, f3), new InterfaceC3059o0oo0oOo.C3061OooO0o0(f, f2, f4)});
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal((View) interfaceC3059o0oo0oOo, (int) f, (int) f2, f3, f4);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfObject, animatorCreateCircularReveal);
        return animatorSet;
    }

    @InterfaceC1485da
    public static Animator.AnimatorListener OooO0OO(@InterfaceC1485da InterfaceC3059o0oo0oOo interfaceC3059o0oo0oOo) {
        return new OooO00o(interfaceC3059o0oo0oOo);
    }
}
