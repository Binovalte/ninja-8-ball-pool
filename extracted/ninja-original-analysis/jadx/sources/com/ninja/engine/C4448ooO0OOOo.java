package com.ninja.engine;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.ninja.engine.ooO0OOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4448ooO0OOOo extends AbstractC3322oO0Oo {
    public static final int[] OooO0Oo = {1};
    public static final int[] OooO0o0 = {0, 1};
    public int OooO0OO = 0;

    @Override // com.ninja.engine.AbstractC3322oO0Oo
    @InterfaceC1485da
    public com.google.android.material.carousel.OooO0O0 OooO0oO(@InterfaceC1485da InterfaceC2916o0o0O0OO interfaceC2916o0o0O0OO, @InterfaceC1485da View view) {
        int i;
        int iOooO0O0 = interfaceC2916o0o0O0OO.OooO0O0();
        if (interfaceC2916o0o0O0OO.OooO0oO()) {
            iOooO0O0 = interfaceC2916o0o0O0OO.OooO00o();
        }
        RecyclerView.C0320OooOOo0 c0320OooOOo0 = (RecyclerView.C0320OooOOo0) view.getLayoutParams();
        float f = ((ViewGroup.MarginLayoutParams) c0320OooOOo0).topMargin + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).bottomMargin;
        float measuredWidth = view.getMeasuredWidth() * 2;
        if (interfaceC2916o0o0O0OO.OooO0oO()) {
            f = ((ViewGroup.MarginLayoutParams) c0320OooOOo0).leftMargin + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).rightMargin;
            measuredWidth = view.getMeasuredHeight() * 2;
        }
        float fOooO0Oo = OooO0Oo() + f;
        float fMax = Math.max(OooO0OO() + f, fOooO0Oo);
        float f2 = iOooO0O0;
        float fMin = Math.min(measuredWidth + f, f2);
        float fOooO0Oo2 = B5.OooO0Oo((measuredWidth / 3.0f) + f, fOooO0Oo + f, fMax + f);
        float f3 = (fMin + fOooO0Oo2) / 2.0f;
        int[] iArr = OooO0Oo;
        int[] iArr2 = f2 < 2.0f * fOooO0Oo ? new int[]{0} : iArr;
        int iMax = (int) Math.max(1.0d, Math.floor((f2 - (com.google.android.material.carousel.OooO00o.OooO(iArr) * fMax)) / fMin));
        int iCeil = (((int) Math.ceil(f2 / fMin)) - iMax) + 1;
        int[] iArr3 = new int[iCeil];
        for (int i2 = 0; i2 < iCeil; i2++) {
            iArr3[i2] = iMax + i2;
        }
        int i3 = interfaceC2916o0o0O0OO.OooO0o0() == 1 ? 1 : 0;
        int[] iArrOooO00o = i3 != 0 ? AbstractC3322oO0Oo.OooO00o(iArr2) : iArr2;
        int[] iArrOooO00o2 = OooO0o0;
        if (i3 != 0) {
            iArrOooO00o2 = AbstractC3322oO0Oo.OooO00o(iArrOooO00o2);
        }
        C2552o00oo0oO c2552o00oo0oOOooO0OO = C2552o00oo0oO.OooO0OO(f2, fOooO0Oo2, fOooO0Oo, fMax, iArrOooO00o, f3, iArrOooO00o2, fMin, iArr3);
        this.OooO0OO = c2552o00oo0oOOooO0OO.OooO0o0();
        if (c2552o00oo0oOOooO0OO.OooO0o0() > interfaceC2916o0o0O0OO.OooO0o()) {
            c2552o00oo0oOOooO0OO = C2552o00oo0oO.OooO0OO(f2, fOooO0Oo2, fOooO0Oo, fMax, iArr2, f3, OooO0o0, fMin, iArr3);
            i = 0;
        } else {
            i = i3;
        }
        return com.google.android.material.carousel.OooO00o.OooO0Oo(view.getContext(), f, f2, c2552o00oo0oOOooO0OO, i);
    }

    @Override // com.ninja.engine.AbstractC3322oO0Oo
    public boolean OooOO0(@InterfaceC1485da InterfaceC2916o0o0O0OO interfaceC2916o0o0O0OO, int i) {
        if (interfaceC2916o0o0O0OO.OooO0o0() == 1) {
            if (i < this.OooO0OO && interfaceC2916o0o0O0OO.OooO0o() >= this.OooO0OO) {
                return true;
            }
            if (i >= this.OooO0OO && interfaceC2916o0o0O0OO.OooO0o() < this.OooO0OO) {
                return true;
            }
        }
        return false;
    }
}
