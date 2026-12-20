package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.bl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1360bl {
    public int OooO00o;
    public int OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;

    public boolean OooO00o(int i, int i2) {
        int i3;
        int i4 = this.OooO00o;
        return i >= i4 && i < i4 + this.OooO0OO && i2 >= (i3 = this.OooO0O0) && i2 < i3 + this.OooO0Oo;
    }

    public int OooO0O0() {
        return (this.OooO00o + this.OooO0OO) / 2;
    }

    public int OooO0OO() {
        return (this.OooO0O0 + this.OooO0Oo) / 2;
    }

    public void OooO0Oo(int i, int i2) {
        this.OooO00o -= i;
        this.OooO0O0 -= i2;
        this.OooO0OO += i * 2;
        this.OooO0Oo += i2 * 2;
    }

    public void OooO0o(int i, int i2, int i3, int i4) {
        this.OooO00o = i;
        this.OooO0O0 = i2;
        this.OooO0OO = i3;
        this.OooO0Oo = i4;
    }

    public boolean OooO0o0(C1360bl c1360bl) {
        int i;
        int i2;
        int i3 = this.OooO00o;
        int i4 = c1360bl.OooO00o;
        return i3 >= i4 && i3 < i4 + c1360bl.OooO0OO && (i = this.OooO0O0) >= (i2 = c1360bl.OooO0O0) && i < i2 + c1360bl.OooO0Oo;
    }
}
