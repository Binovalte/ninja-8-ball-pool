package com.ninja.engine;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.o0oo000O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3029o0oo000O extends CancellationException {
    public C3029o0oo000O() {
        super("Child of the scoped flow was cancelled");
    }

    @Override // java.lang.Throwable
    @InterfaceC1993ka
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
