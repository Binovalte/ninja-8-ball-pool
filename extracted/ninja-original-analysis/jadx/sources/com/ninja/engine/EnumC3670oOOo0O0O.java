package com.ninja.engine;

import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.ninja.engine.oOOo0O0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.6")
@InterfaceC1610fI(markerClass = {InterfaceC3880oOoOoO0.class})
public enum EnumC3670oOOo0O0O {
    NANOSECONDS(TimeUnit.NANOSECONDS),
    MICROSECONDS(TimeUnit.MICROSECONDS),
    MILLISECONDS(TimeUnit.MILLISECONDS),
    SECONDS(TimeUnit.SECONDS),
    MINUTES(TimeUnit.MINUTES),
    HOURS(TimeUnit.HOURS),
    DAYS(TimeUnit.DAYS);

    public static final /* synthetic */ InterfaceC3804oOo0O000 OooOoo0 = C3805oOo0O00O.OooO0OO(OooO0OO());

    @InterfaceC1993ka
    public final TimeUnit OooOOoo;

    EnumC3670oOOo0O0O(TimeUnit timeUnit) {
        this.OooOOoo = timeUnit;
    }

    @InterfaceC1993ka
    public static InterfaceC3804oOo0O000<EnumC3670oOOo0O0O> OooO0Oo() {
        return OooOoo0;
    }

    @InterfaceC1993ka
    public final TimeUnit OooO0o0() {
        return this.OooOOoo;
    }
}
