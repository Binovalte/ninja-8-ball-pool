package com.ninja.engine;

import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.oo00OoO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4151oo00OoO0 {
    public static final AbstractC4798oooOOoo0.OooO00o OooO00o = AbstractC4798oooOOoo0.OooO00o.OooO00o("fFamily", "fName", "fStyle", "ascent");

    public static C4143oo00OOoo OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0) throws IOException {
        abstractC4798oooOOoo0.OooO0OO();
        String strOooOOoo = null;
        String strOooOOoo2 = null;
        String strOooOOoo3 = null;
        float fOooOO0o = 0.0f;
        while (abstractC4798oooOOoo0.OooOO0()) {
            int iOooo0O0 = abstractC4798oooOOoo0.Oooo0O0(OooO00o);
            if (iOooo0O0 == 0) {
                strOooOOoo = abstractC4798oooOOoo0.OooOOoo();
            } else if (iOooo0O0 == 1) {
                strOooOOoo2 = abstractC4798oooOOoo0.OooOOoo();
            } else if (iOooo0O0 == 2) {
                strOooOOoo3 = abstractC4798oooOOoo0.OooOOoo();
            } else if (iOooo0O0 != 3) {
                abstractC4798oooOOoo0.Oooo0OO();
                abstractC4798oooOOoo0.OoooO0O();
            } else {
                fOooOO0o = (float) abstractC4798oooOOoo0.OooOO0o();
            }
        }
        abstractC4798oooOOoo0.OooO0o0();
        return new C4143oo00OOoo(strOooOOoo, strOooOOoo2, strOooOOoo3, fOooOO0o);
    }
}
