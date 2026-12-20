package com.ninja.engine;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: renamed from: com.ninja.engine.bu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1371bu implements Comparable<C1371bu> {
    public static final int Oooo = 3;
    public static final boolean Oooo0O0 = false;
    public static final boolean Oooo0OO = false;
    public static final int Oooo0o = 0;
    public static final boolean Oooo0o0 = false;
    public static final int Oooo0oO = 1;
    public static final int Oooo0oo = 2;
    public static final int OoooO = 7;
    public static final int OoooO0 = 5;
    public static final int OoooO00 = 4;
    public static final int OoooO0O = 6;
    public static final int OoooOO0 = 8;
    public static int OoooOOO = 1;
    public static int OoooOOo = 1;
    public static int OoooOo0 = 1;
    public static int OoooOoO = 1;
    public static final int OoooOoo = 9;
    public static int o000oOoO = 1;
    public boolean OooOOoo;
    public float OooOo;
    public int OooOo0;
    public String OooOo00;
    public int OooOo0O;
    public int OooOo0o;
    public float[] OooOoO;
    public boolean OooOoO0;
    public float[] OooOoOO;
    public C2577o00ooooO[] OooOoo;
    public OooO00o OooOoo0;
    public int OooOooO;
    public int OooOooo;
    public HashSet<C2577o00ooooO> Oooo0;
    public boolean Oooo000;
    public int Oooo00O;
    public float Oooo00o;

    /* JADX INFO: renamed from: com.ninja.engine.bu$OooO00o */
    public enum OooO00o {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public C1371bu(OooO00o oooO00o, String str) {
        this.OooOo0 = -1;
        this.OooOo0O = -1;
        this.OooOo0o = 0;
        this.OooOoO0 = false;
        this.OooOoO = new float[9];
        this.OooOoOO = new float[9];
        this.OooOoo = new C2577o00ooooO[16];
        this.OooOooO = 0;
        this.OooOooo = 0;
        this.Oooo000 = false;
        this.Oooo00O = -1;
        this.Oooo00o = 0.0f;
        this.Oooo0 = null;
        this.OooOoo0 = oooO00o;
    }

    public static String OooO0oo(OooO00o oooO00o, String str) {
        StringBuilder sb;
        int i;
        if (str != null) {
            sb = new StringBuilder();
            sb.append(str);
            i = OoooOOO;
        } else {
            int iOrdinal = oooO00o.ordinal();
            if (iOrdinal == 0) {
                sb = new StringBuilder();
                sb.append("U");
                i = OoooOOo + 1;
                OoooOOo = i;
            } else if (iOrdinal == 1) {
                sb = new StringBuilder();
                sb.append("C");
                i = OoooOo0 + 1;
                OoooOo0 = i;
            } else if (iOrdinal == 2) {
                sb = new StringBuilder();
                sb.append(C3854oOoOOo0o.o00o0OoO);
                i = o000oOoO + 1;
                o000oOoO = i;
            } else if (iOrdinal == 3) {
                sb = new StringBuilder();
                sb.append("e");
                i = OoooOOO + 1;
                OoooOOO = i;
            } else {
                if (iOrdinal != 4) {
                    throw new AssertionError(oooO00o.name());
                }
                sb = new StringBuilder();
                sb.append(C3854oOoOOo0o.o00o0oO0);
                i = OoooOoO + 1;
                OoooOoO = i;
            }
        }
        sb.append(i);
        return sb.toString();
    }

    public static void OooOO0() {
        OoooOOO++;
    }

    public final void OooO0OO(C2577o00ooooO c2577o00ooooO) {
        int i = 0;
        while (true) {
            int i2 = this.OooOooO;
            if (i >= i2) {
                C2577o00ooooO[] c2577o00ooooOArr = this.OooOoo;
                if (i2 >= c2577o00ooooOArr.length) {
                    this.OooOoo = (C2577o00ooooO[]) Arrays.copyOf(c2577o00ooooOArr, c2577o00ooooOArr.length * 2);
                }
                C2577o00ooooO[] c2577o00ooooOArr2 = this.OooOoo;
                int i3 = this.OooOooO;
                c2577o00ooooOArr2[i3] = c2577o00ooooO;
                this.OooOooO = i3 + 1;
                return;
            }
            if (this.OooOoo[i] == c2577o00ooooO) {
                return;
            } else {
                i++;
            }
        }
    }

    public void OooO0Oo() {
        for (int i = 0; i < 9; i++) {
            this.OooOoO[i] = 0.0f;
        }
    }

    public String OooO0o() {
        return this.OooOo00;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
    public int compareTo(C1371bu c1371bu) {
        return this.OooOo0 - c1371bu.OooOo0;
    }

    public final void OooOO0O(C2577o00ooooO c2577o00ooooO) {
        int i = this.OooOooO;
        int i2 = 0;
        while (i2 < i) {
            if (this.OooOoo[i2] == c2577o00ooooO) {
                while (i2 < i - 1) {
                    C2577o00ooooO[] c2577o00ooooOArr = this.OooOoo;
                    int i3 = i2 + 1;
                    c2577o00ooooOArr[i2] = c2577o00ooooOArr[i3];
                    i2 = i3;
                }
                this.OooOooO--;
                return;
            }
            i2++;
        }
    }

    public void OooOO0o() {
        this.OooOo00 = null;
        this.OooOoo0 = OooO00o.UNKNOWN;
        this.OooOo0o = 0;
        this.OooOo0 = -1;
        this.OooOo0O = -1;
        this.OooOo = 0.0f;
        this.OooOoO0 = false;
        this.Oooo000 = false;
        this.Oooo00O = -1;
        this.Oooo00o = 0.0f;
        int i = this.OooOooO;
        for (int i2 = 0; i2 < i; i2++) {
            this.OooOoo[i2] = null;
        }
        this.OooOooO = 0;
        this.OooOooo = 0;
        this.OooOOoo = false;
        Arrays.fill(this.OooOoOO, 0.0f);
    }

    public void OooOOO(String str) {
        this.OooOo00 = str;
    }

    public void OooOOO0(C2635o0O0OOo0 c2635o0O0OOo0, float f) {
        this.OooOo = f;
        this.OooOoO0 = true;
        this.Oooo000 = false;
        this.Oooo00O = -1;
        this.Oooo00o = 0.0f;
        int i = this.OooOooO;
        this.OooOo0O = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.OooOoo[i2].OooO0o(c2635o0O0OOo0, this, false);
        }
        this.OooOooO = 0;
    }

    public void OooOOOO(C2635o0O0OOo0 c2635o0O0OOo0, C1371bu c1371bu, float f) {
        this.Oooo000 = true;
        this.Oooo00O = c1371bu.OooOo0;
        this.Oooo00o = f;
        int i = this.OooOooO;
        this.OooOo0O = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.OooOoo[i2].Oooo00O(c2635o0O0OOo0, this, false);
        }
        this.OooOooO = 0;
        c2635o0O0OOo0.OooOo();
    }

    public void OooOOOo(OooO00o oooO00o, String str) {
        this.OooOoo0 = oooO00o;
    }

    public final void OooOOo(C2635o0O0OOo0 c2635o0O0OOo0, C2577o00ooooO c2577o00ooooO) {
        int i = this.OooOooO;
        for (int i2 = 0; i2 < i; i2++) {
            this.OooOoo[i2].OooO0o0(c2635o0O0OOo0, c2577o00ooooO, false);
        }
        this.OooOooO = 0;
    }

    public String OooOOo0() {
        StringBuilder sb;
        String str;
        String string = this + "[";
        boolean z = false;
        boolean z2 = true;
        for (int i = 0; i < this.OooOoO.length; i++) {
            String str2 = string + this.OooOoO[i];
            float[] fArr = this.OooOoO;
            float f = fArr[i];
            if (f > 0.0f) {
                z = false;
            } else if (f < 0.0f) {
                z = true;
            }
            if (f != 0.0f) {
                z2 = false;
            }
            if (i < fArr.length - 1) {
                sb = new StringBuilder();
                sb.append(str2);
                str = ", ";
            } else {
                sb = new StringBuilder();
                sb.append(str2);
                str = "] ";
            }
            sb.append(str);
            string = sb.toString();
        }
        if (z) {
            string = string + " (-)";
        }
        if (!z2) {
            return string;
        }
        return string + " (*)";
    }

    public String toString() {
        StringBuilder sb;
        if (this.OooOo00 != null) {
            sb = new StringBuilder();
            sb.append("");
            sb.append(this.OooOo00);
        } else {
            sb = new StringBuilder();
            sb.append("");
            sb.append(this.OooOo0);
        }
        return sb.toString();
    }

    public C1371bu(String str, OooO00o oooO00o) {
        this.OooOo0 = -1;
        this.OooOo0O = -1;
        this.OooOo0o = 0;
        this.OooOoO0 = false;
        this.OooOoO = new float[9];
        this.OooOoOO = new float[9];
        this.OooOoo = new C2577o00ooooO[16];
        this.OooOooO = 0;
        this.OooOooo = 0;
        this.Oooo000 = false;
        this.Oooo00O = -1;
        this.Oooo00o = 0.0f;
        this.Oooo0 = null;
        this.OooOo00 = str;
        this.OooOoo0 = oooO00o;
    }
}
