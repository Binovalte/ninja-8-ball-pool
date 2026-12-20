package com.ninja.engine;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;

/* JADX INFO: renamed from: com.ninja.engine.o0O00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC2616o0O00o implements View.OnTouchListener {
    public static final int Oooo = 0;
    public static final float Oooo0O0 = 0.0f;
    public static final float Oooo0OO = Float.MAX_VALUE;
    public static final int Oooo0o = 0;
    public static final float Oooo0o0 = 0.0f;
    public static final int Oooo0oO = 1;
    public static final int Oooo0oo = 2;
    public static final int OoooO = 1575;
    public static final int OoooO0 = 1;
    public static final int OoooO00 = 1;
    public static final int OoooO0O = 315;
    public static final float OoooOO0 = Float.MAX_VALUE;
    public static final float OoooOOO = 1.0f;
    public static final int OoooOOo = ViewConfiguration.getTapTimeout();
    public static final int OoooOo0 = 500;
    public static final int OoooOoO = 500;
    public static final float o000oOoO = 0.2f;
    public final View OooOo0;
    public Runnable OooOo0O;
    public int OooOoO;
    public int OooOoO0;
    public boolean OooOooO;
    public boolean OooOooo;
    public boolean Oooo0;
    public boolean Oooo000;
    public boolean Oooo00O;
    public boolean Oooo00o;
    public final OooO00o OooOOoo = new OooO00o();
    public final Interpolator OooOo00 = new AccelerateInterpolator();
    public float[] OooOo0o = {0.0f, 0.0f};
    public float[] OooOo = {Float.MAX_VALUE, Float.MAX_VALUE};
    public float[] OooOoOO = {0.0f, 0.0f};
    public float[] OooOoo0 = {0.0f, 0.0f};
    public float[] OooOoo = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: com.ninja.engine.o0O00o$OooO00o */
    public static class OooO00o {
        public int OooO00o;
        public int OooO0O0;
        public float OooO0OO;
        public float OooO0Oo;
        public float OooOO0;
        public int OooOO0O;
        public long OooO0o0 = Long.MIN_VALUE;
        public long OooO = -1;
        public long OooO0o = 0;
        public int OooO0oO = 0;
        public int OooO0oo = 0;

        public void OooO() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.OooOO0O = AbstractViewOnTouchListenerC2616o0O00o.OooO0o((int) (jCurrentAnimationTimeMillis - this.OooO0o0), 0, this.OooO0O0);
            this.OooOO0 = OooO0o0(jCurrentAnimationTimeMillis);
            this.OooO = jCurrentAnimationTimeMillis;
        }

        public void OooO00o() {
            if (this.OooO0o == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fOooO0oO = OooO0oO(OooO0o0(jCurrentAnimationTimeMillis));
            long j = jCurrentAnimationTimeMillis - this.OooO0o;
            this.OooO0o = jCurrentAnimationTimeMillis;
            float f = j * fOooO0oO;
            this.OooO0oO = (int) (this.OooO0OO * f);
            this.OooO0oo = (int) (f * this.OooO0Oo);
        }

        public int OooO0O0() {
            return this.OooO0oO;
        }

        public int OooO0OO() {
            return this.OooO0oo;
        }

        public int OooO0Oo() {
            float f = this.OooO0OO;
            return (int) (f / Math.abs(f));
        }

        public int OooO0o() {
            float f = this.OooO0Oo;
            return (int) (f / Math.abs(f));
        }

        public final float OooO0o0(long j) {
            long j2 = this.OooO0o0;
            if (j < j2) {
                return 0.0f;
            }
            long j3 = this.OooO;
            if (j3 < 0 || j < j3) {
                return AbstractViewOnTouchListenerC2616o0O00o.OooO0o0((j - j2) / this.OooO00o, 0.0f, 1.0f) * 0.5f;
            }
            float f = this.OooOO0;
            return (1.0f - f) + (f * AbstractViewOnTouchListenerC2616o0O00o.OooO0o0((j - j3) / this.OooOO0O, 0.0f, 1.0f));
        }

        public final float OooO0oO(float f) {
            return ((-4.0f) * f * f) + (f * 4.0f);
        }

        public boolean OooO0oo() {
            return this.OooO > 0 && AnimationUtils.currentAnimationTimeMillis() > this.OooO + ((long) this.OooOO0O);
        }

        public void OooOO0(int i) {
            this.OooO0O0 = i;
        }

        public void OooOO0O(int i) {
            this.OooO00o = i;
        }

        public void OooOO0o(float f, float f2) {
            this.OooO0OO = f;
            this.OooO0Oo = f2;
        }

        public void OooOOO0() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.OooO0o0 = jCurrentAnimationTimeMillis;
            this.OooO = -1L;
            this.OooO0o = jCurrentAnimationTimeMillis;
            this.OooOO0 = 0.5f;
            this.OooO0oO = 0;
            this.OooO0oo = 0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O00o$OooO0O0 */
    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractViewOnTouchListenerC2616o0O00o abstractViewOnTouchListenerC2616o0O00o = AbstractViewOnTouchListenerC2616o0O00o.this;
            if (abstractViewOnTouchListenerC2616o0O00o.Oooo00O) {
                if (abstractViewOnTouchListenerC2616o0O00o.OooOooo) {
                    abstractViewOnTouchListenerC2616o0O00o.OooOooo = false;
                    abstractViewOnTouchListenerC2616o0O00o.OooOOoo.OooOOO0();
                }
                OooO00o oooO00o = AbstractViewOnTouchListenerC2616o0O00o.this.OooOOoo;
                if (oooO00o.OooO0oo() || !AbstractViewOnTouchListenerC2616o0O00o.this.OooOo()) {
                    AbstractViewOnTouchListenerC2616o0O00o.this.Oooo00O = false;
                    return;
                }
                AbstractViewOnTouchListenerC2616o0O00o abstractViewOnTouchListenerC2616o0O00o2 = AbstractViewOnTouchListenerC2616o0O00o.this;
                if (abstractViewOnTouchListenerC2616o0O00o2.Oooo000) {
                    abstractViewOnTouchListenerC2616o0O00o2.Oooo000 = false;
                    abstractViewOnTouchListenerC2616o0O00o2.OooO0OO();
                }
                oooO00o.OooO00o();
                AbstractViewOnTouchListenerC2616o0O00o.this.OooOO0o(oooO00o.OooO0O0(), oooO00o.OooO0OO());
                C1864jG.o000O00O(AbstractViewOnTouchListenerC2616o0O00o.this.OooOo0, this);
            }
        }
    }

    public AbstractViewOnTouchListenerC2616o0O00o(@InterfaceC1485da View view) {
        this.OooOo0 = view;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = (int) ((1575.0f * f) + 0.5f);
        OooOOo(f2, f2);
        float f3 = (int) ((f * 315.0f) + 0.5f);
        OooOOoo(f3, f3);
        OooOOO(1);
        OooOOo0(Float.MAX_VALUE, Float.MAX_VALUE);
        OooOo0O(0.2f, 0.2f);
        OooOo0o(1.0f, 1.0f);
        OooOOO0(OoooOOo);
        OooOo0(500);
        OooOo00(500);
    }

    public static int OooO0o(int i, int i2, int i3) {
        if (i > i3) {
            return i3;
        }
        return i < i2 ? i2 : i;
    }

    public static float OooO0o0(float f, float f2, float f3) {
        if (f > f3) {
            return f3;
        }
        return f < f2 ? f2 : f;
    }

    public boolean OooO() {
        return this.Oooo00o;
    }

    public abstract boolean OooO00o(int i);

    public abstract boolean OooO0O0(int i);

    public void OooO0OO() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.OooOo0.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public final float OooO0Oo(int i, float f, float f2, float f3) {
        float fOooO0oo = OooO0oo(this.OooOo0o[i], f2, this.OooOo[i], f);
        if (fOooO0oo == 0.0f) {
            return 0.0f;
        }
        float f4 = this.OooOoOO[i];
        float f5 = this.OooOoo0[i];
        float f6 = this.OooOoo[i];
        float f7 = f4 * f3;
        return fOooO0oo > 0.0f ? OooO0o0(fOooO0oo * f7, f5, f6) : -OooO0o0((-fOooO0oo) * f7, f5, f6);
    }

    public final float OooO0oO(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i = this.OooOoO0;
        if (i == 0 || i == 1) {
            if (f < f2) {
                if (f >= 0.0f) {
                    return 1.0f - (f / f2);
                }
                if (this.Oooo00O && i == 1) {
                    return 1.0f;
                }
            }
        } else if (i == 2 && f < 0.0f) {
            return f / (-f2);
        }
        return 0.0f;
    }

    public final float OooO0oo(float f, float f2, float f3, float f4) {
        float interpolation;
        float fOooO0o0 = OooO0o0(f * f2, 0.0f, f3);
        float fOooO0oO = OooO0oO(f2 - f4, fOooO0o0) - OooO0oO(f4, fOooO0o0);
        if (fOooO0oO < 0.0f) {
            interpolation = -this.OooOo00.getInterpolation(-fOooO0oO);
        } else {
            if (fOooO0oO <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.OooOo00.getInterpolation(fOooO0oO);
        }
        return OooO0o0(interpolation, -1.0f, 1.0f);
    }

    public boolean OooOO0() {
        return this.Oooo0;
    }

    public final void OooOO0O() {
        if (this.OooOooo) {
            this.Oooo00O = false;
        } else {
            this.OooOOoo.OooO();
        }
    }

    public abstract void OooOO0o(int i, int i2);

    @InterfaceC1485da
    public AbstractViewOnTouchListenerC2616o0O00o OooOOO(int i) {
        this.OooOoO0 = i;
        return this;
    }

    @InterfaceC1485da
    public AbstractViewOnTouchListenerC2616o0O00o OooOOO0(int i) {
        this.OooOoO = i;
        return this;
    }

    public AbstractViewOnTouchListenerC2616o0O00o OooOOOO(boolean z) {
        if (this.Oooo00o && !z) {
            OooOO0O();
        }
        this.Oooo00o = z;
        return this;
    }

    public AbstractViewOnTouchListenerC2616o0O00o OooOOOo(boolean z) {
        this.Oooo0 = z;
        return this;
    }

    @InterfaceC1485da
    public AbstractViewOnTouchListenerC2616o0O00o OooOOo(float f, float f2) {
        float[] fArr = this.OooOoo;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    @InterfaceC1485da
    public AbstractViewOnTouchListenerC2616o0O00o OooOOo0(float f, float f2) {
        float[] fArr = this.OooOo;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    @InterfaceC1485da
    public AbstractViewOnTouchListenerC2616o0O00o OooOOoo(float f, float f2) {
        float[] fArr = this.OooOoo0;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    public boolean OooOo() {
        OooO00o oooO00o = this.OooOOoo;
        int iOooO0o = oooO00o.OooO0o();
        int iOooO0Oo = oooO00o.OooO0Oo();
        return (iOooO0o != 0 && OooO0O0(iOooO0o)) || (iOooO0Oo != 0 && OooO00o(iOooO0Oo));
    }

    @InterfaceC1485da
    public AbstractViewOnTouchListenerC2616o0O00o OooOo0(int i) {
        this.OooOOoo.OooOO0O(i);
        return this;
    }

    @InterfaceC1485da
    public AbstractViewOnTouchListenerC2616o0O00o OooOo00(int i) {
        this.OooOOoo.OooOO0(i);
        return this;
    }

    @InterfaceC1485da
    public AbstractViewOnTouchListenerC2616o0O00o OooOo0O(float f, float f2) {
        float[] fArr = this.OooOo0o;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    @InterfaceC1485da
    public AbstractViewOnTouchListenerC2616o0O00o OooOo0o(float f, float f2) {
        float[] fArr = this.OooOoOO;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    public final void OooOoO0() {
        int i;
        if (this.OooOo0O == null) {
            this.OooOo0O = new OooO0O0();
        }
        this.Oooo00O = true;
        this.OooOooo = true;
        if (this.OooOooO || (i = this.OooOoO) <= 0) {
            this.OooOo0O.run();
        } else {
            C1864jG.o000O0(this.OooOo0, this.OooOo0O, i);
        }
        this.OooOooO = true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.Oooo00o) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                OooOO0O();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    OooOO0O();
                }
            }
            return this.Oooo0 && this.Oooo00O;
        }
        this.Oooo000 = true;
        this.OooOooO = false;
        this.OooOOoo.OooOO0o(OooO0Oo(0, motionEvent.getX(), view.getWidth(), this.OooOo0.getWidth()), OooO0Oo(1, motionEvent.getY(), view.getHeight(), this.OooOo0.getHeight()));
        if (!this.Oooo00O && OooOo()) {
            OooOoO0();
        }
        if (this.Oooo0) {
            return false;
        }
    }
}
