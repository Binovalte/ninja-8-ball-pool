package com.ninja.engine;

import com.app.framework.utils.ShellUtils;
import java.io.PrintStream;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.oooooo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4915oooooo00 {

    /* JADX INFO: renamed from: com.ninja.engine.oooooo00$OooO00o */
    public interface OooO00o {
        int get(int i);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooooo00$OooO0O0 */
    public interface OooO0O0 {
        int get(String str);
    }

    public static void OooO00o(String[] strArr) {
        OooO0OO("{frame:22,\ntarget:'widget1',\neasing:'easeIn',\ncurveFit:'spline',\nprogress:0.3,\nalpha:0.2,\nelevation:0.7,\nrotationZ:23,\nrotationX:25.0,\nrotationY:27.0,\npivotX:15,\npivotY:17,\npivotTarget:'32',\npathRotate:23,\nscaleX:0.5,\nscaleY:0.7,\ntranslationX:5,\ntranslationY:7,\ntranslationZ:11,\n}");
    }

    public static C1734hC OooO0O0(String str, OooO0O0 oooO0O0, OooO00o oooO00o) {
        PrintStream printStream;
        String str2;
        C1734hC c1734hC = new C1734hC();
        try {
            C2863o0OoooO c2863o0OoooOOooO0Oo = C2865o0OoooOO.OooO0Oo(str);
            int size = c2863o0OoooOOooO0Oo.size();
            for (int i = 0; i < size; i++) {
                C2862o0Oooo0o c2862o0Oooo0o = (C2862o0Oooo0o) c2863o0OoooOOooO0Oo.Oooo00O(i);
                String strOooO0o0 = c2862o0Oooo0o.OooO0o0();
                C2861o0Oooo0 c2861o0Oooo0O0OoOo0 = c2862o0Oooo0o.o0OoOo0();
                int i2 = oooO0O0.get(strOooO0o0);
                if (i2 == -1) {
                    System.err.println("unknown type " + strOooO0o0);
                } else {
                    int i3 = oooO00o.get(i2);
                    if (i3 != 1) {
                        if (i3 == 2) {
                            c1734hC.OooO0O0(i2, c2861o0Oooo0O0OoOo0.OooOOO());
                            printStream = System.out;
                            str2 = "parse " + strOooO0o0 + " INT_MASK > " + c2861o0Oooo0O0OoOo0.OooOOO();
                        } else if (i3 == 4) {
                            c1734hC.OooO00o(i2, c2861o0Oooo0O0OoOo0.OooOO0());
                            printStream = System.out;
                            str2 = "parse " + strOooO0o0 + " FLOAT_MASK > " + c2861o0Oooo0O0OoOo0.OooOO0();
                        } else if (i3 == 8) {
                            c1734hC.OooO0OO(i2, c2861o0Oooo0O0OoOo0.OooO0o0());
                            printStream = System.out;
                            str2 = "parse " + strOooO0o0 + " STRING_MASK > " + c2861o0Oooo0O0OoOo0.OooO0o0();
                        }
                        printStream.println(str2);
                    } else {
                        c1734hC.OooO0Oo(i2, c2863o0OoooOOooO0Oo.Oooo0o(i));
                    }
                }
            }
        } catch (C2866o0OoooOo e) {
            System.err.println(e.toString() + ShellUtils.COMMAND_LINE_END + Arrays.toString(e.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        return c1734hC;
    }

    public static C1734hC OooO0OO(String str) {
        return OooO0O0(str, new OooO0O0() { // from class: com.ninja.engine.oooooOOo
            @Override // com.ninja.engine.C4915oooooo00.OooO0O0
            public final int get(String str2) {
                return C1859jC.OooO00o(str2);
            }
        }, new OooO00o() { // from class: com.ninja.engine.oooooOoo
            @Override // com.ninja.engine.C4915oooooo00.OooO00o
            public final int get(int i) {
                return C1859jC.OooO0O0(i);
            }
        });
    }
}
