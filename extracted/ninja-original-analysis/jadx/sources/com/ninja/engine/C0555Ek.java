package com.ninja.engine;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.Ek, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\n_Ranges.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Ranges.kt\nkotlin/ranges/RangesKt___RangesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1537:1\n1#2:1538\n*E\n"})
public class C0555Ek extends C0522Dk {
    @InterfaceC4821oooOooO0(name = "byteRangeContains")
    @InterfaceC3490oOO0O(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @InterfaceC3495oOO0O0o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    public static final /* synthetic */ boolean OooOO0(InterfaceC3096o0ooo00O interfaceC3096o0ooo00O, double d) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        Byte bO000O = o000O(d);
        if (bO000O != null) {
            return interfaceC3096o0ooo00O.OooO00o(bO000O);
        }
        return false;
    }

    @InterfaceC4821oooOooO0(name = "byteRangeContains")
    @InterfaceC3490oOO0O(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @InterfaceC3495oOO0O0o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    public static final /* synthetic */ boolean OooOO0O(InterfaceC3096o0ooo00O interfaceC3096o0ooo00O, float f) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        Byte bO000OO00 = o000OO00(f);
        if (bO000OO00 != null) {
            return interfaceC3096o0ooo00O.OooO00o(bO000OO00);
        }
        return false;
    }

    @InterfaceC4821oooOooO0(name = "byteRangeContains")
    public static final boolean OooOO0o(@InterfaceC1993ka InterfaceC3096o0ooo00O<Byte> interfaceC3096o0ooo00O, int i) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        Byte bO0OoO0o = o0OoO0o(i);
        if (bO0OoO0o != null) {
            return interfaceC3096o0ooo00O.OooO00o(bO0OoO0o);
        }
        return false;
    }

    @InterfaceC4821oooOooO0(name = "byteRangeContains")
    public static final boolean OooOOO(@InterfaceC1993ka InterfaceC3096o0ooo00O<Byte> interfaceC3096o0ooo00O, short s) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        Byte bO000OOO = o000OOO(s);
        if (bO000OOO != null) {
            return interfaceC3096o0ooo00O.OooO00o(bO000OOO);
        }
        return false;
    }

    @InterfaceC4821oooOooO0(name = "byteRangeContains")
    public static final boolean OooOOO0(@InterfaceC1993ka InterfaceC3096o0ooo00O<Byte> interfaceC3096o0ooo00O, long j) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        Byte bO000OO0o = o000OO0o(j);
        if (bO000OO0o != null) {
            return interfaceC3096o0ooo00O.OooO00o(bO000OO0o);
        }
        return false;
    }

    @InterfaceC4821oooOooO0(name = "byteRangeContains")
    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final boolean OooOOOO(@InterfaceC1993ka InterfaceC2197nc<Byte> interfaceC2197nc, int i) {
        C4897ooooo0.OooOOOo(interfaceC2197nc, "<this>");
        Byte bO0OoO0o = o0OoO0o(i);
        if (bO0OoO0o != null) {
            return interfaceC2197nc.OooO00o(bO0OoO0o);
        }
        return false;
    }

    @InterfaceC4821oooOooO0(name = "byteRangeContains")
    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final boolean OooOOOo(@InterfaceC1993ka InterfaceC2197nc<Byte> interfaceC2197nc, long j) {
        C4897ooooo0.OooOOOo(interfaceC2197nc, "<this>");
        Byte bO000OO0o = o000OO0o(j);
        if (bO000OO0o != null) {
            return interfaceC2197nc.OooO00o(bO000OO0o);
        }
        return false;
    }

    public static final byte OooOOo(byte b, byte b2) {
        return b < b2 ? b2 : b;
    }

    @InterfaceC4821oooOooO0(name = "byteRangeContains")
    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final boolean OooOOo0(@InterfaceC1993ka InterfaceC2197nc<Byte> interfaceC2197nc, short s) {
        C4897ooooo0.OooOOOo(interfaceC2197nc, "<this>");
        Byte bO000OOO = o000OOO(s);
        if (bO000OOO != null) {
            return interfaceC2197nc.OooO00o(bO000OOO);
        }
        return false;
    }

    public static final double OooOOoo(double d, double d2) {
        return d < d2 ? d2 : d;
    }

    public static final short OooOo(short s, short s2) {
        return s < s2 ? s2 : s;
    }

    public static int OooOo0(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    public static final float OooOo00(float f, float f2) {
        return f < f2 ? f2 : f;
    }

    public static long OooOo0O(long j, long j2) {
        return j < j2 ? j2 : j;
    }

    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> T OooOo0o(@InterfaceC1993ka T t, @InterfaceC1993ka T t2) {
        C4897ooooo0.OooOOOo(t, "<this>");
        C4897ooooo0.OooOOOo(t2, "minimumValue");
        return t.compareTo(t2) < 0 ? t2 : t;
    }

    public static final double OooOoO(double d, double d2) {
        return d > d2 ? d2 : d;
    }

    public static final byte OooOoO0(byte b, byte b2) {
        return b > b2 ? b2 : b;
    }

    public static final float OooOoOO(float f, float f2) {
        return f > f2 ? f2 : f;
    }

    public static long OooOoo(long j, long j2) {
        return j > j2 ? j2 : j;
    }

    public static int OooOoo0(int i, int i2) {
        return i > i2 ? i2 : i;
    }

    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> T OooOooO(@InterfaceC1993ka T t, @InterfaceC1993ka T t2) {
        C4897ooooo0.OooOOOo(t, "<this>");
        C4897ooooo0.OooOOOo(t2, "maximumValue");
        return t.compareTo(t2) > 0 ? t2 : t;
    }

    public static final short OooOooo(short s, short s2) {
        return s > s2 ? s2 : s;
    }

    public static final short Oooo(short s, short s2, short s3) {
        if (s2 <= s3) {
            if (s < s2) {
                return s2;
            }
            return s > s3 ? s3 : s;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((int) s3) + " is less than minimum " + ((int) s2) + '.');
    }

    public static int Oooo0(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i < i2) {
                return i2;
            }
            return i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static final byte Oooo000(byte b, byte b2, byte b3) {
        if (b2 <= b3) {
            if (b < b2) {
                return b2;
            }
            return b > b3 ? b3 : b;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((int) b3) + " is less than minimum " + ((int) b2) + '.');
    }

    public static final double Oooo00O(double d, double d2, double d3) {
        if (d2 <= d3) {
            if (d < d2) {
                return d2;
            }
            return d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + '.');
    }

    public static final float Oooo00o(float f, float f2, float f3) {
        if (f2 <= f3) {
            if (f < f2) {
                return f2;
            }
            return f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    public static final int Oooo0O0(int i, @InterfaceC1993ka InterfaceC3096o0ooo00O<Integer> interfaceC3096o0ooo00O) {
        Object objOooO0oO;
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "range");
        if (interfaceC3096o0ooo00O instanceof InterfaceC3095o0ooo000) {
            return ((Number) Oooo0o(Integer.valueOf(i), (InterfaceC3095o0ooo000) interfaceC3096o0ooo00O)).intValue();
        }
        if (interfaceC3096o0ooo00O.isEmpty()) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + interfaceC3096o0ooo00O + '.');
        }
        if (i < ((Number) interfaceC3096o0ooo00O.OooO0O0()).intValue()) {
            objOooO0oO = interfaceC3096o0ooo00O.OooO0O0();
        } else {
            if (i <= ((Number) interfaceC3096o0ooo00O.OooO0oO()).intValue()) {
                return i;
            }
            objOooO0oO = interfaceC3096o0ooo00O.OooO0oO();
        }
        return ((Number) objOooO0oO).intValue();
    }

    public static long Oooo0OO(long j, long j2, long j3) {
        if (j2 <= j3) {
            if (j < j2) {
                return j2;
            }
            return j > j3 ? j3 : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j3 + " is less than minimum " + j2 + '.');
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> T Oooo0o(@InterfaceC1993ka T t, @InterfaceC1993ka InterfaceC3095o0ooo000<T> interfaceC3095o0ooo000) {
        C4897ooooo0.OooOOOo(t, "<this>");
        C4897ooooo0.OooOOOo(interfaceC3095o0ooo000, "range");
        if (!interfaceC3095o0ooo000.isEmpty()) {
            if (!interfaceC3095o0ooo000.OooO0OO(t, interfaceC3095o0ooo000.OooO0O0()) || interfaceC3095o0ooo000.OooO0OO(interfaceC3095o0ooo000.OooO0O0(), t)) {
                return (!interfaceC3095o0ooo000.OooO0OO(interfaceC3095o0ooo000.OooO0oO(), t) || interfaceC3095o0ooo000.OooO0OO(t, interfaceC3095o0ooo000.OooO0oO())) ? t : interfaceC3095o0ooo000.OooO0oO();
            }
            return interfaceC3095o0ooo000.OooO0O0();
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + interfaceC3095o0ooo000 + '.');
    }

    public static long Oooo0o0(long j, @InterfaceC1993ka InterfaceC3096o0ooo00O<Long> interfaceC3096o0ooo00O) {
        Object objOooO0oO;
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "range");
        if (interfaceC3096o0ooo00O instanceof InterfaceC3095o0ooo000) {
            return ((Number) Oooo0o(Long.valueOf(j), (InterfaceC3095o0ooo000) interfaceC3096o0ooo00O)).longValue();
        }
        if (interfaceC3096o0ooo00O.isEmpty()) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + interfaceC3096o0ooo00O + '.');
        }
        if (j < ((Number) interfaceC3096o0ooo00O.OooO0O0()).longValue()) {
            objOooO0oO = interfaceC3096o0ooo00O.OooO0O0();
        } else {
            if (j <= ((Number) interfaceC3096o0ooo00O.OooO0oO()).longValue()) {
                return j;
            }
            objOooO0oO = interfaceC3096o0ooo00O.OooO0oO();
        }
        return ((Number) objOooO0oO).longValue();
    }

    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> T Oooo0oO(@InterfaceC1993ka T t, @InterfaceC1993ka InterfaceC3096o0ooo00O<T> interfaceC3096o0ooo00O) {
        C4897ooooo0.OooOOOo(t, "<this>");
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "range");
        if (interfaceC3096o0ooo00O instanceof InterfaceC3095o0ooo000) {
            return (T) Oooo0o(t, (InterfaceC3095o0ooo000) interfaceC3096o0ooo00O);
        }
        if (!interfaceC3096o0ooo00O.isEmpty()) {
            if (t.compareTo(interfaceC3096o0ooo00O.OooO0O0()) < 0) {
                return (T) interfaceC3096o0ooo00O.OooO0O0();
            }
            return t.compareTo(interfaceC3096o0ooo00O.OooO0oO()) > 0 ? (T) interfaceC3096o0ooo00O.OooO0oO() : t;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + interfaceC3096o0ooo00O + '.');
    }

    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> T Oooo0oo(@InterfaceC1993ka T t, @InterfaceC0687Ja T t2, @InterfaceC0687Ja T t3) {
        C4897ooooo0.OooOOOo(t, "<this>");
        if (t2 == null || t3 == null) {
            if (t2 != null && t.compareTo(t2) < 0) {
                return t2;
            }
            if (t3 != null && t.compareTo(t3) > 0) {
                return t3;
            }
        } else {
            if (t2.compareTo(t3) > 0) {
                throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + t3 + " is less than minimum " + t2 + '.');
            }
            if (t.compareTo(t2) < 0) {
                return t2;
            }
            if (t.compareTo(t3) > 0) {
                return t3;
            }
        }
        return t;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final boolean OoooO(C4661ooOoOoo c4661ooOoOoo, Integer num) {
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "<this>");
        return num != null && c4661ooOoOoo.OooOOO0(num.intValue());
    }

    @InterfaceC4629ooOoO0
    public static final boolean OoooO0(C4661ooOoOoo c4661ooOoOoo, byte b) {
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "<this>");
        return o00000O0(c4661ooOoOoo, b);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final boolean OoooO00(C3010o0oOoOOo c3010o0oOoOOo, Character ch) {
        C4897ooooo0.OooOOOo(c3010o0oOoOOo, "<this>");
        return ch != null && c3010o0oOoOOo.OooOOO0(ch.charValue());
    }

    @InterfaceC4629ooOoO0
    public static final boolean OoooO0O(C4661ooOoOoo c4661ooOoOoo, long j) {
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "<this>");
        return o00000Oo(c4661ooOoOoo, j);
    }

    @InterfaceC4629ooOoO0
    public static final boolean OoooOO0(C4661ooOoOoo c4661ooOoOoo, short s) {
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "<this>");
        return o00000o0(c4661ooOoOoo, s);
    }

    @InterfaceC4629ooOoO0
    public static final boolean OoooOOO(OOOOO0O ooooo0o, int i) {
        C4897ooooo0.OooOOOo(ooooo0o, "<this>");
        return o0000OO(ooooo0o, i);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final boolean OoooOOo(OOOOO0O ooooo0o, Long l) {
        C4897ooooo0.OooOOOo(ooooo0o, "<this>");
        return l != null && ooooo0o.OooOOO0(l.longValue());
    }

    @InterfaceC4629ooOoO0
    public static final boolean OoooOo0(OOOOO0O ooooo0o, short s) {
        C4897ooooo0.OooOOOo(ooooo0o, "<this>");
        return o0000OOO(ooooo0o, s);
    }

    @InterfaceC4821oooOooO0(name = "doubleRangeContains")
    @InterfaceC3490oOO0O(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @InterfaceC3495oOO0O0o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    public static final /* synthetic */ boolean OoooOoO(InterfaceC3096o0ooo00O interfaceC3096o0ooo00O, byte b) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        return interfaceC3096o0ooo00O.OooO00o(Double.valueOf(b));
    }

    @InterfaceC4821oooOooO0(name = "doubleRangeContains")
    public static final boolean OoooOoo(@InterfaceC1993ka InterfaceC3096o0ooo00O<Double> interfaceC3096o0ooo00O, float f) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        return interfaceC3096o0ooo00O.OooO00o(Double.valueOf(f));
    }

    @InterfaceC4821oooOooO0(name = "doubleRangeContains")
    @InterfaceC3490oOO0O(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @InterfaceC3495oOO0O0o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    public static final /* synthetic */ boolean Ooooo00(InterfaceC3096o0ooo00O interfaceC3096o0ooo00O, int i) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        return interfaceC3096o0ooo00O.OooO00o(Double.valueOf(i));
    }

    @InterfaceC4821oooOooO0(name = "doubleRangeContains")
    @InterfaceC3490oOO0O(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @InterfaceC3495oOO0O0o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    public static final /* synthetic */ boolean Ooooo0o(InterfaceC3096o0ooo00O interfaceC3096o0ooo00O, long j) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        return interfaceC3096o0ooo00O.OooO00o(Double.valueOf(j));
    }

    @InterfaceC4821oooOooO0(name = "doubleRangeContains")
    @InterfaceC3490oOO0O(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @InterfaceC3495oOO0O0o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    public static final /* synthetic */ boolean OooooO0(InterfaceC3096o0ooo00O interfaceC3096o0ooo00O, short s) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        return interfaceC3096o0ooo00O.OooO00o(Double.valueOf(s));
    }

    @InterfaceC4821oooOooO0(name = "doubleRangeContains")
    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final boolean OooooOO(@InterfaceC1993ka InterfaceC2197nc<Double> interfaceC2197nc, float f) {
        C4897ooooo0.OooOOOo(interfaceC2197nc, "<this>");
        return interfaceC2197nc.OooO00o(Double.valueOf(f));
    }

    @InterfaceC1993ka
    public static final C3007o0oOoOO OooooOo(char c, char c2) {
        return C3007o0oOoOO.OooOo0O.OooO00o(c, c2, -1);
    }

    @InterfaceC1993ka
    public static final C4660ooOoOoOo Oooooo(byte b, int i) {
        return C4660ooOoOoOo.OooOo0O.OooO00o(b, i, -1);
    }

    @InterfaceC1993ka
    public static final C4660ooOoOoOo Oooooo0(byte b, byte b2) {
        return C4660ooOoOoOo.OooOo0O.OooO00o(b, b2, -1);
    }

    @InterfaceC1993ka
    public static final C4660ooOoOoOo OoooooO(byte b, short s) {
        return C4660ooOoOoOo.OooOo0O.OooO00o(b, s, -1);
    }

    @InterfaceC1993ka
    public static final C4660ooOoOoOo Ooooooo(int i, byte b) {
        return C4660ooOoOoOo.OooOo0O.OooO00o(i, b, -1);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final Long o000(OOOOO0O ooooo0o) {
        C4897ooooo0.OooOOOo(ooooo0o, "<this>");
        return o000O000(ooooo0o, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.7")
    public static final char o0000(@InterfaceC1993ka C3007o0oOoOO c3007o0oOoOO) {
        C4897ooooo0.OooOOOo(c3007o0oOoOO, "<this>");
        if (!c3007o0oOoOO.isEmpty()) {
            return c3007o0oOoOO.OooO();
        }
        throw new NoSuchElementException("Progression " + c3007o0oOoOO + " is empty.");
    }

    @InterfaceC4821oooOooO0(name = "floatRangeContains")
    @InterfaceC3490oOO0O(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @InterfaceC3495oOO0O0o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    public static final /* synthetic */ boolean o00000(InterfaceC3096o0ooo00O interfaceC3096o0ooo00O, short s) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        return interfaceC3096o0ooo00O.OooO00o(Float.valueOf(s));
    }

    @InterfaceC4821oooOooO0(name = "floatRangeContains")
    public static final boolean o000000(@InterfaceC1993ka InterfaceC3096o0ooo00O<Float> interfaceC3096o0ooo00O, double d) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        return interfaceC3096o0ooo00O.OooO00o(Float.valueOf((float) d));
    }

    @InterfaceC4821oooOooO0(name = "floatRangeContains")
    @InterfaceC3490oOO0O(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @InterfaceC3495oOO0O0o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    public static final /* synthetic */ boolean o000000O(InterfaceC3096o0ooo00O interfaceC3096o0ooo00O, int i) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        return interfaceC3096o0ooo00O.OooO00o(Float.valueOf(i));
    }

    @InterfaceC4821oooOooO0(name = "floatRangeContains")
    @InterfaceC3490oOO0O(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @InterfaceC3495oOO0O0o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    public static final /* synthetic */ boolean o000000o(InterfaceC3096o0ooo00O interfaceC3096o0ooo00O, long j) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        return interfaceC3096o0ooo00O.OooO00o(Float.valueOf(j));
    }

    @InterfaceC4821oooOooO0(name = "intRangeContains")
    @InterfaceC3490oOO0O(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @InterfaceC3495oOO0O0o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    public static final /* synthetic */ boolean o00000O(InterfaceC3096o0ooo00O interfaceC3096o0ooo00O, double d) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        Integer numO000OOo0 = o000OOo0(d);
        if (numO000OOo0 != null) {
            return interfaceC3096o0ooo00O.OooO00o(numO000OOo0);
        }
        return false;
    }

    @InterfaceC4821oooOooO0(name = "intRangeContains")
    public static final boolean o00000O0(@InterfaceC1993ka InterfaceC3096o0ooo00O<Integer> interfaceC3096o0ooo00O, byte b) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        return interfaceC3096o0ooo00O.OooO00o(Integer.valueOf(b));
    }

    @InterfaceC4821oooOooO0(name = "intRangeContains")
    @InterfaceC3490oOO0O(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @InterfaceC3495oOO0O0o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    public static final /* synthetic */ boolean o00000OO(InterfaceC3096o0ooo00O interfaceC3096o0ooo00O, float f) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        Integer numO000OOoO = o000OOoO(f);
        if (numO000OOoO != null) {
            return interfaceC3096o0ooo00O.OooO00o(numO000OOoO);
        }
        return false;
    }

    @InterfaceC4821oooOooO0(name = "intRangeContains")
    public static boolean o00000Oo(@InterfaceC1993ka InterfaceC3096o0ooo00O<Integer> interfaceC3096o0ooo00O, long j) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        Integer numO000Oo00 = o000Oo00(j);
        if (numO000Oo00 != null) {
            return interfaceC3096o0ooo00O.OooO00o(numO000Oo00);
        }
        return false;
    }

    @InterfaceC4821oooOooO0(name = "intRangeContains")
    public static final boolean o00000o0(@InterfaceC1993ka InterfaceC3096o0ooo00O<Integer> interfaceC3096o0ooo00O, short s) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        return interfaceC3096o0ooo00O.OooO00o(Integer.valueOf(s));
    }

    @InterfaceC4821oooOooO0(name = "intRangeContains")
    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final boolean o00000oO(@InterfaceC1993ka InterfaceC2197nc<Integer> interfaceC2197nc, long j) {
        C4897ooooo0.OooOOOo(interfaceC2197nc, "<this>");
        Integer numO000Oo00 = o000Oo00(j);
        if (numO000Oo00 != null) {
            return interfaceC2197nc.OooO00o(numO000Oo00);
        }
        return false;
    }

    @InterfaceC4821oooOooO0(name = "intRangeContains")
    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final boolean o00000oo(@InterfaceC1993ka InterfaceC2197nc<Integer> interfaceC2197nc, short s) {
        C4897ooooo0.OooOOOo(interfaceC2197nc, "<this>");
        return interfaceC2197nc.OooO00o(Integer.valueOf(s));
    }

    @InterfaceC4821oooOooO0(name = "longRangeContains")
    @InterfaceC3490oOO0O(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @InterfaceC3495oOO0O0o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    public static final /* synthetic */ boolean o0000O(InterfaceC3096o0ooo00O interfaceC3096o0ooo00O, double d) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        Long lO000Oo0O = o000Oo0O(d);
        if (lO000Oo0O != null) {
            return interfaceC3096o0ooo00O.OooO00o(lO000Oo0O);
        }
        return false;
    }

    @InterfaceC5048qt(version = "1.7")
    @InterfaceC0687Ja
    public static final Integer o0000O0(@InterfaceC1993ka C4660ooOoOoOo c4660ooOoOoOo) {
        C4897ooooo0.OooOOOo(c4660ooOoOoOo, "<this>");
        if (c4660ooOoOoOo.isEmpty()) {
            return null;
        }
        return Integer.valueOf(c4660ooOoOoOo.OooO());
    }

    @InterfaceC5048qt(version = "1.7")
    public static final int o0000O00(@InterfaceC1993ka C4660ooOoOoOo c4660ooOoOoOo) {
        C4897ooooo0.OooOOOo(c4660ooOoOoOo, "<this>");
        if (!c4660ooOoOoOo.isEmpty()) {
            return c4660ooOoOoOo.OooO();
        }
        throw new NoSuchElementException("Progression " + c4660ooOoOoOo + " is empty.");
    }

    @InterfaceC5048qt(version = "1.7")
    @InterfaceC0687Ja
    public static final Long o0000O0O(@InterfaceC1993ka C4533ooOOO000 c4533ooOOO000) {
        C4897ooooo0.OooOOOo(c4533ooOOO000, "<this>");
        if (c4533ooOOO000.isEmpty()) {
            return null;
        }
        return Long.valueOf(c4533ooOOO000.OooO());
    }

    @InterfaceC4821oooOooO0(name = "longRangeContains")
    public static final boolean o0000OO(@InterfaceC1993ka InterfaceC3096o0ooo00O<Long> interfaceC3096o0ooo00O, int i) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        return interfaceC3096o0ooo00O.OooO00o(Long.valueOf(i));
    }

    @InterfaceC4821oooOooO0(name = "longRangeContains")
    @InterfaceC3490oOO0O(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @InterfaceC3495oOO0O0o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    public static final /* synthetic */ boolean o0000OO0(InterfaceC3096o0ooo00O interfaceC3096o0ooo00O, float f) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        Long lO000Oo0o = o000Oo0o(f);
        if (lO000Oo0o != null) {
            return interfaceC3096o0ooo00O.OooO00o(lO000Oo0o);
        }
        return false;
    }

    @InterfaceC4821oooOooO0(name = "longRangeContains")
    public static final boolean o0000OOO(@InterfaceC1993ka InterfaceC3096o0ooo00O<Long> interfaceC3096o0ooo00O, short s) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        return interfaceC3096o0ooo00O.OooO00o(Long.valueOf(s));
    }

    @InterfaceC4821oooOooO0(name = "longRangeContains")
    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final boolean o0000OOo(@InterfaceC1993ka InterfaceC2197nc<Long> interfaceC2197nc, byte b) {
        C4897ooooo0.OooOOOo(interfaceC2197nc, "<this>");
        return interfaceC2197nc.OooO00o(Long.valueOf(b));
    }

    @InterfaceC4821oooOooO0(name = "longRangeContains")
    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final boolean o0000Oo(@InterfaceC1993ka InterfaceC2197nc<Long> interfaceC2197nc, short s) {
        C4897ooooo0.OooOOOo(interfaceC2197nc, "<this>");
        return interfaceC2197nc.OooO00o(Long.valueOf(s));
    }

    @InterfaceC4821oooOooO0(name = "longRangeContains")
    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final boolean o0000Oo0(@InterfaceC1993ka InterfaceC2197nc<Long> interfaceC2197nc, int i) {
        C4897ooooo0.OooOOOo(interfaceC2197nc, "<this>");
        return interfaceC2197nc.OooO00o(Long.valueOf(i));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final char o0000OoO(C3010o0oOoOOo c3010o0oOoOOo) {
        C4897ooooo0.OooOOOo(c3010o0oOoOOo, "<this>");
        return o0000o0(c3010o0oOoOOo, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC4821oooOooO0(name = "intRangeContains")
    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final boolean o0000Ooo(@InterfaceC1993ka InterfaceC2197nc<Integer> interfaceC2197nc, byte b) {
        C4897ooooo0.OooOOOo(interfaceC2197nc, "<this>");
        return interfaceC2197nc.OooO00o(Integer.valueOf(b));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final long o0000o(OOOOO0O ooooo0o) {
        C4897ooooo0.OooOOOo(ooooo0o, "<this>");
        return o0000oO0(ooooo0o, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.3")
    public static final char o0000o0(@InterfaceC1993ka C3010o0oOoOOo c3010o0oOoOOo, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(c3010o0oOoOOo, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        try {
            return (char) abstractC5369vk.OooOOO(c3010o0oOoOOo.OooO0oo(), c3010o0oOoOOo.OooO() + 1);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final int o0000o0O(C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "<this>");
        return o0000o0o(c4661ooOoOoo, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.3")
    public static final int o0000o0o(@InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        try {
            return C5427wk.OooO0oo(abstractC5369vk, c4661ooOoOoo);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @InterfaceC5048qt(version = "1.7")
    @InterfaceC0687Ja
    public static final Character o0000oO(@InterfaceC1993ka C3007o0oOoOO c3007o0oOoOO) {
        C4897ooooo0.OooOOOo(c3007o0oOoOO, "<this>");
        if (c3007o0oOoOO.isEmpty()) {
            return null;
        }
        return Character.valueOf(c3007o0oOoOO.OooO());
    }

    @InterfaceC5048qt(version = "1.3")
    public static final long o0000oO0(@InterfaceC1993ka OOOOO0O ooooo0o, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(ooooo0o, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        try {
            return C5427wk.OooO(abstractC5369vk, ooooo0o);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final Character o0000oOO(C3010o0oOoOOo c3010o0oOoOOo) {
        C4897ooooo0.OooOOOo(c3010o0oOoOOo, "<this>");
        return o0000oOo(c3010o0oOoOOo, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Character o0000oOo(@InterfaceC1993ka C3010o0oOoOOo c3010o0oOoOOo, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(c3010o0oOoOOo, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (c3010o0oOoOOo.isEmpty()) {
            return null;
        }
        return Character.valueOf((char) abstractC5369vk.OooOOO(c3010o0oOoOOo.OooO0oo(), c3010o0oOoOOo.OooO() + 1));
    }

    @InterfaceC5048qt(version = "1.7")
    public static final long o0000oo(@InterfaceC1993ka C4533ooOOO000 c4533ooOOO000) {
        C4897ooooo0.OooOOOo(c4533ooOOO000, "<this>");
        if (!c4533ooOOO000.isEmpty()) {
            return c4533ooOOO000.OooO();
        }
        throw new NoSuchElementException("Progression " + c4533ooOOO000 + " is empty.");
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final Integer o0000oo0(C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "<this>");
        return o0000ooO(c4661ooOoOoo, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Integer o0000ooO(@InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (c4661ooOoOoo.isEmpty()) {
            return null;
        }
        return Integer.valueOf(C5427wk.OooO0oo(abstractC5369vk, c4661ooOoOoo));
    }

    @InterfaceC0687Ja
    public static final Byte o000O(double d) {
        if (-128.0d > d || d > 127.0d) {
            return null;
        }
        return Byte.valueOf((byte) d);
    }

    @InterfaceC4821oooOooO0(name = "shortRangeContains")
    public static final boolean o000O0(@InterfaceC1993ka InterfaceC3096o0ooo00O<Short> interfaceC3096o0ooo00O, long j) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        Short shO000Ooo0 = o000Ooo0(j);
        if (shO000Ooo0 != null) {
            return interfaceC3096o0ooo00O.OooO00o(shO000Ooo0);
        }
        return false;
    }

    @InterfaceC4821oooOooO0(name = "shortRangeContains")
    @InterfaceC3490oOO0O(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @InterfaceC3495oOO0O0o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    public static final /* synthetic */ boolean o000O00(InterfaceC3096o0ooo00O interfaceC3096o0ooo00O, float f) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        Short shO000OoOO = o000OoOO(f);
        if (shO000OoOO != null) {
            return interfaceC3096o0ooo00O.OooO00o(shO000OoOO);
        }
        return false;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Long o000O000(@InterfaceC1993ka OOOOO0O ooooo0o, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(ooooo0o, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (ooooo0o.isEmpty()) {
            return null;
        }
        return Long.valueOf(C5427wk.OooO(abstractC5369vk, ooooo0o));
    }

    @InterfaceC4821oooOooO0(name = "shortRangeContains")
    public static final boolean o000O00O(@InterfaceC1993ka InterfaceC3096o0ooo00O<Short> interfaceC3096o0ooo00O, int i) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        Short shO000OoOo = o000OoOo(i);
        if (shO000OoOo != null) {
            return interfaceC3096o0ooo00O.OooO00o(shO000OoOo);
        }
        return false;
    }

    @InterfaceC4821oooOooO0(name = "shortRangeContains")
    public static final boolean o000O0O(@InterfaceC1993ka InterfaceC3096o0ooo00O<Short> interfaceC3096o0ooo00O, byte b) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        return interfaceC3096o0ooo00O.OooO00o(Short.valueOf(b));
    }

    @InterfaceC4821oooOooO0(name = "shortRangeContains")
    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final boolean o000O0O0(@InterfaceC1993ka InterfaceC2197nc<Short> interfaceC2197nc, long j) {
        C4897ooooo0.OooOOOo(interfaceC2197nc, "<this>");
        Short shO000Ooo0 = o000Ooo0(j);
        if (shO000Ooo0 != null) {
            return interfaceC2197nc.OooO00o(shO000Ooo0);
        }
        return false;
    }

    @InterfaceC4821oooOooO0(name = "shortRangeContains")
    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final boolean o000O0Oo(@InterfaceC1993ka InterfaceC2197nc<Short> interfaceC2197nc, byte b) {
        C4897ooooo0.OooOOOo(interfaceC2197nc, "<this>");
        return interfaceC2197nc.OooO00o(Short.valueOf(b));
    }

    @InterfaceC1993ka
    public static final C4660ooOoOoOo o000O0o(@InterfaceC1993ka C4660ooOoOoOo c4660ooOoOoOo) {
        C4897ooooo0.OooOOOo(c4660ooOoOoOo, "<this>");
        return C4660ooOoOoOo.OooOo0O.OooO00o(c4660ooOoOoOo.OooO(), c4660ooOoOoOo.OooO0oo(), -c4660ooOoOoOo.OooOO0());
    }

    @InterfaceC1993ka
    public static final C3007o0oOoOO o000O0o0(@InterfaceC1993ka C3007o0oOoOO c3007o0oOoOO, int i) {
        C4897ooooo0.OooOOOo(c3007o0oOoOO, "<this>");
        C0522Dk.OooO00o(i > 0, Integer.valueOf(i));
        C3007o0oOoOO.OooO00o oooO00o = C3007o0oOoOO.OooOo0O;
        char cOooO0oo = c3007o0oOoOO.OooO0oo();
        char cOooO = c3007o0oOoOO.OooO();
        if (c3007o0oOoOO.OooOO0() <= 0) {
            i = -i;
        }
        return oooO00o.OooO00o(cOooO0oo, cOooO, i);
    }

    @InterfaceC1993ka
    public static C4660ooOoOoOo o000O0oO(@InterfaceC1993ka C4660ooOoOoOo c4660ooOoOoOo, int i) {
        C4897ooooo0.OooOOOo(c4660ooOoOoOo, "<this>");
        C0522Dk.OooO00o(i > 0, Integer.valueOf(i));
        C4660ooOoOoOo.OooO00o oooO00o = C4660ooOoOoOo.OooOo0O;
        int iOooO0oo = c4660ooOoOoOo.OooO0oo();
        int iOooO = c4660ooOoOoOo.OooO();
        if (c4660ooOoOoOo.OooOO0() <= 0) {
            i = -i;
        }
        return oooO00o.OooO00o(iOooO0oo, iOooO, i);
    }

    @InterfaceC1993ka
    public static final C4533ooOOO000 o000O0oo(@InterfaceC1993ka C4533ooOOO000 c4533ooOOO000, long j) {
        C4897ooooo0.OooOOOo(c4533ooOOO000, "<this>");
        C0522Dk.OooO00o(j > 0, Long.valueOf(j));
        C4533ooOOO000.OooO00o oooO00o = C4533ooOOO000.OooOo0O;
        long jOooO0oo = c4533ooOOO000.OooO0oo();
        long jOooO = c4533ooOOO000.OooO();
        if (c4533ooOOO000.OooOO0() <= 0) {
            j = -j;
        }
        return oooO00o.OooO00o(jOooO0oo, jOooO, j);
    }

    @InterfaceC4821oooOooO0(name = "longRangeContains")
    public static final boolean o000OO(@InterfaceC1993ka InterfaceC3096o0ooo00O<Long> interfaceC3096o0ooo00O, byte b) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        return interfaceC3096o0ooo00O.OooO00o(Long.valueOf(b));
    }

    @InterfaceC0687Ja
    public static final Byte o000OO00(float f) {
        if (-128.0f > f || f > 127.0f) {
            return null;
        }
        return Byte.valueOf((byte) f);
    }

    @InterfaceC4821oooOooO0(name = "shortRangeContains")
    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final boolean o000OO0O(@InterfaceC1993ka InterfaceC2197nc<Short> interfaceC2197nc, int i) {
        C4897ooooo0.OooOOOo(interfaceC2197nc, "<this>");
        Short shO000OoOo = o000OoOo(i);
        if (shO000OoOo != null) {
            return interfaceC2197nc.OooO00o(shO000OoOo);
        }
        return false;
    }

    @InterfaceC0687Ja
    public static final Byte o000OO0o(long j) {
        if (new OOOOO0O(-128L, 127L).OooOOO0(j)) {
            return Byte.valueOf((byte) j);
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Byte o000OOO(short s) {
        if (o00000o0(new C4661ooOoOoo(-128, 127), s)) {
            return Byte.valueOf((byte) s);
        }
        return null;
    }

    @InterfaceC4821oooOooO0(name = "floatRangeContains")
    @InterfaceC3490oOO0O(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @InterfaceC3495oOO0O0o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    public static final /* synthetic */ boolean o000OOo(InterfaceC3096o0ooo00O interfaceC3096o0ooo00O, byte b) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        return interfaceC3096o0ooo00O.OooO00o(Float.valueOf(b));
    }

    @InterfaceC0687Ja
    public static final Integer o000OOo0(double d) {
        if (-2.147483648E9d > d || d > 2.147483647E9d) {
            return null;
        }
        return Integer.valueOf((int) d);
    }

    @InterfaceC0687Ja
    public static final Integer o000OOoO(float f) {
        if (-2.1474836E9f > f || f > 2.1474836E9f) {
            return null;
        }
        return Integer.valueOf((int) f);
    }

    @InterfaceC0687Ja
    public static final Short o000Oo(double d) {
        if (-32768.0d > d || d > 32767.0d) {
            return null;
        }
        return Short.valueOf((short) d);
    }

    @InterfaceC4821oooOooO0(name = "shortRangeContains")
    @InterfaceC3490oOO0O(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @InterfaceC3495oOO0O0o(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    public static final /* synthetic */ boolean o000Oo0(InterfaceC3096o0ooo00O interfaceC3096o0ooo00O, double d) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        Short shO000Oo = o000Oo(d);
        if (shO000Oo != null) {
            return interfaceC3096o0ooo00O.OooO00o(shO000Oo);
        }
        return false;
    }

    @InterfaceC0687Ja
    public static final Integer o000Oo00(long j) {
        if (new OOOOO0O(-2147483648L, 2147483647L).OooOOO0(j)) {
            return Integer.valueOf((int) j);
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Long o000Oo0O(double d) {
        if (-9.223372036854776E18d > d || d > 9.223372036854776E18d) {
            return null;
        }
        return Long.valueOf((long) d);
    }

    @InterfaceC0687Ja
    public static final Long o000Oo0o(float f) {
        if (-9.223372E18f > f || f > 9.223372E18f) {
            return null;
        }
        return Long.valueOf((long) f);
    }

    @InterfaceC1993ka
    public static final C3007o0oOoOO o000OoO(@InterfaceC1993ka C3007o0oOoOO c3007o0oOoOO) {
        C4897ooooo0.OooOOOo(c3007o0oOoOO, "<this>");
        return C3007o0oOoOO.OooOo0O.OooO00o(c3007o0oOoOO.OooO(), c3007o0oOoOO.OooO0oo(), -c3007o0oOoOO.OooOO0());
    }

    @InterfaceC0687Ja
    public static final Short o000OoOO(float f) {
        if (-32768.0f > f || f > 32767.0f) {
            return null;
        }
        return Short.valueOf((short) f);
    }

    @InterfaceC0687Ja
    public static final Short o000OoOo(int i) {
        if (new C4661ooOoOoo(-32768, 32767).OooOOO0(i)) {
            return Short.valueOf((short) i);
        }
        return null;
    }

    @InterfaceC1993ka
    public static final C4533ooOOO000 o000Ooo(@InterfaceC1993ka C4533ooOOO000 c4533ooOOO000) {
        C4897ooooo0.OooOOOo(c4533ooOOO000, "<this>");
        return C4533ooOOO000.OooOo0O.OooO00o(c4533ooOOO000.OooO(), c4533ooOOO000.OooO0oo(), -c4533ooOOO000.OooOO0());
    }

    @InterfaceC0687Ja
    public static final Short o000Ooo0(long j) {
        if (new OOOOO0O(-32768L, 32767L).OooOOO0(j)) {
            return Short.valueOf((short) j);
        }
        return null;
    }

    @InterfaceC1993ka
    public static final C3010o0oOoOOo o000OooO(char c, char c2) {
        return C4897ooooo0.OooOo00(c2, 0) <= 0 ? C3010o0oOoOOo.OooOo0o.OooO00o() : new C3010o0oOoOOo(c, (char) (c2 - 1));
    }

    @InterfaceC1993ka
    public static final C4661ooOoOoo o000Oooo(byte b, byte b2) {
        return new C4661ooOoOoo(b, b2 - 1);
    }

    @InterfaceC1993ka
    public static final C4661ooOoOoo o000o00(byte b, short s) {
        return new C4661ooOoOoo(b, s - 1);
    }

    @InterfaceC1993ka
    public static final C4661ooOoOoo o000o000(byte b, int i) {
        return i <= Integer.MIN_VALUE ? C4661ooOoOoo.OooOo0o.OooO00o() : new C4661ooOoOoo(b, i - 1);
    }

    @InterfaceC1993ka
    public static final C4661ooOoOoo o000o00O(int i, byte b) {
        return new C4661ooOoOoo(i, b - 1);
    }

    @InterfaceC1993ka
    public static C4661ooOoOoo o000o00o(int i, int i2) {
        return i2 <= Integer.MIN_VALUE ? C4661ooOoOoo.OooOo0o.OooO00o() : new C4661ooOoOoo(i, i2 - 1);
    }

    @InterfaceC1993ka
    public static final C4661ooOoOoo o000o0O(short s, int i) {
        return i <= Integer.MIN_VALUE ? C4661ooOoOoo.OooOo0o.OooO00o() : new C4661ooOoOoo(s, i - 1);
    }

    @InterfaceC1993ka
    public static final C4661ooOoOoo o000o0O0(short s, byte b) {
        return new C4661ooOoOoo(s, b - 1);
    }

    @InterfaceC1993ka
    public static final C4661ooOoOoo o000o0OO(short s, short s2) {
        return new C4661ooOoOoo(s, s2 - 1);
    }

    @InterfaceC1993ka
    public static final OOOOO0O o000o0Oo(byte b, long j) {
        return j <= Long.MIN_VALUE ? OOOOO0O.OooOo0o.OooO00o() : new OOOOO0O(b, j - 1);
    }

    @InterfaceC1993ka
    public static final OOOOO0O o000o0o(long j, byte b) {
        return new OOOOO0O(j, ((long) b) - 1);
    }

    @InterfaceC1993ka
    public static final OOOOO0O o000o0o0(int i, long j) {
        return j <= Long.MIN_VALUE ? OOOOO0O.OooOo0o.OooO00o() : new OOOOO0O(i, j - 1);
    }

    @InterfaceC1993ka
    public static final OOOOO0O o000o0oO(long j, int i) {
        return new OOOOO0O(j, ((long) i) - 1);
    }

    @InterfaceC1993ka
    public static final OOOOO0O o000o0oo(long j, long j2) {
        return j2 <= Long.MIN_VALUE ? OOOOO0O.OooOo0o.OooO00o() : new OOOOO0O(j, j2 - 1);
    }

    @InterfaceC4629ooOoO0
    public static final boolean o000oOoO(OOOOO0O ooooo0o, byte b) {
        C4897ooooo0.OooOOOo(ooooo0o, "<this>");
        return o000OO(ooooo0o, b);
    }

    @InterfaceC1993ka
    public static final OOOOO0O o000oOoo(long j, short s) {
        return new OOOOO0O(j, ((long) s) - 1);
    }

    @InterfaceC1993ka
    public static final OOOOO0O o000oo00(short s, long j) {
        return j <= Long.MIN_VALUE ? OOOOO0O.OooOo0o.OooO00o() : new OOOOO0O(s, j - 1);
    }

    @InterfaceC1993ka
    public static final C4660ooOoOoOo o00O0O(short s, byte b) {
        return C4660ooOoOoOo.OooOo0O.OooO00o(s, b, -1);
    }

    @InterfaceC1993ka
    public static final C4660ooOoOoOo o00Oo0(short s, int i) {
        return C4660ooOoOoOo.OooOo0O.OooO00o(s, i, -1);
    }

    @InterfaceC1993ka
    public static final C4660ooOoOoOo o00Ooo(short s, short s2) {
        return C4660ooOoOoOo.OooOo0O.OooO00o(s, s2, -1);
    }

    @InterfaceC1993ka
    public static final C4533ooOOO000 o00o0O(byte b, long j) {
        return C4533ooOOO000.OooOo0O.OooO00o(b, j, -1L);
    }

    @InterfaceC1993ka
    public static final C4533ooOOO000 o00oO0O(long j, long j2) {
        return C4533ooOOO000.OooOo0O.OooO00o(j, j2, -1L);
    }

    @InterfaceC1993ka
    public static final C4533ooOOO000 o00oO0o(long j, int i) {
        return C4533ooOOO000.OooOo0O.OooO00o(j, i, -1L);
    }

    @InterfaceC1993ka
    public static final C4533ooOOO000 o00ooo(int i, long j) {
        return C4533ooOOO000.OooOo0O.OooO00o(i, j, -1L);
    }

    @InterfaceC5048qt(version = "1.7")
    @InterfaceC0687Ja
    public static final Long o0O0O00(@InterfaceC1993ka C4533ooOOO000 c4533ooOOO000) {
        C4897ooooo0.OooOOOo(c4533ooOOO000, "<this>");
        if (c4533ooOOO000.isEmpty()) {
            return null;
        }
        return Long.valueOf(c4533ooOOO000.OooO0oo());
    }

    @InterfaceC5048qt(version = "1.7")
    @InterfaceC0687Ja
    public static final Character o0OO00O(@InterfaceC1993ka C3007o0oOoOO c3007o0oOoOO) {
        C4897ooooo0.OooOOOo(c3007o0oOoOO, "<this>");
        if (c3007o0oOoOO.isEmpty()) {
            return null;
        }
        return Character.valueOf(c3007o0oOoOO.OooO0oo());
    }

    @InterfaceC5048qt(version = "1.7")
    public static final int o0OOO0o(@InterfaceC1993ka C4660ooOoOoOo c4660ooOoOoOo) {
        C4897ooooo0.OooOOOo(c4660ooOoOoOo, "<this>");
        if (!c4660ooOoOoOo.isEmpty()) {
            return c4660ooOoOoOo.OooO0oo();
        }
        throw new NoSuchElementException("Progression " + c4660ooOoOoOo + " is empty.");
    }

    @InterfaceC5048qt(version = "1.7")
    public static final long o0Oo0oo(@InterfaceC1993ka C4533ooOOO000 c4533ooOOO000) {
        C4897ooooo0.OooOOOo(c4533ooOOO000, "<this>");
        if (!c4533ooOOO000.isEmpty()) {
            return c4533ooOOO000.OooO0oo();
        }
        throw new NoSuchElementException("Progression " + c4533ooOOO000 + " is empty.");
    }

    @InterfaceC0687Ja
    public static final Byte o0OoO0o(int i) {
        if (new C4661ooOoOoo(-128, 127).OooOOO0(i)) {
            return Byte.valueOf((byte) i);
        }
        return null;
    }

    @InterfaceC1993ka
    public static C4660ooOoOoOo o0OoOo0(int i, int i2) {
        return C4660ooOoOoOo.OooOo0O.OooO00o(i, i2, -1);
    }

    @InterfaceC1993ka
    public static final C4533ooOOO000 o0ooOO0(long j, short s) {
        return C4533ooOOO000.OooOo0O.OooO00o(j, s, -1L);
    }

    @InterfaceC1993ka
    public static final C4533ooOOO000 o0ooOOo(short s, long j) {
        return C4533ooOOO000.OooOo0O.OooO00o(s, j, -1L);
    }

    @InterfaceC5048qt(version = "1.7")
    public static final char o0ooOoO(@InterfaceC1993ka C3007o0oOoOO c3007o0oOoOO) {
        C4897ooooo0.OooOOOo(c3007o0oOoOO, "<this>");
        if (!c3007o0oOoOO.isEmpty()) {
            return c3007o0oOoOO.OooO0oo();
        }
        throw new NoSuchElementException("Progression " + c3007o0oOoOO + " is empty.");
    }

    @InterfaceC1993ka
    public static final C4533ooOOO000 oo000o(long j, byte b) {
        return C4533ooOOO000.OooOo0O.OooO00o(j, b, -1L);
    }

    @InterfaceC5048qt(version = "1.7")
    @InterfaceC0687Ja
    public static final Integer oo0o0Oo(@InterfaceC1993ka C4660ooOoOoOo c4660ooOoOoOo) {
        C4897ooooo0.OooOOOo(c4660ooOoOoOo, "<this>");
        if (c4660ooOoOoOo.isEmpty()) {
            return null;
        }
        return Integer.valueOf(c4660ooOoOoOo.OooO0oo());
    }

    @InterfaceC1993ka
    public static final C4660ooOoOoOo ooOO(int i, short s) {
        return C4660ooOoOoOo.OooOo0O.OooO00o(i, s, -1);
    }

    @InterfaceC1993ka
    public static final C4661ooOoOoo oooo00o(int i, short s) {
        return new C4661ooOoOoo(i, s - 1);
    }
}
