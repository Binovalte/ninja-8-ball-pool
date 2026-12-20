package com.ninja.engine;

import android.animation.Animator;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: com.ninja.engine.m5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public final class C2090m5 extends AbstractC5265u5<LH> {
    public static final int OooOo = 0;
    public static final int OooOoO = 2;
    public static final int OooOoO0 = 1;

    @InterfaceC2615o0O00Ooo
    public static final int OooOoOO = C1293ak.OooO0OO.o0oOooOo;

    @InterfaceC2615o0O00Ooo
    public static final int OooOoo0 = C1293ak.OooO0OO.o0oo0O0O;
    public final int OooOo0O;
    public final boolean OooOo0o;

    /* JADX INFO: renamed from: com.ninja.engine.m5$OooO00o */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO00o {
    }

    public C2090m5(int i, boolean z) {
        super(OooOo00(i, z), OooOo0());
        this.OooOo0O = i;
        this.OooOo0o = z;
    }

    private static LH OooOo0() {
        return new C3920oOoo0OO0();
    }

    public static LH OooOo00(int i, boolean z) {
        if (i == 0) {
            return new C0671It(z ? 8388613 : C4373oo0oo0oo.OooO0O0);
        }
        if (i == 1) {
            return new C0671It(z ? 80 : 48);
        }
        if (i == 2) {
            return new C5043qo(z);
        }
        throw new IllegalArgumentException("Invalid axis: " + i);
    }

    @Override // com.ninja.engine.AbstractC5265u5
    @InterfaceC2615o0O00Ooo
    public int OooO(boolean z) {
        return OooOoOO;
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
    @InterfaceC2615o0O00Ooo
    public int OooOO0(boolean z) {
        return OooOoo0;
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

    public int OooOo0O() {
        return this.OooOo0O;
    }

    public boolean OooOo0o() {
        return this.OooOo0o;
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
