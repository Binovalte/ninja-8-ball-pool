package com.ninja.engine;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.transition.TransitionValues;
import android.transition.Visibility;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.ninja.engine.ooO0o00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public final class C4466ooO0o00 extends Visibility {
    @Override // android.transition.Visibility
    @InterfaceC1485da
    public Animator onAppear(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view, @InterfaceC0711Ka TransitionValues transitionValues, @InterfaceC0711Ka TransitionValues transitionValues2) {
        return ValueAnimator.ofFloat(0.0f);
    }

    @Override // android.transition.Visibility
    @InterfaceC1485da
    public Animator onDisappear(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view, @InterfaceC0711Ka TransitionValues transitionValues, @InterfaceC0711Ka TransitionValues transitionValues2) {
        return ValueAnimator.ofFloat(0.0f);
    }
}
