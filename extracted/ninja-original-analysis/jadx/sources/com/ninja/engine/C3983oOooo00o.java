package com.ninja.engine;

import android.graphics.RectF;

/* JADX INFO: renamed from: com.ninja.engine.oOooo00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3983oOooo00o {
    public static final InterfaceC3982oOooo00O OooO00o = new OooO00o();
    public static final InterfaceC3982oOooo00O OooO0O0 = new OooO0O0();

    /* JADX INFO: renamed from: com.ninja.engine.oOooo00o$OooO00o */
    public class OooO00o implements InterfaceC3982oOooo00O {
        @Override // com.ninja.engine.InterfaceC3982oOooo00O
        public C3986oOooo0OO OooO00o(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
            float fOooOOOO = BB.OooOOOO(f4, f6, f2, f3, f, true);
            float f8 = fOooOOOO / f4;
            float f9 = fOooOOOO / f6;
            return new C3986oOooo0OO(f8, f9, fOooOOOO, f5 * f8, fOooOOOO, f7 * f9);
        }

        @Override // com.ninja.engine.InterfaceC3982oOooo00O
        public boolean OooO0O0(C3986oOooo0OO c3986oOooo0OO) {
            return c3986oOooo0OO.OooO0Oo > c3986oOooo0OO.OooO0o;
        }

        @Override // com.ninja.engine.InterfaceC3982oOooo00O
        public void OooO0OO(RectF rectF, float f, C3986oOooo0OO c3986oOooo0OO) {
            rectF.bottom -= Math.abs(c3986oOooo0OO.OooO0o - c3986oOooo0OO.OooO0Oo) * f;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOooo00o$OooO0O0 */
    public class OooO0O0 implements InterfaceC3982oOooo00O {
        @Override // com.ninja.engine.InterfaceC3982oOooo00O
        public C3986oOooo0OO OooO00o(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
            float fOooOOOO = BB.OooOOOO(f5, f7, f2, f3, f, true);
            float f8 = fOooOOOO / f5;
            float f9 = fOooOOOO / f7;
            return new C3986oOooo0OO(f8, f9, f4 * f8, fOooOOOO, f6 * f9, fOooOOOO);
        }

        @Override // com.ninja.engine.InterfaceC3982oOooo00O
        public boolean OooO0O0(C3986oOooo0OO c3986oOooo0OO) {
            return c3986oOooo0OO.OooO0OO > c3986oOooo0OO.OooO0o0;
        }

        @Override // com.ninja.engine.InterfaceC3982oOooo00O
        public void OooO0OO(RectF rectF, float f, C3986oOooo0OO c3986oOooo0OO) {
            float fAbs = (Math.abs(c3986oOooo0OO.OooO0o0 - c3986oOooo0OO.OooO0OO) / 2.0f) * f;
            rectF.left += fAbs;
            rectF.right -= fAbs;
        }
    }

    public static InterfaceC3982oOooo00O OooO00o(int i, boolean z, RectF rectF, RectF rectF2) {
        if (i == 0) {
            return OooO0O0(z, rectF, rectF2) ? OooO00o : OooO0O0;
        }
        if (i == 1) {
            return OooO00o;
        }
        if (i == 2) {
            return OooO0O0;
        }
        throw new IllegalArgumentException("Invalid fit mode: " + i);
    }

    public static boolean OooO0O0(boolean z, RectF rectF, RectF rectF2) {
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fWidth2 = rectF2.width();
        float fHeight2 = rectF2.height();
        float f = (fHeight2 * fWidth) / fWidth2;
        float f2 = (fWidth2 * fHeight) / fWidth;
        if (z) {
            if (f < fHeight) {
                return false;
            }
        } else if (f2 < fHeight2) {
            return false;
        }
        return true;
    }
}
