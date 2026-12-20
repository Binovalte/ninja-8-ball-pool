package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4821oooOooO0(name = "UStringsKt")
public final class QD {
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final int OooO(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4948pD c4948pDOooOO0O = OooOO0O(str);
        if (c4948pDOooOO0O != null) {
            return c4948pDOooOO0O.ooOO();
        }
        C4930ow.o0000O0O(str);
        throw new O000000O();
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final String OooO00o(long j, int i) {
        return C5340vE.OooOO0o(j, C3018o0oOoo0O.OooO00o(i));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final String OooO0O0(byte b, int i) {
        String string = Integer.toString(b & 255, C3018o0oOoo0O.OooO00o(i));
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final String OooO0OO(int i, int i2) {
        String string = Long.toString(((long) i) & 4294967295L, C3018o0oOoo0O.OooO00o(i2));
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final String OooO0Oo(short s, int i) {
        String string = Integer.toString(s & MD.OooOo0O, C3018o0oOoo0O.OooO00o(i));
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final byte OooO0o(@InterfaceC1993ka String str, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C1605fD c1605fDOooO0oo = OooO0oo(str, i);
        if (c1605fDOooO0oo != null) {
            return c1605fDOooO0oo.Ooooooo();
        }
        C4930ow.o0000O0O(str);
        throw new O000000O();
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final byte OooO0o0(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C1605fD c1605fDOooO0oO = OooO0oO(str);
        if (c1605fDOooO0oO != null) {
            return c1605fDOooO0oO.Ooooooo();
        }
        C4930ow.o0000O0O(str);
        throw new O000000O();
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final C1605fD OooO0oO(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return OooO0oo(str, 10);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final C1605fD OooO0oo(@InterfaceC1993ka String str, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4948pD c4948pDOooOO0o = OooOO0o(str, i);
        if (c4948pDOooOO0o == null) {
            return null;
        }
        int iOoOO = c4948pDOooOO0o.ooOO();
        if (Integer.compare(iOoOO ^ Integer.MIN_VALUE, C4948pD.OooOO0o(255) ^ Integer.MIN_VALUE) > 0) {
            return null;
        }
        return C1605fD.OooO0Oo(C1605fD.OooOO0o((byte) iOoOO));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final int OooOO0(@InterfaceC1993ka String str, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4948pD c4948pDOooOO0o = OooOO0o(str, i);
        if (c4948pDOooOO0o != null) {
            return c4948pDOooOO0o.ooOO();
        }
        C4930ow.o0000O0O(str);
        throw new O000000O();
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final C4948pD OooOO0O(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return OooOO0o(str, 10);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final C4948pD OooOO0o(@InterfaceC1993ka String str, int i) {
        int i2;
        C4897ooooo0.OooOOOo(str, "<this>");
        C3018o0oOoo0O.OooO00o(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char cCharAt = str.charAt(0);
        if (C4897ooooo0.OooOo00(cCharAt, 48) < 0) {
            i2 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i2 = 0;
        }
        int iOooOO0o = C4948pD.OooOO0o(i);
        int iOooO00o = 119304647;
        while (i2 < length) {
            int iOooO0O0 = C3018o0oOoo0O.OooO0O0(str.charAt(i2), i);
            if (iOooO0O0 < 0) {
                return null;
            }
            if (Integer.compare(i3 ^ Integer.MIN_VALUE, iOooO00o ^ Integer.MIN_VALUE) > 0) {
                if (iOooO00o == 119304647) {
                    iOooO00o = C1265aD.OooO00o(-1, iOooOO0o);
                    if (Integer.compare(i3 ^ Integer.MIN_VALUE, iOooO00o ^ Integer.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            int iOooOO0o2 = C4948pD.OooOO0o(i3 * iOooOO0o);
            int iOooOO0o3 = C4948pD.OooOO0o(C4948pD.OooOO0o(iOooO0O0) + iOooOO0o2);
            if (Integer.compare(iOooOO0o3 ^ Integer.MIN_VALUE, iOooOO0o2 ^ Integer.MIN_VALUE) < 0) {
                return null;
            }
            i2++;
            i3 = iOooOO0o3;
        }
        return C4948pD.OooO0Oo(i3);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final long OooOOO(@InterfaceC1993ka String str, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C5399wD c5399wDOooOOOo = OooOOOo(str, i);
        if (c5399wDOooOOOo != null) {
            return c5399wDOooOOOo.ooOO();
        }
        C4930ow.o0000O0O(str);
        throw new O000000O();
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final long OooOOO0(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C5399wD c5399wDOooOOOO = OooOOOO(str);
        if (c5399wDOooOOOO != null) {
            return c5399wDOooOOOO.ooOO();
        }
        C4930ow.o0000O0O(str);
        throw new O000000O();
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final C5399wD OooOOOO(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return OooOOOo(str, 10);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final C5399wD OooOOOo(@InterfaceC1993ka String str, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C3018o0oOoo0O.OooO00o(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        if (C4897ooooo0.OooOo00(cCharAt, 48) < 0) {
            i2 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long jOooOO0o = C5399wD.OooOO0o(i);
        long j = 0;
        long jOooO00o = 512409557603043100L;
        while (i2 < length) {
            int iOooO0O0 = C3018o0oOoo0O.OooO0O0(str.charAt(i2), i);
            if (iOooO0O0 < 0) {
                return null;
            }
            if (Long.compare(j ^ Long.MIN_VALUE, jOooO00o ^ Long.MIN_VALUE) > 0) {
                if (jOooO00o == 512409557603043100L) {
                    jOooO00o = C1463dD.OooO00o(-1L, jOooOO0o);
                    if (Long.compare(j ^ Long.MIN_VALUE, jOooO00o ^ Long.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            long jOooOO0o2 = C5399wD.OooOO0o(j * jOooOO0o);
            long jOooOO0o3 = C5399wD.OooOO0o(C5399wD.OooOO0o(((long) C4948pD.OooOO0o(iOooO0O0)) & 4294967295L) + jOooOO0o2);
            if (Long.compare(jOooOO0o3 ^ Long.MIN_VALUE, jOooOO0o2 ^ Long.MIN_VALUE) < 0) {
                return null;
            }
            i2++;
            j = jOooOO0o3;
        }
        return C5399wD.OooO0Oo(j);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final short OooOOo(@InterfaceC1993ka String str, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        MD mdOooOo00 = OooOo00(str, i);
        if (mdOooOo00 != null) {
            return mdOooOo00.Ooooooo();
        }
        C4930ow.o0000O0O(str);
        throw new O000000O();
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final short OooOOo0(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        MD mdOooOOoo = OooOOoo(str);
        if (mdOooOOoo != null) {
            return mdOooOOoo.Ooooooo();
        }
        C4930ow.o0000O0O(str);
        throw new O000000O();
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final MD OooOOoo(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return OooOo00(str, 10);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final MD OooOo00(@InterfaceC1993ka String str, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4948pD c4948pDOooOO0o = OooOO0o(str, i);
        if (c4948pDOooOO0o == null) {
            return null;
        }
        int iOoOO = c4948pDOooOO0o.ooOO();
        if (Integer.compare(iOoOO ^ Integer.MIN_VALUE, C4948pD.OooOO0o(65535) ^ Integer.MIN_VALUE) > 0) {
            return null;
        }
        return MD.OooO0Oo(MD.OooOO0o((short) iOoOO));
    }
}
