package com.ninja.engine;

import androidx.appcompat.widget.SearchView;
import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.ar, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1305ar {
    public static AbstractC4798oooOOoo0.OooO00o OooO00o = AbstractC4798oooOOoo0.OooO00o.OooO00o("s", "e", "o", SearchView.o0000O0, C1824id.OooO0O0, "hd");

    public static C1245Zq OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e) throws IOException {
        String strOooOOoo = null;
        C1245Zq.OooO00o oooO00oOooO0OO = null;
        C2366o00O000o c2366o00O000oOooO0o = null;
        C2366o00O000o c2366o00O000oOooO0o2 = null;
        C2366o00O000o c2366o00O000oOooO0o3 = null;
        boolean zOooOO0O = false;
        while (abstractC4798oooOOoo0.OooOO0()) {
            int iOooo0O0 = abstractC4798oooOOoo0.Oooo0O0(OooO00o);
            if (iOooo0O0 == 0) {
                c2366o00O000oOooO0o = C2379o00O0OO0.OooO0o(abstractC4798oooOOoo0, c1517e, false);
            } else if (iOooo0O0 == 1) {
                c2366o00O000oOooO0o2 = C2379o00O0OO0.OooO0o(abstractC4798oooOOoo0, c1517e, false);
            } else if (iOooo0O0 == 2) {
                c2366o00O000oOooO0o3 = C2379o00O0OO0.OooO0o(abstractC4798oooOOoo0, c1517e, false);
            } else if (iOooo0O0 == 3) {
                strOooOOoo = abstractC4798oooOOoo0.OooOOoo();
            } else if (iOooo0O0 == 4) {
                oooO00oOooO0OO = C1245Zq.OooO00o.OooO0OO(abstractC4798oooOOoo0.OooOOO0());
            } else if (iOooo0O0 != 5) {
                abstractC4798oooOOoo0.OoooO0O();
            } else {
                zOooOO0O = abstractC4798oooOOoo0.OooOO0O();
            }
        }
        return new C1245Zq(strOooOOoo, oooO00oOooO0OO, c2366o00O000oOooO0o, c2366o00O000oOooO0o2, c2366o00O000oOooO0o3, zOooOO0O);
    }
}
