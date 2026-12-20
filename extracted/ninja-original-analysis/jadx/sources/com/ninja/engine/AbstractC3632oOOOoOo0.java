package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.Property;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oOOOoOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3632oOOOoOo0 extends Drawable implements InterfaceC2679o0O0ooO {
    public static final Property<AbstractC3632oOOOoOo0, Float> Oooo0 = new OooO0OO(Float.class, "growFraction");
    public static final boolean Oooo00O = false;
    public static final int Oooo00o = 500;
    public final Context OooOOoo;
    public boolean OooOo;
    public final o0OO0OoO OooOo00;
    public ValueAnimator OooOo0O;
    public ValueAnimator OooOo0o;
    public float OooOoO;
    public boolean OooOoO0;
    public List<InterfaceC2679o0O0ooO.OooO00o> OooOoOO;
    public boolean OooOoo;
    public InterfaceC2679o0O0ooO.OooO00o OooOoo0;
    public float OooOooO;

    @InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo)
    public int Oooo000;
    public final Paint OooOooo = new Paint();
    public C2400o00O0oo OooOo0 = new C2400o00O0oo();

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoOo0$OooO00o */
    public class OooO00o extends AnimatorListenerAdapter {
        public OooO00o() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            AbstractC3632oOOOoOo0.this.OooO();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoOo0$OooO0O0 */
    public class OooO0O0 extends AnimatorListenerAdapter {
        public OooO0O0() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            AbstractC3632oOOOoOo0.super.setVisible(false, false);
            AbstractC3632oOOOoOo0.this.OooO0oo();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoOo0$OooO0OO */
    public class OooO0OO extends Property<AbstractC3632oOOOoOo0, Float> {
        public OooO0OO(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Float get(AbstractC3632oOOOoOo0 abstractC3632oOOOoOo0) {
            return Float.valueOf(abstractC3632oOOOoOo0.OooOO0O());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(AbstractC3632oOOOoOo0 abstractC3632oOOOoOo0, Float f) {
            abstractC3632oOOOoOo0.OooOOo0(f.floatValue());
        }
    }

    public AbstractC3632oOOOoOo0(@InterfaceC1485da Context context, @InterfaceC1485da o0OO0OoO o0oo0ooo) {
        this.OooOOoo = context;
        this.OooOo00 = o0oo0ooo;
        setAlpha(255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO() {
        InterfaceC2679o0O0ooO.OooO00o oooO00o = this.OooOoo0;
        if (oooO00o != null) {
            oooO00o.OooO0OO(this);
        }
        List<InterfaceC2679o0O0ooO.OooO00o> list = this.OooOoOO;
        if (list == null || this.OooOoo) {
            return;
        }
        Iterator<InterfaceC2679o0O0ooO.OooO00o> it = list.iterator();
        while (it.hasNext()) {
            it.next().OooO0OO(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO0oo() {
        InterfaceC2679o0O0ooO.OooO00o oooO00o = this.OooOoo0;
        if (oooO00o != null) {
            oooO00o.OooO0O0(this);
        }
        List<InterfaceC2679o0O0ooO.OooO00o> list = this.OooOoOO;
        if (list == null || this.OooOoo) {
            return;
        }
        Iterator<InterfaceC2679o0O0ooO.OooO00o> it = list.iterator();
        while (it.hasNext()) {
            it.next().OooO0O0(this);
        }
    }

    public boolean OooO0O0(@InterfaceC1485da InterfaceC2679o0O0ooO.OooO00o oooO00o) {
        List<InterfaceC2679o0O0ooO.OooO00o> list = this.OooOoOO;
        if (list == null || !list.contains(oooO00o)) {
            return false;
        }
        this.OooOoOO.remove(oooO00o);
        if (!this.OooOoOO.isEmpty()) {
            return true;
        }
        this.OooOoOO = null;
        return true;
    }

    public void OooO0OO() {
        this.OooOoOO.clear();
        this.OooOoOO = null;
    }

    public void OooO0Oo(@InterfaceC1485da InterfaceC2679o0O0ooO.OooO00o oooO00o) {
        if (this.OooOoOO == null) {
            this.OooOoOO = new ArrayList();
        }
        if (this.OooOoOO.contains(oooO00o)) {
            return;
        }
        this.OooOoOO.add(oooO00o);
    }

    public final void OooO0oO(@InterfaceC1485da ValueAnimator... valueAnimatorArr) {
        boolean z = this.OooOoo;
        this.OooOoo = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.cancel();
        }
        this.OooOoo = z;
    }

    public final void OooOO0(@InterfaceC1485da ValueAnimator... valueAnimatorArr) {
        boolean z = this.OooOoo;
        this.OooOoo = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.end();
        }
        this.OooOoo = z;
    }

    public float OooOO0O() {
        if (this.OooOo00.OooO0O0() || this.OooOo00.OooO00o()) {
            return (this.OooOoO0 || this.OooOo) ? this.OooOoO : this.OooOooO;
        }
        return 1.0f;
    }

    @InterfaceC1485da
    public ValueAnimator OooOO0o() {
        return this.OooOo0o;
    }

    public boolean OooOOO() {
        ValueAnimator valueAnimator = this.OooOo0o;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.OooOoO0;
    }

    public boolean OooOOO0() {
        return OooOo0o(false, false, false);
    }

    public boolean OooOOOO() {
        ValueAnimator valueAnimator = this.OooOo0O;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.OooOo;
    }

    public final void OooOOOo() {
        if (this.OooOo0O == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, Oooo0, 0.0f, 1.0f);
            this.OooOo0O = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.OooOo0O.setInterpolator(C2399o00O0oOo.OooO0O0);
            OooOo0O(this.OooOo0O);
        }
        if (this.OooOo0o == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, Oooo0, 1.0f, 0.0f);
            this.OooOo0o = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.OooOo0o.setInterpolator(C2399o00O0oOo.OooO0O0);
            OooOOo(this.OooOo0o);
        }
    }

    public final void OooOOo(@InterfaceC1485da ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.OooOo0o;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
        }
        this.OooOo0o = valueAnimator;
        valueAnimator.addListener(new OooO0O0());
    }

    public void OooOOo0(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        if (this.OooOooO != f) {
            this.OooOooO = f;
            invalidateSelf();
        }
    }

    public void OooOOoo(@InterfaceC1485da InterfaceC2679o0O0ooO.OooO00o oooO00o) {
        this.OooOoo0 = oooO00o;
    }

    public boolean OooOo(boolean z, boolean z2, boolean z3) {
        OooOOOo();
        if (!isVisible() && !z) {
            return false;
        }
        ValueAnimator valueAnimator = z ? this.OooOo0O : this.OooOo0o;
        ValueAnimator valueAnimator2 = z ? this.OooOo0o : this.OooOo0O;
        if (!z3) {
            if (valueAnimator2.isRunning()) {
                OooO0oO(valueAnimator2);
            }
            if (valueAnimator.isRunning()) {
                valueAnimator.end();
            } else {
                OooOO0(valueAnimator);
            }
            return super.setVisible(z, false);
        }
        if (valueAnimator.isRunning()) {
            return false;
        }
        boolean z4 = !z || super.setVisible(z, false);
        if (!(z ? this.OooOo00.OooO0O0() : this.OooOo00.OooO00o())) {
            OooOO0(valueAnimator);
            return z4;
        }
        if (z2 || !valueAnimator.isPaused()) {
            valueAnimator.start();
        } else {
            valueAnimator.resume();
        }
        return z4;
    }

    @PH
    public void OooOo0(boolean z, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        this.OooOo = z;
        this.OooOoO = f;
    }

    @PH
    public void OooOo00(boolean z, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        this.OooOoO0 = z;
        this.OooOoO = f;
    }

    public final void OooOo0O(@InterfaceC1485da ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.OooOo0O;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
        }
        this.OooOo0O = valueAnimator;
        valueAnimator.addListener(new OooO00o());
    }

    public boolean OooOo0o(boolean z, boolean z2, boolean z3) {
        return OooOo(z, z2, z3 && this.OooOo0.OooO00o(this.OooOOoo.getContentResolver()) > 0.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.Oooo000;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public boolean isRunning() {
        return OooOOOO() || OooOOO();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i) {
        this.Oooo000 = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@InterfaceC0711Ka ColorFilter colorFilter) {
        this.OooOooo.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return OooOo0o(z, z2, true);
    }

    public void start() {
        OooOo(true, true, false);
    }

    public void stop() {
        OooOo(false, true, false);
    }
}
