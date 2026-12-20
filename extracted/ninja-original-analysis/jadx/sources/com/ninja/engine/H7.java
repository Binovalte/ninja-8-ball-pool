package com.ninja.engine;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class H7 implements ValueAnimator.AnimatorUpdateListener {
    public final OooO00o OooO00o;
    public final View[] OooO0O0;

    public interface OooO00o {
        void OooO00o(@InterfaceC1485da ValueAnimator valueAnimator, @InterfaceC1485da View view);
    }

    @SuppressLint({"LambdaLast"})
    public H7(@InterfaceC1485da OooO00o oooO00o, @InterfaceC1485da Collection<View> collection) {
        this.OooO00o = oooO00o;
        this.OooO0O0 = (View[]) collection.toArray(new View[0]);
    }

    public static void OooO(@InterfaceC1485da ValueAnimator valueAnimator, @InterfaceC1485da View view) {
        view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    @InterfaceC1485da
    public static H7 OooO0o(@InterfaceC1485da View... viewArr) {
        return new H7(new G7(), viewArr);
    }

    @InterfaceC1485da
    public static H7 OooO0o0(@InterfaceC1485da Collection<View> collection) {
        return new H7(new G7(), collection);
    }

    @InterfaceC1485da
    public static H7 OooO0oO(@InterfaceC1485da Collection<View> collection) {
        return new H7(new E7(), collection);
    }

    @InterfaceC1485da
    public static H7 OooO0oo(@InterfaceC1485da View... viewArr) {
        return new H7(new E7(), viewArr);
    }

    public static void OooOO0(@InterfaceC1485da ValueAnimator valueAnimator, @InterfaceC1485da View view) {
        Float f = (Float) valueAnimator.getAnimatedValue();
        view.setScaleX(f.floatValue());
        view.setScaleY(f.floatValue());
    }

    public static void OooOO0O(@InterfaceC1485da ValueAnimator valueAnimator, @InterfaceC1485da View view) {
        view.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static void OooOO0o(@InterfaceC1485da ValueAnimator valueAnimator, @InterfaceC1485da View view) {
        view.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    @InterfaceC1485da
    public static H7 OooOOO(@InterfaceC1485da View... viewArr) {
        return new H7(new D7(), viewArr);
    }

    @InterfaceC1485da
    public static H7 OooOOO0(@InterfaceC1485da Collection<View> collection) {
        return new H7(new D7(), collection);
    }

    @InterfaceC1485da
    public static H7 OooOOOO(@InterfaceC1485da Collection<View> collection) {
        return new H7(new F7(), collection);
    }

    @InterfaceC1485da
    public static H7 OooOOOo(@InterfaceC1485da View... viewArr) {
        return new H7(new F7(), viewArr);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(@InterfaceC1485da ValueAnimator valueAnimator) {
        for (View view : this.OooO0O0) {
            this.OooO00o.OooO00o(valueAnimator, view);
        }
    }

    @SuppressLint({"LambdaLast"})
    public H7(@InterfaceC1485da OooO00o oooO00o, @InterfaceC1485da View... viewArr) {
        this.OooO00o = oooO00o;
        this.OooO0O0 = viewArr;
    }
}
