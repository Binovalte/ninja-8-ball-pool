package com.ninja.engine;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.ninja.engine.y7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5517y7 extends AbstractC3322oO0Oo {
    public static final int[] OooO0Oo = {1};
    public static final int[] OooO0o0 = {1, 0};
    public int OooO0OO = 0;

    @Override // com.ninja.engine.AbstractC3322oO0Oo
    @InterfaceC1485da
    public com.google.android.material.carousel.OooO0O0 OooO0oO(@InterfaceC1485da InterfaceC2916o0o0O0OO interfaceC2916o0o0O0OO, @InterfaceC1485da View view) {
        float fOooO0O0 = interfaceC2916o0o0O0OO.OooO0O0();
        if (interfaceC2916o0o0O0OO.OooO0oO()) {
            fOooO0O0 = interfaceC2916o0o0O0OO.OooO00o();
        }
        RecyclerView.C0320OooOOo0 c0320OooOOo0 = (RecyclerView.C0320OooOOo0) view.getLayoutParams();
        float f = ((ViewGroup.MarginLayoutParams) c0320OooOOo0).topMargin + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (interfaceC2916o0o0O0OO.OooO0oO()) {
            f = ((ViewGroup.MarginLayoutParams) c0320OooOOo0).leftMargin + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float f2 = f;
        float fOooO0Oo = OooO0Oo() + f2;
        float fMax = Math.max(OooO0OO() + f2, fOooO0Oo);
        float fMin = Math.min(measuredHeight + f2, fOooO0O0);
        float fOooO0Oo2 = B5.OooO0Oo((measuredHeight / 3.0f) + f2, fOooO0Oo + f2, fMax + f2);
        float f3 = (fMin + fOooO0Oo2) / 2.0f;
        int[] iArrOooO00o = OooO0Oo;
        if (fOooO0O0 < 2.0f * fOooO0Oo) {
            iArrOooO00o = new int[]{0};
        }
        int[] iArrOooO00o2 = OooO0o0;
        if (interfaceC2916o0o0O0OO.OooO0o0() == 1) {
            iArrOooO00o = AbstractC3322oO0Oo.OooO00o(iArrOooO00o);
            iArrOooO00o2 = AbstractC3322oO0Oo.OooO00o(iArrOooO00o2);
        }
        int[] iArr = iArrOooO00o;
        int[] iArr2 = iArrOooO00o2;
        int iMax = (int) Math.max(1.0d, Math.floor(((fOooO0O0 - (com.google.android.material.carousel.OooO00o.OooO(iArr2) * f3)) - (com.google.android.material.carousel.OooO00o.OooO(iArr) * fMax)) / fMin));
        int iCeil = (int) Math.ceil(fOooO0O0 / fMin);
        int i = (iCeil - iMax) + 1;
        int[] iArr3 = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr3[i2] = iCeil - i2;
        }
        C2552o00oo0oO c2552o00oo0oOOooO0OO = C2552o00oo0oO.OooO0OO(fOooO0O0, fOooO0Oo2, fOooO0Oo, fMax, iArr, f3, iArr2, fMin, iArr3);
        this.OooO0OO = c2552o00oo0oOOooO0OO.OooO0o0();
        if (OooOO0O(c2552o00oo0oOOooO0OO, interfaceC2916o0o0O0OO.OooO0o())) {
            c2552o00oo0oOOooO0OO = C2552o00oo0oO.OooO0OO(fOooO0O0, fOooO0Oo2, fOooO0Oo, fMax, new int[]{c2552o00oo0oOOooO0OO.OooO0OO}, f3, new int[]{c2552o00oo0oOOooO0OO.OooO0Oo}, fMin, new int[]{c2552o00oo0oOOooO0OO.OooO0oO});
        }
        return com.google.android.material.carousel.OooO00o.OooO0Oo(view.getContext(), f2, fOooO0O0, c2552o00oo0oOOooO0OO, interfaceC2916o0o0O0OO.OooO0o0());
    }

    @Override // com.ninja.engine.AbstractC3322oO0Oo
    public boolean OooOO0(InterfaceC2916o0o0O0OO interfaceC2916o0o0O0OO, int i) {
        return (i < this.OooO0OO && interfaceC2916o0o0O0OO.OooO0o() >= this.OooO0OO) || (i >= this.OooO0OO && interfaceC2916o0o0O0OO.OooO0o() < this.OooO0OO);
    }

    public boolean OooOO0O(C2552o00oo0oO c2552o00oo0oO, int i) {
        int iOooO0o0 = c2552o00oo0oO.OooO0o0() - i;
        boolean z = iOooO0o0 > 0 && (c2552o00oo0oO.OooO0OO > 0 || c2552o00oo0oO.OooO0Oo > 1);
        while (iOooO0o0 > 0) {
            int i2 = c2552o00oo0oO.OooO0OO;
            if (i2 > 0) {
                c2552o00oo0oO.OooO0OO = i2 - 1;
            } else {
                int i3 = c2552o00oo0oO.OooO0Oo;
                if (i3 > 1) {
                    c2552o00oo0oO.OooO0Oo = i3 - 1;
                }
            }
            iOooO0o0--;
        }
        return z;
    }
}
