package com.ninja.engine;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.ninja.engine.oo0O0oO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4225oo0O0oO0 extends RecyclerView.AbstractC0333Oooo00o {
    public C4225oo0O0oO0(@InterfaceC1485da FrameLayout frameLayout) {
        super(frameLayout);
    }

    @InterfaceC1485da
    public static C4225oo0O0oO0 OoooO0(@InterfaceC1485da ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setId(View.generateViewId());
        frameLayout.setSaveEnabled(false);
        return new C4225oo0O0oO0(frameLayout);
    }

    @InterfaceC1485da
    public FrameLayout OoooO0O() {
        return (FrameLayout) this.OooO00o;
    }
}
