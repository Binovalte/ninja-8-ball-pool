package com.ninja.engine;

import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: renamed from: com.ninja.engine.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5138s<T> extends F<T> {
    public final T OooO0Oo;
    public final Interpolator OooO0o;
    public final T OooO0o0;

    public AbstractC5138s(T t, T t2) {
        this(t, t2, new LinearInterpolator());
    }

    @Override // com.ninja.engine.F
    public T OooO00o(C2084m<T> c2084m) {
        return OooO0o0(this.OooO0Oo, this.OooO0o0, this.OooO0o.getInterpolation(c2084m.OooO0o0()));
    }

    public abstract T OooO0o0(T t, T t2, float f);

    public AbstractC5138s(T t, T t2, Interpolator interpolator) {
        this.OooO0Oo = t;
        this.OooO0o0 = t2;
        this.OooO0o = interpolator;
    }
}
