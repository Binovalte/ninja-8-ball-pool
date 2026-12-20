package com.ninja.engine;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.o00ooooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2577o00ooooO implements C2635o0O0OOo0.OooO00o {
    public static final boolean OooO0oO = false;
    public static final boolean OooO0oo = false;
    public C1371bu OooO00o = null;
    public float OooO0O0 = 0.0f;
    public boolean OooO0OO = false;
    public ArrayList<C1371bu> OooO0Oo = new ArrayList<>();
    public boolean OooO0o = false;
    public OooO00o OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.o00ooooO$OooO00o */
    public interface OooO00o {
        C1371bu OooO(int i);

        int OooO0Oo();

        float OooO0o(C2577o00ooooO c2577o00ooooO, boolean z);

        void OooO0o0();

        void OooO0oO(C1371bu c1371bu, float f);

        void OooO0oo(C1371bu c1371bu, float f, boolean z);

        int OooOO0(C1371bu c1371bu);

        void OooOO0O();

        float OooOO0o(int i);

        float OooOOO(C1371bu c1371bu, boolean z);

        float OooOOO0(C1371bu c1371bu);

        int OooOOOO();

        void OooOOOo(float f);

        boolean OooOOo0(C1371bu c1371bu);

        void clear();
    }

    public C2577o00ooooO() {
    }

    public boolean OooO(C2635o0O0OOo0 c2635o0O0OOo0) {
        boolean z;
        C1371bu c1371buOooOO0 = OooOO0(c2635o0O0OOo0);
        if (c1371buOooOO0 == null) {
            z = true;
        } else {
            OooOoo(c1371buOooOO0);
            z = false;
        }
        if (this.OooO0o0.OooO0Oo() == 0) {
            this.OooO0o = true;
        }
        return z;
    }

    @Override // com.ninja.engine.C2635o0O0OOo0.OooO00o
    public C1371bu OooO00o(C2635o0O0OOo0 c2635o0O0OOo0, boolean[] zArr) {
        return OooOoo0(zArr, null);
    }

    @Override // com.ninja.engine.C2635o0O0OOo0.OooO00o
    public void OooO0O0(C2635o0O0OOo0 c2635o0O0OOo0) {
        if (c2635o0O0OOo0.OooO0oo.length == 0) {
            return;
        }
        boolean z = false;
        while (!z) {
            int iOooO0Oo = this.OooO0o0.OooO0Oo();
            for (int i = 0; i < iOooO0Oo; i++) {
                C1371bu c1371buOooO = this.OooO0o0.OooO(i);
                if (c1371buOooO.OooOo0O != -1 || c1371buOooO.OooOoO0 || c1371buOooO.Oooo000) {
                    this.OooO0Oo.add(c1371buOooO);
                }
            }
            int size = this.OooO0Oo.size();
            if (size > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    C1371bu c1371bu = this.OooO0Oo.get(i2);
                    if (c1371bu.OooOoO0) {
                        OooO0o(c2635o0O0OOo0, c1371bu, true);
                    } else if (c1371bu.Oooo000) {
                        Oooo00O(c2635o0O0OOo0, c1371bu, true);
                    } else {
                        OooO0o0(c2635o0O0OOo0, c2635o0O0OOo0.OooO0oo[c1371bu.OooOo0O], true);
                    }
                }
                this.OooO0Oo.clear();
            } else {
                z = true;
            }
        }
        if (C2635o0O0OOo0.OooOoO0 && this.OooO00o != null && this.OooO0o0.OooO0Oo() == 0) {
            this.OooO0o = true;
            c2635o0O0OOo0.OooO0O0 = true;
        }
    }

    @Override // com.ninja.engine.C2635o0O0OOo0.OooO00o
    public void OooO0OO(C2635o0O0OOo0.OooO00o oooO00o) {
        if (oooO00o instanceof C2577o00ooooO) {
            C2577o00ooooO c2577o00ooooO = (C2577o00ooooO) oooO00o;
            this.OooO00o = null;
            this.OooO0o0.clear();
            for (int i = 0; i < c2577o00ooooO.OooO0o0.OooO0Oo(); i++) {
                this.OooO0o0.OooO0oo(c2577o00ooooO.OooO0o0.OooO(i), c2577o00ooooO.OooO0o0.OooOO0o(i), true);
            }
        }
    }

    @Override // com.ninja.engine.C2635o0O0OOo0.OooO00o
    public void OooO0Oo(C1371bu c1371bu) {
        int i = c1371bu.OooOo0o;
        float f = 1.0f;
        if (i != 1) {
            if (i == 2) {
                f = 1000.0f;
            } else if (i == 3) {
                f = 1000000.0f;
            } else if (i == 4) {
                f = 1.0E9f;
            } else if (i == 5) {
                f = 1.0E12f;
            }
        }
        this.OooO0o0.OooO0oO(c1371bu, f);
    }

    @Override // com.ninja.engine.C2635o0O0OOo0.OooO00o
    public void OooO0o(C2635o0O0OOo0 c2635o0O0OOo0, C1371bu c1371bu, boolean z) {
        if (c1371bu == null || !c1371bu.OooOoO0) {
            return;
        }
        this.OooO0O0 += c1371bu.OooOo * this.OooO0o0.OooOOO0(c1371bu);
        this.OooO0o0.OooOOO(c1371bu, z);
        if (z) {
            c1371bu.OooOO0O(this);
        }
        if (C2635o0O0OOo0.OooOoO0 && this.OooO0o0.OooO0Oo() == 0) {
            this.OooO0o = true;
            c2635o0O0OOo0.OooO0O0 = true;
        }
    }

    @Override // com.ninja.engine.C2635o0O0OOo0.OooO00o
    public void OooO0o0(C2635o0O0OOo0 c2635o0O0OOo0, C2577o00ooooO c2577o00ooooO, boolean z) {
        this.OooO0O0 += c2577o00ooooO.OooO0O0 * this.OooO0o0.OooO0o(c2577o00ooooO, z);
        if (z) {
            c2577o00ooooO.OooO00o.OooOO0O(this);
        }
        if (C2635o0O0OOo0.OooOoO0 && this.OooO00o != null && this.OooO0o0.OooO0Oo() == 0) {
            this.OooO0o = true;
            c2635o0O0OOo0.OooO0O0 = true;
        }
    }

    public C2577o00ooooO OooO0oO(C2635o0O0OOo0 c2635o0O0OOo0, int i) {
        this.OooO0o0.OooO0oO(c2635o0O0OOo0.OooOOo0(i, "ep"), 1.0f);
        this.OooO0o0.OooO0oO(c2635o0O0OOo0.OooOOo0(i, "em"), -1.0f);
        return this;
    }

    public C2577o00ooooO OooO0oo(C1371bu c1371bu, int i) {
        this.OooO0o0.OooO0oO(c1371bu, i);
        return this;
    }

    public C1371bu OooOO0(C2635o0O0OOo0 c2635o0O0OOo0) {
        int iOooO0Oo = this.OooO0o0.OooO0Oo();
        C1371bu c1371bu = null;
        C1371bu c1371bu2 = null;
        boolean zOooOoO = false;
        boolean zOooOoO2 = false;
        float f = 0.0f;
        float f2 = 0.0f;
        for (int i = 0; i < iOooO0Oo; i++) {
            float fOooOO0o = this.OooO0o0.OooOO0o(i);
            C1371bu c1371buOooO = this.OooO0o0.OooO(i);
            if (c1371buOooO.OooOoo0 == C1371bu.OooO00o.UNRESTRICTED) {
                if (c1371bu == null || f > fOooOO0o) {
                    zOooOoO = OooOoO(c1371buOooO, c2635o0O0OOo0);
                    f = fOooOO0o;
                    c1371bu = c1371buOooO;
                } else if (!zOooOoO && OooOoO(c1371buOooO, c2635o0O0OOo0)) {
                    f = fOooOO0o;
                    c1371bu = c1371buOooO;
                    zOooOoO = true;
                }
            } else if (c1371bu == null && fOooOO0o < 0.0f) {
                if (c1371bu2 == null || f2 > fOooOO0o) {
                    zOooOoO2 = OooOoO(c1371buOooO, c2635o0O0OOo0);
                    f2 = fOooOO0o;
                    c1371bu2 = c1371buOooO;
                } else if (!zOooOoO2 && OooOoO(c1371buOooO, c2635o0O0OOo0)) {
                    f2 = fOooOO0o;
                    c1371bu2 = c1371buOooO;
                    zOooOoO2 = true;
                }
            }
        }
        return c1371bu != null ? c1371bu : c1371bu2;
    }

    public C2577o00ooooO OooOO0O(C1371bu c1371bu, C1371bu c1371bu2, int i, float f, C1371bu c1371bu3, C1371bu c1371bu4, int i2) {
        float f2;
        int i3;
        if (c1371bu2 == c1371bu3) {
            this.OooO0o0.OooO0oO(c1371bu, 1.0f);
            this.OooO0o0.OooO0oO(c1371bu4, 1.0f);
            this.OooO0o0.OooO0oO(c1371bu2, -2.0f);
            return this;
        }
        if (f == 0.5f) {
            this.OooO0o0.OooO0oO(c1371bu, 1.0f);
            this.OooO0o0.OooO0oO(c1371bu2, -1.0f);
            this.OooO0o0.OooO0oO(c1371bu3, -1.0f);
            this.OooO0o0.OooO0oO(c1371bu4, 1.0f);
            if (i > 0 || i2 > 0) {
                i3 = (-i) + i2;
                f2 = i3;
                this.OooO0O0 = f2;
            }
        } else {
            if (f <= 0.0f) {
                this.OooO0o0.OooO0oO(c1371bu, -1.0f);
                this.OooO0o0.OooO0oO(c1371bu2, 1.0f);
                f2 = i;
            } else if (f >= 1.0f) {
                this.OooO0o0.OooO0oO(c1371bu4, -1.0f);
                this.OooO0o0.OooO0oO(c1371bu3, 1.0f);
                i3 = -i2;
                f2 = i3;
            } else {
                float f3 = 1.0f - f;
                this.OooO0o0.OooO0oO(c1371bu, f3 * 1.0f);
                this.OooO0o0.OooO0oO(c1371bu2, f3 * (-1.0f));
                this.OooO0o0.OooO0oO(c1371bu3, (-1.0f) * f);
                this.OooO0o0.OooO0oO(c1371bu4, 1.0f * f);
                if (i > 0 || i2 > 0) {
                    f2 = ((-i) * f3) + (i2 * f);
                }
            }
            this.OooO0O0 = f2;
        }
        return this;
    }

    public C2577o00ooooO OooOO0o(C1371bu c1371bu, int i) {
        this.OooO00o = c1371bu;
        float f = i;
        c1371bu.OooOo = f;
        this.OooO0O0 = f;
        this.OooO0o = true;
        return this;
    }

    public C2577o00ooooO OooOOO(C1371bu c1371bu, C1371bu c1371bu2, C1371bu c1371bu3, C1371bu c1371bu4, float f) {
        this.OooO0o0.OooO0oO(c1371bu, -1.0f);
        this.OooO0o0.OooO0oO(c1371bu2, 1.0f);
        this.OooO0o0.OooO0oO(c1371bu3, f);
        this.OooO0o0.OooO0oO(c1371bu4, -f);
        return this;
    }

    public C2577o00ooooO OooOOO0(C1371bu c1371bu, C1371bu c1371bu2, float f) {
        this.OooO0o0.OooO0oO(c1371bu, -1.0f);
        this.OooO0o0.OooO0oO(c1371bu2, f);
        return this;
    }

    public C2577o00ooooO OooOOOO(float f, float f2, float f3, C1371bu c1371bu, int i, C1371bu c1371bu2, int i2, C1371bu c1371bu3, int i3, C1371bu c1371bu4, int i4) {
        if (f2 == 0.0f || f == f3) {
            this.OooO0O0 = ((-i) - i2) + i3 + i4;
            this.OooO0o0.OooO0oO(c1371bu, 1.0f);
            this.OooO0o0.OooO0oO(c1371bu2, -1.0f);
            this.OooO0o0.OooO0oO(c1371bu4, 1.0f);
            this.OooO0o0.OooO0oO(c1371bu3, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.OooO0O0 = ((-i) - i2) + (i3 * f4) + (i4 * f4);
            this.OooO0o0.OooO0oO(c1371bu, 1.0f);
            this.OooO0o0.OooO0oO(c1371bu2, -1.0f);
            this.OooO0o0.OooO0oO(c1371bu4, f4);
            this.OooO0o0.OooO0oO(c1371bu3, -f4);
        }
        return this;
    }

    public C2577o00ooooO OooOOOo(float f, float f2, float f3, C1371bu c1371bu, C1371bu c1371bu2, C1371bu c1371bu3, C1371bu c1371bu4) {
        this.OooO0O0 = 0.0f;
        if (f2 == 0.0f || f == f3) {
            this.OooO0o0.OooO0oO(c1371bu, 1.0f);
            this.OooO0o0.OooO0oO(c1371bu2, -1.0f);
            this.OooO0o0.OooO0oO(c1371bu4, 1.0f);
            this.OooO0o0.OooO0oO(c1371bu3, -1.0f);
        } else if (f == 0.0f) {
            this.OooO0o0.OooO0oO(c1371bu, 1.0f);
            this.OooO0o0.OooO0oO(c1371bu2, -1.0f);
        } else if (f3 == 0.0f) {
            this.OooO0o0.OooO0oO(c1371bu3, 1.0f);
            this.OooO0o0.OooO0oO(c1371bu4, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.OooO0o0.OooO0oO(c1371bu, 1.0f);
            this.OooO0o0.OooO0oO(c1371bu2, -1.0f);
            this.OooO0o0.OooO0oO(c1371bu4, f4);
            this.OooO0o0.OooO0oO(c1371bu3, -f4);
        }
        return this;
    }

    public C2577o00ooooO OooOOo(C1371bu c1371bu, C1371bu c1371bu2, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.OooO0O0 = i;
        }
        if (z) {
            this.OooO0o0.OooO0oO(c1371bu, 1.0f);
            this.OooO0o0.OooO0oO(c1371bu2, -1.0f);
        } else {
            this.OooO0o0.OooO0oO(c1371bu, -1.0f);
            this.OooO0o0.OooO0oO(c1371bu2, 1.0f);
        }
        return this;
    }

    public C2577o00ooooO OooOOo0(C1371bu c1371bu, int i) {
        OooO00o oooO00o;
        float f;
        if (i < 0) {
            this.OooO0O0 = i * (-1);
            oooO00o = this.OooO0o0;
            f = 1.0f;
        } else {
            this.OooO0O0 = i;
            oooO00o = this.OooO0o0;
            f = -1.0f;
        }
        oooO00o.OooO0oO(c1371bu, f);
        return this;
    }

    public C2577o00ooooO OooOOoo(C1371bu c1371bu, int i, C1371bu c1371bu2) {
        this.OooO0O0 = i;
        this.OooO0o0.OooO0oO(c1371bu, -1.0f);
        return this;
    }

    public boolean OooOo() {
        C1371bu c1371bu = this.OooO00o;
        return c1371bu != null && (c1371bu.OooOoo0 == C1371bu.OooO00o.UNRESTRICTED || this.OooO0O0 >= 0.0f);
    }

    public C2577o00ooooO OooOo0(C1371bu c1371bu, C1371bu c1371bu2, C1371bu c1371bu3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.OooO0O0 = i;
        }
        if (z) {
            this.OooO0o0.OooO0oO(c1371bu, 1.0f);
            this.OooO0o0.OooO0oO(c1371bu2, -1.0f);
            this.OooO0o0.OooO0oO(c1371bu3, 1.0f);
        } else {
            this.OooO0o0.OooO0oO(c1371bu, -1.0f);
            this.OooO0o0.OooO0oO(c1371bu2, 1.0f);
            this.OooO0o0.OooO0oO(c1371bu3, -1.0f);
        }
        return this;
    }

    public C2577o00ooooO OooOo00(C1371bu c1371bu, C1371bu c1371bu2, C1371bu c1371bu3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.OooO0O0 = i;
        }
        if (z) {
            this.OooO0o0.OooO0oO(c1371bu, 1.0f);
            this.OooO0o0.OooO0oO(c1371bu2, -1.0f);
            this.OooO0o0.OooO0oO(c1371bu3, -1.0f);
        } else {
            this.OooO0o0.OooO0oO(c1371bu, -1.0f);
            this.OooO0o0.OooO0oO(c1371bu2, 1.0f);
            this.OooO0o0.OooO0oO(c1371bu3, 1.0f);
        }
        return this;
    }

    public C2577o00ooooO OooOo0O(C1371bu c1371bu, C1371bu c1371bu2, C1371bu c1371bu3, C1371bu c1371bu4, float f) {
        this.OooO0o0.OooO0oO(c1371bu3, 0.5f);
        this.OooO0o0.OooO0oO(c1371bu4, 0.5f);
        this.OooO0o0.OooO0oO(c1371bu, -0.5f);
        this.OooO0o0.OooO0oO(c1371bu2, -0.5f);
        this.OooO0O0 = -f;
        return this;
    }

    public void OooOo0o() {
        float f = this.OooO0O0;
        if (f < 0.0f) {
            this.OooO0O0 = f * (-1.0f);
            this.OooO0o0.OooOO0O();
        }
    }

    public final boolean OooOoO(C1371bu c1371bu, C2635o0O0OOo0 c2635o0O0OOo0) {
        return c1371bu.OooOooo <= 1;
    }

    public boolean OooOoO0(C1371bu c1371bu) {
        return this.OooO0o0.OooOOo0(c1371bu);
    }

    public C1371bu OooOoOO(C1371bu c1371bu) {
        return OooOoo0(null, c1371bu);
    }

    public void OooOoo(C1371bu c1371bu) {
        C1371bu c1371bu2 = this.OooO00o;
        if (c1371bu2 != null) {
            this.OooO0o0.OooO0oO(c1371bu2, -1.0f);
            this.OooO00o.OooOo0O = -1;
            this.OooO00o = null;
        }
        float fOooOOO = this.OooO0o0.OooOOO(c1371bu, true) * (-1.0f);
        this.OooO00o = c1371bu;
        if (fOooOOO == 1.0f) {
            return;
        }
        this.OooO0O0 /= fOooOOO;
        this.OooO0o0.OooOOOo(fOooOOO);
    }

    public final C1371bu OooOoo0(boolean[] zArr, C1371bu c1371bu) {
        C1371bu.OooO00o oooO00o;
        int iOooO0Oo = this.OooO0o0.OooO0Oo();
        C1371bu c1371bu2 = null;
        float f = 0.0f;
        for (int i = 0; i < iOooO0Oo; i++) {
            float fOooOO0o = this.OooO0o0.OooOO0o(i);
            if (fOooOO0o < 0.0f) {
                C1371bu c1371buOooO = this.OooO0o0.OooO(i);
                if ((zArr == null || !zArr[c1371buOooO.OooOo0]) && c1371buOooO != c1371bu && (((oooO00o = c1371buOooO.OooOoo0) == C1371bu.OooO00o.SLACK || oooO00o == C1371bu.OooO00o.ERROR) && fOooOO0o < f)) {
                    f = fOooOO0o;
                    c1371bu2 = c1371buOooO;
                }
            }
        }
        return c1371bu2;
    }

    public void OooOooO() {
        this.OooO00o = null;
        this.OooO0o0.clear();
        this.OooO0O0 = 0.0f;
        this.OooO0o = false;
    }

    public int OooOooo() {
        return (this.OooO00o != null ? 4 : 0) + 8 + this.OooO0o0.OooOOOO();
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1096)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1050)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public java.lang.String Oooo000() {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2577o00ooooO.Oooo000():java.lang.String");
    }

    public void Oooo00O(C2635o0O0OOo0 c2635o0O0OOo0, C1371bu c1371bu, boolean z) {
        if (c1371bu == null || !c1371bu.Oooo000) {
            return;
        }
        float fOooOOO0 = this.OooO0o0.OooOOO0(c1371bu);
        this.OooO0O0 += c1371bu.Oooo00o * fOooOOO0;
        this.OooO0o0.OooOOO(c1371bu, z);
        if (z) {
            c1371bu.OooOO0O(this);
        }
        this.OooO0o0.OooO0oo(c2635o0O0OOo0.OooOOOO.OooO0Oo[c1371bu.Oooo00O], fOooOOO0, z);
        if (C2635o0O0OOo0.OooOoO0 && this.OooO0o0.OooO0Oo() == 0) {
            this.OooO0o = true;
            c2635o0O0OOo0.OooO0O0 = true;
        }
    }

    @Override // com.ninja.engine.C2635o0O0OOo0.OooO00o
    public void clear() {
        this.OooO0o0.clear();
        this.OooO00o = null;
        this.OooO0O0 = 0.0f;
    }

    @Override // com.ninja.engine.C2635o0O0OOo0.OooO00o
    public C1371bu getKey() {
        return this.OooO00o;
    }

    @Override // com.ninja.engine.C2635o0O0OOo0.OooO00o
    public boolean isEmpty() {
        return this.OooO00o == null && this.OooO0O0 == 0.0f && this.OooO0o0.OooO0Oo() == 0;
    }

    public String toString() {
        return Oooo000();
    }

    public C2577o00ooooO(C2872o0o0000 c2872o0o0000) {
        this.OooO0o0 = new C2566o00ooo0(this, c2872o0o0000);
    }
}
