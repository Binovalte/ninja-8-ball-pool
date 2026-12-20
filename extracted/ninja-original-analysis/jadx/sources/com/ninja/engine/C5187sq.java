package com.ninja.engine;

import androidx.fragment.app.Fragment;

/* JADX INFO: renamed from: com.ninja.engine.sq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5187sq extends Ox {
    public final int OooOo0;

    @InterfaceC1993ka
    public final Fragment OooOo00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5187sq(@InterfaceC1993ka Fragment fragment, @InterfaceC1993ka Fragment fragment2, int i) {
        super(fragment, "Attempting to set target fragment " + fragment2 + " with request code " + i + " for fragment " + fragment);
        C4897ooooo0.OooOOOo(fragment, "fragment");
        C4897ooooo0.OooOOOo(fragment2, "targetFragment");
        this.OooOo00 = fragment2;
        this.OooOo0 = i;
    }

    public final int OooO0O0() {
        return this.OooOo0;
    }

    @InterfaceC1993ka
    public final Fragment OooO0OO() {
        return this.OooOo00;
    }
}
