package com.ninja.engine;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.oOoOOO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3842oOoOOO0o {
    @InterfaceC1993ka
    public static final CancellationException OooO00o(@InterfaceC0687Ja String str, @InterfaceC0687Ja Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    public static final void OooO0O0(@InterfaceC1993ka Throwable th, @InterfaceC1993ka Throwable th2) {
        C3844oOoOOOO0.OooO00o(th, th2);
    }
}
