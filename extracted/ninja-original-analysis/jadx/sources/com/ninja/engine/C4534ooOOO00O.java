package com.ninja.engine;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.ninja.engine.ooOOO00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(24)
public final class C4534ooOOO00O<T> extends AtomicBoolean implements Consumer<T> {

    @InterfaceC1993ka
    public final InterfaceC3787oOo00OOO<T> OooOOoo;

    /* JADX WARN: Multi-variable type inference failed */
    public C4534ooOOO00O(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        super(false);
        this.OooOOoo = interfaceC3787oOo00OOO;
    }

    @Override // java.util.function.Consumer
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
