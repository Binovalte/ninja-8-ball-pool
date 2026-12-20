package com.ninja.engine;

import android.graphics.PointF;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public class O0<T> {
    public static final int OooOOo = 784923401;
    public static final float OooOOo0 = -3987645.8f;
    public float OooO;

    @InterfaceC0711Ka
    public final C1517e OooO00o;

    @InterfaceC0711Ka
    public final T OooO0O0;

    @InterfaceC0711Ka
    public T OooO0OO;

    @InterfaceC0711Ka
    public final Interpolator OooO0Oo;

    @InterfaceC0711Ka
    public final Interpolator OooO0o;

    @InterfaceC0711Ka
    public final Interpolator OooO0o0;
    public final float OooO0oO;

    @InterfaceC0711Ka
    public Float OooO0oo;
    public float OooOO0;
    public int OooOO0O;
    public int OooOO0o;
    public float OooOOO;
    public float OooOOO0;
    public PointF OooOOOO;
    public PointF OooOOOo;

    public O0(C1517e c1517e, @InterfaceC0711Ka T t, @InterfaceC0711Ka T t2, @InterfaceC0711Ka Interpolator interpolator, float f, @InterfaceC0711Ka Float f2) {
        this.OooO = -3987645.8f;
        this.OooOO0 = -3987645.8f;
        this.OooOO0O = OooOOo;
        this.OooOO0o = OooOOo;
        this.OooOOO0 = Float.MIN_VALUE;
        this.OooOOO = Float.MIN_VALUE;
        this.OooOOOO = null;
        this.OooOOOo = null;
        this.OooO00o = c1517e;
        this.OooO0O0 = t;
        this.OooO0OO = t2;
        this.OooO0Oo = interpolator;
        this.OooO0o0 = null;
        this.OooO0o = null;
        this.OooO0oO = f;
        this.OooO0oo = f2;
    }

    public boolean OooO00o(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        return f >= OooO0o0() && f < OooO0O0();
    }

    public float OooO0O0() {
        if (this.OooO00o == null) {
            return 1.0f;
        }
        if (this.OooOOO == Float.MIN_VALUE) {
            if (this.OooO0oo == null) {
                this.OooOOO = 1.0f;
            } else {
                this.OooOOO = OooO0o0() + ((this.OooO0oo.floatValue() - this.OooO0oO) / this.OooO00o.OooO0o0());
            }
        }
        return this.OooOOO;
    }

    public float OooO0OO() {
        if (this.OooOO0 == -3987645.8f) {
            this.OooOO0 = ((Float) this.OooO0OO).floatValue();
        }
        return this.OooOO0;
    }

    public int OooO0Oo() {
        if (this.OooOO0o == 784923401) {
            this.OooOO0o = ((Integer) this.OooO0OO).intValue();
        }
        return this.OooOO0o;
    }

    public float OooO0o() {
        if (this.OooO == -3987645.8f) {
            this.OooO = ((Float) this.OooO0O0).floatValue();
        }
        return this.OooO;
    }

    public float OooO0o0() {
        C1517e c1517e = this.OooO00o;
        if (c1517e == null) {
            return 0.0f;
        }
        if (this.OooOOO0 == Float.MIN_VALUE) {
            this.OooOOO0 = (this.OooO0oO - c1517e.OooOOOo()) / this.OooO00o.OooO0o0();
        }
        return this.OooOOO0;
    }

    public int OooO0oO() {
        if (this.OooOO0O == 784923401) {
            this.OooOO0O = ((Integer) this.OooO0O0).intValue();
        }
        return this.OooOO0O;
    }

    public boolean OooO0oo() {
        return this.OooO0Oo == null && this.OooO0o0 == null && this.OooO0o == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.OooO0O0 + ", endValue=" + this.OooO0OO + ", startFrame=" + this.OooO0oO + ", endFrame=" + this.OooO0oo + ", interpolator=" + this.OooO0Oo + '}';
    }

    public O0(C1517e c1517e, @InterfaceC0711Ka T t, @InterfaceC0711Ka T t2, @InterfaceC0711Ka Interpolator interpolator, @InterfaceC0711Ka Interpolator interpolator2, float f, @InterfaceC0711Ka Float f2) {
        this.OooO = -3987645.8f;
        this.OooOO0 = -3987645.8f;
        this.OooOO0O = OooOOo;
        this.OooOO0o = OooOOo;
        this.OooOOO0 = Float.MIN_VALUE;
        this.OooOOO = Float.MIN_VALUE;
        this.OooOOOO = null;
        this.OooOOOo = null;
        this.OooO00o = c1517e;
        this.OooO0O0 = t;
        this.OooO0OO = t2;
        this.OooO0Oo = null;
        this.OooO0o0 = interpolator;
        this.OooO0o = interpolator2;
        this.OooO0oO = f;
        this.OooO0oo = f2;
    }

    public O0(C1517e c1517e, @InterfaceC0711Ka T t, @InterfaceC0711Ka T t2, @InterfaceC0711Ka Interpolator interpolator, @InterfaceC0711Ka Interpolator interpolator2, @InterfaceC0711Ka Interpolator interpolator3, float f, @InterfaceC0711Ka Float f2) {
        this.OooO = -3987645.8f;
        this.OooOO0 = -3987645.8f;
        this.OooOO0O = OooOOo;
        this.OooOO0o = OooOOo;
        this.OooOOO0 = Float.MIN_VALUE;
        this.OooOOO = Float.MIN_VALUE;
        this.OooOOOO = null;
        this.OooOOOo = null;
        this.OooO00o = c1517e;
        this.OooO0O0 = t;
        this.OooO0OO = t2;
        this.OooO0Oo = interpolator;
        this.OooO0o0 = interpolator2;
        this.OooO0o = interpolator3;
        this.OooO0oO = f;
        this.OooO0oo = f2;
    }

    public O0(T t) {
        this.OooO = -3987645.8f;
        this.OooOO0 = -3987645.8f;
        this.OooOO0O = OooOOo;
        this.OooOO0o = OooOOo;
        this.OooOOO0 = Float.MIN_VALUE;
        this.OooOOO = Float.MIN_VALUE;
        this.OooOOOO = null;
        this.OooOOOo = null;
        this.OooO00o = null;
        this.OooO0O0 = t;
        this.OooO0OO = t;
        this.OooO0Oo = null;
        this.OooO0o0 = null;
        this.OooO0o = null;
        this.OooO0oO = Float.MIN_VALUE;
        this.OooO0oo = Float.valueOf(Float.MAX_VALUE);
    }
}
