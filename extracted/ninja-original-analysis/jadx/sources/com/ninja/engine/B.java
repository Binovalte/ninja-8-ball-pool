package com.ninja.engine;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public class B extends F<PointF> {
    public final PointF OooO0Oo;

    public B() {
        this.OooO0Oo = new PointF();
    }

    @Override // com.ninja.engine.F
    /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
    public final PointF OooO00o(C2084m<PointF> c2084m) {
        this.OooO0Oo.set(A6.OooOO0O(c2084m.OooO0oO().x, c2084m.OooO0O0().x, c2084m.OooO0OO()), A6.OooOO0O(c2084m.OooO0oO().y, c2084m.OooO0O0().y, c2084m.OooO0OO()));
        PointF pointFOooO0o0 = OooO0o0(c2084m);
        this.OooO0Oo.offset(pointFOooO0o0.x, pointFOooO0o0.y);
        return this.OooO0Oo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PointF OooO0o0(C2084m<PointF> c2084m) {
        T t = this.OooO0OO;
        if (t != 0) {
            return (PointF) t;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }

    public B(@InterfaceC1485da PointF pointF) {
        super(pointF);
        this.OooO0Oo = new PointF();
    }
}
