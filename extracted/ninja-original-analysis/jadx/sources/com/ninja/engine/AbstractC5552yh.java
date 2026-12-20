package com.ninja.engine;

import androidx.lifecycle.C0269OooOOo;

/* JADX INFO: renamed from: com.ninja.engine.yh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5552yh<T> {
    public final int OooO00o;
    public int OooO0O0;

    @InterfaceC1993ka
    public final T[] OooO0OO;

    public AbstractC5552yh(int i) {
        this.OooO00o = i;
        this.OooO0OO = (T[]) new Object[i];
    }

    public final void OooO00o(@InterfaceC1993ka T t) {
        C4897ooooo0.OooOOOo(t, "spreadArgument");
        T[] tArr = this.OooO0OO;
        int i = this.OooO0O0;
        this.OooO0O0 = i + 1;
        tArr[i] = t;
    }

    public final int OooO0O0() {
        return this.OooO0O0;
    }

    public abstract int OooO0OO(@InterfaceC1993ka T t);

    public final int OooO0o() {
        int iOooO0OO = 0;
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(0, this.OooO00o - 1).iterator();
        while (it.hasNext()) {
            T t = this.OooO0OO[it.OooO0O0()];
            iOooO0OO += t != null ? OooO0OO(t) : 1;
        }
        return iOooO0OO;
    }

    public final void OooO0o0(int i) {
        this.OooO0O0 = i;
    }

    @InterfaceC1993ka
    public final T OooO0oO(@InterfaceC1993ka T t, @InterfaceC1993ka T t2) {
        C4897ooooo0.OooOOOo(t, C0269OooOOo.OooO0oO);
        C4897ooooo0.OooOOOo(t2, "result");
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(0, this.OooO00o - 1).iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            T t3 = this.OooO0OO[iOooO0O0];
            if (t3 != null) {
                if (i < iOooO0O0) {
                    int i3 = iOooO0O0 - i;
                    System.arraycopy(t, i, t2, i2, i3);
                    i2 += i3;
                }
                int iOooO0OO = OooO0OO(t3);
                System.arraycopy(t3, 0, t2, i2, iOooO0OO);
                i2 += iOooO0OO;
                i = iOooO0O0 + 1;
            }
        }
        int i4 = this.OooO00o;
        if (i < i4) {
            System.arraycopy(t, i, t2, i2, i4 - i);
        }
        return t2;
    }

    public static /* synthetic */ void OooO0Oo() {
    }
}
