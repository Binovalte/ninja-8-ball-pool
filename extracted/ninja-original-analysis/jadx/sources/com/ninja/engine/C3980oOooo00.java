package com.ninja.engine;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.oOooo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C3980oOooo00 implements ValueAnimator.AnimatorUpdateListener {

    @InterfaceC0711Ka
    public final View OooO00o;

    @InterfaceC0711Ka
    public final View OooO0O0;
    public final float[] OooO0OO = new float[2];

    public C3980oOooo00(@InterfaceC0711Ka View view, @InterfaceC0711Ka View view2) {
        this.OooO00o = view;
        this.OooO0O0 = view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(@InterfaceC1485da ValueAnimator valueAnimator) {
        C3919oOoo0OO.OooO00o(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.OooO0OO);
        View view = this.OooO00o;
        if (view != null) {
            view.setAlpha(this.OooO0OO[0]);
        }
        View view2 = this.OooO0O0;
        if (view2 != null) {
            view2.setAlpha(this.OooO0OO[1]);
        }
    }
}
