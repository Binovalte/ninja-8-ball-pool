package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oooooO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4902oooooO00 extends C4895ooooOooO {
    public static final String OooOo0o = "KeyCycle";
    public OooO00o OooOOoo;
    public float OooOo0;
    public float OooOo00;
    public float OooOo0O;

    /* JADX INFO: renamed from: com.ninja.engine.oooooO00$OooO00o */
    public enum OooO00o {
        SIN,
        SQUARE,
        TRIANGLE,
        SAW,
        REVERSE_SAW,
        COS
    }

    public C4902oooooO00(int i, String str) {
        super(i, str);
        this.OooOOoo = null;
        this.OooOo00 = Float.NaN;
        this.OooOo0 = Float.NaN;
        this.OooOo0O = Float.NaN;
        this.OooO00o = "KeyCycle";
    }

    @Override // com.ninja.engine.C4895ooooOooO
    public void OooO0oO(StringBuilder sb) {
        super.OooO0oO(sb);
        if (this.OooOOoo != null) {
            sb.append("shape:'");
            sb.append(this.OooOOoo);
            sb.append("',\n");
        }
        OooO00o(sb, InterfaceC1967kC.OooO0OO.OoooO00, this.OooOo00);
        OooO00o(sb, InterfaceC1967kC.OooO0OO.OoooO0, this.OooOo0);
        OooO00o(sb, InterfaceC1967kC.OooO0OO.OoooO0O, this.OooOo0O);
    }

    public float Oooo() {
        return this.OooOo0O;
    }

    public float Oooo0oO() {
        return this.OooOo0;
    }

    public float Oooo0oo() {
        return this.OooOo00;
    }

    public void OoooO(float f) {
        this.OooOo0O = f;
    }

    public void OoooO0(float f) {
        this.OooOo0 = f;
    }

    public OooO00o OoooO00() {
        return this.OooOOoo;
    }

    public void OoooO0O(float f) {
        this.OooOo00 = f;
    }

    public void OoooOO0(OooO00o oooO00o) {
        this.OooOOoo = oooO00o;
    }
}
