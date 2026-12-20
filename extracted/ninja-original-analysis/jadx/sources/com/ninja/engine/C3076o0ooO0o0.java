package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;

/* JADX INFO: renamed from: com.ninja.engine.o0ooO0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3076o0ooO0o0 extends AbstractC3780oOo00O0 {
    public static final int OooOOO = 100;
    public static final int OooOOOO = 150;
    public static final float OooOOOo = 0.8f;

    @InterfaceC0711Ka
    public EditText OooO;
    public final int OooO0o;
    public final int OooO0o0;

    @InterfaceC1485da
    public final TimeInterpolator OooO0oO;

    @InterfaceC1485da
    public final TimeInterpolator OooO0oo;
    public final View.OnClickListener OooOO0;
    public final View.OnFocusChangeListener OooOO0O;
    public AnimatorSet OooOO0o;
    public ValueAnimator OooOOO0;

    /* JADX INFO: renamed from: com.ninja.engine.o0ooO0o0$OooO00o */
    public class OooO00o extends AnimatorListenerAdapter {
        public OooO00o() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C3076o0ooO0o0.this.OooO0O0.OooooOo(true);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0ooO0o0$OooO0O0 */
    public class OooO0O0 extends AnimatorListenerAdapter {
        public OooO0O0() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C3076o0ooO0o0.this.OooO0O0.OooooOo(false);
        }
    }

    public C3076o0ooO0o0(@InterfaceC1485da com.google.android.material.textfield.OooO00o oooO00o) {
        super(oooO00o);
        this.OooOO0 = new View.OnClickListener() { // from class: com.ninja.engine.o0ooO00O
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.OooOOoo.Oooo00O(view);
            }
        };
        this.OooOO0O = new View.OnFocusChangeListener() { // from class: com.ninja.engine.o0ooO00o
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.OooO00o.Oooo00o(view, z);
            }
        };
        this.OooO0o0 = C5333v7.OooO0o(oooO00o.getContext(), C1293ak.OooO0OO.o0oo00Oo, 100);
        this.OooO0o = C5333v7.OooO0o(oooO00o.getContext(), C1293ak.OooO0OO.o0oo00Oo, 150);
        this.OooO0oO = C5333v7.OooO0oO(oooO00o.getContext(), C1293ak.OooO0OO.o0oo0o, C2399o00O0oOo.OooO00o);
        this.OooO0oo = C5333v7.OooO0oO(oooO00o.getContext(), C1293ak.OooO0OO.o0oo0O0O, C2399o00O0oOo.OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public void OooO00o(@InterfaceC1485da Editable editable) {
        if (this.OooO0O0.OooOoO0() != null) {
            return;
        }
        OooOoOO(Oooo0O0());
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public int OooO0OO() {
        return C1293ak.OooOOO0.OoooO0O;
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public int OooO0Oo() {
        return C1293ak.C1296OooO0oO.o000o000;
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public View.OnClickListener OooO0o() {
        return this.OooOO0;
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public View.OnFocusChangeListener OooO0o0() {
        return this.OooOO0O;
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public View.OnFocusChangeListener OooO0oO() {
        return this.OooOO0O;
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public void OooOOO(@InterfaceC0711Ka EditText editText) {
        this.OooO = editText;
        this.OooO00o.setEndIconVisible(Oooo0O0());
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public void OooOOo0(boolean z) {
        if (this.OooO0O0.OooOoO0() == null) {
            return;
        }
        OooOoOO(z);
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public void OooOOoo() {
        OooOooO();
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public void OooOo0() {
        EditText editText = this.OooO;
        if (editText != null) {
            editText.post(new Runnable() { // from class: com.ninja.engine.o0ooO0OO
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.Oooo0();
                }
            });
        }
    }

    public final void OooOoOO(boolean z) {
        boolean z2 = this.OooO0O0.Oooo0() == z;
        if (z && !this.OooOO0o.isRunning()) {
            this.OooOOO0.cancel();
            this.OooOO0o.start();
            if (z2) {
                this.OooOO0o.end();
                return;
            }
            return;
        }
        if (z) {
            return;
        }
        this.OooOO0o.cancel();
        this.OooOOO0.start();
        if (z2) {
            this.OooOOO0.end();
        }
    }

    public final ValueAnimator OooOoo() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.OooO0oo);
        valueAnimatorOfFloat.setDuration(this.OooO0o);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ninja.engine.o0ooO0Oo
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.OooO00o.Oooo000(valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator OooOoo0(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.OooO0oO);
        valueAnimatorOfFloat.setDuration(this.OooO0o0);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ninja.engine.o0ooO0O
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.OooO00o.OooOooo(valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    public final void OooOooO() {
        ValueAnimator valueAnimatorOooOoo = OooOoo();
        ValueAnimator valueAnimatorOooOoo0 = OooOoo0(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.OooOO0o = animatorSet;
        animatorSet.playTogether(valueAnimatorOooOoo, valueAnimatorOooOoo0);
        this.OooOO0o.addListener(new OooO00o());
        ValueAnimator valueAnimatorOooOoo1 = OooOoo0(1.0f, 0.0f);
        this.OooOOO0 = valueAnimatorOooOoo1;
        valueAnimatorOooOoo1.addListener(new OooO0O0());
    }

    public final /* synthetic */ void OooOooo(ValueAnimator valueAnimator) {
        this.OooO0Oo.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final /* synthetic */ void Oooo0() {
        OooOoOO(true);
    }

    public final /* synthetic */ void Oooo000(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.OooO0Oo.setScaleX(fFloatValue);
        this.OooO0Oo.setScaleY(fFloatValue);
    }

    public final /* synthetic */ void Oooo00O(View view) {
        EditText editText = this.OooO;
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (text != null) {
            text.clear();
        }
        OooOOo();
    }

    public final /* synthetic */ void Oooo00o(View view, boolean z) {
        OooOoOO(Oooo0O0());
    }

    public final boolean Oooo0O0() {
        EditText editText = this.OooO;
        return editText != null && (editText.hasFocus() || this.OooO0Oo.hasFocus()) && this.OooO.getText().length() > 0;
    }
}
