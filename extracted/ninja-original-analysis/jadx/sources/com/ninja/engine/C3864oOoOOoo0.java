package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oOoOOoo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C3864oOoOOoo0 {
    public final View OooO00o;
    public final View OooO0O0;
    public final List<AnimatorListenerAdapter> OooO0OO = new ArrayList();
    public final List<View> OooO0Oo = new ArrayList();
    public long OooO0o;

    @InterfaceC0711Ka
    public ValueAnimator.AnimatorUpdateListener OooO0o0;
    public int OooO0oO;
    public int OooO0oo;

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOoo0$OooO00o */
    public class OooO00o extends AnimatorListenerAdapter {
        public OooO00o() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C3864oOoOOoo0.this.OooO0O0.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOoo0$OooO0O0 */
    public class OooO0O0 extends AnimatorListenerAdapter {
        public OooO0O0() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C3864oOoOOoo0.this.OooO0O0.setVisibility(8);
        }
    }

    public C3864oOoOOoo0(@InterfaceC1485da View view, @InterfaceC1485da View view2) {
        this.OooO00o = view;
        this.OooO0O0 = view2;
    }

    public final Animator OooO(boolean z) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat((this.OooO0O0.getLeft() - this.OooO00o.getLeft()) + (this.OooO00o.getRight() - this.OooO0O0.getRight()), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(H7.OooOOO0(this.OooO0Oo));
        valueAnimatorOfFloat.setDuration(this.OooO0o);
        valueAnimatorOfFloat.setInterpolator(C2008kn.OooO00o(z, C2399o00O0oOo.OooO0O0));
        return valueAnimatorOfFloat;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public C3864oOoOOoo0 OooO0OO(@InterfaceC1485da Collection<View> collection) {
        this.OooO0Oo.addAll(collection);
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public C3864oOoOOoo0 OooO0Oo(@InterfaceC1485da View... viewArr) {
        Collections.addAll(this.OooO0Oo, viewArr);
        return this;
    }

    public final void OooO0o(Animator animator, List<AnimatorListenerAdapter> list) {
        Iterator<AnimatorListenerAdapter> it = list.iterator();
        while (it.hasNext()) {
            animator.addListener(it.next());
        }
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public C3864oOoOOoo0 OooO0o0(@InterfaceC1485da AnimatorListenerAdapter animatorListenerAdapter) {
        this.OooO0OO.add(animatorListenerAdapter);
        return this;
    }

    public final AnimatorSet OooO0oO(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(OooOO0O(z), OooOO0o(z), OooO(z));
        return animatorSet;
    }

    @InterfaceC1485da
    public Animator OooO0oo() {
        AnimatorSet animatorSetOooO0oO = OooO0oO(false);
        animatorSetOooO0oO.addListener(new OooO0O0());
        OooO0o(animatorSetOooO0oO, this.OooO0OO);
        return animatorSetOooO0oO;
    }

    @InterfaceC1485da
    public Animator OooOO0() {
        AnimatorSet animatorSetOooO0oO = OooO0oO(true);
        animatorSetOooO0oO.addListener(new OooO00o());
        OooO0o(animatorSetOooO0oO, this.OooO0OO);
        return animatorSetOooO0oO;
    }

    public final Animator OooOO0O(boolean z) {
        Rect rectOooO0o0 = C5013qH.OooO0o0(this.OooO00o, this.OooO0oO);
        Rect rectOooO0o1 = C5013qH.OooO0o0(this.OooO0O0, this.OooO0oo);
        final Rect rect = new Rect(rectOooO0o0);
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new C1213Yk(rect), rectOooO0o0, rectOooO0o1);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ninja.engine.oOoOOoOo
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.OooO00o.OooOOO0(rect, valueAnimator);
            }
        });
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.OooO0o0;
        if (animatorUpdateListener != null) {
            valueAnimatorOfObject.addUpdateListener(animatorUpdateListener);
        }
        valueAnimatorOfObject.setDuration(this.OooO0o);
        valueAnimatorOfObject.setInterpolator(C2008kn.OooO00o(z, C2399o00O0oOo.OooO0O0));
        return valueAnimatorOfObject;
    }

    public final Animator OooOO0o(boolean z) {
        List<View> listOooOO0O = C5013qH.OooOO0O(this.OooO0O0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(H7.OooO0o0(listOooOO0O));
        valueAnimatorOfFloat.setDuration(this.OooO0o);
        valueAnimatorOfFloat.setInterpolator(C2008kn.OooO00o(z, C2399o00O0oOo.OooO00o));
        return valueAnimatorOfFloat;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public C3864oOoOOoo0 OooOOO(@InterfaceC0711Ka ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.OooO0o0 = animatorUpdateListener;
        return this;
    }

    public final /* synthetic */ void OooOOO0(Rect rect, ValueAnimator valueAnimator) {
        C5013qH.OooOoOO(this.OooO0O0, rect);
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public C3864oOoOOoo0 OooOOOO(int i) {
        this.OooO0oO = i;
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public C3864oOoOOoo0 OooOOOo(long j) {
        this.OooO0o = j;
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public C3864oOoOOoo0 OooOOo0(int i) {
        this.OooO0oo = i;
        return this;
    }
}
