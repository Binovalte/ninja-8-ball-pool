package com.ninja.engine;

import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.wF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5401wF extends AbstractC2926o0o0OOO0 {
    public OooO00o OooOO0;
    public OooO00o OooOO0O;
    public OooO00o OooOO0o;

    /* JADX INFO: renamed from: com.ninja.engine.wF$OooO00o */
    public class OooO00o extends AbstractC2926o0o0OOO0.OooO00o {
        public OooO00o(C3353oO0OoooO.EnumC3357OooO0oo enumC3357OooO0oo) {
            super(C3353oO0OoooO.OooO0o.valueOf(enumC3357OooO0oo.name()));
        }
    }

    public C5401wF(String str) {
        super(str);
        this.OooOO0 = new OooO00o(C3353oO0OoooO.EnumC3357OooO0oo.TOP);
        this.OooOO0O = new OooO00o(C3353oO0OoooO.EnumC3357OooO0oo.BOTTOM);
        this.OooOO0o = new OooO00o(C3353oO0OoooO.EnumC3357OooO0oo.BASELINE);
        this.OooO0O0 = new C4440ooO0O0oO.OooO00o(C4440ooO0O0oO.OooO0o.get(C4440ooO0O0oO.OooO0O0.VERTICAL_CHAIN));
    }

    public OooO00o OooOO0o() {
        return this.OooOO0o;
    }

    public OooO00o OooOOO() {
        return this.OooOO0;
    }

    public OooO00o OooOOO0() {
        return this.OooOO0O;
    }

    public void OooOOOO(C3353oO0OoooO.C3356OooO0oO c3356OooO0oO) {
        OooOOOo(c3356OooO0oO, 0);
    }

    public void OooOOOo(C3353oO0OoooO.C3356OooO0oO c3356OooO0oO, int i) {
        OooOOo0(c3356OooO0oO, i, Integer.MIN_VALUE);
    }

    public void OooOOo(C3353oO0OoooO.C3356OooO0oO c3356OooO0oO) {
        OooOOoo(c3356OooO0oO, 0);
    }

    public void OooOOo0(C3353oO0OoooO.C3356OooO0oO c3356OooO0oO, int i, int i2) {
        OooO00o oooO00o = this.OooOO0o;
        oooO00o.OooO0O0 = c3356OooO0oO;
        oooO00o.OooO0OO = i;
        oooO00o.OooO0Oo = i2;
        this.OooO0Oo.put("baseline", oooO00o.toString());
    }

    public void OooOOoo(C3353oO0OoooO.C3356OooO0oO c3356OooO0oO, int i) {
        OooOo00(c3356OooO0oO, i, Integer.MIN_VALUE);
    }

    public void OooOo0(C3353oO0OoooO.C3356OooO0oO c3356OooO0oO) {
        OooOo0O(c3356OooO0oO, 0);
    }

    public void OooOo00(C3353oO0OoooO.C3356OooO0oO c3356OooO0oO, int i, int i2) {
        OooO00o oooO00o = this.OooOO0O;
        oooO00o.OooO0O0 = c3356OooO0oO;
        oooO00o.OooO0OO = i;
        oooO00o.OooO0Oo = i2;
        this.OooO0Oo.put("bottom", oooO00o.toString());
    }

    public void OooOo0O(C3353oO0OoooO.C3356OooO0oO c3356OooO0oO, int i) {
        OooOo0o(c3356OooO0oO, i, Integer.MIN_VALUE);
    }

    public void OooOo0o(C3353oO0OoooO.C3356OooO0oO c3356OooO0oO, int i, int i2) {
        OooO00o oooO00o = this.OooOO0;
        oooO00o.OooO0O0 = c3356OooO0oO;
        oooO00o.OooO0OO = i;
        oooO00o.OooO0Oo = i2;
        this.OooO0Oo.put("top", oooO00o.toString());
    }

    public C5401wF(String str, String str2) {
        super(str);
        this.OooOO0 = new OooO00o(C3353oO0OoooO.EnumC3357OooO0oo.TOP);
        this.OooOO0O = new OooO00o(C3353oO0OoooO.EnumC3357OooO0oo.BOTTOM);
        this.OooOO0o = new OooO00o(C3353oO0OoooO.EnumC3357OooO0oo.BASELINE);
        this.OooO0OO = str2;
        this.OooO0O0 = new C4440ooO0O0oO.OooO00o(C4440ooO0O0oO.OooO0o.get(C4440ooO0O0oO.OooO0O0.VERTICAL_CHAIN));
        Map<String, String> mapOooO0O0 = OooO0O0();
        this.OooO0Oo = mapOooO0O0;
        if (mapOooO0O0.containsKey("contains")) {
            C1770hl.OooO00o(this.OooO0Oo.get("contains"), this.OooO0oo);
        }
    }
}
