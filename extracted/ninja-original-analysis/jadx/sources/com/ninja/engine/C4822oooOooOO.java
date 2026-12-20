package com.ninja.engine;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.oooOooOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4822oooOooOO extends CancellationException implements InterfaceC3315oO0OOoO<C4822oooOooOO> {

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final transient InterfaceC4709oooO OooOOoo;

    public C4822oooOooOO(@InterfaceC1993ka String str, @InterfaceC0687Ja Throwable th, @InterfaceC1993ka InterfaceC4709oooO interfaceC4709oooO) {
        super(str);
        this.OooOOoo = interfaceC4709oooO;
        if (th != null) {
            initCause(th);
        }
    }

    @Override // com.ninja.engine.InterfaceC3315oO0OOoO
    @InterfaceC0687Ja
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public C4822oooOooOO OooO00o() {
        return null;
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj != this) {
            if (obj instanceof C4822oooOooOO) {
                C4822oooOooOO c4822oooOooOO = (C4822oooOooOO) obj;
                if (!C4897ooooo0.OooO0oO(c4822oooOooOO.getMessage(), getMessage()) || !C4897ooooo0.OooO0oO(c4822oooOooOO.OooOOoo, this.OooOOoo) || !C4897ooooo0.OooO0oO(c4822oooOooOO.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    @InterfaceC1993ka
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        C4897ooooo0.OooOOO0(message);
        int iHashCode = ((message.hashCode() * 31) + this.OooOOoo.hashCode()) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    @InterfaceC1993ka
    public String toString() {
        return super.toString() + "; job=" + this.OooOOoo;
    }
}
