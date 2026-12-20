package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.ninja.engine.qo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public final class C5043qo implements LH {
    public float OooO00o;
    public float OooO0O0;
    public float OooO0OO;
    public float OooO0Oo;
    public boolean OooO0o;
    public boolean OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.qo$OooO00o */
    public class OooO00o extends AnimatorListenerAdapter {
        public final /* synthetic */ View OooO00o;
        public final /* synthetic */ float OooO0O0;
        public final /* synthetic */ float OooO0OO;

        public OooO00o(View view, float f, float f2) {
            this.OooO00o = view;
            this.OooO0O0 = f;
            this.OooO0OO = f2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.OooO00o.setScaleX(this.OooO0O0);
            this.OooO00o.setScaleY(this.OooO0OO);
        }
    }

    public C5043qo() {
        this(true);
    }

    public static Animator OooO0OO(View view, float f, float f2) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, scaleX * f, scaleX * f2), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, f * scaleY, f2 * scaleY));
        objectAnimatorOfPropertyValuesHolder.addListener(new OooO00o(view, scaleX, scaleY));
        return objectAnimatorOfPropertyValuesHolder;
    }

    public boolean OooO() {
        return this.OooO0o;
    }

    @Override // com.ninja.engine.LH
    @InterfaceC0711Ka
    public Animator OooO00o(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view) {
        float f;
        float f2;
        if (this.OooO0o0) {
            f = this.OooO0OO;
            f2 = this.OooO0Oo;
        } else {
            f = this.OooO0O0;
            f2 = this.OooO00o;
        }
        return OooO0OO(view, f, f2);
    }

    @Override // com.ninja.engine.LH
    @InterfaceC0711Ka
    public Animator OooO0O0(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view) {
        float f;
        float f2;
        if (!this.OooO0o) {
            return null;
        }
        if (this.OooO0o0) {
            f = this.OooO00o;
            f2 = this.OooO0O0;
        } else {
            f = this.OooO0Oo;
            f2 = this.OooO0OO;
        }
        return OooO0OO(view, f, f2);
    }

    public float OooO0Oo() {
        return this.OooO0Oo;
    }

    public float OooO0o() {
        return this.OooO0O0;
    }

    public float OooO0o0() {
        return this.OooO0OO;
    }

    public float OooO0oO() {
        return this.OooO00o;
    }

    public boolean OooO0oo() {
        return this.OooO0o0;
    }

    public void OooOO0(boolean z) {
        this.OooO0o0 = z;
    }

    public void OooOO0O(float f) {
        this.OooO0Oo = f;
    }

    public void OooOO0o(float f) {
        this.OooO0OO = f;
    }

    public void OooOOO(float f) {
        this.OooO00o = f;
    }

    public void OooOOO0(float f) {
        this.OooO0O0 = f;
    }

    public void OooOOOO(boolean z) {
        this.OooO0o = z;
    }

    public C5043qo(boolean z) {
        this.OooO00o = 1.0f;
        this.OooO0O0 = 1.1f;
        this.OooO0OO = 0.8f;
        this.OooO0Oo = 1.0f;
        this.OooO0o = true;
        this.OooO0o0 = z;
    }
}
