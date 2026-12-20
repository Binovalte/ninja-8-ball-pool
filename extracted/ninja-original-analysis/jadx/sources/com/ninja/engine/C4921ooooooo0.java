package com.ninja.engine;

import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.ooooooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4921ooooooo0 extends O000000 {
    public String[] OooO00o;
    public int[] OooO0Oo;
    public String OooO0O0 = null;
    public OooO00o OooO0OO = null;
    public float[] OooO0o0 = null;
    public float[] OooO0o = null;
    public float[] OooO0oO = null;
    public float[] OooO0oo = null;

    /* JADX INFO: renamed from: com.ninja.engine.ooooooo0$OooO00o */
    public enum OooO00o {
        CARTESIAN,
        SCREEN,
        PATH
    }

    public C4921ooooooo0(int i, String... strArr) {
        this.OooO0Oo = null;
        this.OooO00o = strArr;
        int[] iArr = new int[i];
        this.OooO0Oo = iArr;
        float length = 100.0f / (iArr.length + 1);
        int i2 = 0;
        while (true) {
            int[] iArr2 = this.OooO0Oo;
            if (i2 >= iArr2.length) {
                return;
            }
            iArr2[i2] = (int) ((i2 * length) + length);
            i2++;
        }
    }

    public float[] OooO() {
        return this.OooO0o0;
    }

    public int[] OooO0oO() {
        return this.OooO0Oo;
    }

    public float[] OooO0oo() {
        return this.OooO0o;
    }

    public float[] OooOO0() {
        return this.OooO0oO;
    }

    public float[] OooOO0O() {
        return this.OooO0oo;
    }

    public OooO00o OooOO0o() {
        return this.OooO0OO;
    }

    public String OooOOO() {
        return this.OooO0O0;
    }

    public String[] OooOOO0() {
        return this.OooO00o;
    }

    public void OooOOOO(int... iArr) {
        this.OooO0Oo = iArr;
    }

    public void OooOOOo(float... fArr) {
        this.OooO0o = fArr;
    }

    public void OooOOo(float... fArr) {
        this.OooO0oO = fArr;
    }

    public void OooOOo0(float... fArr) {
        this.OooO0o0 = fArr;
    }

    public void OooOOoo(float... fArr) {
        this.OooO0oo = fArr;
    }

    public void OooOo0(String str) {
        this.OooO0O0 = str;
    }

    public void OooOo00(OooO00o oooO00o) {
        this.OooO0OO = oooO00o;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("KeyPositions:{\n");
        OooO0o0(sb, "target", this.OooO00o);
        sb.append("frame:");
        sb.append(Arrays.toString(this.OooO0Oo));
        sb.append(",\n");
        if (this.OooO0OO != null) {
            sb.append("type:'");
            sb.append(this.OooO0OO);
            sb.append("',\n");
        }
        OooO0OO(sb, "easing", this.OooO0O0);
        OooO0Oo(sb, "percentX", this.OooO0oO);
        OooO0Oo(sb, "percentX", this.OooO0oo);
        OooO0Oo(sb, "percentWidth", this.OooO0o0);
        OooO0Oo(sb, "percentHeight", this.OooO0o);
        sb.append("},\n");
        return sb.toString();
    }
}
