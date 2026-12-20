package com.ninja.engine;

import android.graphics.RectF;

/* JADX INFO: renamed from: com.ninja.engine.a1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1253a1 {
    @InterfaceC1485da
    RectF getMaskRectF();

    @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
    @Deprecated
    float getMaskXPercentage();

    void setMaskRectF(@InterfaceC1485da RectF rectF);

    @Deprecated
    void setMaskXPercentage(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f);

    void setOnMaskChangedListener(@InterfaceC0711Ka InterfaceC0993Rb interfaceC0993Rb);
}
