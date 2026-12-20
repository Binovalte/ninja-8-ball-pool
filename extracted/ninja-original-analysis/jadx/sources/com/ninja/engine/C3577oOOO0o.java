package com.ninja.engine;

import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.oOOO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3577oOOO0o implements AF<C3599oOOOOO> {
    public static final C3577oOOO0o OooO00o = new C3577oOOO0o();
    public static final AbstractC4798oooOOoo0.OooO00o OooO0O0 = AbstractC4798oooOOoo0.OooO00o.OooO00o("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of");

    @Override // com.ninja.engine.AF
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public C3599oOOOOO OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, float f) throws IOException {
        C3599oOOOOO.OooO00o oooO00o = C3599oOOOOO.OooO00o.CENTER;
        abstractC4798oooOOoo0.OooO0OO();
        C3599oOOOOO.OooO00o oooO00o2 = oooO00o;
        String strOooOOoo = null;
        String strOooOOoo2 = null;
        float fOooOO0o = 0.0f;
        int iOooOOO0 = 0;
        float fOooOO0o2 = 0.0f;
        float fOooOO0o3 = 0.0f;
        int iOooO0Oo = 0;
        int iOooO0Oo2 = 0;
        float fOooOO0o4 = 0.0f;
        boolean zOooOO0O = true;
        while (abstractC4798oooOOoo0.OooOO0()) {
            switch (abstractC4798oooOOoo0.Oooo0O0(OooO0O0)) {
                case 0:
                    strOooOOoo = abstractC4798oooOOoo0.OooOOoo();
                    break;
                case 1:
                    strOooOOoo2 = abstractC4798oooOOoo0.OooOOoo();
                    break;
                case 2:
                    fOooOO0o = (float) abstractC4798oooOOoo0.OooOO0o();
                    break;
                case 3:
                    int iOooOOO1 = abstractC4798oooOOoo0.OooOOO0();
                    oooO00o2 = C3599oOOOOO.OooO00o.CENTER;
                    if (iOooOOO1 <= oooO00o2.ordinal() && iOooOOO1 >= 0) {
                        oooO00o2 = C3599oOOOOO.OooO00o.values()[iOooOOO1];
                    }
                    break;
                case 4:
                    iOooOOO0 = abstractC4798oooOOoo0.OooOOO0();
                    break;
                case 5:
                    fOooOO0o2 = (float) abstractC4798oooOOoo0.OooOO0o();
                    break;
                case 6:
                    fOooOO0o3 = (float) abstractC4798oooOOoo0.OooOO0o();
                    break;
                case 7:
                    iOooO0Oo = C4808oooOoOO.OooO0Oo(abstractC4798oooOOoo0);
                    break;
                case 8:
                    iOooO0Oo2 = C4808oooOoOO.OooO0Oo(abstractC4798oooOOoo0);
                    break;
                case 9:
                    fOooOO0o4 = (float) abstractC4798oooOOoo0.OooOO0o();
                    break;
                case 10:
                    zOooOO0O = abstractC4798oooOOoo0.OooOO0O();
                    break;
                default:
                    abstractC4798oooOOoo0.Oooo0OO();
                    abstractC4798oooOOoo0.OoooO0O();
                    break;
            }
        }
        abstractC4798oooOOoo0.OooO0o0();
        return new C3599oOOOOO(strOooOOoo, strOooOOoo2, fOooOO0o, oooO00o2, iOooOOO0, fOooOO0o2, fOooOO0o3, iOooO0Oo, iOooO0Oo2, fOooOO0o4, zOooOO0O);
    }
}
