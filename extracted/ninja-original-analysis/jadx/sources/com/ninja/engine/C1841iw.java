package com.ninja.engine;

import com.app.framework.utils.ShellUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.iw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nIndent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Indent.kt\nkotlin/text/StringsKt__IndentKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,123:1\n113#1,2:125\n115#1,4:140\n120#1,2:153\n113#1,2:162\n115#1,4:177\n120#1,2:184\n1#2:124\n1#2:150\n1#2:181\n1#2:205\n1569#3,11:127\n1864#3,2:138\n1866#3:151\n1580#3:152\n766#3:155\n857#3,2:156\n1549#3:158\n1620#3,3:159\n1569#3,11:164\n1864#3,2:175\n1866#3:182\n1580#3:183\n1569#3,11:192\n1864#3,2:203\n1866#3:206\n1580#3:207\n151#4,6:144\n151#4,6:186\n*S KotlinDebug\n*F\n+ 1 Indent.kt\nkotlin/text/StringsKt__IndentKt\n*L\n38#1:125,2\n38#1:140,4\n38#1:153,2\n78#1:162,2\n78#1:177,4\n78#1:184,2\n38#1:150\n78#1:181\n114#1:205\n38#1:127,11\n38#1:138,2\n38#1:151\n38#1:152\n74#1:155\n74#1:156,2\n75#1:158\n75#1:159,3\n78#1:164,11\n78#1:175,2\n78#1:182\n78#1:183\n114#1:192,11\n114#1:203,2\n114#1:206\n114#1:207\n39#1:144,6\n101#1:186,6\n*E\n"})
public class C1841iw extends C1785hw {

    /* JADX INFO: renamed from: com.ninja.engine.iw$OooO00o */
    public static final class OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<String, String> {
        public static final OooO00o OooOo00 = new OooO00o();

        public OooO00o() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final String OooOoO(@InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(str, "line");
            return str;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.iw$OooO0O0 */
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4234oo0OO00<String, String> {
        public final /* synthetic */ String OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(String str) {
            super(1);
            this.OooOo00 = str;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final String OooOoO(@InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(str, "line");
            return this.OooOo00 + str;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.iw$OooO0OO */
    public static final class OooO0OO extends O000OO0O implements InterfaceC4234oo0OO00<String, String> {
        public final /* synthetic */ String OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(String str) {
            super(1);
            this.OooOo00 = str;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final String OooOoO(@InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(str, "it");
            if (C4989pw.o000Oooo(str)) {
                return str.length() < this.OooOo00.length() ? this.OooOo00 : str;
            }
            return this.OooOo00 + str;
        }
    }

    @InterfaceC1993ka
    public static final String OooO(@InterfaceC1993ka String str, @InterfaceC1993ka String str2) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "indent");
        return C1911jq.o0000o0(C1911jq.o0000oOo(C5051qw.o00OOOoO(str), new OooO0OO(str2)), ShellUtils.COMMAND_LINE_END, null, null, 0, null, null, 62, null);
    }

    public static final InterfaceC4234oo0OO00<String, String> OooO0oO(String str) {
        return str.length() == 0 ? OooO00o.OooOo00 : new OooO0O0(str);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    public static final int OooO0oo(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            if (!C3018o0oOoo0O.OooOOo(str.charAt(i))) {
                if (i == -1) {
                    return str.length();
                }
                return i;
            }
            i++;
        }
        i = -1;
        if (i == -1) {
            return str.length();
        }
        return i;
    }

    public static /* synthetic */ String OooOO0(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "    ";
        }
        return OooO(str, str2);
    }

    public static final String OooOO0O(List<String> list, int i, InterfaceC4234oo0OO00<? super String, String> interfaceC4234oo0OO00, InterfaceC4234oo0OO00<? super String, String> interfaceC4234oo0OO01) {
        String strOooOoO;
        int iOooo0O0 = C3114o0oooOoO.Oooo0O0(list);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            String str = (String) obj;
            if ((i2 == 0 || i2 == iOooo0O0) && C4989pw.o000Oooo(str)) {
                str = null;
            } else {
                String strOooOoO2 = interfaceC4234oo0OO01.OooOoO(str);
                if (strOooOoO2 != null && (strOooOoO = interfaceC4234oo0OO00.OooOoO(strOooOoO2)) != null) {
                    str = strOooOoO;
                }
            }
            if (str != null) {
                arrayList.add(str);
            }
            i2 = i3;
        }
        String string = ((StringBuilder) C3124o0ooooo0.o00O(arrayList, new StringBuilder(i), (null & 2) != 0 ? ", " : ShellUtils.COMMAND_LINE_END, (null & 4) != 0 ? "" : null, (null & 8) == 0 ? null : "", (null & 16) != 0 ? -1 : 0, (null & 32) != 0 ? "..." : null, (null & 64) != 0 ? null : null)).toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC1993ka
    public static final String OooOO0o(@InterfaceC1993ka String str, @InterfaceC1993ka String str2) {
        String strOooOoO;
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "newIndent");
        List<String> listO00OOoo = C5051qw.o00OOoo(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO00OOoo) {
            if (!C4989pw.o000Oooo((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C3117o0oooo00.Ooooo00(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(OooO0oo((String) it.next())));
        }
        Integer num = (Integer) C3124o0ooooo0.o00OoOo0(arrayList2);
        int i = 0;
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (str2.length() * listO00OOoo.size());
        InterfaceC4234oo0OO00<String, String> interfaceC4234oo0OO00OooO0oO = OooO0oO(str2);
        int iOooo0O0 = C3114o0oooOoO.Oooo0O0(listO00OOoo);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listO00OOoo) {
            int i2 = i + 1;
            if (i < 0) {
                C3114o0oooOoO.OoooOoO();
            }
            String str3 = (String) obj2;
            if ((i == 0 || i == iOooo0O0) && C4989pw.o000Oooo(str3)) {
                str3 = null;
            } else {
                String strO0O000oo = C5193sw.o0O000oo(str3, iIntValue);
                if (strO0O000oo != null && (strOooOoO = interfaceC4234oo0OO00OooO0oO.OooOoO(strO0O000oo)) != null) {
                    str3 = strOooOoO;
                }
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            i = i2;
        }
        String string = ((StringBuilder) C3124o0ooooo0.o00O(arrayList3, new StringBuilder(length), (null & 2) != 0 ? ", " : ShellUtils.COMMAND_LINE_END, (null & 4) != 0 ? "" : null, (null & 8) == 0 ? null : "", (null & 16) != 0 ? -1 : 0, (null & 32) != 0 ? "..." : null, (null & 64) != 0 ? null : null)).toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC1993ka
    public static final String OooOOO(@InterfaceC1993ka String str, @InterfaceC1993ka String str2, @InterfaceC1993ka String str3) {
        int i;
        String strOooOoO;
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "newIndent");
        C4897ooooo0.OooOOOo(str3, "marginPrefix");
        if (!(!C4989pw.o000Oooo(str3))) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
        List<String> listO00OOoo = C5051qw.o00OOoo(str);
        int length = str.length() + (str2.length() * listO00OOoo.size());
        InterfaceC4234oo0OO00<String, String> interfaceC4234oo0OO00OooO0oO = OooO0oO(str2);
        int iOooo0O0 = C3114o0oooOoO.Oooo0O0(listO00OOoo);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : listO00OOoo) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                C3114o0oooOoO.OoooOoO();
            }
            String str4 = (String) obj;
            String strSubstring = null;
            if ((i2 == 0 || i2 == iOooo0O0) && C4989pw.o000Oooo(str4)) {
                str4 = null;
            } else {
                int length2 = str4.length();
                int i4 = 0;
                while (true) {
                    if (i4 >= length2) {
                        i = -1;
                        break;
                    }
                    if (!C3018o0oOoo0O.OooOOo(str4.charAt(i4))) {
                        i = i4;
                        break;
                    }
                    i4++;
                }
                if (i != -1) {
                    int i5 = i;
                    if (C4989pw.o000oooO(str4, str3, i, false, 4, null)) {
                        int length3 = i5 + str3.length();
                        C4897ooooo0.OooOOO(str4, "null cannot be cast to non-null type java.lang.String");
                        strSubstring = str4.substring(length3);
                        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
                    }
                }
                if (strSubstring != null && (strOooOoO = interfaceC4234oo0OO00OooO0oO.OooOoO(strSubstring)) != null) {
                    str4 = strOooOoO;
                }
            }
            if (str4 != null) {
                arrayList.add(str4);
            }
            i2 = i3;
        }
        String string = ((StringBuilder) C3124o0ooooo0.o00O(arrayList, new StringBuilder(length), (null & 2) != 0 ? ", " : ShellUtils.COMMAND_LINE_END, (null & 4) != 0 ? "" : null, (null & 8) == 0 ? null : "", (null & 16) != 0 ? -1 : 0, (null & 32) != 0 ? "..." : null, (null & 64) != 0 ? null : null)).toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String OooOOO0(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "";
        }
        return OooOO0o(str, str2);
    }

    public static /* synthetic */ String OooOOOO(String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "";
        }
        if ((i & 2) != 0) {
            str3 = "|";
        }
        return OooOOO(str, str2, str3);
    }

    @InterfaceC4719oooO000o
    @InterfaceC1993ka
    public static String OooOOOo(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return OooOO0o(str, "");
    }

    public static /* synthetic */ String OooOOo(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "|";
        }
        return OooOOo0(str, str2);
    }

    @InterfaceC4719oooO000o
    @InterfaceC1993ka
    public static final String OooOOo0(@InterfaceC1993ka String str, @InterfaceC1993ka String str2) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "marginPrefix");
        return OooOOO(str, "", str2);
    }
}
