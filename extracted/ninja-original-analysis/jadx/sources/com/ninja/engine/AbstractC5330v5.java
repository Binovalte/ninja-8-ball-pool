package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ninja.engine.MH;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.v5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5330v5<P extends MH> extends KH {
    public final List<MH> o000000 = new ArrayList();

    @InterfaceC0711Ka
    public MH o000OOo;
    public final P o0O0O00;

    public AbstractC5330v5(P p, @InterfaceC0711Ka MH mh) {
        this.o0O0O00 = p;
        this.o000OOo = mh;
    }

    public static void o0000OoO(List<Animator> list, @InterfaceC0711Ka MH mh, ViewGroup viewGroup, View view, boolean z) {
        if (mh == null) {
            return;
        }
        Animator animatorOooO00o = z ? mh.OooO00o(viewGroup, view) : mh.OooO0O0(viewGroup, view);
        if (animatorOooO00o != null) {
            list.add(animatorOooO00o);
        }
    }

    public void o000(@InterfaceC0711Ka MH mh) {
        this.o000OOo = mh;
    }

    @Override // com.ninja.engine.KH
    public Animator o0000OO0(ViewGroup viewGroup, View view, DB db, DB db2) {
        return o0000o0O(viewGroup, view, true);
    }

    @Override // com.ninja.engine.KH
    public Animator o0000OOO(ViewGroup viewGroup, View view, DB db, DB db2) {
        return o0000o0O(viewGroup, view, false);
    }

    public void o0000Oo(@InterfaceC1485da MH mh) {
        this.o000000.add(mh);
    }

    @InterfaceC2615o0O00Ooo
    public int o0000o(boolean z) {
        return 0;
    }

    public void o0000o0() {
        this.o000000.clear();
    }

    public final Animator o0000o0O(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view, boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        o0000OoO(arrayList, this.o0O0O00, viewGroup, view, z);
        o0000OoO(arrayList, this.o000OOo, viewGroup, view, z);
        Iterator<MH> it = this.o000000.iterator();
        while (it.hasNext()) {
            o0000OoO(arrayList, it.next(), viewGroup, view, z);
        }
        o0000oo0(viewGroup.getContext(), z);
        C2406o00OO00O.OooO00o(animatorSet, arrayList);
        return animatorSet;
    }

    @InterfaceC1485da
    public TimeInterpolator o0000o0o(boolean z) {
        return C2399o00O0oOo.OooO0O0;
    }

    @InterfaceC2615o0O00Ooo
    public int o0000oO0(boolean z) {
        return 0;
    }

    @InterfaceC1485da
    public P o0000oOO() {
        return this.o0O0O00;
    }

    @InterfaceC0711Ka
    public MH o0000oOo() {
        return this.o000OOo;
    }

    public final void o0000oo0(@InterfaceC1485da Context context, boolean z) {
        BB.OooOOoo(this, context, o0000o(z));
        BB.OooOo00(this, context, o0000oO0(z), o0000o0o(z));
    }

    public boolean o0000ooO(@InterfaceC1485da MH mh) {
        return this.o000000.remove(mh);
    }

    @Override // com.ninja.engine.VA
    public boolean o0OoOo0() {
        return true;
    }
}
