package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOOoO0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nlongSaturatedMath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n1#1,81:1\n80#1:82\n80#1:83\n80#1:84\n80#1:85\n80#1:86\n80#1:87\n*S KotlinDebug\n*F\n+ 1 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n14#1:82\n17#1:83\n36#1:84\n46#1:85\n53#1:86\n57#1:87\n*E\n"})
public final class C3704oOOoO0o0 {
    public static final long OooO00o(long j, long j2, long j3) {
        if (!C3664oOOo00o0.OooooO0(j2) || (j ^ j3) >= 0) {
            return j;
        }
        throw new IllegalArgumentException("Summing infinities of different signs");
    }

    public static final long OooO0O0(long j) {
        C3664oOOo00o0.OooO00o oooO00o = C3664oOOo00o0.OooOo00;
        return j < 0 ? oooO00o.Oooo0O0() : oooO00o.OooOOo0();
    }

    public static final boolean OooO0OO(long j) {
        return ((j - 1) | 1) == Long.MAX_VALUE;
    }

    public static final long OooO0Oo(long j, @InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O, long j2) {
        C4897ooooo0.OooOOOo(enumC3670oOOo0O0O, "unit");
        long jOo000o = C3664oOOo00o0.oo000o(j2, enumC3670oOOo0O0O);
        if (((j - 1) | 1) == Long.MAX_VALUE) {
            return OooO00o(j, j2, jOo000o);
        }
        if ((1 | (jOo000o - 1)) == Long.MAX_VALUE) {
            return OooO0o0(j, enumC3670oOOo0O0O, j2);
        }
        long j3 = j + jOo000o;
        if (((j ^ j3) & (jOo000o ^ j3)) < 0) {
            return j < 0 ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
        return j3;
    }

    public static final long OooO0o(long j, long j2, @InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O) {
        C4897ooooo0.OooOOOo(enumC3670oOOo0O0O, "unit");
        return (1 | (j2 - 1)) == Long.MAX_VALUE ? C3664oOOo00o0.o0Oo0oo(OooO0O0(j2)) : OooO0oO(j, j2, enumC3670oOOo0O0O);
    }

    public static final long OooO0o0(long j, EnumC3670oOOo0O0O enumC3670oOOo0O0O, long j2) {
        long jOooOOOo = C3664oOOo00o0.OooOOOo(j2, 2);
        long jOo000o = C3664oOOo00o0.oo000o(jOooOOOo, enumC3670oOOo0O0O);
        return (1 | (jOo000o - 1)) == Long.MAX_VALUE ? jOo000o : OooO0Oo(OooO0Oo(j, enumC3670oOOo0O0O, jOooOOOo), enumC3670oOOo0O0O, C3664oOOo00o0.Oooooo0(j2, jOooOOOo));
    }

    public static final long OooO0oO(long j, long j2, EnumC3670oOOo0O0O enumC3670oOOo0O0O) {
        long j3 = j - j2;
        if (((j3 ^ j) & (~(j3 ^ j2))) >= 0) {
            return C3668oOOo0O0.o00Oo0(j3, enumC3670oOOo0O0O);
        }
        EnumC3670oOOo0O0O enumC3670oOOo0O0O2 = EnumC3670oOOo0O0O.MILLISECONDS;
        if (enumC3670oOOo0O0O.compareTo(enumC3670oOOo0O0O2) >= 0) {
            return C3664oOOo00o0.o0Oo0oo(OooO0O0(j3));
        }
        long jOooO0O0 = C3672oOOo0OO0.OooO0O0(1L, enumC3670oOOo0O0O2, enumC3670oOOo0O0O);
        long j4 = (j / jOooO0O0) - (j2 / jOooO0O0);
        long j5 = (j % jOooO0O0) - (j2 % jOooO0O0);
        C3664oOOo00o0.OooO00o oooO00o = C3664oOOo00o0.OooOo00;
        return C3664oOOo00o0.Oooooo(C3668oOOo0O0.o00Oo0(j4, enumC3670oOOo0O0O2), C3668oOOo0O0.o00Oo0(j5, enumC3670oOOo0O0O));
    }

    public static final long OooO0oo(long j, long j2, @InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O) {
        C4897ooooo0.OooOOOo(enumC3670oOOo0O0O, "unit");
        if (((j2 - 1) | 1) == Long.MAX_VALUE) {
            return j == j2 ? C3664oOOo00o0.OooOo00.OoooOOO() : C3664oOOo00o0.o0Oo0oo(OooO0O0(j2));
        }
        return (1 | (j - 1)) == Long.MAX_VALUE ? OooO0O0(j) : OooO0oO(j, j2, enumC3670oOOo0O0O);
    }
}
