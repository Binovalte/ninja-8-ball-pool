package com.ninja.engine;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class BI extends C3243oO00oOO0 {
    public ArrayList<C3243oO00oOO0> o000O0oO;

    public BI() {
        this.o000O0oO = new ArrayList<>();
    }

    public void OooO0OO(C3243oO00oOO0 c3243oO00oOO0) {
        this.o000O0oO.add(c3243oO00oOO0);
        if (c3243oO00oOO0.OoooOO0() != null) {
            ((BI) c3243oO00oOO0.OoooOO0()).o000ooo0(c3243oO00oOO0);
        }
        c3243oO00oOO0.o000o000(this);
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public void o0000O(C2872o0o0000 c2872o0o0000) {
        super.o0000O(c2872o0o0000);
        int size = this.o000O0oO.size();
        for (int i = 0; i < size; i++) {
            this.o000O0oO.get(i).o0000O(c2872o0o0000);
        }
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public void o0000oo() {
        this.o000O0oO.clear();
        super.o0000oo();
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public void o000OooO(int i, int i2) {
        super.o000OooO(i, i2);
        int size = this.o000O0oO.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.o000O0oO.get(i3).o000OooO(OoooOo0(), OoooOoO());
        }
    }

    public void o000oo(C3243oO00oOO0... c3243oO00oOO0Arr) {
        for (C3243oO00oOO0 c3243oO00oOO0 : c3243oO00oOO0Arr) {
            OooO0OO(c3243oO00oOO0);
        }
    }

    public C3242oO00oOO o000ooO() {
        C3243oO00oOO0 c3243oO00oOO0OoooOO0 = OoooOO0();
        C3242oO00oOO c3242oO00oOO = this instanceof C3242oO00oOO ? (C3242oO00oOO) this : null;
        while (c3243oO00oOO0OoooOO0 != null) {
            C3243oO00oOO0 c3243oO00oOO0OoooOO1 = c3243oO00oOO0OoooOO0.OoooOO0();
            if (c3243oO00oOO0OoooOO0 instanceof C3242oO00oOO) {
                c3242oO00oOO = (C3242oO00oOO) c3243oO00oOO0OoooOO0;
            }
            c3243oO00oOO0OoooOO0 = c3243oO00oOO0OoooOO1;
        }
        return c3242oO00oOO;
    }

    public ArrayList<C3243oO00oOO0> o000ooO0() {
        return this.o000O0oO;
    }

    public void o000ooOO() {
        ArrayList<C3243oO00oOO0> arrayList = this.o000O0oO;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C3243oO00oOO0 c3243oO00oOO0 = this.o000O0oO.get(i);
            if (c3243oO00oOO0 instanceof BI) {
                ((BI) c3243oO00oOO0).o000ooOO();
            }
        }
    }

    public void o000ooo() {
        this.o000O0oO.clear();
    }

    public void o000ooo0(C3243oO00oOO0 c3243oO00oOO0) {
        this.o000O0oO.remove(c3243oO00oOO0);
        c3243oO00oOO0.o0000oo();
    }

    public BI(int i, int i2) {
        super(i, i2);
        this.o000O0oO = new ArrayList<>();
    }

    public BI(int i, int i2, int i3, int i4) {
        super(i, i2, i3, i4);
        this.o000O0oO = new ArrayList<>();
    }
}
