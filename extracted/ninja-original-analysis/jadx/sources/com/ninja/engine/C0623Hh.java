package com.ninja.engine;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: com.ninja.engine.Hh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0623Hh extends C2577o00ooooO {
    public static final float OooOOOO = 1.0E-4f;
    public static final boolean OooOOOo = false;
    public static final int OooOOo0 = -1;
    public int OooO;
    public C1371bu[] OooOO0;
    public C1371bu[] OooOO0O;
    public int OooOO0o;
    public C2872o0o0000 OooOOO;
    public OooO0O0 OooOOO0;

    /* JADX INFO: renamed from: com.ninja.engine.Hh$OooO00o */
    public class OooO00o implements Comparator<C1371bu> {
        public OooO00o() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public int compare(C1371bu c1371bu, C1371bu c1371bu2) {
            return c1371bu.OooOo0 - c1371bu2.OooOo0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Hh$OooO0O0 */
    public class OooO0O0 {
        public C1371bu OooO00o;
        public C0623Hh OooO0O0;

        public OooO0O0(C0623Hh c0623Hh) {
            this.OooO0O0 = c0623Hh;
        }

        public void OooO00o(C1371bu c1371bu) {
            for (int i = 0; i < 9; i++) {
                float[] fArr = this.OooO00o.OooOoOO;
                float f = fArr[i] + c1371bu.OooOoOO[i];
                fArr[i] = f;
                if (Math.abs(f) < 1.0E-4f) {
                    this.OooO00o.OooOoOO[i] = 0.0f;
                }
            }
        }

        public boolean OooO0O0(C1371bu c1371bu, float f) {
            boolean z = true;
            if (!this.OooO00o.OooOOoo) {
                for (int i = 0; i < 9; i++) {
                    float f2 = c1371bu.OooOoOO[i];
                    if (f2 != 0.0f) {
                        float f3 = f2 * f;
                        if (Math.abs(f3) < 1.0E-4f) {
                            f3 = 0.0f;
                        }
                        this.OooO00o.OooOoOO[i] = f3;
                    } else {
                        this.OooO00o.OooOoOO[i] = 0.0f;
                    }
                }
                return true;
            }
            for (int i2 = 0; i2 < 9; i2++) {
                float[] fArr = this.OooO00o.OooOoOO;
                float f4 = fArr[i2] + (c1371bu.OooOoOO[i2] * f);
                fArr[i2] = f4;
                if (Math.abs(f4) < 1.0E-4f) {
                    this.OooO00o.OooOoOO[i2] = 0.0f;
                } else {
                    z = false;
                }
            }
            if (z) {
                C0623Hh.this.Oooo0O0(this.OooO00o);
            }
            return false;
        }

        public void OooO0OO(C1371bu c1371bu) {
            this.OooO00o = c1371bu;
        }

        public final boolean OooO0Oo() {
            for (int i = 8; i >= 0; i--) {
                float f = this.OooO00o.OooOoOO[i];
                if (f > 0.0f) {
                    return false;
                }
                if (f < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean OooO0o(C1371bu c1371bu) {
            for (int i = 8; i >= 0; i--) {
                float f = c1371bu.OooOoOO[i];
                float f2 = this.OooO00o.OooOoOO[i];
                if (f2 != f) {
                    return f2 < f;
                }
            }
            return false;
        }

        public final boolean OooO0o0() {
            for (int i = 0; i < 9; i++) {
                if (this.OooO00o.OooOoOO[i] != 0.0f) {
                    return false;
                }
            }
            return true;
        }

        public void OooO0oO() {
            Arrays.fill(this.OooO00o.OooOoOO, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.OooO00o != null) {
                for (int i = 0; i < 9; i++) {
                    str = str + this.OooO00o.OooOoOO[i] + " ";
                }
            }
            return str + "] " + this.OooO00o;
        }
    }

    public C0623Hh(C2872o0o0000 c2872o0o0000) {
        super(c2872o0o0000);
        this.OooO = 128;
        this.OooOO0 = new C1371bu[128];
        this.OooOO0O = new C1371bu[128];
        this.OooOO0o = 0;
        this.OooOOO0 = new OooO0O0(this);
        this.OooOOO = c2872o0o0000;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    @Override // com.ninja.engine.C2577o00ooooO, com.ninja.engine.C2635o0O0OOo0.OooO00o
    public C1371bu OooO00o(C2635o0O0OOo0 c2635o0O0OOo0, boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.OooOO0o; i2++) {
            C1371bu c1371bu = this.OooOO0[i2];
            if (!zArr[c1371bu.OooOo0]) {
                this.OooOOO0.OooO0OO(c1371bu);
                OooO0O0 oooO0O0 = this.OooOOO0;
                if (i == -1) {
                    if (oooO0O0.OooO0Oo()) {
                        i = i2;
                    }
                } else if (oooO0O0.OooO0o(this.OooOO0[i])) {
                    i = i2;
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.OooOO0[i];
    }

    @Override // com.ninja.engine.C2577o00ooooO, com.ninja.engine.C2635o0O0OOo0.OooO00o
    public void OooO0Oo(C1371bu c1371bu) {
        this.OooOOO0.OooO0OO(c1371bu);
        this.OooOOO0.OooO0oO();
        c1371bu.OooOoOO[c1371bu.OooOo0o] = 1.0f;
        Oooo0(c1371bu);
    }

    @Override // com.ninja.engine.C2577o00ooooO, com.ninja.engine.C2635o0O0OOo0.OooO00o
    public void OooO0o0(C2635o0O0OOo0 c2635o0O0OOo0, C2577o00ooooO c2577o00ooooO, boolean z) {
        C1371bu c1371bu = c2577o00ooooO.OooO00o;
        if (c1371bu == null) {
            return;
        }
        C2577o00ooooO.OooO00o oooO00o = c2577o00ooooO.OooO0o0;
        int iOooO0Oo = oooO00o.OooO0Oo();
        for (int i = 0; i < iOooO0Oo; i++) {
            C1371bu c1371buOooO = oooO00o.OooO(i);
            float fOooOO0o = oooO00o.OooOO0o(i);
            this.OooOOO0.OooO0OO(c1371buOooO);
            if (this.OooOOO0.OooO0O0(c1371bu, fOooOO0o)) {
                Oooo0(c1371buOooO);
            }
            this.OooO0O0 += c2577o00ooooO.OooO0O0 * fOooOO0o;
        }
        Oooo0O0(c1371bu);
    }

    public final void Oooo0(C1371bu c1371bu) {
        int i;
        int i2 = this.OooOO0o + 1;
        C1371bu[] c1371buArr = this.OooOO0;
        if (i2 > c1371buArr.length) {
            C1371bu[] c1371buArr2 = (C1371bu[]) Arrays.copyOf(c1371buArr, c1371buArr.length * 2);
            this.OooOO0 = c1371buArr2;
            this.OooOO0O = (C1371bu[]) Arrays.copyOf(c1371buArr2, c1371buArr2.length * 2);
        }
        C1371bu[] c1371buArr3 = this.OooOO0;
        int i3 = this.OooOO0o;
        c1371buArr3[i3] = c1371bu;
        int i4 = i3 + 1;
        this.OooOO0o = i4;
        if (i4 > 1 && c1371buArr3[i3].OooOo0 > c1371bu.OooOo0) {
            int i5 = 0;
            while (true) {
                i = this.OooOO0o;
                if (i5 >= i) {
                    break;
                }
                this.OooOO0O[i5] = this.OooOO0[i5];
                i5++;
            }
            Arrays.sort(this.OooOO0O, 0, i, new OooO00o());
            for (int i6 = 0; i6 < this.OooOO0o; i6++) {
                this.OooOO0[i6] = this.OooOO0O[i6];
            }
        }
        c1371bu.OooOOoo = true;
        c1371bu.OooO0OO(this);
    }

    public final void Oooo0O0(C1371bu c1371bu) {
        int i = 0;
        while (i < this.OooOO0o) {
            if (this.OooOO0[i] == c1371bu) {
                while (true) {
                    int i2 = this.OooOO0o;
                    if (i >= i2 - 1) {
                        this.OooOO0o = i2 - 1;
                        c1371bu.OooOOoo = false;
                        return;
                    } else {
                        C1371bu[] c1371buArr = this.OooOO0;
                        int i3 = i + 1;
                        c1371buArr[i] = c1371buArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // com.ninja.engine.C2577o00ooooO, com.ninja.engine.C2635o0O0OOo0.OooO00o
    public void clear() {
        this.OooOO0o = 0;
        this.OooO0O0 = 0.0f;
    }

    @Override // com.ninja.engine.C2577o00ooooO, com.ninja.engine.C2635o0O0OOo0.OooO00o
    public boolean isEmpty() {
        return this.OooOO0o == 0;
    }

    @Override // com.ninja.engine.C2577o00ooooO
    public String toString() {
        String str = " goal -> (" + this.OooO0O0 + ") : ";
        for (int i = 0; i < this.OooOO0o; i++) {
            this.OooOOO0.OooO0OO(this.OooOO0[i]);
            str = str + this.OooOOO0 + " ";
        }
        return str;
    }
}
