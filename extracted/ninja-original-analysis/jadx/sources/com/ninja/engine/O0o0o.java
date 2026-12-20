package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;

/* JADX INFO: loaded from: classes.dex */
public final class O0o0o extends AbstractC4612ooOo00oo<ObjectAnimator> {
    public static final int OooO = 667;
    public static final int OooOO0 = 333;
    public static final Property<O0o0o, Float> OooOO0O = new OooO0O0(Float.class, "animationFraction");
    public ObjectAnimator OooO0OO;
    public C3928oOoo0o00 OooO0Oo;
    public int OooO0o;
    public final o0OO0OoO OooO0o0;
    public boolean OooO0oO;
    public float OooO0oo;

    public class OooO00o extends AnimatorListenerAdapter {
        public OooO00o() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            O0o0o o0o0o = O0o0o.this;
            o0o0o.OooO0o = (o0o0o.OooO0o + 1) % O0o0o.this.OooO0o0.OooO0OO.length;
            O0o0o.this.OooO0oO = true;
        }
    }

    public class OooO0O0 extends Property<O0o0o, Float> {
        public OooO0O0(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Float get(O0o0o o0o0o) {
            return Float.valueOf(o0o0o.OooOOOo());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(O0o0o o0o0o, Float f) {
            o0o0o.OooO0oo(f.floatValue());
        }
    }

    public O0o0o(@InterfaceC1485da O0o0ooo o0o0ooo) {
        super(3);
        this.OooO0o = 1;
        this.OooO0o0 = o0o0ooo;
        this.OooO0Oo = new C3928oOoo0o00();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float OooOOOo() {
        return this.OooO0oo;
    }

    private void OooOOo0() {
        if (this.OooO0OO == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, OooOO0O, 0.0f, 1.0f);
            this.OooO0OO = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(333L);
            this.OooO0OO.setInterpolator(null);
            this.OooO0OO.setRepeatCount(-1);
            this.OooO0OO.addListener(new OooO00o());
        }
    }

    private void OooOOoo(int i) {
        this.OooO0O0.get(0).OooO00o = 0.0f;
        float fOooO0O0 = OooO0O0(i, 0, 667);
        AbstractC3645oOOOooO.OooO00o oooO00o = this.OooO0O0.get(0);
        AbstractC3645oOOOooO.OooO00o oooO00o2 = this.OooO0O0.get(1);
        float interpolation = this.OooO0Oo.getInterpolation(fOooO0O0);
        oooO00o2.OooO00o = interpolation;
        oooO00o.OooO0O0 = interpolation;
        AbstractC3645oOOOooO.OooO00o oooO00o3 = this.OooO0O0.get(1);
        AbstractC3645oOOOooO.OooO00o oooO00o4 = this.OooO0O0.get(2);
        float interpolation2 = this.OooO0Oo.getInterpolation(fOooO0O0 + 0.49925038f);
        oooO00o4.OooO00o = interpolation2;
        oooO00o3.OooO0O0 = interpolation2;
        this.OooO0O0.get(2).OooO0O0 = 1.0f;
    }

    @Override // com.ninja.engine.AbstractC4612ooOo00oo
    public void OooO() {
        OooOOo0();
        OooO0oO();
        this.OooO0OO.start();
    }

    @Override // com.ninja.engine.AbstractC4612ooOo00oo
    public void OooO00o() {
        ObjectAnimator objectAnimator = this.OooO0OO;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.ninja.engine.AbstractC4612ooOo00oo
    public void OooO0OO() {
        OooO0oO();
    }

    @Override // com.ninja.engine.AbstractC4612ooOo00oo
    @PH
    public void OooO0oO() {
        this.OooO0oO = true;
        this.OooO0o = 1;
        for (AbstractC3645oOOOooO.OooO00o oooO00o : this.OooO0O0) {
            o0OO0OoO o0oo0ooo = this.OooO0o0;
            oooO00o.OooO0OO = o0oo0ooo.OooO0OO[0];
            oooO00o.OooO0Oo = o0oo0ooo.OooO0oO / 2;
        }
    }

    @Override // com.ninja.engine.AbstractC4612ooOo00oo
    @PH
    public void OooO0oo(float f) {
        this.OooO0oo = f;
        OooOOoo((int) (f * 333.0f));
        OooOOo();
        this.OooO00o.invalidateSelf();
    }

    public final void OooOOo() {
        if (!this.OooO0oO || this.OooO0O0.get(1).OooO0O0 >= 1.0f) {
            return;
        }
        this.OooO0O0.get(2).OooO0OO = this.OooO0O0.get(1).OooO0OO;
        this.OooO0O0.get(1).OooO0OO = this.OooO0O0.get(0).OooO0OO;
        this.OooO0O0.get(0).OooO0OO = this.OooO0o0.OooO0OO[this.OooO0o];
        this.OooO0oO = false;
    }

    @Override // com.ninja.engine.AbstractC4612ooOo00oo
    public void OooO0o() {
    }

    @Override // com.ninja.engine.AbstractC4612ooOo00oo
    public void OooOO0() {
    }

    @Override // com.ninja.engine.AbstractC4612ooOo00oo
    public void OooO0Oo(@InterfaceC0711Ka InterfaceC2679o0O0ooO.OooO00o oooO00o) {
    }
}
