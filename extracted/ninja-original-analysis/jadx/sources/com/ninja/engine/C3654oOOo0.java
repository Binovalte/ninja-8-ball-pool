package com.ninja.engine;

import java.time.Duration;

/* JADX INFO: renamed from: com.ninja.engine.oOOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nDurationConversions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DurationConversions.kt\nkotlin/time/jdk8/DurationConversionsJDK8Kt\n+ 2 Duration.kt\nkotlin/time/Duration\n*L\n1#1,33:1\n731#2,2:34\n*S KotlinDebug\n*F\n+ 1 DurationConversions.kt\nkotlin/time/jdk8/DurationConversionsJDK8Kt\n*L\n33#1:34,2\n*E\n"})
@InterfaceC4821oooOooO0(name = "DurationConversionsJDK8Kt")
public final class C3654oOOo0 {
    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC3880oOoOoO0.class})
    @InterfaceC4629ooOoO0
    public static final Duration OooO00o(long j) {
        Duration durationOfSeconds = Duration.ofSeconds(C3664oOOo00o0.Oooo(j), C3664oOOo00o0.OoooO(j));
        C4897ooooo0.OooOOOO(durationOfSeconds, "toComponents-impl(...)");
        return durationOfSeconds;
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC3880oOoOoO0.class})
    @InterfaceC4629ooOoO0
    public static final long OooO0O0(Duration duration) {
        C4897ooooo0.OooOOOo(duration, "<this>");
        return C3664oOOo00o0.Oooooo(C3668oOOo0O0.o00Oo0(duration.getSeconds(), EnumC3670oOOo0O0O.SECONDS), C3668oOOo0O0.o00O0O(duration.getNano(), EnumC3670oOOo0O0O.NANOSECONDS));
    }
}
