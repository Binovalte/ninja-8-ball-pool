package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import com.google.android.material.internal.ClippableRoundedCornerLayout;

/* JADX INFO: renamed from: com.ninja.engine.e5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C1523e5 extends AbstractC3128o1<View> {
    public static final float OooOOo0 = 0.9f;
    public final float OooOO0O;
    public final float OooOO0o;

    @InterfaceC0711Ka
    public Rect OooOOO;
    public float OooOOO0;

    @InterfaceC0711Ka
    public Rect OooOOOO;

    @InterfaceC0711Ka
    public Integer OooOOOo;

    /* JADX INFO: renamed from: com.ninja.engine.e5$OooO00o */
    public class OooO00o extends AnimatorListenerAdapter {
        public final /* synthetic */ View OooO00o;

        public OooO00o(View view) {
            this.OooO00o = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            View view = this.OooO00o;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public C1523e5(@InterfaceC1485da View view) {
        super(view);
        Resources resources = view.getResources();
        this.OooOO0O = resources.getDimension(C1293ak.OooO0o.o00);
        this.OooOO0o = resources.getDimension(C1293ak.OooO0o.o000oooo);
    }

    public static /* synthetic */ void OooOOo0(ClippableRoundedCornerLayout clippableRoundedCornerLayout, ValueAnimator valueAnimator) {
        clippableRoundedCornerLayout.OooO0o0(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    @InterfaceC1485da
    public final AnimatorSet OooO(@InterfaceC0711Ka View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.OooO0O0, (Property<V, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.OooO0O0, (Property<V, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.OooO0O0, (Property<V, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.OooO0O0, (Property<V, Float>) View.TRANSLATION_Y, 0.0f));
        animatorSet.addListener(new OooO00o(view));
        return animatorSet;
    }

    public void OooO0oO(@InterfaceC0711Ka View view) {
        if (super.OooO0O0() == null) {
            return;
        }
        AnimatorSet animatorSetOooO = OooO(view);
        V v = this.OooO0O0;
        if (v instanceof ClippableRoundedCornerLayout) {
            animatorSetOooO.playTogether(OooO0oo((ClippableRoundedCornerLayout) v));
        }
        animatorSetOooO.setDuration(this.OooO0o0);
        animatorSetOooO.start();
        OooOOo();
    }

    @InterfaceC1485da
    public final ValueAnimator OooO0oo(final ClippableRoundedCornerLayout clippableRoundedCornerLayout) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(clippableRoundedCornerLayout.getCornerRadius(), OooOO0O());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ninja.engine.d5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C1523e5.OooOOo0(clippableRoundedCornerLayout, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    public void OooOO0(long j, @InterfaceC0711Ka View view) {
        AnimatorSet animatorSetOooO = OooO(view);
        animatorSetOooO.setDuration(j);
        animatorSetOooO.start();
        OooOOo();
    }

    public int OooOO0O() {
        if (this.OooOOOo == null) {
            this.OooOOOo = Integer.valueOf(OooOOOo() ? OooOOO() : 0);
        }
        return this.OooOOOo.intValue();
    }

    @InterfaceC0711Ka
    public Rect OooOO0o() {
        return this.OooOOOO;
    }

    public final int OooOOO() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 31 || (rootWindowInsets = this.OooO0O0.getRootWindowInsets()) == null) {
            return 0;
        }
        return Math.max(Math.max(OooOOOO(rootWindowInsets, 0), OooOOOO(rootWindowInsets, 1)), Math.max(OooOOOO(rootWindowInsets, 3), OooOOOO(rootWindowInsets, 2)));
    }

    @InterfaceC0711Ka
    public Rect OooOOO0() {
        return this.OooOOO;
    }

    @InterfaceC1300am(31)
    public final int OooOOOO(WindowInsets windowInsets, int i) {
        RoundedCorner roundedCorner = windowInsets.getRoundedCorner(i);
        if (roundedCorner != null) {
            return roundedCorner.getRadius();
        }
        return 0;
    }

    public final boolean OooOOOo() {
        int[] iArr = new int[2];
        this.OooO0O0.getLocationOnScreen(iArr);
        return iArr[1] == 0;
    }

    public final void OooOOo() {
        this.OooOOO0 = 0.0f;
        this.OooOOO = null;
        this.OooOOOO = null;
    }

    @PH
    public void OooOOoo(float f, @InterfaceC0711Ka View view) {
        this.OooOOO = C5013qH.OooO0Oo(this.OooO0O0);
        if (view != null) {
            this.OooOOOO = C5013qH.OooO0OO(this.OooO0O0, view);
        }
        this.OooOOO0 = f;
    }

    @PH
    public void OooOo0(float f, boolean z, float f2, float f3) {
        float fOooO00o = OooO00o(f);
        float width = this.OooO0O0.getWidth();
        float height = this.OooO0O0.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float fOooO00o2 = C2399o00O0oOo.OooO00o(1.0f, 0.9f, fOooO00o);
        float fOooO00o3 = C2399o00O0oOo.OooO00o(0.0f, Math.max(0.0f, ((width - (0.9f * width)) / 2.0f) - this.OooOO0O), fOooO00o) * (z ? 1 : -1);
        float fMin = Math.min(Math.max(0.0f, ((height - (fOooO00o2 * height)) / 2.0f) - this.OooOO0O), this.OooOO0o);
        float f4 = f2 - this.OooOOO0;
        float fOooO00o4 = C2399o00O0oOo.OooO00o(0.0f, fMin, Math.abs(f4) / height) * Math.signum(f4);
        this.OooO0O0.setScaleX(fOooO00o2);
        this.OooO0O0.setScaleY(fOooO00o2);
        this.OooO0O0.setTranslationX(fOooO00o3);
        this.OooO0O0.setTranslationY(fOooO00o4);
        V v = this.OooO0O0;
        if (v instanceof ClippableRoundedCornerLayout) {
            ((ClippableRoundedCornerLayout) v).OooO0o0(C2399o00O0oOo.OooO00o(OooOO0O(), f3, fOooO00o));
        }
    }

    public void OooOo00(@InterfaceC1485da C2667o0O0oOO0 c2667o0O0oOO0, @InterfaceC0711Ka View view) {
        super.OooO0Oo(c2667o0O0oOO0);
        OooOOoo(c2667o0O0oOO0.OooO0Oo(), view);
    }

    public void OooOo0O(@InterfaceC1485da C2667o0O0oOO0 c2667o0O0oOO0, @InterfaceC0711Ka View view, float f) {
        if (super.OooO0o0(c2667o0O0oOO0) == null) {
            return;
        }
        if (view != null && view.getVisibility() != 4) {
            view.setVisibility(4);
        }
        OooOo0(c2667o0O0oOO0.OooO00o(), c2667o0O0oOO0.OooO0O0() == 0, c2667o0O0oOO0.OooO0Oo(), f);
    }
}
