package com.ninja.engine;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.ninja.engine.oo0O0oOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4227oo0O0oOo extends AbstractC3322oO0Oo {
    @Override // com.ninja.engine.AbstractC3322oO0Oo
    @InterfaceC1485da
    public com.google.android.material.carousel.OooO0O0 OooO0oO(@InterfaceC1485da InterfaceC2916o0o0O0OO interfaceC2916o0o0O0OO, @InterfaceC1485da View view) {
        float fOooO0O0;
        int i;
        int i2;
        RecyclerView.C0320OooOOo0 c0320OooOOo0 = (RecyclerView.C0320OooOOo0) view.getLayoutParams();
        if (interfaceC2916o0o0O0OO.OooO0oO()) {
            fOooO0O0 = interfaceC2916o0o0O0OO.OooO00o();
            i = ((ViewGroup.MarginLayoutParams) c0320OooOOo0).leftMargin;
            i2 = ((ViewGroup.MarginLayoutParams) c0320OooOOo0).rightMargin;
        } else {
            fOooO0O0 = interfaceC2916o0o0O0OO.OooO0O0();
            i = ((ViewGroup.MarginLayoutParams) c0320OooOOo0).topMargin;
            i2 = ((ViewGroup.MarginLayoutParams) c0320OooOOo0).bottomMargin;
        }
        float f = i + i2;
        return com.google.android.material.carousel.OooO00o.OooO0o0(view.getContext(), f, fOooO0O0, new C2552o00oo0oO(0, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0, Math.min(fOooO0O0 + f, fOooO0O0), 1, fOooO0O0));
    }
}
