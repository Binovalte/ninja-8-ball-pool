package com.ninja.engine;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

/* JADX INFO: renamed from: com.ninja.engine.mK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2115mK extends IH {

    @InterfaceC1993ka
    public final ViewGroup OooOo00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2115mK(@InterfaceC1993ka Fragment fragment, @InterfaceC1993ka ViewGroup viewGroup) {
        super(fragment, "Attempting to add fragment " + fragment + " to container " + viewGroup + " which is not a FragmentContainerView");
        C4897ooooo0.OooOOOo(fragment, "fragment");
        C4897ooooo0.OooOOOo(viewGroup, "container");
        this.OooOo00 = viewGroup;
    }

    @InterfaceC1993ka
    public final ViewGroup OooO0O0() {
        return this.OooOo00;
    }
}
