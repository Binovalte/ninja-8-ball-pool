package com.ninja.engine;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.oO0OoooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3353oO0OoooO {
    public static final C3353oO0OoooO Oooo0O0 = new C3353oO0OoooO(androidx.constraintlayout.widget.OooO0o.o000o00o);
    public static int Oooo0OO = Integer.MIN_VALUE;
    public static Map<OooO0OO, String> Oooo0o0;
    public final String OooO00o;
    public int OooOO0O;
    public int OooOO0o;
    public float OooOOO;
    public float OooOOO0;
    public String OooOOOO;
    public String OooOOOo;
    public float OooOOo;
    public int OooOOo0;
    public int OooOOoo;
    public OooO0OO OooOo;
    public float OooOo0;
    public int OooOo00;
    public float OooOo0O;
    public OooO0OO OooOo0o;
    public OooO0O0 OooOoO;
    public OooO0O0 OooOoO0;
    public int OooOoOO;
    public int OooOoo;
    public int OooOoo0;
    public int OooOooO;
    public float OooOooo;
    public boolean Oooo0;
    public float Oooo000;
    public String[] Oooo00O;
    public boolean Oooo00o;
    public String OooO0O0 = null;
    public String OooO0OO = null;
    public C3354OooO0Oo OooO0Oo = new C3354OooO0Oo(EnumC3355OooO0o0.LEFT);
    public C3354OooO0Oo OooO0o0 = new C3354OooO0Oo(EnumC3355OooO0o0.RIGHT);
    public C3356OooO0oO OooO0o = new C3356OooO0oO(EnumC3357OooO0oo.TOP);
    public C3356OooO0oO OooO0oO = new C3356OooO0oO(EnumC3357OooO0oo.BOTTOM);
    public C3354OooO0Oo OooO0oo = new C3354OooO0Oo(EnumC3355OooO0o0.START);
    public C3354OooO0Oo OooO = new C3354OooO0Oo(EnumC3355OooO0o0.END);
    public C3356OooO0oO OooOO0 = new C3356OooO0oO(EnumC3357OooO0oo.BASELINE);

    /* JADX INFO: renamed from: com.ninja.engine.oO0OoooO$OooO00o */
    public class OooO00o {
        public final OooO0o OooO00o;
        public int OooO0OO;
        public OooO00o OooO0O0 = null;
        public int OooO0Oo = Integer.MIN_VALUE;

        public OooO00o(OooO0o oooO0o) {
            this.OooO00o = oooO0o;
        }

        public void OooO00o(StringBuilder sb) {
            if (this.OooO0O0 != null) {
                sb.append(this.OooO00o.toString().toLowerCase());
                sb.append(":");
                sb.append(this);
                sb.append(",\n");
            }
        }

        public String OooO0O0() {
            return C3353oO0OoooO.this.OooO00o;
        }

        public C3353oO0OoooO OooO0OO() {
            return C3353oO0OoooO.this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("[");
            if (this.OooO0O0 != null) {
                sb.append("'");
                sb.append(this.OooO0O0.OooO0O0());
                sb.append("',");
                sb.append("'");
                sb.append(this.OooO0O0.OooO00o.toString().toLowerCase());
                sb.append("'");
            }
            if (this.OooO0OO != 0) {
                sb.append(",");
                sb.append(this.OooO0OO);
            }
            if (this.OooO0Oo != Integer.MIN_VALUE) {
                if (this.OooO0OO == 0) {
                    sb.append(",0,");
                } else {
                    sb.append(",");
                }
                sb.append(this.OooO0Oo);
            }
            sb.append("]");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0OoooO$OooO0O0 */
    public enum OooO0O0 {
        SPREAD,
        WRAP,
        PERCENT,
        RATIO,
        RESOLVED
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0OoooO$OooO0OO */
    public enum OooO0OO {
        SPREAD,
        SPREAD_INSIDE,
        PACKED
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0OoooO$OooO0Oo, reason: case insensitive filesystem */
    public class C3354OooO0Oo extends OooO00o {
        public C3354OooO0Oo(EnumC3355OooO0o0 enumC3355OooO0o0) {
            super(OooO0o.valueOf(enumC3355OooO0o0.name()));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0OoooO$OooO0o */
    public enum OooO0o {
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        START,
        END,
        BASELINE
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0OoooO$OooO0o0, reason: case insensitive filesystem */
    public enum EnumC3355OooO0o0 {
        LEFT,
        RIGHT,
        START,
        END
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0OoooO$OooO0oO, reason: case insensitive filesystem */
    public class C3356OooO0oO extends OooO00o {
        public C3356OooO0oO(EnumC3357OooO0oo enumC3357OooO0oo) {
            super(OooO0o.valueOf(enumC3357OooO0oo.name()));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0OoooO$OooO0oo, reason: case insensitive filesystem */
    public enum EnumC3357OooO0oo {
        TOP,
        BOTTOM,
        BASELINE
    }

    static {
        HashMap map = new HashMap();
        Oooo0o0 = map;
        map.put(OooO0OO.SPREAD, "spread");
        Oooo0o0.put(OooO0OO.SPREAD_INSIDE, "spread_inside");
        Oooo0o0.put(OooO0OO.PACKED, "packed");
    }

    public C3353oO0OoooO(String str) {
        int i = Oooo0OO;
        this.OooOO0O = i;
        this.OooOO0o = i;
        this.OooOOO0 = Float.NaN;
        this.OooOOO = Float.NaN;
        this.OooOOOO = null;
        this.OooOOOo = null;
        this.OooOOo0 = Integer.MIN_VALUE;
        this.OooOOo = Float.NaN;
        this.OooOOoo = Integer.MIN_VALUE;
        this.OooOo00 = Integer.MIN_VALUE;
        this.OooOo0 = Float.NaN;
        this.OooOo0O = Float.NaN;
        this.OooOo0o = null;
        this.OooOo = null;
        this.OooOoO0 = null;
        this.OooOoO = null;
        this.OooOoOO = i;
        this.OooOoo0 = i;
        this.OooOoo = i;
        this.OooOooO = i;
        this.OooOooo = Float.NaN;
        this.Oooo000 = Float.NaN;
        this.Oooo00O = null;
        this.Oooo00o = false;
        this.Oooo0 = false;
        this.OooO00o = str;
    }

    public String OooO() {
        return this.OooOOOO;
    }

    public void OooO0O0(StringBuilder sb, String str, float f) {
        if (Float.isNaN(f)) {
            return;
        }
        sb.append(str);
        sb.append(":");
        sb.append(f);
        sb.append(",\n");
    }

    public String OooO0OO(String[] strArr) {
        StringBuilder sb = new StringBuilder("[");
        int i = 0;
        while (i < strArr.length) {
            sb.append(i == 0 ? "'" : ",'");
            sb.append(strArr[i]);
            sb.append("'");
            i++;
        }
        sb.append("]");
        return sb.toString();
    }

    public C3356OooO0oO OooO0Oo() {
        return this.OooOO0;
    }

    public float OooO0o() {
        return this.OooOOo;
    }

    public C3356OooO0oO OooO0o0() {
        return this.OooO0oO;
    }

    public String OooO0oO() {
        return this.OooOOOo;
    }

    public int OooO0oo() {
        return this.OooOOo0;
    }

    public int OooOO0() {
        return this.OooOOoo;
    }

    public int OooOO0O() {
        return this.OooOo00;
    }

    public C3354OooO0Oo OooOO0o() {
        return this.OooO;
    }

    public OooO0O0 OooOOO() {
        return this.OooOoO;
    }

    public int OooOOO0() {
        return this.OooOO0o;
    }

    public int OooOOOO() {
        return this.OooOoo0;
    }

    public int OooOOOo() {
        return this.OooOooO;
    }

    public float OooOOo() {
        return this.OooOOO0;
    }

    public float OooOOo0() {
        return this.Oooo000;
    }

    public OooO0OO OooOOoo() {
        return this.OooOo0o;
    }

    public C3354OooO0Oo OooOo() {
        return this.OooO0oo;
    }

    public C3354OooO0Oo OooOo0() {
        return this.OooO0Oo;
    }

    public float OooOo00() {
        return this.OooOo0O;
    }

    public String[] OooOo0O() {
        return this.Oooo00O;
    }

    public C3354OooO0Oo OooOo0o() {
        return this.OooO0o0;
    }

    public float OooOoO() {
        return this.OooOOO;
    }

    public C3356OooO0oO OooOoO0() {
        return this.OooO0o;
    }

    public OooO0OO OooOoOO() {
        return this.OooOo;
    }

    public int OooOoo() {
        return this.OooOO0O;
    }

    public float OooOoo0() {
        return this.OooOo0;
    }

    public OooO0O0 OooOooO() {
        return this.OooOoO0;
    }

    public int OooOooo() {
        return this.OooOoOO;
    }

    public void Oooo(C3354OooO0Oo c3354OooO0Oo) {
        OoooO00(c3354OooO0Oo, 0);
    }

    public boolean Oooo0() {
        return this.Oooo00o;
    }

    public int Oooo000() {
        return this.OooOoo;
    }

    public float Oooo00O() {
        return this.OooOooo;
    }

    public boolean Oooo00o() {
        return this.Oooo0;
    }

    public void Oooo0O0(C3356OooO0oO c3356OooO0oO) {
        Oooo0OO(c3356OooO0oO, 0);
    }

    public void Oooo0OO(C3356OooO0oO c3356OooO0oO, int i) {
        Oooo0o0(c3356OooO0oO, i, Integer.MIN_VALUE);
    }

    public void Oooo0o(C3356OooO0oO c3356OooO0oO) {
        Oooo0oO(c3356OooO0oO, 0);
    }

    public void Oooo0o0(C3356OooO0oO c3356OooO0oO, int i, int i2) {
        C3356OooO0oO c3356OooO0oO2 = this.OooOO0;
        c3356OooO0oO2.OooO0O0 = c3356OooO0oO;
        c3356OooO0oO2.OooO0OO = i;
        c3356OooO0oO2.OooO0Oo = i2;
    }

    public void Oooo0oO(C3356OooO0oO c3356OooO0oO, int i) {
        Oooo0oo(c3356OooO0oO, i, Integer.MIN_VALUE);
    }

    public void Oooo0oo(C3356OooO0oO c3356OooO0oO, int i, int i2) {
        C3356OooO0oO c3356OooO0oO2 = this.OooO0oO;
        c3356OooO0oO2.OooO0O0 = c3356OooO0oO;
        c3356OooO0oO2.OooO0OO = i;
        c3356OooO0oO2.OooO0Oo = i2;
    }

    public void OoooO(C3354OooO0Oo c3354OooO0Oo, int i) {
        OoooOO0(c3354OooO0Oo, i, Integer.MIN_VALUE);
    }

    public void OoooO0(C3354OooO0Oo c3354OooO0Oo, int i, int i2) {
        C3354OooO0Oo c3354OooO0Oo2 = this.OooO;
        c3354OooO0Oo2.OooO0O0 = c3354OooO0Oo;
        c3354OooO0Oo2.OooO0OO = i;
        c3354OooO0Oo2.OooO0Oo = i2;
    }

    public void OoooO00(C3354OooO0Oo c3354OooO0Oo, int i) {
        OoooO0(c3354OooO0Oo, i, Integer.MIN_VALUE);
    }

    public void OoooO0O(C3354OooO0Oo c3354OooO0Oo) {
        OoooO(c3354OooO0Oo, 0);
    }

    public void OoooOO0(C3354OooO0Oo c3354OooO0Oo, int i, int i2) {
        C3354OooO0Oo c3354OooO0Oo2 = this.OooO0Oo;
        c3354OooO0Oo2.OooO0O0 = c3354OooO0Oo;
        c3354OooO0Oo2.OooO0OO = i;
        c3354OooO0Oo2.OooO0Oo = i2;
    }

    public void OoooOOO(C3354OooO0Oo c3354OooO0Oo, int i) {
        OoooOOo(c3354OooO0Oo, i, Integer.MIN_VALUE);
    }

    public void OoooOOo(C3354OooO0Oo c3354OooO0Oo, int i, int i2) {
        C3354OooO0Oo c3354OooO0Oo2 = this.OooO0o0;
        c3354OooO0Oo2.OooO0O0 = c3354OooO0Oo;
        c3354OooO0Oo2.OooO0OO = i;
        c3354OooO0Oo2.OooO0Oo = i2;
    }

    public void OoooOo0(C3354OooO0Oo c3354OooO0Oo) {
        OoooOoO(c3354OooO0Oo, 0);
    }

    public void OoooOoO(C3354OooO0Oo c3354OooO0Oo, int i) {
        OoooOoo(c3354OooO0Oo, i, Integer.MIN_VALUE);
    }

    public void OoooOoo(C3354OooO0Oo c3354OooO0Oo, int i, int i2) {
        C3354OooO0Oo c3354OooO0Oo2 = this.OooO0oo;
        c3354OooO0Oo2.OooO0O0 = c3354OooO0Oo;
        c3354OooO0Oo2.OooO0OO = i;
        c3354OooO0Oo2.OooO0Oo = i2;
    }

    public void Ooooo00(C3356OooO0oO c3356OooO0oO) {
        Ooooo0o(c3356OooO0oO, 0);
    }

    public void Ooooo0o(C3356OooO0oO c3356OooO0oO, int i) {
        OooooO0(c3356OooO0oO, i, Integer.MIN_VALUE);
    }

    public void OooooO0(C3356OooO0oO c3356OooO0oO, int i, int i2) {
        C3356OooO0oO c3356OooO0oO2 = this.OooO0o;
        c3356OooO0oO2.OooO0O0 = c3356OooO0oO;
        c3356OooO0oO2.OooO0OO = i;
        c3356OooO0oO2.OooO0Oo = i2;
    }

    public void OooooOO(float f) {
        this.OooOOo = f;
    }

    public void OooooOo(String str) {
        this.OooOOOo = str;
    }

    public void Oooooo(boolean z) {
        this.Oooo0 = z;
    }

    public void Oooooo0(int i) {
        this.OooOOo0 = i;
    }

    public void OoooooO(boolean z) {
        this.Oooo00o = z;
    }

    public void Ooooooo(String str) {
        this.OooOOOO = str;
    }

    public void o000OOo(float f) {
        this.OooOooo = f;
    }

    public void o000oOoO(C3354OooO0Oo c3354OooO0Oo) {
        OoooOOO(c3354OooO0Oo, 0);
    }

    public void o00O0O(int i) {
        this.OooOO0o = i;
    }

    public void o00Oo0(OooO0O0 oooO0O0) {
        this.OooOoO = oooO0O0;
    }

    public void o00Ooo(int i) {
        this.OooOoo0 = i;
    }

    public void o00o0O(int i) {
        this.OooOooO = i;
    }

    public void o00oO0O(float f) {
        this.OooOo0O = f;
    }

    public void o00oO0o(OooO0OO oooO0OO) {
        this.OooOo0o = oooO0OO;
    }

    public void o00ooo(float f) {
        this.Oooo000 = f;
    }

    public void o0O0O00(int i) {
        this.OooOoo = i;
    }

    public void o0OO00O(OooO0O0 oooO0O0) {
        this.OooOoO0 = oooO0O0;
    }

    public void o0OOO0o(float f) {
        this.OooOo0 = f;
    }

    public void o0Oo0oo(int i) {
        this.OooOO0O = i;
    }

    public void o0OoOo0(int i) {
        this.OooOOoo = i;
    }

    public void o0ooOO0(String[] strArr) {
        this.Oooo00O = strArr;
    }

    public void o0ooOOo(float f) {
        this.OooOOO = f;
    }

    public void o0ooOoO(OooO0OO oooO0OO) {
        this.OooOo = oooO0OO;
    }

    public void oo000o(float f) {
        this.OooOOO0 = f;
    }

    public void oo0o0Oo(int i) {
        this.OooOoOO = i;
    }

    public void ooOO(int i) {
        this.OooOo00 = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.OooO00o + ":{\n");
        this.OooO0Oo.OooO00o(sb);
        this.OooO0o0.OooO00o(sb);
        this.OooO0o.OooO00o(sb);
        this.OooO0oO.OooO00o(sb);
        this.OooO0oo.OooO00o(sb);
        this.OooO.OooO00o(sb);
        this.OooOO0.OooO00o(sb);
        if (this.OooOO0O != Oooo0OO) {
            sb.append("width:");
            sb.append(this.OooOO0O);
            sb.append(",\n");
        }
        if (this.OooOO0o != Oooo0OO) {
            sb.append("height:");
            sb.append(this.OooOO0o);
            sb.append(",\n");
        }
        OooO0O0(sb, "horizontalBias", this.OooOOO0);
        OooO0O0(sb, "verticalBias", this.OooOOO);
        if (this.OooOOOO != null) {
            sb.append("dimensionRatio:'");
            sb.append(this.OooOOOO);
            sb.append("',\n");
        }
        if (this.OooOOOo != null && (!Float.isNaN(this.OooOOo) || this.OooOOo0 != Integer.MIN_VALUE)) {
            sb.append("circular:['");
            sb.append(this.OooOOOo);
            sb.append("'");
            if (!Float.isNaN(this.OooOOo)) {
                sb.append(",");
                sb.append(this.OooOOo);
            }
            if (this.OooOOo0 != Integer.MIN_VALUE) {
                if (Float.isNaN(this.OooOOo)) {
                    sb.append(",0,");
                } else {
                    sb.append(",");
                }
                sb.append(this.OooOOo0);
            }
            sb.append("],\n");
        }
        OooO0O0(sb, "verticalWeight", this.OooOo0);
        OooO0O0(sb, "horizontalWeight", this.OooOo0O);
        if (this.OooOo0o != null) {
            sb.append("horizontalChainStyle:'");
            sb.append(Oooo0o0.get(this.OooOo0o));
            sb.append("',\n");
        }
        if (this.OooOo != null) {
            sb.append("verticalChainStyle:'");
            sb.append(Oooo0o0.get(this.OooOo));
            sb.append("',\n");
        }
        if (this.OooOoO0 != null) {
            int i = this.OooOoOO;
            int i2 = Oooo0OO;
            if (i == i2 && this.OooOoo == i2) {
                sb.append("width:'");
                sb.append(this.OooOoO0.toString().toLowerCase());
                sb.append("',\n");
            } else {
                sb.append("width:{value:'");
                sb.append(this.OooOoO0.toString().toLowerCase());
                sb.append("'");
                if (this.OooOoOO != Oooo0OO) {
                    sb.append(",max:");
                    sb.append(this.OooOoOO);
                }
                if (this.OooOoo != Oooo0OO) {
                    sb.append(",min:");
                    sb.append(this.OooOoo);
                }
                sb.append("},\n");
            }
        }
        if (this.OooOoO != null) {
            int i3 = this.OooOoo0;
            int i4 = Oooo0OO;
            if (i3 == i4 && this.OooOooO == i4) {
                sb.append("height:'");
                sb.append(this.OooOoO.toString().toLowerCase());
                sb.append("',\n");
            } else {
                sb.append("height:{value:'");
                sb.append(this.OooOoO.toString().toLowerCase());
                sb.append("'");
                if (this.OooOoo0 != Oooo0OO) {
                    sb.append(",max:");
                    sb.append(this.OooOoo0);
                }
                if (this.OooOooO != Oooo0OO) {
                    sb.append(",min:");
                    sb.append(this.OooOooO);
                }
                sb.append("},\n");
            }
        }
        if (!Double.isNaN(this.OooOooo)) {
            sb.append("width:'");
            sb.append((int) this.OooOooo);
            sb.append("%',\n");
        }
        if (!Double.isNaN(this.Oooo000)) {
            sb.append("height:'");
            sb.append((int) this.Oooo000);
            sb.append("%',\n");
        }
        if (this.Oooo00O != null) {
            sb.append("referenceIds:");
            sb.append(OooO0OO(this.Oooo00O));
            sb.append(",\n");
        }
        if (this.Oooo00o) {
            sb.append("constrainedWidth:");
            sb.append(this.Oooo00o);
            sb.append(",\n");
        }
        if (this.Oooo0) {
            sb.append("constrainedHeight:");
            sb.append(this.Oooo0);
            sb.append(",\n");
        }
        sb.append("},\n");
        return sb.toString();
    }
}
