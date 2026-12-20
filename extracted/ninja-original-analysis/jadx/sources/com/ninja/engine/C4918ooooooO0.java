package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ooooooO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4918ooooooO0 extends O000000 {
    public String OooO00o;
    public int OooO0OO;
    public String OooO0O0 = null;
    public float OooO0Oo = Float.NaN;
    public float OooO0o0 = Float.NaN;
    public float OooO0o = Float.NaN;
    public float OooO0oO = Float.NaN;
    public OooO00o OooO0oo = OooO00o.CARTESIAN;

    /* JADX INFO: renamed from: com.ninja.engine.ooooooO0$OooO00o */
    public enum OooO00o {
        CARTESIAN,
        SCREEN,
        PATH
    }

    public C4918ooooooO0(String str, int i) {
        this.OooO00o = null;
        this.OooO0OO = 0;
        this.OooO00o = str;
        this.OooO0OO = i;
    }

    public float OooO() {
        return this.OooO0Oo;
    }

    public int OooO0oO() {
        return this.OooO0OO;
    }

    public float OooO0oo() {
        return this.OooO0o0;
    }

    public float OooOO0() {
        return this.OooO0o;
    }

    public float OooOO0O() {
        return this.OooO0oO;
    }

    public OooO00o OooOO0o() {
        return this.OooO0oo;
    }

    public String OooOOO() {
        return this.OooO0O0;
    }

    public String OooOOO0() {
        return this.OooO00o;
    }

    public void OooOOOO(int i) {
        this.OooO0OO = i;
    }

    public void OooOOOo(float f) {
        this.OooO0o0 = f;
    }

    public void OooOOo(float f) {
        this.OooO0o = f;
    }

    public void OooOOo0(float f) {
        this.OooO0Oo = f;
    }

    public void OooOOoo(float f) {
        this.OooO0oO = f;
    }

    public void OooOo0(String str) {
        this.OooO00o = str;
    }

    public void OooOo00(OooO00o oooO00o) {
        this.OooO0oo = oooO00o;
    }

    public void OooOo0O(String str) {
        this.OooO0O0 = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("KeyPositions:{\n");
        OooO0OO(sb, "target", this.OooO00o);
        sb.append("frame:");
        sb.append(this.OooO0OO);
        sb.append(",\n");
        if (this.OooO0oo != null) {
            sb.append("type:'");
            sb.append(this.OooO0oo);
            sb.append("',\n");
        }
        OooO0OO(sb, "easing", this.OooO0O0);
        OooO00o(sb, "percentX", this.OooO0o);
        OooO00o(sb, "percentY", this.OooO0oO);
        OooO00o(sb, "percentWidth", this.OooO0Oo);
        OooO00o(sb, "percentHeight", this.OooO0o0);
        sb.append("},\n");
        return sb.toString();
    }
}
