package com.ninja.engine;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.oo00Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4144oo00Oo {
    public static final AbstractC4798oooOOoo0.OooO00o OooO00o = AbstractC4798oooOOoo0.OooO00o.OooO00o("ch", "size", "w", "style", "fFamily", "data");
    public static final AbstractC4798oooOOoo0.OooO00o OooO0O0 = AbstractC4798oooOOoo0.OooO00o.OooO00o("shapes");

    public static C4149oo00Oo0o OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e) throws IOException {
        ArrayList arrayList = new ArrayList();
        abstractC4798oooOOoo0.OooO0OO();
        double dOooOO0o = 0.0d;
        String strOooOOoo = null;
        String strOooOOoo2 = null;
        double dOooOO0o2 = 0.0d;
        char cCharAt = 0;
        while (abstractC4798oooOOoo0.OooOO0()) {
            int iOooo0O0 = abstractC4798oooOOoo0.Oooo0O0(OooO00o);
            if (iOooo0O0 == 0) {
                cCharAt = abstractC4798oooOOoo0.OooOOoo().charAt(0);
            } else if (iOooo0O0 == 1) {
                dOooOO0o2 = abstractC4798oooOOoo0.OooOO0o();
            } else if (iOooo0O0 == 2) {
                dOooOO0o = abstractC4798oooOOoo0.OooOO0o();
            } else if (iOooo0O0 == 3) {
                strOooOOoo = abstractC4798oooOOoo0.OooOOoo();
            } else if (iOooo0O0 == 4) {
                strOooOOoo2 = abstractC4798oooOOoo0.OooOOoo();
            } else if (iOooo0O0 != 5) {
                abstractC4798oooOOoo0.Oooo0OO();
                abstractC4798oooOOoo0.OoooO0O();
            } else {
                abstractC4798oooOOoo0.OooO0OO();
                while (abstractC4798oooOOoo0.OooOO0()) {
                    if (abstractC4798oooOOoo0.Oooo0O0(OooO0O0) != 0) {
                        abstractC4798oooOOoo0.Oooo0OO();
                        abstractC4798oooOOoo0.OoooO0O();
                    } else {
                        abstractC4798oooOOoo0.OooO0O0();
                        while (abstractC4798oooOOoo0.OooOO0()) {
                            arrayList.add((C0963Pq) oO0O0O0o.OooO00o(abstractC4798oooOOoo0, c1517e));
                        }
                        abstractC4798oooOOoo0.OooO0Oo();
                    }
                }
                abstractC4798oooOOoo0.OooO0o0();
            }
        }
        abstractC4798oooOOoo0.OooO0o0();
        return new C4149oo00Oo0o(arrayList, cCharAt, dOooOO0o2, dOooOO0o, strOooOOoo, strOooOOoo2);
    }
}
