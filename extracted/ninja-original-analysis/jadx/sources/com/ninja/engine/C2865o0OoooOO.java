package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0OoooOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2865o0OoooOO {
    public static boolean OooO0Oo = false;
    public String OooO00o;
    public boolean OooO0O0 = false;
    public int OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.o0OoooOO$OooO00o */
    public enum OooO00o {
        UNKNOWN,
        OBJECT,
        ARRAY,
        NUMBER,
        STRING,
        KEY,
        TOKEN
    }

    public C2865o0OoooOO(String str) {
        this.OooO00o = str;
    }

    public static C2863o0OoooO OooO0Oo(String str) throws C2866o0OoooOo {
        return new C2865o0OoooOO(str).OooO0OO();
    }

    public final C2861o0Oooo0 OooO00o(C2861o0Oooo0 c2861o0Oooo0, int i, OooO00o oooO00o, boolean z, char[] cArr) {
        C2861o0Oooo0 c2861o0Oooo0OoooooO;
        if (OooO0Oo) {
            System.out.println("CREATE " + oooO00o + " at " + cArr[i]);
        }
        switch (oooO00o.ordinal()) {
            case 1:
                c2861o0Oooo0OoooooO = C2863o0OoooO.OoooooO(cArr);
                i++;
                break;
            case 2:
                c2861o0Oooo0OoooooO = C2856o0Ooo0oo.OooOooo(cArr);
                i++;
                break;
            case 3:
                c2861o0Oooo0OoooooO = C2860o0Oooo.OooOooO(cArr);
                break;
            case 4:
                c2861o0Oooo0OoooooO = C2868o0Ooooo0.OooOooO(cArr);
                break;
            case 5:
                c2861o0Oooo0OoooooO = C2862o0Oooo0o.OooOooo(cArr);
                break;
            case 6:
                c2861o0Oooo0OoooooO = C2867o0Ooooo.OooOooO(cArr);
                break;
            default:
                c2861o0Oooo0OoooooO = null;
                break;
        }
        if (c2861o0Oooo0OoooooO == null) {
            return null;
        }
        c2861o0Oooo0OoooooO.OooOoO(this.OooO0OO);
        if (z) {
            c2861o0Oooo0OoooooO.OooOoOO(i);
        }
        if (c2861o0Oooo0 instanceof C2844o0Ooo) {
            c2861o0Oooo0OoooooO.OooOo0o((C2844o0Ooo) c2861o0Oooo0);
        }
        return c2861o0Oooo0OoooooO;
    }

    public final C2861o0Oooo0 OooO0O0(int i, char c, C2861o0Oooo0 c2861o0Oooo0, char[] cArr) throws C2866o0OoooOo {
        if (c == '\t' || c == '\n' || c == '\r' || c == ' ') {
            return c2861o0Oooo0;
        }
        if (c == '\"' || c == '\'') {
            return c2861o0Oooo0 instanceof C2863o0OoooO ? OooO00o(c2861o0Oooo0, i, OooO00o.KEY, true, cArr) : OooO00o(c2861o0Oooo0, i, OooO00o.STRING, true, cArr);
        }
        if (c == '[') {
            return OooO00o(c2861o0Oooo0, i, OooO00o.ARRAY, true, cArr);
        }
        if (c != ']') {
            if (c == '{') {
                return OooO00o(c2861o0Oooo0, i, OooO00o.OBJECT, true, cArr);
            }
            if (c != '}') {
                switch (c) {
                    case '+':
                    case '-':
                    case '.':
                    case '0':
                    case '1':
                    case '2':
                    case '3':
                    case '4':
                    case '5':
                    case '6':
                    case '7':
                    case '8':
                    case androidx.constraintlayout.widget.OooO0o.o0000OoO /* 57 */:
                        return OooO00o(c2861o0Oooo0, i, OooO00o.NUMBER, true, cArr);
                    case ',':
                    case androidx.constraintlayout.widget.OooO0o.o0000o0 /* 58 */:
                        return c2861o0Oooo0;
                    case '/':
                        int i2 = i + 1;
                        if (i2 >= cArr.length || cArr[i2] != '/') {
                            return c2861o0Oooo0;
                        }
                        this.OooO0O0 = true;
                        return c2861o0Oooo0;
                    default:
                        if (!(c2861o0Oooo0 instanceof C2844o0Ooo) || (c2861o0Oooo0 instanceof C2863o0OoooO)) {
                            return OooO00o(c2861o0Oooo0, i, OooO00o.KEY, true, cArr);
                        }
                        C2861o0Oooo0 c2861o0Oooo0OooO00o = OooO00o(c2861o0Oooo0, i, OooO00o.TOKEN, true, cArr);
                        C2867o0Ooooo c2867o0Ooooo = (C2867o0Ooooo) c2861o0Oooo0OooO00o;
                        if (c2867o0Ooooo.Oooo00o(c, i)) {
                            return c2861o0Oooo0OooO00o;
                        }
                        throw new C2866o0OoooOo("incorrect token <" + c + "> at line " + this.OooO0OO, c2867o0Ooooo);
                }
            }
        }
        c2861o0Oooo0.OooOo(i - 1);
        C2861o0Oooo0 c2861o0Oooo0OooO0o = c2861o0Oooo0.OooO0o();
        c2861o0Oooo0OooO0o.OooOo(i);
        return c2861o0Oooo0OooO0o;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0132 A[EDGE_INSN: B:105:0x0132->B:115:? BREAK  A[LOOP:1: B:14:0x0036->B:85:0x012c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:33:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0071  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:40:0x007c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x00be  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:75:0x0101  */
    /* JADX WARN: Code duplicated, block: B:77:0x010c  */
    public C2863o0OoooO OooO0OO() throws C2866o0OoooOo {
        boolean z;
        long j;
        char c;
        long j2;
        C2867o0Ooooo c2867o0Ooooo;
        long j3;
        char[] charArray = this.OooO00o.toCharArray();
        int length = charArray.length;
        int i = 1;
        this.OooO0OO = 1;
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i2 = -1;
                break;
            }
            char c2 = charArray[i2];
            if (c2 == '{') {
                break;
            }
            if (c2 == '\n') {
                this.OooO0OO++;
            }
            i2++;
        }
        if (i2 == -1) {
            throw new C2866o0OoooOo("invalid json content", null);
        }
        C2863o0OoooO c2863o0OoooOOoooooO = C2863o0OoooO.OoooooO(charArray);
        c2863o0OoooOOoooooO.OooOoO(this.OooO0OO);
        c2863o0OoooOOoooooO.OooOoOO(i2);
        int i3 = i2 + 1;
        C2861o0Oooo0 c2861o0Oooo0OooO0o = c2863o0OoooOOoooooO;
        while (i3 < length) {
            char c3 = charArray[i3];
            if (c3 == '\n') {
                this.OooO0OO += i;
            }
            if (this.OooO0O0) {
                if (c3 == '\n') {
                    this.OooO0O0 = z2;
                    if (c2861o0Oooo0OooO0o == null) {
                        break;
                        break;
                    }
                    if (!c2861o0Oooo0OooO0o.OooOo00()) {
                        c2861o0Oooo0OooO0o = OooO0O0(i3, c3, c2861o0Oooo0OooO0o, charArray);
                    } else if (c2861o0Oooo0OooO0o instanceof C2863o0OoooO) {
                        if (c2861o0Oooo0OooO0o instanceof C2856o0Ooo0oo) {
                            z = c2861o0Oooo0OooO0o instanceof C2868o0Ooooo0;
                            if (z) {
                                j3 = c2861o0Oooo0OooO0o.OooOo00;
                                if (charArray[(int) j3] == c3) {
                                    c2861o0Oooo0OooO0o.OooOoOO(j3 + 1);
                                }
                            } else {
                                if (c2861o0Oooo0OooO0o instanceof C2867o0Ooooo) {
                                    c2867o0Ooooo = (C2867o0Ooooo) c2861o0Oooo0OooO0o;
                                    if (!c2867o0Ooooo.Oooo00o(c3, i3)) {
                                        throw new C2866o0OoooOo("parsing incorrect token " + c2867o0Ooooo.OooO0o0() + " at line " + this.OooO0OO, c2867o0Ooooo);
                                    }
                                }
                                if (c2861o0Oooo0OooO0o instanceof C2862o0Oooo0o) {
                                    j = c2861o0Oooo0OooO0o.OooOo00;
                                    c = charArray[(int) j];
                                    if (c != '\'') {
                                        c2861o0Oooo0OooO0o.OooOoOO(j + 1);
                                        c2861o0Oooo0OooO0o.OooOo(i3 - 1);
                                    } else {
                                        c2861o0Oooo0OooO0o.OooOoOO(j + 1);
                                        c2861o0Oooo0OooO0o.OooOo(i3 - 1);
                                    }
                                } else {
                                    j = c2861o0Oooo0OooO0o.OooOo00;
                                    c = charArray[(int) j];
                                    if (c != '\'') {
                                        c2861o0Oooo0OooO0o.OooOoOO(j + 1);
                                        c2861o0Oooo0OooO0o.OooOo(i3 - 1);
                                    } else {
                                        c2861o0Oooo0OooO0o.OooOoOO(j + 1);
                                        c2861o0Oooo0OooO0o.OooOo(i3 - 1);
                                    }
                                }
                                if (!c2861o0Oooo0OooO0o.OooOo00()) {
                                    j2 = i3 - 1;
                                    c2861o0Oooo0OooO0o.OooOo(j2);
                                    if (c3 != '}') {
                                        c2861o0Oooo0OooO0o = c2861o0Oooo0OooO0o.OooO0o();
                                        c2861o0Oooo0OooO0o.OooOo(j2);
                                        if (c2861o0Oooo0OooO0o instanceof C2862o0Oooo0o) {
                                            c2861o0Oooo0OooO0o = c2861o0Oooo0OooO0o.OooO0o();
                                            c2861o0Oooo0OooO0o.OooOo(j2);
                                        }
                                    } else {
                                        c2861o0Oooo0OooO0o = c2861o0Oooo0OooO0o.OooO0o();
                                        c2861o0Oooo0OooO0o.OooOo(j2);
                                        if (c2861o0Oooo0OooO0o instanceof C2862o0Oooo0o) {
                                            c2861o0Oooo0OooO0o = c2861o0Oooo0OooO0o.OooO0o();
                                            c2861o0Oooo0OooO0o.OooOo(j2);
                                        }
                                    }
                                }
                            }
                        } else if (c3 == ']') {
                            c2861o0Oooo0OooO0o = OooO0O0(i3, c3, c2861o0Oooo0OooO0o, charArray);
                        }
                        c2861o0Oooo0OooO0o.OooOo(i3 - 1);
                    } else if (c3 == '}') {
                        c2861o0Oooo0OooO0o.OooOo(i3 - 1);
                    } else {
                        c2861o0Oooo0OooO0o = OooO0O0(i3, c3, c2861o0Oooo0OooO0o, charArray);
                    }
                    if (!c2861o0Oooo0OooO0o.OooOo00()) {
                    }
                } else {
                    continue;
                }
            } else {
                if (c2861o0Oooo0OooO0o == null) {
                    break;
                }
                if (!c2861o0Oooo0OooO0o.OooOo00()) {
                    c2861o0Oooo0OooO0o = OooO0O0(i3, c3, c2861o0Oooo0OooO0o, charArray);
                } else if (c2861o0Oooo0OooO0o instanceof C2863o0OoooO) {
                    if (c2861o0Oooo0OooO0o instanceof C2856o0Ooo0oo) {
                        z = c2861o0Oooo0OooO0o instanceof C2868o0Ooooo0;
                        if (z) {
                            j3 = c2861o0Oooo0OooO0o.OooOo00;
                            if (charArray[(int) j3] == c3) {
                                c2861o0Oooo0OooO0o.OooOoOO(j3 + 1);
                            }
                        } else {
                            if (c2861o0Oooo0OooO0o instanceof C2867o0Ooooo) {
                                c2867o0Ooooo = (C2867o0Ooooo) c2861o0Oooo0OooO0o;
                                if (!c2867o0Ooooo.Oooo00o(c3, i3)) {
                                    throw new C2866o0OoooOo("parsing incorrect token " + c2867o0Ooooo.OooO0o0() + " at line " + this.OooO0OO, c2867o0Ooooo);
                                }
                            }
                            if ((c2861o0Oooo0OooO0o instanceof C2862o0Oooo0o) || z) {
                                j = c2861o0Oooo0OooO0o.OooOo00;
                                c = charArray[(int) j];
                                if ((c != '\'' || c == '\"') && c == c3) {
                                    c2861o0Oooo0OooO0o.OooOoOO(j + 1);
                                    c2861o0Oooo0OooO0o.OooOo(i3 - 1);
                                }
                            }
                            if (!c2861o0Oooo0OooO0o.OooOo00() && (c3 == '}' || c3 == ']' || c3 == ',' || c3 == ' ' || c3 == '\t' || c3 == '\r' || c3 == '\n' || c3 == ':')) {
                                j2 = i3 - 1;
                                c2861o0Oooo0OooO0o.OooOo(j2);
                                if (c3 != '}' || c3 == ']') {
                                    c2861o0Oooo0OooO0o = c2861o0Oooo0OooO0o.OooO0o();
                                    c2861o0Oooo0OooO0o.OooOo(j2);
                                    if (c2861o0Oooo0OooO0o instanceof C2862o0Oooo0o) {
                                        c2861o0Oooo0OooO0o = c2861o0Oooo0OooO0o.OooO0o();
                                        c2861o0Oooo0OooO0o.OooOo(j2);
                                    }
                                }
                            }
                        }
                    } else if (c3 == ']') {
                        c2861o0Oooo0OooO0o = OooO0O0(i3, c3, c2861o0Oooo0OooO0o, charArray);
                    }
                    c2861o0Oooo0OooO0o.OooOo(i3 - 1);
                } else if (c3 == '}') {
                    c2861o0Oooo0OooO0o.OooOo(i3 - 1);
                } else {
                    c2861o0Oooo0OooO0o = OooO0O0(i3, c3, c2861o0Oooo0OooO0o, charArray);
                }
                if (!c2861o0Oooo0OooO0o.OooOo00() && (!(c2861o0Oooo0OooO0o instanceof C2862o0Oooo0o) || ((C2862o0Oooo0o) c2861o0Oooo0OooO0o).OooOoO.size() > 0)) {
                    c2861o0Oooo0OooO0o = c2861o0Oooo0OooO0o.OooO0o();
                }
            }
            i3++;
            i = 1;
            z2 = false;
        }
        while (c2861o0Oooo0OooO0o != null && !c2861o0Oooo0OooO0o.OooOo00()) {
            if (c2861o0Oooo0OooO0o instanceof C2868o0Ooooo0) {
                c2861o0Oooo0OooO0o.OooOoOO(((int) c2861o0Oooo0OooO0o.OooOo00) + 1);
            }
            c2861o0Oooo0OooO0o.OooOo(length - 1);
            c2861o0Oooo0OooO0o = c2861o0Oooo0OooO0o.OooO0o();
        }
        if (OooO0Oo) {
            System.out.println("Root: " + c2863o0OoooOOoooooO.OooOoo());
        }
        return c2863o0OoooOOoooooO;
    }
}
