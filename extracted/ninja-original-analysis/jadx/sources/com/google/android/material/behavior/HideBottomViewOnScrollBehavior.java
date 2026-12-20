package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C2399o00O0oOo;
import com.ninja.engine.C5333v7;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC3525oOO0oO00;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.OooO0OO<V> {
    public static final int OooOoo = 175;
    public static final int OooOoo0 = 225;
    public static final int OooOooO = C1293ak.OooO0OO.o0oOooo0;
    public static final int OooOooo = C1293ak.OooO0OO.o0oo00O0;
    public static final int Oooo000 = C1293ak.OooO0OO.o0oo0O0O;
    public static final int Oooo00O = 1;
    public static final int Oooo00o = 2;

    @InterfaceC1485da
    public final LinkedHashSet<OooO0O0> OooOOoo;
    public int OooOo;
    public int OooOo0;
    public int OooOo00;
    public TimeInterpolator OooOo0O;
    public TimeInterpolator OooOo0o;
    public int OooOoO;

    @OooO0OO
    public int OooOoO0;

    @InterfaceC0711Ka
    public ViewPropertyAnimator OooOoOO;

    public class OooO00o extends AnimatorListenerAdapter {
        public OooO00o() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.OooOoOO = null;
        }
    }

    public interface OooO0O0 {
        void OooO00o(@InterfaceC1485da View view, @OooO0OO int i);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public @interface OooO0OO {
    }

    public HideBottomViewOnScrollBehavior() {
        this.OooOOoo = new LinkedHashSet<>();
        this.OooOo = 0;
        this.OooOoO0 = 2;
        this.OooOoO = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean OooOo00(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, int i) {
        this.OooOo = v.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v.getLayoutParams()).bottomMargin;
        this.OooOo00 = C5333v7.OooO0o(v.getContext(), OooOooO, 225);
        this.OooOo0 = C5333v7.OooO0o(v.getContext(), OooOooo, OooOoo);
        Context context = v.getContext();
        int i2 = Oooo000;
        this.OooOo0O = C5333v7.OooO0oO(context, i2, C2399o00O0oOo.OooO0Oo);
        this.OooOo0o = C5333v7.OooO0oO(v.getContext(), i2, C2399o00O0oOo.OooO0OO);
        return super.OooOo00(coordinatorLayout, v, i);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public void OooOoo0(CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view, int i, int i2, int i3, int i4, int i5, @InterfaceC1485da int[] iArr) {
        if (i2 > 0) {
            o000oOoO(v);
        } else if (i2 < 0) {
            OoooOOo(v);
        }
    }

    public final void Oooo(@InterfaceC1485da V v, int i, long j, TimeInterpolator timeInterpolator) {
        this.OooOoOO = v.animate().translationY(i).setInterpolator(timeInterpolator).setDuration(j).setListener(new OooO00o());
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean Oooo0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view, @InterfaceC1485da View view2, int i, int i2) {
        return i == 2;
    }

    public void Oooo0oo(@InterfaceC1485da OooO0O0 oooO0O0) {
        this.OooOOoo.add(oooO0O0);
    }

    public void OoooO(@InterfaceC1485da OooO0O0 oooO0O0) {
        this.OooOOoo.remove(oooO0O0);
    }

    public boolean OoooO0() {
        return this.OooOoO0 == 1;
    }

    public void OoooO00() {
        this.OooOOoo.clear();
    }

    public boolean OoooO0O() {
        return this.OooOoO0 == 2;
    }

    public void OoooOO0(@InterfaceC1485da V v, @InterfaceC3525oOO0oO00 int i) {
        this.OooOoO = i;
        if (this.OooOoO0 == 1) {
            v.setTranslationY(this.OooOo + i);
        }
    }

    public void OoooOOO(@InterfaceC1485da V v, boolean z) {
        if (OoooO0()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.OooOoOO;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v.clearAnimation();
        }
        OoooOoO(v, 1);
        int i = this.OooOo + this.OooOoO;
        if (z) {
            Oooo(v, i, this.OooOo0, this.OooOo0o);
        } else {
            v.setTranslationY(i);
        }
    }

    public void OoooOOo(@InterfaceC1485da V v) {
        OoooOo0(v, true);
    }

    public void OoooOo0(@InterfaceC1485da V v, boolean z) {
        if (OoooO0O()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.OooOoOO;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v.clearAnimation();
        }
        OoooOoO(v, 2);
        if (z) {
            Oooo(v, 0, this.OooOo00, this.OooOo0O);
        } else {
            v.setTranslationY(0);
        }
    }

    public final void OoooOoO(@InterfaceC1485da V v, @OooO0OO int i) {
        this.OooOoO0 = i;
        Iterator<OooO0O0> it = this.OooOOoo.iterator();
        while (it.hasNext()) {
            it.next().OooO00o(v, this.OooOoO0);
        }
    }

    public void o000oOoO(@InterfaceC1485da V v) {
        OoooOOO(v, true);
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOOoo = new LinkedHashSet<>();
        this.OooOo = 0;
        this.OooOoO0 = 2;
        this.OooOoO = 0;
    }
}
