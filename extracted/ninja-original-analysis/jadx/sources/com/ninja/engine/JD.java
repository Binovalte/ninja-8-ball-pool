package com.ninja.engine;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public class JD {
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final long OooO(long j, @InterfaceC1993ka InterfaceC3096o0ooo00O<C5399wD> interfaceC3096o0ooo00O) {
        Comparable comparableOooO0oO;
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "range");
        if (interfaceC3096o0ooo00O instanceof InterfaceC3095o0ooo000) {
            return ((C5399wD) C0555Ek.Oooo0o(C5399wD.OooO0Oo(j), (InterfaceC3095o0ooo000) interfaceC3096o0ooo00O)).ooOO();
        }
        if (interfaceC3096o0ooo00O.isEmpty()) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + interfaceC3096o0ooo00O + '.');
        }
        if (Long.compare(j ^ Long.MIN_VALUE, ((C5399wD) interfaceC3096o0ooo00O.OooO0O0()).ooOO() ^ Long.MIN_VALUE) < 0) {
            comparableOooO0oO = interfaceC3096o0ooo00O.OooO0O0();
        } else {
            if (Long.compare(j ^ Long.MIN_VALUE, ((C5399wD) interfaceC3096o0ooo00O.OooO0oO()).ooOO() ^ Long.MIN_VALUE) <= 0) {
                return j;
            }
            comparableOooO0oO = interfaceC3096o0ooo00O.OooO0oO();
        }
        return ((C5399wD) comparableOooO0oO).ooOO();
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final short OooO00o(short s, short s2) {
        return C4897ooooo0.OooOo00(s & MD.OooOo0O, 65535 & s2) < 0 ? s2 : s;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final int OooO0O0(int i, int i2) {
        return Integer.compare(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE) < 0 ? i2 : i;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final byte OooO0OO(byte b, byte b2) {
        return C4897ooooo0.OooOo00(b & 255, b2 & 255) < 0 ? b2 : b;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final long OooO0Oo(long j, long j2) {
        return Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) < 0 ? j2 : j;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final int OooO0o(int i, int i2) {
        return Integer.compare(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE) > 0 ? i2 : i;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final short OooO0o0(short s, short s2) {
        return C4897ooooo0.OooOo00(s & MD.OooOo0O, 65535 & s2) > 0 ? s2 : s;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final byte OooO0oO(byte b, byte b2) {
        return C4897ooooo0.OooOo00(b & 255, b2 & 255) > 0 ? b2 : b;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final long OooO0oo(long j, long j2) {
        return Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) > 0 ? j2 : j;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final short OooOO0(short s, short s2, short s3) {
        int i = s2 & MD.OooOo0O;
        int i2 = s3 & MD.OooOo0O;
        if (C4897ooooo0.OooOo00(i, i2) <= 0) {
            int i3 = 65535 & s;
            if (C4897ooooo0.OooOo00(i3, i) < 0) {
                return s2;
            }
            return C4897ooooo0.OooOo00(i3, i2) > 0 ? s3 : s;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) MD.OooooOO(s3)) + " is less than minimum " + ((Object) MD.OooooOO(s2)) + '.');
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final int OooOO0O(int i, int i2, int i3) {
        if (Integer.compare(i2 ^ Integer.MIN_VALUE, i3 ^ Integer.MIN_VALUE) <= 0) {
            if (Integer.compare(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE) < 0) {
                return i2;
            }
            return Integer.compare(i ^ Integer.MIN_VALUE, i3 ^ Integer.MIN_VALUE) > 0 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) C4948pD.Oooooo0(i3)) + " is less than minimum " + ((Object) C4948pD.Oooooo0(i2)) + '.');
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final byte OooOO0o(byte b, byte b2, byte b3) {
        int i = b2 & 255;
        int i2 = b3 & 255;
        if (C4897ooooo0.OooOo00(i, i2) <= 0) {
            int i3 = b & 255;
            if (C4897ooooo0.OooOo00(i3, i) < 0) {
                return b2;
            }
            return C4897ooooo0.OooOo00(i3, i2) > 0 ? b3 : b;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) C1605fD.OooooOO(b3)) + " is less than minimum " + ((Object) C1605fD.OooooOO(b2)) + '.');
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final int OooOOO(int i, @InterfaceC1993ka InterfaceC3096o0ooo00O<C4948pD> interfaceC3096o0ooo00O) {
        Comparable comparableOooO0oO;
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "range");
        if (interfaceC3096o0ooo00O instanceof InterfaceC3095o0ooo000) {
            return ((C4948pD) C0555Ek.Oooo0o(C4948pD.OooO0Oo(i), (InterfaceC3095o0ooo000) interfaceC3096o0ooo00O)).ooOO();
        }
        if (interfaceC3096o0ooo00O.isEmpty()) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + interfaceC3096o0ooo00O + '.');
        }
        if (Integer.compare(i ^ Integer.MIN_VALUE, ((C4948pD) interfaceC3096o0ooo00O.OooO0O0()).ooOO() ^ Integer.MIN_VALUE) < 0) {
            comparableOooO0oO = interfaceC3096o0ooo00O.OooO0O0();
        } else {
            if (Integer.compare(i ^ Integer.MIN_VALUE, ((C4948pD) interfaceC3096o0ooo00O.OooO0oO()).ooOO() ^ Integer.MIN_VALUE) <= 0) {
                return i;
            }
            comparableOooO0oO = interfaceC3096o0ooo00O.OooO0oO();
        }
        return ((C4948pD) comparableOooO0oO).ooOO();
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final long OooOOO0(long j, long j2, long j3) {
        if (Long.compare(j2 ^ Long.MIN_VALUE, j3 ^ Long.MIN_VALUE) <= 0) {
            if (Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) < 0) {
                return j2;
            }
            return Long.compare(j ^ Long.MIN_VALUE, j3 ^ Long.MIN_VALUE) > 0 ? j3 : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) C5399wD.Oooooo0(j3)) + " is less than minimum " + ((Object) C5399wD.Oooooo0(j2)) + '.');
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final boolean OooOOOO(@InterfaceC1993ka C5339vD c5339vD, byte b) {
        C4897ooooo0.OooOOOo(c5339vD, "$this$contains");
        return c5339vD.OooOO0o(C4948pD.OooOO0o(b & 255));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final boolean OooOOOo(CD cd, C5399wD c5399wD) {
        C4897ooooo0.OooOOOo(cd, "$this$contains");
        return c5399wD != null && cd.OooOO0o(c5399wD.ooOO());
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final boolean OooOOo(@InterfaceC1993ka CD cd, byte b) {
        C4897ooooo0.OooOOOo(cd, "$this$contains");
        return cd.OooOO0o(C5399wD.OooOO0o(((long) b) & 255));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final boolean OooOOo0(@InterfaceC1993ka CD cd, int i) {
        C4897ooooo0.OooOOOo(cd, "$this$contains");
        return cd.OooOO0o(C5399wD.OooOO0o(((long) i) & 4294967295L));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final boolean OooOOoo(@InterfaceC1993ka C5339vD c5339vD, short s) {
        C4897ooooo0.OooOOOo(c5339vD, "$this$contains");
        return c5339vD.OooOO0o(C4948pD.OooOO0o(s & MD.OooOo0O));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final C5215tD OooOo(int i, int i2) {
        return C5215tD.OooOo0O.OooO00o(i, i2, -1);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final boolean OooOo0(@InterfaceC1993ka C5339vD c5339vD, long j) {
        C4897ooooo0.OooOOOo(c5339vD, "$this$contains");
        return C5399wD.OooOO0o(j >>> 32) == 0 && c5339vD.OooOO0o(C4948pD.OooOO0o((int) j));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final boolean OooOo00(C5339vD c5339vD, C4948pD c4948pD) {
        C4897ooooo0.OooOOOo(c5339vD, "$this$contains");
        return c4948pD != null && c5339vD.OooOO0o(c4948pD.ooOO());
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final boolean OooOo0O(@InterfaceC1993ka CD cd, short s) {
        C4897ooooo0.OooOOOo(cd, "$this$contains");
        return cd.OooOO0o(C5399wD.OooOO0o(((long) s) & 65535));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final C5215tD OooOo0o(short s, short s2) {
        return C5215tD.OooOo0O.OooO00o(C4948pD.OooOO0o(s & MD.OooOo0O), C4948pD.OooOO0o(s2 & MD.OooOo0O), -1);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final AD OooOoO(long j, long j2) {
        return AD.OooOo0O.OooO00o(j, j2, -1L);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final C5215tD OooOoO0(byte b, byte b2) {
        return C5215tD.OooOo0O.OooO00o(C4948pD.OooOO0o(b & 255), C4948pD.OooOO0o(b2 & 255), -1);
    }

    @InterfaceC5048qt(version = "1.7")
    public static final int OooOoOO(@InterfaceC1993ka C5215tD c5215tD) {
        C4897ooooo0.OooOOOo(c5215tD, "<this>");
        if (!c5215tD.isEmpty()) {
            return c5215tD.OooO0oo();
        }
        throw new NoSuchElementException("Progression " + c5215tD + " is empty.");
    }

    @InterfaceC5048qt(version = "1.7")
    @InterfaceC0687Ja
    public static final C4948pD OooOoo(@InterfaceC1993ka C5215tD c5215tD) {
        C4897ooooo0.OooOOOo(c5215tD, "<this>");
        if (c5215tD.isEmpty()) {
            return null;
        }
        return C4948pD.OooO0Oo(c5215tD.OooO0oo());
    }

    @InterfaceC5048qt(version = "1.7")
    public static final long OooOoo0(@InterfaceC1993ka AD ad) {
        C4897ooooo0.OooOOOo(ad, "<this>");
        if (!ad.isEmpty()) {
            return ad.OooO0oo();
        }
        throw new NoSuchElementException("Progression " + ad + " is empty.");
    }

    @InterfaceC5048qt(version = "1.7")
    @InterfaceC0687Ja
    public static final C5399wD OooOooO(@InterfaceC1993ka AD ad) {
        C4897ooooo0.OooOOOo(ad, "<this>");
        if (ad.isEmpty()) {
            return null;
        }
        return C5399wD.OooO0Oo(ad.OooO0oo());
    }

    @InterfaceC5048qt(version = "1.7")
    public static final int OooOooo(@InterfaceC1993ka C5215tD c5215tD) {
        C4897ooooo0.OooOOOo(c5215tD, "<this>");
        if (!c5215tD.isEmpty()) {
            return c5215tD.OooO();
        }
        throw new NoSuchElementException("Progression " + c5215tD + " is empty.");
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class, InterfaceC4004oOooooOO.class})
    public static final C5399wD Oooo(@InterfaceC1993ka CD cd, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(cd, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (cd.isEmpty()) {
            return null;
        }
        return C5399wD.OooO0Oo(HD.OooOO0o(abstractC5369vk, cd));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final int Oooo0(C5339vD c5339vD) {
        C4897ooooo0.OooOOOo(c5339vD, "<this>");
        return Oooo0O0(c5339vD, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.7")
    public static final long Oooo000(@InterfaceC1993ka AD ad) {
        C4897ooooo0.OooOOOo(ad, "<this>");
        if (!ad.isEmpty()) {
            return ad.OooO();
        }
        throw new NoSuchElementException("Progression " + ad + " is empty.");
    }

    @InterfaceC5048qt(version = "1.7")
    @InterfaceC0687Ja
    public static final C4948pD Oooo00O(@InterfaceC1993ka C5215tD c5215tD) {
        C4897ooooo0.OooOOOo(c5215tD, "<this>");
        if (c5215tD.isEmpty()) {
            return null;
        }
        return C4948pD.OooO0Oo(c5215tD.OooO());
    }

    @InterfaceC5048qt(version = "1.7")
    @InterfaceC0687Ja
    public static final C5399wD Oooo00o(@InterfaceC1993ka AD ad) {
        C4897ooooo0.OooOOOo(ad, "<this>");
        if (ad.isEmpty()) {
            return null;
        }
        return C5399wD.OooO0Oo(ad.OooO());
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final int Oooo0O0(@InterfaceC1993ka C5339vD c5339vD, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(c5339vD, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        try {
            return HD.OooO0oo(abstractC5369vk, c5339vD);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final long Oooo0OO(CD cd) {
        C4897ooooo0.OooOOOo(cd, "<this>");
        return Oooo0o0(cd, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class, InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final C4948pD Oooo0o(C5339vD c5339vD) {
        C4897ooooo0.OooOOOo(c5339vD, "<this>");
        return Oooo0oO(c5339vD, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final long Oooo0o0(@InterfaceC1993ka CD cd, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(cd, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        try {
            return HD.OooOO0o(abstractC5369vk, cd);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class, InterfaceC4004oOooooOO.class})
    public static final C4948pD Oooo0oO(@InterfaceC1993ka C5339vD c5339vD, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(c5339vD, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (c5339vD.isEmpty()) {
            return null;
        }
        return C4948pD.OooO0Oo(HD.OooO0oo(abstractC5369vk, c5339vD));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class, InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final C5399wD Oooo0oo(CD cd) {
        C4897ooooo0.OooOOOo(cd, "<this>");
        return Oooo(cd, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final AD OoooO(@InterfaceC1993ka AD ad, long j) {
        C4897ooooo0.OooOOOo(ad, "<this>");
        C0522Dk.OooO00o(j > 0, Long.valueOf(j));
        AD.OooO00o oooO00o = AD.OooOo0O;
        long jOooO0oo = ad.OooO0oo();
        long jOooO = ad.OooO();
        if (ad.OooOO0() <= 0) {
            j = -j;
        }
        return oooO00o.OooO00o(jOooO0oo, jOooO, j);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final AD OoooO0(@InterfaceC1993ka AD ad) {
        C4897ooooo0.OooOOOo(ad, "<this>");
        return AD.OooOo0O.OooO00o(ad.OooO(), ad.OooO0oo(), -ad.OooOO0());
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final C5215tD OoooO00(@InterfaceC1993ka C5215tD c5215tD) {
        C4897ooooo0.OooOOOo(c5215tD, "<this>");
        return C5215tD.OooOo0O.OooO00o(c5215tD.OooO(), c5215tD.OooO0oo(), -c5215tD.OooOO0());
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final C5215tD OoooO0O(@InterfaceC1993ka C5215tD c5215tD, int i) {
        C4897ooooo0.OooOOOo(c5215tD, "<this>");
        C0522Dk.OooO00o(i > 0, Integer.valueOf(i));
        C5215tD.OooO00o oooO00o = C5215tD.OooOo0O;
        int iOooO0oo = c5215tD.OooO0oo();
        int iOooO = c5215tD.OooO();
        if (c5215tD.OooOO0() <= 0) {
            i = -i;
        }
        return oooO00o.OooO00o(iOooO0oo, iOooO, i);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final C5339vD OoooOO0(short s, short s2) {
        int i = s2 & MD.OooOo0O;
        return C4897ooooo0.OooOo00(i, 0) <= 0 ? C5339vD.OooOo0o.OooO00o() : new C5339vD(C4948pD.OooOO0o(s & MD.OooOo0O), C4948pD.OooOO0o(C4948pD.OooOO0o(i) - 1), null);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final C5339vD OoooOOO(byte b, byte b2) {
        int i = b2 & 255;
        return C4897ooooo0.OooOo00(i, 0) <= 0 ? C5339vD.OooOo0o.OooO00o() : new C5339vD(C4948pD.OooOO0o(b & 255), C4948pD.OooOO0o(C4948pD.OooOO0o(i) - 1), null);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static CD OoooOOo(long j, long j2) {
        return Long.compare(j2 ^ Long.MIN_VALUE, 0 ^ Long.MIN_VALUE) <= 0 ? CD.OooOo0o.OooO00o() : new CD(j, C5399wD.OooOO0o(j2 - C5399wD.OooOO0o(((long) 1) & 4294967295L)), null);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static C5339vD o000oOoO(int i, int i2) {
        return Integer.compare(i2 ^ Integer.MIN_VALUE, 0 ^ Integer.MIN_VALUE) <= 0 ? C5339vD.OooOo0o.OooO00o() : new C5339vD(i, C4948pD.OooOO0o(i2 - 1), null);
    }
}
