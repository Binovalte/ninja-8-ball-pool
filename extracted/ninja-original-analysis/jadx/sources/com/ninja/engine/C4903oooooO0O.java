package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oooooO0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4903oooooO0O extends C4896ooooOooo {
    public OooO00o OooOOoo;
    public float[] OooOo0;
    public float[] OooOo00;
    public float[] OooOo0O;

    /* JADX INFO: renamed from: com.ninja.engine.oooooO0O$OooO00o */
    public enum OooO00o {
        SIN,
        SQUARE,
        TRIANGLE,
        SAW,
        REVERSE_SAW,
        COS
    }

    public C4903oooooO0O(int i, String... strArr) {
        super(i, strArr);
        this.OooOOoo = null;
        this.OooOo00 = null;
        this.OooOo0 = null;
        this.OooOo0O = null;
        this.OooO00o = "KeyCycle";
    }

    @Override // com.ninja.engine.C4896ooooOooo
    public void OooO0oO(StringBuilder sb) {
        super.OooO0oO(sb);
        if (this.OooOOoo != null) {
            sb.append("shape:'");
            sb.append(this.OooOOoo);
            sb.append("',\n");
        }
        OooO0Oo(sb, InterfaceC1967kC.OooO0OO.OoooO00, this.OooOo00);
        OooO0Oo(sb, InterfaceC1967kC.OooO0OO.OoooO0, this.OooOo0);
        OooO0Oo(sb, InterfaceC1967kC.OooO0OO.OoooO0O, this.OooOo0O);
    }

    public float[] Oooo() {
        return this.OooOo0O;
    }

    public float[] Oooo0oO() {
        return this.OooOo0;
    }

    public float[] Oooo0oo() {
        return this.OooOo00;
    }

    public void OoooO(float... fArr) {
        this.OooOo0O = fArr;
    }

    public void OoooO0(float... fArr) {
        this.OooOo0 = fArr;
    }

    public OooO00o OoooO00() {
        return this.OooOOoo;
    }

    public void OoooO0O(float... fArr) {
        this.OooOo00 = fArr;
    }

    public void OoooOO0(OooO00o oooO00o) {
        this.OooOOoo = oooO00o;
    }
}
