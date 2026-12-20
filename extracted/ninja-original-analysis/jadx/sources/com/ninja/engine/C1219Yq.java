package com.ninja.engine;

import androidx.appcompat.widget.SearchView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.ninja.engine.Yq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1219Yq {
    public static AbstractC4798oooOOoo0.OooO00o OooO00o = AbstractC4798oooOOoo0.OooO00o.OooO00o(SearchView.o0000O0, "c", "w", "o", "lc", "lj", "ml", "hd", C1445d.Oooo0oo);
    public static final AbstractC4798oooOOoo0.OooO00o OooO0O0 = AbstractC4798oooOOoo0.OooO00o.OooO00o("n", "v");

    public static C1180Xq OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strOooOOoo = null;
        C2366o00O000o c2366o00O000o = null;
        C2364o00O000 c2364o00O000OooO0OO = null;
        C2366o00O000o c2366o00O000oOooO0o0 = null;
        C1180Xq.OooO0O0 oooO0O0 = null;
        C1180Xq.OooO0OO oooO0OO = null;
        float fOooOO0o = 0.0f;
        boolean zOooOO0O = false;
        C2367o00O00O c2367o00O00O = null;
        while (abstractC4798oooOOoo0.OooOO0()) {
            switch (abstractC4798oooOOoo0.Oooo0O0(OooO00o)) {
                case 0:
                    strOooOOoo = abstractC4798oooOOoo0.OooOOoo();
                    break;
                case 1:
                    c2364o00O000OooO0OO = C2379o00O0OO0.OooO0OO(abstractC4798oooOOoo0, c1517e);
                    break;
                case 2:
                    c2366o00O000oOooO0o0 = C2379o00O0OO0.OooO0o0(abstractC4798oooOOoo0, c1517e);
                    break;
                case 3:
                    c2367o00O00O = C2379o00O0OO0.OooO0oo(abstractC4798oooOOoo0, c1517e);
                    break;
                case 4:
                    oooO0O0 = C1180Xq.OooO0O0.values()[abstractC4798oooOOoo0.OooOOO0() - 1];
                    break;
                case 5:
                    oooO0OO = C1180Xq.OooO0OO.values()[abstractC4798oooOOoo0.OooOOO0() - 1];
                    break;
                case 6:
                    fOooOO0o = (float) abstractC4798oooOOoo0.OooOO0o();
                    break;
                case 7:
                    zOooOO0O = abstractC4798oooOOoo0.OooOO0O();
                    break;
                case 8:
                    abstractC4798oooOOoo0.OooO0O0();
                    while (abstractC4798oooOOoo0.OooOO0()) {
                        abstractC4798oooOOoo0.OooO0OO();
                        String strOooOOoo2 = null;
                        C2366o00O000o c2366o00O000oOooO0o1 = null;
                        while (abstractC4798oooOOoo0.OooOO0()) {
                            int iOooo0O0 = abstractC4798oooOOoo0.Oooo0O0(OooO0O0);
                            if (iOooo0O0 == 0) {
                                strOooOOoo2 = abstractC4798oooOOoo0.OooOOoo();
                            } else if (iOooo0O0 != 1) {
                                abstractC4798oooOOoo0.Oooo0OO();
                                abstractC4798oooOOoo0.OoooO0O();
                            } else {
                                c2366o00O000oOooO0o1 = C2379o00O0OO0.OooO0o0(abstractC4798oooOOoo0, c1517e);
                            }
                        }
                        abstractC4798oooOOoo0.OooO0o0();
                        strOooOOoo2.hashCode();
                        switch (strOooOOoo2) {
                            case "d":
                            case "g":
                                c1517e.OooOo0o(true);
                                arrayList.add(c2366o00O000oOooO0o1);
                                break;
                            case "o":
                                c2366o00O000o = c2366o00O000oOooO0o1;
                                break;
                        }
                    }
                    abstractC4798oooOOoo0.OooO0Oo();
                    if (arrayList.size() == 1) {
                        arrayList.add(arrayList.get(0));
                    }
                    break;
                default:
                    abstractC4798oooOOoo0.OoooO0O();
                    break;
            }
        }
        if (c2367o00O00O == null) {
            c2367o00O00O = new C2367o00O00O(Collections.singletonList(new O0(100)));
        }
        return new C1180Xq(strOooOOoo, c2366o00O000o, arrayList, c2364o00O000OooO0OO, c2367o00O00O, c2366o00O000oOooO0o0, oooO0O0, oooO0OO, fOooOO0o, zOooOO0O);
    }
}
