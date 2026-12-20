package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ooooOooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4895ooooOooO extends O000000 {
    public String OooO0O0;
    public int OooO0OO;
    public String OooO0Oo;
    public String OooO00o = "KeyAttributes";
    public OooO00o OooO0o0 = null;
    public OooO0O0 OooO0o = null;
    public float OooO0oO = Float.NaN;
    public float OooO0oo = Float.NaN;
    public float OooO = Float.NaN;
    public float OooOO0 = Float.NaN;
    public float OooOO0O = Float.NaN;
    public float OooOO0o = Float.NaN;
    public float OooOOO0 = Float.NaN;
    public float OooOOO = Float.NaN;
    public float OooOOOO = Float.NaN;
    public float OooOOOo = Float.NaN;
    public float OooOOo0 = Float.NaN;
    public float OooOOo = Float.NaN;

    /* JADX INFO: renamed from: com.ninja.engine.ooooOooO$OooO00o */
    public enum OooO00o {
        SPLINE,
        LINEAR
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooooOooO$OooO0O0 */
    public enum OooO0O0 {
        VISIBLE,
        INVISIBLE,
        GONE
    }

    public C4895ooooOooO(int i, String str) {
        this.OooO0O0 = str;
        this.OooO0OO = i;
    }

    public OooO00o OooO() {
        return this.OooO0o0;
    }

    public void OooO0oO(StringBuilder sb) {
        OooO0OO(sb, "target", this.OooO0O0);
        sb.append("frame:");
        sb.append(this.OooO0OO);
        sb.append(",\n");
        OooO0OO(sb, "easing", this.OooO0Oo);
        if (this.OooO0o0 != null) {
            sb.append("fit:'");
            sb.append(this.OooO0o0);
            sb.append("',\n");
        }
        if (this.OooO0o != null) {
            sb.append("visibility:'");
            sb.append(this.OooO0o);
            sb.append("',\n");
        }
        OooO00o(sb, "alpha", this.OooO0oO);
        OooO00o(sb, "rotationX", this.OooO);
        OooO00o(sb, "rotationY", this.OooOO0);
        OooO00o(sb, "rotationZ", this.OooO0oo);
        OooO00o(sb, "pivotX", this.OooOO0O);
        OooO00o(sb, "pivotY", this.OooOO0o);
        OooO00o(sb, "pathRotate", this.OooOOO0);
        OooO00o(sb, "scaleX", this.OooOOO);
        OooO00o(sb, "scaleY", this.OooOOOO);
        OooO00o(sb, "translationX", this.OooOOOo);
        OooO00o(sb, "translationY", this.OooOOo0);
        OooO00o(sb, "translationZ", this.OooOOo);
    }

    public float OooO0oo() {
        return this.OooO0oO;
    }

    public float OooOO0() {
        return this.OooOO0O;
    }

    public float OooOO0O() {
        return this.OooOO0o;
    }

    public float OooOO0o() {
        return this.OooO0oo;
    }

    public float OooOOO() {
        return this.OooOO0;
    }

    public float OooOOO0() {
        return this.OooO;
    }

    public float OooOOOO() {
        return this.OooOOO;
    }

    public float OooOOOo() {
        return this.OooOOOO;
    }

    public String OooOOo() {
        return this.OooO0Oo;
    }

    public String OooOOo0() {
        return this.OooO0O0;
    }

    public float OooOOoo() {
        return this.OooOOO0;
    }

    public void OooOo(float f) {
        this.OooO0oO = f;
    }

    public float OooOo0() {
        return this.OooOOo0;
    }

    public float OooOo00() {
        return this.OooOOOo;
    }

    public float OooOo0O() {
        return this.OooOOo;
    }

    public OooO0O0 OooOo0o() {
        return this.OooO0o;
    }

    public void OooOoO(float f) {
        this.OooOO0O = f;
    }

    public void OooOoO0(OooO00o oooO00o) {
        this.OooO0o0 = oooO00o;
    }

    public void OooOoOO(float f) {
        this.OooOO0o = f;
    }

    public void OooOoo(float f) {
        this.OooO = f;
    }

    public void OooOoo0(float f) {
        this.OooO0oo = f;
    }

    public void OooOooO(float f) {
        this.OooOO0 = f;
    }

    public void OooOooo(float f) {
        this.OooOOO = f;
    }

    public void Oooo0(float f) {
        this.OooOOO0 = f;
    }

    public void Oooo000(float f) {
        this.OooOOOO = f;
    }

    public void Oooo00O(String str) {
        this.OooO0O0 = str;
    }

    public void Oooo00o(String str) {
        this.OooO0Oo = str;
    }

    public void Oooo0O0(float f) {
        this.OooOOOo = f;
    }

    public void Oooo0OO(float f) {
        this.OooOOo0 = f;
    }

    public void Oooo0o(OooO0O0 oooO0O0) {
        this.OooO0o = oooO0O0;
    }

    public void Oooo0o0(float f) {
        this.OooOOo = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.OooO00o);
        sb.append(":{\n");
        OooO0oO(sb);
        sb.append("},\n");
        return sb.toString();
    }
}
