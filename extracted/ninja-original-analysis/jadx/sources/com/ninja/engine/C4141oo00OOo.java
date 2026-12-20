package com.ninja.engine;

import java.util.HashMap;

/* JADX INFO: renamed from: com.ninja.engine.oo00OOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4141oo00OOo extends C4445ooO0OO0o {
    public int o00000;
    public int o000000;
    public int o000000O;
    public int o000000o;
    public int o00000O;
    public int o00000O0;
    public int o00000OO;
    public int o00000Oo;
    public float o00000o0;
    public float o00000oO;
    public float o00000oo;
    public float o0000Ooo;
    public int o000OOo;
    public HashMap<String, Float> o00oO0O;
    public HashMap<String, Float> o00oO0o;
    public C4067oo000oO0 o00ooo;
    public int o0O0O00;
    public int o0OO00O;
    public int o0OOO0o;
    public int o0Oo0oo;
    public int o0ooOO0;
    public int o0ooOOo;
    public int o0ooOoO;
    public HashMap<String, Float> oo000o;
    public int oo0o0Oo;

    public C4141oo00OOo(C1510dv c1510dv, C1510dv.EnumC1511OooO0Oo enumC1511OooO0Oo) {
        super(c1510dv, enumC1511OooO0Oo);
        this.o0ooOO0 = 0;
        this.o0ooOOo = -1;
        this.o0ooOoO = -1;
        this.o0OOO0o = -1;
        this.o0Oo0oo = -1;
        this.o0OO00O = -1;
        this.oo0o0Oo = -1;
        this.o0O0O00 = 2;
        this.o000OOo = 2;
        this.o000000 = 0;
        this.o000000O = 0;
        this.o000000o = 0;
        this.o00000 = 0;
        this.o00000O0 = 0;
        this.o00000O = 0;
        this.o00000OO = -1;
        this.o00000Oo = 0;
        this.o00000o0 = 0.5f;
        this.o0000Ooo = 0.5f;
        this.o00000oO = 0.5f;
        this.o00000oo = 0.5f;
        if (enumC1511OooO0Oo == C1510dv.EnumC1511OooO0Oo.VERTICAL_FLOW) {
            this.o00000Oo = 1;
        }
    }

    @Override // com.ninja.engine.C4445ooO0OO0o, com.ninja.engine.C3350oO0OooOo, com.ninja.engine.InterfaceC1831il, com.ninja.engine.InterfaceC3903oOoo000
    public void apply() {
        o0000oo();
        OooO0Oo(this.o00ooo);
        this.o00ooo.o00OOO0(this.o00000Oo);
        this.o00ooo.o00OOOO(this.o0ooOO0);
        int i = this.o00000OO;
        if (i != -1) {
            this.o00ooo.o00OOO00(i);
        }
        int i2 = this.o000000o;
        if (i2 != 0) {
            this.o00ooo.o00O00o(i2);
        }
        int i3 = this.o00000O0;
        if (i3 != 0) {
            this.o00ooo.o00O0(i3);
        }
        int i4 = this.o00000;
        if (i4 != 0) {
            this.o00ooo.o00O00oO(i4);
        }
        int i5 = this.o00000O;
        if (i5 != 0) {
            this.o00ooo.o00O00Oo(i5);
        }
        int i6 = this.o000000O;
        if (i6 != 0) {
            this.o00ooo.o00OO0o0(i6);
        }
        int i7 = this.o000000;
        if (i7 != 0) {
            this.o00ooo.o00OOO(i7);
        }
        float f = this.OooO;
        if (f != 0.5f) {
            this.o00ooo.o00OO0OO(f);
        }
        float f2 = this.o00000oO;
        if (f2 != 0.5f) {
            this.o00ooo.o00OO00O(f2);
        }
        float f3 = this.o00000oo;
        if (f3 != 0.5f) {
            this.o00ooo.o00OO0oO(f3);
        }
        float f4 = this.OooOO0;
        if (f4 != 0.5f) {
            this.o00ooo.o0o0Oo(f4);
        }
        float f5 = this.o00000o0;
        if (f5 != 0.5f) {
            this.o00ooo.o00OO0(f5);
        }
        float f6 = this.o0000Ooo;
        if (f6 != 0.5f) {
            this.o00ooo.oo0O(f6);
        }
        int i8 = this.o000OOo;
        if (i8 != 2) {
            this.o00ooo.o00OO0O(i8);
        }
        int i9 = this.o0O0O00;
        if (i9 != 2) {
            this.o00ooo.o00OOO0O(i9);
        }
        int i10 = this.o0ooOOo;
        if (i10 != -1) {
            this.o00ooo.o00OOOO0(i10);
        }
        int i11 = this.o0ooOoO;
        if (i11 != -1) {
            this.o00ooo.o00OO0O0(i11);
        }
        int i12 = this.o0OOO0o;
        if (i12 != -1) {
            this.o00ooo.o00OO(i12);
        }
        int i13 = this.o0Oo0oo;
        if (i13 != -1) {
            this.o00ooo.o00OO0o(i13);
        }
        int i14 = this.o0OO00O;
        if (i14 != -1) {
            this.o00ooo.o00OO00o(i14);
        }
        int i15 = this.oo0o0Oo;
        if (i15 != -1) {
            this.o00ooo.o00OO0oo(i15);
        }
        o0000O00();
    }

    public float o000(String str) {
        HashMap<String, Float> map = this.o00oO0o;
        if (map == null || !map.containsKey(str)) {
            return 0.0f;
        }
        return this.o00oO0o.get(str).floatValue();
    }

    public int o0000O() {
        return this.o0OO00O;
    }

    @Override // com.ninja.engine.C4445ooO0OO0o
    public void o0000O0(C4447ooO0OOO0 c4447ooO0OOO0) {
        this.o00ooo = c4447ooO0OOO0 instanceof C4067oo000oO0 ? (C4067oo000oO0) c4447ooO0OOO0 : null;
    }

    public void o0000O0O(String str, float f, float f2, float f3) {
        super.o0000(str);
        if (!Float.isNaN(f)) {
            if (this.oo000o == null) {
                this.oo000o = new HashMap<>();
            }
            this.oo000o.put(str, Float.valueOf(f));
        }
        if (!Float.isNaN(f2)) {
            if (this.o00oO0o == null) {
                this.o00oO0o = new HashMap<>();
            }
            this.o00oO0o.put(str, Float.valueOf(f2));
        }
        if (Float.isNaN(f3)) {
            return;
        }
        if (this.o00oO0O == null) {
            this.o00oO0O = new HashMap<>();
        }
        this.o00oO0O.put(str, Float.valueOf(f3));
    }

    public int o0000OO() {
        return this.o0ooOoO;
    }

    public float o0000OO0() {
        return this.o00000o0;
    }

    public int o0000OOO() {
        return this.o000OOo;
    }

    public float o0000OOo() {
        return this.OooO;
    }

    public int o0000Oo() {
        return this.o0Oo0oo;
    }

    public int o0000Oo0() {
        return this.o000000O;
    }

    public float o0000OoO() {
        return this.o00000oo;
    }

    public int o0000o() {
        return this.o00000OO;
    }

    public int o0000o0() {
        return this.oo0o0Oo;
    }

    public float o0000o0O() {
        return this.o0000Ooo;
    }

    public int o0000o0o() {
        return this.o0OOO0o;
    }

    public int o0000oO0() {
        return this.o00000Oo;
    }

    public int o0000oOO() {
        return this.o00000O;
    }

    public int o0000oOo() {
        return this.o000000o;
    }

    @Override // com.ninja.engine.C4445ooO0OO0o
    public C4447ooO0OOO0 o0000oo() {
        if (this.o00ooo == null) {
            this.o00ooo = new C4067oo000oO0();
        }
        return this.o00ooo;
    }

    public int o0000oo0() {
        return this.o00000;
    }

    public int o0000ooO() {
        return this.o00000O0;
    }

    public void o000O(int i) {
        this.oo0o0Oo = i;
    }

    public void o000O0(int i) {
        this.o0OO00O = i;
    }

    public int o000O00() {
        return this.o0ooOO0;
    }

    public float o000O000(String str) {
        HashMap<String, Float> map = this.o00oO0O;
        if (map == null || !map.containsKey(str)) {
            return 0.0f;
        }
        return this.o00oO0O.get(str).floatValue();
    }

    public void o000O00O(float f) {
        this.o00000oO = f;
    }

    public int o000O0O() {
        return this.o0ooOOo;
    }

    public void o000O0O0(int i) {
        this.o000OOo = i;
    }

    public void o000O0Oo(float f) {
        this.o00000o0 = f;
    }

    public float o000O0o() {
        return this.OooOO0;
    }

    public void o000O0o0(int i) {
        this.o000000O = i;
    }

    public void o000O0oO(int i) {
        this.o0Oo0oo = i;
    }

    public void o000O0oo(float f) {
        this.o00000oo = f;
    }

    public float o000OO() {
        return this.o00000oO;
    }

    public void o000OO00(float f) {
        this.o0000Ooo = f;
    }

    public void o000OO0O(int i) {
        this.o0ooOoO = i;
    }

    public void o000OO0o(int i) {
        this.o00000OO = i;
    }

    public void o000OOO(int i) {
        this.o00000Oo = i;
    }

    public void o000OOo0(int i) {
        this.o00000O = i;
    }

    public void o000OOoO(int i) {
        this.o000000o = i;
    }

    public void o000Oo(int i) {
        this.o000000 = i;
    }

    public float o000Oo0(String str) {
        HashMap<String, Float> map = this.oo000o;
        if (map != null && map.containsKey(str)) {
            return this.oo000o.get(str).floatValue();
        }
        return -1.0f;
    }

    public void o000Oo00(int i) {
        this.o00000 = i;
    }

    public void o000Oo0O(int i) {
        this.o00000O0 = i;
    }

    public void o000Oo0o(int i) {
        this.o0O0O00 = i;
    }

    public int o000OoO() {
        return this.o0O0O00;
    }

    public void o000OoOO(int i) {
        this.o0ooOOo = i;
    }

    public void o000OoOo(int i) {
        this.o0ooOO0 = i;
    }

    public int o000Ooo() {
        return this.o000000;
    }

    public void o0OoO0o(int i) {
        this.o0OOO0o = i;
    }
}
