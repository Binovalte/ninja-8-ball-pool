package com.ninja.engine;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public final class Z4 extends AbstractC5265u5<C3917oOoo0O00> {
    public static final float OooOo0O = 0.8f;
    public static final float OooOo0o = 0.3f;

    @InterfaceC2615o0O00Ooo
    public static final int OooOo = C1293ak.OooO0OO.o0oo00O0;

    @InterfaceC2615o0O00Ooo
    public static final int OooOoO0 = C1293ak.OooO0OO.o0oo00Oo;

    @InterfaceC2615o0O00Ooo
    public static final int OooOoO = C1293ak.OooO0OO.o0oo0O0;

    @InterfaceC2615o0O00Ooo
    public static final int OooOoOO = C1293ak.OooO0OO.o0oo0;

    public Z4() {
        super(OooOo00(), OooOo0());
    }

    private static LH OooOo0() {
        C5043qo c5043qo = new C5043qo();
        c5043qo.OooOOOO(false);
        c5043qo.OooOO0o(0.8f);
        return c5043qo;
    }

    public static C3917oOoo0O00 OooOo00() {
        C3917oOoo0O00 c3917oOoo0O00 = new C3917oOoo0O00();
        c3917oOoo0O00.OooO0o0(0.3f);
        return c3917oOoo0O00;
    }

    @Override // com.ninja.engine.AbstractC5265u5
    @InterfaceC2615o0O00Ooo
    public int OooO(boolean z) {
        return z ? OooOo : OooOoO0;
    }

    @Override // com.ninja.engine.AbstractC5265u5
    public /* bridge */ /* synthetic */ void OooO0OO(@InterfaceC1485da LH lh) {
        super.OooO0OO(lh);
    }

    @Override // com.ninja.engine.AbstractC5265u5
    public /* bridge */ /* synthetic */ void OooO0o0() {
        super.OooO0o0();
    }

    @Override // com.ninja.engine.AbstractC5265u5
    @InterfaceC1485da
    public TimeInterpolator OooO0oO(boolean z) {
        return C2399o00O0oOo.OooO00o;
    }

    @Override // com.ninja.engine.AbstractC5265u5
    @InterfaceC2615o0O00Ooo
    public int OooOO0(boolean z) {
        return z ? OooOoO : OooOoOO;
    }

    @Override // com.ninja.engine.AbstractC5265u5
    @InterfaceC1485da
    public /* bridge */ /* synthetic */ LH OooOOO() {
        return super.OooOOO();
    }

    @Override // com.ninja.engine.AbstractC5265u5
    @InterfaceC0711Ka
    public /* bridge */ /* synthetic */ LH OooOOOO() {
        return super.OooOOOO();
    }

    @Override // com.ninja.engine.AbstractC5265u5
    public /* bridge */ /* synthetic */ boolean OooOOo0(@InterfaceC1485da LH lh) {
        return super.OooOOo0(lh);
    }

    @Override // com.ninja.engine.AbstractC5265u5
    public /* bridge */ /* synthetic */ void OooOOoo(@InterfaceC0711Ka LH lh) {
        super.OooOOoo(lh);
    }

    @Override // com.ninja.engine.AbstractC5265u5, android.transition.Visibility
    public /* bridge */ /* synthetic */ Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return super.onAppear(viewGroup, view, transitionValues, transitionValues2);
    }

    @Override // com.ninja.engine.AbstractC5265u5, android.transition.Visibility
    public /* bridge */ /* synthetic */ Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return super.onDisappear(viewGroup, view, transitionValues, transitionValues2);
    }
}
