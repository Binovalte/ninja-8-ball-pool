package com.ninja.engine;

import android.animation.TimeInterpolator;

/* JADX INFO: renamed from: com.ninja.engine.kn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C2008kn implements TimeInterpolator {
    public final TimeInterpolator OooO00o;

    public C2008kn(@InterfaceC1485da TimeInterpolator timeInterpolator) {
        this.OooO00o = timeInterpolator;
    }

    @InterfaceC1485da
    public static TimeInterpolator OooO00o(boolean z, @InterfaceC1485da TimeInterpolator timeInterpolator) {
        return z ? timeInterpolator : new C2008kn(timeInterpolator);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return 1.0f - this.OooO00o.getInterpolation(f);
    }
}
