package com.ninja.engine;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ninja.engine.oO0OooOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3350oO0OooOo implements InterfaceC1831il {
    public Object OooO00o;
    public final C1510dv OooO0O0;
    public float Ooooo0o;
    public float OooooO0;
    public C3524oOO0oO0 OooooOo;
    public Object Oooooo;
    public C3524oOO0oO0 Oooooo0;
    public C3243oO00oOO0 OoooooO;
    public HashMap<String, Integer> Ooooooo;
    public HashMap<String, Float> o0OoOo0;
    public C1734hC ooOO;
    public String OooO0OO = null;
    public InterfaceC3903oOoo000 OooO0Oo = null;
    public int OooO0o0 = 0;
    public int OooO0o = 0;
    public float OooO0oO = -1.0f;
    public float OooO0oo = -1.0f;
    public float OooO = 0.5f;
    public float OooOO0 = 0.5f;
    public int OooOO0O = 0;
    public int OooOO0o = 0;
    public int OooOOO0 = 0;
    public int OooOOO = 0;
    public int OooOOOO = 0;
    public int OooOOOo = 0;
    public int OooOOo0 = 0;
    public int OooOOo = 0;
    public int OooOOoo = 0;
    public int OooOo00 = 0;
    public int OooOo0 = 0;
    public int OooOo0O = 0;
    public int OooOo0o = 0;
    public int OooOo = 0;
    public float OooOoO0 = Float.NaN;
    public float OooOoO = Float.NaN;
    public float OooOoOO = Float.NaN;
    public float OooOoo0 = Float.NaN;
    public float OooOoo = Float.NaN;
    public float OooOooO = Float.NaN;
    public float OooOooo = Float.NaN;
    public float Oooo000 = Float.NaN;
    public float Oooo00O = Float.NaN;
    public float Oooo00o = Float.NaN;
    public float Oooo0 = Float.NaN;
    public int Oooo0O0 = 0;
    public Object Oooo0OO = null;
    public Object Oooo0o0 = null;
    public Object Oooo0o = null;
    public Object Oooo0oO = null;
    public Object Oooo0oo = null;
    public Object Oooo = null;
    public Object OoooO00 = null;
    public Object OoooO0 = null;
    public Object OoooO0O = null;
    public Object OoooO = null;

    @InterfaceC0711Ka
    public Object OoooOO0 = null;
    public Object o000oOoO = null;
    public Object OoooOOO = null;

    @InterfaceC0711Ka
    public Object OoooOOo = null;
    public Object OoooOo0 = null;
    public Object OoooOoO = null;
    public Object OoooOoo = null;
    public Object Ooooo00 = null;
    public C1510dv.OooO0O0 OooooOO = null;

    /* JADX INFO: renamed from: com.ninja.engine.oO0OooOo$OooO00o */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[C1510dv.OooO0O0.values().length];
            OooO00o = iArr;
            try {
                iArr[C1510dv.OooO0O0.LEFT_TO_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[C1510dv.OooO0O0.LEFT_TO_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[C1510dv.OooO0O0.RIGHT_TO_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[C1510dv.OooO0O0.RIGHT_TO_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO00o[C1510dv.OooO0O0.START_TO_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                OooO00o[C1510dv.OooO0O0.START_TO_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                OooO00o[C1510dv.OooO0O0.END_TO_START.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                OooO00o[C1510dv.OooO0O0.END_TO_END.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                OooO00o[C1510dv.OooO0O0.TOP_TO_TOP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                OooO00o[C1510dv.OooO0O0.TOP_TO_BOTTOM.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                OooO00o[C1510dv.OooO0O0.TOP_TO_BASELINE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                OooO00o[C1510dv.OooO0O0.BOTTOM_TO_TOP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                OooO00o[C1510dv.OooO0O0.BOTTOM_TO_BOTTOM.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                OooO00o[C1510dv.OooO0O0.BOTTOM_TO_BASELINE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                OooO00o[C1510dv.OooO0O0.BASELINE_TO_BOTTOM.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                OooO00o[C1510dv.OooO0O0.BASELINE_TO_TOP.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                OooO00o[C1510dv.OooO0O0.BASELINE_TO_BASELINE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                OooO00o[C1510dv.OooO0O0.CIRCULAR_CONSTRAINT.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                OooO00o[C1510dv.OooO0O0.CENTER_HORIZONTALLY.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                OooO00o[C1510dv.OooO0O0.CENTER_VERTICALLY.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0OooOo$OooO0O0 */
    public interface OooO0O0 {
        C3350oO0OooOo OooO00o(C1510dv c1510dv);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0OooOo$OooO0OO */
    public static class OooO0OO extends Exception {
        public final ArrayList<String> OooOOoo;

        public OooO0OO(ArrayList<String> arrayList) {
            this.OooOOoo = arrayList;
        }

        public ArrayList<String> OooO00o() {
            return this.OooOOoo;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return toString();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "IncorrectConstraintException: " + this.OooOOoo.toString();
        }
    }

    public C3350oO0OooOo(C1510dv c1510dv) {
        Object obj = C3524oOO0oO0.OooOO0;
        this.OooooOo = C3524oOO0oO0.OooO0OO(obj);
        this.Oooooo0 = C3524oOO0oO0.OooO0OO(obj);
        this.Ooooooo = new HashMap<>();
        this.o0OoOo0 = new HashMap<>();
        this.ooOO = null;
        this.OooO0O0 = c1510dv;
    }

    public void OooO() {
        OooO0oo(this.OoooooO, this.Oooo0OO, C1510dv.OooO0O0.LEFT_TO_LEFT);
        OooO0oo(this.OoooooO, this.Oooo0o0, C1510dv.OooO0O0.LEFT_TO_RIGHT);
        OooO0oo(this.OoooooO, this.Oooo0o, C1510dv.OooO0O0.RIGHT_TO_LEFT);
        OooO0oo(this.OoooooO, this.Oooo0oO, C1510dv.OooO0O0.RIGHT_TO_RIGHT);
        OooO0oo(this.OoooooO, this.Oooo0oo, C1510dv.OooO0O0.START_TO_START);
        OooO0oo(this.OoooooO, this.Oooo, C1510dv.OooO0O0.START_TO_END);
        OooO0oo(this.OoooooO, this.OoooO00, C1510dv.OooO0O0.END_TO_START);
        OooO0oo(this.OoooooO, this.OoooO0, C1510dv.OooO0O0.END_TO_END);
        OooO0oo(this.OoooooO, this.OoooO0O, C1510dv.OooO0O0.TOP_TO_TOP);
        OooO0oo(this.OoooooO, this.OoooO, C1510dv.OooO0O0.TOP_TO_BOTTOM);
        OooO0oo(this.OoooooO, this.OoooOO0, C1510dv.OooO0O0.TOP_TO_BASELINE);
        OooO0oo(this.OoooooO, this.o000oOoO, C1510dv.OooO0O0.BOTTOM_TO_TOP);
        OooO0oo(this.OoooooO, this.OoooOOO, C1510dv.OooO0O0.BOTTOM_TO_BOTTOM);
        OooO0oo(this.OoooooO, this.OoooOOo, C1510dv.OooO0O0.BOTTOM_TO_BASELINE);
        OooO0oo(this.OoooooO, this.OoooOo0, C1510dv.OooO0O0.BASELINE_TO_BASELINE);
        OooO0oo(this.OoooooO, this.OoooOoO, C1510dv.OooO0O0.BASELINE_TO_TOP);
        OooO0oo(this.OoooooO, this.OoooOoo, C1510dv.OooO0O0.BASELINE_TO_BOTTOM);
        OooO0oo(this.OoooooO, this.Ooooo00, C1510dv.OooO0O0.CIRCULAR_CONSTRAINT);
    }

    @Override // com.ninja.engine.InterfaceC1831il
    public C3243oO00oOO0 OooO00o() {
        if (this.OoooooO == null) {
            C3243oO00oOO0 c3243oO00oOO0OooOoO = OooOoO();
            this.OoooooO = c3243oO00oOO0OooOoO;
            c3243oO00oOO0OooOoO.o0000oO0(this.Oooooo);
        }
        return this.OoooooO;
    }

    @Override // com.ninja.engine.InterfaceC1831il
    public void OooO0O0(Object obj) {
        this.OooO00o = obj;
    }

    @Override // com.ninja.engine.InterfaceC1831il
    public InterfaceC3903oOoo000 OooO0OO() {
        return this.OooO0Oo;
    }

    @Override // com.ninja.engine.InterfaceC1831il
    public void OooO0Oo(C3243oO00oOO0 c3243oO00oOO0) {
        if (c3243oO00oOO0 == null) {
            return;
        }
        this.OoooooO = c3243oO00oOO0;
        c3243oO00oOO0.o0000oO0(this.Oooooo);
    }

    public void OooO0o(String str, float f) {
        if (this.o0OoOo0 == null) {
            this.o0OoOo0 = new HashMap<>();
        }
        this.o0OoOo0.put(str, Float.valueOf(f));
    }

    public void OooO0o0(String str, int i) {
        this.Ooooooo.put(str, Integer.valueOf(i));
    }

    public C3350oO0OooOo OooO0oO(float f) {
        this.Oooo00O = f;
        return this;
    }

    public final void OooO0oo(C3243oO00oOO0 c3243oO00oOO0, Object obj, C1510dv.OooO0O0 oooO0O0) {
        C3801oOo00ooO.OooO00o oooO00o;
        C3801oOo00ooO c3801oOo00ooOOooOOo;
        C3801oOo00ooO c3801oOo00ooOOooOOo2;
        int i;
        int i2;
        C3801oOo00ooO.OooO00o oooO00o2;
        C3801oOo00ooO.OooO00o oooO00o3;
        C3801oOo00ooO.OooO00o oooO00o4;
        C3801oOo00ooO.OooO00o oooO00o5;
        C3801oOo00ooO.OooO00o oooO00o6;
        C3801oOo00ooO.OooO00o oooO00o7;
        int i3;
        int i4;
        C3801oOo00ooO.OooO00o oooO00o8;
        C3243oO00oOO0 c3243oO00oOO0OoooO0 = OoooO0(obj);
        if (c3243oO00oOO0OoooO0 == null) {
        }
        int[] iArr = OooO00o.OooO00o;
        int i5 = iArr[oooO0O0.ordinal()];
        switch (iArr[oooO0O0.ordinal()]) {
            case 1:
                oooO00o = C3801oOo00ooO.OooO00o.LEFT;
                c3801oOo00ooOOooOOo = c3243oO00oOO0.OooOOo(oooO00o);
                c3801oOo00ooOOooOOo2 = c3243oO00oOO0OoooO0.OooOOo(oooO00o);
                i = this.OooOO0O;
                i2 = this.OooOOo0;
                c3801oOo00ooOOooOOo.OooO0O0(c3801oOo00ooOOooOOo2, i, i2, false);
                break;
            case 2:
                c3801oOo00ooOOooOOo = c3243oO00oOO0.OooOOo(C3801oOo00ooO.OooO00o.LEFT);
                oooO00o = C3801oOo00ooO.OooO00o.RIGHT;
                c3801oOo00ooOOooOOo2 = c3243oO00oOO0OoooO0.OooOOo(oooO00o);
                i = this.OooOO0O;
                i2 = this.OooOOo0;
                c3801oOo00ooOOooOOo.OooO0O0(c3801oOo00ooOOooOOo2, i, i2, false);
                break;
            case 3:
                c3801oOo00ooOOooOOo = c3243oO00oOO0.OooOOo(C3801oOo00ooO.OooO00o.RIGHT);
                oooO00o2 = C3801oOo00ooO.OooO00o.LEFT;
                c3801oOo00ooOOooOOo2 = c3243oO00oOO0OoooO0.OooOOo(oooO00o2);
                i = this.OooOO0o;
                i2 = this.OooOOo;
                c3801oOo00ooOOooOOo.OooO0O0(c3801oOo00ooOOooOOo2, i, i2, false);
                break;
            case 4:
                oooO00o2 = C3801oOo00ooO.OooO00o.RIGHT;
                c3801oOo00ooOOooOOo = c3243oO00oOO0.OooOOo(oooO00o2);
                c3801oOo00ooOOooOOo2 = c3243oO00oOO0OoooO0.OooOOo(oooO00o2);
                i = this.OooOO0o;
                i2 = this.OooOOo;
                c3801oOo00ooOOooOOo.OooO0O0(c3801oOo00ooOOooOOo2, i, i2, false);
                break;
            case 5:
                oooO00o3 = C3801oOo00ooO.OooO00o.LEFT;
                c3801oOo00ooOOooOOo = c3243oO00oOO0.OooOOo(oooO00o3);
                c3801oOo00ooOOooOOo2 = c3243oO00oOO0OoooO0.OooOOo(oooO00o3);
                i = this.OooOOO0;
                i2 = this.OooOOoo;
                c3801oOo00ooOOooOOo.OooO0O0(c3801oOo00ooOOooOOo2, i, i2, false);
                break;
            case 6:
                c3801oOo00ooOOooOOo = c3243oO00oOO0.OooOOo(C3801oOo00ooO.OooO00o.LEFT);
                oooO00o3 = C3801oOo00ooO.OooO00o.RIGHT;
                c3801oOo00ooOOooOOo2 = c3243oO00oOO0OoooO0.OooOOo(oooO00o3);
                i = this.OooOOO0;
                i2 = this.OooOOoo;
                c3801oOo00ooOOooOOo.OooO0O0(c3801oOo00ooOOooOOo2, i, i2, false);
                break;
            case 7:
                c3801oOo00ooOOooOOo = c3243oO00oOO0.OooOOo(C3801oOo00ooO.OooO00o.RIGHT);
                oooO00o4 = C3801oOo00ooO.OooO00o.LEFT;
                c3801oOo00ooOOooOOo2 = c3243oO00oOO0OoooO0.OooOOo(oooO00o4);
                i = this.OooOOO;
                i2 = this.OooOo00;
                c3801oOo00ooOOooOOo.OooO0O0(c3801oOo00ooOOooOOo2, i, i2, false);
                break;
            case 8:
                oooO00o4 = C3801oOo00ooO.OooO00o.RIGHT;
                c3801oOo00ooOOooOOo = c3243oO00oOO0.OooOOo(oooO00o4);
                c3801oOo00ooOOooOOo2 = c3243oO00oOO0OoooO0.OooOOo(oooO00o4);
                i = this.OooOOO;
                i2 = this.OooOo00;
                c3801oOo00ooOOooOOo.OooO0O0(c3801oOo00ooOOooOOo2, i, i2, false);
                break;
            case 9:
                oooO00o5 = C3801oOo00ooO.OooO00o.TOP;
                c3801oOo00ooOOooOOo = c3243oO00oOO0.OooOOo(oooO00o5);
                c3801oOo00ooOOooOOo2 = c3243oO00oOO0OoooO0.OooOOo(oooO00o5);
                i = this.OooOOOO;
                i2 = this.OooOo0;
                c3801oOo00ooOOooOOo.OooO0O0(c3801oOo00ooOOooOOo2, i, i2, false);
                break;
            case 10:
                c3801oOo00ooOOooOOo = c3243oO00oOO0.OooOOo(C3801oOo00ooO.OooO00o.TOP);
                oooO00o5 = C3801oOo00ooO.OooO00o.BOTTOM;
                c3801oOo00ooOOooOOo2 = c3243oO00oOO0OoooO0.OooOOo(oooO00o5);
                i = this.OooOOOO;
                i2 = this.OooOo0;
                c3801oOo00ooOOooOOo.OooO0O0(c3801oOo00ooOOooOOo2, i, i2, false);
                break;
            case 11:
                oooO00o6 = C3801oOo00ooO.OooO00o.TOP;
                oooO00o7 = C3801oOo00ooO.OooO00o.BASELINE;
                i3 = this.OooOOOO;
                i4 = this.OooOo0;
                c3243oO00oOO0.o0ooOOo(oooO00o6, c3243oO00oOO0OoooO0, oooO00o7, i3, i4);
                break;
            case 12:
                c3801oOo00ooOOooOOo = c3243oO00oOO0.OooOOo(C3801oOo00ooO.OooO00o.BOTTOM);
                oooO00o8 = C3801oOo00ooO.OooO00o.TOP;
                c3801oOo00ooOOooOOo2 = c3243oO00oOO0OoooO0.OooOOo(oooO00o8);
                i = this.OooOOOo;
                i2 = this.OooOo0O;
                c3801oOo00ooOOooOOo.OooO0O0(c3801oOo00ooOOooOOo2, i, i2, false);
                break;
            case 13:
                oooO00o8 = C3801oOo00ooO.OooO00o.BOTTOM;
                c3801oOo00ooOOooOOo = c3243oO00oOO0.OooOOo(oooO00o8);
                c3801oOo00ooOOooOOo2 = c3243oO00oOO0OoooO0.OooOOo(oooO00o8);
                i = this.OooOOOo;
                i2 = this.OooOo0O;
                c3801oOo00ooOOooOOo.OooO0O0(c3801oOo00ooOOooOOo2, i, i2, false);
                break;
            case 14:
                oooO00o6 = C3801oOo00ooO.OooO00o.BOTTOM;
                oooO00o7 = C3801oOo00ooO.OooO00o.BASELINE;
                i3 = this.OooOOOo;
                i4 = this.OooOo0O;
                c3243oO00oOO0.o0ooOOo(oooO00o6, c3243oO00oOO0OoooO0, oooO00o7, i3, i4);
                break;
            case 15:
                oooO00o6 = C3801oOo00ooO.OooO00o.BASELINE;
                oooO00o7 = C3801oOo00ooO.OooO00o.BOTTOM;
                i3 = this.OooOo0o;
                i4 = this.OooOo;
                c3243oO00oOO0.o0ooOOo(oooO00o6, c3243oO00oOO0OoooO0, oooO00o7, i3, i4);
                break;
            case 16:
                oooO00o6 = C3801oOo00ooO.OooO00o.BASELINE;
                oooO00o7 = C3801oOo00ooO.OooO00o.TOP;
                i3 = this.OooOo0o;
                i4 = this.OooOo;
                c3243oO00oOO0.o0ooOOo(oooO00o6, c3243oO00oOO0OoooO0, oooO00o7, i3, i4);
                break;
            case 17:
                oooO00o7 = C3801oOo00ooO.OooO00o.BASELINE;
                i3 = this.OooOo0o;
                i4 = this.OooOo;
                oooO00o6 = oooO00o7;
                c3243oO00oOO0.o0ooOOo(oooO00o6, c3243oO00oOO0OoooO0, oooO00o7, i3, i4);
                break;
            case 18:
                c3243oO00oOO0.OooOOO0(c3243oO00oOO0OoooO0, this.Ooooo0o, (int) this.OooooO0);
                break;
        }
    }

    public C3350oO0OooOo OooOO0() {
        this.OooooOO = C1510dv.OooO0O0.BASELINE_TO_BASELINE;
        return this;
    }

    public C3350oO0OooOo OooOO0O(Object obj) {
        this.OooooOO = C1510dv.OooO0O0.BASELINE_TO_BASELINE;
        this.OoooOo0 = obj;
        return this;
    }

    public C3350oO0OooOo OooOO0o(Object obj) {
        this.OooooOO = C1510dv.OooO0O0.BASELINE_TO_BOTTOM;
        this.OoooOoo = obj;
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0019  */
    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    public C3350oO0OooOo OooOOO(float f) {
        C1510dv.OooO0O0 oooO0O0 = this.OooooOO;
        if (oooO0O0 == null) {
            return this;
        }
        int i = OooO00o.OooO00o[oooO0O0.ordinal()];
        if (i == 19) {
            this.OooO = f;
        } else if (i != 20) {
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    this.OooO = f;
                    break;
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                    this.OooOO0 = f;
                    break;
            }
        } else {
            this.OooOO0 = f;
        }
        return this;
    }

    public C3350oO0OooOo OooOOO0(Object obj) {
        this.OooooOO = C1510dv.OooO0O0.BASELINE_TO_TOP;
        this.OoooOoO = obj;
        return this;
    }

    public C3350oO0OooOo OooOOOO() {
        this.OooooOO = this.o000oOoO != null ? C1510dv.OooO0O0.BOTTOM_TO_TOP : C1510dv.OooO0O0.BOTTOM_TO_BOTTOM;
        return this;
    }

    public C3350oO0OooOo OooOOOo(Object obj) {
        this.OooooOO = C1510dv.OooO0O0.BOTTOM_TO_BASELINE;
        this.OoooOOo = obj;
        return this;
    }

    public C3350oO0OooOo OooOOo(Object obj) {
        this.OooooOO = C1510dv.OooO0O0.BOTTOM_TO_TOP;
        this.o000oOoO = obj;
        return this;
    }

    public C3350oO0OooOo OooOOo0(Object obj) {
        this.OooooOO = C1510dv.OooO0O0.BOTTOM_TO_BOTTOM;
        this.OoooOOO = obj;
        return this;
    }

    public C3350oO0OooOo OooOOoo(Object obj) {
        Object objOooOooo = OooOooo(obj);
        this.Oooo0oo = objOooOooo;
        this.OoooO0 = objOooOooo;
        this.OooooOO = C1510dv.OooO0O0.CENTER_HORIZONTALLY;
        this.OooO = 0.5f;
        return this;
    }

    public C3350oO0OooOo OooOo() {
        o0O0O00().OooOo0O();
        OooOoo0().OooOo0O();
        Ooooo00().OooOo0O();
        o0OoOo0().OooOo0O();
        return this;
    }

    public C3350oO0OooOo OooOo0(Object obj, float f, float f2) {
        this.Ooooo00 = OooOooo(obj);
        this.Ooooo0o = f;
        this.OooooO0 = f2;
        this.OooooOO = C1510dv.OooO0O0.CIRCULAR_CONSTRAINT;
        return this;
    }

    public C3350oO0OooOo OooOo00(Object obj) {
        Object objOooOooo = OooOooo(obj);
        this.OoooO0O = objOooOooo;
        this.OoooOOO = objOooOooo;
        this.OooooOO = C1510dv.OooO0O0.CENTER_VERTICALLY;
        this.OooOO0 = 0.5f;
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public C3350oO0OooOo OooOo0O() {
        C1510dv.OooO0O0 oooO0O0 = this.OooooOO;
        if (oooO0O0 != null) {
            switch (OooO00o.OooO00o[oooO0O0.ordinal()]) {
                case 1:
                case 2:
                    this.Oooo0OO = null;
                    this.Oooo0o0 = null;
                    this.OooOO0O = 0;
                    this.OooOOo0 = 0;
                    break;
                case 3:
                case 4:
                    this.Oooo0o = null;
                    this.Oooo0oO = null;
                    this.OooOO0o = 0;
                    this.OooOOo = 0;
                    break;
                case 5:
                case 6:
                    this.Oooo0oo = null;
                    this.Oooo = null;
                    this.OooOOO0 = 0;
                    this.OooOOoo = 0;
                    break;
                case 7:
                case 8:
                    this.OoooO00 = null;
                    this.OoooO0 = null;
                    this.OooOOO = 0;
                    this.OooOo00 = 0;
                    break;
                case 9:
                case 10:
                case 11:
                    this.OoooO0O = null;
                    this.OoooO = null;
                    this.OoooOO0 = null;
                    this.OooOOOO = 0;
                    this.OooOo0 = 0;
                    break;
                case 12:
                case 13:
                case 14:
                    this.o000oOoO = null;
                    this.OoooOOO = null;
                    this.OoooOOo = null;
                    this.OooOOOo = 0;
                    this.OooOo0O = 0;
                    break;
                case 17:
                    this.OoooOo0 = null;
                    break;
                case 18:
                    this.Ooooo00 = null;
                    break;
            }
        } else {
            OooOo0o();
        }
        return this;
    }

    public C3350oO0OooOo OooOo0o() {
        this.Oooo0OO = null;
        this.Oooo0o0 = null;
        this.OooOO0O = 0;
        this.Oooo0o = null;
        this.Oooo0oO = null;
        this.OooOO0o = 0;
        this.Oooo0oo = null;
        this.Oooo = null;
        this.OooOOO0 = 0;
        this.OoooO00 = null;
        this.OoooO0 = null;
        this.OooOOO = 0;
        this.OoooO0O = null;
        this.OoooO = null;
        this.OooOOOO = 0;
        this.o000oOoO = null;
        this.OoooOOO = null;
        this.OooOOOo = 0;
        this.OoooOo0 = null;
        this.Ooooo00 = null;
        this.OooO = 0.5f;
        this.OooOO0 = 0.5f;
        this.OooOOo0 = 0;
        this.OooOOo = 0;
        this.OooOOoo = 0;
        this.OooOo00 = 0;
        this.OooOo0 = 0;
        this.OooOo0O = 0;
        return this;
    }

    public C3243oO00oOO0 OooOoO() {
        return new C3243oO00oOO0(OoooOo0().OooOOO(), Oooo00O().OooOOO());
    }

    public C3350oO0OooOo OooOoO0() {
        o000000O().OooOo0O();
        OooOO0().OooOo0O();
        OooOOOO().OooOo0O();
        return this;
    }

    public final void OooOoOO() {
        this.Oooo0OO = OooOooo(this.Oooo0OO);
        this.Oooo0o0 = OooOooo(this.Oooo0o0);
        this.Oooo0o = OooOooo(this.Oooo0o);
        this.Oooo0oO = OooOooo(this.Oooo0oO);
        this.Oooo0oo = OooOooo(this.Oooo0oo);
        this.Oooo = OooOooo(this.Oooo);
        this.OoooO00 = OooOooo(this.OoooO00);
        this.OoooO0 = OooOooo(this.OoooO0);
        this.OoooO0O = OooOooo(this.OoooO0O);
        this.OoooO = OooOooo(this.OoooO);
        this.o000oOoO = OooOooo(this.o000oOoO);
        this.OoooOOO = OooOooo(this.OoooOOO);
        this.OoooOo0 = OooOooo(this.OoooOo0);
        this.OoooOoO = OooOooo(this.OoooOoO);
        this.OoooOoo = OooOooo(this.OoooOoo);
    }

    public C3350oO0OooOo OooOoo(Object obj) {
        this.OooooOO = C1510dv.OooO0O0.END_TO_END;
        this.OoooO0 = obj;
        return this;
    }

    public C3350oO0OooOo OooOoo0() {
        this.OooooOO = this.OoooO00 != null ? C1510dv.OooO0O0.END_TO_START : C1510dv.OooO0O0.END_TO_END;
        return this;
    }

    public C3350oO0OooOo OooOooO(Object obj) {
        this.OooooOO = C1510dv.OooO0O0.END_TO_START;
        this.OoooO00 = obj;
        return this;
    }

    public final Object OooOooo(Object obj) {
        if (obj == null) {
            return null;
        }
        return !(obj instanceof C3350oO0OooOo) ? this.OooO0O0.OooOoo(obj) : obj;
    }

    public float Oooo() {
        return this.Oooo0;
    }

    public float Oooo0() {
        return this.OooO0oO;
    }

    public float Oooo000() {
        return this.Oooo00O;
    }

    public C3524oOO0oO0 Oooo00O() {
        return this.Oooooo0;
    }

    public int Oooo00o() {
        return this.OooO0o0;
    }

    public float Oooo0O0() {
        return this.OooOoO0;
    }

    public float Oooo0OO() {
        return this.OooOoO;
    }

    public float Oooo0o() {
        return this.OooOoo0;
    }

    public float Oooo0o0() {
        return this.OooOoOO;
    }

    public float Oooo0oO() {
        return this.OooOoo;
    }

    public float Oooo0oo() {
        return this.Oooo00o;
    }

    public float OoooO() {
        return this.OooOooo;
    }

    public final C3243oO00oOO0 OoooO0(Object obj) {
        if (obj instanceof InterfaceC1831il) {
            return ((InterfaceC1831il) obj).OooO00o();
        }
        return null;
    }

    public String OoooO00() {
        return this.OooO0OO;
    }

    public float OoooO0O() {
        return this.OooOooO;
    }

    public float OoooOO0() {
        return this.Oooo000;
    }

    public float OoooOOO() {
        return this.OooO0oo;
    }

    public Object OoooOOo() {
        return this.Oooooo;
    }

    public C3524oOO0oO0 OoooOo0() {
        return this.OooooOo;
    }

    public C3350oO0OooOo OoooOoO(C3524oOO0oO0 c3524oOO0oO0) {
        return o00oO0O(c3524oOO0oO0);
    }

    public C3350oO0OooOo OoooOoo(float f) {
        this.OooO = f;
        return this;
    }

    public C3350oO0OooOo Ooooo00() {
        this.OooooOO = this.Oooo0OO != null ? C1510dv.OooO0O0.LEFT_TO_LEFT : C1510dv.OooO0O0.LEFT_TO_RIGHT;
        return this;
    }

    public C3350oO0OooOo Ooooo0o(Object obj) {
        this.OooooOO = C1510dv.OooO0O0.LEFT_TO_LEFT;
        this.Oooo0OO = obj;
        return this;
    }

    public C3350oO0OooOo OooooO0(Object obj) {
        this.OooooOO = C1510dv.OooO0O0.LEFT_TO_RIGHT;
        this.Oooo0o0 = obj;
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public C3350oO0OooOo OooooOO(int i) {
        C1510dv.OooO0O0 oooO0O0 = this.OooooOO;
        if (oooO0O0 != null) {
            switch (OooO00o.OooO00o[oooO0O0.ordinal()]) {
                case 1:
                case 2:
                    this.OooOO0O = i;
                    break;
                case 3:
                case 4:
                    this.OooOO0o = i;
                    break;
                case 5:
                case 6:
                    this.OooOOO0 = i;
                    break;
                case 7:
                case 8:
                    this.OooOOO = i;
                    break;
                case 9:
                case 10:
                case 11:
                    this.OooOOOO = i;
                    break;
                case 15:
                case 16:
                case 17:
                    this.OooOo0o = i;
                    break;
                case 18:
                    this.OooooO0 = i;
                    break;
            }
        } else {
            this.OooOO0O = i;
            this.OooOO0o = i;
            this.OooOOO0 = i;
            this.OooOOO = i;
            this.OooOOOO = i;
        }
        this.OooOOOo = i;
        return this;
    }

    public C3350oO0OooOo OooooOo(Object obj) {
        return OooooOO(this.OooO0O0.OooO0oO(obj));
    }

    public C3350oO0OooOo Oooooo(Object obj) {
        return Oooooo0(this.OooO0O0.OooO0oO(obj));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public C3350oO0OooOo Oooooo0(int i) {
        C1510dv.OooO0O0 oooO0O0 = this.OooooOO;
        if (oooO0O0 != null) {
            switch (OooO00o.OooO00o[oooO0O0.ordinal()]) {
                case 1:
                case 2:
                    this.OooOOo0 = i;
                    break;
                case 3:
                case 4:
                    this.OooOOo = i;
                    break;
                case 5:
                case 6:
                    this.OooOOoo = i;
                    break;
                case 7:
                case 8:
                    this.OooOo00 = i;
                    break;
                case 9:
                case 10:
                case 11:
                    this.OooOo0 = i;
                    break;
                case 15:
                case 16:
                case 17:
                    this.OooOo = i;
                    break;
            }
        } else {
            this.OooOOo0 = i;
            this.OooOOo = i;
            this.OooOOoo = i;
            this.OooOo00 = i;
            this.OooOo0 = i;
        }
        this.OooOo0O = i;
        return this;
    }

    public C3350oO0OooOo OoooooO(float f) {
        this.OooOoO0 = f;
        return this;
    }

    public C3350oO0OooOo Ooooooo(float f) {
        this.OooOoO = f;
        return this;
    }

    @Override // com.ninja.engine.InterfaceC1831il, com.ninja.engine.InterfaceC3903oOoo000
    public void apply() {
        if (this.OoooooO == null) {
            return;
        }
        InterfaceC3903oOoo000 interfaceC3903oOoo000 = this.OooO0Oo;
        if (interfaceC3903oOoo000 != null) {
            interfaceC3903oOoo000.apply();
        }
        this.OooooOo.OooO00o(this.OooO0O0, this.OoooooO, 0);
        this.Oooooo0.OooO00o(this.OooO0O0, this.OoooooO, 1);
        OooOoOO();
        OooO();
        int i = this.OooO0o0;
        if (i != 0) {
            this.OoooooO.o000O0oo(i);
        }
        int i2 = this.OooO0o;
        if (i2 != 0) {
            this.OoooooO.oooo00o(i2);
        }
        float f = this.OooO0oO;
        if (f != -1.0f) {
            this.OoooooO.o000OO0o(f);
        }
        float f2 = this.OooO0oo;
        if (f2 != -1.0f) {
            this.OoooooO.o000o0Oo(f2);
        }
        this.OoooooO.o000O0oO(this.OooO);
        this.OoooooO.o000o00o(this.OooOO0);
        C3243oO00oOO0 c3243oO00oOO0 = this.OoooooO;
        CI ci = c3243oO00oOO0.OooOOO;
        ci.OooO0o = this.OooOoO0;
        ci.OooO0oO = this.OooOoO;
        ci.OooO0oo = this.OooOoOO;
        ci.OooO = this.OooOoo0;
        ci.OooOO0 = this.OooOoo;
        ci.OooOO0O = this.OooOooO;
        ci.OooOO0o = this.OooOooo;
        ci.OooOOO0 = this.Oooo000;
        ci.OooOOO = this.Oooo00o;
        ci.OooOOOO = this.Oooo0;
        ci.OooOOOo = this.Oooo00O;
        int i3 = this.Oooo0O0;
        ci.OooOOo = i3;
        c3243oO00oOO0.o000o0o0(i3);
        this.OoooooO.OooOOO.OooOoo(this.ooOO);
        HashMap<String, Integer> map = this.Ooooooo;
        if (map != null) {
            for (String str : map.keySet()) {
                this.OoooooO.OooOOO.OooOoO0(str, InterfaceC1967kC.OooO0O0.OooOO0o, this.Ooooooo.get(str).intValue());
            }
        }
        HashMap<String, Float> map2 = this.o0OoOo0;
        if (map2 != null) {
            for (String str2 : map2.keySet()) {
                this.OoooooO.OooOOO.OooOo(str2, InterfaceC1967kC.OooO0O0.OooOO0O, this.o0OoOo0.get(str2).floatValue());
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC1831il
    public Object getKey() {
        return this.OooO00o;
    }

    public C3350oO0OooOo o00000(Object obj) {
        this.OooooOO = C1510dv.OooO0O0.TOP_TO_BOTTOM;
        this.OoooO = obj;
        return this;
    }

    public C3350oO0OooOo o000000(Object obj) {
        this.OooooOO = C1510dv.OooO0O0.START_TO_START;
        this.Oooo0oo = obj;
        return this;
    }

    public C3350oO0OooOo o000000O() {
        this.OooooOO = this.OoooO0O != null ? C1510dv.OooO0O0.TOP_TO_TOP : C1510dv.OooO0O0.TOP_TO_BOTTOM;
        return this;
    }

    public C3350oO0OooOo o000000o(Object obj) {
        this.OooooOO = C1510dv.OooO0O0.TOP_TO_BASELINE;
        this.OoooOO0 = obj;
        return this;
    }

    public C3350oO0OooOo o00000O(float f) {
        this.OooOooO = f;
        return this;
    }

    public C3350oO0OooOo o00000O0(Object obj) {
        this.OooooOO = C1510dv.OooO0O0.TOP_TO_TOP;
        this.OoooO0O = obj;
        return this;
    }

    public C3350oO0OooOo o00000OO(float f) {
        this.OooOooo = f;
        return this;
    }

    public C3350oO0OooOo o00000Oo(float f) {
        this.Oooo000 = f;
        return this;
    }

    public void o00000o0() throws OooO0OO {
        ArrayList arrayList = new ArrayList();
        if (this.Oooo0OO != null && this.Oooo0o0 != null) {
            arrayList.add("LeftToLeft and LeftToRight both defined");
        }
        if (this.Oooo0o != null && this.Oooo0oO != null) {
            arrayList.add("RightToLeft and RightToRight both defined");
        }
        if (this.Oooo0oo != null && this.Oooo != null) {
            arrayList.add("StartToStart and StartToEnd both defined");
        }
        if (this.OoooO00 != null && this.OoooO0 != null) {
            arrayList.add("EndToStart and EndToEnd both defined");
        }
        if ((this.Oooo0OO != null || this.Oooo0o0 != null || this.Oooo0o != null || this.Oooo0oO != null) && (this.Oooo0oo != null || this.Oooo != null || this.OoooO00 != null || this.OoooO0 != null)) {
            arrayList.add("Both left/right and start/end constraints defined");
        }
        if (arrayList.size() > 0) {
            throw new OooO0OO(arrayList);
        }
    }

    public C3350oO0OooOo o00000oO(int i) {
        this.Oooo0O0 = i;
        return this;
    }

    public C3350oO0OooOo o00000oo(C3524oOO0oO0 c3524oOO0oO0) {
        return oo0o0Oo(c3524oOO0oO0);
    }

    public C3350oO0OooOo o0000Ooo(float f) {
        this.OooOO0 = f;
        return this;
    }

    public C3350oO0OooOo o000OOo(Object obj) {
        this.OooooOO = C1510dv.OooO0O0.START_TO_END;
        this.Oooo = obj;
        return this;
    }

    public int o000oOoO(int i) {
        return this.OooO0o;
    }

    public C3350oO0OooOo o00O0O(Object obj) {
        this.OooooOO = C1510dv.OooO0O0.RIGHT_TO_RIGHT;
        this.Oooo0oO = obj;
        return this;
    }

    public C3350oO0OooOo o00Oo0(float f) {
        this.OooOoOO = f;
        return this;
    }

    public C3350oO0OooOo o00Ooo(float f) {
        this.OooOoo0 = f;
        return this;
    }

    public C3350oO0OooOo o00o0O(float f) {
        this.OooOoo = f;
        return this;
    }

    public C3350oO0OooOo o00oO0O(C3524oOO0oO0 c3524oOO0oO0) {
        this.Oooooo0 = c3524oOO0oO0;
        return this;
    }

    public void o00oO0o(InterfaceC3903oOoo000 interfaceC3903oOoo000) {
        this.OooO0Oo = interfaceC3903oOoo000;
        if (interfaceC3903oOoo000 != null) {
            OooO0Oo(interfaceC3903oOoo000.OooO00o());
        }
    }

    public C3350oO0OooOo o00ooo(float f) {
        this.Oooo00o = f;
        return this;
    }

    public C3350oO0OooOo o0O0O00() {
        this.OooooOO = this.Oooo0oo != null ? C1510dv.OooO0O0.START_TO_START : C1510dv.OooO0O0.START_TO_END;
        return this;
    }

    public void o0OO00O(Object obj) {
        this.Oooooo = obj;
        C3243oO00oOO0 c3243oO00oOO0 = this.OoooooO;
        if (c3243oO00oOO0 != null) {
            c3243oO00oOO0.o0000oO0(obj);
        }
    }

    public void o0OOO0o(int i) {
        this.OooO0o = i;
    }

    public void o0Oo0oo(float f) {
        this.OooO0oo = f;
    }

    public C3350oO0OooOo o0OoOo0() {
        this.OooooOO = this.Oooo0o != null ? C1510dv.OooO0O0.RIGHT_TO_LEFT : C1510dv.OooO0O0.RIGHT_TO_RIGHT;
        return this;
    }

    public void o0ooOO0(int i) {
        this.OooO0o0 = i;
    }

    public void o0ooOOo(float f) {
        this.OooO0oO = f;
    }

    public void o0ooOoO(String str) {
        this.OooO0OO = str;
    }

    public C3350oO0OooOo oo000o(float f) {
        this.Oooo0 = f;
        return this;
    }

    public C3350oO0OooOo oo0o0Oo(C3524oOO0oO0 c3524oOO0oO0) {
        this.OooooOo = c3524oOO0oO0;
        return this;
    }

    public C3350oO0OooOo ooOO(Object obj) {
        this.OooooOO = C1510dv.OooO0O0.RIGHT_TO_LEFT;
        this.Oooo0o = obj;
        return this;
    }
}
