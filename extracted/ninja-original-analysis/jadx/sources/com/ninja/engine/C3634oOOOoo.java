package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.oOOOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C3634oOOOoo {
    public static final int OooO00o = -1728053248;
    public static final int OooO0O0 = Color.alpha(-1728053248);

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoo$OooO00o */
    public class OooO00o extends AnimatorListenerAdapter {
        public final /* synthetic */ C3639oOOOoo0O OooO00o;
        public final /* synthetic */ View OooO0O0;

        public OooO00o(C3639oOOOoo0O c3639oOOOoo0O, View view) {
            this.OooO00o = c3639oOOOoo0O;
            this.OooO0O0 = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.OooO00o.OooO0oO(this.OooO0O0, false);
            this.OooO00o.setScrimColor(-1728053248);
        }
    }

    @InterfaceC1485da
    public static Animator.AnimatorListener OooO0O0(@InterfaceC1485da C3639oOOOoo0O c3639oOOOoo0O, @InterfaceC1485da View view) {
        return new OooO00o(c3639oOOOoo0O, view);
    }

    @InterfaceC1485da
    public static ValueAnimator.AnimatorUpdateListener OooO0OO(@InterfaceC1485da final C3639oOOOoo0O c3639oOOOoo0O) {
        return new ValueAnimator.AnimatorUpdateListener() { // from class: com.ninja.engine.oOOOoo0o
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C3634oOOOoo.OooO0Oo(c3639oOOOoo0O, valueAnimator);
            }
        };
    }

    public static /* synthetic */ void OooO0Oo(C3639oOOOoo0O c3639oOOOoo0O, ValueAnimator valueAnimator) {
        c3639oOOOoo0O.setScrimColor(C3179oO000o0o.OooOooO(-1728053248, C2399o00O0oOo.OooO0OO(OooO0O0, 0, valueAnimator.getAnimatedFraction())));
    }
}
