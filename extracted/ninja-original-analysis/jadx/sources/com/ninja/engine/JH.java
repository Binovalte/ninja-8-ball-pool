package com.ninja.engine;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class JH extends C4447ooO0OOO0 {
    public int o000O = 0;
    public int o000OO00 = 0;
    public int o0OoO0o = 0;
    public int o000OO0o = 0;
    public int o000OOO = 0;
    public int o000OOo0 = 0;
    public int o000OOoO = 0;
    public int o000Oo00 = 0;
    public boolean o000Oo0O = false;
    public int o000Oo0o = 0;
    public int o000Oo = 0;
    public C2776o0OOoooO.OooO00o o000OoOO = new C2776o0OOoooO.OooO00o();
    public C2776o0OOoooO.OooO0O0 o000OoOo = null;

    @Override // com.ninja.engine.C4447ooO0OOO0, com.ninja.engine.InterfaceC4444ooO0OO0O
    public void OooO00o(C3242oO00oOO c3242oO00oOO) {
        o000ooOO();
    }

    public int o00() {
        return this.o000OOoO;
    }

    public void o000ooO(boolean z) {
        int i = this.o000OOO;
        if (i > 0 || this.o000OOo0 > 0) {
            if (z) {
                this.o000OOoO = this.o000OOo0;
                this.o000Oo00 = i;
            } else {
                this.o000OOoO = i;
                this.o000Oo00 = this.o000OOo0;
            }
        }
    }

    public void o000ooOO() {
        for (int i = 0; i < this.o000O0oo; i++) {
            C3243oO00oOO0 c3243oO00oOO0 = this.o000O0oO[i];
            if (c3243oO00oOO0 != null) {
                c3243oO00oOO0.o000OOoO(true);
            }
        }
    }

    public int o000ooo() {
        return this.o000Oo;
    }

    public boolean o000ooo0(HashSet<C3243oO00oOO0> hashSet) {
        for (int i = 0; i < this.o000O0oo; i++) {
            if (hashSet.contains(this.o000O0oO[i])) {
                return true;
            }
        }
        return false;
    }

    public int o000oooO() {
        return this.o000Oo0o;
    }

    public int o000oooo() {
        return this.o000OO00;
    }

    public void o00O0(int i) {
        this.o000O = i;
    }

    public boolean o00O00() {
        return this.o000Oo0O;
    }

    public void o00O000(C3243oO00oOO0 c3243oO00oOO0, C3243oO00oOO0.OooO0O0 oooO0O0, int i, C3243oO00oOO0.OooO0O0 oooO0O1, int i2) {
        while (this.o000OoOo == null && OoooOO0() != null) {
            this.o000OoOo = ((C3242oO00oOO) OoooOO0()).oo00o();
        }
        C2776o0OOoooO.OooO00o oooO00o = this.o000OoOO;
        oooO00o.OooO00o = oooO0O0;
        oooO00o.OooO0O0 = oooO0O1;
        oooO00o.OooO0OO = i;
        oooO00o.OooO0Oo = i2;
        this.o000OoOo.OooO0O0(c3243oO00oOO0, oooO00o);
        c3243oO00oOO0.o000o0o(this.o000OoOO.OooO0o0);
        c3243oO00oOO0.o000O0O0(this.o000OoOO.OooO0o);
        c3243oO00oOO0.o000OO0O(this.o000OoOO.OooO0oo);
        c3243oO00oOO0.o0000o(this.o000OoOO.OooO0oO);
    }

    public int o00O0000() {
        return this.o000Oo00;
    }

    public boolean o00O000o() {
        C3243oO00oOO0 c3243oO00oOO0 = this.Ooooo0o;
        C2776o0OOoooO.OooO0O0 oooO0O0Oo00o = c3243oO00oOO0 != null ? ((C3242oO00oOO) c3243oO00oOO0).oo00o() : null;
        if (oooO0O0Oo00o == null) {
            return false;
        }
        for (int i = 0; i < this.o000O0oo; i++) {
            C3243oO00oOO0 c3243oO00oOO1 = this.o000O0oO[i];
            if (c3243oO00oOO1 != null && !(c3243oO00oOO1 instanceof C4394oo0oooOO)) {
                C3243oO00oOO0.OooO0O0 oooO0O0OooOoO = c3243oO00oOO1.OooOoO(0);
                C3243oO00oOO0.OooO0O0 oooO0O0OooOoO2 = c3243oO00oOO1.OooOoO(1);
                C3243oO00oOO0.OooO0O0 oooO0O0 = C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT;
                if (oooO0O0OooOoO != oooO0O0 || c3243oO00oOO1.OooOo0o == 1 || oooO0O0OooOoO2 != oooO0O0 || c3243oO00oOO1.OooOo == 1) {
                    if (oooO0O0OooOoO == oooO0O0) {
                        oooO0O0OooOoO = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
                    }
                    if (oooO0O0OooOoO2 == oooO0O0) {
                        oooO0O0OooOoO2 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
                    }
                    C2776o0OOoooO.OooO00o oooO00o = this.o000OoOO;
                    oooO00o.OooO00o = oooO0O0OooOoO;
                    oooO00o.OooO0O0 = oooO0O0OooOoO2;
                    oooO00o.OooO0OO = c3243oO00oOO1.o00O0O();
                    this.o000OoOO.OooO0Oo = c3243oO00oOO1.OooOooO();
                    oooO0O0Oo00o.OooO0O0(c3243oO00oOO1, this.o000OoOO);
                    c3243oO00oOO1.o000o0o(this.o000OoOO.OooO0o0);
                    c3243oO00oOO1.o000O0O0(this.o000OoOO.OooO0o);
                    c3243oO00oOO1.o0000o(this.o000OoOO.OooO0oO);
                }
            }
        }
        return true;
    }

    public void o00O00O(boolean z) {
        this.o000Oo0O = z;
    }

    public void o00O00OO(int i) {
        this.o0OoO0o = i;
        this.o000O = i;
        this.o000OO0o = i;
        this.o000OO00 = i;
        this.o000OOO = i;
        this.o000OOo0 = i;
    }

    public void o00O00Oo(int i) {
        this.o000OO00 = i;
    }

    public void o00O00o(int i) {
        this.o0OoO0o = i;
        this.o000OOoO = i;
    }

    public void o00O00o0(int i) {
        this.o000OOo0 = i;
    }

    public void o00O00oO(int i) {
        this.o000OO0o = i;
        this.o000Oo00 = i;
    }

    public int o0O0ooO() {
        return this.o000O;
    }

    public void oOO00O(int i, int i2) {
        this.o000Oo0o = i;
        this.o000Oo = i2;
    }

    public void oo00o(int i) {
        this.o000OOO = i;
        this.o000OOoO = i;
        this.o000Oo00 = i;
    }

    public void o00oOoo(int i, int i2, int i3, int i4) {
    }
}
