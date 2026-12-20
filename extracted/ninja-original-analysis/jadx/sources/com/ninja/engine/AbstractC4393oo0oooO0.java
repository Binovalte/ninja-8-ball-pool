package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo0oooO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4393oo0oooO0 extends C4440ooO0O0oO {
    public float OooO;
    public int OooO0oO;
    public int OooO0oo;

    public AbstractC4393oo0oooO0(String str) {
        super(str, new C4440ooO0O0oO.OooO00o(""));
        this.OooO0oO = Integer.MIN_VALUE;
        this.OooO0oo = Integer.MIN_VALUE;
        this.OooO = Float.NaN;
    }

    public int OooO() {
        return this.OooO0oO;
    }

    public int OooO0oO() {
        return this.OooO0oo;
    }

    public float OooO0oo() {
        return this.OooO;
    }

    public void OooOO0(int i) {
        this.OooO0oo = i;
        this.OooO0Oo.put("end", String.valueOf(i));
    }

    public void OooOO0O(float f) {
        this.OooO = f;
        this.OooO0Oo.put("percent", String.valueOf(f));
    }

    public void OooOO0o(int i) {
        this.OooO0oO = i;
        this.OooO0Oo.put("start", String.valueOf(i));
    }
}
