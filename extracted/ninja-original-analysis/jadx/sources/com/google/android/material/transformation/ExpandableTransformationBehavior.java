package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2877o0o000O0;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {

    @InterfaceC0711Ka
    public AnimatorSet OooOo0o;

    public class OooO00o extends AnimatorListenerAdapter {
        public OooO00o() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ExpandableTransformationBehavior.this.OooOo0o = null;
        }
    }

    public ExpandableTransformationBehavior() {
    }

    @InterfaceC1485da
    public abstract AnimatorSet OoooO(View view, View view2, boolean z, boolean z2);

    @Override // com.google.android.material.transformation.ExpandableBehavior
    @InterfaceC2877o0o000O0
    public boolean OoooO0(View view, View view2, boolean z, boolean z2) {
        AnimatorSet animatorSet = this.OooOo0o;
        boolean z3 = animatorSet != null;
        if (z3) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSetOoooO = OoooO(view, view2, z, z3);
        this.OooOo0o = animatorSetOoooO;
        animatorSetOoooO.addListener(new OooO00o());
        this.OooOo0o.start();
        if (!z2) {
            this.OooOo0o.end();
        }
        return true;
    }

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
