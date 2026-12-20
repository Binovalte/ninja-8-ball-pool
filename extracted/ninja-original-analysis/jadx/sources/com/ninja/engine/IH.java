package com.ninja.engine;

import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes.dex */
public abstract class IH extends RuntimeException {

    @InterfaceC1993ka
    public final Fragment OooOOoo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IH(@InterfaceC1993ka Fragment fragment, @InterfaceC0687Ja String str) {
        super(str);
        C4897ooooo0.OooOOOo(fragment, "fragment");
        this.OooOOoo = fragment;
    }

    @InterfaceC1993ka
    public final Fragment OooO00o() {
        return this.OooOOoo;
    }

    public /* synthetic */ IH(Fragment fragment, String str, int i, C3469oOO000oo c3469oOO000oo) {
        this(fragment, (i & 2) != 0 ? null : str);
    }
}
