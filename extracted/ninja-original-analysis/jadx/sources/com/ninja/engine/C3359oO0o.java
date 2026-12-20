package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3359oO0o {
    public static final String OooO = "TransitionLayout";
    public boolean OooO00o;
    public String OooO0O0;
    public OooO00o OooO0OO;
    public int OooO0Oo;
    public String OooO0o;
    public float OooO0o0;
    public boolean OooO0oO;
    public int OooO0oo;

    /* JADX INFO: renamed from: com.ninja.engine.oO0o$OooO00o */
    public enum OooO00o {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE,
        REFERENCE_TYPE
    }

    public C3359oO0o(C3359oO0o c3359oO0o, Object obj) {
        this.OooO00o = false;
        this.OooO0O0 = c3359oO0o.OooO0O0;
        this.OooO0OO = c3359oO0o.OooO0OO;
        OooOOO0(obj);
    }

    public static int OooO00o(int i) {
        int i2 = (i & (~(i >> 31))) - 255;
        return (i2 & (i2 >> 31)) + 255;
    }

    public static int OooO0o(float f, float f2, float f3) {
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

    public void OooO(int i) {
        this.OooO0oo = i;
    }

    public boolean OooO0O0(C3359oO0o c3359oO0o) {
        OooO00o oooO00o;
        if (c3359oO0o == null || (oooO00o = this.OooO0OO) != c3359oO0o.OooO0OO) {
            return false;
        }
        switch (oooO00o) {
            case INT_TYPE:
            case REFERENCE_TYPE:
                return this.OooO0Oo == c3359oO0o.OooO0Oo;
            case FLOAT_TYPE:
                return this.OooO0o0 == c3359oO0o.OooO0o0;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                return this.OooO0oo == c3359oO0o.OooO0oo;
            case STRING_TYPE:
                return this.OooO0Oo == c3359oO0o.OooO0Oo;
            case BOOLEAN_TYPE:
                return this.OooO0oO == c3359oO0o.OooO0oO;
            case DIMENSION_TYPE:
                return this.OooO0o0 == c3359oO0o.OooO0o0;
            default:
                return false;
        }
    }

    public OooO00o OooO0OO() {
        return this.OooO0OO;
    }

    public float OooO0Oo() {
        switch (this.OooO0OO) {
            case INT_TYPE:
                return this.OooO0Oo;
            case FLOAT_TYPE:
                return this.OooO0o0;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case STRING_TYPE:
                throw new RuntimeException("Cannot interpolate String");
            case BOOLEAN_TYPE:
                return this.OooO0oO ? 1.0f : 0.0f;
            case DIMENSION_TYPE:
                return this.OooO0o0;
            default:
                return Float.NaN;
        }
    }

    public void OooO0o0(float[] fArr) {
        switch (this.OooO0OO) {
            case INT_TYPE:
                fArr[0] = this.OooO0Oo;
                return;
            case FLOAT_TYPE:
                fArr[0] = this.OooO0o0;
                return;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                int i = this.OooO0oo;
                int i2 = (i >> 24) & 255;
                float fPow = (float) Math.pow(((i >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((i >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((i & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i2 / 255.0f;
                return;
            case STRING_TYPE:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case BOOLEAN_TYPE:
                fArr[0] = this.OooO0oO ? 1.0f : 0.0f;
                return;
            case DIMENSION_TYPE:
                fArr[0] = this.OooO0o0;
                return;
            default:
                return;
        }
    }

    public boolean OooO0oO() {
        int iOrdinal = this.OooO0OO.ordinal();
        return (iOrdinal == 4 || iOrdinal == 5 || iOrdinal == 7) ? false : true;
    }

    public int OooO0oo() {
        int iOrdinal = this.OooO0OO.ordinal();
        return (iOrdinal == 2 || iOrdinal == 3) ? 4 : 1;
    }

    public void OooOO0(float f) {
        this.OooO0o0 = f;
    }

    public void OooOO0O(int i) {
        this.OooO0Oo = i;
    }

    public void OooOO0o(String str) {
        this.OooO0o = str;
    }

    public void OooOOO(float[] fArr) {
        float f;
        switch (this.OooO0OO) {
            case INT_TYPE:
            case REFERENCE_TYPE:
                this.OooO0Oo = (int) fArr[0];
                return;
            case FLOAT_TYPE:
                f = fArr[0];
                break;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                int iOooO0o = OooO0o(fArr[0], fArr[1], fArr[2]);
                this.OooO0oo = iOooO0o;
                this.OooO0oo = (OooO00o((int) (fArr[3] * 255.0f)) << 24) | (iOooO0o & C1864jG.OooOo);
                return;
            case STRING_TYPE:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case BOOLEAN_TYPE:
                this.OooO0oO = ((double) fArr[0]) > 0.5d;
                return;
            case DIMENSION_TYPE:
                f = fArr[0];
                break;
            default:
                return;
        }
        this.OooO0o0 = f;
    }

    public void OooOOO0(Object obj) {
        switch (this.OooO0OO) {
            case INT_TYPE:
            case REFERENCE_TYPE:
                this.OooO0Oo = ((Integer) obj).intValue();
                break;
            case FLOAT_TYPE:
            case DIMENSION_TYPE:
                this.OooO0o0 = ((Float) obj).floatValue();
                break;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                this.OooO0oo = ((Integer) obj).intValue();
                break;
            case STRING_TYPE:
                this.OooO0o = (String) obj;
                break;
            case BOOLEAN_TYPE:
                this.OooO0oO = ((Boolean) obj).booleanValue();
                break;
        }
    }

    public C3359oO0o(String str, OooO00o oooO00o) {
        this.OooO00o = false;
        this.OooO0O0 = str;
        this.OooO0OO = oooO00o;
    }

    public C3359oO0o(String str, OooO00o oooO00o, Object obj, boolean z) {
        this.OooO0O0 = str;
        this.OooO0OO = oooO00o;
        this.OooO00o = z;
        OooOOO0(obj);
    }
}
