package com.ninja.engine;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class XG<R> implements InterfaceC1733hB<R> {
    public final OooO00o OooO00o;

    public interface OooO00o {
        void OooO00o(View view);
    }

    public XG(OooO00o oooO00o) {
        this.OooO00o = oooO00o;
    }

    @Override // com.ninja.engine.InterfaceC1733hB
    public boolean OooO00o(R r, InterfaceC1733hB.OooO00o oooO00o) {
        if (oooO00o.OooO00o() == null) {
            return false;
        }
        this.OooO00o.OooO00o(oooO00o.OooO00o());
        return false;
    }
}
