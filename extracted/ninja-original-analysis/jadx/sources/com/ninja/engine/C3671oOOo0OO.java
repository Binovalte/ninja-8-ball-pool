package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOOo0OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3671oOOo0OO extends C3672oOOo0OO0 {

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0OO$OooO00o */
    public /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[EnumC3670oOOo0O0O.values().length];
            try {
                iArr[EnumC3670oOOo0O0O.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3670oOOo0O0O.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3670oOOo0O0O.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC3670oOOo0O0O.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC3670oOOo0O0O.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC3670oOOo0O0O.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC3670oOOo0O0O.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            OooO00o = iArr;
        }
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    public static final EnumC3670oOOo0O0O OooO0o(char c, boolean z) {
        if (!z) {
            if (c == 'D') {
                return EnumC3670oOOo0O0O.DAYS;
            }
            throw new IllegalArgumentException("Invalid or unsupported duration ISO non-time unit: " + c);
        }
        if (c == 'H') {
            return EnumC3670oOOo0O0O.HOURS;
        }
        if (c == 'M') {
            return EnumC3670oOOo0O0O.MINUTES;
        }
        if (c == 'S') {
            return EnumC3670oOOo0O0O.SECONDS;
        }
        throw new IllegalArgumentException("Invalid duration ISO time unit: " + c);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    public static final EnumC3670oOOo0O0O OooO0oO(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "shortName");
        int iHashCode = str.hashCode();
        if (iHashCode != 100) {
            if (iHashCode != 104) {
                if (iHashCode != 109) {
                    if (iHashCode != 115) {
                        if (iHashCode != 3494) {
                            if (iHashCode != 3525) {
                                if (iHashCode == 3742 && str.equals("us")) {
                                    return EnumC3670oOOo0O0O.MICROSECONDS;
                                }
                            } else if (str.equals("ns")) {
                                return EnumC3670oOOo0O0O.NANOSECONDS;
                            }
                        } else if (str.equals("ms")) {
                            return EnumC3670oOOo0O0O.MILLISECONDS;
                        }
                    } else if (str.equals("s")) {
                        return EnumC3670oOOo0O0O.SECONDS;
                    }
                } else if (str.equals(C1824id.OooO0O0)) {
                    return EnumC3670oOOo0O0O.MINUTES;
                }
            } else if (str.equals("h")) {
                return EnumC3670oOOo0O0O.HOURS;
            }
        } else if (str.equals(C1445d.Oooo0oo)) {
            return EnumC3670oOOo0O0O.DAYS;
        }
        throw new IllegalArgumentException("Unknown duration unit short name: " + str);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static final String OooO0oo(@InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O) {
        C4897ooooo0.OooOOOo(enumC3670oOOo0O0O, "<this>");
        switch (OooO00o.OooO00o[enumC3670oOOo0O0O.ordinal()]) {
            case 1:
                return "ns";
            case 2:
                return "us";
            case 3:
                return "ms";
            case 4:
                return "s";
            case 5:
                return C1824id.OooO0O0;
            case 6:
                return "h";
            case 7:
                return C1445d.Oooo0oo;
            default:
                throw new IllegalStateException(("Unknown unit: " + enumC3670oOOo0O0O).toString());
        }
    }
}
