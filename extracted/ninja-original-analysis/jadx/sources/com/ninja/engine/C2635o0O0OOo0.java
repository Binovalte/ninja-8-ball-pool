package com.ninja.engine;

import com.app.framework.utils.ShellUtils;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ninja.engine.o0O0OOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2635o0O0OOo0 {
    public static final boolean OooOOoo = false;
    public static boolean OooOo = true;
    public static final boolean OooOo0 = false;
    public static final boolean OooOo00 = false;
    public static final boolean OooOo0O = false;
    public static boolean OooOo0o = false;
    public static boolean OooOoO = true;
    public static boolean OooOoO0 = true;
    public static boolean OooOoOO = true;
    public static C5450x6 OooOoo = null;
    public static boolean OooOoo0 = false;
    public static long OooOooO;
    public static long OooOooo;
    public OooO00o OooO0o0;
    public final C2872o0o0000 OooOOOO;
    public OooO00o OooOOo;
    public int OooO00o = 1000;
    public boolean OooO0O0 = false;
    public int OooO0OO = 0;
    public HashMap<String, C1371bu> OooO0Oo = null;
    public int OooO0o = 32;
    public int OooO0oO = 32;
    public boolean OooO = false;
    public boolean OooOO0 = false;
    public boolean[] OooOO0O = new boolean[32];
    public int OooOO0o = 1;
    public int OooOOO0 = 0;
    public int OooOOO = 32;
    public C1371bu[] OooOOOo = new C1371bu[1000];
    public int OooOOo0 = 0;
    public C2577o00ooooO[] OooO0oo = new C2577o00ooooO[32];

    /* JADX INFO: renamed from: com.ninja.engine.o0O0OOo0$OooO00o */
    public interface OooO00o {
        C1371bu OooO00o(C2635o0O0OOo0 c2635o0O0OOo0, boolean[] zArr);

        void OooO0O0(C2635o0O0OOo0 c2635o0O0OOo0);

        void OooO0OO(OooO00o oooO00o);

        void OooO0Oo(C1371bu c1371bu);

        void OooO0o(C2635o0O0OOo0 c2635o0O0OOo0, C1371bu c1371bu, boolean z);

        void OooO0o0(C2635o0O0OOo0 c2635o0O0OOo0, C2577o00ooooO c2577o00ooooO, boolean z);

        void clear();

        C1371bu getKey();

        boolean isEmpty();
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O0OOo0$OooO0O0 */
    public static class OooO0O0 extends C2577o00ooooO {
        public OooO0O0(C2872o0o0000 c2872o0o0000) {
            this.OooO0o0 = new C1439cu(this, c2872o0o0000);
        }
    }

    public C2635o0O0OOo0() {
        OoooOO0();
        C2872o0o0000 c2872o0o0000 = new C2872o0o0000();
        this.OooOOOO = c2872o0o0000;
        this.OooO0o0 = new C0623Hh(c2872o0o0000);
        this.OooOOo = OooOoo0 ? new OooO0O0(c2872o0o0000) : new C2577o00ooooO(c2872o0o0000);
    }

    public static C2577o00ooooO OooOo0(C2635o0O0OOo0 c2635o0O0OOo0, C1371bu c1371bu, C1371bu c1371bu2, float f) {
        return c2635o0O0OOo0.OooOo00().OooOOO0(c1371bu, c1371bu2, f);
    }

    public static C5450x6 Oooo0O0() {
        return OooOoo;
    }

    public void OooO(C1371bu c1371bu, C1371bu c1371bu2, int i, boolean z) {
        C2577o00ooooO c2577o00ooooOOooOo00 = OooOo00();
        C1371bu c1371buOooOo0O = OooOo0O();
        c1371buOooOo0O.OooOo0o = 0;
        c2577o00ooooOOooOo00.OooOo0(c1371bu, c1371bu2, c1371buOooOo0O, i);
        OooO0Oo(c2577o00ooooOOooOo00);
    }

    public final C1371bu OooO00o(C1371bu.OooO00o oooO00o, String str) {
        C1371bu c1371buOooO0O0 = this.OooOOOO.OooO0OO.OooO0O0();
        if (c1371buOooO0O0 == null) {
            c1371buOooO0O0 = new C1371bu(oooO00o, str);
        } else {
            c1371buOooO0O0.OooOO0o();
        }
        c1371buOooO0O0.OooOOOo(oooO00o, str);
        int i = this.OooOOo0;
        int i2 = this.OooO00o;
        if (i >= i2) {
            int i3 = i2 * 2;
            this.OooO00o = i3;
            this.OooOOOo = (C1371bu[]) Arrays.copyOf(this.OooOOOo, i3);
        }
        C1371bu[] c1371buArr = this.OooOOOo;
        int i4 = this.OooOOo0;
        this.OooOOo0 = i4 + 1;
        c1371buArr[i4] = c1371buOooO0O0;
        return c1371buOooO0O0;
    }

    public void OooO0O0(C3243oO00oOO0 c3243oO00oOO0, C3243oO00oOO0 c3243oO00oOO1, float f, int i) {
        C3801oOo00ooO.OooO00o oooO00o = C3801oOo00ooO.OooO00o.LEFT;
        C1371bu c1371buOooOOoo = OooOOoo(c3243oO00oOO0.OooOOo(oooO00o));
        C3801oOo00ooO.OooO00o oooO00o2 = C3801oOo00ooO.OooO00o.TOP;
        C1371bu c1371buOooOOoo2 = OooOOoo(c3243oO00oOO0.OooOOo(oooO00o2));
        C3801oOo00ooO.OooO00o oooO00o3 = C3801oOo00ooO.OooO00o.RIGHT;
        C1371bu c1371buOooOOoo3 = OooOOoo(c3243oO00oOO0.OooOOo(oooO00o3));
        C3801oOo00ooO.OooO00o oooO00o4 = C3801oOo00ooO.OooO00o.BOTTOM;
        C1371bu c1371buOooOOoo4 = OooOOoo(c3243oO00oOO0.OooOOo(oooO00o4));
        C1371bu c1371buOooOOoo5 = OooOOoo(c3243oO00oOO1.OooOOo(oooO00o));
        C1371bu c1371buOooOOoo6 = OooOOoo(c3243oO00oOO1.OooOOo(oooO00o2));
        C1371bu c1371buOooOOoo7 = OooOOoo(c3243oO00oOO1.OooOOo(oooO00o3));
        C1371bu c1371buOooOOoo8 = OooOOoo(c3243oO00oOO1.OooOOo(oooO00o4));
        C2577o00ooooO c2577o00ooooOOooOo00 = OooOo00();
        double d = f;
        double d2 = i;
        c2577o00ooooOOooOo00.OooOo0O(c1371buOooOOoo2, c1371buOooOOoo4, c1371buOooOOoo6, c1371buOooOOoo8, (float) (Math.sin(d) * d2));
        OooO0Oo(c2577o00ooooOOooOo00);
        C2577o00ooooO c2577o00ooooOOooOo01 = OooOo00();
        c2577o00ooooOOooOo01.OooOo0O(c1371buOooOOoo, c1371buOooOOoo3, c1371buOooOOoo5, c1371buOooOOoo7, (float) (Math.cos(d) * d2));
        OooO0Oo(c2577o00ooooOOooOo01);
    }

    public void OooO0OO(C1371bu c1371bu, C1371bu c1371bu2, int i, float f, C1371bu c1371bu3, C1371bu c1371bu4, int i2, int i3) {
        C2577o00ooooO c2577o00ooooOOooOo00 = OooOo00();
        c2577o00ooooOOooOo00.OooOO0O(c1371bu, c1371bu2, i, f, c1371bu3, c1371bu4, i2);
        if (i3 != 8) {
            c2577o00ooooOOooOo00.OooO0oO(this, i3);
        }
        OooO0Oo(c2577o00ooooOOooOo00);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0096  */
    public void OooO0Oo(C2577o00ooooO c2577o00ooooO) {
        C1371bu c1371buOooOoOO;
        if (c2577o00ooooO == null) {
            return;
        }
        C5450x6 c5450x6 = OooOoo;
        if (c5450x6 != null) {
            c5450x6.OooOO0++;
            if (c2577o00ooooO.OooO0o) {
                c5450x6.OooOO0O++;
            }
        }
        boolean z = true;
        if (this.OooOOO0 + 1 >= this.OooOOO || this.OooOO0o + 1 >= this.OooO0oO) {
            OoooO00();
        }
        boolean z2 = false;
        if (!c2577o00ooooO.OooO0o) {
            c2577o00ooooO.OooO0O0(this);
            if (c2577o00ooooO.isEmpty()) {
                return;
            }
            c2577o00ooooO.OooOo0o();
            if (c2577o00ooooO.OooO(this)) {
                C1371bu c1371buOooOOo = OooOOo();
                c2577o00ooooO.OooO00o = c1371buOooOOo;
                int i = this.OooOOO0;
                OooOO0o(c2577o00ooooO);
                if (this.OooOOO0 == i + 1) {
                    this.OooOOo.OooO0OO(c2577o00ooooO);
                    OoooO(this.OooOOo, true);
                    if (c1371buOooOOo.OooOo0O == -1) {
                        if (c2577o00ooooO.OooO00o == c1371buOooOOo && (c1371buOooOoOO = c2577o00ooooO.OooOoOO(c1371buOooOOo)) != null) {
                            C5450x6 c5450x7 = OooOoo;
                            if (c5450x7 != null) {
                                c5450x7.OooOOO++;
                            }
                            c2577o00ooooO.OooOoo(c1371buOooOoOO);
                        }
                        if (!c2577o00ooooO.OooO0o) {
                            c2577o00ooooO.OooO00o.OooOOo(this, c2577o00ooooO);
                        }
                        (OooOoo0 ? this.OooOOOO.OooO00o : this.OooOOOO.OooO0O0).OooO00o(c2577o00ooooO);
                        this.OooOOO0--;
                    }
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (!c2577o00ooooO.OooOo()) {
                return;
            } else {
                z2 = z;
            }
        }
        if (z2) {
            return;
        }
        OooOO0o(c2577o00ooooO);
    }

    public void OooO0o(C1371bu c1371bu, int i) {
        C2577o00ooooO c2577o00ooooOOooOo00;
        C5450x6 c5450x6 = OooOoo;
        if (c5450x6 != null) {
            c5450x6.OoooOO0++;
        }
        if (OooOo && c1371bu.OooOo0O == -1) {
            float f = i;
            c1371bu.OooOOO0(this, f);
            for (int i2 = 0; i2 < this.OooO0OO + 1; i2++) {
                C1371bu c1371bu2 = this.OooOOOO.OooO0Oo[i2];
                if (c1371bu2 != null && c1371bu2.Oooo000 && c1371bu2.Oooo00O == c1371bu.OooOo0) {
                    c1371bu2.OooOOO0(this, c1371bu2.Oooo00o + f);
                }
            }
            return;
        }
        int i3 = c1371bu.OooOo0O;
        if (i3 != -1) {
            C2577o00ooooO c2577o00ooooO = this.OooO0oo[i3];
            if (!c2577o00ooooO.OooO0o) {
                if (c2577o00ooooO.OooO0o0.OooO0Oo() == 0) {
                    c2577o00ooooO.OooO0o = true;
                } else {
                    c2577o00ooooOOooOo00 = OooOo00();
                    c2577o00ooooOOooOo00.OooOOo0(c1371bu, i);
                }
            }
            c2577o00ooooO.OooO0O0 = i;
            return;
        }
        c2577o00ooooOOooOo00 = OooOo00();
        c2577o00ooooOOooOo00.OooOO0o(c1371bu, i);
        OooO0Oo(c2577o00ooooOOooOo00);
    }

    public C2577o00ooooO OooO0o0(C1371bu c1371bu, C1371bu c1371bu2, int i, int i2) {
        C5450x6 c5450x6 = OooOoo;
        if (c5450x6 != null) {
            c5450x6.OoooOO0++;
        }
        if (OooOo && i2 == 8 && c1371bu2.OooOoO0 && c1371bu.OooOo0O == -1) {
            c1371bu.OooOOO0(this, c1371bu2.OooOo + i);
            return null;
        }
        C2577o00ooooO c2577o00ooooOOooOo00 = OooOo00();
        c2577o00ooooOOooOo00.OooOOo(c1371bu, c1371bu2, i);
        if (i2 != 8) {
            c2577o00ooooOOooOo00.OooO0oO(this, i2);
        }
        OooO0Oo(c2577o00ooooOOooOo00);
        return c2577o00ooooOOooOo00;
    }

    public void OooO0oO(C1371bu c1371bu, C1371bu c1371bu2, int i, boolean z) {
        C2577o00ooooO c2577o00ooooOOooOo00 = OooOo00();
        C1371bu c1371buOooOo0O = OooOo0O();
        c1371buOooOo0O.OooOo0o = 0;
        c2577o00ooooOOooOo00.OooOo00(c1371bu, c1371bu2, c1371buOooOo0O, i);
        OooO0Oo(c2577o00ooooOOooOo00);
    }

    public void OooO0oo(C1371bu c1371bu, C1371bu c1371bu2, int i, int i2) {
        C2577o00ooooO c2577o00ooooOOooOo00 = OooOo00();
        C1371bu c1371buOooOo0O = OooOo0O();
        c1371buOooOo0O.OooOo0o = 0;
        c2577o00ooooOOooOo00.OooOo00(c1371bu, c1371bu2, c1371buOooOo0O, i);
        if (i2 != 8) {
            OooOOO0(c2577o00ooooOOooOo00, (int) (c2577o00ooooOOooOo00.OooO0o0.OooOOO0(c1371buOooOo0O) * (-1.0f)), i2);
        }
        OooO0Oo(c2577o00ooooOOooOo00);
    }

    public void OooOO0(C1371bu c1371bu, C1371bu c1371bu2, int i, int i2) {
        C2577o00ooooO c2577o00ooooOOooOo00 = OooOo00();
        C1371bu c1371buOooOo0O = OooOo0O();
        c1371buOooOo0O.OooOo0o = 0;
        c2577o00ooooOOooOo00.OooOo0(c1371bu, c1371bu2, c1371buOooOo0O, i);
        if (i2 != 8) {
            OooOOO0(c2577o00ooooOOooOo00, (int) (c2577o00ooooOOooOo00.OooO0o0.OooOOO0(c1371buOooOo0O) * (-1.0f)), i2);
        }
        OooO0Oo(c2577o00ooooOOooOo00);
    }

    public void OooOO0O(C1371bu c1371bu, C1371bu c1371bu2, C1371bu c1371bu3, C1371bu c1371bu4, float f, int i) {
        C2577o00ooooO c2577o00ooooOOooOo00 = OooOo00();
        c2577o00ooooOOooOo00.OooOOO(c1371bu, c1371bu2, c1371bu3, c1371bu4, f);
        if (i != 8) {
            c2577o00ooooOOooOo00.OooO0oO(this, i);
        }
        OooO0Oo(c2577o00ooooOOooOo00);
    }

    public final void OooOO0o(C2577o00ooooO c2577o00ooooO) {
        int i;
        if (OooOoO0 && c2577o00ooooO.OooO0o) {
            c2577o00ooooO.OooO00o.OooOOO0(this, c2577o00ooooO.OooO0O0);
        } else {
            C2577o00ooooO[] c2577o00ooooOArr = this.OooO0oo;
            int i2 = this.OooOOO0;
            c2577o00ooooOArr[i2] = c2577o00ooooO;
            C1371bu c1371bu = c2577o00ooooO.OooO00o;
            c1371bu.OooOo0O = i2;
            this.OooOOO0 = i2 + 1;
            c1371bu.OooOOo(this, c2577o00ooooO);
        }
        if (OooOoO0 && this.OooO0O0) {
            int i3 = 0;
            while (i3 < this.OooOOO0) {
                if (this.OooO0oo[i3] == null) {
                    System.out.println("WTF");
                }
                C2577o00ooooO c2577o00ooooO2 = this.OooO0oo[i3];
                if (c2577o00ooooO2 != null && c2577o00ooooO2.OooO0o) {
                    c2577o00ooooO2.OooO00o.OooOOO0(this, c2577o00ooooO2.OooO0O0);
                    (OooOoo0 ? this.OooOOOO.OooO00o : this.OooOOOO.OooO0O0).OooO00o(c2577o00ooooO2);
                    this.OooO0oo[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.OooOOO0;
                        if (i4 >= i) {
                            break;
                        }
                        C2577o00ooooO[] c2577o00ooooOArr2 = this.OooO0oo;
                        int i6 = i4 - 1;
                        C2577o00ooooO c2577o00ooooO3 = c2577o00ooooOArr2[i4];
                        c2577o00ooooOArr2[i6] = c2577o00ooooO3;
                        C1371bu c1371bu2 = c2577o00ooooO3.OooO00o;
                        if (c1371bu2.OooOo0O == i4) {
                            c1371bu2.OooOo0O = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.OooO0oo[i5] = null;
                    }
                    this.OooOOO0 = i - 1;
                    i3--;
                }
                i3++;
            }
            this.OooO0O0 = false;
        }
    }

    public void OooOOO(C1371bu c1371bu, C1371bu c1371bu2, int i) {
        if (c1371bu.OooOo0O != -1 || i != 0) {
            OooO0o0(c1371bu, c1371bu2, i, 8);
            return;
        }
        if (c1371bu2.Oooo000) {
            c1371bu2 = this.OooOOOO.OooO0Oo[c1371bu2.Oooo00O];
        }
        if (c1371bu.Oooo000) {
            C1371bu c1371bu3 = this.OooOOOO.OooO0Oo[c1371bu.Oooo00O];
        } else {
            c1371bu.OooOOOO(this, c1371bu2, 0.0f);
        }
    }

    public void OooOOO0(C2577o00ooooO c2577o00ooooO, int i, int i2) {
        c2577o00ooooO.OooO0oo(OooOOo0(i2, null), i);
    }

    public final void OooOOOO() {
        int i;
        int i2 = 0;
        while (i2 < this.OooOOO0) {
            C2577o00ooooO c2577o00ooooO = this.OooO0oo[i2];
            if (c2577o00ooooO.OooO0o0.OooO0Oo() == 0) {
                c2577o00ooooO.OooO0o = true;
            }
            if (c2577o00ooooO.OooO0o) {
                C1371bu c1371bu = c2577o00ooooO.OooO00o;
                c1371bu.OooOo = c2577o00ooooO.OooO0O0;
                c1371bu.OooOO0O(c2577o00ooooO);
                int i3 = i2;
                while (true) {
                    i = this.OooOOO0;
                    if (i3 >= i - 1) {
                        break;
                    }
                    C2577o00ooooO[] c2577o00ooooOArr = this.OooO0oo;
                    int i4 = i3 + 1;
                    c2577o00ooooOArr[i3] = c2577o00ooooOArr[i4];
                    i3 = i4;
                }
                this.OooO0oo[i - 1] = null;
                this.OooOOO0 = i - 1;
                i2--;
                (OooOoo0 ? this.OooOOOO.OooO00o : this.OooOOOO.OooO0O0).OooO00o(c2577o00ooooO);
            }
            i2++;
        }
    }

    public final void OooOOOo() {
        for (int i = 0; i < this.OooOOO0; i++) {
            C2577o00ooooO c2577o00ooooO = this.OooO0oo[i];
            c2577o00ooooO.OooO00o.OooOo = c2577o00ooooO.OooO0O0;
        }
    }

    public C1371bu OooOOo() {
        C5450x6 c5450x6 = OooOoo;
        if (c5450x6 != null) {
            c5450x6.OooOOoo++;
        }
        if (this.OooOO0o + 1 >= this.OooO0oO) {
            OoooO00();
        }
        C1371bu c1371buOooO00o = OooO00o(C1371bu.OooO00o.SLACK, null);
        int i = this.OooO0OO + 1;
        this.OooO0OO = i;
        this.OooOO0o++;
        c1371buOooO00o.OooOo0 = i;
        this.OooOOOO.OooO0Oo[i] = c1371buOooO00o;
        return c1371buOooO00o;
    }

    public C1371bu OooOOo0(int i, String str) {
        C5450x6 c5450x6 = OooOoo;
        if (c5450x6 != null) {
            c5450x6.OooOOo0++;
        }
        if (this.OooOO0o + 1 >= this.OooO0oO) {
            OoooO00();
        }
        C1371bu c1371buOooO00o = OooO00o(C1371bu.OooO00o.ERROR, str);
        int i2 = this.OooO0OO + 1;
        this.OooO0OO = i2;
        this.OooOO0o++;
        c1371buOooO00o.OooOo0 = i2;
        c1371buOooO00o.OooOo0o = i;
        this.OooOOOO.OooO0Oo[i2] = c1371buOooO00o;
        this.OooO0o0.OooO0Oo(c1371buOooO00o);
        return c1371buOooO00o;
    }

    public C1371bu OooOOoo(Object obj) {
        C1371bu c1371buOooOO0 = null;
        if (obj == null) {
            return null;
        }
        if (this.OooOO0o + 1 >= this.OooO0oO) {
            OoooO00();
        }
        if (obj instanceof C3801oOo00ooO) {
            C3801oOo00ooO c3801oOo00ooO = (C3801oOo00ooO) obj;
            c1371buOooOO0 = c3801oOo00ooO.OooOO0();
            if (c1371buOooOO0 == null) {
                c3801oOo00ooO.OooOoO(this.OooOOOO);
                c1371buOooOO0 = c3801oOo00ooO.OooOO0();
            }
            int i = c1371buOooOO0.OooOo0;
            if (i == -1 || i > this.OooO0OO || this.OooOOOO.OooO0Oo[i] == null) {
                if (i != -1) {
                    c1371buOooOO0.OooOO0o();
                }
                int i2 = this.OooO0OO + 1;
                this.OooO0OO = i2;
                this.OooOO0o++;
                c1371buOooOO0.OooOo0 = i2;
                c1371buOooOO0.OooOoo0 = C1371bu.OooO00o.UNRESTRICTED;
                this.OooOOOO.OooO0Oo[i2] = c1371buOooOO0;
            }
        }
        return c1371buOooOO0;
    }

    public void OooOo() {
        OooOoO();
        String str = " num vars " + this.OooO0OO + ShellUtils.COMMAND_LINE_END;
        for (int i = 0; i < this.OooO0OO + 1; i++) {
            C1371bu c1371bu = this.OooOOOO.OooO0Oo[i];
            if (c1371bu != null && c1371bu.OooOoO0) {
                str = str + " $[" + i + "] => " + c1371bu + " = " + c1371bu.OooOo + ShellUtils.COMMAND_LINE_END;
            }
        }
        String str2 = str + ShellUtils.COMMAND_LINE_END;
        for (int i2 = 0; i2 < this.OooO0OO + 1; i2++) {
            C1371bu[] c1371buArr = this.OooOOOO.OooO0Oo;
            C1371bu c1371bu2 = c1371buArr[i2];
            if (c1371bu2 != null && c1371bu2.Oooo000) {
                str2 = str2 + " ~[" + i2 + "] => " + c1371bu2 + " = " + c1371buArr[c1371bu2.Oooo00O] + " + " + c1371bu2.Oooo00o + ShellUtils.COMMAND_LINE_END;
            }
        }
        String str3 = str2 + "\n\n #  ";
        for (int i3 = 0; i3 < this.OooOOO0; i3++) {
            str3 = (str3 + this.OooO0oo[i3].Oooo000()) + "\n #  ";
        }
        if (this.OooO0o0 != null) {
            str3 = str3 + "Goal: " + this.OooO0o0 + ShellUtils.COMMAND_LINE_END;
        }
        System.out.println(str3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f A[PHI: r0
      0x001f: PHI (r0v6 com.ninja.engine.o00ooooO) = (r0v4 com.ninja.engine.o00ooooO), (r0v11 com.ninja.engine.o00ooooO) binds: [B:9:0x002d, B:5:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    public C2577o00ooooO OooOo00() {
        C2577o00ooooO c2577o00ooooOOooO0O0;
        if (OooOoo0) {
            c2577o00ooooOOooO0O0 = this.OooOOOO.OooO00o.OooO0O0();
            if (c2577o00ooooOOooO0O0 == null) {
                c2577o00ooooOOooO0O0 = new OooO0O0(this.OooOOOO);
                OooOooo++;
            } else {
                c2577o00ooooOOooO0O0.OooOooO();
            }
        } else {
            c2577o00ooooOOooO0O0 = this.OooOOOO.OooO0O0.OooO0O0();
            if (c2577o00ooooOOooO0O0 == null) {
                c2577o00ooooOOooO0O0 = new C2577o00ooooO(this.OooOOOO);
                OooOooO++;
            } else {
                c2577o00ooooOOooO0O0.OooOooO();
            }
        }
        C1371bu.OooOO0();
        return c2577o00ooooOOooO0O0;
    }

    public C1371bu OooOo0O() {
        C5450x6 c5450x6 = OooOoo;
        if (c5450x6 != null) {
            c5450x6.OooOOo++;
        }
        if (this.OooOO0o + 1 >= this.OooO0oO) {
            OoooO00();
        }
        C1371bu c1371buOooO00o = OooO00o(C1371bu.OooO00o.SLACK, null);
        int i = this.OooO0OO + 1;
        this.OooO0OO = i;
        this.OooOO0o++;
        c1371buOooO00o.OooOo0 = i;
        this.OooOOOO.OooO0Oo[i] = c1371buOooO00o;
        return c1371buOooO00o;
    }

    public final C1371bu OooOo0o(String str, C1371bu.OooO00o oooO00o) {
        C5450x6 c5450x6 = OooOoo;
        if (c5450x6 != null) {
            c5450x6.OooOOOo++;
        }
        if (this.OooOO0o + 1 >= this.OooO0oO) {
            OoooO00();
        }
        C1371bu c1371buOooO00o = OooO00o(oooO00o, null);
        c1371buOooO00o.OooOOO(str);
        int i = this.OooO0OO + 1;
        this.OooO0OO = i;
        this.OooOO0o++;
        c1371buOooO00o.OooOo0 = i;
        if (this.OooO0Oo == null) {
            this.OooO0Oo = new HashMap<>();
        }
        this.OooO0Oo.put(str, c1371buOooO00o);
        this.OooOOOO.OooO0Oo[this.OooO0OO] = c1371buOooO00o;
        return c1371buOooO00o;
    }

    public final void OooOoO() {
        System.out.println("Display Rows (" + this.OooOOO0 + "x" + this.OooOO0o + ")\n");
    }

    public final void OooOoO0() {
        OooOoO();
        String str = "";
        for (int i = 0; i < this.OooOOO0; i++) {
            str = (str + this.OooO0oo[i]) + ShellUtils.COMMAND_LINE_END;
        }
        System.out.println(str + this.OooO0o0 + ShellUtils.COMMAND_LINE_END);
    }

    public void OooOoOO() {
        int iOooOooo = 0;
        for (int i = 0; i < this.OooO0o; i++) {
            C2577o00ooooO c2577o00ooooO = this.OooO0oo[i];
            if (c2577o00ooooO != null) {
                iOooOooo += c2577o00ooooO.OooOooo();
            }
        }
        int iOooOooo2 = 0;
        for (int i2 = 0; i2 < this.OooOOO0; i2++) {
            C2577o00ooooO c2577o00ooooO2 = this.OooO0oo[i2];
            if (c2577o00ooooO2 != null) {
                iOooOooo2 += c2577o00ooooO2.OooOooo();
            }
        }
        PrintStream printStream = System.out;
        StringBuilder sb = new StringBuilder();
        sb.append("Linear System -> Table size: ");
        sb.append(this.OooO0o);
        sb.append(" (");
        int i3 = this.OooO0o;
        sb.append(Oooo000(i3 * i3));
        sb.append(") -- row sizes: ");
        sb.append(Oooo000(iOooOooo));
        sb.append(", actual size: ");
        sb.append(Oooo000(iOooOooo2));
        sb.append(" rows: ");
        sb.append(this.OooOOO0);
        sb.append("/");
        sb.append(this.OooOOO);
        sb.append(" cols: ");
        sb.append(this.OooOO0o);
        sb.append("/");
        sb.append(this.OooO0oO);
        sb.append(" ");
        sb.append(0);
        sb.append(" occupied cells, ");
        sb.append(Oooo000(0));
        printStream.println(sb.toString());
    }

    public final int OooOoo(OooO00o oooO00o) throws Exception {
        for (int i = 0; i < this.OooOOO0; i++) {
            C2577o00ooooO c2577o00ooooO = this.OooO0oo[i];
            if (c2577o00ooooO.OooO00o.OooOoo0 != C1371bu.OooO00o.UNRESTRICTED && c2577o00ooooO.OooO0O0 < 0.0f) {
                boolean z = false;
                int i2 = 0;
                while (!z) {
                    C5450x6 c5450x6 = OooOoo;
                    if (c5450x6 != null) {
                        c5450x6.OooOOOO++;
                    }
                    i2++;
                    float f = Float.MAX_VALUE;
                    int i3 = 0;
                    int i4 = -1;
                    int i5 = -1;
                    int i6 = 0;
                    while (true) {
                        if (i3 >= this.OooOOO0) {
                            break;
                        }
                        C2577o00ooooO c2577o00ooooO2 = this.OooO0oo[i3];
                        if (c2577o00ooooO2.OooO00o.OooOoo0 != C1371bu.OooO00o.UNRESTRICTED && !c2577o00ooooO2.OooO0o && c2577o00ooooO2.OooO0O0 < 0.0f) {
                            int i7 = 9;
                            if (OooOoOO) {
                                int iOooO0Oo = c2577o00ooooO2.OooO0o0.OooO0Oo();
                                int i8 = 0;
                                while (i8 < iOooO0Oo) {
                                    C1371bu c1371buOooO = c2577o00ooooO2.OooO0o0.OooO(i8);
                                    float fOooOOO0 = c2577o00ooooO2.OooO0o0.OooOOO0(c1371buOooO);
                                    if (fOooOOO0 > 0.0f) {
                                        int i9 = 0;
                                        while (i9 < i7) {
                                            float f2 = c1371buOooO.OooOoO[i9] / fOooOOO0;
                                            if ((f2 < f && i9 == i6) || i9 > i6) {
                                                i6 = i9;
                                                i5 = c1371buOooO.OooOo0;
                                                i4 = i3;
                                                f = f2;
                                            }
                                            i9++;
                                            i7 = 9;
                                        }
                                    }
                                    i8++;
                                    i7 = 9;
                                }
                            } else {
                                for (int i10 = 1; i10 < this.OooOO0o; i10++) {
                                    C1371bu c1371bu = this.OooOOOO.OooO0Oo[i10];
                                    float fOooOOO1 = c2577o00ooooO2.OooO0o0.OooOOO0(c1371bu);
                                    if (fOooOOO1 > 0.0f) {
                                        for (int i11 = 0; i11 < 9; i11++) {
                                            float f3 = c1371bu.OooOoO[i11] / fOooOOO1;
                                            if ((f3 < f && i11 == i6) || i11 > i6) {
                                                i6 = i11;
                                                i4 = i3;
                                                i5 = i10;
                                                f = f3;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        i3++;
                    }
                    if (i4 != -1) {
                        C2577o00ooooO c2577o00ooooO3 = this.OooO0oo[i4];
                        c2577o00ooooO3.OooO00o.OooOo0O = -1;
                        C5450x6 c5450x7 = OooOoo;
                        if (c5450x7 != null) {
                            c5450x7.OooOOO++;
                        }
                        c2577o00ooooO3.OooOoo(this.OooOOOO.OooO0Oo[i5]);
                        C1371bu c1371bu2 = c2577o00ooooO3.OooO00o;
                        c1371bu2.OooOo0O = i4;
                        c1371bu2.OooOOo(this, c2577o00ooooO3);
                    } else {
                        z = true;
                    }
                    if (i2 > this.OooOO0o / 2) {
                        z = true;
                    }
                }
                return i2;
            }
        }
        return 0;
    }

    public void OooOoo0() {
        OooOoO();
        String str = "";
        for (int i = 0; i < this.OooOOO0; i++) {
            if (this.OooO0oo[i].OooO00o.OooOoo0 == C1371bu.OooO00o.UNRESTRICTED) {
                str = (str + this.OooO0oo[i].Oooo000()) + ShellUtils.COMMAND_LINE_END;
            }
        }
        System.out.println(str + this.OooO0o0 + ShellUtils.COMMAND_LINE_END);
    }

    public void OooOooO(C5450x6 c5450x6) {
        OooOoo = c5450x6;
    }

    public C2872o0o0000 OooOooo() {
        return this.OooOOOO;
    }

    public C1371bu Oooo(String str, C1371bu.OooO00o oooO00o) {
        if (this.OooO0Oo == null) {
            this.OooO0Oo = new HashMap<>();
        }
        C1371bu c1371bu = this.OooO0Oo.get(str);
        return c1371bu == null ? OooOo0o(str, oooO00o) : c1371bu;
    }

    public int Oooo0() {
        int iOooOooo = 0;
        for (int i = 0; i < this.OooOOO0; i++) {
            C2577o00ooooO c2577o00ooooO = this.OooO0oo[i];
            if (c2577o00ooooO != null) {
                iOooOooo += c2577o00ooooO.OooOooo();
            }
        }
        return iOooOooo;
    }

    public final String Oooo000(int i) {
        int i2 = i * 4;
        int i3 = i2 / 1024;
        int i4 = i3 / 1024;
        if (i4 > 0) {
            return "" + i4 + " Mb";
        }
        if (i3 > 0) {
            return "" + i3 + " Kb";
        }
        return "" + i2 + " bytes";
    }

    public final String Oooo00O(int i) {
        if (i == 1) {
            return "LOW";
        }
        if (i == 2) {
            return "MEDIUM";
        }
        if (i == 3) {
            return "HIGH";
        }
        if (i == 4) {
            return "HIGHEST";
        }
        if (i == 5) {
            return "EQUALITY";
        }
        if (i == 8) {
            return "FIXED";
        }
        return i == 6 ? "BARRIER" : "NONE";
    }

    public OooO00o Oooo00o() {
        return this.OooO0o0;
    }

    public int Oooo0OO() {
        return this.OooOOO0;
    }

    public int Oooo0o(Object obj) {
        C1371bu c1371buOooOO0 = ((C3801oOo00ooO) obj).OooOO0();
        if (c1371buOooOO0 != null) {
            return (int) (c1371buOooOO0.OooOo + 0.5f);
        }
        return 0;
    }

    public int Oooo0o0() {
        return this.OooO0OO;
    }

    public C2577o00ooooO Oooo0oO(int i) {
        return this.OooO0oo[i];
    }

    public float Oooo0oo(String str) {
        C1371bu c1371buOooo = Oooo(str, C1371bu.OooO00o.UNRESTRICTED);
        if (c1371buOooo == null) {
            return 0.0f;
        }
        return c1371buOooo.OooOo;
    }

    public final int OoooO(OooO00o oooO00o, boolean z) {
        C5450x6 c5450x6 = OooOoo;
        if (c5450x6 != null) {
            c5450x6.OooOO0o++;
        }
        for (int i = 0; i < this.OooOO0o; i++) {
            this.OooOO0O[i] = false;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            C5450x6 c5450x7 = OooOoo;
            if (c5450x7 != null) {
                c5450x7.OooOOO0++;
            }
            i2++;
            if (i2 >= this.OooOO0o * 2) {
                return i2;
            }
            if (oooO00o.getKey() != null) {
                this.OooOO0O[oooO00o.getKey().OooOo0] = true;
            }
            C1371bu c1371buOooO00o = oooO00o.OooO00o(this, this.OooOO0O);
            if (c1371buOooO00o != null) {
                boolean[] zArr = this.OooOO0O;
                int i3 = c1371buOooO00o.OooOo0;
                if (zArr[i3]) {
                    return i2;
                }
                zArr[i3] = true;
            }
            if (c1371buOooO00o != null) {
                float f = Float.MAX_VALUE;
                int i4 = -1;
                for (int i5 = 0; i5 < this.OooOOO0; i5++) {
                    C2577o00ooooO c2577o00ooooO = this.OooO0oo[i5];
                    if (c2577o00ooooO.OooO00o.OooOoo0 != C1371bu.OooO00o.UNRESTRICTED && !c2577o00ooooO.OooO0o && c2577o00ooooO.OooOoO0(c1371buOooO00o)) {
                        float fOooOOO0 = c2577o00ooooO.OooO0o0.OooOOO0(c1371buOooO00o);
                        if (fOooOOO0 < 0.0f) {
                            float f2 = (-c2577o00ooooO.OooO0O0) / fOooOOO0;
                            if (f2 < f) {
                                i4 = i5;
                                f = f2;
                            }
                        }
                    }
                }
                if (i4 > -1) {
                    C2577o00ooooO c2577o00ooooO2 = this.OooO0oo[i4];
                    c2577o00ooooO2.OooO00o.OooOo0O = -1;
                    C5450x6 c5450x8 = OooOoo;
                    if (c5450x8 != null) {
                        c5450x8.OooOOO++;
                    }
                    c2577o00ooooO2.OooOoo(c1371buOooO00o);
                    C1371bu c1371bu = c2577o00ooooO2.OooO00o;
                    c1371bu.OooOo0O = i4;
                    c1371bu.OooOOo(this, c2577o00ooooO2);
                }
            } else {
                z2 = true;
            }
        }
        return i2;
    }

    public void OoooO0() throws Exception {
        C5450x6 c5450x6 = OooOoo;
        if (c5450x6 != null) {
            c5450x6.OooO++;
        }
        if (this.OooO0o0.isEmpty()) {
            OooOOOo();
            return;
        }
        if (this.OooO || this.OooOO0) {
            C5450x6 c5450x7 = OooOoo;
            if (c5450x7 != null) {
                c5450x7.OooOo0O++;
            }
            for (int i = 0; i < this.OooOOO0; i++) {
                if (this.OooO0oo[i].OooO0o) {
                }
            }
            C5450x6 c5450x8 = OooOoo;
            if (c5450x8 != null) {
                c5450x8.OooOo0++;
            }
            OooOOOo();
            return;
        }
        OoooO0O(this.OooO0o0);
    }

    public final void OoooO00() {
        int i = this.OooO0o * 2;
        this.OooO0o = i;
        this.OooO0oo = (C2577o00ooooO[]) Arrays.copyOf(this.OooO0oo, i);
        C2872o0o0000 c2872o0o0000 = this.OooOOOO;
        c2872o0o0000.OooO0Oo = (C1371bu[]) Arrays.copyOf(c2872o0o0000.OooO0Oo, this.OooO0o);
        int i2 = this.OooO0o;
        this.OooOO0O = new boolean[i2];
        this.OooO0oO = i2;
        this.OooOOO = i2;
        C5450x6 c5450x6 = OooOoo;
        if (c5450x6 != null) {
            c5450x6.OooO0oo++;
            c5450x6.OooOo00 = Math.max(c5450x6.OooOo00, i2);
            C5450x6 c5450x7 = OooOoo;
            c5450x7.OooOooo = c5450x7.OooOo00;
        }
    }

    public void OoooO0O(OooO00o oooO00o) throws Exception {
        C5450x6 c5450x6 = OooOoo;
        if (c5450x6 != null) {
            c5450x6.OooOoO++;
            c5450x6.OooOoOO = Math.max(c5450x6.OooOoOO, this.OooOO0o);
            C5450x6 c5450x7 = OooOoo;
            c5450x7.OooOoo0 = Math.max(c5450x7.OooOoo0, this.OooOOO0);
        }
        OooOoo(oooO00o);
        OoooO(oooO00o, false);
        OooOOOo();
    }

    public final void OoooOO0() {
        int i = 0;
        if (OooOoo0) {
            while (i < this.OooOOO0) {
                C2577o00ooooO c2577o00ooooO = this.OooO0oo[i];
                if (c2577o00ooooO != null) {
                    this.OooOOOO.OooO00o.OooO00o(c2577o00ooooO);
                }
                this.OooO0oo[i] = null;
                i++;
            }
            return;
        }
        while (i < this.OooOOO0) {
            C2577o00ooooO c2577o00ooooO2 = this.OooO0oo[i];
            if (c2577o00ooooO2 != null) {
                this.OooOOOO.OooO0O0.OooO00o(c2577o00ooooO2);
            }
            this.OooO0oo[i] = null;
            i++;
        }
    }

    public void OoooOOO() {
        C2872o0o0000 c2872o0o0000;
        int i = 0;
        while (true) {
            c2872o0o0000 = this.OooOOOO;
            C1371bu[] c1371buArr = c2872o0o0000.OooO0Oo;
            if (i >= c1371buArr.length) {
                break;
            }
            C1371bu c1371bu = c1371buArr[i];
            if (c1371bu != null) {
                c1371bu.OooOO0o();
            }
            i++;
        }
        c2872o0o0000.OooO0OO.OooO0OO(this.OooOOOo, this.OooOOo0);
        this.OooOOo0 = 0;
        Arrays.fill(this.OooOOOO.OooO0Oo, (Object) null);
        HashMap<String, C1371bu> map = this.OooO0Oo;
        if (map != null) {
            map.clear();
        }
        this.OooO0OO = 0;
        this.OooO0o0.clear();
        this.OooOO0o = 1;
        for (int i2 = 0; i2 < this.OooOOO0; i2++) {
            C2577o00ooooO c2577o00ooooO = this.OooO0oo[i2];
            if (c2577o00ooooO != null) {
                c2577o00ooooO.OooO0OO = false;
            }
        }
        OoooOO0();
        this.OooOOO0 = 0;
        this.OooOOo = OooOoo0 ? new OooO0O0(this.OooOOOO) : new C2577o00ooooO(this.OooOOOO);
    }

    public void o000oOoO(C2577o00ooooO c2577o00ooooO) {
        C1371bu c1371bu;
        int i;
        if (!c2577o00ooooO.OooO0o || (c1371bu = c2577o00ooooO.OooO00o) == null) {
            return;
        }
        int i2 = c1371bu.OooOo0O;
        if (i2 != -1) {
            while (true) {
                i = this.OooOOO0;
                if (i2 >= i - 1) {
                    break;
                }
                C2577o00ooooO[] c2577o00ooooOArr = this.OooO0oo;
                int i3 = i2 + 1;
                C2577o00ooooO c2577o00ooooO2 = c2577o00ooooOArr[i3];
                C1371bu c1371bu2 = c2577o00ooooO2.OooO00o;
                if (c1371bu2.OooOo0O == i3) {
                    c1371bu2.OooOo0O = i2;
                }
                c2577o00ooooOArr[i2] = c2577o00ooooO2;
                i2 = i3;
            }
            this.OooOOO0 = i - 1;
        }
        C1371bu c1371bu3 = c2577o00ooooO.OooO00o;
        if (!c1371bu3.OooOoO0) {
            c1371bu3.OooOOO0(this, c2577o00ooooO.OooO0O0);
        }
        (OooOoo0 ? this.OooOOOO.OooO00o : this.OooOOOO.OooO0O0).OooO00o(c2577o00ooooO);
    }
}
