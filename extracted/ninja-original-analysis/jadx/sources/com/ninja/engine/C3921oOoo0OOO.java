package com.ninja.engine;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.C0339OooO0o0;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: renamed from: com.ninja.engine.oOoo0OOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3921oOoo0OOO {
    public final ViewPager2 OooO00o;
    public final C0339OooO0o0 OooO0O0;
    public final RecyclerView OooO0OO;
    public VelocityTracker OooO0Oo;
    public float OooO0o;
    public int OooO0o0;
    public int OooO0oO;
    public long OooO0oo;

    public C3921oOoo0OOO(ViewPager2 viewPager2, C0339OooO0o0 c0339OooO0o0, RecyclerView recyclerView) {
        this.OooO00o = viewPager2;
        this.OooO0O0 = c0339OooO0o0;
        this.OooO0OO = recyclerView;
    }

    public final void OooO00o(long j, int i, float f, float f2) {
        MotionEvent motionEventObtain = MotionEvent.obtain(this.OooO0oo, j, i, f, f2, 0);
        this.OooO0Oo.addMovement(motionEventObtain);
        motionEventObtain.recycle();
    }

    @XD
    public boolean OooO0O0() {
        if (this.OooO0O0.OooO()) {
            return false;
        }
        this.OooO0oO = 0;
        this.OooO0o = 0;
        this.OooO0oo = SystemClock.uptimeMillis();
        OooO0OO();
        this.OooO0O0.OooOOO0();
        if (!this.OooO0O0.OooOO0O()) {
            this.OooO0OO.o000o0Oo();
        }
        OooO00o(this.OooO0oo, 0, 0.0f, 0.0f);
        return true;
    }

    public final void OooO0OO() {
        VelocityTracker velocityTracker = this.OooO0Oo;
        if (velocityTracker != null) {
            velocityTracker.clear();
        } else {
            this.OooO0Oo = VelocityTracker.obtain();
            this.OooO0o0 = ViewConfiguration.get(this.OooO00o.getContext()).getScaledMaximumFlingVelocity();
        }
    }

    @XD
    public boolean OooO0Oo() {
        if (!this.OooO0O0.OooOO0()) {
            return false;
        }
        this.OooO0O0.OooOOOO();
        VelocityTracker velocityTracker = this.OooO0Oo;
        velocityTracker.computeCurrentVelocity(1000, this.OooO0o0);
        if (this.OooO0OO.oo000o((int) velocityTracker.getXVelocity(), (int) velocityTracker.getYVelocity())) {
            return true;
        }
        this.OooO00o.OooOo0O();
        return true;
    }

    public boolean OooO0o() {
        return this.OooO0O0.OooOO0();
    }

    @XD
    public boolean OooO0o0(float f) {
        if (!this.OooO0O0.OooOO0()) {
            return false;
        }
        float f2 = this.OooO0o - f;
        this.OooO0o = f2;
        int iRound = Math.round(f2 - this.OooO0oO);
        this.OooO0oO += iRound;
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean z = this.OooO00o.getOrientation() == 0;
        int i = z ? iRound : 0;
        int i2 = z ? 0 : iRound;
        float f3 = z ? this.OooO0o : 0.0f;
        float f4 = z ? 0.0f : this.OooO0o;
        this.OooO0OO.scrollBy(i, i2);
        OooO00o(jUptimeMillis, 2, f3, f4);
        return true;
    }
}
