package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOOo00o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nDuration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Duration.kt\nkotlin/time/Duration\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1495:1\n38#1:1496\n38#1:1497\n38#1:1498\n38#1:1499\n38#1:1500\n683#1,2:1501\n700#1,2:1510\n163#2,6:1503\n1#3:1509\n*S KotlinDebug\n*F\n+ 1 Duration.kt\nkotlin/time/Duration\n*L\n39#1:1496\n40#1:1497\n458#1:1498\n478#1:1499\n662#1:1500\n979#1:1501,2\n1070#1:1510,2\n1021#1:1503,6\n*E\n"})
@InterfaceC4818oooOoo0O
@InterfaceC5048qt(version = "1.6")
@InterfaceC1610fI(markerClass = {InterfaceC3880oOoOoO0.class})
public final class C3664oOOo00o0 implements Comparable<C3664oOOo00o0> {
    public final long OooOOoo;

    @InterfaceC1993ka
    public static final OooO00o OooOo00 = new OooO00o(null);
    public static final long OooOo0 = OooOOO0(0);
    public static final long OooOo0O = C3668oOOo0O0.OooOO0(4611686018427387903L);
    public static final long OooOo0o = C3668oOOo0O0.OooOO0(-4611686018427387903L);

    /* JADX INFO: renamed from: com.ninja.engine.oOOo00o0$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        @InterfaceC3880oOoOoO0
        public final double OooO00o(double d, @InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O, @InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O2) {
            C4897ooooo0.OooOOOo(enumC3670oOOo0O0O, "sourceUnit");
            C4897ooooo0.OooOOOo(enumC3670oOOo0O0O2, "targetUnit");
            return C3672oOOo0OO0.OooO00o(d, enumC3670oOOo0O0O, enumC3670oOOo0O0O2);
        }

        @InterfaceC3495oOO0O0o(message = "Use 'Double.days' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "value.days", imports = {"kotlin.time.Duration.Companion.days"}))
        @InterfaceC5048qt(version = "1.5")
        @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        @InterfaceC3880oOoOoO0
        public final /* synthetic */ long OooO0O0(double d) {
            return C3668oOOo0O0.ooOO(d, EnumC3670oOOo0O0O.DAYS);
        }

        @InterfaceC3495oOO0O0o(message = "Use 'Int.days' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "value.days", imports = {"kotlin.time.Duration.Companion.days"}))
        @InterfaceC5048qt(version = "1.5")
        @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        @InterfaceC3880oOoOoO0
        public final /* synthetic */ long OooO0OO(int i) {
            return C3668oOOo0O0.o00O0O(i, EnumC3670oOOo0O0O.DAYS);
        }

        @InterfaceC3495oOO0O0o(message = "Use 'Long.days' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "value.days", imports = {"kotlin.time.Duration.Companion.days"}))
        @InterfaceC5048qt(version = "1.5")
        @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        @InterfaceC3880oOoOoO0
        public final /* synthetic */ long OooO0Oo(long j) {
            return C3668oOOo0O0.o00Oo0(j, EnumC3670oOOo0O0O.DAYS);
        }

        public final long OooO0o(int i) {
            return C3668oOOo0O0.o00O0O(i, EnumC3670oOOo0O0O.DAYS);
        }

        public final long OooO0o0(double d) {
            return C3668oOOo0O0.ooOO(d, EnumC3670oOOo0O0O.DAYS);
        }

        public final long OooO0oO(long j) {
            return C3668oOOo0O0.o00Oo0(j, EnumC3670oOOo0O0O.DAYS);
        }

        public final long OooOO0O(double d) {
            return C3668oOOo0O0.ooOO(d, EnumC3670oOOo0O0O.HOURS);
        }

        public final long OooOO0o(int i) {
            return C3668oOOo0O0.o00O0O(i, EnumC3670oOOo0O0O.HOURS);
        }

        public final long OooOOO0(long j) {
            return C3668oOOo0O0.o00Oo0(j, EnumC3670oOOo0O0O.HOURS);
        }

        public final long OooOOo(double d) {
            return C3668oOOo0O0.ooOO(d, EnumC3670oOOo0O0O.MICROSECONDS);
        }

        public final long OooOOo0() {
            return C3664oOOo00o0.OooOo0O;
        }

        public final long OooOOoo(int i) {
            return C3668oOOo0O0.o00O0O(i, EnumC3670oOOo0O0O.MICROSECONDS);
        }

        public final long OooOo(double d) {
            return C3668oOOo0O0.ooOO(d, EnumC3670oOOo0O0O.MILLISECONDS);
        }

        public final long OooOo00(long j) {
            return C3668oOOo0O0.o00Oo0(j, EnumC3670oOOo0O0O.MICROSECONDS);
        }

        public final long OooOoO(long j) {
            return C3668oOOo0O0.o00Oo0(j, EnumC3670oOOo0O0O.MILLISECONDS);
        }

        public final long OooOoO0(int i) {
            return C3668oOOo0O0.o00O0O(i, EnumC3670oOOo0O0O.MILLISECONDS);
        }

        public final long OooOooO(double d) {
            return C3668oOOo0O0.ooOO(d, EnumC3670oOOo0O0O.MINUTES);
        }

        public final long OooOooo(int i) {
            return C3668oOOo0O0.o00O0O(i, EnumC3670oOOo0O0O.MINUTES);
        }

        public final long Oooo000(long j) {
            return C3668oOOo0O0.o00Oo0(j, EnumC3670oOOo0O0O.MINUTES);
        }

        public final long Oooo0O0() {
            return C3664oOOo00o0.OooOo0o;
        }

        public final long Oooo0OO(double d) {
            return C3668oOOo0O0.ooOO(d, EnumC3670oOOo0O0O.NANOSECONDS);
        }

        public final long Oooo0o(long j) {
            return C3668oOOo0O0.o00Oo0(j, EnumC3670oOOo0O0O.NANOSECONDS);
        }

        public final long Oooo0o0(int i) {
            return C3668oOOo0O0.o00O0O(i, EnumC3670oOOo0O0O.NANOSECONDS);
        }

        public final long OoooO0(int i) {
            return C3668oOOo0O0.o00O0O(i, EnumC3670oOOo0O0O.SECONDS);
        }

        public final long OoooO00(double d) {
            return C3668oOOo0O0.ooOO(d, EnumC3670oOOo0O0O.SECONDS);
        }

        public final long OoooO0O(long j) {
            return C3668oOOo0O0.o00Oo0(j, EnumC3670oOOo0O0O.SECONDS);
        }

        public final long OoooOOO() {
            return C3664oOOo00o0.OooOo0;
        }

        @InterfaceC3495oOO0O0o(message = "Use 'Double.hours' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "value.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
        @InterfaceC5048qt(version = "1.5")
        @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        @InterfaceC3880oOoOoO0
        public final /* synthetic */ long OoooOOo(double d) {
            return C3668oOOo0O0.ooOO(d, EnumC3670oOOo0O0O.HOURS);
        }

        @InterfaceC3495oOO0O0o(message = "Use 'Int.hours' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "value.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
        @InterfaceC5048qt(version = "1.5")
        @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        @InterfaceC3880oOoOoO0
        public final /* synthetic */ long OoooOo0(int i) {
            return C3668oOOo0O0.o00O0O(i, EnumC3670oOOo0O0O.HOURS);
        }

        @InterfaceC3495oOO0O0o(message = "Use 'Long.hours' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "value.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
        @InterfaceC5048qt(version = "1.5")
        @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        @InterfaceC3880oOoOoO0
        public final /* synthetic */ long OoooOoO(long j) {
            return C3668oOOo0O0.o00Oo0(j, EnumC3670oOOo0O0O.HOURS);
        }

        @InterfaceC3495oOO0O0o(message = "Use 'Double.microseconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "value.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
        @InterfaceC5048qt(version = "1.5")
        @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        @InterfaceC3880oOoOoO0
        public final /* synthetic */ long OoooOoo(double d) {
            return C3668oOOo0O0.ooOO(d, EnumC3670oOOo0O0O.MICROSECONDS);
        }

        @InterfaceC3495oOO0O0o(message = "Use 'Int.microseconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "value.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
        @InterfaceC5048qt(version = "1.5")
        @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        @InterfaceC3880oOoOoO0
        public final /* synthetic */ long Ooooo00(int i) {
            return C3668oOOo0O0.o00O0O(i, EnumC3670oOOo0O0O.MICROSECONDS);
        }

        @InterfaceC3495oOO0O0o(message = "Use 'Long.microseconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "value.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
        @InterfaceC5048qt(version = "1.5")
        @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        @InterfaceC3880oOoOoO0
        public final /* synthetic */ long Ooooo0o(long j) {
            return C3668oOOo0O0.o00Oo0(j, EnumC3670oOOo0O0O.MICROSECONDS);
        }

        @InterfaceC3495oOO0O0o(message = "Use 'Double.milliseconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "value.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
        @InterfaceC5048qt(version = "1.5")
        @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        @InterfaceC3880oOoOoO0
        public final /* synthetic */ long OooooO0(double d) {
            return C3668oOOo0O0.ooOO(d, EnumC3670oOOo0O0O.MILLISECONDS);
        }

        @InterfaceC3495oOO0O0o(message = "Use 'Int.milliseconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "value.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
        @InterfaceC5048qt(version = "1.5")
        @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        @InterfaceC3880oOoOoO0
        public final /* synthetic */ long OooooOO(int i) {
            return C3668oOOo0O0.o00O0O(i, EnumC3670oOOo0O0O.MILLISECONDS);
        }

        @InterfaceC3495oOO0O0o(message = "Use 'Long.milliseconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "value.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
        @InterfaceC5048qt(version = "1.5")
        @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        @InterfaceC3880oOoOoO0
        public final /* synthetic */ long OooooOo(long j) {
            return C3668oOOo0O0.o00Oo0(j, EnumC3670oOOo0O0O.MILLISECONDS);
        }

        @InterfaceC3495oOO0O0o(message = "Use 'Int.minutes' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "value.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
        @InterfaceC5048qt(version = "1.5")
        @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        @InterfaceC3880oOoOoO0
        public final /* synthetic */ long Oooooo(int i) {
            return C3668oOOo0O0.o00O0O(i, EnumC3670oOOo0O0O.MINUTES);
        }

        @InterfaceC3495oOO0O0o(message = "Use 'Double.minutes' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "value.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
        @InterfaceC5048qt(version = "1.5")
        @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        @InterfaceC3880oOoOoO0
        public final /* synthetic */ long Oooooo0(double d) {
            return C3668oOOo0O0.ooOO(d, EnumC3670oOOo0O0O.MINUTES);
        }

        @InterfaceC3495oOO0O0o(message = "Use 'Long.minutes' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "value.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
        @InterfaceC5048qt(version = "1.5")
        @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        @InterfaceC3880oOoOoO0
        public final /* synthetic */ long OoooooO(long j) {
            return C3668oOOo0O0.o00Oo0(j, EnumC3670oOOo0O0O.MINUTES);
        }

        @InterfaceC3495oOO0O0o(message = "Use 'Double.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "value.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
        @InterfaceC5048qt(version = "1.5")
        @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        @InterfaceC3880oOoOoO0
        public final /* synthetic */ long Ooooooo(double d) {
            return C3668oOOo0O0.ooOO(d, EnumC3670oOOo0O0O.NANOSECONDS);
        }

        public final long o00O0O(@InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(str, "value");
            try {
                return C3668oOOo0O0.OooooOo(str, false);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid duration string format: '" + str + "'.", e);
            }
        }

        public final long o00Oo0(@InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(str, "value");
            try {
                return C3668oOOo0O0.OooooOo(str, true);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid ISO duration string format: '" + str + "'.", e);
            }
        }

        @InterfaceC0687Ja
        public final C3664oOOo00o0 o00Ooo(@InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(str, "value");
            try {
                return C3664oOOo00o0.OooOO0(C3668oOOo0O0.OooooOo(str, true));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        @InterfaceC0687Ja
        public final C3664oOOo00o0 o00o0O(@InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(str, "value");
            try {
                return C3664oOOo00o0.OooOO0(C3668oOOo0O0.OooooOo(str, false));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        @InterfaceC3495oOO0O0o(message = "Use 'Long.seconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "value.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
        @InterfaceC5048qt(version = "1.5")
        @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        @InterfaceC3880oOoOoO0
        public final /* synthetic */ long o00oO0o(long j) {
            return C3668oOOo0O0.o00Oo0(j, EnumC3670oOOo0O0O.SECONDS);
        }

        @InterfaceC3495oOO0O0o(message = "Use 'Double.seconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "value.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
        @InterfaceC5048qt(version = "1.5")
        @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        @InterfaceC3880oOoOoO0
        public final /* synthetic */ long o00ooo(double d) {
            return C3668oOOo0O0.ooOO(d, EnumC3670oOOo0O0O.SECONDS);
        }

        @InterfaceC3495oOO0O0o(message = "Use 'Int.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "value.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
        @InterfaceC5048qt(version = "1.5")
        @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        @InterfaceC3880oOoOoO0
        public final /* synthetic */ long o0OoOo0(int i) {
            return C3668oOOo0O0.o00O0O(i, EnumC3670oOOo0O0O.NANOSECONDS);
        }

        @InterfaceC3495oOO0O0o(message = "Use 'Int.seconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "value.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
        @InterfaceC5048qt(version = "1.5")
        @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        @InterfaceC3880oOoOoO0
        public final /* synthetic */ long oo000o(int i) {
            return C3668oOOo0O0.o00O0O(i, EnumC3670oOOo0O0O.SECONDS);
        }

        @InterfaceC3495oOO0O0o(message = "Use 'Long.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "value.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
        @InterfaceC5048qt(version = "1.5")
        @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        @InterfaceC3880oOoOoO0
        public final /* synthetic */ long ooOO(long j) {
            return C3668oOOo0O0.o00Oo0(j, EnumC3670oOOo0O0O.NANOSECONDS);
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }

        @InterfaceC4629ooOoO0
        public static /* synthetic */ void OooO(int i) {
        }

        @InterfaceC4629ooOoO0
        public static /* synthetic */ void OooO0oo(double d) {
        }

        @InterfaceC4629ooOoO0
        public static /* synthetic */ void OooOO0(long j) {
        }

        @InterfaceC4629ooOoO0
        public static /* synthetic */ void OooOOO(double d) {
        }

        @InterfaceC4629ooOoO0
        public static /* synthetic */ void OooOOOO(int i) {
        }

        @InterfaceC4629ooOoO0
        public static /* synthetic */ void OooOOOo(long j) {
        }

        @InterfaceC4629ooOoO0
        public static /* synthetic */ void OooOo0(double d) {
        }

        @InterfaceC4629ooOoO0
        public static /* synthetic */ void OooOo0O(int i) {
        }

        @InterfaceC4629ooOoO0
        public static /* synthetic */ void OooOo0o(long j) {
        }

        @InterfaceC4629ooOoO0
        public static /* synthetic */ void OooOoOO(double d) {
        }

        @InterfaceC4629ooOoO0
        public static /* synthetic */ void OooOoo(long j) {
        }

        @InterfaceC4629ooOoO0
        public static /* synthetic */ void OooOoo0(int i) {
        }

        @InterfaceC4629ooOoO0
        public static /* synthetic */ void Oooo(long j) {
        }

        @InterfaceC4629ooOoO0
        public static /* synthetic */ void Oooo0(long j) {
        }

        @InterfaceC4629ooOoO0
        public static /* synthetic */ void Oooo00O(double d) {
        }

        @InterfaceC4629ooOoO0
        public static /* synthetic */ void Oooo00o(int i) {
        }

        @InterfaceC4629ooOoO0
        public static /* synthetic */ void Oooo0oO(double d) {
        }

        @InterfaceC4629ooOoO0
        public static /* synthetic */ void Oooo0oo(int i) {
        }

        @InterfaceC4629ooOoO0
        public static /* synthetic */ void OoooO(double d) {
        }

        @InterfaceC4629ooOoO0
        public static /* synthetic */ void OoooOO0(int i) {
        }

        @InterfaceC4629ooOoO0
        public static /* synthetic */ void o000oOoO(long j) {
        }
    }

    public /* synthetic */ C3664oOOo00o0(long j) {
        this.OooOOoo = j;
    }

    public static final long OooO0o(long j, long j2, long j3) {
        long jOooooOO = C3668oOOo0O0.OooooOO(j3);
        long j4 = j2 + jOooooOO;
        if (!new OOOOO0O(-4611686018426L, C3668oOOo0O0.OooO0Oo).OooOOO0(j4)) {
            return C3668oOOo0O0.OooOO0(C0555Ek.Oooo0OO(j4, -4611686018427387903L, 4611686018427387903L));
        }
        return C3668oOOo0O0.OooOO0o(C3668oOOo0O0.OooooO0(j4) + (j3 - C3668oOOo0O0.OooooO0(jOooooOO)));
    }

    public static final void OooO0oo(long j, StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String strO00Oo0O = C5051qw.o00Oo0O(String.valueOf(i2), i3, '0');
            int i4 = -1;
            int length = strO00Oo0O.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strO00Oo0O.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z || i6 >= 3) {
                sb.append((CharSequence) strO00Oo0O, 0, ((i4 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) strO00Oo0O, 0, i6);
            }
            C4897ooooo0.OooOOOO(sb, "append(...)");
        }
        sb.append(str);
    }

    public static final /* synthetic */ C3664oOOo00o0 OooOO0(long j) {
        return new C3664oOOo00o0(j);
    }

    public static int OooOO0o(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return C4897ooooo0.OooOo0(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return OooooOO(j) ? -i : i;
    }

    public static final double OooOOO(long j, long j2) {
        EnumC3670oOOo0O0O enumC3670oOOo0O0O = (EnumC3670oOOo0O0O) C3786oOo00OO0.OoooOOo(OoooOOO(j), OoooOOO(j2));
        return o00Ooo(j, enumC3670oOOo0O0O) / o00Ooo(j2, enumC3670oOOo0O0O);
    }

    public static long OooOOO0(long j) {
        if (C3669oOOo0O00.OooO0Oo()) {
            if (Ooooo0o(j)) {
                if (!new OOOOO0O(-4611686018426999999L, C3668oOOo0O0.OooO0O0).OooOOO0(OoooOo0(j))) {
                    throw new AssertionError(OoooOo0(j) + " ns is out of nanoseconds range");
                }
            } else {
                if (!new OOOOO0O(-4611686018427387903L, 4611686018427387903L).OooOOO0(OoooOo0(j))) {
                    throw new AssertionError(OoooOo0(j) + " ms is out of milliseconds range");
                }
                if (new OOOOO0O(-4611686018426L, C3668oOOo0O0.OooO0Oo).OooOOO0(OoooOo0(j))) {
                    throw new AssertionError(OoooOo0(j) + " ms is denormalized");
                }
            }
        }
        return j;
    }

    public static final long OooOOOO(long j, double d) {
        int iO00000Oo = C5515y5.o00000Oo(d);
        if (iO00000Oo == d && iO00000Oo != 0) {
            return OooOOOo(j, iO00000Oo);
        }
        EnumC3670oOOo0O0O enumC3670oOOo0O0OOoooOOO = OoooOOO(j);
        return C3668oOOo0O0.ooOO(o00Ooo(j, enumC3670oOOo0O0OOoooOOO) / d, enumC3670oOOo0O0OOoooOOO);
    }

    public static final long OooOOOo(long j, int i) {
        if (i == 0) {
            if (OooooOo(j)) {
                return OooOo0O;
            }
            if (OooooOO(j)) {
                return OooOo0o;
            }
            throw new IllegalArgumentException("Dividing zero duration by zero yields an undefined result.");
        }
        if (Ooooo0o(j)) {
            return C3668oOOo0O0.OooOO0o(OoooOo0(j) / ((long) i));
        }
        if (OooooO0(j)) {
            return Ooooooo(j, C5515y5.OoooOO0(i));
        }
        long j2 = i;
        long jOoooOo0 = OoooOo0(j) / j2;
        if (!new OOOOO0O(-4611686018426L, C3668oOOo0O0.OooO0Oo).OooOOO0(jOoooOo0)) {
            return C3668oOOo0O0.OooOO0(jOoooOo0);
        }
        return C3668oOOo0O0.OooOO0o(C3668oOOo0O0.OooooO0(jOoooOo0) + (C3668oOOo0O0.OooooO0(OoooOo0(j) - (jOoooOo0 * j2)) / j2));
    }

    public static final boolean OooOOo(long j, long j2) {
        return j == j2;
    }

    public static boolean OooOOo0(long j, Object obj) {
        return (obj instanceof C3664oOOo00o0) && j == ((C3664oOOo00o0) obj).o0OO00O();
    }

    public static final long OooOOoo(long j) {
        return OooooOO(j) ? o0Oo0oo(j) : j;
    }

    public static final int OooOo0(long j) {
        if (OooooO0(j)) {
            return 0;
        }
        return (int) (Oooo0OO(j) % ((long) 24));
    }

    public static final long Oooo(long j) {
        return oo000o(j, EnumC3670oOOo0O0O.SECONDS);
    }

    public static final long Oooo0O0(long j) {
        return oo000o(j, EnumC3670oOOo0O0O.DAYS);
    }

    public static final long Oooo0OO(long j) {
        return oo000o(j, EnumC3670oOOo0O0O.HOURS);
    }

    public static final long Oooo0o(long j) {
        return (Ooooo00(j) && OoooOoo(j)) ? OoooOo0(j) : oo000o(j, EnumC3670oOOo0O0O.MILLISECONDS);
    }

    public static final long Oooo0o0(long j) {
        return oo000o(j, EnumC3670oOOo0O0O.MICROSECONDS);
    }

    public static final long Oooo0oO(long j) {
        return oo000o(j, EnumC3670oOOo0O0O.MINUTES);
    }

    public static final long Oooo0oo(long j) {
        long jOoooOo0 = OoooOo0(j);
        if (Ooooo0o(j)) {
            return jOoooOo0;
        }
        if (jOoooOo0 > C3827oOoOO00o.OooO0o) {
            return Long.MAX_VALUE;
        }
        if (jOoooOo0 < -9223372036854L) {
            return Long.MIN_VALUE;
        }
        return C3668oOOo0O0.OooooO0(jOoooOo0);
    }

    public static final int OoooO(long j) {
        if (OooooO0(j)) {
            return 0;
        }
        boolean zOoooo00 = Ooooo00(j);
        long jOoooOo0 = OoooOo0(j);
        return (int) (zOoooo00 ? C3668oOOo0O0.OooooO0(jOoooOo0 % ((long) 1000)) : jOoooOo0 % ((long) 1000000000));
    }

    public static final int OoooO0(long j) {
        if (OooooO0(j)) {
            return 0;
        }
        return (int) (Oooo0oO(j) % ((long) 60));
    }

    public static final EnumC3670oOOo0O0O OoooOOO(long j) {
        return Ooooo0o(j) ? EnumC3670oOOo0O0O.NANOSECONDS : EnumC3670oOOo0O0O.MILLISECONDS;
    }

    public static final int OoooOOo(long j) {
        return ((int) j) & 1;
    }

    public static final long OoooOo0(long j) {
        return j >> 1;
    }

    public static int OoooOoO(long j) {
        return C4038oo00000.OooO00o(j);
    }

    public static final boolean OoooOoo(long j) {
        return !OooooO0(j);
    }

    public static final boolean Ooooo00(long j) {
        return (((int) j) & 1) == 1;
    }

    public static final boolean Ooooo0o(long j) {
        return (((int) j) & 1) == 0;
    }

    public static final boolean OooooO0(long j) {
        return j == OooOo0O || j == OooOo0o;
    }

    public static final boolean OooooOO(long j) {
        return j < 0;
    }

    public static final boolean OooooOo(long j) {
        return j > 0;
    }

    public static final long Oooooo(long j, long j2) {
        if (OooooO0(j)) {
            if (OoooOoo(j2) || (j2 ^ j) >= 0) {
                return j;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (OooooO0(j2)) {
            return j2;
        }
        if ((((int) j) & 1) != (((int) j2) & 1)) {
            return Ooooo00(j) ? OooO0o(j, OoooOo0(j), OoooOo0(j2)) : OooO0o(j, OoooOo0(j2), OoooOo0(j));
        }
        long jOoooOo0 = OoooOo0(j) + OoooOo0(j2);
        return Ooooo0o(j) ? C3668oOOo0O0.OooOOO0(jOoooOo0) : C3668oOOo0O0.OooOO0O(jOoooOo0);
    }

    public static final long Oooooo0(long j, long j2) {
        return Oooooo(j, o0Oo0oo(j2));
    }

    public static final long OoooooO(long j, double d) {
        int iO00000Oo = C5515y5.o00000Oo(d);
        if (iO00000Oo == d) {
            return Ooooooo(j, iO00000Oo);
        }
        EnumC3670oOOo0O0O enumC3670oOOo0O0OOoooOOO = OoooOOO(j);
        return C3668oOOo0O0.ooOO(o00Ooo(j, enumC3670oOOo0O0OOoooOOO) * d, enumC3670oOOo0O0OOoooOOO);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0092, code lost:
    
        if ((com.ninja.engine.C5515y5.o000oOoO(r1) * com.ninja.engine.C5515y5.OoooOO0(r18)) > 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b4, code lost:
    
        if ((com.ninja.engine.C5515y5.o000oOoO(r1) * com.ninja.engine.C5515y5.OoooOO0(r18)) > 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:?, code lost:
    
        return com.ninja.engine.C3664oOOo00o0.OooOo0O;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:?, code lost:
    
        return com.ninja.engine.C3664oOOo00o0.OooOo0o;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long Ooooooo(long j, int i) {
        long jOooo0o0;
        if (OooooO0(j)) {
            if (i != 0) {
                return i > 0 ? j : o0Oo0oo(j);
            }
            throw new IllegalArgumentException("Multiplying infinite duration by zero yields an undefined result.");
        }
        if (i == 0) {
            return OooOo0;
        }
        long jOoooOo0 = OoooOo0(j);
        long j2 = i;
        long j3 = jOoooOo0 * j2;
        if (Ooooo0o(j)) {
            if (new OOOOO0O(-2147483647L, 2147483647L).OooOOO0(jOoooOo0)) {
                return C3668oOOo0O0.OooOO0o(j3);
            }
            if (j3 / j2 == jOoooOo0) {
                return C3668oOOo0O0.OooOOO0(j3);
            }
            long jOooooOO = C3668oOOo0O0.OooooOO(jOoooOo0);
            long j4 = jOooooOO * j2;
            long jOooooOO2 = C3668oOOo0O0.OooooOO((jOoooOo0 - C3668oOOo0O0.OooooO0(jOooooOO)) * j2) + j4;
            if (j4 / j2 == jOooooOO && (jOooooOO2 ^ j4) >= 0) {
                jOooo0o0 = C0555Ek.Oooo0o0(jOooooOO2, new OOOOO0O(-4611686018427387903L, 4611686018427387903L));
                return C3668oOOo0O0.OooOO0(jOooo0o0);
            }
        } else if (j3 / j2 == jOoooOo0) {
            jOooo0o0 = C0555Ek.Oooo0o0(j3, new OOOOO0O(-4611686018427387903L, 4611686018427387903L));
            return C3668oOOo0O0.OooOO0(jOooo0o0);
        }
    }

    public static final int o000oOoO(long j) {
        if (OooooO0(j)) {
            return 0;
        }
        return (int) (Oooo(j) % ((long) 60));
    }

    public static final <T> T o00O0O(long j, @InterfaceC1993ka InterfaceC4247oo0OOOo<? super Long, ? super Integer, ? super Integer, ? super Integer, ? extends T> interfaceC4247oo0OOOo) {
        C4897ooooo0.OooOOOo(interfaceC4247oo0OOOo, "action");
        return interfaceC4247oo0OOOo.Oooo0o0(Long.valueOf(Oooo0OO(j)), Integer.valueOf(OoooO0(j)), Integer.valueOf(o000oOoO(j)), Integer.valueOf(OoooO(j)));
    }

    public static final <T> T o00Oo0(long j, @InterfaceC1993ka InterfaceC4248oo0OOOoO<? super Long, ? super Integer, ? super Integer, ? super Integer, ? super Integer, ? extends T> interfaceC4248oo0OOOoO) {
        C4897ooooo0.OooOOOo(interfaceC4248oo0OOOoO, "action");
        return interfaceC4248oo0OOOoO.OooooOO(Long.valueOf(Oooo0O0(j)), Integer.valueOf(OooOo0(j)), Integer.valueOf(OoooO0(j)), Integer.valueOf(o000oOoO(j)), Integer.valueOf(OoooO(j)));
    }

    public static final double o00Ooo(long j, @InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O) {
        C4897ooooo0.OooOOOo(enumC3670oOOo0O0O, "unit");
        if (j == OooOo0O) {
            return Double.POSITIVE_INFINITY;
        }
        if (j == OooOo0o) {
            return Double.NEGATIVE_INFINITY;
        }
        return C3672oOOo0OO0.OooO00o(OoooOo0(j), OoooOOO(j), enumC3670oOOo0O0O);
    }

    public static final int o00o0O(long j, @InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O) {
        C4897ooooo0.OooOOOo(enumC3670oOOo0O0O, "unit");
        return (int) C0555Ek.Oooo0OO(oo000o(j, enumC3670oOOo0O0O), -2147483648L, 2147483647L);
    }

    @InterfaceC1993ka
    public static final String o00ooo(long j) {
        StringBuilder sb = new StringBuilder();
        if (OooooOO(j)) {
            sb.append('-');
        }
        sb.append("PT");
        long jOooOOoo = OooOOoo(j);
        long jOooo0OO = Oooo0OO(jOooOOoo);
        int iOoooO0 = OoooO0(jOooOOoo);
        int iO000oOoO = o000oOoO(jOooOOoo);
        int iOoooO = OoooO(jOooOOoo);
        if (OooooO0(j)) {
            jOooo0OO = 9999999999999L;
        }
        boolean z = false;
        boolean z2 = jOooo0OO != 0;
        boolean z3 = (iO000oOoO == 0 && iOoooO == 0) ? false : true;
        if (iOoooO0 != 0 || (z3 && z2)) {
            z = true;
        }
        if (z2) {
            sb.append(jOooo0OO);
            sb.append('H');
        }
        if (z) {
            sb.append(iOoooO0);
            sb.append('M');
        }
        if (z3 || (!z2 && !z)) {
            OooO0oo(j, sb, iO000oOoO, iOoooO, 9, C3854oOoOOo0o.o00o0OoO, true);
        }
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    public static final long o0OOO0o(long j, @InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O) {
        C4897ooooo0.OooOOOo(enumC3670oOOo0O0O, "unit");
        EnumC3670oOOo0O0O enumC3670oOOo0O0OOoooOOO = OoooOOO(j);
        if (enumC3670oOOo0O0O.compareTo(enumC3670oOOo0O0OOoooOOO) <= 0 || OooooO0(j)) {
            return j;
        }
        return C3668oOOo0O0.o00Oo0(OoooOo0(j) - (OoooOo0(j) % C3672oOOo0OO0.OooO0O0(1L, enumC3670oOOo0O0O, enumC3670oOOo0O0OOoooOOO)), enumC3670oOOo0O0OOoooOOO);
    }

    public static final long o0Oo0oo(long j) {
        return C3668oOOo0O0.OooO(-OoooOo0(j), ((int) j) & 1);
    }

    public static final <T> T o0OoOo0(long j, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Long, ? super Integer, ? extends T> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        return interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(Oooo(j)), Integer.valueOf(OoooO(j)));
    }

    @InterfaceC1993ka
    public static String o0ooOO0(long j) {
        int i;
        int i2;
        int i3;
        String str;
        boolean z;
        if (j == 0) {
            return "0s";
        }
        if (j == OooOo0O) {
            return "Infinity";
        }
        if (j == OooOo0o) {
            return "-Infinity";
        }
        boolean zOooooOO = OooooOO(j);
        StringBuilder sb = new StringBuilder();
        if (zOooooOO) {
            sb.append('-');
        }
        long jOooOOoo = OooOOoo(j);
        long jOooo0O0 = Oooo0O0(jOooOOoo);
        int iOooOo0 = OooOo0(jOooOOoo);
        int iOoooO0 = OoooO0(jOooOOoo);
        int iO000oOoO = o000oOoO(jOooOOoo);
        int iOoooO = OoooO(jOooOOoo);
        int i4 = 0;
        boolean z2 = jOooo0O0 != 0;
        boolean z3 = iOooOo0 != 0;
        boolean z4 = iOoooO0 != 0;
        boolean z5 = (iO000oOoO == 0 && iOoooO == 0) ? false : true;
        if (z2) {
            sb.append(jOooo0O0);
            sb.append('d');
            i4 = 1;
        }
        if (z3 || (z2 && (z4 || z5))) {
            int i5 = i4 + 1;
            if (i4 > 0) {
                sb.append(' ');
            }
            sb.append(iOooOo0);
            sb.append('h');
            i4 = i5;
        }
        if (z4 || (z5 && (z3 || z2))) {
            int i6 = i4 + 1;
            if (i4 > 0) {
                sb.append(' ');
            }
            sb.append(iOoooO0);
            sb.append('m');
            i4 = i6;
        }
        if (z5) {
            int i7 = i4 + 1;
            if (i4 > 0) {
                sb.append(' ');
            }
            if (iO000oOoO != 0 || z2 || z3 || z4) {
                i = 9;
                i2 = iO000oOoO;
                i3 = iOoooO;
                str = "s";
                z = false;
            } else if (iOoooO >= 1000000) {
                i2 = iOoooO / 1000000;
                i3 = iOoooO % 1000000;
                str = "ms";
                z = false;
                i = 6;
            } else {
                if (iOoooO >= 1000) {
                    i2 = iOoooO / 1000;
                    i3 = iOoooO % 1000;
                    str = "us";
                    z = false;
                    i = 3;
                } else {
                    sb.append(iOoooO);
                    sb.append("ns");
                }
                i4 = i7;
            }
            OooO0oo(j, sb, i2, i3, i, str, z);
            i4 = i7;
        }
        if (zOooooOO && i4 > 1) {
            sb.insert(1, '(').append(')');
        }
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC1993ka
    public static final String o0ooOOo(long j, @InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O, int i) {
        C4897ooooo0.OooOOOo(enumC3670oOOo0O0O, "unit");
        if (i < 0) {
            throw new IllegalArgumentException(("decimals must be not negative, but was " + i).toString());
        }
        double dO00Ooo = o00Ooo(j, enumC3670oOOo0O0O);
        if (Double.isInfinite(dO00Ooo)) {
            return String.valueOf(dO00Ooo);
        }
        return C3669oOOo0O00.OooO0O0(dO00Ooo, C0555Ek.OooOoo0(i, 12)) + C3671oOOo0OO.OooO0oo(enumC3670oOOo0O0O);
    }

    public static /* synthetic */ String o0ooOoO(long j, EnumC3670oOOo0O0O enumC3670oOOo0O0O, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return o0ooOOo(j, enumC3670oOOo0O0O, i);
    }

    public static final long oo000o(long j, @InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O) {
        C4897ooooo0.OooOOOo(enumC3670oOOo0O0O, "unit");
        if (j == OooOo0O) {
            return Long.MAX_VALUE;
        }
        if (j == OooOo0o) {
            return Long.MIN_VALUE;
        }
        return C3672oOOo0OO0.OooO0O0(OoooOo0(j), OoooOOO(j), enumC3670oOOo0O0O);
    }

    public static final <T> T ooOO(long j, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Long, ? super Integer, ? super Integer, ? extends T> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "action");
        return interfaceC4245oo0OOO00.OooOo0o(Long.valueOf(Oooo0oO(j)), Integer.valueOf(o000oOoO(j)), Integer.valueOf(OoooO(j)));
    }

    public int OooOO0O(long j) {
        return OooOO0o(this.OooOOoo, j);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(C3664oOOo00o0 c3664oOOo00o0) {
        return OooOO0O(c3664oOOo00o0.o0OO00O());
    }

    public boolean equals(Object obj) {
        return OooOOo0(this.OooOOoo, obj);
    }

    public int hashCode() {
        return OoooOoO(this.OooOOoo);
    }

    public final /* synthetic */ long o0OO00O() {
        return this.OooOOoo;
    }

    @InterfaceC1993ka
    public String toString() {
        return o0ooOO0(this.OooOOoo);
    }

    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use inWholeHours property instead or convert toDouble(HOURS) if a double value is required.", replaceWith = @InterfaceC0661Il(expression = "toDouble(DurationUnit.HOURS)", imports = {}))
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void OooOo() {
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooOo00() {
    }

    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use inWholeDays property instead or convert toDouble(DAYS) if a double value is required.", replaceWith = @InterfaceC0661Il(expression = "toDouble(DurationUnit.DAYS)", imports = {}))
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void OooOo0O() {
    }

    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use inWholeMicroseconds property instead or convert toDouble(MICROSECONDS) if a double value is required.", replaceWith = @InterfaceC0661Il(expression = "toDouble(DurationUnit.MICROSECONDS)", imports = {}))
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void OooOoO() {
    }

    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use inWholeMilliseconds property instead or convert toDouble(MILLISECONDS) if a double value is required.", replaceWith = @InterfaceC0661Il(expression = "toDouble(DurationUnit.MILLISECONDS)", imports = {}))
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void OooOoo0() {
    }

    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use inWholeMinutes property instead or convert toDouble(MINUTES) if a double value is required.", replaceWith = @InterfaceC0661Il(expression = "toDouble(DurationUnit.MINUTES)", imports = {}))
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void OooOooO() {
    }

    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use inWholeNanoseconds property instead or convert toDouble(NANOSECONDS) if a double value is required.", replaceWith = @InterfaceC0661Il(expression = "toDouble(DurationUnit.NANOSECONDS)", imports = {}))
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void Oooo000() {
    }

    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use inWholeSeconds property instead or convert toDouble(SECONDS) if a double value is required.", replaceWith = @InterfaceC0661Il(expression = "toDouble(DurationUnit.SECONDS)", imports = {}))
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void Oooo00o() {
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OoooO00() {
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OoooO0O() {
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OoooOO0() {
    }
}
