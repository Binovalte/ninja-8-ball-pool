package com.ninja.engine;

import android.graphics.PointF;
import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.o00O0O0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2376o00O0O0O {
    public static final AbstractC4798oooOOoo0.OooO00o OooO00o = AbstractC4798oooOOoo0.OooO00o.OooO00o(C5236td.OooO00o, "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");
    public static final AbstractC4798oooOOoo0.OooO00o OooO0O0 = AbstractC4798oooOOoo0.OooO00o.OooO00o("k");

    public static boolean OooO00o(C3470oOO00O c3470oOO00O) {
        return c3470oOO00O == null || (c3470oOO00O.OooO0OO() && c3470oOO00O.OooO0O0().get(0).OooO0O0.equals(0.0f, 0.0f));
    }

    public static boolean OooO0O0(InterfaceC2377o00O0O0o<PointF, PointF> interfaceC2377o00O0O0o) {
        return interfaceC2377o00O0O0o == null || (!(interfaceC2377o00O0O0o instanceof C2372o00O00oO) && interfaceC2377o00O0O0o.OooO0OO() && interfaceC2377o00O0O0o.OooO0O0().get(0).OooO0O0.equals(0.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean OooO0OO(C2366o00O000o c2366o00O000o) {
        return c2366o00O000o == null || (c2366o00O000o.OooO0OO() && ((Float) ((O0) c2366o00O000o.OooO0O0().get(0)).OooO0O0).floatValue() == 0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean OooO0Oo(C2371o00O00o0 c2371o00O00o0) {
        return c2371o00O00o0 == null || (c2371o00O00o0.OooO0OO() && ((C5185so) ((O0) c2371o00O00o0.OooO0O0().get(0)).OooO0O0).OooO00o(1.0f, 1.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean OooO0o(C2366o00O000o c2366o00O000o) {
        return c2366o00O000o == null || (c2366o00O000o.OooO0OO() && ((Float) ((O0) c2366o00O000o.OooO0O0().get(0)).OooO0O0).floatValue() == 0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean OooO0o0(C2366o00O000o c2366o00O000o) {
        return c2366o00O000o == null || (c2366o00O000o.OooO0OO() && ((Float) ((O0) c2366o00O000o.OooO0O0().get(0)).OooO0O0).floatValue() == 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code duplicated, block: B:24:0x0090  */
    /* JADX WARN: Code duplicated, block: B:26:0x009f  */
    public static C2374o00O0O0 OooO0oO(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e) throws IOException {
        C2366o00O000o c2366o00O000oOooO0o;
        boolean z = false;
        boolean z2 = abstractC4798oooOOoo0.OooOoOO() == AbstractC4798oooOOoo0.OooO0O0.BEGIN_OBJECT;
        if (z2) {
            abstractC4798oooOOoo0.OooO0OO();
        }
        C2366o00O000o c2366o00O000o = null;
        C3470oOO00O c3470oOO00OOooO00o = null;
        InterfaceC2377o00O0O0o<PointF, PointF> interfaceC2377o00O0O0oOooO0O0 = null;
        C2371o00O00o0 c2371o00O00o0OooOO0 = null;
        C2366o00O000o c2366o00O000oOooO0o2 = null;
        C2366o00O000o c2366o00O000oOooO0o3 = null;
        C2367o00O00O c2367o00O00OOooO0oo = null;
        C2366o00O000o c2366o00O000oOooO0o4 = null;
        C2366o00O000o c2366o00O000oOooO0o5 = null;
        while (abstractC4798oooOOoo0.OooOO0()) {
            switch (abstractC4798oooOOoo0.Oooo0O0(OooO00o)) {
                case 0:
                    abstractC4798oooOOoo0.OooO0OO();
                    while (abstractC4798oooOOoo0.OooOO0()) {
                        if (abstractC4798oooOOoo0.Oooo0O0(OooO0O0) != 0) {
                            abstractC4798oooOOoo0.Oooo0OO();
                            abstractC4798oooOOoo0.OoooO0O();
                        } else {
                            c3470oOO00OOooO00o = C2368o00O00OO.OooO00o(abstractC4798oooOOoo0, c1517e);
                        }
                    }
                    abstractC4798oooOOoo0.OooO0o0();
                    z = false;
                    break;
                case 1:
                    interfaceC2377o00O0O0oOooO0O0 = C2368o00O00OO.OooO0O0(abstractC4798oooOOoo0, c1517e);
                    z = false;
                    break;
                case 2:
                    c2371o00O00o0OooOO0 = C2379o00O0OO0.OooOO0(abstractC4798oooOOoo0, c1517e);
                    z = false;
                    break;
                case 3:
                    c1517e.OooO00o("Lottie doesn't support 3D layers.");
                    c2366o00O000oOooO0o = C2379o00O0OO0.OooO0o(abstractC4798oooOOoo0, c1517e, z);
                    if (c2366o00O000oOooO0o.OooO0O0().isEmpty()) {
                        if (((O0) c2366o00O000oOooO0o.OooO0O0().get(0)).OooO0O0 == 0) {
                            c2366o00O000oOooO0o.OooO0O0().set(0, new O0(c1517e, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(c1517e.OooO0o())));
                        }
                        c2366o00O000o = c2366o00O000oOooO0o;
                        z = false;
                    } else {
                        c2366o00O000oOooO0o.OooO0O0().add(new O0(c1517e, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(c1517e.OooO0o())));
                    }
                    c2366o00O000o = c2366o00O000oOooO0o;
                    z = false;
                    break;
                case 4:
                    c2366o00O000oOooO0o = C2379o00O0OO0.OooO0o(abstractC4798oooOOoo0, c1517e, z);
                    if (c2366o00O000oOooO0o.OooO0O0().isEmpty()) {
                        if (((O0) c2366o00O000oOooO0o.OooO0O0().get(0)).OooO0O0 == 0) {
                            c2366o00O000oOooO0o.OooO0O0().set(0, new O0(c1517e, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(c1517e.OooO0o())));
                        }
                        c2366o00O000o = c2366o00O000oOooO0o;
                        z = false;
                    } else {
                        c2366o00O000oOooO0o.OooO0O0().add(new O0(c1517e, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(c1517e.OooO0o())));
                    }
                    c2366o00O000o = c2366o00O000oOooO0o;
                    z = false;
                    break;
                case 5:
                    c2367o00O00OOooO0oo = C2379o00O0OO0.OooO0oo(abstractC4798oooOOoo0, c1517e);
                    break;
                case 6:
                    c2366o00O000oOooO0o4 = C2379o00O0OO0.OooO0o(abstractC4798oooOOoo0, c1517e, z);
                    break;
                case 7:
                    c2366o00O000oOooO0o5 = C2379o00O0OO0.OooO0o(abstractC4798oooOOoo0, c1517e, z);
                    break;
                case 8:
                    c2366o00O000oOooO0o2 = C2379o00O0OO0.OooO0o(abstractC4798oooOOoo0, c1517e, z);
                    break;
                case 9:
                    c2366o00O000oOooO0o3 = C2379o00O0OO0.OooO0o(abstractC4798oooOOoo0, c1517e, z);
                    break;
                default:
                    abstractC4798oooOOoo0.Oooo0OO();
                    abstractC4798oooOOoo0.OoooO0O();
                    break;
            }
        }
        if (z2) {
            abstractC4798oooOOoo0.OooO0o0();
        }
        C3470oOO00O c3470oOO00O = OooO00o(c3470oOO00OOooO00o) ? null : c3470oOO00OOooO00o;
        InterfaceC2377o00O0O0o<PointF, PointF> interfaceC2377o00O0O0o = OooO0O0(interfaceC2377o00O0O0oOooO0O0) ? null : interfaceC2377o00O0O0oOooO0O0;
        C2366o00O000o c2366o00O000o2 = OooO0OO(c2366o00O000o) ? null : c2366o00O000o;
        if (OooO0Oo(c2371o00O00o0OooOO0)) {
            c2371o00O00o0OooOO0 = null;
        }
        return new C2374o00O0O0(c3470oOO00O, interfaceC2377o00O0O0o, c2371o00O00o0OooOO0, c2366o00O000o2, c2367o00O00OOooO0oo, c2366o00O000oOooO0o4, c2366o00O000oOooO0o5, OooO0o(c2366o00O000oOooO0o2) ? null : c2366o00O000oOooO0o2, OooO0o0(c2366o00O000oOooO0o3) ? null : c2366o00O000oOooO0o3);
    }
}
