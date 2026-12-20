package com.ninja.engine;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.ninja.engine.o00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2227o00<T> extends AtomicBoolean implements InterfaceC3798oOo00oO0<T> {

    @InterfaceC1993ka
    public final InterfaceC3787oOo00OOO<T> OooOOoo;

    /* JADX WARN: Multi-variable type inference failed */
    public C2227o00(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        super(false);
        this.OooOOoo = interfaceC3787oOo00OOO;
    }

    @Override // com.ninja.engine.InterfaceC3798oOo00oO0
    public void accept(T t) {
        if (compareAndSet(false, true)) {
            InterfaceC3787oOo00OOO<T> interfaceC3787oOo00OOO = this.OooOOoo;
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            interfaceC3787oOo00OOO.OooOo0O(C1241Zm.OooO0O0(t));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    @InterfaceC1993ka
    public String toString() {
        return "ContinuationConsumer(resultAccepted = " + get() + ')';
    }
}
