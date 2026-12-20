package com.ninja.engine;

import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.ooooOooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4896ooooOooo extends O000000 {
    public String[] OooO0O0;
    public String OooO0OO;
    public int[] OooO0o0;
    public String OooO00o = "KeyAttributes";
    public OooO00o OooO0Oo = null;
    public OooO0O0[] OooO0o = null;
    public float[] OooO0oO = null;
    public float[] OooO0oo = null;
    public float[] OooO = null;
    public float[] OooOO0 = null;
    public float[] OooOO0O = null;
    public float[] OooOO0o = null;
    public float[] OooOOO0 = null;
    public float[] OooOOO = null;
    public float[] OooOOOO = null;
    public float[] OooOOOo = null;
    public float[] OooOOo0 = null;
    public float[] OooOOo = null;

    /* JADX INFO: renamed from: com.ninja.engine.ooooOooo$OooO00o */
    public enum OooO00o {
        SPLINE,
        LINEAR
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooooOooo$OooO0O0 */
    public enum OooO0O0 {
        VISIBLE,
        INVISIBLE,
        GONE
    }

    public C4896ooooOooo(int i, String... strArr) {
        this.OooO0o0 = null;
        this.OooO0O0 = strArr;
        int[] iArr = new int[i];
        this.OooO0o0 = iArr;
        float length = 100.0f / (iArr.length + 1);
        int i2 = 0;
        while (true) {
            int[] iArr2 = this.OooO0o0;
            if (i2 >= iArr2.length) {
                return;
            }
            iArr2[i2] = (int) ((i2 * length) + length);
            i2++;
        }
    }

    public OooO00o OooO() {
        return this.OooO0Oo;
    }

    public void OooO0oO(StringBuilder sb) {
        OooO0o0(sb, "target", this.OooO0O0);
        sb.append("frame:");
        sb.append(Arrays.toString(this.OooO0o0));
        sb.append(",\n");
        OooO0OO(sb, "easing", this.OooO0OO);
        if (this.OooO0Oo != null) {
            sb.append("fit:'");
            sb.append(this.OooO0Oo);
            sb.append("',\n");
        }
        if (this.OooO0o != null) {
            sb.append("visibility:'");
            sb.append(Arrays.toString(this.OooO0o));
            sb.append("',\n");
        }
        OooO0Oo(sb, "alpha", this.OooO0oO);
        OooO0Oo(sb, "rotationX", this.OooO);
        OooO0Oo(sb, "rotationY", this.OooOO0);
        OooO0Oo(sb, "rotationZ", this.OooO0oo);
        OooO0Oo(sb, "pivotX", this.OooOO0O);
        OooO0Oo(sb, "pivotY", this.OooOO0o);
        OooO0Oo(sb, "pathRotate", this.OooOOO0);
        OooO0Oo(sb, "scaleX", this.OooOOO);
        OooO0Oo(sb, "scaleY", this.OooOOOO);
        OooO0Oo(sb, "translationX", this.OooOOOo);
        OooO0Oo(sb, "translationY", this.OooOOo0);
        OooO0Oo(sb, "translationZ", this.OooOOo);
    }

    public float[] OooO0oo() {
        return this.OooO0oO;
    }

    public float[] OooOO0() {
        return this.OooOO0O;
    }

    public float[] OooOO0O() {
        return this.OooOO0o;
    }

    public float[] OooOO0o() {
        return this.OooO0oo;
    }

    public float[] OooOOO() {
        return this.OooOO0;
    }

    public float[] OooOOO0() {
        return this.OooO;
    }

    public float[] OooOOOO() {
        return this.OooOOO;
    }

    public float[] OooOOOo() {
        return this.OooOOOO;
    }

    public String OooOOo() {
        return this.OooO0OO;
    }

    public String[] OooOOo0() {
        return this.OooO0O0;
    }

    public float[] OooOOoo() {
        return this.OooOOO0;
    }

    public void OooOo(float... fArr) {
        this.OooO0oO = fArr;
    }

    public float[] OooOo0() {
        return this.OooOOo0;
    }

    public float[] OooOo00() {
        return this.OooOOOo;
    }

    public float[] OooOo0O() {
        return this.OooOOo;
    }

    public OooO0O0[] OooOo0o() {
        return this.OooO0o;
    }

    public void OooOoO(float... fArr) {
        this.OooOO0O = fArr;
    }

    public void OooOoO0(OooO00o oooO00o) {
        this.OooO0Oo = oooO00o;
    }

    public void OooOoOO(float... fArr) {
        this.OooOO0o = fArr;
    }

    public void OooOoo(float... fArr) {
        this.OooO = fArr;
    }

    public void OooOoo0(float... fArr) {
        this.OooO0oo = fArr;
    }

    public void OooOooO(float... fArr) {
        this.OooOO0 = fArr;
    }

    public void OooOooo(float[] fArr) {
        this.OooOOO = fArr;
    }

    public void Oooo0(float... fArr) {
        this.OooOOO0 = fArr;
    }

    public void Oooo000(float[] fArr) {
        this.OooOOOO = fArr;
    }

    public void Oooo00O(String[] strArr) {
        this.OooO0O0 = strArr;
    }

    public void Oooo00o(String str) {
        this.OooO0OO = str;
    }

    public void Oooo0O0(float[] fArr) {
        this.OooOOOo = fArr;
    }

    public void Oooo0OO(float[] fArr) {
        this.OooOOo0 = fArr;
    }

    public void Oooo0o(OooO0O0... oooO0O0Arr) {
        this.OooO0o = oooO0O0Arr;
    }

    public void Oooo0o0(float[] fArr) {
        this.OooOOo = fArr;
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
