package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class SG {
    public final WeakReference<View> OooO00o;

    public class OooO00o extends AnimatorListenerAdapter {
        public final /* synthetic */ UG OooO00o;
        public final /* synthetic */ View OooO0O0;

        public OooO00o(UG ug, View view) {
            this.OooO00o = ug;
            this.OooO0O0 = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.OooO00o.OooO00o(this.OooO0O0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.OooO00o.OooO0O0(this.OooO0O0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.OooO00o.OooO0OO(this.OooO0O0);
        }
    }

    @InterfaceC1300am(21)
    public static class OooO0O0 {
        public static ViewPropertyAnimator OooO00o(ViewPropertyAnimator viewPropertyAnimator, float f) {
            return viewPropertyAnimator.translationZ(f);
        }

        public static ViewPropertyAnimator OooO0O0(ViewPropertyAnimator viewPropertyAnimator, float f) {
            return viewPropertyAnimator.translationZBy(f);
        }

        public static ViewPropertyAnimator OooO0OO(ViewPropertyAnimator viewPropertyAnimator, float f) {
            return viewPropertyAnimator.z(f);
        }

        public static ViewPropertyAnimator OooO0Oo(ViewPropertyAnimator viewPropertyAnimator, float f) {
            return viewPropertyAnimator.zBy(f);
        }
    }

    public SG(View view) {
        this.OooO00o = new WeakReference<>(view);
    }

    @InterfaceC1485da
    public SG OooO(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().rotation(f);
        }
        return this;
    }

    @InterfaceC1485da
    public SG OooO0O0(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().alpha(f);
        }
        return this;
    }

    @InterfaceC1485da
    public SG OooO0OO(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().alphaBy(f);
        }
        return this;
    }

    public void OooO0Oo() {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    @InterfaceC0711Ka
    public Interpolator OooO0o() {
        View view = this.OooO00o.get();
        if (view != null) {
            return (Interpolator) view.animate().getInterpolator();
        }
        return null;
    }

    public long OooO0o0() {
        View view = this.OooO00o.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public long OooO0oO() {
        View view = this.OooO00o.get();
        if (view != null) {
            return view.animate().getStartDelay();
        }
        return 0L;
    }

    @InterfaceC1485da
    public SG OooOO0(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().rotationBy(f);
        }
        return this;
    }

    @InterfaceC1485da
    public SG OooOO0O(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().rotationX(f);
        }
        return this;
    }

    @InterfaceC1485da
    public SG OooOO0o(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().rotationXBy(f);
        }
        return this;
    }

    @InterfaceC1485da
    public SG OooOOO(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().rotationYBy(f);
        }
        return this;
    }

    @InterfaceC1485da
    public SG OooOOO0(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().rotationY(f);
        }
        return this;
    }

    @InterfaceC1485da
    public SG OooOOOO(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().scaleX(f);
        }
        return this;
    }

    @InterfaceC1485da
    public SG OooOOOo(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().scaleXBy(f);
        }
        return this;
    }

    @InterfaceC1485da
    public SG OooOOo(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().scaleYBy(f);
        }
        return this;
    }

    @InterfaceC1485da
    public SG OooOOo0(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().scaleY(f);
        }
        return this;
    }

    @InterfaceC1485da
    public SG OooOOoo(long j) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    @InterfaceC1485da
    public SG OooOo(@InterfaceC0711Ka final WG wg) {
        final View view = this.OooO00o.get();
        if (view != null) {
            view.animate().setUpdateListener(wg != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: com.ninja.engine.RG
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    wg.OooO00o(view);
                }
            } : null);
        }
        return this;
    }

    @InterfaceC1485da
    public SG OooOo0(@InterfaceC0711Ka UG ug) {
        View view = this.OooO00o.get();
        if (view != null) {
            OooOo0O(view, ug);
        }
        return this;
    }

    @InterfaceC1485da
    public SG OooOo00(@InterfaceC0711Ka Interpolator interpolator) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public final void OooOo0O(View view, UG ug) {
        if (ug != null) {
            view.animate().setListener(new OooO00o(ug, view));
        } else {
            view.animate().setListener(null);
        }
    }

    @InterfaceC1485da
    public SG OooOo0o(long j) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().setStartDelay(j);
        }
        return this;
    }

    @InterfaceC1485da
    public SG OooOoO(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().translationX(f);
        }
        return this;
    }

    public void OooOoO0() {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().start();
        }
    }

    @InterfaceC1485da
    public SG OooOoOO(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().translationXBy(f);
        }
        return this;
    }

    @InterfaceC1485da
    public SG OooOoo(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().translationYBy(f);
        }
        return this;
    }

    @InterfaceC1485da
    public SG OooOoo0(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().translationY(f);
        }
        return this;
    }

    @InterfaceC1485da
    public SG OooOooO(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            OooO0O0.OooO00o(view.animate(), f);
        }
        return this;
    }

    @InterfaceC1485da
    public SG OooOooo(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            OooO0O0.OooO0O0(view.animate(), f);
        }
        return this;
    }

    @InterfaceC1485da
    public SG Oooo0(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().x(f);
        }
        return this;
    }

    @InterfaceC1485da
    public SG Oooo000(@InterfaceC1485da Runnable runnable) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().withEndAction(runnable);
        }
        return this;
    }

    @InterfaceC1485da
    @SuppressLint({"WrongConstant"})
    public SG Oooo00O() {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().withLayer();
        }
        return this;
    }

    @InterfaceC1485da
    public SG Oooo00o(@InterfaceC1485da Runnable runnable) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().withStartAction(runnable);
        }
        return this;
    }

    @InterfaceC1485da
    public SG Oooo0O0(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().xBy(f);
        }
        return this;
    }

    @InterfaceC1485da
    public SG Oooo0OO(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().y(f);
        }
        return this;
    }

    @InterfaceC1485da
    public SG Oooo0o(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            OooO0O0.OooO0OO(view.animate(), f);
        }
        return this;
    }

    @InterfaceC1485da
    public SG Oooo0o0(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            view.animate().yBy(f);
        }
        return this;
    }

    @InterfaceC1485da
    public SG Oooo0oO(float f) {
        View view = this.OooO00o.get();
        if (view != null) {
            OooO0O0.OooO0Oo(view.animate(), f);
        }
        return this;
    }
}
