package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ooo0O0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4700ooo0O0oo extends C4445ooO0OO0o {
    public static final String o00000 = "subgridbycolrow";
    public static final String o000000o = "spansrespectwidgetorder";
    public String o000000;
    public int o000000O;
    public String o000OOo;
    public int o00oO0O;
    public int o00oO0o;
    public C4379oo0ooOO0 o00ooo;
    public String o0O0O00;
    public float o0OO00O;
    public int o0OOO0o;
    public float o0Oo0oo;
    public int o0ooOO0;
    public int o0ooOOo;
    public int o0ooOoO;
    public int oo000o;
    public String oo0o0Oo;

    public C4700ooo0O0oo(@InterfaceC1485da C1510dv c1510dv, @InterfaceC1485da C1510dv.EnumC1511OooO0Oo enumC1511OooO0Oo) {
        super(c1510dv, enumC1511OooO0Oo);
        this.oo000o = 0;
        this.o00oO0o = 0;
        this.o00oO0O = 0;
        this.o0ooOO0 = 0;
        if (enumC1511OooO0Oo == C1510dv.EnumC1511OooO0Oo.ROW) {
            this.o0ooOoO = 1;
        } else if (enumC1511OooO0Oo == C1510dv.EnumC1511OooO0Oo.COLUMN) {
            this.o0OOO0o = 1;
        }
    }

    @Override // com.ninja.engine.C4445ooO0OO0o, com.ninja.engine.C3350oO0OooOo, com.ninja.engine.InterfaceC1831il, com.ninja.engine.InterfaceC3903oOoo000
    public void apply() {
        o0000oo();
        this.o00ooo.o00OO0oO(this.o0ooOOo);
        int i = this.o0ooOoO;
        if (i != 0) {
            this.o00ooo.oo0O(i);
        }
        int i2 = this.o0OOO0o;
        if (i2 != 0) {
            this.o00ooo.o00OO0O(i2);
        }
        float f = this.o0Oo0oo;
        if (f != 0.0f) {
            this.o00ooo.o00OO0o(f);
        }
        float f2 = this.o0OO00O;
        if (f2 != 0.0f) {
            this.o00ooo.o00OOO0(f2);
        }
        String str = this.oo0o0Oo;
        if (str != null && !str.isEmpty()) {
            this.o00ooo.o00OO0oo(this.oo0o0Oo);
        }
        String str2 = this.o0O0O00;
        if (str2 != null && !str2.isEmpty()) {
            this.o00ooo.o00OO0O0(this.o0O0O00);
        }
        String str3 = this.o000OOo;
        if (str3 != null && !str3.isEmpty()) {
            this.o00ooo.o00OOO00(this.o000OOo);
        }
        String str4 = this.o000000;
        if (str4 != null && !str4.isEmpty()) {
            this.o00ooo.o00OO(this.o000000);
        }
        this.o00ooo.o00OO0o0(this.o000000O);
        this.o00ooo.oo00o(this.oo000o);
        this.o00ooo.o00O00o0(this.o00oO0o);
        this.o00ooo.o00O0(this.o00oO0O);
        this.o00ooo.o00O00Oo(this.o0ooOO0);
        o0000O00();
    }

    public void o000(int i) {
        this.o0ooOOo = i;
    }

    public int o0000O() {
        return this.o000000O;
    }

    @Override // com.ninja.engine.C4445ooO0OO0o
    public void o0000O0(@InterfaceC0711Ka C4447ooO0OOO0 c4447ooO0OOO0) {
        this.o00ooo = c4447ooO0OOO0 instanceof C4379oo0ooOO0 ? (C4379oo0ooOO0) c4447ooO0OOO0 : null;
    }

    @InterfaceC0711Ka
    public String o0000O0O() {
        return this.o0O0O00;
    }

    public int o0000OO() {
        return this.o0ooOOo;
    }

    public float o0000OO0() {
        return this.o0Oo0oo;
    }

    public int o0000OOO() {
        return this.o0ooOO0;
    }

    public int o0000OOo() {
        return this.o00oO0o;
    }

    public int o0000Oo() {
        return this.o00oO0O;
    }

    public int o0000Oo0() {
        return this.oo000o;
    }

    @InterfaceC0711Ka
    public String o0000OoO() {
        return this.oo0o0Oo;
    }

    public float o0000o() {
        return this.o0OO00O;
    }

    public int o0000o0() {
        return this.o0ooOoO;
    }

    @InterfaceC0711Ka
    public String o0000o0O() {
        return this.o000000;
    }

    @InterfaceC0711Ka
    public String o0000o0o() {
        return this.o000OOo;
    }

    public void o0000oO0(@InterfaceC1485da String str) {
        this.o0O0O00 = str;
    }

    public void o0000oOO(int i) {
        if (super.o0000oO() == C1510dv.EnumC1511OooO0Oo.ROW) {
            return;
        }
        this.o0OOO0o = i;
    }

    public void o0000oOo(int i) {
        this.o000000O = i;
    }

    @Override // com.ninja.engine.C4445ooO0OO0o
    @InterfaceC1485da
    public C4447ooO0OOO0 o0000oo() {
        if (this.o00ooo == null) {
            this.o00ooo = new C4379oo0ooOO0();
        }
        return this.o00ooo;
    }

    public void o0000oo0(@InterfaceC1485da String str) {
        int i;
        if (str.isEmpty()) {
            return;
        }
        String[] strArrSplit = str.split("\\|");
        this.o000000O = 0;
        for (String str2 : strArrSplit) {
            String lowerCase = str2.toLowerCase();
            lowerCase.hashCode();
            if (lowerCase.equals(o00000)) {
                i = this.o000000O | 1;
            } else {
                if (lowerCase.equals(o000000o)) {
                    i = this.o000000O | 2;
                }
            }
            this.o000000O = i;
        }
    }

    public void o0000ooO(float f) {
        this.o0Oo0oo = f;
    }

    public void o000O0(float f) {
        this.o0OO00O = f;
    }

    public void o000O00(@InterfaceC1485da String str) {
        this.o000000 = str;
    }

    public void o000O000(int i) {
        this.o0ooOO0 = i;
    }

    public void o000O00O(@InterfaceC1485da String str) {
        this.o000OOo = str;
    }

    public void o000O0O(@InterfaceC1485da String str) {
        this.oo0o0Oo = str;
    }

    public void o000O0o(int i) {
        this.oo000o = i;
    }

    public int o000OO() {
        return this.o0OOO0o;
    }

    public void o000Oo0(int i) {
        if (super.o0000oO() == C1510dv.EnumC1511OooO0Oo.COLUMN) {
            return;
        }
        this.o0ooOoO = i;
    }

    public void o000OoO(int i) {
        this.o00oO0o = i;
    }

    public void o000Ooo(int i) {
        this.o00oO0O = i;
    }
}
