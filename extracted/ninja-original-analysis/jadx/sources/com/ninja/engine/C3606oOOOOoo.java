package com.ninja.engine;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;

/* JADX INFO: renamed from: com.ninja.engine.oOOOOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3606oOOOOoo implements InterfaceC1733hB<Drawable> {
    public final int OooO00o;
    public final boolean OooO0O0;

    public C3606oOOOOoo(int i, boolean z) {
        this.OooO00o = i;
        this.OooO0O0 = z;
    }

    @Override // com.ninja.engine.InterfaceC1733hB
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public boolean OooO00o(Drawable drawable, InterfaceC1733hB.OooO00o oooO00o) {
        Drawable drawableOooO0Oo = oooO00o.OooO0Oo();
        if (drawableOooO0Oo == null) {
            drawableOooO0Oo = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawableOooO0Oo, drawable});
        transitionDrawable.setCrossFadeEnabled(this.OooO0O0);
        transitionDrawable.startTransition(this.OooO00o);
        oooO00o.OooO0OO(transitionDrawable);
        return true;
    }
}
