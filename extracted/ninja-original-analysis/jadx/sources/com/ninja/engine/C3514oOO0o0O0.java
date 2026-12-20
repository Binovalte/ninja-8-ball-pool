package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOO0o0O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3514oOO0o0O0 extends RuntimeException {

    @InterfaceC1993ka
    public final InterfaceC3333oO0OoO OooOOoo;

    public C3514oOO0o0O0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        this.OooOOoo = interfaceC3333oO0OoO;
    }

    @Override // java.lang.Throwable
    @InterfaceC1993ka
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    @InterfaceC1993ka
    public String getLocalizedMessage() {
        return this.OooOOoo.toString();
    }
}
