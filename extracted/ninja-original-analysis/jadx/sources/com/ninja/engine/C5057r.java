package com.ninja.engine;

import android.graphics.PointF;
import android.view.animation.Interpolator;

/* JADX INFO: renamed from: com.ninja.engine.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5057r extends AbstractC5138s<PointF> {
    public final PointF OooO0oO;

    public C5057r(PointF pointF, PointF pointF2) {
        super(pointF, pointF2);
        this.OooO0oO = new PointF();
    }

    @Override // com.ninja.engine.AbstractC5138s, com.ninja.engine.F
    public /* bridge */ /* synthetic */ Object OooO00o(C2084m c2084m) {
        return super.OooO00o(c2084m);
    }

    @Override // com.ninja.engine.AbstractC5138s
    /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
    public PointF OooO0o0(PointF pointF, PointF pointF2, float f) {
        this.OooO0oO.set(A6.OooOO0O(pointF.x, pointF2.x, f), A6.OooOO0O(pointF.y, pointF2.y, f));
        return this.OooO0oO;
    }

    public C5057r(PointF pointF, PointF pointF2, Interpolator interpolator) {
        super(pointF, pointF2, interpolator);
        this.OooO0oO = new PointF();
    }
}
