package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.ooO0OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4441ooO0OO extends EI {
    public C4441ooO0OO(C3243oO00oOO0 c3243oO00oOO0) {
        super(c3243oO00oOO0);
    }

    private void OooOo0(C3496oOO0O0o0 c3496oOO0O0o0) {
        this.OooO0oo.OooOO0O.add(c3496oOO0O0o0);
        c3496oOO0O0o0.OooOO0o.add(this.OooO0oo);
    }

    @Override // com.ninja.engine.EI, com.ninja.engine.oOO0O0OO
    public void OooO00o(oOO0O0OO ooo0o0oo) {
        C2673o0O0oOoo c2673o0O0oOoo = (C2673o0O0oOoo) this.OooO0O0;
        int iO000ooo = c2673o0O0oOoo.o000ooo();
        Iterator<C3496oOO0O0o0> it = this.OooO0oo.OooOO0o.iterator();
        int i = 0;
        int i2 = -1;
        while (it.hasNext()) {
            int i3 = it.next().OooO0oO;
            if (i2 == -1 || i3 < i2) {
                i2 = i3;
            }
            if (i < i3) {
                i = i3;
            }
        }
        if (iO000ooo == 0 || iO000ooo == 2) {
            this.OooO0oo.OooO0o0(i2 + c2673o0O0oOoo.o000oooO());
        } else {
            this.OooO0oo.OooO0o0(i + c2673o0O0oOoo.o000oooO());
        }
    }

    @Override // com.ninja.engine.EI
    public void OooO0Oo() {
        EI ei;
        C3243oO00oOO0 c3243oO00oOO0 = this.OooO0O0;
        if (c3243oO00oOO0 instanceof C2673o0O0oOoo) {
            this.OooO0oo.OooO0O0 = true;
            C2673o0O0oOoo c2673o0O0oOoo = (C2673o0O0oOoo) c3243oO00oOO0;
            int iO000ooo = c2673o0O0oOoo.o000ooo();
            boolean zO000ooo0 = c2673o0O0oOoo.o000ooo0();
            int i = 0;
            if (iO000ooo != 0) {
                if (iO000ooo != 1) {
                    if (iO000ooo == 2) {
                        this.OooO0oo.OooO0o0 = C3496oOO0O0o0.OooO00o.TOP;
                        while (i < c2673o0O0oOoo.o000O0oo) {
                            C3243oO00oOO0 c3243oO00oOO1 = c2673o0O0oOoo.o000O0oO[i];
                            if (zO000ooo0 || c3243oO00oOO1.ooOO() != 8) {
                                C3496oOO0O0o0 c3496oOO0O0o0 = c3243oO00oOO1.OooO0o.OooO0oo;
                                c3496oOO0O0o0.OooOO0O.add(this.OooO0oo);
                                this.OooO0oo.OooOO0o.add(c3496oOO0O0o0);
                            }
                            i++;
                        }
                    } else {
                        if (iO000ooo != 3) {
                            return;
                        }
                        this.OooO0oo.OooO0o0 = C3496oOO0O0o0.OooO00o.BOTTOM;
                        while (i < c2673o0O0oOoo.o000O0oo) {
                            C3243oO00oOO0 c3243oO00oOO2 = c2673o0O0oOoo.o000O0oO[i];
                            if (zO000ooo0 || c3243oO00oOO2.ooOO() != 8) {
                                C3496oOO0O0o0 c3496oOO0O0o1 = c3243oO00oOO2.OooO0o.OooO;
                                c3496oOO0O0o1.OooOO0O.add(this.OooO0oo);
                                this.OooO0oo.OooOO0o.add(c3496oOO0O0o1);
                            }
                            i++;
                        }
                    }
                    OooOo0(this.OooO0O0.OooO0o.OooO0oo);
                    ei = this.OooO0O0.OooO0o;
                } else {
                    this.OooO0oo.OooO0o0 = C3496oOO0O0o0.OooO00o.RIGHT;
                    while (i < c2673o0O0oOoo.o000O0oo) {
                        C3243oO00oOO0 c3243oO00oOO3 = c2673o0O0oOoo.o000O0oO[i];
                        if (zO000ooo0 || c3243oO00oOO3.ooOO() != 8) {
                            C3496oOO0O0o0 c3496oOO0O0o2 = c3243oO00oOO3.OooO0o0.OooO;
                            c3496oOO0O0o2.OooOO0O.add(this.OooO0oo);
                            this.OooO0oo.OooOO0o.add(c3496oOO0O0o2);
                        }
                        i++;
                    }
                }
                OooOo0(ei.OooO);
            }
            this.OooO0oo.OooO0o0 = C3496oOO0O0o0.OooO00o.LEFT;
            while (i < c2673o0O0oOoo.o000O0oo) {
                C3243oO00oOO0 c3243oO00oOO4 = c2673o0O0oOoo.o000O0oO[i];
                if (zO000ooo0 || c3243oO00oOO4.ooOO() != 8) {
                    C3496oOO0O0o0 c3496oOO0O0o3 = c3243oO00oOO4.OooO0o0.OooO0oo;
                    c3496oOO0O0o3.OooOO0O.add(this.OooO0oo);
                    this.OooO0oo.OooOO0o.add(c3496oOO0O0o3);
                }
                i++;
            }
            OooOo0(this.OooO0O0.OooO0o0.OooO0oo);
            ei = this.OooO0O0.OooO0o0;
            OooOo0(ei.OooO);
        }
    }

    @Override // com.ninja.engine.EI
    public void OooO0o() {
        this.OooO0OO = null;
        this.OooO0oo.OooO0OO();
    }

    @Override // com.ninja.engine.EI
    public void OooO0o0() {
        C3243oO00oOO0 c3243oO00oOO0 = this.OooO0O0;
        if (c3243oO00oOO0 instanceof C2673o0O0oOoo) {
            int iO000ooo = ((C2673o0O0oOoo) c3243oO00oOO0).o000ooo();
            if (iO000ooo == 0 || iO000ooo == 1) {
                this.OooO0O0.o000oOoo(this.OooO0oo.OooO0oO);
            } else {
                this.OooO0O0.o000oo00(this.OooO0oo.OooO0oO);
            }
        }
    }

    @Override // com.ninja.engine.EI
    public void OooOOO() {
        this.OooO0oo.OooOO0 = false;
    }

    @Override // com.ninja.engine.EI
    public boolean OooOOOo() {
        return false;
    }
}
