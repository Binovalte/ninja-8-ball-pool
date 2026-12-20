package com.ninja.engine;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;

/* JADX INFO: renamed from: com.ninja.engine.hH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1739hH<R> implements InterfaceC1733hB<R> {
    public final OooO00o OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.hH$OooO00o */
    public interface OooO00o {
        Animation OooO00o(Context context);
    }

    public C1739hH(OooO00o oooO00o) {
        this.OooO00o = oooO00o;
    }

    @Override // com.ninja.engine.InterfaceC1733hB
    public boolean OooO00o(R r, InterfaceC1733hB.OooO00o oooO00o) {
        View viewOooO00o = oooO00o.OooO00o();
        if (viewOooO00o == null) {
            return false;
        }
        viewOooO00o.clearAnimation();
        viewOooO00o.startAnimation(this.OooO00o.OooO00o(viewOooO00o.getContext()));
        return false;
    }
}
