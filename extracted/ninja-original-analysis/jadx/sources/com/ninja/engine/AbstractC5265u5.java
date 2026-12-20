package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.transition.TransitionValues;
import android.transition.Visibility;
import android.view.View;
import android.view.ViewGroup;
import com.ninja.engine.LH;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.u5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public abstract class AbstractC5265u5<P extends LH> extends Visibility {
    public final P OooOOoo;
    public final List<LH> OooOo0 = new ArrayList();

    @InterfaceC0711Ka
    public LH OooOo00;

    public AbstractC5265u5(P p, @InterfaceC0711Ka LH lh) {
        this.OooOOoo = p;
        this.OooOo00 = lh;
    }

    public static void OooO0Oo(List<Animator> list, @InterfaceC0711Ka LH lh, ViewGroup viewGroup, View view, boolean z) {
        if (lh == null) {
            return;
        }
        Animator animatorOooO00o = z ? lh.OooO00o(viewGroup, view) : lh.OooO0O0(viewGroup, view);
        if (animatorOooO00o != null) {
            list.add(animatorOooO00o);
        }
    }

    @InterfaceC2615o0O00Ooo
    public int OooO(boolean z) {
        return 0;
    }

    public void OooO0OO(@InterfaceC1485da LH lh) {
        this.OooOo0.add(lh);
    }

    public final Animator OooO0o(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view, boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        OooO0Oo(arrayList, this.OooOOoo, viewGroup, view, z);
        OooO0Oo(arrayList, this.OooOo00, viewGroup, view, z);
        Iterator<LH> it = this.OooOo0.iterator();
        while (it.hasNext()) {
            OooO0Oo(arrayList, it.next(), viewGroup, view, z);
        }
        OooOOOo(viewGroup.getContext(), z);
        C2406o00OO00O.OooO00o(animatorSet, arrayList);
        return animatorSet;
    }

    public void OooO0o0() {
        this.OooOo0.clear();
    }

    @InterfaceC1485da
    public TimeInterpolator OooO0oO(boolean z) {
        return C2399o00O0oOo.OooO0O0;
    }

    @InterfaceC2615o0O00Ooo
    public int OooOO0(boolean z) {
        return 0;
    }

    @InterfaceC1485da
    public P OooOOO() {
        return this.OooOOoo;
    }

    @InterfaceC0711Ka
    public LH OooOOOO() {
        return this.OooOo00;
    }

    public final void OooOOOo(@InterfaceC1485da Context context, boolean z) {
        AB.OooOOoo(this, context, OooO(z));
        AB.OooOo00(this, context, OooOO0(z), OooO0oO(z));
    }

    public boolean OooOOo0(@InterfaceC1485da LH lh) {
        return this.OooOo0.remove(lh);
    }

    public void OooOOoo(@InterfaceC0711Ka LH lh) {
        this.OooOo00 = lh;
    }

    @Override // android.transition.Visibility
    public Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return OooO0o(viewGroup, view, true);
    }

    @Override // android.transition.Visibility
    public Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return OooO0o(viewGroup, view, false);
    }
}
