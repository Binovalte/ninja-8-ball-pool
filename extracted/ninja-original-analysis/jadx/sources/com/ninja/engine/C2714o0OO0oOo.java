package com.ninja.engine;

import android.annotation.SuppressLint;

/* JADX INFO: renamed from: com.ninja.engine.o0OO0oOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2714o0OO0oOo implements O0OOO {
    public static final int OooO = 3;
    public static final int OooO0o = 0;
    public static final int OooO0oO = 1;
    public static final int OooO0oo = 2;
    public final O0OOO OooO00o;
    public int OooO0O0 = 0;
    public int OooO0OO = -1;
    public int OooO0Oo = -1;
    public Object OooO0o0 = null;

    public C2714o0OO0oOo(@InterfaceC1485da O0OOO o0ooo) {
        this.OooO00o = o0ooo;
    }

    @Override // com.ninja.engine.O0OOO
    public void OooO00o(int i, int i2) {
        OooO0o0();
        this.OooO00o.OooO00o(i, i2);
    }

    @Override // com.ninja.engine.O0OOO
    public void OooO0O0(int i, int i2) {
        int i3;
        if (this.OooO0O0 == 1 && i >= (i3 = this.OooO0OO)) {
            int i4 = this.OooO0Oo;
            if (i <= i3 + i4) {
                this.OooO0Oo = i4 + i2;
                this.OooO0OO = Math.min(i, i3);
                return;
            }
        }
        OooO0o0();
        this.OooO0OO = i;
        this.OooO0Oo = i2;
        this.OooO0O0 = 1;
    }

    @Override // com.ninja.engine.O0OOO
    public void OooO0OO(int i, int i2) {
        int i3;
        if (this.OooO0O0 == 2 && (i3 = this.OooO0OO) >= i && i3 <= i + i2) {
            this.OooO0Oo += i2;
            this.OooO0OO = i;
        } else {
            OooO0o0();
            this.OooO0OO = i;
            this.OooO0Oo = i2;
            this.OooO0O0 = 2;
        }
    }

    @Override // com.ninja.engine.O0OOO
    @SuppressLint({"UnknownNullness"})
    public void OooO0Oo(int i, int i2, Object obj) {
        int i3;
        if (this.OooO0O0 == 3) {
            int i4 = this.OooO0OO;
            int i5 = this.OooO0Oo;
            if (i <= i4 + i5 && (i3 = i + i2) >= i4 && this.OooO0o0 == obj) {
                this.OooO0OO = Math.min(i, i4);
                this.OooO0Oo = Math.max(i5 + i4, i3) - this.OooO0OO;
                return;
            }
        }
        OooO0o0();
        this.OooO0OO = i;
        this.OooO0Oo = i2;
        this.OooO0o0 = obj;
        this.OooO0O0 = 3;
    }

    public void OooO0o0() {
        int i = this.OooO0O0;
        if (i == 0) {
            return;
        }
        if (i == 1) {
            this.OooO00o.OooO0O0(this.OooO0OO, this.OooO0Oo);
        } else if (i == 2) {
            this.OooO00o.OooO0OO(this.OooO0OO, this.OooO0Oo);
        } else if (i == 3) {
            this.OooO00o.OooO0Oo(this.OooO0OO, this.OooO0Oo, this.OooO0o0);
        }
        this.OooO0o0 = null;
        this.OooO0O0 = 0;
    }
}
