package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class O0O0O0 extends AbstractC4612ooOo00oo<ObjectAnimator> {
    public static final int OooOO0O = 1800;
    public float OooO;
    public ObjectAnimator OooO0OO;
    public ObjectAnimator OooO0Oo;
    public final o0OO0OoO OooO0o;
    public final Interpolator[] OooO0o0;
    public int OooO0oO;
    public boolean OooO0oo;
    public InterfaceC2679o0O0ooO.OooO00o OooOO0;
    public static final int[] OooOO0o = {533, 567, 850, 750};
    public static final int[] OooOOO0 = {1267, 1000, 333, 0};
    public static final Property<O0O0O0, Float> OooOOO = new OooO0OO(Float.class, "animationFraction");

    public class OooO00o extends AnimatorListenerAdapter {
        public OooO00o() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            O0O0O0 o0o0o0 = O0O0O0.this;
            o0o0o0.OooO0oO = (o0o0o0.OooO0oO + 1) % O0O0O0.this.OooO0o.OooO0OO.length;
            O0O0O0.this.OooO0oo = true;
        }
    }

    public class OooO0O0 extends AnimatorListenerAdapter {
        public OooO0O0() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            O0O0O0.this.OooO00o();
            O0O0O0 o0o0o0 = O0O0O0.this;
            InterfaceC2679o0O0ooO.OooO00o oooO00o = o0o0o0.OooOO0;
            if (oooO00o != null) {
                oooO00o.OooO0O0(o0o0o0.OooO00o);
            }
        }
    }

    public class OooO0OO extends Property<O0O0O0, Float> {
        public OooO0OO(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Float get(O0O0O0 o0o0o0) {
            return Float.valueOf(o0o0o0.OooOOOo());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(O0O0O0 o0o0o0, Float f) {
            o0o0o0.OooO0oo(f.floatValue());
        }
    }

    public O0O0O0(@InterfaceC1485da Context context, @InterfaceC1485da O0o0ooo o0o0ooo) {
        super(2);
        this.OooO0oO = 0;
        this.OooOO0 = null;
        this.OooO0o = o0o0ooo;
        this.OooO0o0 = new Interpolator[]{C2401o00O0oo0.OooO0O0(context, C1293ak.OooO00o.OooOooO), C2401o00O0oo0.OooO0O0(context, C1293ak.OooO00o.OooOooo), C2401o00O0oo0.OooO0O0(context, C1293ak.OooO00o.Oooo000), C2401o00O0oo0.OooO0O0(context, C1293ak.OooO00o.Oooo00O)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float OooOOOo() {
        return this.OooO;
    }

    private void OooOOo() {
        if (this.OooO0oo) {
            Iterator<AbstractC3645oOOOooO.OooO00o> it = this.OooO0O0.iterator();
            while (it.hasNext()) {
                it.next().OooO0OO = this.OooO0o.OooO0OO[this.OooO0oO];
            }
            this.OooO0oo = false;
        }
    }

    private void OooOOo0() {
        if (this.OooO0OO == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, OooOOO, 0.0f, 1.0f);
            this.OooO0OO = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1800L);
            this.OooO0OO.setInterpolator(null);
            this.OooO0OO.setRepeatCount(-1);
            this.OooO0OO.addListener(new OooO00o());
        }
        if (this.OooO0Oo == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, OooOOO, 1.0f);
            this.OooO0Oo = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(1800L);
            this.OooO0Oo.setInterpolator(null);
            this.OooO0Oo.addListener(new OooO0O0());
        }
    }

    private void OooOOoo(int i) {
        for (int i2 = 0; i2 < this.OooO0O0.size(); i2++) {
            AbstractC3645oOOOooO.OooO00o oooO00o = this.OooO0O0.get(i2);
            int[] iArr = OooOOO0;
            int i3 = i2 * 2;
            int i4 = iArr[i3];
            int[] iArr2 = OooOO0o;
            oooO00o.OooO00o = B5.OooO0Oo(this.OooO0o0[i3].getInterpolation(OooO0O0(i, i4, iArr2[i3])), 0.0f, 1.0f);
            int i5 = i3 + 1;
            oooO00o.OooO0O0 = B5.OooO0Oo(this.OooO0o0[i5].getInterpolation(OooO0O0(i, iArr[i5], iArr2[i5])), 0.0f, 1.0f);
        }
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
    public void OooO0Oo(@InterfaceC1485da InterfaceC2679o0O0ooO.OooO00o oooO00o) {
        this.OooOO0 = oooO00o;
    }

    @Override // com.ninja.engine.AbstractC4612ooOo00oo
    public void OooO0o() {
        ObjectAnimator objectAnimator = this.OooO0Oo;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        OooO00o();
        if (this.OooO00o.isVisible()) {
            this.OooO0Oo.setFloatValues(this.OooO, 1.0f);
            this.OooO0Oo.setDuration((long) ((1.0f - this.OooO) * 1800.0f));
            this.OooO0Oo.start();
        }
    }

    @Override // com.ninja.engine.AbstractC4612ooOo00oo
    @PH
    public void OooO0oO() {
        this.OooO0oO = 0;
        Iterator<AbstractC3645oOOOooO.OooO00o> it = this.OooO0O0.iterator();
        while (it.hasNext()) {
            it.next().OooO0OO = this.OooO0o.OooO0OO[0];
        }
    }

    @Override // com.ninja.engine.AbstractC4612ooOo00oo
    @PH
    public void OooO0oo(float f) {
        this.OooO = f;
        OooOOoo((int) (f * 1800.0f));
        OooOOo();
        this.OooO00o.invalidateSelf();
    }

    @Override // com.ninja.engine.AbstractC4612ooOo00oo
    public void OooOO0() {
        this.OooOO0 = null;
    }
}
