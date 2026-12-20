package com.ninja.engine;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.o0o00oOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nCancellationException.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancellationException.kt\nkotlin/coroutines/cancellation/CancellationExceptionKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,22:1\n1#2:23\n*E\n"})
public final class C2903o0o00oOo {
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final CancellationException OooO00o(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final CancellationException OooO0O0(Throwable th) {
        CancellationException cancellationException = new CancellationException(th != null ? th.toString() : null);
        cancellationException.initCause(th);
        return cancellationException;
    }

    @InterfaceC5048qt(version = "1.4")
    public static /* synthetic */ void OooO0OO() {
    }
}
