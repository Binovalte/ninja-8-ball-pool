package com.ninja.engine;

import java.time.Duration;

/* JADX INFO: renamed from: com.ninja.engine.o00OO0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(26)
public final class C2412o00OO0o0 {

    @InterfaceC1993ka
    public static final C2412o00OO0o0 OooO00o = new C2412o00OO0o0();

    public final long OooO00o(@InterfaceC1993ka Duration duration) {
        C4897ooooo0.OooOOOo(duration, "timeout");
        return duration.toMillis();
    }
}
