package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;

/* JADX INFO: renamed from: com.ninja.engine.o0oo0OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3044o0oo0OO extends AbstractC4612ooOo00oo<ObjectAnimator> {
    public static final int OooOO0O = 4;
    public static final int OooOO0o = 5400;
    public static final int OooOOO = 667;
    public static final int OooOOO0 = 667;
    public static final int OooOOOO = 333;
    public static final int OooOOOo = 333;
    public static final int OooOo0 = 250;
    public static final int OooOo00 = -20;
    public static final int OooOo0O = 1520;
    public float OooO;
    public ObjectAnimator OooO0OO;
    public ObjectAnimator OooO0Oo;
    public final o0OO0OoO OooO0o;
    public final C3928oOoo0o00 OooO0o0;
    public int OooO0oO;
    public float OooO0oo;
    public InterfaceC2679o0O0ooO.OooO00o OooOO0;
    public static final int[] OooOOo0 = {0, 1350, 2700, 4050};
    public static final int[] OooOOo = {667, 2017, 3367, 4717};
    public static final int[] OooOOoo = {1000, 2350, 3700, 5050};
    public static final Property<C3044o0oo0OO, Float> OooOo0o = new OooO0OO(Float.class, "animationFraction");
    public static final Property<C3044o0oo0OO, Float> OooOo = new C3045OooO0Oo(Float.class, "completeEndFraction");

    /* JADX INFO: renamed from: com.ninja.engine.o0oo0OO$OooO00o */
    public class OooO00o extends AnimatorListenerAdapter {
        public OooO00o() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            C3044o0oo0OO c3044o0oo0OO = C3044o0oo0OO.this;
            c3044o0oo0OO.OooO0oO = (c3044o0oo0OO.OooO0oO + 4) % C3044o0oo0OO.this.OooO0o.OooO0OO.length;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oo0OO$OooO0O0 */
    public class OooO0O0 extends AnimatorListenerAdapter {
        public OooO0O0() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            C3044o0oo0OO.this.OooO00o();
            C3044o0oo0OO c3044o0oo0OO = C3044o0oo0OO.this;
            InterfaceC2679o0O0ooO.OooO00o oooO00o = c3044o0oo0OO.OooOO0;
            if (oooO00o != null) {
                oooO00o.OooO0O0(c3044o0oo0OO.OooO00o);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oo0OO$OooO0OO */
    public class OooO0OO extends Property<C3044o0oo0OO, Float> {
        public OooO0OO(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Float get(C3044o0oo0OO c3044o0oo0OO) {
            return Float.valueOf(c3044o0oo0OO.OooOOo0());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(C3044o0oo0OO c3044o0oo0OO, Float f) {
            c3044o0oo0OO.OooO0oo(f.floatValue());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oo0OO$OooO0Oo, reason: case insensitive filesystem */
    public class C3045OooO0Oo extends Property<C3044o0oo0OO, Float> {
        public C3045OooO0Oo(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Float get(C3044o0oo0OO c3044o0oo0OO) {
            return Float.valueOf(c3044o0oo0OO.OooOOo());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(C3044o0oo0OO c3044o0oo0OO, Float f) {
            c3044o0oo0OO.OooOo0(f.floatValue());
        }
    }

    public C3044o0oo0OO(@InterfaceC1485da C3048o0oo0OOo c3048o0oo0OOo) {
        super(1);
        this.OooO0oO = 0;
        this.OooOO0 = null;
        this.OooO0o = c3048o0oo0OOo;
        this.OooO0o0 = new C3928oOoo0o00();
    }

    @Override // com.ninja.engine.AbstractC4612ooOo00oo
    public void OooO() {
        OooOOoo();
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
    public void OooO0Oo(@InterfaceC1485da InterfaceC2679o0O0ooO.OooO00o oooO00o) {
        this.OooOO0 = oooO00o;
    }

    @Override // com.ninja.engine.AbstractC4612ooOo00oo
    public void OooO0o() {
        ObjectAnimator objectAnimator = this.OooO0Oo;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (this.OooO00o.isVisible()) {
            this.OooO0Oo.start();
        } else {
            OooO00o();
        }
    }

    @Override // com.ninja.engine.AbstractC4612ooOo00oo
    @PH
    public void OooO0oO() {
        this.OooO0oO = 0;
        this.OooO0O0.get(0).OooO0OO = this.OooO0o.OooO0OO[0];
        this.OooO = 0.0f;
    }

    @Override // com.ninja.engine.AbstractC4612ooOo00oo
    @PH
    public void OooO0oo(float f) {
        this.OooO0oo = f;
        int i = (int) (f * 5400.0f);
        OooOo0O(i);
        OooOo00(i);
        this.OooO00o.invalidateSelf();
    }

    @Override // com.ninja.engine.AbstractC4612ooOo00oo
    public void OooOO0() {
        this.OooOO0 = null;
    }

    public final float OooOOo() {
        return this.OooO;
    }

    public final float OooOOo0() {
        return this.OooO0oo;
    }

    public final void OooOOoo() {
        if (this.OooO0OO == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, OooOo0o, 0.0f, 1.0f);
            this.OooO0OO = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(5400L);
            this.OooO0OO.setInterpolator(null);
            this.OooO0OO.setRepeatCount(-1);
            this.OooO0OO.addListener(new OooO00o());
        }
        if (this.OooO0Oo == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, OooOo, 0.0f, 1.0f);
            this.OooO0Oo = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(333L);
            this.OooO0Oo.setInterpolator(this.OooO0o0);
            this.OooO0Oo.addListener(new OooO0O0());
        }
    }

    public final void OooOo0(float f) {
        this.OooO = f;
    }

    public final void OooOo00(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            float fOooO0O0 = OooO0O0(i, OooOOoo[i2], 333);
            if (fOooO0O0 >= 0.0f && fOooO0O0 <= 1.0f) {
                int i3 = i2 + this.OooO0oO;
                int[] iArr = this.OooO0o.OooO0OO;
                int length = i3 % iArr.length;
                int length2 = (length + 1) % iArr.length;
                int i4 = iArr[length];
                int i5 = iArr[length2];
                float interpolation = this.OooO0o0.getInterpolation(fOooO0O0);
                this.OooO0O0.get(0).OooO0OO = C2550o00oo0o.OooO0O0().evaluate(interpolation, Integer.valueOf(i4), Integer.valueOf(i5)).intValue();
                return;
            }
        }
    }

    public final void OooOo0O(int i) {
        AbstractC3645oOOOooO.OooO00o oooO00o = this.OooO0O0.get(0);
        float f = this.OooO0oo;
        oooO00o.OooO00o = (f * 1520.0f) - 20.0f;
        oooO00o.OooO0O0 = f * 1520.0f;
        for (int i2 = 0; i2 < 4; i2++) {
            oooO00o.OooO0O0 += this.OooO0o0.getInterpolation(OooO0O0(i, OooOOo0[i2], 667)) * 250.0f;
            oooO00o.OooO00o += this.OooO0o0.getInterpolation(OooO0O0(i, OooOOo[i2], 667)) * 250.0f;
        }
        float f2 = oooO00o.OooO00o;
        float f3 = oooO00o.OooO0O0;
        oooO00o.OooO00o = (f2 + ((f3 - f2) * this.OooO)) / 360.0f;
        oooO00o.OooO0O0 = f3 / 360.0f;
    }
}
