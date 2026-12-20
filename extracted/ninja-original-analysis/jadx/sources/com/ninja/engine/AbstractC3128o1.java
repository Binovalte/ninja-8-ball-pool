package com.ninja.engine;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.o1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public abstract class AbstractC3128o1<V extends View> {
    public static final int OooO = 150;
    public static final String OooO0oO = "MaterialBackHelper";
    public static final int OooO0oo = 300;
    public static final int OooOO0 = 100;

    @InterfaceC1485da
    public final TimeInterpolator OooO00o;

    @InterfaceC1485da
    public final V OooO0O0;
    public final int OooO0OO;
    public final int OooO0Oo;

    @InterfaceC0711Ka
    public C2667o0O0oOO0 OooO0o;
    public final int OooO0o0;

    public AbstractC3128o1(@InterfaceC1485da V v) {
        this.OooO0O0 = v;
        Context context = v.getContext();
        this.OooO00o = C5333v7.OooO0oO(context, C1293ak.OooO0OO.o0oo0OO, C0569Fd.OooO0O0(0.0f, 0.0f, 0.0f, 1.0f));
        this.OooO0OO = C5333v7.OooO0o(context, C1293ak.OooO0OO.o0oo0000, 300);
        this.OooO0Oo = C5333v7.OooO0o(context, C1293ak.OooO0OO.o0oo00Oo, 150);
        this.OooO0o0 = C5333v7.OooO0o(context, C1293ak.OooO0OO.o0oo00OO, 100);
    }

    public float OooO00o(float f) {
        return this.OooO00o.getInterpolation(f);
    }

    @InterfaceC0711Ka
    public C2667o0O0oOO0 OooO0O0() {
        C2667o0O0oOO0 c2667o0O0oOO0 = this.OooO0o;
        this.OooO0o = null;
        return c2667o0O0oOO0;
    }

    @InterfaceC0711Ka
    public C2667o0O0oOO0 OooO0OO() {
        C2667o0O0oOO0 c2667o0O0oOO0 = this.OooO0o;
        this.OooO0o = null;
        return c2667o0O0oOO0;
    }

    public void OooO0Oo(@InterfaceC1485da C2667o0O0oOO0 c2667o0O0oOO0) {
        this.OooO0o = c2667o0O0oOO0;
    }

    @InterfaceC0711Ka
    public C2667o0O0oOO0 OooO0o0(@InterfaceC1485da C2667o0O0oOO0 c2667o0O0oOO0) {
        C2667o0O0oOO0 c2667o0O0oOO1 = this.OooO0o;
        this.OooO0o = c2667o0O0oOO0;
        return c2667o0O0oOO1;
    }
}
