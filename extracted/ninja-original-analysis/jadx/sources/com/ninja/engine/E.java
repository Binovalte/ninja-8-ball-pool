package com.ninja.engine;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public class E extends AbstractC2837o0OoOoO implements Choreographer.FrameCallback {

    @InterfaceC0711Ka
    public C1517e OooOoo0;
    public float OooOo0 = 1.0f;
    public boolean OooOo0O = false;
    public long OooOo0o = 0;
    public float OooOo = 0.0f;
    public int OooOoO0 = 0;
    public float OooOoO = -2.1474836E9f;
    public float OooOoOO = 2.1474836E9f;

    @PH
    public boolean OooOoo = false;

    public void OooO() {
        this.OooOoo0 = null;
        this.OooOoO = -2.1474836E9f;
        this.OooOoOO = 2.1474836E9f;
    }

    @InterfaceC5202t0
    public void OooOO0() {
        OooOoO();
        OooO0Oo(OooOo0());
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
    public float OooOOO() {
        C1517e c1517e = this.OooOoo0;
        if (c1517e == null) {
            return 0.0f;
        }
        return (this.OooOo - c1517e.OooOOOo()) / (this.OooOoo0.OooO0o() - this.OooOoo0.OooOOOo());
    }

    public float OooOOOO() {
        return this.OooOo;
    }

    public final float OooOOOo() {
        C1517e c1517e = this.OooOoo0;
        if (c1517e == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / c1517e.OooO0oo()) / Math.abs(this.OooOo0);
    }

    public float OooOOo0() {
        C1517e c1517e = this.OooOoo0;
        if (c1517e == null) {
            return 0.0f;
        }
        float f = this.OooOoOO;
        return f == 2.1474836E9f ? c1517e.OooO0o() : f;
    }

    public float OooOOoo() {
        C1517e c1517e = this.OooOoo0;
        if (c1517e == null) {
            return 0.0f;
        }
        float f = this.OooOoO;
        return f == -2.1474836E9f ? c1517e.OooOOOo() : f;
    }

    public void OooOo() {
        if (isRunning()) {
            OooOoOO(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    public final boolean OooOo0() {
        return OooOo00() < 0.0f;
    }

    public float OooOo00() {
        return this.OooOo0;
    }

    @InterfaceC5202t0
    public void OooOo0O() {
        OooOoO();
    }

    @InterfaceC5202t0
    public void OooOo0o() {
        this.OooOoo = true;
        OooO0o(OooOo0());
        OooOooo((int) (OooOo0() ? OooOOo0() : OooOOoo()));
        this.OooOo0o = 0L;
        this.OooOoO0 = 0;
        OooOo();
    }

    @InterfaceC5202t0
    public void OooOoO() {
        OooOoOO(true);
    }

    @InterfaceC5202t0
    public void OooOoOO(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.OooOoo = false;
        }
    }

    public void OooOoo() {
        Oooo0(-OooOo00());
    }

    @InterfaceC5202t0
    public void OooOoo0() {
        float fOooOOoo;
        this.OooOoo = true;
        OooOo();
        this.OooOo0o = 0L;
        if (OooOo0() && OooOOOO() == OooOOoo()) {
            fOooOOoo = OooOOo0();
        } else if (OooOo0() || OooOOOO() != OooOOo0()) {
            return;
        } else {
            fOooOOoo = OooOOoo();
        }
        this.OooOo = fOooOOoo;
    }

    public void OooOooO(C1517e c1517e) {
        float fOooOOOo;
        float fOooO0o;
        boolean z = this.OooOoo0 == null;
        this.OooOoo0 = c1517e;
        if (z) {
            fOooOOOo = (int) Math.max(this.OooOoO, c1517e.OooOOOo());
            fOooO0o = Math.min(this.OooOoOO, c1517e.OooO0o());
        } else {
            fOooOOOo = (int) c1517e.OooOOOo();
            fOooO0o = c1517e.OooO0o();
        }
        Oooo00O(fOooOOOo, (int) fOooO0o);
        float f = this.OooOo;
        this.OooOo = 0.0f;
        OooOooo((int) f);
        OooO0oO();
    }

    public void OooOooo(float f) {
        if (this.OooOo == f) {
            return;
        }
        this.OooOo = A6.OooO0OO(f, OooOOoo(), OooOOo0());
        this.OooOo0o = 0L;
        OooO0oO();
    }

    public void Oooo0(float f) {
        this.OooOo0 = f;
    }

    public void Oooo000(float f) {
        Oooo00O(this.OooOoO, f);
    }

    public void Oooo00O(float f, float f2) {
        if (f > f2) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
        }
        C1517e c1517e = this.OooOoo0;
        float fOooOOOo = c1517e == null ? -3.4028235E38f : c1517e.OooOOOo();
        C1517e c1517e2 = this.OooOoo0;
        float fOooO0o = c1517e2 == null ? Float.MAX_VALUE : c1517e2.OooO0o();
        this.OooOoO = A6.OooO0OO(f, fOooOOOo, fOooO0o);
        this.OooOoOO = A6.OooO0OO(f2, fOooOOOo, fOooO0o);
        OooOooo((int) A6.OooO0OO(this.OooOo, f, f2));
    }

    public void Oooo00o(int i) {
        Oooo00O(i, (int) this.OooOoOO);
    }

    public final void Oooo0O0() {
        if (this.OooOoo0 == null) {
            return;
        }
        float f = this.OooOo;
        if (f < this.OooOoO || f > this.OooOoOO) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.OooOoO), Float.valueOf(this.OooOoOO), Float.valueOf(this.OooOo)));
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @InterfaceC5202t0
    public void cancel() {
        OooO0OO();
        OooOoO();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        OooOo();
        if (this.OooOoo0 == null || !isRunning()) {
            return;
        }
        O0000O00.OooO00o("LottieValueAnimator#doFrame");
        long j2 = this.OooOo0o;
        float fOooOOOo = (j2 != 0 ? j - j2 : 0L) / OooOOOo();
        float f = this.OooOo;
        if (OooOo0()) {
            fOooOOOo = -fOooOOOo;
        }
        float f2 = f + fOooOOOo;
        this.OooOo = f2;
        boolean z = !A6.OooO0o0(f2, OooOOoo(), OooOOo0());
        this.OooOo = A6.OooO0OO(this.OooOo, OooOOoo(), OooOOo0());
        this.OooOo0o = j;
        OooO0oO();
        if (z) {
            if (getRepeatCount() == -1 || this.OooOoO0 < getRepeatCount()) {
                OooO0o0();
                this.OooOoO0++;
                if (getRepeatMode() == 2) {
                    this.OooOo0O = !this.OooOo0O;
                    OooOoo();
                } else {
                    this.OooOo = OooOo0() ? OooOOo0() : OooOOoo();
                }
                this.OooOo0o = j;
            } else {
                this.OooOo = this.OooOo0 < 0.0f ? OooOOoo() : OooOOo0();
                OooOoO();
                OooO0Oo(OooOo0());
            }
        }
        Oooo0O0();
        O0000O00.OooO0O0("LottieValueAnimator#doFrame");
    }

    @Override // android.animation.ValueAnimator
    @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
    public float getAnimatedFraction() {
        float fOooOOo0;
        float fOooOOoo;
        if (this.OooOoo0 == null) {
            return 0.0f;
        }
        if (OooOo0()) {
            fOooOOo0 = OooOOo0();
            fOooOOoo = this.OooOo;
        } else {
            fOooOOo0 = this.OooOo;
            fOooOOoo = OooOOoo();
        }
        return (fOooOOo0 - fOooOOoo) / (OooOOo0() - OooOOoo());
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(OooOOO());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        C1517e c1517e = this.OooOoo0;
        if (c1517e == null) {
            return 0L;
        }
        return (long) c1517e.OooO0Oo();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.OooOoo;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.OooOo0O) {
            return;
        }
        this.OooOo0O = false;
        OooOoo();
    }
}
