package com.ninja.engine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.Function;

/* JADX INFO: renamed from: com.ninja.engine.oOOo0OoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C3686oOOo0OoO {
    public final Function<C3693oOOo0o0o, Double> OooO;
    public final String OooO00o;
    public final Function<C3693oOOo0o0o, C1534eA> OooO0O0;
    public final Function<C3693oOOo0o0o, Double> OooO0OO;
    public final boolean OooO0Oo;
    public final Function<C3693oOOo0o0o, C3686oOOo0OoO> OooO0o;
    public final Function<C3693oOOo0o0o, C3686oOOo0OoO> OooO0o0;
    public final oO0OOOO0 OooO0oO;
    public final Function<C3693oOOo0o0o, C1602fA> OooO0oo;
    public final HashMap<C3693oOOo0o0o, C4432ooO0O000> OooOO0;

    public C3686oOOo0OoO(@InterfaceC1485da String str, @InterfaceC1485da Function<C3693oOOo0o0o, C1534eA> function, @InterfaceC1485da Function<C3693oOOo0o0o, Double> function2, boolean z, @InterfaceC0711Ka Function<C3693oOOo0o0o, C3686oOOo0OoO> function3, @InterfaceC0711Ka Function<C3693oOOo0o0o, C3686oOOo0OoO> function4, @InterfaceC0711Ka oO0OOOO0 oo0oooo0, @InterfaceC0711Ka Function<C3693oOOo0o0o, C1602fA> function5) {
        this.OooOO0 = new HashMap<>();
        this.OooO00o = str;
        this.OooO0O0 = function;
        this.OooO0OO = function2;
        this.OooO0Oo = z;
        this.OooO0o0 = function3;
        this.OooO0o = function4;
        this.OooO0oO = oo0oooo0;
        this.OooO0oo = function5;
        this.OooO = null;
    }

    public static double OooO0OO(double d) {
        if (!OooOOO(d) || OooOOO0(d)) {
            return d;
        }
        return 49.0d;
    }

    public static double OooO0Oo(double d, double d2) {
        double dOooO0Oo = C3348oO0OooO0.OooO0Oo(d, d2);
        double dOooO0O0 = C3348oO0OooO0.OooO0O0(d, d2);
        double dOooO0o0 = C3348oO0OooO0.OooO0o0(dOooO0Oo, d);
        double dOooO0o1 = C3348oO0OooO0.OooO0o0(dOooO0O0, d);
        if (OooOOO(d)) {
            return (dOooO0o0 >= d2 || dOooO0o0 >= dOooO0o1 || ((Math.abs(dOooO0o0 - dOooO0o1) > 0.1d ? 1 : (Math.abs(dOooO0o0 - dOooO0o1) == 0.1d ? 0 : -1)) < 0 && (dOooO0o0 > d2 ? 1 : (dOooO0o0 == d2 ? 0 : -1)) < 0 && (dOooO0o1 > d2 ? 1 : (dOooO0o1 == d2 ? 0 : -1)) < 0)) ? dOooO0Oo : dOooO0O0;
        }
        return (dOooO0o1 >= d2 || dOooO0o1 >= dOooO0o0) ? dOooO0O0 : dOooO0Oo;
    }

    @InterfaceC1485da
    public static C3686oOOo0OoO OooO0o(@InterfaceC1485da String str, @InterfaceC1485da Function<C3693oOOo0o0o, C1534eA> function, @InterfaceC1485da Function<C3693oOOo0o0o, Double> function2) {
        return new C3686oOOo0OoO(str, function, function2, false, null, null, null, null);
    }

    @InterfaceC1485da
    public static C3686oOOo0OoO OooO0o0(@InterfaceC1485da String str, int i) {
        final C4432ooO0O000 c4432ooO0O000OooO0O0 = C4432ooO0O000.OooO0O0(i);
        final C1534eA c1534eAOooO0Oo = C1534eA.OooO0Oo(i);
        return OooO0o(str, new Function() { // from class: com.ninja.engine.oOOo0Oo0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return C3686oOOo0OoO.OooOO0O(c1534eAOooO0Oo, (C3693oOOo0o0o) obj);
            }
        }, new Function() { // from class: com.ninja.engine.oOOo0Oo
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return C3686oOOo0OoO.OooOO0o(c4432ooO0O000OooO0O0, (C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public static C3686oOOo0OoO OooO0oO(@InterfaceC1485da String str, @InterfaceC1485da Function<C3693oOOo0o0o, C1534eA> function, @InterfaceC1485da Function<C3693oOOo0o0o, Double> function2, boolean z) {
        return new C3686oOOo0OoO(str, function, function2, z, null, null, null, null);
    }

    public static /* synthetic */ Double OooOO0o(C4432ooO0O000 c4432ooO0O000, C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c4432ooO0O000.OooO0o0());
    }

    public static boolean OooOOO(double d) {
        return Math.round(d) < 60;
    }

    public static boolean OooOOO0(double d) {
        return Math.round(d) <= 49;
    }

    @InterfaceC1485da
    public C4432ooO0O000 OooO(@InterfaceC1485da C3693oOOo0o0o c3693oOOo0o0o) {
        C4432ooO0O000 c4432ooO0O000 = this.OooOO0.get(c3693oOOo0o0o);
        if (c4432ooO0O000 != null) {
            return c4432ooO0O000;
        }
        C4432ooO0O000 c4432ooO0O000OooO0o = ((C1534eA) this.OooO0O0.apply(c3693oOOo0o0o)).OooO0o(OooOO0(c3693oOOo0o0o));
        if (this.OooOO0.size() > 4) {
            this.OooOO0.clear();
        }
        this.OooOO0.put(c3693oOOo0o0o, c4432ooO0O000OooO0o);
        return c4432ooO0O000OooO0o;
    }

    public int OooO0oo(@InterfaceC1485da C3693oOOo0o0o c3693oOOo0o0o) {
        int iOooOO0O = OooO(c3693oOOo0o0o).OooOO0O();
        Function<C3693oOOo0o0o, Double> function = this.OooO;
        if (function == null) {
            return iOooOO0O;
        }
        return (C5585z5.OooO0O0(0, 255, (int) Math.round(((Double) function.apply(c3693oOOo0o0o)).doubleValue() * 255.0d)) << 24) | (iOooOO0O & C1864jG.OooOo);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:89:0x0196  */
    public double OooOO0(@InterfaceC1485da C3693oOOo0o0o c3693oOOo0o0o) {
        double d;
        double dMax;
        boolean z = c3693oOOo0o0o.OooO0o0 < 0.0d;
        Function<C3693oOOo0o0o, C1602fA> function = this.OooO0oo;
        if (function == null) {
            double dDoubleValue = ((Double) this.OooO0OO.apply(c3693oOOo0o0o)).doubleValue();
            Function<C3693oOOo0o0o, C3686oOOo0OoO> function2 = this.OooO0o0;
            if (function2 == null) {
                return dDoubleValue;
            }
            double dOooOO0 = ((C3686oOOo0OoO) function2.apply(c3693oOOo0o0o)).OooOO0(c3693oOOo0o0o);
            double dOooO00o = this.OooO0oO.OooO00o(c3693oOOo0o0o.OooO0o0);
            if (C3348oO0OooO0.OooO0o0(dOooOO0, dDoubleValue) < dOooO00o) {
                dDoubleValue = OooO0Oo(dOooOO0, dOooO00o);
            }
            if (z) {
                dDoubleValue = OooO0Oo(dOooOO0, dOooO00o);
            }
            if (!this.OooO0Oo || 50.0d > dDoubleValue) {
                d = dDoubleValue;
            } else {
                d = 60.0d;
                if (dDoubleValue >= 60.0d) {
                    d = dDoubleValue;
                } else if (C3348oO0OooO0.OooO0o0(49.0d, dOooOO0) >= dOooO00o) {
                    d = 49.0d;
                }
            }
            if (this.OooO0o == null) {
                return d;
            }
            double dOooOO1 = ((C3686oOOo0OoO) this.OooO0o0.apply(c3693oOOo0o0o)).OooOO0(c3693oOOo0o0o);
            double dOooOO2 = ((C3686oOOo0OoO) this.OooO0o.apply(c3693oOOo0o0o)).OooOO0(c3693oOOo0o0o);
            double dMax2 = Math.max(dOooOO1, dOooOO2);
            double dMin = Math.min(dOooOO1, dOooOO2);
            if (C3348oO0OooO0.OooO0o0(dMax2, d) >= dOooO00o && C3348oO0OooO0.OooO0o0(dMin, d) >= dOooO00o) {
                return d;
            }
            double dOooO0OO = C3348oO0OooO0.OooO0OO(dMax2, dOooO00o);
            double dOooO00o2 = C3348oO0OooO0.OooO00o(dMin, dOooO00o);
            ArrayList arrayList = new ArrayList();
            if (dOooO0OO != -1.0d) {
                arrayList.add(Double.valueOf(dOooO0OO));
            }
            if (dOooO00o2 != -1.0d) {
                arrayList.add(Double.valueOf(dOooO00o2));
            }
            if (OooOOO(dOooOO1) || OooOOO(dOooOO2)) {
                if (dOooO0OO == -1.0d) {
                    return 100.0d;
                }
                return dOooO0OO;
            }
            if (arrayList.size() == 1) {
                return ((Double) arrayList.get(0)).doubleValue();
            }
            if (dOooO00o2 == -1.0d) {
                return 0.0d;
            }
            return dOooO00o2;
        }
        C1602fA c1602fA = (C1602fA) function.apply(c3693oOOo0o0o);
        C3686oOOo0OoO c3686oOOo0OoOOooO0OO = c1602fA.OooO0OO();
        C3686oOOo0OoO c3686oOOo0OoOOooO0Oo = c1602fA.OooO0Oo();
        double dOooO00o3 = c1602fA.OooO00o();
        EnumC1664gA enumC1664gAOooO0O0 = c1602fA.OooO0O0();
        boolean zOooO0o0 = c1602fA.OooO0o0();
        double dOooOO3 = ((C3686oOOo0OoO) this.OooO0o0.apply(c3693oOOo0o0o)).OooOO0(c3693oOOo0o0o);
        boolean z2 = enumC1664gAOooO0O0 == EnumC1664gA.NEARER || (enumC1664gAOooO0O0 == EnumC1664gA.LIGHTER && !c3693oOOo0o0o.OooO0Oo) || (enumC1664gAOooO0O0 == EnumC1664gA.DARKER && c3693oOOo0o0o.OooO0Oo);
        C3686oOOo0OoO c3686oOOo0OoO = z2 ? c3686oOOo0OoOOooO0OO : c3686oOOo0OoOOooO0Oo;
        C3686oOOo0OoO c3686oOOo0OoO2 = z2 ? c3686oOOo0OoOOooO0Oo : c3686oOOo0OoOOooO0OO;
        boolean zEquals = this.OooO00o.equals(c3686oOOo0OoO.OooO00o);
        double d2 = c3693oOOo0o0o.OooO0Oo ? 1.0d : -1.0d;
        double dOooO00o4 = c3686oOOo0OoO.OooO0oO.OooO00o(c3693oOOo0o0o.OooO0o0);
        double dOooO00o5 = c3686oOOo0OoO2.OooO0oO.OooO00o(c3693oOOo0o0o.OooO0o0);
        double dDoubleValue2 = ((Double) c3686oOOo0OoO.OooO0OO.apply(c3693oOOo0o0o)).doubleValue();
        if (C3348oO0OooO0.OooO0o0(dOooOO3, dDoubleValue2) < dOooO00o4) {
            dDoubleValue2 = OooO0Oo(dOooOO3, dOooO00o4);
        }
        double dDoubleValue3 = ((Double) c3686oOOo0OoO2.OooO0OO.apply(c3693oOOo0o0o)).doubleValue();
        if (C3348oO0OooO0.OooO0o0(dOooOO3, dDoubleValue3) < dOooO00o5) {
            dDoubleValue3 = OooO0Oo(dOooOO3, dOooO00o5);
        }
        if (z) {
            dDoubleValue2 = OooO0Oo(dOooOO3, dOooO00o4);
            dDoubleValue3 = OooO0Oo(dOooOO3, dOooO00o5);
        }
        if ((dDoubleValue3 - dDoubleValue2) * d2 < dOooO00o3) {
            double d3 = dOooO00o3 * d2;
            dDoubleValue3 = C5585z5.OooO00o(0.0d, 100.0d, dDoubleValue2 + d3);
            if ((dDoubleValue3 - dDoubleValue2) * d2 < dOooO00o3) {
                dDoubleValue2 = C5585z5.OooO00o(0.0d, 100.0d, dDoubleValue3 - d3);
            }
        }
        if (50.0d > dDoubleValue2 || dDoubleValue2 >= 60.0d) {
            if (50.0d > dDoubleValue3 || dDoubleValue3 >= 60.0d) {
                dMax = dDoubleValue3;
            } else if (!zOooO0o0) {
                dMax = d2 > 0.0d ? 60.0d : 49.0d;
            } else if (d2 > 0.0d) {
                dMax = Math.max(dDoubleValue3, (dOooO00o3 * d2) + 60.0d);
                dDoubleValue2 = 60.0d;
            } else {
                dMax = Math.min(dDoubleValue3, (dOooO00o3 * d2) + 49.0d);
                dDoubleValue2 = 49.0d;
            }
        } else if (d2 > 0.0d) {
            dDoubleValue2 = 60.0d;
            dMax = Math.max(dDoubleValue3, (dOooO00o3 * d2) + 60.0d);
        } else {
            dMax = Math.min(dDoubleValue3, (dOooO00o3 * d2) + 49.0d);
            dDoubleValue2 = 49.0d;
        }
        return zEquals ? dDoubleValue2 : dMax;
    }

    public C3686oOOo0OoO(@InterfaceC1485da String str, @InterfaceC1485da Function<C3693oOOo0o0o, C1534eA> function, @InterfaceC1485da Function<C3693oOOo0o0o, Double> function2, boolean z, @InterfaceC0711Ka Function<C3693oOOo0o0o, C3686oOOo0OoO> function3, @InterfaceC0711Ka Function<C3693oOOo0o0o, C3686oOOo0OoO> function4, @InterfaceC0711Ka oO0OOOO0 oo0oooo0, @InterfaceC0711Ka Function<C3693oOOo0o0o, C1602fA> function5, @InterfaceC0711Ka Function<C3693oOOo0o0o, Double> function6) {
        this.OooOO0 = new HashMap<>();
        this.OooO00o = str;
        this.OooO0O0 = function;
        this.OooO0OO = function2;
        this.OooO0Oo = z;
        this.OooO0o0 = function3;
        this.OooO0o = function4;
        this.OooO0oO = oo0oooo0;
        this.OooO0oo = function5;
        this.OooO = function6;
    }

    public static /* synthetic */ C1534eA OooOO0O(C1534eA c1534eA, C3693oOOo0o0o c3693oOOo0o0o) {
        return c1534eA;
    }
}
