package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOO0oO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3524oOO0oO0 {
    public final int OooO00o;
    public int OooO0O0;
    public int OooO0OO;
    public float OooO0Oo;
    public String OooO0o;
    public int OooO0o0;
    public Object OooO0oO;
    public boolean OooO0oo;
    public static final Object OooO = new String("FIXED_DIMENSION");
    public static final Object OooOO0 = new String("WRAP_DIMENSION");
    public static final Object OooOO0O = new String("SPREAD_DIMENSION");
    public static final Object OooOO0o = new String("PARENT_DIMENSION");
    public static final Object OooOOO0 = new String("PERCENT_DIMENSION");
    public static final Object OooOOO = new String("RATIO_DIMENSION");

    /* JADX INFO: renamed from: com.ninja.engine.oOO0oO0$OooO00o */
    public enum OooO00o {
        FIXED,
        WRAP,
        MATCH_PARENT,
        MATCH_CONSTRAINT
    }

    public C3524oOO0oO0() {
        this.OooO00o = -2;
        this.OooO0O0 = 0;
        this.OooO0OO = Integer.MAX_VALUE;
        this.OooO0Oo = 1.0f;
        this.OooO0o0 = 0;
        this.OooO0o = null;
        this.OooO0oO = OooOO0;
        this.OooO0oo = false;
    }

    public static C3524oOO0oO0 OooO(Object obj) {
        C3524oOO0oO0 c3524oOO0oO0 = new C3524oOO0oO0();
        c3524oOO0oO0.OooOo0o(obj);
        return c3524oOO0oO0;
    }

    public static C3524oOO0oO0 OooO0O0(int i) {
        C3524oOO0oO0 c3524oOO0oO0 = new C3524oOO0oO0(OooO);
        c3524oOO0oO0.OooOO0o(i);
        return c3524oOO0oO0;
    }

    public static C3524oOO0oO0 OooO0OO(Object obj) {
        C3524oOO0oO0 c3524oOO0oO0 = new C3524oOO0oO0(OooO);
        c3524oOO0oO0.OooOOO0(obj);
        return c3524oOO0oO0;
    }

    public static C3524oOO0oO0 OooO0Oo() {
        return new C3524oOO0oO0(OooOO0o);
    }

    public static C3524oOO0oO0 OooO0o(String str) {
        C3524oOO0oO0 c3524oOO0oO0 = new C3524oOO0oO0(OooOOO);
        c3524oOO0oO0.OooOo00(str);
        return c3524oOO0oO0;
    }

    public static C3524oOO0oO0 OooO0o0(Object obj, float f) {
        C3524oOO0oO0 c3524oOO0oO0 = new C3524oOO0oO0(OooOOO0);
        c3524oOO0oO0.OooOOoo(obj, f);
        return c3524oOO0oO0;
    }

    public static C3524oOO0oO0 OooO0oO() {
        return new C3524oOO0oO0(OooOO0O);
    }

    public static C3524oOO0oO0 OooO0oo(int i) {
        C3524oOO0oO0 c3524oOO0oO0 = new C3524oOO0oO0();
        c3524oOO0oO0.OooOo0O(i);
        return c3524oOO0oO0;
    }

    public static C3524oOO0oO0 OooOO0() {
        return new C3524oOO0oO0(OooOO0);
    }

    public void OooO00o(C1510dv c1510dv, C3243oO00oOO0 c3243oO00oOO0, int i) {
        C3243oO00oOO0.OooO0O0 oooO0O0;
        C3243oO00oOO0.OooO0O0 oooO0O1;
        String str = this.OooO0o;
        if (str != null) {
            c3243oO00oOO0.o000O000(str);
        }
        int i2 = 2;
        if (i == 0) {
            if (this.OooO0oo) {
                c3243oO00oOO0.o000OO00(C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT);
                Object obj = this.OooO0oO;
                if (obj == OooOO0) {
                    i2 = 1;
                } else if (obj != OooOOO0) {
                    i2 = 0;
                }
                c3243oO00oOO0.o0OoO0o(i2, this.OooO0O0, this.OooO0OO, this.OooO0Oo);
                return;
            }
            int i3 = this.OooO0O0;
            if (i3 > 0) {
                c3243oO00oOO0.o000Ooo0(i3);
            }
            int i4 = this.OooO0OO;
            if (i4 < Integer.MAX_VALUE) {
                c3243oO00oOO0.o000Oo(i4);
            }
            Object obj2 = this.OooO0oO;
            if (obj2 == OooOO0) {
                oooO0O1 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
            } else {
                if (obj2 != OooOO0o) {
                    if (obj2 == null) {
                        c3243oO00oOO0.o000OO00(C3243oO00oOO0.OooO0O0.FIXED);
                        c3243oO00oOO0.o000o0o(this.OooO0o0);
                        return;
                    }
                    return;
                }
                oooO0O1 = C3243oO00oOO0.OooO0O0.MATCH_PARENT;
            }
            c3243oO00oOO0.o000OO00(oooO0O1);
            return;
        }
        if (this.OooO0oo) {
            c3243oO00oOO0.o000o0O(C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT);
            Object obj3 = this.OooO0oO;
            if (obj3 == OooOO0) {
                i2 = 1;
            } else if (obj3 != OooOOO0) {
                i2 = 0;
            }
            c3243oO00oOO0.o000o0OO(i2, this.OooO0O0, this.OooO0OO, this.OooO0Oo);
            return;
        }
        int i5 = this.OooO0O0;
        if (i5 > 0) {
            c3243oO00oOO0.o000OoOo(i5);
        }
        int i6 = this.OooO0OO;
        if (i6 < Integer.MAX_VALUE) {
            c3243oO00oOO0.o000Oo0o(i6);
        }
        Object obj4 = this.OooO0oO;
        if (obj4 == OooOO0) {
            oooO0O0 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
        } else {
            if (obj4 != OooOO0o) {
                if (obj4 == null) {
                    c3243oO00oOO0.o000o0O(C3243oO00oOO0.OooO0O0.FIXED);
                    c3243oO00oOO0.o000O0O0(this.OooO0o0);
                    return;
                }
                return;
            }
            oooO0O0 = C3243oO00oOO0.OooO0O0.MATCH_PARENT;
        }
        c3243oO00oOO0.o000o0O(oooO0O0);
    }

    public boolean OooOO0O(int i) {
        return this.OooO0oO == null && this.OooO0o0 == i;
    }

    public C3524oOO0oO0 OooOO0o(int i) {
        this.OooO0oO = null;
        this.OooO0o0 = i;
        return this;
    }

    public int OooOOO() {
        return this.OooO0o0;
    }

    public C3524oOO0oO0 OooOOO0(Object obj) {
        this.OooO0oO = obj;
        if (obj instanceof Integer) {
            this.OooO0o0 = ((Integer) obj).intValue();
            this.OooO0oO = null;
        }
        return this;
    }

    public C3524oOO0oO0 OooOOOO(int i) {
        if (this.OooO0OO >= 0) {
            this.OooO0OO = i;
        }
        return this;
    }

    public C3524oOO0oO0 OooOOOo(Object obj) {
        Object obj2 = OooOO0;
        if (obj == obj2 && this.OooO0oo) {
            this.OooO0oO = obj2;
            this.OooO0OO = Integer.MAX_VALUE;
        }
        return this;
    }

    public C3524oOO0oO0 OooOOo(Object obj) {
        if (obj == OooOO0) {
            this.OooO0O0 = -2;
        }
        return this;
    }

    public C3524oOO0oO0 OooOOo0(int i) {
        if (i >= 0) {
            this.OooO0O0 = i;
        }
        return this;
    }

    public C3524oOO0oO0 OooOOoo(Object obj, float f) {
        this.OooO0Oo = f;
        return this;
    }

    public void OooOo0(int i) {
        this.OooO0oo = false;
        this.OooO0oO = null;
        this.OooO0o0 = i;
    }

    public C3524oOO0oO0 OooOo00(String str) {
        this.OooO0o = str;
        return this;
    }

    public C3524oOO0oO0 OooOo0O(int i) {
        this.OooO0oo = true;
        if (i >= 0) {
            this.OooO0OO = i;
        }
        return this;
    }

    public C3524oOO0oO0 OooOo0o(Object obj) {
        this.OooO0oO = obj;
        this.OooO0oo = true;
        return this;
    }

    public C3524oOO0oO0(Object obj) {
        this.OooO00o = -2;
        this.OooO0O0 = 0;
        this.OooO0OO = Integer.MAX_VALUE;
        this.OooO0Oo = 1.0f;
        this.OooO0o0 = 0;
        this.OooO0o = null;
        this.OooO0oo = false;
        this.OooO0oO = obj;
    }
}
