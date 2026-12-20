package com.ninja.engine;

import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.ooO000OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4408ooO000OO extends AbstractC2926o0o0OOO0 {
    public OooO00o OooOO0;
    public OooO00o OooOO0O;
    public OooO00o OooOO0o;
    public OooO00o OooOOO0;

    /* JADX INFO: renamed from: com.ninja.engine.ooO000OO$OooO00o */
    public class OooO00o extends AbstractC2926o0o0OOO0.OooO00o {
        public OooO00o(C3353oO0OoooO.EnumC3355OooO0o0 enumC3355OooO0o0) {
            super(C3353oO0OoooO.OooO0o.valueOf(enumC3355OooO0o0.name()));
        }
    }

    public C4408ooO000OO(String str) {
        super(str);
        this.OooOO0 = new OooO00o(C3353oO0OoooO.EnumC3355OooO0o0.LEFT);
        this.OooOO0O = new OooO00o(C3353oO0OoooO.EnumC3355OooO0o0.RIGHT);
        this.OooOO0o = new OooO00o(C3353oO0OoooO.EnumC3355OooO0o0.START);
        this.OooOOO0 = new OooO00o(C3353oO0OoooO.EnumC3355OooO0o0.END);
        this.OooO0O0 = new C4440ooO0O0oO.OooO00o(C4440ooO0O0oO.OooO0o.get(C4440ooO0O0oO.OooO0O0.HORIZONTAL_CHAIN));
    }

    public OooO00o OooOO0o() {
        return this.OooOOO0;
    }

    public OooO00o OooOOO() {
        return this.OooOO0O;
    }

    public OooO00o OooOOO0() {
        return this.OooOO0;
    }

    public OooO00o OooOOOO() {
        return this.OooOO0o;
    }

    public void OooOOOo(C3353oO0OoooO.C3354OooO0Oo c3354OooO0Oo) {
        OooOOo0(c3354OooO0Oo, 0);
    }

    public void OooOOo(C3353oO0OoooO.C3354OooO0Oo c3354OooO0Oo, int i, int i2) {
        OooO00o oooO00o = this.OooOOO0;
        oooO00o.OooO0O0 = c3354OooO0Oo;
        oooO00o.OooO0OO = i;
        oooO00o.OooO0Oo = i2;
        this.OooO0Oo.put("end", oooO00o.toString());
    }

    public void OooOOo0(C3353oO0OoooO.C3354OooO0Oo c3354OooO0Oo, int i) {
        OooOOo(c3354OooO0Oo, i, Integer.MIN_VALUE);
    }

    public void OooOOoo(C3353oO0OoooO.C3354OooO0Oo c3354OooO0Oo) {
        OooOo00(c3354OooO0Oo, 0);
    }

    public void OooOo(C3353oO0OoooO.C3354OooO0Oo c3354OooO0Oo, int i, int i2) {
        OooO00o oooO00o = this.OooOO0O;
        oooO00o.OooO0O0 = c3354OooO0Oo;
        oooO00o.OooO0OO = i;
        oooO00o.OooO0Oo = i2;
        this.OooO0Oo.put("right", oooO00o.toString());
    }

    public void OooOo0(C3353oO0OoooO.C3354OooO0Oo c3354OooO0Oo, int i, int i2) {
        OooO00o oooO00o = this.OooOO0;
        oooO00o.OooO0O0 = c3354OooO0Oo;
        oooO00o.OooO0OO = i;
        oooO00o.OooO0Oo = i2;
        this.OooO0Oo.put("left", oooO00o.toString());
    }

    public void OooOo00(C3353oO0OoooO.C3354OooO0Oo c3354OooO0Oo, int i) {
        OooOo0(c3354OooO0Oo, i, Integer.MIN_VALUE);
    }

    public void OooOo0O(C3353oO0OoooO.C3354OooO0Oo c3354OooO0Oo) {
        OooOo0o(c3354OooO0Oo, 0);
    }

    public void OooOo0o(C3353oO0OoooO.C3354OooO0Oo c3354OooO0Oo, int i) {
        OooOo(c3354OooO0Oo, i, Integer.MIN_VALUE);
    }

    public void OooOoO(C3353oO0OoooO.C3354OooO0Oo c3354OooO0Oo, int i) {
        OooOoOO(c3354OooO0Oo, i, Integer.MIN_VALUE);
    }

    public void OooOoO0(C3353oO0OoooO.C3354OooO0Oo c3354OooO0Oo) {
        OooOoO(c3354OooO0Oo, 0);
    }

    public void OooOoOO(C3353oO0OoooO.C3354OooO0Oo c3354OooO0Oo, int i, int i2) {
        OooO00o oooO00o = this.OooOO0o;
        oooO00o.OooO0O0 = c3354OooO0Oo;
        oooO00o.OooO0OO = i;
        oooO00o.OooO0Oo = i2;
        this.OooO0Oo.put("start", oooO00o.toString());
    }

    public C4408ooO000OO(String str, String str2) {
        super(str);
        this.OooOO0 = new OooO00o(C3353oO0OoooO.EnumC3355OooO0o0.LEFT);
        this.OooOO0O = new OooO00o(C3353oO0OoooO.EnumC3355OooO0o0.RIGHT);
        this.OooOO0o = new OooO00o(C3353oO0OoooO.EnumC3355OooO0o0.START);
        this.OooOOO0 = new OooO00o(C3353oO0OoooO.EnumC3355OooO0o0.END);
        this.OooO0OO = str2;
        this.OooO0O0 = new C4440ooO0O0oO.OooO00o(C4440ooO0O0oO.OooO0o.get(C4440ooO0O0oO.OooO0O0.HORIZONTAL_CHAIN));
        Map<String, String> mapOooO0O0 = OooO0O0();
        this.OooO0Oo = mapOooO0O0;
        if (mapOooO0O0.containsKey("contains")) {
            C1770hl.OooO00o(this.OooO0Oo.get("contains"), this.OooO0oo);
        }
    }
}
