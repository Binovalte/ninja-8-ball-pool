package com.ninja.engine;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class Z0 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    public static V0 OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e) throws IOException {
        abstractC4798oooOOoo0.OooO0OO();
        V0.OooO00o oooO00o = null;
        C2370o00O00o c2370o00O00oOooOO0O = null;
        C2367o00O00O c2367o00O00OOooO0oo = null;
        boolean zOooOO0O = false;
        while (abstractC4798oooOOoo0.OooOO0()) {
            String strOooOOo = abstractC4798oooOOoo0.OooOOo();
            strOooOOo.hashCode();
            switch (strOooOOo) {
                case "o":
                    c2367o00O00OOooO0oo = C2379o00O0OO0.OooO0oo(abstractC4798oooOOoo0, c1517e);
                    break;
                case "pt":
                    c2370o00O00oOooOO0O = C2379o00O0OO0.OooOO0O(abstractC4798oooOOoo0, c1517e);
                    break;
                case "inv":
                    zOooOO0O = abstractC4798oooOOoo0.OooOO0O();
                    break;
                case "mode":
                    String strOooOOoo = abstractC4798oooOOoo0.OooOOoo();
                    strOooOOoo.hashCode();
                    switch (strOooOOoo) {
                        case "a":
                            break;
                        case "i":
                            c1517e.OooO00o("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            oooO00o = V0.OooO00o.MASK_MODE_INTERSECT;
                            continue;
                            break;
                        case "n":
                            oooO00o = V0.OooO00o.MASK_MODE_NONE;
                            continue;
                            break;
                        case "s":
                            oooO00o = V0.OooO00o.MASK_MODE_SUBTRACT;
                            continue;
                            break;
                        default:
                            C3487oOO00oo0.OooO0o0("Unknown mask mode " + strOooOOo + ". Defaulting to Add.");
                            break;
                    }
                    oooO00o = V0.OooO00o.MASK_MODE_ADD;
                    break;
                default:
                    abstractC4798oooOOoo0.OoooO0O();
                    break;
            }
        }
        abstractC4798oooOOoo0.OooO0o0();
        return new V0(oooO00o, c2370o00O00oOooOO0O, c2367o00O00OOooO0oo, zOooOO0O);
    }
}
