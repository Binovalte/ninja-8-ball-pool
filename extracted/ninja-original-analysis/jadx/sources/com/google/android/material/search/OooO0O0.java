package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.ninja.engine.C1213Yk;
import com.ninja.engine.C1523e5;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2008kn;
import com.ninja.engine.C2399o00O0oOo;
import com.ninja.engine.C2667o0O0oOO0;
import com.ninja.engine.C3139oA;
import com.ninja.engine.C3603oOOOOoO;
import com.ninja.engine.C3633oOOOoOoO;
import com.ninja.engine.C3915oOoo0O;
import com.ninja.engine.C3980oOooo00;
import com.ninja.engine.C5013qH;
import com.ninja.engine.H7;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2888o0o00O0o;
import com.ninja.engine.Q0;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class OooO0O0 {
    public static final long OooOOOo = 300;
    public static final long OooOOo = 250;
    public static final long OooOOo0 = 50;
    public static final long OooOOoo = 150;
    public static final long OooOo = 0;
    public static final long OooOo0 = 300;
    public static final long OooOo00 = 75;
    public static final long OooOo0O = 250;
    public static final long OooOo0o = 42;
    public static final long OooOoO = 0;
    public static final long OooOoO0 = 83;
    public static final long OooOoOO = 250;
    public static final long OooOoo = 350;
    public static final float OooOoo0 = 0.95f;
    public static final long OooOooO = 150;
    public static final long OooOooo = 300;
    public final EditText OooO;
    public final SearchView OooO00o;
    public final View OooO0O0;
    public final ClippableRoundedCornerLayout OooO0OO;
    public final FrameLayout OooO0Oo;
    public final Toolbar OooO0o;
    public final FrameLayout OooO0o0;
    public final Toolbar OooO0oO;
    public final TextView OooO0oo;
    public final ImageButton OooOO0;
    public final View OooOO0O;
    public final TouchObserverFrameLayout OooOO0o;

    @InterfaceC0711Ka
    public AnimatorSet OooOOO;
    public final C1523e5 OooOOO0;
    public SearchBar OooOOOO;

    public class OooO00o extends AnimatorListenerAdapter {
        public OooO00o() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!OooO0O0.this.OooO00o.OooOo()) {
                OooO0O0.this.OooO00o.OoooOO0();
            }
            OooO0O0.this.OooO00o.setTransitionState(SearchView.EnumC0412OooO0Oo.SHOWN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            OooO0O0.this.OooO0OO.setVisibility(0);
            OooO0O0.this.OooOOOO.o00000o0();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.search.OooO0O0$OooO0O0, reason: collision with other inner class name */
    public class C0057OooO0O0 extends AnimatorListenerAdapter {
        public C0057OooO0O0() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            OooO0O0.this.OooO0OO.setVisibility(8);
            if (!OooO0O0.this.OooO00o.OooOo()) {
                OooO0O0.this.OooO00o.OooOo00();
            }
            OooO0O0.this.OooO00o.setTransitionState(SearchView.EnumC0412OooO0Oo.HIDDEN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            OooO0O0.this.OooO00o.setTransitionState(SearchView.EnumC0412OooO0Oo.HIDING);
        }
    }

    public class OooO0OO extends AnimatorListenerAdapter {
        public OooO0OO() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!OooO0O0.this.OooO00o.OooOo()) {
                OooO0O0.this.OooO00o.OoooOO0();
            }
            OooO0O0.this.OooO00o.setTransitionState(SearchView.EnumC0412OooO0Oo.SHOWN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            OooO0O0.this.OooO0OO.setVisibility(0);
            OooO0O0.this.OooO00o.setTransitionState(SearchView.EnumC0412OooO0Oo.SHOWING);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.search.OooO0O0$OooO0Oo, reason: case insensitive filesystem */
    public class C0411OooO0Oo extends AnimatorListenerAdapter {
        public C0411OooO0Oo() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            OooO0O0.this.OooO0OO.setVisibility(8);
            if (!OooO0O0.this.OooO00o.OooOo()) {
                OooO0O0.this.OooO00o.OooOo00();
            }
            OooO0O0.this.OooO00o.setTransitionState(SearchView.EnumC0412OooO0Oo.HIDDEN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            OooO0O0.this.OooO00o.setTransitionState(SearchView.EnumC0412OooO0Oo.HIDING);
        }
    }

    public class OooO0o0 extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean OooO00o;

        public OooO0o0(boolean z) {
            this.OooO00o = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            OooO0O0.this.OoooOO0(this.OooO00o ? 1.0f : 0.0f);
            OooO0O0.this.OooO0OO.OooO00o();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            OooO0O0.this.OoooOO0(this.OooO00o ? 0.0f : 1.0f);
        }
    }

    public OooO0O0(SearchView searchView) {
        this.OooO00o = searchView;
        this.OooO0O0 = searchView.OooOOoo;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = searchView.OooOo00;
        this.OooO0OO = clippableRoundedCornerLayout;
        this.OooO0Oo = searchView.OooOo0o;
        this.OooO0o0 = searchView.OooOo;
        this.OooO0o = searchView.OooOoO0;
        this.OooO0oO = searchView.OooOoO;
        this.OooO0oo = searchView.OooOoOO;
        this.OooO = searchView.OooOoo0;
        this.OooOO0 = searchView.OooOoo;
        this.OooOO0O = searchView.OooOooO;
        this.OooOO0o = searchView.OooOooo;
        this.OooOOO0 = new C1523e5(clippableRoundedCornerLayout);
    }

    public static /* synthetic */ void Oooo0oO(C3633oOOOoOoO c3633oOOOoOoO, ValueAnimator valueAnimator) {
        c3633oOOOoOoO.OooOOoo(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void Oooo0oo(C3915oOoo0O c3915oOoo0O, ValueAnimator valueAnimator) {
        c3915oOoo0O.OooO00o(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void OooOO0(AnimatorSet animatorSet) {
        ActionMenuView actionMenuViewOooO0O0 = C3139oA.OooO0O0(this.OooO0o);
        if (actionMenuViewOooO0O0 == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(OooOoo(actionMenuViewOooO0O0), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(H7.OooOOO(actionMenuViewOooO0O0));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(OooOooo(), 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(H7.OooOOOo(actionMenuViewOooO0O0));
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
    }

    public final void OooOO0O(AnimatorSet animatorSet) {
        ImageButton imageButtonOooO0o0 = C3139oA.OooO0o0(this.OooO0o);
        if (imageButtonOooO0o0 == null) {
            return;
        }
        Drawable drawableOooOOo0 = C3603oOOOOoO.OooOOo0(imageButtonOooO0o0.getDrawable());
        if (!this.OooO00o.OooOoO0()) {
            o000oOoO(drawableOooOOo0);
        } else {
            OooOOO0(animatorSet, drawableOooOOo0);
            OooOOO(animatorSet, drawableOooOOo0);
        }
    }

    public final void OooOO0o(AnimatorSet animatorSet) {
        ImageButton imageButtonOooO0o0 = C3139oA.OooO0o0(this.OooO0o);
        if (imageButtonOooO0o0 == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(OooOooO(imageButtonOooO0o0), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(H7.OooOOO(imageButtonOooO0o0));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(OooOooo(), 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(H7.OooOOOo(imageButtonOooO0o0));
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
    }

    public final void OooOOO(AnimatorSet animatorSet, Drawable drawable) {
        if (drawable instanceof C3915oOoo0O) {
            final C3915oOoo0O c3915oOoo0O = (C3915oOoo0O) drawable;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ninja.engine.yp
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    com.google.android.material.search.OooO0O0.Oooo0oo(c3915oOoo0O, valueAnimator);
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
    }

    public final void OooOOO0(AnimatorSet animatorSet, Drawable drawable) {
        if (drawable instanceof C3633oOOOoOoO) {
            final C3633oOOOoOoO c3633oOOOoOoO = (C3633oOOOoOoO) drawable;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ninja.engine.wp
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    com.google.android.material.search.OooO0O0.Oooo0oO(c3633oOOOoOoO, valueAnimator);
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
    }

    @InterfaceC1300am(34)
    public void OooOOOO() {
        this.OooOOO0.OooO0oO(this.OooOOOO);
        AnimatorSet animatorSet = this.OooOOO;
        if (animatorSet != null) {
            animatorSet.reverse();
        }
        this.OooOOO = null;
    }

    @InterfaceC1300am(34)
    public void OooOOOo() {
        this.OooOOO0.OooOO0(Oooo0o().getTotalDuration(), this.OooOOOO);
        if (this.OooOOO != null) {
            OooOo00(false).start();
            this.OooOOO.resume();
        }
        this.OooOOO = null;
    }

    public C1523e5 OooOOo() {
        return this.OooOOO0;
    }

    public final Animator OooOOo0(boolean z) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(C2008kn.OooO00o(z, C2399o00O0oOo.OooO0O0));
        if (this.OooO00o.OooOoo0()) {
            valueAnimatorOfFloat.addUpdateListener(new C3980oOooo00(C3139oA.OooO0O0(this.OooO0oO), C3139oA.OooO0O0(this.OooO0o)));
        }
        return valueAnimatorOfFloat;
    }

    public final AnimatorSet OooOOoo(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        OooOO0O(animatorSet);
        animatorSet.setDuration(z ? 300L : 250L);
        animatorSet.setInterpolator(C2008kn.OooO00o(z, C2399o00O0oOo.OooO0O0));
        return animatorSet;
    }

    public final Animator OooOo(boolean z) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.95f, 1.0f);
        valueAnimatorOfFloat.setDuration(z ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(C2008kn.OooO00o(z, C2399o00O0oOo.OooO0O0));
        valueAnimatorOfFloat.addUpdateListener(H7.OooO0oo(this.OooOO0o));
        return valueAnimatorOfFloat;
    }

    public final Animator OooOo0(boolean z) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z ? 50L : 42L);
        valueAnimatorOfFloat.setStartDelay(z ? 250L : 0L);
        valueAnimatorOfFloat.setInterpolator(C2008kn.OooO00o(z, C2399o00O0oOo.OooO00o));
        valueAnimatorOfFloat.addUpdateListener(H7.OooO0o(this.OooOO0));
        return valueAnimatorOfFloat;
    }

    public final AnimatorSet OooOo00(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        OooOO0o(animatorSet);
        OooOO0(animatorSet);
        animatorSet.setDuration(z ? 300L : 250L);
        animatorSet.setInterpolator(C2008kn.OooO00o(z, C2399o00O0oOo.OooO0O0));
        return animatorSet;
    }

    public final Animator OooOo0O(boolean z) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z ? 150L : 83L);
        valueAnimatorOfFloat.setStartDelay(z ? 75L : 0L);
        valueAnimatorOfFloat.setInterpolator(C2008kn.OooO00o(z, C2399o00O0oOo.OooO00o));
        valueAnimatorOfFloat.addUpdateListener(H7.OooO0o(this.OooOO0O, this.OooOO0o));
        return valueAnimatorOfFloat;
    }

    public final Animator OooOo0o(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(OooOo0O(z), OooOoO0(z), OooOo(z));
        return animatorSet;
    }

    public final Animator OooOoO(boolean z) {
        return Oooo0OO(z, false, this.OooO0oO);
    }

    public final Animator OooOoO0(boolean z) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat((this.OooOO0o.getHeight() * 0.050000012f) / 2.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(z ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(C2008kn.OooO00o(z, C2399o00O0oOo.OooO0O0));
        valueAnimatorOfFloat.addUpdateListener(H7.OooOOOo(this.OooOO0O));
        return valueAnimatorOfFloat;
    }

    public final Animator OooOoOO(boolean z) {
        return Oooo0OO(z, true, this.OooO);
    }

    public final int OooOoo(View view) {
        int iOooO0O0 = Q0.OooO0O0((ViewGroup.MarginLayoutParams) view.getLayoutParams());
        return C5013qH.OooOOoo(this.OooOOOO) ? this.OooOOOO.getLeft() - iOooO0O0 : (this.OooOOOO.getRight() - this.OooO00o.getWidth()) + iOooO0O0;
    }

    public final AnimatorSet OooOoo0(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        if (this.OooOOO == null) {
            animatorSet.playTogether(OooOOoo(z), OooOo00(z));
        }
        animatorSet.playTogether(Oooo00o(z), Oooo00O(z), OooOo0(z), OooOo0o(z), Oooo000(z), OooOoO(z), OooOOo0(z), OooOoOO(z), Oooo0(z));
        animatorSet.addListener(new OooO0o0(z));
        return animatorSet;
    }

    public final int OooOooO(View view) {
        int iOooO0OO = Q0.OooO0OO((ViewGroup.MarginLayoutParams) view.getLayoutParams());
        int iO00Oo0 = C1864jG.o00Oo0(this.OooOOOO);
        return C5013qH.OooOOoo(this.OooOOOO) ? ((this.OooOOOO.getWidth() - this.OooOOOO.getRight()) + iOooO0OO) - iO00Oo0 : (this.OooOOOO.getLeft() - iOooO0OO) + iO00Oo0;
    }

    public final int OooOooo() {
        return ((this.OooOOOO.getTop() + this.OooOOOO.getBottom()) / 2) - ((this.OooO0o0.getTop() + this.OooO0o0.getBottom()) / 2);
    }

    public final /* synthetic */ void Oooo(float f, float f2, Rect rect, ValueAnimator valueAnimator) {
        this.OooO0OO.OooO0OO(rect, C2399o00O0oOo.OooO00o(f, f2, valueAnimator.getAnimatedFraction()));
    }

    public final Animator Oooo0(boolean z) {
        return Oooo0OO(z, true, this.OooO0oo);
    }

    public final Animator Oooo000(boolean z) {
        return Oooo0OO(z, false, this.OooO0Oo);
    }

    public final Animator Oooo00O(boolean z) {
        Rect rectOooOOO0 = this.OooOOO0.OooOOO0();
        Rect rectOooOO0o = this.OooOOO0.OooOO0o();
        if (rectOooOOO0 == null) {
            rectOooOOO0 = C5013qH.OooO0Oo(this.OooO00o);
        }
        if (rectOooOO0o == null) {
            rectOooOO0o = C5013qH.OooO0OO(this.OooO0OO, this.OooOOOO);
        }
        final Rect rect = new Rect(rectOooOO0o);
        final float cornerSize = this.OooOOOO.getCornerSize();
        final float fMax = Math.max(this.OooO0OO.getCornerRadius(), this.OooOOO0.OooOO0O());
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new C1213Yk(rect), rectOooOO0o, rectOooOOO0);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ninja.engine.vp
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.OooO00o.Oooo(cornerSize, fMax, rect, valueAnimator);
            }
        });
        valueAnimatorOfObject.setDuration(z ? 300L : 250L);
        valueAnimatorOfObject.setInterpolator(C2008kn.OooO00o(z, C2399o00O0oOo.OooO0O0));
        return valueAnimatorOfObject;
    }

    public final Animator Oooo00o(boolean z) {
        TimeInterpolator timeInterpolator = z ? C2399o00O0oOo.OooO00o : C2399o00O0oOo.OooO0O0;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(C2008kn.OooO00o(z, timeInterpolator));
        valueAnimatorOfFloat.addUpdateListener(H7.OooO0o(this.OooO0O0));
        return valueAnimatorOfFloat;
    }

    public final AnimatorSet Oooo0O0(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(Oooo0o0());
        OooOO0O(animatorSet);
        animatorSet.setInterpolator(C2008kn.OooO00o(z, C2399o00O0oOo.OooO0O0));
        animatorSet.setDuration(z ? 350L : 300L);
        return animatorSet;
    }

    public final Animator Oooo0OO(boolean z, boolean z2, View view) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(z2 ? OooOooO(view) : OooOoo(view), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(H7.OooOOO(view));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(OooOooo(), 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(H7.OooOOOo(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(z ? 300L : 250L);
        animatorSet.setInterpolator(C2008kn.OooO00o(z, C2399o00O0oOo.OooO0O0));
        return animatorSet;
    }

    @InterfaceC2888o0o00O0o
    public AnimatorSet Oooo0o() {
        return this.OooOOOO != null ? Ooooo00() : Ooooo0o();
    }

    public final Animator Oooo0o0() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.OooO0OO.getHeight(), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(H7.OooOOOo(this.OooO0OO));
        return valueAnimatorOfFloat;
    }

    public final void OoooO(float f) {
        ActionMenuView actionMenuViewOooO0O0;
        if (!this.OooO00o.OooOoo0() || (actionMenuViewOooO0O0 = C3139oA.OooO0O0(this.OooO0o)) == null) {
            return;
        }
        actionMenuViewOooO0O0.setAlpha(f);
    }

    public final /* synthetic */ void OoooO0() {
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.OooO0OO;
        clippableRoundedCornerLayout.setTranslationY(clippableRoundedCornerLayout.getHeight());
        AnimatorSet animatorSetOooo0O0 = Oooo0O0(true);
        animatorSetOooo0O0.addListener(new OooO0OO());
        animatorSetOooo0O0.start();
    }

    public final /* synthetic */ void OoooO00() {
        AnimatorSet animatorSetOooOoo0 = OooOoo0(true);
        animatorSetOooOoo0.addListener(new OooO00o());
        animatorSetOooOoo0.start();
    }

    @InterfaceC0711Ka
    public C2667o0O0oOO0 OoooO0O() {
        return this.OooOOO0.OooO0OO();
    }

    public final void OoooOO0(float f) {
        this.OooOO0.setAlpha(f);
        this.OooOO0O.setAlpha(f);
        this.OooOO0o.setAlpha(f);
        OoooO(f);
    }

    public final void OoooOOO(Toolbar toolbar) {
        ActionMenuView actionMenuViewOooO0O0 = C3139oA.OooO0O0(toolbar);
        if (actionMenuViewOooO0O0 != null) {
            for (int i = 0; i < actionMenuViewOooO0O0.getChildCount(); i++) {
                View childAt = actionMenuViewOooO0O0.getChildAt(i);
                childAt.setClickable(false);
                childAt.setFocusable(false);
                childAt.setFocusableInTouchMode(false);
            }
        }
    }

    public void OoooOOo(SearchBar searchBar) {
        this.OooOOOO = searchBar;
    }

    public final void OoooOo0() {
        Toolbar toolbar;
        int i;
        Menu menu = this.OooO0oO.getMenu();
        if (menu != null) {
            menu.clear();
        }
        if (this.OooOOOO.getMenuResId() == -1 || !this.OooO00o.OooOoo0()) {
            toolbar = this.OooO0oO;
            i = 8;
        } else {
            this.OooO0oO.OooOoO(this.OooOOOO.getMenuResId());
            OoooOOO(this.OooO0oO);
            toolbar = this.OooO0oO;
            i = 0;
        }
        toolbar.setVisibility(i);
    }

    public void OoooOoO() {
        if (this.OooOOOO != null) {
            OooooO0();
        } else {
            OooooOO();
        }
    }

    public void OoooOoo(@InterfaceC1485da C2667o0O0oOO0 c2667o0O0oOO0) {
        this.OooOOO0.OooOo00(c2667o0O0oOO0, this.OooOOOO);
    }

    public final AnimatorSet Ooooo00() {
        if (this.OooO00o.OooOo()) {
            this.OooO00o.OooOo00();
        }
        AnimatorSet animatorSetOooOoo0 = OooOoo0(false);
        animatorSetOooOoo0.addListener(new C0057OooO0O0());
        animatorSetOooOoo0.start();
        return animatorSetOooOoo0;
    }

    public final AnimatorSet Ooooo0o() {
        if (this.OooO00o.OooOo()) {
            this.OooO00o.OooOo00();
        }
        AnimatorSet animatorSetOooo0O0 = Oooo0O0(false);
        animatorSetOooo0O0.addListener(new C0411OooO0Oo());
        animatorSetOooo0O0.start();
        return animatorSetOooo0O0;
    }

    public final void OooooO0() {
        if (this.OooO00o.OooOo()) {
            this.OooO00o.OoooOO0();
        }
        this.OooO00o.setTransitionState(SearchView.EnumC0412OooO0Oo.SHOWING);
        OoooOo0();
        this.OooO.setText(this.OooOOOO.getText());
        EditText editText = this.OooO;
        editText.setSelection(editText.getText().length());
        this.OooO0OO.setVisibility(4);
        this.OooO0OO.post(new Runnable() { // from class: com.ninja.engine.xp
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.OoooO00();
            }
        });
    }

    public final void OooooOO() {
        if (this.OooO00o.OooOo()) {
            final SearchView searchView = this.OooO00o;
            Objects.requireNonNull(searchView);
            searchView.postDelayed(new Runnable() { // from class: com.ninja.engine.zp
                @Override // java.lang.Runnable
                public final void run() {
                    searchView.OoooOO0();
                }
            }, 150L);
        }
        this.OooO0OO.setVisibility(4);
        this.OooO0OO.post(new Runnable() { // from class: com.ninja.engine.Ap
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.OoooO0();
            }
        });
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @InterfaceC1300am(34)
    public void OooooOo(@InterfaceC1485da C2667o0O0oOO0 c2667o0O0oOO0) {
        if (c2667o0O0oOO0.OooO00o() <= 0.0f) {
            return;
        }
        C1523e5 c1523e5 = this.OooOOO0;
        SearchBar searchBar = this.OooOOOO;
        c1523e5.OooOo0O(c2667o0O0oOO0, searchBar, searchBar.getCornerSize());
        AnimatorSet animatorSet = this.OooOOO;
        if (animatorSet != null) {
            animatorSet.setCurrentPlayTime((long) (c2667o0O0oOO0.OooO00o() * this.OooOOO.getDuration()));
            return;
        }
        if (this.OooO00o.OooOo()) {
            this.OooO00o.OooOo00();
        }
        if (this.OooO00o.OooOoO0()) {
            AnimatorSet animatorSetOooOOoo = OooOOoo(false);
            this.OooOOO = animatorSetOooOOoo;
            animatorSetOooOOoo.start();
            this.OooOOO.pause();
        }
    }

    public final void o000oOoO(Drawable drawable) {
        if (drawable instanceof C3633oOOOoOoO) {
            ((C3633oOOOoOoO) drawable).OooOOoo(1.0f);
        }
        if (drawable instanceof C3915oOoo0O) {
            ((C3915oOoo0O) drawable).OooO00o(1.0f);
        }
    }
}
