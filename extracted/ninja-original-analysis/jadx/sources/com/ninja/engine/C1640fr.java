package com.ninja.engine;

import android.graphics.Outline;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: renamed from: com.ninja.engine.fr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(22)
public class C1640fr extends AbstractC1506dr {
    public boolean OooO0o = false;
    public float OooO0oO = 0.0f;

    /* JADX INFO: renamed from: com.ninja.engine.fr$OooO00o */
    public class OooO00o extends ViewOutlineProvider {
        public OooO00o() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            C1640fr c1640fr = C1640fr.this;
            if (c1640fr.OooO0OO == null || c1640fr.OooO0Oo.isEmpty()) {
                return;
            }
            C1640fr c1640fr2 = C1640fr.this;
            RectF rectF = c1640fr2.OooO0Oo;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, c1640fr2.OooO0oO);
        }
    }

    public C1640fr(@InterfaceC1485da View view) {
        OooOOOO(view);
    }

    @InterfaceC3578oOOO0o0
    private void OooOOOO(View view) {
        view.setOutlineProvider(new OooO00o());
    }

    public static boolean OooOOo(C0668Iq c0668Iq) {
        return (c0668Iq.OooOOo0() instanceof C5625zn) && (c0668Iq.OooOOoo() instanceof C5625zn) && (c0668Iq.OooO() instanceof C5625zn) && (c0668Iq.OooOO0O() instanceof C5625zn);
    }

    @Override // com.ninja.engine.AbstractC1506dr
    public void OooO0O0(@InterfaceC1485da View view) {
        this.OooO0oO = OooOOO();
        this.OooO0o = OooOOOo() || OooOOo0();
        view.setClipToOutline(!OooOO0());
        if (OooOO0()) {
            view.invalidate();
        } else {
            view.invalidateOutline();
        }
    }

    @Override // com.ninja.engine.AbstractC1506dr
    public boolean OooOO0() {
        return !this.OooO0o || this.OooO00o;
    }

    public final float OooOOO() {
        RectF rectF;
        C0668Iq c0668Iq = this.OooO0OO;
        if (c0668Iq == null || (rectF = this.OooO0Oo) == null) {
            return 0.0f;
        }
        return c0668Iq.OooO0o.OooO00o(rectF);
    }

    @PH
    public float OooOOO0() {
        return this.OooO0oO;
    }

    public final boolean OooOOOo() {
        C0668Iq c0668Iq;
        if (this.OooO0Oo.isEmpty() || (c0668Iq = this.OooO0OO) == null) {
            return false;
        }
        return c0668Iq.OooOo0(this.OooO0Oo);
    }

    public final boolean OooOOo0() {
        C0668Iq c0668Iq;
        RectF rectF;
        float f;
        float f2;
        float f3;
        float f4;
        if (!this.OooO0Oo.isEmpty() && (c0668Iq = this.OooO0OO) != null && this.OooO0O0 && !c0668Iq.OooOo0(this.OooO0Oo) && OooOOo(this.OooO0OO)) {
            float fOooO00o = this.OooO0OO.OooOOo().OooO00o(this.OooO0Oo);
            float fOooO00o2 = this.OooO0OO.OooOo00().OooO00o(this.OooO0Oo);
            float fOooO00o3 = this.OooO0OO.OooOO0().OooO00o(this.OooO0Oo);
            float fOooO00o4 = this.OooO0OO.OooOO0o().OooO00o(this.OooO0Oo);
            if (fOooO00o == 0.0f && fOooO00o3 == 0.0f && fOooO00o2 == fOooO00o4) {
                RectF rectF2 = this.OooO0Oo;
                rectF2.set(rectF2.left - fOooO00o2, rectF2.top, rectF2.right, rectF2.bottom);
                this.OooO0oO = fOooO00o2;
                return true;
            }
            if (fOooO00o == 0.0f && fOooO00o2 == 0.0f && fOooO00o3 == fOooO00o4) {
                RectF rectF3 = this.OooO0Oo;
                rectF3.set(rectF3.left, rectF3.top - fOooO00o3, rectF3.right, rectF3.bottom);
                this.OooO0oO = fOooO00o3;
                return true;
            }
            if (fOooO00o2 == 0.0f && fOooO00o4 == 0.0f && fOooO00o == fOooO00o3) {
                rectF = this.OooO0Oo;
                f = rectF.left;
                f2 = rectF.top;
                f3 = rectF.right + fOooO00o;
                f4 = rectF.bottom;
            } else if (fOooO00o3 == 0.0f && fOooO00o4 == 0.0f && fOooO00o == fOooO00o2) {
                rectF = this.OooO0Oo;
                f = rectF.left;
                f2 = rectF.top;
                f3 = rectF.right;
                f4 = rectF.bottom + fOooO00o;
            }
            rectF.set(f, f2, f3, f4);
            this.OooO0oO = fOooO00o;
            return true;
        }
        return false;
    }
}
