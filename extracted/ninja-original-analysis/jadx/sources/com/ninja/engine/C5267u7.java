package com.ninja.engine;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: renamed from: com.ninja.engine.u7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5267u7 {
    public long OooO00o;
    public long OooO0O0;

    @InterfaceC0711Ka
    public TimeInterpolator OooO0OO;
    public int OooO0Oo;
    public int OooO0o0;

    public C5267u7(long j, long j2) {
        this.OooO0OO = null;
        this.OooO0Oo = 0;
        this.OooO0o0 = 1;
        this.OooO00o = j;
        this.OooO0O0 = j2;
    }

    @InterfaceC1485da
    public static C5267u7 OooO0O0(@InterfaceC1485da ValueAnimator valueAnimator) {
        C5267u7 c5267u7 = new C5267u7(valueAnimator.getStartDelay(), valueAnimator.getDuration(), OooO0o(valueAnimator));
        c5267u7.OooO0Oo = valueAnimator.getRepeatCount();
        c5267u7.OooO0o0 = valueAnimator.getRepeatMode();
        return c5267u7;
    }

    public static TimeInterpolator OooO0o(@InterfaceC1485da ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
            return C2399o00O0oOo.OooO0O0;
        }
        if (interpolator instanceof AccelerateInterpolator) {
            return C2399o00O0oOo.OooO0OO;
        }
        return interpolator instanceof DecelerateInterpolator ? C2399o00O0oOo.OooO0Oo : interpolator;
    }

    public void OooO00o(@InterfaceC1485da Animator animator) {
        animator.setStartDelay(OooO0OO());
        animator.setDuration(OooO0Oo());
        animator.setInterpolator(OooO0o0());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(OooO0oO());
            valueAnimator.setRepeatMode(OooO0oo());
        }
    }

    public long OooO0OO() {
        return this.OooO00o;
    }

    public long OooO0Oo() {
        return this.OooO0O0;
    }

    @InterfaceC0711Ka
    public TimeInterpolator OooO0o0() {
        TimeInterpolator timeInterpolator = this.OooO0OO;
        return timeInterpolator != null ? timeInterpolator : C2399o00O0oOo.OooO0O0;
    }

    public int OooO0oO() {
        return this.OooO0Oo;
    }

    public int OooO0oo() {
        return this.OooO0o0;
    }

    public boolean equals(@InterfaceC0711Ka Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5267u7)) {
            return false;
        }
        C5267u7 c5267u7 = (C5267u7) obj;
        if (OooO0OO() == c5267u7.OooO0OO() && OooO0Oo() == c5267u7.OooO0Oo() && OooO0oO() == c5267u7.OooO0oO() && OooO0oo() == c5267u7.OooO0oo()) {
            return OooO0o0().getClass().equals(c5267u7.OooO0o0().getClass());
        }
        return false;
    }

    public int hashCode() {
        return (((((((((int) (OooO0OO() ^ (OooO0OO() >>> 32))) * 31) + ((int) (OooO0Oo() ^ (OooO0Oo() >>> 32)))) * 31) + OooO0o0().getClass().hashCode()) * 31) + OooO0oO()) * 31) + OooO0oo();
    }

    @InterfaceC1485da
    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + OooO0OO() + " duration: " + OooO0Oo() + " interpolator: " + OooO0o0().getClass() + " repeatCount: " + OooO0oO() + " repeatMode: " + OooO0oo() + "}\n";
    }

    public C5267u7(long j, long j2, @InterfaceC1485da TimeInterpolator timeInterpolator) {
        this.OooO0Oo = 0;
        this.OooO0o0 = 1;
        this.OooO00o = j;
        this.OooO0O0 = j2;
        this.OooO0OO = timeInterpolator;
    }
}
