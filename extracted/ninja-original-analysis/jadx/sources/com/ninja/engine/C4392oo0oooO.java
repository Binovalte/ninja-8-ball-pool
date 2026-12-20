package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo0oooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4392oo0oooO extends EI {
    public C4392oo0oooO(C3243oO00oOO0 c3243oO00oOO0) {
        super(c3243oO00oOO0);
        c3243oO00oOO0.OooO0o0.OooO0o();
        c3243oO00oOO0.OooO0o.OooO0o();
        this.OooO0o = ((C4394oo0oooOO) c3243oO00oOO0).o000ooOO();
    }

    @Override // com.ninja.engine.EI, com.ninja.engine.oOO0O0OO
    public void OooO00o(oOO0O0OO ooo0o0oo) {
        C3496oOO0O0o0 c3496oOO0O0o0 = this.OooO0oo;
        if (c3496oOO0O0o0.OooO0OO && !c3496oOO0O0o0.OooOO0) {
            this.OooO0oo.OooO0o0((int) ((c3496oOO0O0o0.OooOO0o.get(0).OooO0oO * ((C4394oo0oooOO) this.OooO0O0).o000oooo()) + 0.5f));
        }
    }

    @Override // com.ninja.engine.EI
    public void OooO0Oo() {
        C3496oOO0O0o0 c3496oOO0O0o0;
        EI ei;
        C3496oOO0O0o0 c3496oOO0O0o1;
        C4394oo0oooOO c4394oo0oooOO = (C4394oo0oooOO) this.OooO0O0;
        int iO000ooo0 = c4394oo0oooOO.o000ooo0();
        int iO000oooO = c4394oo0oooOO.o000oooO();
        c4394oo0oooOO.o000oooo();
        if (c4394oo0oooOO.o000ooOO() == 1) {
            C3496oOO0O0o0 c3496oOO0O0o2 = this.OooO0oo;
            if (iO000ooo0 != -1) {
                c3496oOO0O0o2.OooOO0o.add(this.OooO0O0.Ooooo0o.OooO0o0.OooO0oo);
                this.OooO0O0.Ooooo0o.OooO0o0.OooO0oo.OooOO0O.add(this.OooO0oo);
                c3496oOO0O0o1 = this.OooO0oo;
            } else {
                if (iO000oooO != -1) {
                    c3496oOO0O0o2.OooOO0o.add(this.OooO0O0.Ooooo0o.OooO0o0.OooO);
                    this.OooO0O0.Ooooo0o.OooO0o0.OooO.OooOO0O.add(this.OooO0oo);
                    c3496oOO0O0o1 = this.OooO0oo;
                    iO000ooo0 = -iO000oooO;
                } else {
                    c3496oOO0O0o2.OooO0O0 = true;
                    c3496oOO0O0o2.OooOO0o.add(this.OooO0O0.Ooooo0o.OooO0o0.OooO);
                    this.OooO0O0.Ooooo0o.OooO0o0.OooO.OooOO0O.add(this.OooO0oo);
                }
                OooOo0(this.OooO0O0.OooO0o0.OooO0oo);
                ei = this.OooO0O0.OooO0o0;
            }
            c3496oOO0O0o1.OooO0o = iO000ooo0;
            OooOo0(this.OooO0O0.OooO0o0.OooO0oo);
            ei = this.OooO0O0.OooO0o0;
        } else {
            C3496oOO0O0o0 c3496oOO0O0o3 = this.OooO0oo;
            if (iO000ooo0 != -1) {
                c3496oOO0O0o3.OooOO0o.add(this.OooO0O0.Ooooo0o.OooO0o.OooO0oo);
                this.OooO0O0.Ooooo0o.OooO0o.OooO0oo.OooOO0O.add(this.OooO0oo);
                c3496oOO0O0o0 = this.OooO0oo;
            } else {
                if (iO000oooO != -1) {
                    c3496oOO0O0o3.OooOO0o.add(this.OooO0O0.Ooooo0o.OooO0o.OooO);
                    this.OooO0O0.Ooooo0o.OooO0o.OooO.OooOO0O.add(this.OooO0oo);
                    c3496oOO0O0o0 = this.OooO0oo;
                    iO000ooo0 = -iO000oooO;
                } else {
                    c3496oOO0O0o3.OooO0O0 = true;
                    c3496oOO0O0o3.OooOO0o.add(this.OooO0O0.Ooooo0o.OooO0o.OooO);
                    this.OooO0O0.Ooooo0o.OooO0o.OooO.OooOO0O.add(this.OooO0oo);
                }
                OooOo0(this.OooO0O0.OooO0o.OooO0oo);
                ei = this.OooO0O0.OooO0o;
            }
            c3496oOO0O0o0.OooO0o = iO000ooo0;
            OooOo0(this.OooO0O0.OooO0o.OooO0oo);
            ei = this.OooO0O0.OooO0o;
        }
        OooOo0(ei.OooO);
    }

    @Override // com.ninja.engine.EI
    public void OooO0o() {
        this.OooO0oo.OooO0OO();
    }

    @Override // com.ninja.engine.EI
    public void OooO0o0() {
        if (((C4394oo0oooOO) this.OooO0O0).o000ooOO() == 1) {
            this.OooO0O0.o000oOoo(this.OooO0oo.OooO0oO);
        } else {
            this.OooO0O0.o000oo00(this.OooO0oo.OooO0oO);
        }
    }

    @Override // com.ninja.engine.EI
    public void OooOOO() {
        this.OooO0oo.OooOO0 = false;
        this.OooO.OooOO0 = false;
    }

    @Override // com.ninja.engine.EI
    public boolean OooOOOo() {
        return false;
    }

    public final void OooOo0(C3496oOO0O0o0 c3496oOO0O0o0) {
        this.OooO0oo.OooOO0O.add(c3496oOO0O0o0);
        c3496oOO0O0o0.OooOO0o.add(this.OooO0oo);
    }
}
