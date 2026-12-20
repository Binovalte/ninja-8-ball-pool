package com.google.android.material.carousel;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ninja.engine.AbstractC3322oO0Oo;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2916o0o0O0OO;

/* JADX INFO: renamed from: com.google.android.material.carousel.OooO0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0381OooO0Oo extends AbstractC3322oO0Oo {
    public static final float OooO0OO = 0.85f;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public C0381OooO0Oo() {
    }

    @Override // com.ninja.engine.AbstractC3322oO0Oo
    public boolean OooO0o() {
        return false;
    }

    @Override // com.ninja.engine.AbstractC3322oO0Oo
    @InterfaceC1485da
    public OooO0O0 OooO0oO(@InterfaceC1485da InterfaceC2916o0o0O0OO interfaceC2916o0o0O0OO, @InterfaceC1485da View view) {
        float f;
        float fOooO00o = interfaceC2916o0o0O0OO.OooO0oO() ? interfaceC2916o0o0O0OO.OooO00o() : interfaceC2916o0o0O0OO.OooO0O0();
        RecyclerView.C0320OooOOo0 c0320OooOOo0 = (RecyclerView.C0320OooOOo0) view.getLayoutParams();
        float f2 = ((ViewGroup.MarginLayoutParams) c0320OooOOo0).topMargin + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (interfaceC2916o0o0O0OO.OooO0oO()) {
            float f3 = ((ViewGroup.MarginLayoutParams) c0320OooOOo0).leftMargin + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).rightMargin;
            measuredHeight = view.getMeasuredWidth();
            f = f3;
        } else {
            f = f2;
        }
        float f4 = measuredHeight + f;
        float fOooO0o = OooO00o.OooO0o(view.getContext()) + f;
        float fOooO0o2 = OooO00o.OooO0o(view.getContext()) + f;
        int iMax = Math.max(1, (int) Math.floor(fOooO00o / f4));
        float f5 = fOooO00o - (iMax * f4);
        if (interfaceC2916o0o0O0OO.OooO0o0() == 1) {
            float f6 = f5 / 2.0f;
            return OooOO0o(fOooO00o, f, f4, iMax, Math.max(Math.min(3.0f * f6, f4), OooO0Oo() + f), fOooO0o2, f6);
        }
        return OooOOO0(view.getContext(), f, fOooO00o, f4, iMax, OooOO0O(fOooO0o, f4, f5), f5 > 0.0f ? 1 : 0, fOooO0o2);
    }

    public final float OooOO0O(float f, float f2, float f3) {
        float fMax = Math.max(1.5f * f3, f);
        float f4 = 0.85f * f2;
        if (fMax > f4) {
            fMax = Math.max(f4, f3 * 1.2f);
        }
        return Math.min(f2, fMax);
    }

    public final OooO0O0 OooOO0o(float f, float f2, float f3, int i, float f4, float f5, float f6) {
        float fMin = Math.min(f5, f3);
        float fOooO0O0 = AbstractC3322oO0Oo.OooO0O0(fMin, f3, f2);
        float fOooO0O1 = AbstractC3322oO0Oo.OooO0O0(f4, f3, f2);
        float f7 = f4 / 2.0f;
        float f8 = (f6 + 0.0f) - f7;
        float f9 = f8 + f7;
        float f10 = fMin / 2.0f;
        float f11 = (i * f3) + f9;
        OooO0O0.C0049OooO0O0 c0049OooO0O0OooO0oo = new OooO0O0.C0049OooO0O0(f3, f).OooO00o((f8 - f7) - f10, fOooO0O0, fMin).OooO0OO(f8, fOooO0O1, f4, false).OooO0oo((f3 / 2.0f) + f9, 0.0f, f3, i, true);
        c0049OooO0O0OooO0oo.OooO0OO(f7 + f11, fOooO0O1, f4, false);
        c0049OooO0O0OooO0oo.OooO00o(f11 + f4 + f10, fOooO0O0, fMin);
        return c0049OooO0O0OooO0oo.OooO();
    }

    public final OooO0O0 OooOOO0(Context context, float f, float f2, float f3, int i, float f4, int i2, float f5) {
        float fMin = Math.min(f5, f3);
        float fMax = Math.max(fMin, 0.5f * f4);
        float fOooO0O0 = AbstractC3322oO0Oo.OooO0O0(fMax, f3, f);
        float fOooO0O1 = AbstractC3322oO0Oo.OooO0O0(fMin, f3, f);
        float fOooO0O2 = AbstractC3322oO0Oo.OooO0O0(f4, f3, f);
        float f6 = (i * f3) + 0.0f;
        OooO0O0.C0049OooO0O0 c0049OooO0O0OooO0oo = new OooO0O0.C0049OooO0O0(f3, f2).OooO00o(0.0f - (fMax / 2.0f), fOooO0O0, fMax).OooO0oo(f3 / 2.0f, 0.0f, f3, i, true);
        if (i2 > 0) {
            float f7 = (f4 / 2.0f) + f6;
            f6 += f4;
            c0049OooO0O0OooO0oo.OooO0OO(f7, fOooO0O2, f4, false);
        }
        c0049OooO0O0OooO0oo.OooO00o(f6 + (OooO00o.OooO0o(context) / 2.0f), fOooO0O1, fMin);
        return c0049OooO0O0OooO0oo.OooO();
    }
}
