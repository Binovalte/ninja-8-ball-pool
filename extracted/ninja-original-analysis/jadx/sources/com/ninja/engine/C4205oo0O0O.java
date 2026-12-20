package com.ninja.engine;

import androidx.fragment.app.Fragment;

/* JADX INFO: renamed from: com.ninja.engine.oo0O0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4205oo0O0O extends IH {

    @InterfaceC1993ka
    public final String OooOo00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4205oo0O0O(@InterfaceC1993ka Fragment fragment, @InterfaceC1993ka String str) {
        super(fragment, "Attempting to reuse fragment " + fragment + " with previous ID " + str);
        C4897ooooo0.OooOOOo(fragment, "fragment");
        C4897ooooo0.OooOOOo(str, "previousFragmentId");
        this.OooOo00 = str;
    }

    @InterfaceC1993ka
    public final String OooO0O0() {
        return this.OooOo00;
    }
}
