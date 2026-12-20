package com.ninja.engine;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

/* JADX INFO: renamed from: com.ninja.engine.oo0O0Ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4215oo0O0Ooo extends IH {

    @InterfaceC0687Ja
    public final ViewGroup OooOo00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4215oo0O0Ooo(@InterfaceC1993ka Fragment fragment, @InterfaceC0687Ja ViewGroup viewGroup) {
        super(fragment, "Attempting to use <fragment> tag to add fragment " + fragment + " to container " + viewGroup);
        C4897ooooo0.OooOOOo(fragment, "fragment");
        this.OooOo00 = viewGroup;
    }

    @InterfaceC0687Ja
    public final ViewGroup OooO0O0() {
        return this.OooOo00;
    }
}
