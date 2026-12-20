package com.ninja.engine;

import com.app.framework.utils.ShellUtils;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class oO0O0O0o {
    public static AbstractC4798oooOOoo0.OooO00o OooO00o = AbstractC4798oooOOoo0.OooO00o.OooO00o("ty", C1445d.Oooo0oo);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    @InterfaceC0711Ka
    public static InterfaceC4563ooOOOoo0 OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e) throws IOException {
        InterfaceC4563ooOOOoo0 interfaceC4563ooOOOoo0OooO00o;
        String strOooOOoo;
        abstractC4798oooOOoo0.OooO0OO();
        byte b = 2;
        int iOooOOO0 = 2;
        while (true) {
            interfaceC4563ooOOOoo0OooO00o = null;
            if (!abstractC4798oooOOoo0.OooOO0()) {
                strOooOOoo = null;
                break;
            }
            int iOooo0O0 = abstractC4798oooOOoo0.Oooo0O0(OooO00o);
            if (iOooo0O0 == 0) {
                strOooOOoo = abstractC4798oooOOoo0.OooOOoo();
                break;
            }
            if (iOooo0O0 != 1) {
                abstractC4798oooOOoo0.Oooo0OO();
                abstractC4798oooOOoo0.OoooO0O();
            } else {
                iOooOOO0 = abstractC4798oooOOoo0.OooOOO0();
            }
        }
        if (strOooOOoo == null) {
            return null;
        }
        switch (strOooOOoo.hashCode()) {
            case 3239:
                if (!strOooOOoo.equals("el")) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case 3270:
                if (!strOooOOoo.equals("fl")) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case 3295:
                if (!strOooOOoo.equals("gf")) {
                    b = -1;
                }
                break;
            case 3307:
                if (!strOooOOoo.equals("gr")) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case 3308:
                if (!strOooOOoo.equals("gs")) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case 3488:
                if (!strOooOOoo.equals("mm")) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            case 3633:
                if (!strOooOOoo.equals("rc")) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case 3646:
                if (!strOooOOoo.equals("rp")) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            case 3669:
                if (!strOooOOoo.equals(ShellUtils.COMMAND_SH)) {
                    b = -1;
                } else {
                    b = 8;
                }
                break;
            case 3679:
                if (!strOooOOoo.equals("sr")) {
                    b = -1;
                } else {
                    b = 9;
                }
                break;
            case 3681:
                if (!strOooOOoo.equals("st")) {
                    b = -1;
                } else {
                    b = 10;
                }
                break;
            case 3705:
                if (!strOooOOoo.equals("tm")) {
                    b = -1;
                } else {
                    b = 11;
                }
                break;
            case 3710:
                if (!strOooOOoo.equals("tr")) {
                    b = -1;
                } else {
                    b = 12;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                interfaceC4563ooOOOoo0OooO00o = C3043o0oo0O0o.OooO00o(abstractC4798oooOOoo0, c1517e, iOooOOO0);
                break;
            case 1:
                interfaceC4563ooOOOoo0OooO00o = C0935Oq.OooO00o(abstractC4798oooOOoo0, c1517e);
                break;
            case 2:
                interfaceC4563ooOOOoo0OooO00o = C4366oo0oo00o.OooO00o(abstractC4798oooOOoo0, c1517e);
                break;
            case 3:
                interfaceC4563ooOOOoo0OooO00o = C0988Qq.OooO00o(abstractC4798oooOOoo0, c1517e);
                break;
            case 4:
                interfaceC4563ooOOOoo0OooO00o = C4368oo0oo0OO.OooO00o(abstractC4798oooOOoo0, c1517e);
                break;
            case 5:
                interfaceC4563ooOOOoo0OooO00o = C3133o6.OooO00o(abstractC4798oooOOoo0);
                c1517e.OooO00o("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 6:
                interfaceC4563ooOOOoo0OooO00o = C1576el.OooO00o(abstractC4798oooOOoo0, c1517e);
                break;
            case 7:
                interfaceC4563ooOOOoo0OooO00o = C0627Hl.OooO00o(abstractC4798oooOOoo0, c1517e);
                break;
            case 8:
                interfaceC4563ooOOOoo0OooO00o = C1158Wq.OooO00o(abstractC4798oooOOoo0, c1517e);
                break;
            case 9:
                interfaceC4563ooOOOoo0OooO00o = C5297ug.OooO00o(abstractC4798oooOOoo0, c1517e);
                break;
            case 10:
                interfaceC4563ooOOOoo0OooO00o = C1219Yq.OooO00o(abstractC4798oooOOoo0, c1517e);
                break;
            case 11:
                interfaceC4563ooOOOoo0OooO00o = C1305ar.OooO00o(abstractC4798oooOOoo0, c1517e);
                break;
            case 12:
                interfaceC4563ooOOOoo0OooO00o = C2376o00O0O0O.OooO0oO(abstractC4798oooOOoo0, c1517e);
                break;
            default:
                C3487oOO00oo0.OooO0o0("Unknown shape type " + strOooOOoo);
                break;
        }
        while (abstractC4798oooOOoo0.OooOO0()) {
            abstractC4798oooOOoo0.OoooO0O();
        }
        abstractC4798oooOOoo0.OooO0o0();
        return interfaceC4563ooOOOoo0OooO00o;
    }
}
