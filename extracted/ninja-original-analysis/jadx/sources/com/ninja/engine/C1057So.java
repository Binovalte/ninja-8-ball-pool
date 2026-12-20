package com.ninja.engine;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.OverScroller;

/* JADX INFO: renamed from: com.ninja.engine.So, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C1057So {
    public OverScroller OooO00o;

    public C1057So(Context context, Interpolator interpolator) {
        this.OooO00o = interpolator != null ? new OverScroller(context, interpolator) : new OverScroller(context);
    }

    @Deprecated
    public static C1057So OooO0OO(Context context) {
        return OooO0Oo(context, null);
    }

    @Deprecated
    public static C1057So OooO0Oo(Context context, Interpolator interpolator) {
        return new C1057So(context, interpolator);
    }

    @Deprecated
    public int OooO() {
        return this.OooO00o.getCurrY();
    }

    @Deprecated
    public void OooO00o() {
        this.OooO00o.abortAnimation();
    }

    @Deprecated
    public boolean OooO0O0() {
        return this.OooO00o.computeScrollOffset();
    }

    @Deprecated
    public void OooO0o(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.OooO00o.fling(i, i2, i3, i4, i5, i6, i7, i8, i9, i10);
    }

    @Deprecated
    public void OooO0o0(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.OooO00o.fling(i, i2, i3, i4, i5, i6, i7, i8);
    }

    @Deprecated
    public float OooO0oO() {
        return this.OooO00o.getCurrVelocity();
    }

    @Deprecated
    public int OooO0oo() {
        return this.OooO00o.getCurrX();
    }

    @Deprecated
    public int OooOO0() {
        return this.OooO00o.getFinalX();
    }

    @Deprecated
    public int OooOO0O() {
        return this.OooO00o.getFinalY();
    }

    @Deprecated
    public boolean OooOO0o() {
        return this.OooO00o.isFinished();
    }

    @Deprecated
    public void OooOOO(int i, int i2, int i3) {
        this.OooO00o.notifyHorizontalEdgeReached(i, i2, i3);
    }

    @Deprecated
    public boolean OooOOO0() {
        return this.OooO00o.isOverScrolled();
    }

    @Deprecated
    public void OooOOOO(int i, int i2, int i3) {
        this.OooO00o.notifyVerticalEdgeReached(i, i2, i3);
    }

    @Deprecated
    public boolean OooOOOo(int i, int i2, int i3, int i4, int i5, int i6) {
        return this.OooO00o.springBack(i, i2, i3, i4, i5, i6);
    }

    @Deprecated
    public void OooOOo(int i, int i2, int i3, int i4, int i5) {
        this.OooO00o.startScroll(i, i2, i3, i4, i5);
    }

    @Deprecated
    public void OooOOo0(int i, int i2, int i3, int i4) {
        this.OooO00o.startScroll(i, i2, i3, i4);
    }
}
