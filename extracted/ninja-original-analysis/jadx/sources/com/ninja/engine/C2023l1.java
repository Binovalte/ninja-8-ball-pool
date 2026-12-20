package com.ninja.engine;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: renamed from: com.ninja.engine.l1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2023l1 extends AbstractC0743Ld {
    public static PointF OooO0O0(float f, float f2, float f3, float f4) {
        return f2 > f4 ? new PointF(f3, f2) : new PointF(f, f4);
    }

    @Override // com.ninja.engine.AbstractC0743Ld
    @InterfaceC1485da
    public Path OooO00o(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(f, f2);
        PointF pointFOooO0O0 = OooO0O0(f, f2, f3, f4);
        path.quadTo(pointFOooO0O0.x, pointFOooO0O0.y, f3, f4);
        return path;
    }
}
