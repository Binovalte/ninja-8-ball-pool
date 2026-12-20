package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Bn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0479Bn {
    public static final int OooO = Integer.MIN_VALUE;
    public int OooO00o = 0;
    public int OooO0O0 = 0;
    public int OooO0OO = Integer.MIN_VALUE;
    public int OooO0Oo = Integer.MIN_VALUE;
    public int OooO0o0 = 0;
    public int OooO0o = 0;
    public boolean OooO0oO = false;
    public boolean OooO0oo = false;

    public int OooO00o() {
        return this.OooO0oO ? this.OooO00o : this.OooO0O0;
    }

    public int OooO0O0() {
        return this.OooO00o;
    }

    public int OooO0OO() {
        return this.OooO0O0;
    }

    public int OooO0Oo() {
        return this.OooO0oO ? this.OooO0O0 : this.OooO00o;
    }

    public void OooO0o(boolean z) {
        int i;
        if (z == this.OooO0oO) {
            return;
        }
        this.OooO0oO = z;
        if (this.OooO0oo) {
            if (z) {
                int i2 = this.OooO0Oo;
                if (i2 == Integer.MIN_VALUE) {
                    i2 = this.OooO0o0;
                }
                this.OooO00o = i2;
                i = this.OooO0OO;
                if (i == Integer.MIN_VALUE) {
                }
            } else {
                int i3 = this.OooO0OO;
                if (i3 == Integer.MIN_VALUE) {
                    i3 = this.OooO0o0;
                }
                this.OooO00o = i3;
                i = this.OooO0Oo;
                if (i == Integer.MIN_VALUE) {
                }
            }
            this.OooO0O0 = i;
        }
        this.OooO00o = this.OooO0o0;
        i = this.OooO0o;
        this.OooO0O0 = i;
    }

    public void OooO0o0(int i, int i2) {
        this.OooO0oo = false;
        if (i != Integer.MIN_VALUE) {
            this.OooO0o0 = i;
            this.OooO00o = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.OooO0o = i2;
            this.OooO0O0 = i2;
        }
    }

    public void OooO0oO(int i, int i2) {
        this.OooO0OO = i;
        this.OooO0Oo = i2;
        this.OooO0oo = true;
        if (this.OooO0oO) {
            if (i2 != Integer.MIN_VALUE) {
                this.OooO00o = i2;
            }
            if (i != Integer.MIN_VALUE) {
                this.OooO0O0 = i;
                return;
            }
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.OooO00o = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.OooO0O0 = i2;
        }
    }
}
