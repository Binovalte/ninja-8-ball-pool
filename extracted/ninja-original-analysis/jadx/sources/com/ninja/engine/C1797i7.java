package com.ninja.engine;

import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: renamed from: com.ninja.engine.i7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1797i7 extends AbstractC1599f7 {
    public static final int Oooo = 0;
    public static final float Oooo0o = 20.0f;
    public static final String Oooo0o0 = "KeyPosition";
    public static final int Oooo0oO = 2;
    public static final int Oooo0oo = 1;
    public static final int OoooO00 = 2;
    public String OooOoO;
    public int OooOoO0;
    public int OooOoOO;
    public float OooOoo;
    public int OooOoo0;
    public float OooOooO;
    public float OooOooo;
    public int Oooo0;
    public float Oooo000;
    public float Oooo00O;
    public float Oooo00o;
    public float Oooo0O0;
    public float Oooo0OO;

    public C1797i7() {
        int i = AbstractC1599f7.OooOOO0;
        this.OooOoO0 = i;
        this.OooOoO = null;
        this.OooOoOO = i;
        this.OooOoo0 = 0;
        this.OooOoo = Float.NaN;
        this.OooOooO = Float.NaN;
        this.OooOooo = Float.NaN;
        this.Oooo000 = Float.NaN;
        this.Oooo00O = Float.NaN;
        this.Oooo00o = Float.NaN;
        this.Oooo0 = 0;
        this.Oooo0O0 = Float.NaN;
        this.Oooo0OO = Float.NaN;
        this.OooOO0O = 2;
    }

    @Override // com.ninja.engine.AbstractC1599f7, com.ninja.engine.InterfaceC1967kC
    public boolean OooO00o(int i, int i2) {
        if (i == 100) {
            this.OooO0oo = i2;
            return true;
        }
        if (i == 508) {
            this.OooOoO0 = i2;
            return true;
        }
        if (i != 510) {
            return super.OooO00o(i, i2);
        }
        this.Oooo0 = i2;
        return true;
    }

    @Override // com.ninja.engine.AbstractC1599f7, com.ninja.engine.InterfaceC1967kC
    public boolean OooO0O0(int i, float f) {
        switch (i) {
            case InterfaceC1967kC.InterfaceC1970OooO0oO.OooOO0O /* 503 */:
                this.OooOoo = f;
                return true;
            case InterfaceC1967kC.InterfaceC1970OooO0oO.OooOO0o /* 504 */:
                break;
            case InterfaceC1967kC.InterfaceC1970OooO0oO.OooOOO0 /* 505 */:
                this.OooOoo = f;
                break;
            case InterfaceC1967kC.InterfaceC1970OooO0oO.OooOOO /* 506 */:
                this.OooOooo = f;
                return true;
            case InterfaceC1967kC.InterfaceC1970OooO0oO.OooOOOO /* 507 */:
                this.Oooo000 = f;
                return true;
            default:
                return super.OooO0O0(i, f);
        }
        this.OooOooO = f;
        return true;
    }

    @Override // com.ninja.engine.AbstractC1599f7, com.ninja.engine.InterfaceC1967kC
    public boolean OooO0OO(int i, String str) {
        if (i != 501) {
            return super.OooO0OO(i, str);
        }
        this.OooOoO = str.toString();
        return true;
    }

    @Override // com.ninja.engine.InterfaceC1967kC
    public int OooO0o0(String str) {
        return C4947pC.OooO00o(str);
    }

    @Override // com.ninja.engine.AbstractC1599f7
    /* JADX INFO: renamed from: OooO0oO */
    public AbstractC1599f7 clone() {
        return new C1797i7().OooO0oo(this);
    }

    @Override // com.ninja.engine.AbstractC1599f7
    public AbstractC1599f7 OooO0oo(AbstractC1599f7 abstractC1599f7) {
        super.OooO0oo(abstractC1599f7);
        C1797i7 c1797i7 = (C1797i7) abstractC1599f7;
        this.OooOoO = c1797i7.OooOoO;
        this.OooOoOO = c1797i7.OooOoOO;
        this.OooOoo0 = c1797i7.OooOoo0;
        this.OooOoo = c1797i7.OooOoo;
        this.OooOooO = Float.NaN;
        this.OooOooo = c1797i7.OooOooo;
        this.Oooo000 = c1797i7.Oooo000;
        this.Oooo00O = c1797i7.Oooo00O;
        this.Oooo00o = c1797i7.Oooo00o;
        this.Oooo0O0 = c1797i7.Oooo0O0;
        this.Oooo0OO = c1797i7.Oooo0OO;
        return this;
    }

    public void OooOo(int i, int i2, float f, float f2, float f3, float f4) {
        int i3 = this.Oooo0;
        if (i3 == 1) {
            OooOo0o(f, f2, f3, f4);
        } else if (i3 != 2) {
            OooOo0O(f, f2, f3, f4);
        } else {
            OooOoO0(i, i2);
        }
    }

    public final void OooOo0O(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        float f7 = Float.isNaN(this.OooOooo) ? 0.0f : this.OooOooo;
        float f8 = Float.isNaN(this.Oooo00o) ? 0.0f : this.Oooo00o;
        float f9 = Float.isNaN(this.Oooo000) ? 0.0f : this.Oooo000;
        this.Oooo0O0 = (int) (f + (f7 * f5) + ((Float.isNaN(this.Oooo00O) ? 0.0f : this.Oooo00O) * f6));
        this.Oooo0OO = (int) (f2 + (f5 * f8) + (f6 * f9));
    }

    public final void OooOo0o(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        float f7 = this.OooOooo;
        float f8 = this.Oooo000;
        this.Oooo0O0 = f + (f5 * f7) + ((-f6) * f8);
        this.Oooo0OO = f2 + (f6 * f7) + (f5 * f8);
    }

    public float OooOoO() {
        return this.Oooo0O0;
    }

    public final void OooOoO0(int i, int i2) {
        float f = this.OooOooo;
        float f2 = 0;
        this.Oooo0O0 = (i * f) + f2;
        this.Oooo0OO = (i2 * f) + f2;
    }

    public float OooOoOO() {
        return this.Oooo0OO;
    }

    public void OooOoo(C5393w7 c5393w7, C4056oo000OOO c4056oo000OOO, C4056oo000OOO c4056oo000OOO2, float f, float f2, String[] strArr, float[] fArr) {
        int i = this.Oooo0;
        if (i == 1) {
            OooOooo(c4056oo000OOO, c4056oo000OOO2, f, f2, strArr, fArr);
        } else if (i != 2) {
            OooOooO(c4056oo000OOO, c4056oo000OOO2, f, f2, strArr, fArr);
        } else {
            Oooo000(c5393w7, c4056oo000OOO, c4056oo000OOO2, f, f2, strArr, fArr);
        }
    }

    public boolean OooOoo0(int i, int i2, C4056oo000OOO c4056oo000OOO, C4056oo000OOO c4056oo000OOO2, float f, float f2) {
        OooOo(i, i2, c4056oo000OOO.OooO00o(), c4056oo000OOO.OooO0O0(), c4056oo000OOO2.OooO00o(), c4056oo000OOO2.OooO0O0());
        return Math.abs(f - this.Oooo0O0) < 20.0f && Math.abs(f2 - this.Oooo0OO) < 20.0f;
    }

    public void OooOooO(C4056oo000OOO c4056oo000OOO, C4056oo000OOO c4056oo000OOO2, float f, float f2, String[] strArr, float[] fArr) {
        float fOooO00o = c4056oo000OOO.OooO00o();
        float fOooO0O0 = c4056oo000OOO.OooO0O0();
        float fOooO00o2 = c4056oo000OOO2.OooO00o() - fOooO00o;
        float fOooO0O1 = c4056oo000OOO2.OooO0O0() - fOooO0O0;
        String str = strArr[0];
        if (str == null) {
            strArr[0] = "percentX";
            fArr[0] = (f - fOooO00o) / fOooO00o2;
            strArr[1] = "percentY";
            fArr[1] = (f2 - fOooO0O0) / fOooO0O1;
            return;
        }
        float f3 = (f - fOooO00o) / fOooO00o2;
        if ("percentX".equals(str)) {
            fArr[0] = f3;
            fArr[1] = (f2 - fOooO0O0) / fOooO0O1;
        } else {
            fArr[1] = f3;
            fArr[0] = (f2 - fOooO0O0) / fOooO0O1;
        }
    }

    public void OooOooo(C4056oo000OOO c4056oo000OOO, C4056oo000OOO c4056oo000OOO2, float f, float f2, String[] strArr, float[] fArr) {
        float fOooO00o = c4056oo000OOO.OooO00o();
        float fOooO0O0 = c4056oo000OOO.OooO0O0();
        float fOooO00o2 = c4056oo000OOO2.OooO00o() - fOooO00o;
        float fOooO0O1 = c4056oo000OOO2.OooO0O0() - fOooO0O0;
        float fHypot = (float) Math.hypot(fOooO00o2, fOooO0O1);
        if (fHypot < 1.0E-4d) {
            System.out.println("distance ~ 0");
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            return;
        }
        float f3 = fOooO00o2 / fHypot;
        float f4 = fOooO0O1 / fHypot;
        float f5 = f2 - fOooO0O0;
        float f6 = f - fOooO00o;
        float f7 = ((f3 * f5) - (f6 * f4)) / fHypot;
        float f8 = ((f3 * f6) + (f4 * f5)) / fHypot;
        String str = strArr[0];
        if (str != null) {
            if ("percentX".equals(str)) {
                fArr[0] = f8;
                fArr[1] = f7;
                return;
            }
            return;
        }
        strArr[0] = "percentX";
        strArr[1] = "percentY";
        fArr[0] = f8;
        fArr[1] = f7;
    }

    public void Oooo000(C5393w7 c5393w7, C4056oo000OOO c4056oo000OOO, C4056oo000OOO c4056oo000OOO2, float f, float f2, String[] strArr, float[] fArr) {
        c4056oo000OOO.OooO00o();
        c4056oo000OOO.OooO0O0();
        c4056oo000OOO2.OooO00o();
        c4056oo000OOO2.OooO0O0();
        C5393w7 c5393w7OooOOO = c5393w7.OooOOO();
        int iOooOooO = c5393w7OooOOO.OooOooO();
        int iOooOO0O = c5393w7OooOOO.OooOO0O();
        String str = strArr[0];
        if (str == null) {
            strArr[0] = "percentX";
            fArr[0] = f / iOooOooO;
            strArr[1] = "percentY";
            fArr[1] = f2 / iOooOO0O;
            return;
        }
        float f3 = f / iOooOooO;
        if ("percentX".equals(str)) {
            fArr[0] = f3;
            fArr[1] = f2 / iOooOO0O;
        } else {
            fArr[1] = f3;
            fArr[0] = f2 / iOooOO0O;
        }
    }

    @Override // com.ninja.engine.AbstractC1599f7
    public void OooO(HashSet<String> hashSet) {
    }

    @Override // com.ninja.engine.AbstractC1599f7
    public void OooO0o(HashMap<String, AbstractC0461Au> map) {
    }
}
