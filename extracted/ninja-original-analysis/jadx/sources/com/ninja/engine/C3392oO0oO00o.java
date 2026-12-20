package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO0oO00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3392oO0oO00o {
    public static final String OooO0oO = "TransitionLayout";
    public String OooO00o;
    public int OooO0O0;
    public int OooO0OO;
    public float OooO0Oo;
    public boolean OooO0o;
    public String OooO0o0;

    public C3392oO0oO00o(C3392oO0oO00o c3392oO0oO00o) {
        this.OooO0OO = Integer.MIN_VALUE;
        this.OooO0Oo = Float.NaN;
        this.OooO0o0 = null;
        this.OooO00o = c3392oO0oO00o.OooO00o;
        this.OooO0O0 = c3392oO0oO00o.OooO0O0;
        this.OooO0OO = c3392oO0oO00o.OooO0OO;
        this.OooO0Oo = c3392oO0oO00o.OooO0Oo;
        this.OooO0o0 = c3392oO0oO00o.OooO0o0;
        this.OooO0o = c3392oO0oO00o.OooO0o;
    }

    public static int OooO0O0(int i) {
        int i2 = (i & (~(i >> 31))) - 255;
        return (i2 & (i2 >> 31)) + 255;
    }

    public static String OooO0OO(int i) {
        String str = "00000000" + Integer.toHexString(i);
        return "#" + str.substring(str.length() - 8);
    }

    public static int OooOOOo(float f, float f2, float f3) {
        float f4 = f * 6.0f;
        int i = (int) f4;
        float f5 = f4 - i;
        float f6 = f3 * 255.0f;
        int i2 = (int) (((1.0f - f2) * f6) + 0.5f);
        int i3 = (int) (((1.0f - (f5 * f2)) * f6) + 0.5f);
        int i4 = (int) (((1.0f - ((1.0f - f5) * f2)) * f6) + 0.5f);
        int i5 = (int) (f6 + 0.5f);
        if (i == 0) {
            return ((i5 << 16) + (i4 << 8) + i2) | C1864jG.OooOoO0;
        }
        if (i == 1) {
            return ((i3 << 16) + (i5 << 8) + i2) | C1864jG.OooOoO0;
        }
        if (i == 2) {
            return ((i2 << 16) + (i5 << 8) + i4) | C1864jG.OooOoO0;
        }
        if (i == 3) {
            return ((i2 << 16) + (i3 << 8) + i5) | C1864jG.OooOoO0;
        }
        if (i == 4) {
            return ((i4 << 16) + (i2 << 8) + i5) | C1864jG.OooOoO0;
        }
        if (i != 5) {
            return 0;
        }
        return ((i5 << 16) + (i2 << 8) + i3) | C1864jG.OooOoO0;
    }

    public static int OooOOoo(float f, float f2, float f3, float f4) {
        int iOooO0O0 = OooO0O0((int) (f * 255.0f));
        int iOooO0O1 = OooO0O0((int) (f2 * 255.0f));
        return (iOooO0O0 << 16) | (OooO0O0((int) (f4 * 255.0f)) << 24) | (iOooO0O1 << 8) | OooO0O0((int) (f3 * 255.0f));
    }

    public int OooO() {
        return this.OooO0OO;
    }

    public void OooO00o(C5393w7 c5393w7) {
        int i = this.OooO0O0;
        switch (i) {
            case InterfaceC1967kC.OooO0O0.OooOO0 /* 900 */:
            case InterfaceC1967kC.OooO0O0.OooOO0o /* 902 */:
            case InterfaceC1967kC.OooO0O0.OooOOOo /* 906 */:
                c5393w7.Oooo0O0(this.OooO00o, i, this.OooO0OO);
                break;
            case InterfaceC1967kC.OooO0O0.OooOO0O /* 901 */:
            case InterfaceC1967kC.OooO0O0.OooOOOO /* 905 */:
                c5393w7.Oooo0(this.OooO00o, i, this.OooO0Oo);
                break;
            case InterfaceC1967kC.OooO0O0.OooOOO0 /* 903 */:
                c5393w7.Oooo0OO(this.OooO00o, i, this.OooO0o0);
                break;
            case InterfaceC1967kC.OooO0O0.OooOOO /* 904 */:
                c5393w7.Oooo0o0(this.OooO00o, i, this.OooO0o);
                break;
        }
    }

    public C3392oO0oO00o OooO0Oo() {
        return new C3392oO0oO00o(this);
    }

    public boolean OooO0o() {
        return this.OooO0o;
    }

    public boolean OooO0o0(C3392oO0oO00o c3392oO0oO00o) {
        int i;
        if (c3392oO0oO00o == null || (i = this.OooO0O0) != c3392oO0oO00o.OooO0O0) {
            return false;
        }
        switch (i) {
            case InterfaceC1967kC.OooO0O0.OooOO0 /* 900 */:
            case InterfaceC1967kC.OooO0O0.OooOOOo /* 906 */:
                return this.OooO0OO == c3392oO0oO00o.OooO0OO;
            case InterfaceC1967kC.OooO0O0.OooOO0O /* 901 */:
                return this.OooO0Oo == c3392oO0oO00o.OooO0Oo;
            case InterfaceC1967kC.OooO0O0.OooOO0o /* 902 */:
                return this.OooO0OO == c3392oO0oO00o.OooO0OO;
            case InterfaceC1967kC.OooO0O0.OooOOO0 /* 903 */:
                return this.OooO0OO == c3392oO0oO00o.OooO0OO;
            case InterfaceC1967kC.OooO0O0.OooOOO /* 904 */:
                return this.OooO0o == c3392oO0oO00o.OooO0o;
            case InterfaceC1967kC.OooO0O0.OooOOOO /* 905 */:
                return this.OooO0Oo == c3392oO0oO00o.OooO0Oo;
            default:
                return false;
        }
    }

    public int OooO0oO() {
        return this.OooO0OO;
    }

    public float OooO0oo() {
        return this.OooO0Oo;
    }

    public int OooOO0(float[] fArr) {
        return (OooO0O0((int) (fArr[3] * 255.0f)) << 24) | (OooO0O0((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (OooO0O0((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | OooO0O0((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
    }

    public String OooOO0O() {
        return this.OooO00o;
    }

    public String OooOO0o() {
        return this.OooO0o0;
    }

    public float OooOOO() {
        switch (this.OooO0O0) {
            case InterfaceC1967kC.OooO0O0.OooOO0 /* 900 */:
                return this.OooO0OO;
            case InterfaceC1967kC.OooO0O0.OooOO0O /* 901 */:
                return this.OooO0Oo;
            case InterfaceC1967kC.OooO0O0.OooOO0o /* 902 */:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case InterfaceC1967kC.OooO0O0.OooOOO0 /* 903 */:
                throw new RuntimeException("Cannot interpolate String");
            case InterfaceC1967kC.OooO0O0.OooOOO /* 904 */:
                return this.OooO0o ? 1.0f : 0.0f;
            case InterfaceC1967kC.OooO0O0.OooOOOO /* 905 */:
                return this.OooO0Oo;
            default:
                return Float.NaN;
        }
    }

    public int OooOOO0() {
        return this.OooO0O0;
    }

    public void OooOOOO(float[] fArr) {
        switch (this.OooO0O0) {
            case InterfaceC1967kC.OooO0O0.OooOO0 /* 900 */:
                fArr[0] = this.OooO0OO;
                return;
            case InterfaceC1967kC.OooO0O0.OooOO0O /* 901 */:
                fArr[0] = this.OooO0Oo;
                return;
            case InterfaceC1967kC.OooO0O0.OooOO0o /* 902 */:
                int i = this.OooO0OO;
                int i2 = (i >> 24) & 255;
                float fPow = (float) Math.pow(((i >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((i >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((i & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i2 / 255.0f;
                return;
            case InterfaceC1967kC.OooO0O0.OooOOO0 /* 903 */:
                throw new RuntimeException("Cannot interpolate String");
            case InterfaceC1967kC.OooO0O0.OooOOO /* 904 */:
                fArr[0] = this.OooO0o ? 1.0f : 0.0f;
                return;
            case InterfaceC1967kC.OooO0O0.OooOOOO /* 905 */:
                fArr[0] = this.OooO0Oo;
                return;
            default:
                return;
        }
    }

    public int OooOOo() {
        return this.OooO0O0 != 902 ? 1 : 4;
    }

    public boolean OooOOo0() {
        int i = this.OooO0O0;
        return (i == 903 || i == 904 || i == 906) ? false : true;
    }

    public void OooOo(String str) {
        this.OooO0o0 = str;
    }

    public void OooOo0(float f) {
        this.OooO0Oo = f;
    }

    public void OooOo00(boolean z) {
        this.OooO0o = z;
    }

    public void OooOo0O(int i) {
        this.OooO0OO = i;
    }

    public void OooOo0o(C5393w7 c5393w7, float[] fArr) {
        int i = this.OooO0O0;
        switch (i) {
            case InterfaceC1967kC.OooO0O0.OooOO0 /* 900 */:
                c5393w7.Oooo0O0(this.OooO00o, i, (int) fArr[0]);
                return;
            case InterfaceC1967kC.OooO0O0.OooOO0O /* 901 */:
            case InterfaceC1967kC.OooO0O0.OooOOOO /* 905 */:
                c5393w7.Oooo0(this.OooO00o, i, fArr[0]);
                return;
            case InterfaceC1967kC.OooO0O0.OooOO0o /* 902 */:
                c5393w7.Oooo0O0(this.OooO00o, this.OooO0O0, (OooO0O0((int) (fArr[3] * 255.0f)) << 24) | (OooO0O0((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (OooO0O0((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | OooO0O0((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f)));
                return;
            case InterfaceC1967kC.OooO0O0.OooOOO0 /* 903 */:
            case InterfaceC1967kC.OooO0O0.OooOOOo /* 906 */:
                throw new RuntimeException("unable to interpolate " + this.OooO00o);
            case InterfaceC1967kC.OooO0O0.OooOOO /* 904 */:
                c5393w7.Oooo0o0(this.OooO00o, i, fArr[0] > 0.5f);
                return;
            default:
                return;
        }
    }

    public void OooOoO(float[] fArr) {
        int iRound;
        switch (this.OooO0O0) {
            case InterfaceC1967kC.OooO0O0.OooOO0 /* 900 */:
            case InterfaceC1967kC.OooO0O0.OooOOOo /* 906 */:
                iRound = (int) fArr[0];
                break;
            case InterfaceC1967kC.OooO0O0.OooOO0O /* 901 */:
            case InterfaceC1967kC.OooO0O0.OooOOOO /* 905 */:
                this.OooO0Oo = fArr[0];
                return;
            case InterfaceC1967kC.OooO0O0.OooOO0o /* 902 */:
                iRound = ((Math.round(fArr[3] * 255.0f) & 255) << 24) | ((Math.round(((float) Math.pow(fArr[0], 0.5d)) * 255.0f) & 255) << 16) | ((Math.round(((float) Math.pow(fArr[1], 0.5d)) * 255.0f) & 255) << 8) | (Math.round(((float) Math.pow(fArr[2], 0.5d)) * 255.0f) & 255);
                break;
            case InterfaceC1967kC.OooO0O0.OooOOO0 /* 903 */:
                throw new RuntimeException("Cannot interpolate String");
            case InterfaceC1967kC.OooO0O0.OooOOO /* 904 */:
                this.OooO0o = ((double) fArr[0]) > 0.5d;
                return;
            default:
                return;
        }
        this.OooO0OO = iRound;
    }

    public void OooOoO0(Object obj) {
        switch (this.OooO0O0) {
            case InterfaceC1967kC.OooO0O0.OooOO0 /* 900 */:
            case InterfaceC1967kC.OooO0O0.OooOO0o /* 902 */:
            case InterfaceC1967kC.OooO0O0.OooOOOo /* 906 */:
                this.OooO0OO = ((Integer) obj).intValue();
                break;
            case InterfaceC1967kC.OooO0O0.OooOO0O /* 901 */:
            case InterfaceC1967kC.OooO0O0.OooOOOO /* 905 */:
                this.OooO0Oo = ((Float) obj).floatValue();
                break;
            case InterfaceC1967kC.OooO0O0.OooOOO0 /* 903 */:
                this.OooO0o0 = (String) obj;
                break;
            case InterfaceC1967kC.OooO0O0.OooOOO /* 904 */:
                this.OooO0o = ((Boolean) obj).booleanValue();
                break;
        }
    }

    public String toString() {
        StringBuilder sb;
        String strOooO0OO;
        String str = this.OooO00o + ':';
        switch (this.OooO0O0) {
            case InterfaceC1967kC.OooO0O0.OooOO0 /* 900 */:
                sb = new StringBuilder();
                sb.append(str);
                sb.append(this.OooO0OO);
                break;
            case InterfaceC1967kC.OooO0O0.OooOO0O /* 901 */:
                sb = new StringBuilder();
                sb.append(str);
                sb.append(this.OooO0Oo);
                break;
            case InterfaceC1967kC.OooO0O0.OooOO0o /* 902 */:
                sb = new StringBuilder();
                sb.append(str);
                strOooO0OO = OooO0OO(this.OooO0OO);
                sb.append(strOooO0OO);
                break;
            case InterfaceC1967kC.OooO0O0.OooOOO0 /* 903 */:
                sb = new StringBuilder();
                sb.append(str);
                strOooO0OO = this.OooO0o0;
                sb.append(strOooO0OO);
                break;
            case InterfaceC1967kC.OooO0O0.OooOOO /* 904 */:
                sb = new StringBuilder();
                sb.append(str);
                sb.append(Boolean.valueOf(this.OooO0o));
                break;
            case InterfaceC1967kC.OooO0O0.OooOOOO /* 905 */:
                sb = new StringBuilder();
                sb.append(str);
                sb.append(this.OooO0Oo);
                break;
            default:
                sb = new StringBuilder();
                sb.append(str);
                strOooO0OO = "????";
                sb.append(strOooO0OO);
                break;
        }
        return sb.toString();
    }

    public C3392oO0oO00o(C3392oO0oO00o c3392oO0oO00o, Object obj) {
        this.OooO0OO = Integer.MIN_VALUE;
        this.OooO0Oo = Float.NaN;
        this.OooO0o0 = null;
        this.OooO00o = c3392oO0oO00o.OooO00o;
        this.OooO0O0 = c3392oO0oO00o.OooO0O0;
        OooOoO0(obj);
    }

    public C3392oO0oO00o(String str, int i) {
        this.OooO0OO = Integer.MIN_VALUE;
        this.OooO0Oo = Float.NaN;
        this.OooO0o0 = null;
        this.OooO00o = str;
        this.OooO0O0 = i;
    }

    public C3392oO0oO00o(String str, int i, float f) {
        this.OooO0OO = Integer.MIN_VALUE;
        this.OooO0o0 = null;
        this.OooO00o = str;
        this.OooO0O0 = i;
        this.OooO0Oo = f;
    }

    public C3392oO0oO00o(String str, int i, int i2) {
        this.OooO0OO = Integer.MIN_VALUE;
        this.OooO0Oo = Float.NaN;
        this.OooO0o0 = null;
        this.OooO00o = str;
        this.OooO0O0 = i;
        if (i == 901) {
            this.OooO0Oo = i2;
        } else {
            this.OooO0OO = i2;
        }
    }

    public C3392oO0oO00o(String str, int i, Object obj) {
        this.OooO0OO = Integer.MIN_VALUE;
        this.OooO0Oo = Float.NaN;
        this.OooO0o0 = null;
        this.OooO00o = str;
        this.OooO0O0 = i;
        OooOoO0(obj);
    }

    public C3392oO0oO00o(String str, int i, String str2) {
        this.OooO0OO = Integer.MIN_VALUE;
        this.OooO0Oo = Float.NaN;
        this.OooO00o = str;
        this.OooO0O0 = i;
        this.OooO0o0 = str2;
    }

    public C3392oO0oO00o(String str, int i, boolean z) {
        this.OooO0OO = Integer.MIN_VALUE;
        this.OooO0Oo = Float.NaN;
        this.OooO0o0 = null;
        this.OooO00o = str;
        this.OooO0O0 = i;
        this.OooO0o = z;
    }
}
