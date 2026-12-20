package com.ninja.engine;

import android.animation.Animator;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public final class X4 extends AbstractC5265u5<C5043qo> {
    public static final float OooOo0o = 0.85f;
    public final boolean OooOo0O;

    public X4(boolean z) {
        super(OooOo00(z), OooOo0());
        this.OooOo0O = z;
    }

    public static LH OooOo0() {
        return new C3917oOoo0O00();
    }

    public static C5043qo OooOo00(boolean z) {
        C5043qo c5043qo = new C5043qo(z);
        c5043qo.OooOOO0(0.85f);
        c5043qo.OooOO0o(0.85f);
        return c5043qo;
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

    public boolean OooOo0O() {
        return this.OooOo0O;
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
