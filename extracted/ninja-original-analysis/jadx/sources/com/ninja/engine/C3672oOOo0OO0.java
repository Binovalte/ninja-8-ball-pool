package com.ninja.engine;

import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.ninja.engine.oOOo0OO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3672oOOo0OO0 {

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0OO0$OooO00o */
    public /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TimeUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TimeUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TimeUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TimeUnit.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            OooO00o = iArr;
        }
    }

    @InterfaceC5048qt(version = "1.3")
    public static final double OooO00o(double d, @InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O, @InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O2) {
        C4897ooooo0.OooOOOo(enumC3670oOOo0O0O, "sourceUnit");
        C4897ooooo0.OooOOOo(enumC3670oOOo0O0O2, "targetUnit");
        long jConvert = enumC3670oOOo0O0O2.OooO0o0().convert(1L, enumC3670oOOo0O0O.OooO0o0());
        return jConvert > 0 ? d * jConvert : d / enumC3670oOOo0O0O.OooO0o0().convert(1L, enumC3670oOOo0O0O2.OooO0o0());
    }

    @InterfaceC5048qt(version = "1.5")
    public static final long OooO0O0(long j, @InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O, @InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O2) {
        C4897ooooo0.OooOOOo(enumC3670oOOo0O0O, "sourceUnit");
        C4897ooooo0.OooOOOo(enumC3670oOOo0O0O2, "targetUnit");
        return enumC3670oOOo0O0O2.OooO0o0().convert(j, enumC3670oOOo0O0O.OooO0o0());
    }

    @InterfaceC5048qt(version = "1.5")
    public static final long OooO0OO(long j, @InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O, @InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O2) {
        C4897ooooo0.OooOOOo(enumC3670oOOo0O0O, "sourceUnit");
        C4897ooooo0.OooOOOo(enumC3670oOOo0O0O2, "targetUnit");
        return enumC3670oOOo0O0O2.OooO0o0().convert(j, enumC3670oOOo0O0O.OooO0o0());
    }

    @InterfaceC5048qt(version = "1.8")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC3880oOoOoO0.class})
    public static final EnumC3670oOOo0O0O OooO0Oo(@InterfaceC1993ka TimeUnit timeUnit) {
        C4897ooooo0.OooOOOo(timeUnit, "<this>");
        switch (OooO00o.OooO00o[timeUnit.ordinal()]) {
            case 1:
                return EnumC3670oOOo0O0O.NANOSECONDS;
            case 2:
                return EnumC3670oOOo0O0O.MICROSECONDS;
            case 3:
                return EnumC3670oOOo0O0O.MILLISECONDS;
            case 4:
                return EnumC3670oOOo0O0O.SECONDS;
            case 5:
                return EnumC3670oOOo0O0O.MINUTES;
            case 6:
                return EnumC3670oOOo0O0O.HOURS;
            case 7:
                return EnumC3670oOOo0O0O.DAYS;
            default:
                throw new Y9();
        }
    }

    @InterfaceC5048qt(version = "1.8")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC3880oOoOoO0.class})
    public static final TimeUnit OooO0o0(@InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O) {
        C4897ooooo0.OooOOOo(enumC3670oOOo0O0O, "<this>");
        return enumC3670oOOo0O0O.OooO0o0();
    }
}
