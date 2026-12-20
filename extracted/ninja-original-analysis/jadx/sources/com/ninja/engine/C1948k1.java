package com.ninja.engine;

import android.graphics.Path;
import android.graphics.PointF;
import android.transition.PathMotion;

/* JADX INFO: renamed from: com.ninja.engine.k1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public final class C1948k1 extends PathMotion {
    public static PointF OooO00o(float f, float f2, float f3, float f4) {
        return f2 > f4 ? new PointF(f3, f2) : new PointF(f, f4);
    }

    @Override // android.transition.PathMotion
    @InterfaceC1485da
    public Path getPath(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(f, f2);
        PointF pointFOooO00o = OooO00o(f, f2, f3, f4);
        path.quadTo(pointFOooO00o.x, pointFOooO00o.y, f3, f4);
        return path;
    }
}
