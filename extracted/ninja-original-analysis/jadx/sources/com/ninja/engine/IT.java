package com.ninja.engine;

import android.os.Build;
import android.util.Base64;
import com.app.framework.utils.ShellUtils;
import com.yworks.util.annotation.Obfuscation;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
@Obfuscation(applyToMembers = false)
public class IT {

    @Obfuscation
    public static float OooO00o = 0.0f;

    @Obfuscation
    public static boolean OooO0O0 = false;

    @Obfuscation
    public static int OooO0OO;

    @Obfuscation
    public static KT OooO0Oo = new KT();
    public static String OooO0o0 = "https://example.com/test/xapi/";
    public static String OooO0o = "https://example.com/test/xapi/";

    @InterfaceC1485da
    public static String OooOO0O() {
        return Oooo00o(Build.MODEL);
    }

    @InterfaceC1485da
    public static String OooOO0o(@InterfaceC1485da String str) {
        int length = 4 - (str.length() % 4);
        String str2 = "";
        if (length != 4) {
            for (int i = 0; i < length; i++) {
                str2 = str2 + "=";
            }
        }
        return new String(Base64.decode(str + str2, 0));
    }

    @Obfuscation
    public static void OooOOO(@InterfaceC1485da String str, @InterfaceC1485da final LT lt) {
        XP xp = new XP();
        xp.put("x", OoooO(str));
        xp.put("y", OoooO("alg"));
        new AsyncTaskC1063Ta(new C5085rQ(OooO0o, xp, C5085rQ.OooO00o.POST), new InterfaceC1816iQ() { // from class: com.ninja.engine.DT
            @Override // com.ninja.engine.InterfaceC1816iQ
            public final void OooO00o(C1823ic c1823ic) {
                IT.OoooO0(lt, c1823ic);
            }
        }).OooO00o(OooO0O0).execute(new C5085rQ[0]);
    }

    public static /* synthetic */ void OooOOO0(LT lt, C1823ic c1823ic) {
        int i;
        int i2 = c1823ic.OooO00o;
        if (i2 != 999) {
            switch (i2) {
                case InterfaceC1967kC.OooO0O0.OooOO0O /* 901 */:
                    lt.OooO00o(1);
                    return;
                case InterfaceC1967kC.OooO0O0.OooOO0o /* 902 */:
                    i = 2;
                    break;
                case InterfaceC1967kC.OooO0O0.OooOOO0 /* 903 */:
                    i = 3;
                    break;
                default:
                    lt.OooO00o(0);
                    return;
            }
        } else {
            String str = c1823ic.OooO0OO;
            if (str != null) {
                String[] strArrSplit = OooOO0o(str).split(";");
                for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                    strArrSplit[i3] = OooOO0o(strArrSplit[i3]);
                }
                OooO0Oo.OooO0oO(strArrSplit[1]);
                i = 9;
            } else {
                i = 4;
            }
        }
        lt.OooO00o(i);
    }

    public static /* synthetic */ void OooOOOO(LT lt, C1823ic c1823ic) {
        int i;
        String str;
        if (c1823ic.OooO00o == 999 && (str = c1823ic.OooO0OO) != null) {
            OooO00o = Float.parseFloat(OooOO0o(str));
            if (lt == null) {
                return;
            } else {
                i = 9;
            }
        } else if (lt == null) {
            return;
        } else {
            i = 0;
        }
        lt.OooO00o(i);
    }

    @Obfuscation
    public static void OooOOOo(@InterfaceC1485da String str, @InterfaceC1485da LT lt) {
        XP xp = new XP();
        xp.put("x", OoooO(str));
        xp.put("y", OoooO("cdb"));
        Oooo0O0(new C5085rQ(OooO0o, xp, C5085rQ.OooO00o.POST), lt);
    }

    @Obfuscation
    public static void OooOOo(@InterfaceC1485da File file, @InterfaceC1485da String str, @InterfaceC1485da String str2, final LT lt) {
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, str);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        XP xp = new XP();
        xp.put("x", str);
        xp.put("y", str2);
        new AsyncTaskC1985kQ(new C5085rQ(OooO0o0, xp, C5085rQ.OooO00o.GET), file2, new InterfaceC1816iQ() { // from class: com.ninja.engine.ET
            @Override // com.ninja.engine.InterfaceC1816iQ
            public final void OooO00o(C1823ic c1823ic) {
                IT.o000oOoO(lt, c1823ic);
            }
        });
    }

    @Obfuscation
    public static void OooOOo0(@InterfaceC1485da String str, @InterfaceC1485da String str2, @InterfaceC1485da LT lt) {
        XP xp = new XP();
        xp.put("x", OoooO(str));
        xp.put("y", OoooO("del"));
        xp.put("z", OoooO(str2));
        Oooo0O0(new C5085rQ(OooO0o, xp, C5085rQ.OooO00o.POST), lt);
    }

    @Obfuscation
    public static void OooOOoo(@InterfaceC1485da String str, @InterfaceC1485da String str2, int i, @InterfaceC1485da LT lt) {
        XP xp = new XP();
        xp.put("x", OoooO(str));
        xp.put("y", OoooO("extt"));
        xp.put("z", OoooO(str2));
        xp.put("w", Oooo00O(i));
        Oooo0O0(new C5085rQ(OooO0o, xp, C5085rQ.OooO00o.POST), lt);
    }

    @Obfuscation
    public static void OooOo(@InterfaceC1485da ZT zt, @InterfaceC1485da final LT lt) {
        XP xp = new XP();
        xp.put("x", OoooO(zt.OooO00o));
        xp.put("y", OoooO(zt.OooO0O0));
        xp.put("z", OoooO(zt.OooO0OO));
        xp.put("w", Oooo00O(System.currentTimeMillis()));
        new AsyncTaskC1063Ta(new C5085rQ(null, OooO0o0 + "l.php", xp, C5085rQ.OooO00o.POST), new InterfaceC1816iQ() { // from class: com.ninja.engine.yT
            @Override // com.ninja.engine.InterfaceC1816iQ
            public final void OooO00o(C1823ic c1823ic) {
                IT.Oooo0o(lt, c1823ic);
            }
        }).OooO00o(OooO0O0).execute(new C5085rQ[0]);
    }

    @Obfuscation
    public static void OooOo0(final MT mt) {
        XP xp = new XP();
        xp.put("x", "k");
        new AsyncTaskC1063Ta(new C5085rQ(OooO0o0, xp, C5085rQ.OooO00o.POST), new InterfaceC1816iQ() { // from class: com.ninja.engine.zT
            @Override // com.ninja.engine.InterfaceC1816iQ
            public final void OooO00o(C1823ic c1823ic) {
                IT.Oooo0oO(mt, c1823ic);
            }
        });
    }

    @Obfuscation
    public static void OooOo00(@InterfaceC1485da String str, @InterfaceC1485da ZT zt, int i, @InterfaceC1485da LT lt) {
        XP xp = new XP();
        xp.put("x", OoooO(str));
        xp.put("y", OoooO("gen"));
        xp.put("z", OoooO(zt.OooO0O0));
        xp.put("w", OoooO(zt.OooO0OO));
        xp.put("v", Oooo00O(i));
        Oooo0O0(new C5085rQ(OooO0o, xp, C5085rQ.OooO00o.POST), lt);
    }

    @InterfaceC1485da
    @Obfuscation
    public static String OooOo0O() {
        return Oooo000();
    }

    @Obfuscation
    public static void OooOo0o(String str, String str2) {
        String str3 = str + str2 + "/xapi/";
        OooO0o0 = str3;
        OooO0o = str3 + "admin/";
    }

    @Obfuscation
    public static void OooOoO(@InterfaceC1485da String str, @InterfaceC1485da LT lt) {
        XP xp = new XP();
        xp.put("x", OoooO(str));
        xp.put("y", OoooO("raus"));
        Oooo0O0(new C5085rQ(OooO0o, xp, C5085rQ.OooO00o.POST), lt);
    }

    @Obfuscation
    public static void OooOoO0(@InterfaceC1485da String str, int i, @InterfaceC1485da LT lt) {
        Oooo0oo(OooO0o, str, i, lt);
    }

    @Obfuscation
    public static void OooOoOO(@InterfaceC1485da String str, @InterfaceC1485da String str2, @InterfaceC1485da LT lt) {
        XP xp = new XP();
        xp.put("x", OoooO(str));
        xp.put("y", OoooO("ruid"));
        xp.put("z", OoooO(str2));
        Oooo0O0(new C5085rQ(OooO0o, xp, C5085rQ.OooO00o.POST), lt);
    }

    @Obfuscation
    public static void OooOoo() {
        XP xp = new XP();
        xp.put("x", OoooO("v"));
        new AsyncTaskC1063Ta(new C5085rQ(OooO0o0, xp, C5085rQ.OooO00o.POST), new InterfaceC1816iQ() { // from class: com.ninja.engine.BT
            @Override // com.ninja.engine.InterfaceC1816iQ
            public final void OooO00o(C1823ic c1823ic) {
                IT.Oooo0(c1823ic);
            }
        });
    }

    @Obfuscation
    public static void OooOoo0(@InterfaceC1485da String str, String str2, @InterfaceC1485da LT lt) {
        Oooo(OooO0o, str, str2, lt);
    }

    @Obfuscation
    public static void OooOooO(@InterfaceC0711Ka final LT lt) {
        XP xp = new XP();
        xp.put("x", OoooO("v"));
        new AsyncTaskC1063Ta(new C5085rQ(OooO0o0, xp, C5085rQ.OooO00o.POST), new InterfaceC1816iQ() { // from class: com.ninja.engine.GT
            @Override // com.ninja.engine.InterfaceC1816iQ
            public final void OooO00o(C1823ic c1823ic) {
                IT.OooOOOO(lt, c1823ic);
            }
        });
    }

    public static int OooOooo(long j, @InterfaceC1485da String str) {
        String[] strArrSplit = OooOO0o(str).split(";");
        for (int i = 0; i < strArrSplit.length; i++) {
            strArrSplit[i] = OooOO0o(strArrSplit[i]);
        }
        long j2 = j - Long.parseLong(strArrSplit[0]);
        if (j2 <= -3333 || j2 >= 3333) {
            return 0;
        }
        return Integer.parseInt(strArrSplit[1]);
    }

    public static void Oooo(@InterfaceC1485da String str, @InterfaceC1485da String str2, String str3, @InterfaceC1485da final LT lt) {
        XP xp = new XP();
        xp.put("x", OoooO(str2));
        xp.put("y", OoooO("saus"));
        xp.put("z", OoooO(str3));
        new AsyncTaskC1063Ta(new C5085rQ(str, xp, C5085rQ.OooO00o.POST), new InterfaceC1816iQ() { // from class: com.ninja.engine.HT
            @Override // com.ninja.engine.InterfaceC1816iQ
            public final void OooO00o(C1823ic c1823ic) {
                IT.OooOOO0(lt, c1823ic);
            }
        }).OooO00o(OooO0O0).execute(new C5085rQ[0]);
    }

    public static /* synthetic */ void Oooo0(C1823ic c1823ic) {
        String str;
        if (c1823ic.OooO00o != 999 || (str = c1823ic.OooO0OO) == null) {
            return;
        }
        OooO00o = Float.parseFloat(OooOO0o(str));
    }

    @InterfaceC1485da
    public static String Oooo000() {
        return Oooo00o(OooOO0O() + OoooO0O());
    }

    @InterfaceC1485da
    public static String Oooo00O(long j) {
        StringBuilder sb = new StringBuilder();
        sb.append(j);
        return Oooo00o(sb.toString());
    }

    @InterfaceC1485da
    public static String Oooo00o(@InterfaceC1485da String str) {
        return Base64.encodeToString(str.getBytes(), 9).replace(ShellUtils.COMMAND_LINE_END, "");
    }

    public static void Oooo0O0(@InterfaceC1485da final C5085rQ c5085rQ, @InterfaceC1485da final LT lt) {
        Oooo0o0(new LT() { // from class: com.ninja.engine.AT
            @Override // com.ninja.engine.LT
            public final void OooO00o(int i) {
                IT.Oooo0OO(c5085rQ, lt, i);
            }
        });
    }

    public static /* synthetic */ void Oooo0OO(C5085rQ c5085rQ, final LT lt, int i) {
        new AsyncTaskC1063Ta(c5085rQ, new InterfaceC1816iQ() { // from class: com.ninja.engine.FT
            @Override // com.ninja.engine.InterfaceC1816iQ
            public final void OooO00o(C1823ic c1823ic) {
                IT.OoooOOO(lt, c1823ic);
            }
        }).OooO00o(OooO0O0).execute(new C5085rQ[0]);
    }

    public static /* synthetic */ void Oooo0o(LT lt, C1823ic c1823ic) {
        int iOooOooo;
        int i = c1823ic.OooO00o;
        if (i != 999) {
            switch (i) {
                case InterfaceC1967kC.OooO0O0.OooOO0o /* 902 */:
                    iOooOooo = 2;
                    break;
                case InterfaceC1967kC.OooO0O0.OooOOO0 /* 903 */:
                    iOooOooo = 3;
                    break;
                case InterfaceC1967kC.OooO0O0.OooOOO /* 904 */:
                    iOooOooo = 4;
                    break;
                default:
                    lt.OooO00o(0);
                    return;
            }
        } else {
            if (c1823ic.OooO0OO == null) {
                lt.OooO00o(0);
            }
            iOooOooo = OooOooo(System.currentTimeMillis(), c1823ic.OooO0OO);
        }
        lt.OooO00o(iOooOooo);
    }

    public static void Oooo0o0(@InterfaceC1485da LT lt) {
        lt.OooO00o(9);
    }

    public static /* synthetic */ void Oooo0oO(MT mt, C1823ic c1823ic) {
        mt.OooO00o(c1823ic.OooO00o == 999 ? c1823ic.OooO0OO : null);
    }

    public static void Oooo0oo(@InterfaceC1485da String str, @InterfaceC1485da String str2, int i, @InterfaceC1485da final LT lt) {
        XP xp = new XP();
        xp.put("x", OoooO(str2));
        xp.put("y", OoooO("gaus"));
        xp.put("z", Oooo00O(i));
        new AsyncTaskC1063Ta(new C5085rQ(str, xp, C5085rQ.OooO00o.POST), new InterfaceC1816iQ() { // from class: com.ninja.engine.CT
            @Override // com.ninja.engine.InterfaceC1816iQ
            public final void OooO00o(C1823ic c1823ic) {
                IT.OoooOO0(lt, c1823ic);
            }
        }).OooO00o(OooO0O0).execute(new C5085rQ[0]);
    }

    @InterfaceC1485da
    public static String OoooO(@InterfaceC1485da String str) {
        return Oooo00o(str);
    }

    public static /* synthetic */ void OoooO0(LT lt, C1823ic c1823ic) {
        int i;
        int i2 = c1823ic.OooO00o;
        if (i2 != 901) {
            i = i2 != 999 ? 0 : 9;
        } else {
            i = 1;
        }
        lt.OooO00o(i);
    }

    @Obfuscation
    public static void OoooO00(@InterfaceC1485da String str, boolean z, @InterfaceC1485da LT lt) {
        XP xp = new XP();
        xp.put("x", OoooO(str));
        xp.put("y", OoooO("tgfk"));
        xp.put("z", Oooo00O(z ? 1L : 0L));
        Oooo0O0(new C5085rQ(OooO0o, xp, C5085rQ.OooO00o.POST), lt);
    }

    @InterfaceC1485da
    public static String OoooO0O() {
        long j = Build.TIME;
        StringBuilder sb = new StringBuilder();
        sb.append(j);
        return Oooo00o(sb.toString());
    }

    public static /* synthetic */ void OoooOO0(LT lt, C1823ic c1823ic) {
        int i;
        int i2 = c1823ic.OooO00o;
        if (i2 != 999) {
            switch (i2) {
                case InterfaceC1967kC.OooO0O0.OooOO0O /* 901 */:
                    lt.OooO00o(1);
                    return;
                case InterfaceC1967kC.OooO0O0.OooOO0o /* 902 */:
                    i = 2;
                    break;
                case InterfaceC1967kC.OooO0O0.OooOOO0 /* 903 */:
                    i = 3;
                    break;
                default:
                    lt.OooO00o(0);
                    return;
            }
        } else {
            String str = c1823ic.OooO0OO;
            if (str != null) {
                String[] strArrSplit = OooOO0o(str).split(";");
                for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                    strArrSplit[i3] = OooOO0o(strArrSplit[i3]);
                }
                OooO0OO = Integer.parseInt(strArrSplit[0]);
                OooO0Oo.OooO0oO(strArrSplit[1]);
                i = 9;
            } else {
                i = 4;
            }
        }
        lt.OooO00o(i);
    }

    public static /* synthetic */ void OoooOOO(LT lt, C1823ic c1823ic) {
        int i;
        int i2 = c1823ic.OooO00o;
        if (i2 == 901) {
            i = 1;
        } else if (i2 != 903) {
            i = i2 != 999 ? 0 : 9;
        } else {
            i = 3;
        }
        lt.OooO00o(i);
    }

    public static /* synthetic */ void o000oOoO(LT lt, C1823ic c1823ic) {
        lt.OooO00o(c1823ic.OooO00o == 999 ? 9 : 0);
    }
}
