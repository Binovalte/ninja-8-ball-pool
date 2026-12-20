package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO0Oo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C3327oO0Oo0O {
    public C1534eA OooO00o;
    public C1534eA OooO0O0;
    public C1534eA OooO0OO;
    public C1534eA OooO0Oo;
    public C1534eA OooO0o;
    public C1534eA OooO0o0;

    public C3327oO0Oo0O(int i, boolean z) {
        C1534eA c1534eAOooO0OO;
        C4432ooO0O000 c4432ooO0O000OooO0O0 = C4432ooO0O000.OooO0O0(i);
        double dOooO0Oo = c4432ooO0O000OooO0O0.OooO0Oo();
        double dOooO0OO = c4432ooO0O000OooO0O0.OooO0OO();
        if (z) {
            this.OooO00o = C1534eA.OooO0OO(dOooO0Oo, dOooO0OO);
            this.OooO0O0 = C1534eA.OooO0OO(dOooO0Oo, dOooO0OO / 3.0d);
            this.OooO0OO = C1534eA.OooO0OO(60.0d + dOooO0Oo, dOooO0OO / 2.0d);
            this.OooO0Oo = C1534eA.OooO0OO(dOooO0Oo, Math.min(dOooO0OO / 12.0d, 4.0d));
            c1534eAOooO0OO = C1534eA.OooO0OO(dOooO0Oo, Math.min(dOooO0OO / 6.0d, 8.0d));
        } else {
            this.OooO00o = C1534eA.OooO0OO(dOooO0Oo, Math.max(48.0d, dOooO0OO));
            this.OooO0O0 = C1534eA.OooO0OO(dOooO0Oo, 16.0d);
            this.OooO0OO = C1534eA.OooO0OO(60.0d + dOooO0Oo, 24.0d);
            this.OooO0Oo = C1534eA.OooO0OO(dOooO0Oo, 4.0d);
            c1534eAOooO0OO = C1534eA.OooO0OO(dOooO0Oo, 8.0d);
        }
        this.OooO0o0 = c1534eAOooO0OO;
        this.OooO0o = C1534eA.OooO0OO(25.0d, 84.0d);
    }

    public static C3327oO0Oo0O OooO00o(int i) {
        return new C3327oO0Oo0O(i, true);
    }

    public static C3327oO0Oo0O OooO0O0(int i) {
        return new C3327oO0Oo0O(i, false);
    }
}
