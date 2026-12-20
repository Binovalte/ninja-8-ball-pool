package com.ninja.engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ninja.engine.ooO0OOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4447ooO0OOO0 extends C3243oO00oOO0 implements InterfaceC4444ooO0OO0O {
    public C3243oO00oOO0[] o000O0oO = new C3243oO00oOO0[4];
    public int o000O0oo = 0;

    @Override // com.ninja.engine.InterfaceC4444ooO0OO0O
    public void OooO0O0() {
        this.o000O0oo = 0;
        Arrays.fill(this.o000O0oO, (Object) null);
    }

    @Override // com.ninja.engine.InterfaceC4444ooO0OO0O
    public void OooO0OO(C3243oO00oOO0 c3243oO00oOO0) {
        if (c3243oO00oOO0 == this || c3243oO00oOO0 == null) {
            return;
        }
        int i = this.o000O0oo + 1;
        C3243oO00oOO0[] c3243oO00oOO0Arr = this.o000O0oO;
        if (i > c3243oO00oOO0Arr.length) {
            this.o000O0oO = (C3243oO00oOO0[]) Arrays.copyOf(c3243oO00oOO0Arr, c3243oO00oOO0Arr.length * 2);
        }
        C3243oO00oOO0[] c3243oO00oOO0Arr2 = this.o000O0oO;
        int i2 = this.o000O0oo;
        c3243oO00oOO0Arr2[i2] = c3243oO00oOO0;
        this.o000O0oo = i2 + 1;
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public void OooOOO(C3243oO00oOO0 c3243oO00oOO0, HashMap<C3243oO00oOO0, C3243oO00oOO0> map) {
        super.OooOOO(c3243oO00oOO0, map);
        C4447ooO0OOO0 c4447ooO0OOO0 = (C4447ooO0OOO0) c3243oO00oOO0;
        this.o000O0oo = 0;
        int i = c4447ooO0OOO0.o000O0oo;
        for (int i2 = 0; i2 < i; i2++) {
            OooO0OO(map.get(c4447ooO0OOO0.o000O0oO[i2]));
        }
    }

    public void o000oo(ArrayList<DI> arrayList, int i, DI di) {
        for (int i2 = 0; i2 < this.o000O0oo; i2++) {
            di.OooO00o(this.o000O0oO[i2]);
        }
        for (int i3 = 0; i3 < this.o000O0oo; i3++) {
            C4381oo0ooOOo.OooO00o(this.o000O0oO[i3], i, arrayList, di);
        }
    }

    public int o000ooO0(int i) {
        int i2;
        int i3;
        for (int i4 = 0; i4 < this.o000O0oo; i4++) {
            C3243oO00oOO0 c3243oO00oOO0 = this.o000O0oO[i4];
            if (i == 0 && (i3 = c3243oO00oOO0.o0000oO) != -1) {
                return i3;
            }
            if (i == 1 && (i2 = c3243oO00oOO0.o0000O0) != -1) {
                return i2;
            }
        }
        return -1;
    }

    public void OooO00o(C3242oO00oOO c3242oO00oOO) {
    }
}
