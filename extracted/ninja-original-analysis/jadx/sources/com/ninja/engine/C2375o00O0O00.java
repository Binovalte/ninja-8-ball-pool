package com.ninja.engine;

import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.o00O0O00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2375o00O0O00 {
    public static AbstractC4798oooOOoo0.OooO00o OooO00o = AbstractC4798oooOOoo0.OooO00o.OooO00o(C5236td.OooO00o);
    public static AbstractC4798oooOOoo0.OooO00o OooO0O0 = AbstractC4798oooOOoo0.OooO00o.OooO00o("fc", "sc", "sw", "t");

    public static C2362o00O0 OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e) throws IOException {
        abstractC4798oooOOoo0.OooO0OO();
        C2362o00O0 c2362o00O0OooO0O0 = null;
        while (abstractC4798oooOOoo0.OooOO0()) {
            if (abstractC4798oooOOoo0.Oooo0O0(OooO00o) != 0) {
                abstractC4798oooOOoo0.Oooo0OO();
                abstractC4798oooOOoo0.OoooO0O();
            } else {
                c2362o00O0OooO0O0 = OooO0O0(abstractC4798oooOOoo0, c1517e);
            }
        }
        abstractC4798oooOOoo0.OooO0o0();
        return c2362o00O0OooO0O0 == null ? new C2362o00O0(null, null, null, null) : c2362o00O0OooO0O0;
    }

    public static C2362o00O0 OooO0O0(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e) throws IOException {
        abstractC4798oooOOoo0.OooO0OO();
        C2364o00O000 c2364o00O000OooO0OO = null;
        C2364o00O000 c2364o00O000OooO0OO2 = null;
        C2366o00O000o c2366o00O000oOooO0o0 = null;
        C2366o00O000o c2366o00O000oOooO0o1 = null;
        while (abstractC4798oooOOoo0.OooOO0()) {
            int iOooo0O0 = abstractC4798oooOOoo0.Oooo0O0(OooO0O0);
            if (iOooo0O0 == 0) {
                c2364o00O000OooO0OO = C2379o00O0OO0.OooO0OO(abstractC4798oooOOoo0, c1517e);
            } else if (iOooo0O0 == 1) {
                c2364o00O000OooO0OO2 = C2379o00O0OO0.OooO0OO(abstractC4798oooOOoo0, c1517e);
            } else if (iOooo0O0 == 2) {
                c2366o00O000oOooO0o0 = C2379o00O0OO0.OooO0o0(abstractC4798oooOOoo0, c1517e);
            } else if (iOooo0O0 != 3) {
                abstractC4798oooOOoo0.Oooo0OO();
                abstractC4798oooOOoo0.OoooO0O();
            } else {
                c2366o00O000oOooO0o1 = C2379o00O0OO0.OooO0o0(abstractC4798oooOOoo0, c1517e);
            }
        }
        abstractC4798oooOOoo0.OooO0o0();
        return new C2362o00O0(c2364o00O000OooO0OO, c2364o00O000OooO0OO2, c2366o00O000oOooO0o0, c2366o00O000oOooO0o1);
    }
}
