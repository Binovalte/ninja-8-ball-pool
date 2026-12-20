package com.ninja.engine;

import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.o00oo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2543o00oo0 extends AbstractC3387oO0o0ooo {
    public static final int OooO = 3;
    public static final int OooO0oO = 1;
    public static final int OooO0oo = 2;
    public static final int OooOO0 = 4;
    public static final int OooOO0O = 5;
    public static final int OooOO0o = 0;
    public static final int OooOOO = 2;
    public static final int OooOOO0 = 1;
    public static final int OooOOOO = 3;
    public static final int OooOOOo = 4;
    public static final int OooOOo0 = 5;
    public final double[] OooO0Oo;
    public boolean OooO0o = true;
    public OooO00o[] OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.o00oo0$OooO00o */
    public static class OooO00o {
        public static final String OooOOoo = "Arc";
        public static final double OooOo0 = 0.001d;
        public static double[] OooOo00 = new double[91];
        public double OooO;
        public double[] OooO00o;
        public double OooO0O0;
        public double OooO0OO;
        public double OooO0Oo;
        public double OooO0o;
        public double OooO0o0;
        public double OooO0oO;
        public double OooO0oo;
        public double OooOO0;
        public double OooOO0O;
        public double OooOO0o;
        public double OooOOO;
        public double OooOOO0;
        public double OooOOOO;
        public double OooOOOo;
        public boolean OooOOo;
        public boolean OooOOo0;

        /* JADX WARN: Code duplicated, block: B:12:0x002e  */
        public OooO00o(int i, double d, double d2, double d3, double d4, double d5, double d6) {
            boolean z;
            this.OooOOo = false;
            double d7 = d5 - d3;
            double d8 = d6 - d4;
            if (i != 1) {
                if (i == 4) {
                    z = false;
                    if (d8 > 0.0d) {
                        z = true;
                    }
                } else if (i != 5) {
                    z = false;
                } else {
                    z = false;
                    if (d8 < 0.0d) {
                        z = true;
                    }
                }
                this.OooOOo0 = z;
            } else {
                this.OooOOo0 = true;
            }
            this.OooO0OO = d;
            this.OooO0Oo = d2;
            this.OooO = 1.0d / (d2 - d);
            if (3 == i) {
                this.OooOOo = true;
            }
            if (!this.OooOOo && Math.abs(d7) >= 0.001d && Math.abs(d8) >= 0.001d) {
                this.OooO00o = new double[101];
                boolean z2 = this.OooOOo0;
                this.OooOO0 = d7 * ((double) (z2 ? -1 : 1));
                this.OooOO0O = d8 * ((double) (z2 ? 1 : -1));
                this.OooOO0o = z2 ? d5 : d3;
                this.OooOOO0 = z2 ? d4 : d6;
                OooO00o(d3, d4, d5, d6);
                this.OooOOO = this.OooO0O0 * this.OooO;
                return;
            }
            this.OooOOo = true;
            this.OooO0o0 = d3;
            this.OooO0o = d5;
            this.OooO0oO = d4;
            this.OooO0oo = d6;
            double dHypot = Math.hypot(d8, d7);
            this.OooO0O0 = dHypot;
            this.OooOOO = dHypot * this.OooO;
            double d9 = this.OooO0Oo;
            double d10 = this.OooO0OO;
            this.OooOO0o = d7 / (d9 - d10);
            this.OooOOO0 = d8 / (d9 - d10);
        }

        public double OooO() {
            return this.OooOOO0 + (this.OooOO0O * this.OooOOOo);
        }

        public final void OooO00o(double d, double d2, double d3, double d4) {
            double dHypot;
            double d5 = d3 - d;
            double d6 = d2 - d4;
            int i = 0;
            double d7 = 0.0d;
            double d8 = 0.0d;
            double d9 = 0.0d;
            while (true) {
                double[] dArr = OooOo00;
                if (i >= dArr.length) {
                    break;
                }
                double d10 = d7;
                double radians = Math.toRadians((((double) i) * 90.0d) / ((double) (dArr.length - 1)));
                double dSin = Math.sin(radians) * d5;
                double dCos = Math.cos(radians) * d6;
                if (i > 0) {
                    dHypot = Math.hypot(dSin - d8, dCos - d9) + d10;
                    OooOo00[i] = dHypot;
                } else {
                    dHypot = d10;
                }
                i++;
                d9 = dCos;
                d7 = dHypot;
                d8 = dSin;
            }
            double d11 = d7;
            this.OooO0O0 = d11;
            int i2 = 0;
            while (true) {
                double[] dArr2 = OooOo00;
                if (i2 >= dArr2.length) {
                    break;
                }
                dArr2[i2] = dArr2[i2] / d11;
                i2++;
            }
            int i3 = 0;
            while (true) {
                double[] dArr3 = this.OooO00o;
                if (i3 >= dArr3.length) {
                    return;
                }
                double length = ((double) i3) / ((double) (dArr3.length - 1));
                int iBinarySearch = Arrays.binarySearch(OooOo00, length);
                if (iBinarySearch >= 0) {
                    this.OooO00o[i3] = ((double) iBinarySearch) / ((double) (OooOo00.length - 1));
                } else if (iBinarySearch == -1) {
                    this.OooO00o[i3] = 0.0d;
                } else {
                    int i4 = -iBinarySearch;
                    int i5 = i4 - 2;
                    double[] dArr4 = OooOo00;
                    double d12 = dArr4[i5];
                    this.OooO00o[i3] = (((double) i5) + ((length - d12) / (dArr4[i4 - 1] - d12))) / ((double) (dArr4.length - 1));
                }
                i3++;
            }
        }

        public double OooO0O0() {
            double d = this.OooOO0 * this.OooOOOo;
            double dHypot = this.OooOOO / Math.hypot(d, (-this.OooOO0O) * this.OooOOOO);
            if (this.OooOOo0) {
                d = -d;
            }
            return d * dHypot;
        }

        public double OooO0OO() {
            double d = this.OooOO0 * this.OooOOOo;
            double d2 = (-this.OooOO0O) * this.OooOOOO;
            double dHypot = this.OooOOO / Math.hypot(d, d2);
            return this.OooOOo0 ? (-d2) * dHypot : d2 * dHypot;
        }

        public double OooO0Oo(double d) {
            return this.OooOO0o;
        }

        public double OooO0o(double d) {
            double d2 = (d - this.OooO0OO) * this.OooO;
            double d3 = this.OooO0o0;
            return d3 + (d2 * (this.OooO0o - d3));
        }

        public double OooO0o0(double d) {
            return this.OooOOO0;
        }

        public double OooO0oO(double d) {
            double d2 = (d - this.OooO0OO) * this.OooO;
            double d3 = this.OooO0oO;
            return d3 + (d2 * (this.OooO0oo - d3));
        }

        public double OooO0oo() {
            return this.OooOO0o + (this.OooOO0 * this.OooOOOO);
        }

        public double OooOO0(double d) {
            if (d <= 0.0d) {
                return 0.0d;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.OooO00o;
            double length = d * ((double) (dArr.length - 1));
            int i = (int) length;
            double d2 = length - ((double) i);
            double d3 = dArr[i];
            return d3 + (d2 * (dArr[i + 1] - d3));
        }

        public void OooOO0O(double d) {
            double dOooOO0 = OooOO0((this.OooOOo0 ? this.OooO0Oo - d : d - this.OooO0OO) * this.OooO) * 1.5707963267948966d;
            this.OooOOOO = Math.sin(dOooOO0);
            this.OooOOOo = Math.cos(dOooOO0);
        }
    }

    public C2543o00oo0(int[] iArr, double[] dArr, double[][] dArr2) {
        this.OooO0Oo = dArr;
        this.OooO0o0 = new OooO00o[dArr.length - 1];
        int i = 0;
        int i2 = 1;
        int i3 = 1;
        while (true) {
            OooO00o[] oooO00oArr = this.OooO0o0;
            if (i >= oooO00oArr.length) {
                return;
            }
            int i4 = iArr[i];
            if (i4 == 0) {
                i3 = 3;
            } else if (i4 == 1) {
                i2 = 1;
                i3 = 1;
            } else if (i4 == 2) {
                i2 = 2;
                i3 = 2;
            } else if (i4 == 3) {
                i2 = i2 == 1 ? 2 : 1;
                i3 = i2;
            } else if (i4 == 4) {
                i3 = 4;
            } else if (i4 == 5) {
                i3 = 5;
            }
            double d = dArr[i];
            int i5 = i + 1;
            double d2 = dArr[i5];
            double[] dArr3 = dArr2[i];
            double d3 = dArr3[0];
            double d4 = dArr3[1];
            double[] dArr4 = dArr2[i5];
            oooO00oArr[i] = new OooO00o(i3, d, d2, d3, d4, dArr4[0], dArr4[1]);
            i = i5;
        }
    }

    @Override // com.ninja.engine.AbstractC3387oO0o0ooo
    public double OooO0OO(double d, int i) {
        double dOooO0oO;
        double dOooO0o0;
        double dOooO;
        double dOooO0OO;
        double dOooO0oO2;
        double dOooO0o1;
        int i2 = 0;
        if (this.OooO0o) {
            OooO00o[] oooO00oArr = this.OooO0o0;
            OooO00o oooO00o = oooO00oArr[0];
            double d2 = oooO00o.OooO0OO;
            if (d < d2) {
                double d3 = d - d2;
                if (oooO00o.OooOOo) {
                    if (i == 0) {
                        dOooO0oO2 = oooO00o.OooO0o(d2);
                        dOooO0o1 = this.OooO0o0[0].OooO0Oo(d2);
                    } else {
                        dOooO0oO2 = oooO00o.OooO0oO(d2);
                        dOooO0o1 = this.OooO0o0[0].OooO0o0(d2);
                    }
                    return dOooO0oO2 + (d3 * dOooO0o1);
                }
                oooO00o.OooOO0O(d2);
                if (i == 0) {
                    dOooO = this.OooO0o0[0].OooO0oo();
                    dOooO0OO = this.OooO0o0[0].OooO0O0();
                } else {
                    dOooO = this.OooO0o0[0].OooO();
                    dOooO0OO = this.OooO0o0[0].OooO0OO();
                }
                return dOooO + (d3 * dOooO0OO);
            }
            if (d > oooO00oArr[oooO00oArr.length - 1].OooO0Oo) {
                double d4 = oooO00oArr[oooO00oArr.length - 1].OooO0Oo;
                double d5 = d - d4;
                int length = oooO00oArr.length - 1;
                if (i == 0) {
                    dOooO0oO = oooO00oArr[length].OooO0o(d4);
                    dOooO0o0 = this.OooO0o0[length].OooO0Oo(d4);
                } else {
                    dOooO0oO = oooO00oArr[length].OooO0oO(d4);
                    dOooO0o0 = this.OooO0o0[length].OooO0o0(d4);
                }
                return dOooO0oO + (d5 * dOooO0o0);
            }
        } else {
            OooO00o[] oooO00oArr2 = this.OooO0o0;
            double d6 = oooO00oArr2[0].OooO0OO;
            if (d < d6) {
                d = d6;
            } else if (d > oooO00oArr2[oooO00oArr2.length - 1].OooO0Oo) {
                d = oooO00oArr2[oooO00oArr2.length - 1].OooO0Oo;
            }
        }
        while (true) {
            OooO00o[] oooO00oArr3 = this.OooO0o0;
            if (i2 >= oooO00oArr3.length) {
                return Double.NaN;
            }
            OooO00o oooO00o2 = oooO00oArr3[i2];
            if (d <= oooO00o2.OooO0Oo) {
                if (oooO00o2.OooOOo) {
                    return i == 0 ? oooO00o2.OooO0o(d) : oooO00o2.OooO0oO(d);
                }
                oooO00o2.OooOO0O(d);
                OooO00o[] oooO00oArr4 = this.OooO0o0;
                return i == 0 ? oooO00oArr4[i2].OooO0oo() : oooO00oArr4[i2].OooO();
            }
            i2++;
        }
    }

    @Override // com.ninja.engine.AbstractC3387oO0o0ooo
    public void OooO0Oo(double d, double[] dArr) {
        if (this.OooO0o) {
            OooO00o[] oooO00oArr = this.OooO0o0;
            OooO00o oooO00o = oooO00oArr[0];
            double d2 = oooO00o.OooO0OO;
            if (d < d2) {
                double d3 = d - d2;
                if (oooO00o.OooOOo) {
                    dArr[0] = oooO00o.OooO0o(d2) + (this.OooO0o0[0].OooO0Oo(d2) * d3);
                    dArr[1] = this.OooO0o0[0].OooO0oO(d2) + (d3 * this.OooO0o0[0].OooO0o0(d2));
                    return;
                } else {
                    oooO00o.OooOO0O(d2);
                    dArr[0] = this.OooO0o0[0].OooO0oo() + (this.OooO0o0[0].OooO0O0() * d3);
                    dArr[1] = this.OooO0o0[0].OooO() + (d3 * this.OooO0o0[0].OooO0OO());
                    return;
                }
            }
            if (d > oooO00oArr[oooO00oArr.length - 1].OooO0Oo) {
                double d4 = oooO00oArr[oooO00oArr.length - 1].OooO0Oo;
                double d5 = d - d4;
                int length = oooO00oArr.length - 1;
                OooO00o oooO00o2 = oooO00oArr[length];
                if (oooO00o2.OooOOo) {
                    dArr[0] = oooO00o2.OooO0o(d4) + (this.OooO0o0[length].OooO0Oo(d4) * d5);
                    dArr[1] = this.OooO0o0[length].OooO0oO(d4) + (d5 * this.OooO0o0[length].OooO0o0(d4));
                    return;
                } else {
                    oooO00o2.OooOO0O(d);
                    dArr[0] = this.OooO0o0[length].OooO0oo() + (this.OooO0o0[length].OooO0O0() * d5);
                    dArr[1] = this.OooO0o0[length].OooO() + (d5 * this.OooO0o0[length].OooO0OO());
                    return;
                }
            }
        } else {
            OooO00o[] oooO00oArr2 = this.OooO0o0;
            double d6 = oooO00oArr2[0].OooO0OO;
            if (d < d6) {
                d = d6;
            }
            if (d > oooO00oArr2[oooO00oArr2.length - 1].OooO0Oo) {
                d = oooO00oArr2[oooO00oArr2.length - 1].OooO0Oo;
            }
        }
        int i = 0;
        while (true) {
            OooO00o[] oooO00oArr3 = this.OooO0o0;
            if (i >= oooO00oArr3.length) {
                return;
            }
            OooO00o oooO00o3 = oooO00oArr3[i];
            if (d <= oooO00o3.OooO0Oo) {
                if (oooO00o3.OooOOo) {
                    dArr[0] = oooO00o3.OooO0o(d);
                    dArr[1] = this.OooO0o0[i].OooO0oO(d);
                    return;
                } else {
                    oooO00o3.OooOO0O(d);
                    dArr[0] = this.OooO0o0[i].OooO0oo();
                    dArr[1] = this.OooO0o0[i].OooO();
                    return;
                }
            }
            i++;
        }
    }

    @Override // com.ninja.engine.AbstractC3387oO0o0ooo
    public double OooO0o(double d, int i) {
        OooO00o[] oooO00oArr = this.OooO0o0;
        int i2 = 0;
        double d2 = oooO00oArr[0].OooO0OO;
        if (d < d2) {
            d = d2;
        }
        if (d > oooO00oArr[oooO00oArr.length - 1].OooO0Oo) {
            d = oooO00oArr[oooO00oArr.length - 1].OooO0Oo;
        }
        while (true) {
            OooO00o[] oooO00oArr2 = this.OooO0o0;
            if (i2 >= oooO00oArr2.length) {
                return Double.NaN;
            }
            OooO00o oooO00o = oooO00oArr2[i2];
            if (d <= oooO00o.OooO0Oo) {
                if (oooO00o.OooOOo) {
                    return i == 0 ? oooO00o.OooO0Oo(d) : oooO00o.OooO0o0(d);
                }
                oooO00o.OooOO0O(d);
                OooO00o[] oooO00oArr3 = this.OooO0o0;
                return i == 0 ? oooO00oArr3[i2].OooO0O0() : oooO00oArr3[i2].OooO0OO();
            }
            i2++;
        }
    }

    @Override // com.ninja.engine.AbstractC3387oO0o0ooo
    public void OooO0o0(double d, float[] fArr) {
        if (this.OooO0o) {
            OooO00o[] oooO00oArr = this.OooO0o0;
            OooO00o oooO00o = oooO00oArr[0];
            double d2 = oooO00o.OooO0OO;
            if (d < d2) {
                double d3 = d - d2;
                if (oooO00o.OooOOo) {
                    fArr[0] = (float) (oooO00o.OooO0o(d2) + (this.OooO0o0[0].OooO0Oo(d2) * d3));
                    fArr[1] = (float) (this.OooO0o0[0].OooO0oO(d2) + (d3 * this.OooO0o0[0].OooO0o0(d2)));
                    return;
                } else {
                    oooO00o.OooOO0O(d2);
                    fArr[0] = (float) (this.OooO0o0[0].OooO0oo() + (this.OooO0o0[0].OooO0O0() * d3));
                    fArr[1] = (float) (this.OooO0o0[0].OooO() + (d3 * this.OooO0o0[0].OooO0OO()));
                    return;
                }
            }
            if (d > oooO00oArr[oooO00oArr.length - 1].OooO0Oo) {
                double d4 = oooO00oArr[oooO00oArr.length - 1].OooO0Oo;
                double d5 = d - d4;
                int length = oooO00oArr.length - 1;
                OooO00o oooO00o2 = oooO00oArr[length];
                if (oooO00o2.OooOOo) {
                    fArr[0] = (float) (oooO00o2.OooO0o(d4) + (this.OooO0o0[length].OooO0Oo(d4) * d5));
                    fArr[1] = (float) (this.OooO0o0[length].OooO0oO(d4) + (d5 * this.OooO0o0[length].OooO0o0(d4)));
                    return;
                } else {
                    oooO00o2.OooOO0O(d);
                    fArr[0] = (float) this.OooO0o0[length].OooO0oo();
                    fArr[1] = (float) this.OooO0o0[length].OooO();
                    return;
                }
            }
        } else {
            OooO00o[] oooO00oArr2 = this.OooO0o0;
            double d6 = oooO00oArr2[0].OooO0OO;
            if (d < d6) {
                d = d6;
            } else if (d > oooO00oArr2[oooO00oArr2.length - 1].OooO0Oo) {
                d = oooO00oArr2[oooO00oArr2.length - 1].OooO0Oo;
            }
        }
        int i = 0;
        while (true) {
            OooO00o[] oooO00oArr3 = this.OooO0o0;
            if (i >= oooO00oArr3.length) {
                return;
            }
            OooO00o oooO00o3 = oooO00oArr3[i];
            if (d <= oooO00o3.OooO0Oo) {
                if (oooO00o3.OooOOo) {
                    fArr[0] = (float) oooO00o3.OooO0o(d);
                    fArr[1] = (float) this.OooO0o0[i].OooO0oO(d);
                    return;
                } else {
                    oooO00o3.OooOO0O(d);
                    fArr[0] = (float) this.OooO0o0[i].OooO0oo();
                    fArr[1] = (float) this.OooO0o0[i].OooO();
                    return;
                }
            }
            i++;
        }
    }

    @Override // com.ninja.engine.AbstractC3387oO0o0ooo
    public void OooO0oO(double d, double[] dArr) {
        OooO00o[] oooO00oArr = this.OooO0o0;
        double d2 = oooO00oArr[0].OooO0OO;
        if (d < d2) {
            d = d2;
        } else if (d > oooO00oArr[oooO00oArr.length - 1].OooO0Oo) {
            d = oooO00oArr[oooO00oArr.length - 1].OooO0Oo;
        }
        int i = 0;
        while (true) {
            OooO00o[] oooO00oArr2 = this.OooO0o0;
            if (i >= oooO00oArr2.length) {
                return;
            }
            OooO00o oooO00o = oooO00oArr2[i];
            if (d <= oooO00o.OooO0Oo) {
                if (oooO00o.OooOOo) {
                    dArr[0] = oooO00o.OooO0Oo(d);
                    dArr[1] = this.OooO0o0[i].OooO0o0(d);
                    return;
                } else {
                    oooO00o.OooOO0O(d);
                    dArr[0] = this.OooO0o0[i].OooO0O0();
                    dArr[1] = this.OooO0o0[i].OooO0OO();
                    return;
                }
            }
            i++;
        }
    }

    @Override // com.ninja.engine.AbstractC3387oO0o0ooo
    public double[] OooO0oo() {
        return this.OooO0Oo;
    }
}
