package com.ninja.engine;

import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class W4 {
    public static double o000ooO0(double d, double d2, double d3, boolean z) {
        C4432ooO0O000 c4432ooO0O000OooO00o = C4432ooO0O000.OooO00o(d, d2, d3);
        if (c4432ooO0O000OooO00o.OooO0OO() >= d2) {
            return d3;
        }
        C4432ooO0O000 c4432ooO0O000 = c4432ooO0O000OooO00o;
        double dOooO0OO = c4432ooO0O000OooO00o.OooO0OO();
        double d4 = d3;
        while (c4432ooO0O000.OooO0OO() < d2) {
            double d5 = d4 + (z ? -1.0d : 1.0d);
            C4432ooO0O000 c4432ooO0O000OooO00o2 = C4432ooO0O000.OooO00o(d, d2, d5);
            if (dOooO0OO > c4432ooO0O000OooO00o2.OooO0OO() || Math.abs(c4432ooO0O000OooO00o2.OooO0OO() - d2) < 0.4d) {
                return d5;
            }
            if (Math.abs(c4432ooO0O000OooO00o2.OooO0OO() - d2) < Math.abs(c4432ooO0O000.OooO0OO() - d2)) {
                c4432ooO0O000 = c4432ooO0O000OooO00o2;
            }
            dOooO0OO = Math.max(dOooO0OO, c4432ooO0O000OooO00o2.OooO0OO());
            d4 = d5;
        }
        return d4;
    }

    public static boolean o000oooO(C3693oOOo0o0o c3693oOOo0o0o) {
        GF gf = c3693oOOo0o0o.OooO0OO;
        return gf == GF.FIDELITY || gf == GF.CONTENT;
    }

    public static boolean o000oooo(C3693oOOo0o0o c3693oOOo0o0o) {
        return c3693oOOo0o0o.OooO0OO == GF.MONOCHROME;
    }

    public static /* synthetic */ Double o00O00(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 0.2d : 0.12d);
    }

    public static /* synthetic */ Double o00O0000(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 6.0d : 98.0d);
    }

    public static /* synthetic */ Double o00O000o(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 100.0d : 0.0d);
    }

    public static /* synthetic */ Double o00O00Oo(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 80.0d : 40.0d);
    }

    public static /* synthetic */ Double o00O00oO(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 30.0d : 90.0d);
    }

    public static /* synthetic */ Double o00O0O00(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 20.0d : 95.0d);
    }

    public static /* synthetic */ Double o00O0O0o(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 40.0d : 80.0d);
    }

    public static /* synthetic */ Double o00O0OO(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 90.0d : 20.0d);
    }

    public static /* synthetic */ Double o00O0OOo(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO.OooO0oo().OooO0o0());
    }

    public static /* synthetic */ Double o00O0OoO(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 90.0d : 10.0d);
    }

    public static /* synthetic */ Double o00O0o0o(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 90.0d : 10.0d);
    }

    public static /* synthetic */ Double o00O0oOO(C3693oOOo0o0o c3693oOOo0o0o) {
        boolean zO000oooo = o000oooo(c3693oOOo0o0o);
        boolean z = c3693oOOo0o0o.OooO0Oo;
        if (zO000oooo) {
            return Double.valueOf(z ? 10.0d : 90.0d);
        }
        return Double.valueOf(z ? 20.0d : 100.0d);
    }

    public static /* synthetic */ Double o00OO000(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(o000oooo(c3693oOOo0o0o) ? 100.0d : 10.0d);
    }

    public static /* synthetic */ Double o00OO0O0(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(o000oooo(c3693oOOo0o0o) ? 90.0d : 30.0d);
    }

    public static /* synthetic */ Double o00OO0o(C3693oOOo0o0o c3693oOOo0o0o) {
        boolean zO000oooo = o000oooo(c3693oOOo0o0o);
        boolean z = c3693oOOo0o0o.OooO0Oo;
        if (zO000oooo) {
            return Double.valueOf(z ? 10.0d : 100.0d);
        }
        return Double.valueOf(z ? 20.0d : 100.0d);
    }

    public static /* synthetic */ Double o00OOO0(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(10.0d);
    }

    public static /* synthetic */ Double o00OOOO0(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(o000oooo(c3693oOOo0o0o) ? 25.0d : 30.0d);
    }

    public static /* synthetic */ Double o00OOOo0(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 90.0d : 10.0d);
    }

    public static /* synthetic */ Double o00OOOoO(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 80.0d : 30.0d);
    }

    public static /* synthetic */ Double o00OOooO(C3693oOOo0o0o c3693oOOo0o0o) {
        boolean zO000oooo = o000oooo(c3693oOOo0o0o);
        boolean z = c3693oOOo0o0o.OooO0Oo;
        if (zO000oooo) {
            return Double.valueOf(z ? 10.0d : 90.0d);
        }
        return Double.valueOf(z ? 20.0d : 100.0d);
    }

    public static /* synthetic */ Double o00Oo(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 60.0d : 50.0d);
    }

    public static /* synthetic */ Double o00Oo0O0(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(o000oooo(c3693oOOo0o0o) ? 100.0d : 10.0d);
    }

    public static /* synthetic */ Double o00Oo0o(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(o000oooo(c3693oOOo0o0o) ? 90.0d : 30.0d);
    }

    public static /* synthetic */ Double o00OoO(C3693oOOo0o0o c3693oOOo0o0o) {
        boolean zO000oooo = o000oooo(c3693oOOo0o0o);
        boolean z = c3693oOOo0o0o.OooO0Oo;
        if (zO000oooo) {
            return Double.valueOf(z ? 100.0d : 0.0d);
        }
        return Double.valueOf(z ? 80.0d : 40.0d);
    }

    public static /* synthetic */ Double o00OoO0(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 30.0d : 80.0d);
    }

    public static /* synthetic */ Double o00OoOOO(C3693oOOo0o0o c3693oOOo0o0o) {
        if (o000oooO(c3693oOOo0o0o)) {
            return Double.valueOf(o00ooOO0(c3693oOOo0o0o.OooO0O0, c3693oOOo0o0o));
        }
        boolean zO000oooo = o000oooo(c3693oOOo0o0o);
        boolean z = c3693oOOo0o0o.OooO0Oo;
        if (zO000oooo) {
            return Double.valueOf(z ? 85.0d : 25.0d);
        }
        return Double.valueOf(z ? 30.0d : 90.0d);
    }

    public static /* synthetic */ Double o00OoOo(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(o000oooo(c3693oOOo0o0o) ? 40.0d : 90.0d);
    }

    public static /* synthetic */ Double o00Ooo0(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(o000oooo(c3693oOOo0o0o) ? 30.0d : 80.0d);
    }

    public static /* synthetic */ Double o00OooO0(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0o.OooO0oo().OooO0o0());
    }

    public static /* synthetic */ Double o00OooOO(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(0.0d);
    }

    public static /* synthetic */ Double o00o0000(C3693oOOo0o0o c3693oOOo0o0o) {
        double d = c3693oOOo0o0o.OooO0Oo ? 30.0d : 90.0d;
        if (o000oooo(c3693oOOo0o0o)) {
            return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 30.0d : 85.0d);
        }
        if (o000oooO(c3693oOOo0o0o)) {
            return Double.valueOf(o00ooOO0(c3693oOOo0o0o.OooO0oO.OooO0o(o000ooO0(c3693oOOo0o0o.OooO0oO.OooO0oO(), c3693oOOo0o0o.OooO0oO.OooO0o0(), d, !c3693oOOo0o0o.OooO0Oo)), c3693oOOo0o0o));
        }
        return Double.valueOf(d);
    }

    public static /* synthetic */ Double o00o000o(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(o000oooo(c3693oOOo0o0o) ? 80.0d : 90.0d);
    }

    public static /* synthetic */ Double o00o00O0(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(o000oooo(c3693oOOo0o0o) ? 70.0d : 80.0d);
    }

    public static /* synthetic */ Double o00o00o(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0oO.OooO0oo().OooO0o0());
    }

    public static /* synthetic */ Double o00o00oo(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(0.0d);
    }

    public static /* synthetic */ Double o00o0O00(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 6.0d : 98.0d);
    }

    public static /* synthetic */ Double o00o0O0O(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 24.0d : 98.0d);
    }

    public static /* synthetic */ Double o00o0OO(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 12.0d : 94.0d);
    }

    public static /* synthetic */ Double o00o0OOo(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 17.0d : 92.0d);
    }

    public static /* synthetic */ Double o00o0Oo(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 22.0d : 90.0d);
    }

    public static /* synthetic */ Double o00o0Ooo(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 10.0d : 96.0d);
    }

    public static /* synthetic */ Double o00o0o(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 6.0d : 87.0d);
    }

    public static /* synthetic */ Double o00o0o0O(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 4.0d : 100.0d);
    }

    public static /* synthetic */ Double o00o0oO(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 80.0d : 40.0d);
    }

    public static /* synthetic */ Double o00o0oOo(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 30.0d : 90.0d);
    }

    public static /* synthetic */ Double o00o0oo(C3693oOOo0o0o c3693oOOo0o0o) {
        boolean zO000oooo = o000oooo(c3693oOOo0o0o);
        boolean z = c3693oOOo0o0o.OooO0Oo;
        if (zO000oooo) {
            return Double.valueOf(z ? 90.0d : 25.0d);
        }
        return Double.valueOf(z ? 80.0d : 40.0d);
    }

    public static /* synthetic */ Double o00oO00o(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(o000oooo(c3693oOOo0o0o) ? 40.0d : 90.0d);
    }

    public static /* synthetic */ Double o00oO0O0(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(o000oooo(c3693oOOo0o0o) ? 30.0d : 80.0d);
    }

    public static /* synthetic */ Double o00oOO(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0oo.OooO0oo().OooO0o0());
    }

    public static /* synthetic */ Double o00oOOOO(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 10.0d : 90.0d);
    }

    public static /* synthetic */ Double o00oOOo(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 20.0d : 100.0d);
    }

    public static /* synthetic */ Double o00oOOo0(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 10.0d : 90.0d);
    }

    public static /* synthetic */ Double o00oOo00(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 10.0d : 90.0d);
    }

    public static /* synthetic */ Double o00oOo0O(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 30.0d : 80.0d);
    }

    public static /* synthetic */ Double o00oOoO0(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 10.0d : 90.0d);
    }

    public static /* synthetic */ Double o00oOoo(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 30.0d : 90.0d);
    }

    public static /* synthetic */ Double o00oo000(C3693oOOo0o0o c3693oOOo0o0o) {
        if (o000oooo(c3693oOOo0o0o)) {
            return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 60.0d : 49.0d);
        }
        if (o000oooO(c3693oOOo0o0o)) {
            return Double.valueOf(C3549oOO0ooo.OooO00o(c3693oOOo0o0o.OooO0oo.OooO0o(o00ooOO0(c3693oOOo0o0o.OooO0oo.OooO0o(c3693oOOo0o0o.OooO0O0.OooO0o0()), c3693oOOo0o0o))).OooO0o0());
        }
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 30.0d : 90.0d);
    }

    public static double o00ooOO0(C4432ooO0O000 c4432ooO0O000, C3693oOOo0o0o c3693oOOo0o0o) {
        C4432ooO0O000 c4432ooO0O000OooO0o = c4432ooO0O000.OooO0o(o0OoO00O(c3693oOOo0o0o));
        return C3686oOOo0OoO.OooO0OO((!C3686oOOo0OoO.OooOOO(c4432ooO0O000.OooO0o0()) || C3686oOOo0OoO.OooOOO0(c4432ooO0O000OooO0o.OooO0o0())) ? c4432ooO0O000OooO0o.OooO0o0() : c4432ooO0O000.OooO0o0());
    }

    public static /* synthetic */ Double o0O00o0(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 80.0d : 40.0d);
    }

    public static GH o0OoO00O(C3693oOOo0o0o c3693oOOo0o0o) {
        return GH.OooO00o(c3693oOOo0o0o.OooO0Oo ? 30.0d : 80.0d);
    }

    public static /* synthetic */ Double oOO00O(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 80.0d : 30.0d);
    }

    public static /* synthetic */ Double oo0oOO0(C3693oOOo0o0o c3693oOOo0o0o) {
        return Double.valueOf(c3693oOOo0o0o.OooOO0.OooO0oo().OooO0o0());
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o0() {
        return new C3686oOOo0OoO("surface_container_low", new Function() { // from class: com.ninja.engine.s3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO;
            }
        }, new Function() { // from class: com.ninja.engine.t3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00o0Ooo((C3693oOOo0o0o) obj);
            }
        }, true, null, null, null, null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o000oOoo() {
        return new C3686oOOo0OoO(C5090ra.C5111OooOoOO.OooOoo, new Function() { // from class: com.ninja.engine.L3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO;
            }
        }, new Function() { // from class: com.ninja.engine.M3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00O0000((C3693oOOo0o0o) obj);
            }
        }, true, null, null, null, null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o000oo() {
        return new C3686oOOo0OoO("error_container", new Function() { // from class: com.ninja.engine.N2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooOO0O;
            }
        }, new Function() { // from class: com.ninja.engine.O2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00O00oO((C3693oOOo0o0o) obj);
            }
        }, true, new V4(this), null, new oO0OOOO0(1.0d, 1.0d, 3.0d, 7.0d), new Function() { // from class: com.ninja.engine.P2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.oo00o((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o000oo0() {
        return new C3686oOOo0OoO("control_highlight", new Function() { // from class: com.ninja.engine.E3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO;
            }
        }, new Function() { // from class: com.ninja.engine.F3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00O000o((C3693oOOo0o0o) obj);
            }
        }, false, null, null, null, null, new Function() { // from class: com.ninja.engine.G3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00O00((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o000oo00() {
        return C3686oOOo0OoO.OooO0o("control_activated", new Function() { // from class: com.ninja.engine.h3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0o;
            }
        }, new Function() { // from class: com.ninja.engine.i3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00oOoo((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o000oo0O() {
        return C3686oOOo0OoO.OooO0o("control_normal", new Function() { // from class: com.ninja.engine.S2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooOO0;
            }
        }, new Function() { // from class: com.ninja.engine.d3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.oOO00O((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o000oo0o() {
        return new C3686oOOo0OoO("error", new Function() { // from class: com.ninja.engine.v2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooOO0O;
            }
        }, new Function() { // from class: com.ninja.engine.x2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00O00Oo((C3693oOOo0o0o) obj);
            }
        }, true, new V4(this), null, new oO0OOOO0(3.0d, 4.5d, 7.0d, 11.0d), new Function() { // from class: com.ninja.engine.y2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00O00o0((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o000ooO(@InterfaceC1485da C3693oOOo0o0o c3693oOOo0o0o) {
        return c3693oOOo0o0o.OooO0Oo ? o00oooo0() : o0O0000O();
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o000ooOO() {
        return new C3686oOOo0OoO("inverse_on_surface", new Function() { // from class: com.ninja.engine.h2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO;
            }
        }, new Function() { // from class: com.ninja.engine.i2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00O0O00((C3693oOOo0o0o) obj);
            }
        }, false, new Function() { // from class: com.ninja.engine.j2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00O0O0((C3693oOOo0o0o) obj);
            }
        }, null, new oO0OOOO0(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o000ooo() {
        return new C3686oOOo0OoO("inverse_surface", new Function() { // from class: com.ninja.engine.F2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO;
            }
        }, new Function() { // from class: com.ninja.engine.G2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00O0OO((C3693oOOo0o0o) obj);
            }
        }, false, null, null, null, null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o000ooo0() {
        return new C3686oOOo0OoO("inverse_primary", new Function() { // from class: com.ninja.engine.a4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0o;
            }
        }, new Function() { // from class: com.ninja.engine.b4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00O0O0o((C3693oOOo0o0o) obj);
            }
        }, false, new Function() { // from class: com.ninja.engine.c4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00O0OO0((C3693oOOo0o0o) obj);
            }
        }, null, new oO0OOOO0(3.0d, 4.5d, 7.0d, 11.0d), null);
    }

    public final /* synthetic */ C1602fA o00O00o0(C3693oOOo0o0o c3693oOOo0o0o) {
        return new C1602fA(o000oo(), o000oo0o(), 15.0d, EnumC1664gA.NEARER, false);
    }

    public final /* synthetic */ C3686oOOo0OoO o00O0O0(C3693oOOo0o0o c3693oOOo0o0o) {
        return o000ooo();
    }

    public final /* synthetic */ C3686oOOo0OoO o00O0OO0(C3693oOOo0o0o c3693oOOo0o0o) {
        return o000ooo();
    }

    public final /* synthetic */ C3686oOOo0OoO o00O0Ooo(C3693oOOo0o0o c3693oOOo0o0o) {
        return o000oOoo();
    }

    public final /* synthetic */ C3686oOOo0OoO o00O0o(C3693oOOo0o0o c3693oOOo0o0o) {
        return o000oo();
    }

    public final /* synthetic */ C3686oOOo0OoO o00O0o0(C3693oOOo0o0o c3693oOOo0o0o) {
        return o000oo0o();
    }

    public final /* synthetic */ C3686oOOo0OoO o00O0oOo(C3693oOOo0o0o c3693oOOo0o0o) {
        return o00ooOO();
    }

    public final /* synthetic */ Double o00O0oo(C3693oOOo0o0o c3693oOOo0o0o) {
        if (o000oooO(c3693oOOo0o0o)) {
            return Double.valueOf(C3686oOOo0OoO.OooO0Oo(((Double) o00ooOOo().OooO0OO.apply(c3693oOOo0o0o)).doubleValue(), 4.5d));
        }
        boolean zO000oooo = o000oooo(c3693oOOo0o0o);
        boolean z = c3693oOOo0o0o.OooO0Oo;
        if (zO000oooo) {
            return Double.valueOf(z ? 0.0d : 100.0d);
        }
        return Double.valueOf(z ? 90.0d : 10.0d);
    }

    public final /* synthetic */ C3686oOOo0OoO o00O0ooo(C3693oOOo0o0o c3693oOOo0o0o) {
        return o00ooOOo();
    }

    public final /* synthetic */ C3686oOOo0OoO o00OO(C3693oOOo0o0o c3693oOOo0o0o) {
        return o00ooo0();
    }

    public final /* synthetic */ C3686oOOo0OoO o00OO00O(C3693oOOo0o0o c3693oOOo0o0o) {
        return o00ooOo();
    }

    public final /* synthetic */ C3686oOOo0OoO o00OO00o(C3693oOOo0o0o c3693oOOo0o0o) {
        return o00ooOo0();
    }

    public final /* synthetic */ C3686oOOo0OoO o00OO0O(C3693oOOo0o0o c3693oOOo0o0o) {
        return o00ooOo();
    }

    public final /* synthetic */ C3686oOOo0OoO o00OO0OO(C3693oOOo0o0o c3693oOOo0o0o) {
        return o00ooOo0();
    }

    public final /* synthetic */ C3686oOOo0OoO o00OO0oO(C3693oOOo0o0o c3693oOOo0o0o) {
        return o00ooo00();
    }

    public final /* synthetic */ C3686oOOo0OoO o00OOO0O(C3693oOOo0o0o c3693oOOo0o0o) {
        return o00ooo0o();
    }

    public final /* synthetic */ C3686oOOo0OoO o00OOOO(C3693oOOo0o0o c3693oOOo0o0o) {
        return o00ooo0o();
    }

    public final /* synthetic */ C3686oOOo0OoO o00OOOOo(C3693oOOo0o0o c3693oOOo0o0o) {
        return o00ooo0O();
    }

    public final /* synthetic */ C3686oOOo0OoO o00OOooo(C3693oOOo0o0o c3693oOOo0o0o) {
        return o0O000O();
    }

    public final /* synthetic */ C3686oOOo0OoO o00Oo00(C3693oOOo0o0o c3693oOOo0o0o) {
        return o0OoOoOo();
    }

    public final /* synthetic */ Double o00Oo000(C3693oOOo0o0o c3693oOOo0o0o) {
        if (o000oooo(c3693oOOo0o0o)) {
            return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 0.0d : 100.0d);
        }
        if (o000oooO(c3693oOOo0o0o)) {
            return Double.valueOf(C3686oOOo0OoO.OooO0Oo(((Double) o0OoOoOo().OooO0OO.apply(c3693oOOo0o0o)).doubleValue(), 4.5d));
        }
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 90.0d : 10.0d);
    }

    public final /* synthetic */ C3686oOOo0OoO o00Oo0O(C3693oOOo0o0o c3693oOOo0o0o) {
        return o0OoOoOO();
    }

    public final /* synthetic */ C3686oOOo0OoO o00Oo0Oo(C3693oOOo0o0o c3693oOOo0o0o) {
        return o0O000Oo();
    }

    public final /* synthetic */ C3686oOOo0OoO o00Oo0oO(C3693oOOo0o0o c3693oOOo0o0o) {
        return o0OoOoOO();
    }

    public final /* synthetic */ C3686oOOo0OoO o00Oo0oo(C3693oOOo0o0o c3693oOOo0o0o) {
        return o0O000Oo();
    }

    public final /* synthetic */ C1602fA o00OoOO0(C3693oOOo0o0o c3693oOOo0o0o) {
        return new C1602fA(o00ooOOo(), o00ooOO(), 15.0d, EnumC1664gA.NEARER, false);
    }

    public final /* synthetic */ C1602fA o00OoOOo(C3693oOOo0o0o c3693oOOo0o0o) {
        return new C1602fA(o00ooOOo(), o00ooOO(), 15.0d, EnumC1664gA.NEARER, false);
    }

    public final /* synthetic */ C1602fA o00OoOoo(C3693oOOo0o0o c3693oOOo0o0o) {
        return new C1602fA(o00ooOo0(), o00ooOo(), 10.0d, EnumC1664gA.LIGHTER, true);
    }

    public final /* synthetic */ C1602fA o00Ooo0O(C3693oOOo0o0o c3693oOOo0o0o) {
        return new C1602fA(o00ooOo0(), o00ooOo(), 10.0d, EnumC1664gA.LIGHTER, true);
    }

    public final /* synthetic */ C1602fA o00OoooO(C3693oOOo0o0o c3693oOOo0o0o) {
        return new C1602fA(o00ooo0(), o00ooo00(), 15.0d, EnumC1664gA.NEARER, false);
    }

    public final /* synthetic */ C1602fA o00o000(C3693oOOo0o0o c3693oOOo0o0o) {
        return new C1602fA(o00ooo0(), o00ooo00(), 15.0d, EnumC1664gA.NEARER, false);
    }

    public final /* synthetic */ C1602fA o00o00Oo(C3693oOOo0o0o c3693oOOo0o0o) {
        return new C1602fA(o00ooo0O(), o00ooo0o(), 10.0d, EnumC1664gA.LIGHTER, true);
    }

    public final /* synthetic */ C1602fA o00o0ooo(C3693oOOo0o0o c3693oOOo0o0o) {
        return new C1602fA(o0OoOoOo(), o0O000O(), 15.0d, EnumC1664gA.NEARER, false);
    }

    public final /* synthetic */ C1602fA o00oO000(C3693oOOo0o0o c3693oOOo0o0o) {
        return new C1602fA(o0OoOoOo(), o0O000O(), 15.0d, EnumC1664gA.NEARER, false);
    }

    public final /* synthetic */ C1602fA o00oOo(C3693oOOo0o0o c3693oOOo0o0o) {
        return new C1602fA(o0O000Oo(), o0OoOoOO(), 10.0d, EnumC1664gA.LIGHTER, true);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00oOoO() {
        return C3686oOOo0OoO.OooO0o("neutral_palette_key_color", new Function() { // from class: com.ninja.engine.a2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO;
            }
        }, new Function() { // from class: com.ninja.engine.l2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00O0OOo((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00oOoOO() {
        return C3686oOOo0OoO.OooO0o("neutral_variant_palette_key_color", new Function() { // from class: com.ninja.engine.D4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooOO0;
            }
        }, new Function() { // from class: com.ninja.engine.E4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.oo0oOO0((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00oOoOo() {
        return new C3686oOOo0OoO("on_background", new Function() { // from class: com.ninja.engine.P3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO;
            }
        }, new Function() { // from class: com.ninja.engine.Q3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00O0OoO((C3693oOOo0o0o) obj);
            }
        }, false, new Function() { // from class: com.ninja.engine.R3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00O0Ooo((C3693oOOo0o0o) obj);
            }
        }, null, new oO0OOOO0(3.0d, 3.0d, 4.5d, 7.0d), null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00oOoo0() {
        return new C3686oOOo0OoO("on_error", new Function() { // from class: com.ninja.engine.p4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooOO0O;
            }
        }, new Function() { // from class: com.ninja.engine.q4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00oOOo((C3693oOOo0o0o) obj);
            }
        }, false, new Function() { // from class: com.ninja.engine.r4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00O0o0((C3693oOOo0o0o) obj);
            }
        }, null, new oO0OOOO0(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00oOooo() {
        return new C3686oOOo0OoO("on_error_container", new Function() { // from class: com.ninja.engine.I2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooOO0O;
            }
        }, new Function() { // from class: com.ninja.engine.J2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00O0o0o((C3693oOOo0o0o) obj);
            }
        }, false, new Function() { // from class: com.ninja.engine.K2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00O0o((C3693oOOo0o0o) obj);
            }
        }, null, new oO0OOOO0(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00oo() {
        return new C3686oOOo0OoO("on_tertiary", new Function() { // from class: com.ninja.engine.S3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0oo;
            }
        }, new Function() { // from class: com.ninja.engine.d4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00OOooO((C3693oOOo0o0o) obj);
            }
        }, false, new Function() { // from class: com.ninja.engine.o4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00OOooo((C3693oOOo0o0o) obj);
            }
        }, null, new oO0OOOO0(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00oo0() {
        return new C3686oOOo0OoO("on_primary_container", new Function() { // from class: com.ninja.engine.u4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0o;
            }
        }, new Function() { // from class: com.ninja.engine.v4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00O0oo((C3693oOOo0o0o) obj);
            }
        }, false, new Function() { // from class: com.ninja.engine.w4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00O0ooo((C3693oOOo0o0o) obj);
            }
        }, null, new oO0OOOO0(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00oo00O() {
        return new C3686oOOo0OoO("on_primary", new Function() { // from class: com.ninja.engine.X3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0o;
            }
        }, new Function() { // from class: com.ninja.engine.Y3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00O0oOO((C3693oOOo0o0o) obj);
            }
        }, false, new Function() { // from class: com.ninja.engine.Z3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00O0oOo((C3693oOOo0o0o) obj);
            }
        }, null, new oO0OOOO0(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00oo0O() {
        return new C3686oOOo0OoO("on_secondary", new Function() { // from class: com.ninja.engine.Q1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0oO;
            }
        }, new Function() { // from class: com.ninja.engine.R1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00OO0o((C3693oOOo0o0o) obj);
            }
        }, false, new Function() { // from class: com.ninja.engine.S1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00OO0oO((C3693oOOo0o0o) obj);
            }
        }, null, new oO0OOOO0(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00oo0O0() {
        return new C3686oOOo0OoO("on_primary_fixed_variant", new Function() { // from class: com.ninja.engine.h4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0o;
            }
        }, new Function() { // from class: com.ninja.engine.i4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00OO0O0((C3693oOOo0o0o) obj);
            }
        }, false, new Function() { // from class: com.ninja.engine.j4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00OO0O((C3693oOOo0o0o) obj);
            }
        }, new Function() { // from class: com.ninja.engine.k4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00OO0OO((C3693oOOo0o0o) obj);
            }
        }, new oO0OOOO0(3.0d, 4.5d, 7.0d, 11.0d), null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00oo0OO() {
        return new C3686oOOo0OoO("on_primary_fixed", new Function() { // from class: com.ninja.engine.r2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0o;
            }
        }, new Function() { // from class: com.ninja.engine.s2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00OO000((C3693oOOo0o0o) obj);
            }
        }, false, new Function() { // from class: com.ninja.engine.t2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00OO00O((C3693oOOo0o0o) obj);
            }
        }, new Function() { // from class: com.ninja.engine.u2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00OO00o((C3693oOOo0o0o) obj);
            }
        }, new oO0OOOO0(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00oo0Oo() {
        return new C3686oOOo0OoO("on_secondary_container", new Function() { // from class: com.ninja.engine.o2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0oO;
            }
        }, new Function() { // from class: com.ninja.engine.p2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.oo0O((C3693oOOo0o0o) obj);
            }
        }, false, new Function() { // from class: com.ninja.engine.q2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00OO((C3693oOOo0o0o) obj);
            }
        }, null, new oO0OOOO0(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00oo0o() {
        return new C3686oOOo0OoO("on_secondary_fixed_variant", new Function() { // from class: com.ninja.engine.Z2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0oO;
            }
        }, new Function() { // from class: com.ninja.engine.a3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00OOOO0((C3693oOOo0o0o) obj);
            }
        }, false, new Function() { // from class: com.ninja.engine.b3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00OOOO((C3693oOOo0o0o) obj);
            }
        }, new Function() { // from class: com.ninja.engine.c3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00OOOOo((C3693oOOo0o0o) obj);
            }
        }, new oO0OOOO0(3.0d, 4.5d, 7.0d, 11.0d), null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00oo0o0() {
        return new C3686oOOo0OoO("on_secondary_fixed", new Function() { // from class: com.ninja.engine.d2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0oO;
            }
        }, new Function() { // from class: com.ninja.engine.e2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00OOO0((C3693oOOo0o0o) obj);
            }
        }, false, new Function() { // from class: com.ninja.engine.f2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00OOO0O((C3693oOOo0o0o) obj);
            }
        }, new Function() { // from class: com.ninja.engine.g2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o0o0Oo((C3693oOOo0o0o) obj);
            }
        }, new oO0OOOO0(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00oo0oO() {
        return new C3686oOOo0OoO("on_surface", new Function() { // from class: com.ninja.engine.z4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO;
            }
        }, new Function() { // from class: com.ninja.engine.K4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00OOOo0((C3693oOOo0o0o) obj);
            }
        }, false, new V4(this), null, new oO0OOOO0(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00ooO() {
        return new C3686oOOo0OoO("outline_variant", new Function() { // from class: com.ninja.engine.T3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooOO0;
            }
        }, new Function() { // from class: com.ninja.engine.U3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00OoO0((C3693oOOo0o0o) obj);
            }
        }, false, new V4(this), null, new oO0OOOO0(1.0d, 1.0d, 3.0d, 7.0d), null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00ooO0() {
        return new C3686oOOo0OoO("on_tertiary_fixed", new Function() { // from class: com.ninja.engine.y3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0oo;
            }
        }, new Function() { // from class: com.ninja.engine.z3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00Oo0O0((C3693oOOo0o0o) obj);
            }
        }, false, new Function() { // from class: com.ninja.engine.A3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00Oo0O((C3693oOOo0o0o) obj);
            }
        }, new Function() { // from class: com.ninja.engine.B3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00Oo0Oo((C3693oOOo0o0o) obj);
            }
        }, new oO0OOOO0(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00ooO00() {
        return new C3686oOOo0OoO("on_tertiary_container", new Function() { // from class: com.ninja.engine.k2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0oo;
            }
        }, new Function() { // from class: com.ninja.engine.m2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00Oo000((C3693oOOo0o0o) obj);
            }
        }, false, new Function() { // from class: com.ninja.engine.n2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00Oo00((C3693oOOo0o0o) obj);
            }
        }, null, new oO0OOOO0(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00ooO0O() {
        return new C3686oOOo0OoO("on_tertiary_fixed_variant", new Function() { // from class: com.ninja.engine.m3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0oo;
            }
        }, new Function() { // from class: com.ninja.engine.n3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00Oo0o((C3693oOOo0o0o) obj);
            }
        }, false, new Function() { // from class: com.ninja.engine.o3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00Oo0oO((C3693oOOo0o0o) obj);
            }
        }, new Function() { // from class: com.ninja.engine.p3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00Oo0oo((C3693oOOo0o0o) obj);
            }
        }, new oO0OOOO0(3.0d, 4.5d, 7.0d, 11.0d), null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00ooO0o() {
        return new C3686oOOo0OoO("outline", new Function() { // from class: com.ninja.engine.Y1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooOO0;
            }
        }, new Function() { // from class: com.ninja.engine.Z1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00Oo((C3693oOOo0o0o) obj);
            }
        }, false, new V4(this), null, new oO0OOOO0(1.5d, 3.0d, 4.5d, 7.0d), null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00ooOO() {
        return new C3686oOOo0OoO("primary", new Function() { // from class: com.ninja.engine.U2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0o;
            }
        }, new Function() { // from class: com.ninja.engine.V2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00OoO((C3693oOOo0o0o) obj);
            }
        }, true, new V4(this), null, new oO0OOOO0(3.0d, 4.5d, 7.0d, 11.0d), new Function() { // from class: com.ninja.engine.W2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00OoOO0((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00ooOOo() {
        return new C3686oOOo0OoO("primary_container", new Function() { // from class: com.ninja.engine.I3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0o;
            }
        }, new Function() { // from class: com.ninja.engine.J3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00OoOOO((C3693oOOo0o0o) obj);
            }
        }, true, new V4(this), null, new oO0OOOO0(1.0d, 1.0d, 3.0d, 7.0d), new Function() { // from class: com.ninja.engine.K3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00OoOOo((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00ooOo() {
        return new C3686oOOo0OoO("primary_fixed_dim", new Function() { // from class: com.ninja.engine.P4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0o;
            }
        }, new Function() { // from class: com.ninja.engine.Q4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00Ooo0((C3693oOOo0o0o) obj);
            }
        }, true, new V4(this), null, new oO0OOOO0(1.0d, 1.0d, 3.0d, 7.0d), new Function() { // from class: com.ninja.engine.R4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00Ooo0O((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00ooOo0() {
        return new C3686oOOo0OoO("primary_fixed", new Function() { // from class: com.ninja.engine.M4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0o;
            }
        }, new Function() { // from class: com.ninja.engine.N4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00OoOo((C3693oOOo0o0o) obj);
            }
        }, true, new V4(this), null, new oO0OOOO0(1.0d, 1.0d, 3.0d, 7.0d), new Function() { // from class: com.ninja.engine.O4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00OoOoo((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00ooOoO() {
        return C3686oOOo0OoO.OooO0o("primary_palette_key_color", new Function() { // from class: com.ninja.engine.j3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0o;
            }
        }, new Function() { // from class: com.ninja.engine.k3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00OooO0((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00ooOoo() {
        return new C3686oOOo0OoO("scrim", new Function() { // from class: com.ninja.engine.X2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO;
            }
        }, new Function() { // from class: com.ninja.engine.Y2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00OooOO((C3693oOOo0o0o) obj);
            }
        }, false, null, null, null, null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00ooo0() {
        return new C3686oOOo0OoO("secondary_container", new Function() { // from class: com.ninja.engine.u3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0oO;
            }
        }, new Function() { // from class: com.ninja.engine.v3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00o0000((C3693oOOo0o0o) obj);
            }
        }, true, new V4(this), null, new oO0OOOO0(1.0d, 1.0d, 3.0d, 7.0d), new Function() { // from class: com.ninja.engine.x3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00o000((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00ooo00() {
        return new C3686oOOo0OoO("secondary", new Function() { // from class: com.ninja.engine.T1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0oO;
            }
        }, new Function() { // from class: com.ninja.engine.U1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o0O00o0((C3693oOOo0o0o) obj);
            }
        }, true, new V4(this), null, new oO0OOOO0(3.0d, 4.5d, 7.0d, 11.0d), new Function() { // from class: com.ninja.engine.V1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00OoooO((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00ooo0O() {
        return new C3686oOOo0OoO("secondary_fixed", new Function() { // from class: com.ninja.engine.e4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0oO;
            }
        }, new Function() { // from class: com.ninja.engine.f4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00o000o((C3693oOOo0o0o) obj);
            }
        }, true, new V4(this), null, new oO0OOOO0(1.0d, 1.0d, 3.0d, 7.0d), new Function() { // from class: com.ninja.engine.g4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.oo00oO((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00ooo0o() {
        return new C3686oOOo0OoO("secondary_fixed_dim", new Function() { // from class: com.ninja.engine.x4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0oO;
            }
        }, new Function() { // from class: com.ninja.engine.y4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00o00O0((C3693oOOo0o0o) obj);
            }
        }, true, new V4(this), null, new oO0OOOO0(1.0d, 1.0d, 3.0d, 7.0d), new Function() { // from class: com.ninja.engine.A4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00o00Oo((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00oooO() {
        return C3686oOOo0OoO.OooO0o("secondary_palette_key_color", new Function() { // from class: com.ninja.engine.q3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0oO;
            }
        }, new Function() { // from class: com.ninja.engine.r3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00o00o((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00oooOO() {
        return new C3686oOOo0OoO("shadow", new Function() { // from class: com.ninja.engine.H4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO;
            }
        }, new Function() { // from class: com.ninja.engine.I4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00o00oo((C3693oOOo0o0o) obj);
            }
        }, false, null, null, null, null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00oooOo() {
        return new C3686oOOo0OoO("surface", new Function() { // from class: com.ninja.engine.P1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO;
            }
        }, new Function() { // from class: com.ninja.engine.l3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00o0O00((C3693oOOo0o0o) obj);
            }
        }, true, null, null, null, null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00oooo() {
        return new C3686oOOo0OoO("surface_container", new Function() { // from class: com.ninja.engine.B2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO;
            }
        }, new Function() { // from class: com.ninja.engine.C2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00o0OO((C3693oOOo0o0o) obj);
            }
        }, true, null, null, null, null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00oooo0() {
        return new C3686oOOo0OoO("surface_bright", new Function() { // from class: com.ninja.engine.V3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO;
            }
        }, new Function() { // from class: com.ninja.engine.W3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00o0O0O((C3693oOOo0o0o) obj);
            }
        }, true, null, null, null, null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00ooooO() {
        return new C3686oOOo0OoO("surface_container_high", new Function() { // from class: com.ninja.engine.N3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO;
            }
        }, new Function() { // from class: com.ninja.engine.O3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00o0OOo((C3693oOOo0o0o) obj);
            }
        }, true, null, null, null, null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o00ooooo() {
        return new C3686oOOo0OoO("surface_container_highest", new Function() { // from class: com.ninja.engine.J4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO;
            }
        }, new Function() { // from class: com.ninja.engine.L4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00o0Oo((C3693oOOo0o0o) obj);
            }
        }, true, null, null, null, null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o0O00() {
        return C3686oOOo0OoO.OooO0o("text_secondary_and_tertiary_inverse", new Function() { // from class: com.ninja.engine.L2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooOO0;
            }
        }, new Function() { // from class: com.ninja.engine.M2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00oOo0O((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o0O000() {
        return new C3686oOOo0OoO("surface_variant", new Function() { // from class: com.ninja.engine.B4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooOO0;
            }
        }, new Function() { // from class: com.ninja.engine.C4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00o0oOo((C3693oOOo0o0o) obj);
            }
        }, true, null, null, null, null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o0O00000() {
        return new C3686oOOo0OoO("surface_container_lowest", new Function() { // from class: com.ninja.engine.W1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO;
            }
        }, new Function() { // from class: com.ninja.engine.X1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00o0o0O((C3693oOOo0o0o) obj);
            }
        }, true, null, null, null, null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o0O0000O() {
        return new C3686oOOo0OoO("surface_dim", new Function() { // from class: com.ninja.engine.w2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO;
            }
        }, new Function() { // from class: com.ninja.engine.H2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00o0o((C3693oOOo0o0o) obj);
            }
        }, true, null, null, null, null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o0O0000o() {
        return new C3686oOOo0OoO("surface_tint", new Function() { // from class: com.ninja.engine.b2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0o;
            }
        }, new Function() { // from class: com.ninja.engine.c2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00o0oO((C3693oOOo0o0o) obj);
            }
        }, true, null, null, null, null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o0O000O() {
        return new C3686oOOo0OoO("tertiary", new Function() { // from class: com.ninja.engine.e3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0oo;
            }
        }, new Function() { // from class: com.ninja.engine.f3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00o0oo((C3693oOOo0o0o) obj);
            }
        }, true, new V4(this), null, new oO0OOOO0(3.0d, 4.5d, 7.0d, 11.0d), new Function() { // from class: com.ninja.engine.g3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00o0ooo((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o0O000Oo() {
        return new C3686oOOo0OoO("tertiary_fixed", new Function() { // from class: com.ninja.engine.Q2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0oo;
            }
        }, new Function() { // from class: com.ninja.engine.R2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00oO00o((C3693oOOo0o0o) obj);
            }
        }, true, new V4(this), null, new oO0OOOO0(1.0d, 1.0d, 3.0d, 7.0d), new Function() { // from class: com.ninja.engine.T2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00oOo((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o0O000o() {
        return C3686oOOo0OoO.OooO0o("text_hint_inverse", new Function() { // from class: com.ninja.engine.F4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO;
            }
        }, new Function() { // from class: com.ninja.engine.G4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00oOOOO((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o0O000o0() {
        return C3686oOOo0OoO.OooO0o("tertiary_palette_key_color", new Function() { // from class: com.ninja.engine.C3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0oo;
            }
        }, new Function() { // from class: com.ninja.engine.D3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00oOO((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o0O000oo() {
        return C3686oOOo0OoO.OooO0o("text_primary_inverse_disable_only", new Function() { // from class: com.ninja.engine.s4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO;
            }
        }, new Function() { // from class: com.ninja.engine.t4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00oOo00((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o0O00O0() {
        return C3686oOOo0OoO.OooO0o("text_secondary_and_tertiary_inverse_disabled", new Function() { // from class: com.ninja.engine.w3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO;
            }
        }, new Function() { // from class: com.ninja.engine.H3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00oOoO0((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o0O0o() {
        return new C3686oOOo0OoO("on_surface_variant", new Function() { // from class: com.ninja.engine.D2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooOO0;
            }
        }, new Function() { // from class: com.ninja.engine.E2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00OOOoO((C3693oOOo0o0o) obj);
            }
        }, false, new V4(this), null, new oO0OOOO0(3.0d, 4.5d, 7.0d, 11.0d), null);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o0OoOoOO() {
        return new C3686oOOo0OoO("tertiary_fixed_dim", new Function() { // from class: com.ninja.engine.l4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0oo;
            }
        }, new Function() { // from class: com.ninja.engine.m4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00oO0O0((C3693oOOo0o0o) obj);
            }
        }, true, new V4(this), null, new oO0OOOO0(1.0d, 1.0d, 3.0d, 7.0d), new Function() { // from class: com.ninja.engine.n4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o0oOOo((C3693oOOo0o0o) obj);
            }
        });
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o0OoOoOo() {
        return new C3686oOOo0OoO("tertiary_container", new Function() { // from class: com.ninja.engine.S4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO0oo;
            }
        }, new Function() { // from class: com.ninja.engine.T4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00oo000((C3693oOOo0o0o) obj);
            }
        }, true, new V4(this), null, new oO0OOOO0(1.0d, 1.0d, 3.0d, 7.0d), new Function() { // from class: com.ninja.engine.U4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.o00oO000((C3693oOOo0o0o) obj);
            }
        });
    }

    public final /* synthetic */ C3686oOOo0OoO o0o0Oo(C3693oOOo0o0o c3693oOOo0o0o) {
        return o00ooo0O();
    }

    public final /* synthetic */ C1602fA o0oOOo(C3693oOOo0o0o c3693oOOo0o0o) {
        return new C1602fA(o0O000Oo(), o0OoOoOO(), 10.0d, EnumC1664gA.LIGHTER, true);
    }

    @InterfaceC1485da
    public C3686oOOo0OoO o0ooOoOO() {
        return C3686oOOo0OoO.OooO0o("text_primary_inverse", new Function() { // from class: com.ninja.engine.z2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C3693oOOo0o0o) obj).OooO;
            }
        }, new Function() { // from class: com.ninja.engine.A2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return W4.o00oOOo0((C3693oOOo0o0o) obj);
            }
        });
    }

    public final /* synthetic */ C1602fA oo00o(C3693oOOo0o0o c3693oOOo0o0o) {
        return new C1602fA(o000oo(), o000oo0o(), 15.0d, EnumC1664gA.NEARER, false);
    }

    public final /* synthetic */ C1602fA oo00oO(C3693oOOo0o0o c3693oOOo0o0o) {
        return new C1602fA(o00ooo0O(), o00ooo0o(), 10.0d, EnumC1664gA.LIGHTER, true);
    }

    public final /* synthetic */ Double oo0O(C3693oOOo0o0o c3693oOOo0o0o) {
        if (o000oooO(c3693oOOo0o0o)) {
            return Double.valueOf(C3686oOOo0OoO.OooO0Oo(((Double) o00ooo0().OooO0OO.apply(c3693oOOo0o0o)).doubleValue(), 4.5d));
        }
        return Double.valueOf(c3693oOOo0o0o.OooO0Oo ? 90.0d : 10.0d);
    }
}
