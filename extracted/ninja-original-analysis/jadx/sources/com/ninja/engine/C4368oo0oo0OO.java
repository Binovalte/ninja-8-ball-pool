package com.ninja.engine;

import androidx.appcompat.widget.SearchView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.ninja.engine.oo0oo0OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4368oo0oo0OO {
    public static AbstractC4798oooOOoo0.OooO00o OooO00o = AbstractC4798oooOOoo0.OooO00o.OooO00o(SearchView.o0000O0, "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", C1445d.Oooo0oo);
    public static final AbstractC4798oooOOoo0.OooO00o OooO0O0 = AbstractC4798oooOOoo0.OooO00o.OooO00o("p", "k");
    public static final AbstractC4798oooOOoo0.OooO00o OooO0OO = AbstractC4798oooOOoo0.OooO00o.OooO00o("n", "v");

    public static C4362oo0oo0 OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strOooOOoo = null;
        EnumC4369oo0oo0Oo enumC4369oo0oo0Oo = null;
        C2363o00O00 c2363o00O00OooO0oO = null;
        C2369o00O00Oo c2369o00O00OoOooO = null;
        C2369o00O00Oo c2369o00O00OoOooO2 = null;
        C2366o00O000o c2366o00O000oOooO0o0 = null;
        C1180Xq.OooO0O0 oooO0O0 = null;
        C1180Xq.OooO0OO oooO0OO = null;
        float fOooOO0o = 0.0f;
        C2366o00O000o c2366o00O000o = null;
        boolean zOooOO0O = false;
        C2367o00O00O c2367o00O00O = null;
        while (abstractC4798oooOOoo0.OooOO0()) {
            switch (abstractC4798oooOOoo0.Oooo0O0(OooO00o)) {
                case 0:
                    strOooOOoo = abstractC4798oooOOoo0.OooOOoo();
                    continue;
                case 1:
                    abstractC4798oooOOoo0.OooO0OO();
                    int iOooOOO0 = -1;
                    while (abstractC4798oooOOoo0.OooOO0()) {
                        int iOooo0O0 = abstractC4798oooOOoo0.Oooo0O0(OooO0O0);
                        C2363o00O00 c2363o00O00 = c2363o00O00OooO0oO;
                        if (iOooo0O0 == 0) {
                            iOooOOO0 = abstractC4798oooOOoo0.OooOOO0();
                        } else if (iOooo0O0 != 1) {
                            abstractC4798oooOOoo0.Oooo0OO();
                            abstractC4798oooOOoo0.OoooO0O();
                        } else {
                            c2363o00O00OooO0oO = C2379o00O0OO0.OooO0oO(abstractC4798oooOOoo0, c1517e, iOooOOO0);
                        }
                        c2363o00O00OooO0oO = c2363o00O00;
                    }
                    abstractC4798oooOOoo0.OooO0o0();
                    break;
                case 2:
                    c2367o00O00O = C2379o00O0OO0.OooO0oo(abstractC4798oooOOoo0, c1517e);
                    continue;
                case 3:
                    enumC4369oo0oo0Oo = abstractC4798oooOOoo0.OooOOO0() == 1 ? EnumC4369oo0oo0Oo.LINEAR : EnumC4369oo0oo0Oo.RADIAL;
                    break;
                case 4:
                    c2369o00O00OoOooO = C2379o00O0OO0.OooO(abstractC4798oooOOoo0, c1517e);
                    continue;
                case 5:
                    c2369o00O00OoOooO2 = C2379o00O0OO0.OooO(abstractC4798oooOOoo0, c1517e);
                    continue;
                case 6:
                    c2366o00O000oOooO0o0 = C2379o00O0OO0.OooO0o0(abstractC4798oooOOoo0, c1517e);
                    continue;
                case 7:
                    oooO0O0 = C1180Xq.OooO0O0.values()[abstractC4798oooOOoo0.OooOOO0() - 1];
                    break;
                case 8:
                    oooO0OO = C1180Xq.OooO0OO.values()[abstractC4798oooOOoo0.OooOOO0() - 1];
                    break;
                case 9:
                    fOooOO0o = (float) abstractC4798oooOOoo0.OooOO0o();
                    break;
                case 10:
                    zOooOO0O = abstractC4798oooOOoo0.OooOO0O();
                    continue;
                case 11:
                    abstractC4798oooOOoo0.OooO0O0();
                    while (abstractC4798oooOOoo0.OooOO0()) {
                        abstractC4798oooOOoo0.OooO0OO();
                        String strOooOOoo2 = null;
                        C2366o00O000o c2366o00O000oOooO0o1 = null;
                        while (abstractC4798oooOOoo0.OooOO0()) {
                            int iOooo0O1 = abstractC4798oooOOoo0.Oooo0O0(OooO0OO);
                            C2366o00O000o c2366o00O000o2 = c2366o00O000o;
                            if (iOooo0O1 != 0) {
                                if (iOooo0O1 != 1) {
                                    abstractC4798oooOOoo0.Oooo0OO();
                                    abstractC4798oooOOoo0.OoooO0O();
                                } else {
                                    c2366o00O000oOooO0o1 = C2379o00O0OO0.OooO0o0(abstractC4798oooOOoo0, c1517e);
                                }
                                c2366o00O000o = c2366o00O000o2;
                            } else {
                                strOooOOoo2 = abstractC4798oooOOoo0.OooOOoo();
                            }
                        }
                        C2366o00O000o c2366o00O000o3 = c2366o00O000o;
                        abstractC4798oooOOoo0.OooO0o0();
                        if (strOooOOoo2.equals("o")) {
                            c2366o00O000o = c2366o00O000oOooO0o1;
                        } else {
                            if (strOooOOoo2.equals(C1445d.Oooo0oo) || strOooOOoo2.equals("g")) {
                                c1517e.OooOo0o(true);
                                arrayList.add(c2366o00O000oOooO0o1);
                            }
                            c2366o00O000o = c2366o00O000o3;
                        }
                    }
                    C2366o00O000o c2366o00O000o4 = c2366o00O000o;
                    abstractC4798oooOOoo0.OooO0Oo();
                    if (arrayList.size() == 1) {
                        arrayList.add(arrayList.get(0));
                    }
                    c2366o00O000o = c2366o00O000o4;
                    continue;
                default:
                    abstractC4798oooOOoo0.Oooo0OO();
                    abstractC4798oooOOoo0.OoooO0O();
                    continue;
            }
            strOooOOoo = strOooOOoo;
        }
        String str = strOooOOoo;
        if (c2367o00O00O == null) {
            c2367o00O00O = new C2367o00O00O(Collections.singletonList(new O0(100)));
        }
        return new C4362oo0oo0(str, enumC4369oo0oo0Oo, c2363o00O00OooO0oO, c2367o00O00O, c2369o00O00OoOooO, c2369o00O00OoOooO2, c2366o00O000oOooO0o0, oooO0O0, oooO0OO, fOooOO0o, arrayList, c2366o00O000o, zOooOO0O);
    }
}
