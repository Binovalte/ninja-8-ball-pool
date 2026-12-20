package com.ninja.engine;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.OooOOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0873OooOOOo extends CancellationException {

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final transient InterfaceC4070oo000oo0<?> OooOOoo;

    public C0873OooOOOo(@InterfaceC1993ka InterfaceC4070oo000oo0<?> interfaceC4070oo000oo0) {
        super("Flow was aborted, no more elements needed");
        this.OooOOoo = interfaceC4070oo000oo0;
    }

    @Override // java.lang.Throwable
    @InterfaceC1993ka
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
