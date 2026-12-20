package com.ninja.engine;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.eA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C1534eA {
    public Map<Integer, Integer> OooO00o = new HashMap();
    public C4432ooO0O000 OooO0O0;
    public double OooO0OO;
    public double OooO0Oo;

    public C1534eA(double d, double d2, C4432ooO0O000 c4432ooO0O000) {
        this.OooO0OO = d;
        this.OooO0Oo = d2;
        this.OooO0O0 = c4432ooO0O000;
    }

    public static C4432ooO0O000 OooO00o(double d, double d2) {
        C4432ooO0O000 c4432ooO0O000OooO00o = C4432ooO0O000.OooO00o(d, d2, 50.0d);
        C4432ooO0O000 c4432ooO0O000 = c4432ooO0O000OooO00o;
        double dAbs = Math.abs(c4432ooO0O000OooO00o.OooO0OO() - d2);
        for (double d3 = 1.0d; d3 < 50.0d; d3 += 1.0d) {
            if (Math.round(d2) == Math.round(c4432ooO0O000.OooO0OO())) {
                return c4432ooO0O000;
            }
            C4432ooO0O000 c4432ooO0O000OooO00o2 = C4432ooO0O000.OooO00o(d, d2, 50.0d + d3);
            double dAbs2 = Math.abs(c4432ooO0O000OooO00o2.OooO0OO() - d2);
            if (dAbs2 < dAbs) {
                c4432ooO0O000 = c4432ooO0O000OooO00o2;
                dAbs = dAbs2;
            }
            C4432ooO0O000 c4432ooO0O000OooO00o3 = C4432ooO0O000.OooO00o(d, d2, 50.0d - d3);
            double dAbs3 = Math.abs(c4432ooO0O000OooO00o3.OooO0OO() - d2);
            if (dAbs3 < dAbs) {
                c4432ooO0O000 = c4432ooO0O000OooO00o3;
                dAbs = dAbs3;
            }
        }
        return c4432ooO0O000;
    }

    public static C1534eA OooO0O0(C4432ooO0O000 c4432ooO0O000) {
        return new C1534eA(c4432ooO0O000.OooO0Oo(), c4432ooO0O000.OooO0OO(), c4432ooO0O000);
    }

    public static C1534eA OooO0OO(double d, double d2) {
        return new C1534eA(d, d2, OooO00o(d, d2));
    }

    public static C1534eA OooO0Oo(int i) {
        return OooO0O0(C4432ooO0O000.OooO0O0(i));
    }

    public int OooO(int i) {
        Integer numValueOf = this.OooO00o.get(Integer.valueOf(i));
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(C4432ooO0O000.OooO00o(this.OooO0OO, this.OooO0Oo, i).OooOO0O());
            this.OooO00o.put(Integer.valueOf(i), numValueOf);
        }
        return numValueOf.intValue();
    }

    public C4432ooO0O000 OooO0o(double d) {
        return C4432ooO0O000.OooO00o(this.OooO0OO, this.OooO0Oo, d);
    }

    public double OooO0o0() {
        return this.OooO0Oo;
    }

    public double OooO0oO() {
        return this.OooO0OO;
    }

    public C4432ooO0O000 OooO0oo() {
        return this.OooO0O0;
    }
}
