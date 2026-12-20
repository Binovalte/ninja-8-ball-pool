package com.ninja.engine;

import android.os.OutcomeReceiver;
import java.lang.Throwable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.ninja.engine.oO0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(31)
public final class C3263oO0O<R, E extends Throwable> extends AtomicBoolean implements OutcomeReceiver<R, E> {

    @InterfaceC1993ka
    public final InterfaceC3787oOo00OOO<R> OooOOoo;

    /* JADX WARN: Multi-variable type inference failed */
    public C3263oO0O(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        super(false);
        this.OooOOoo = interfaceC3787oOo00OOO;
    }

    @Override // android.os.OutcomeReceiver
    public void onError(@InterfaceC1993ka E e) {
        if (compareAndSet(false, true)) {
            InterfaceC3787oOo00OOO<R> interfaceC3787oOo00OOO = this.OooOOoo;
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            interfaceC3787oOo00OOO.OooOo0O(C1241Zm.OooO0O0(C1301an.OooO00o(e)));
        }
    }

    @Override // android.os.OutcomeReceiver
    public void onResult(R r) {
        if (compareAndSet(false, true)) {
            InterfaceC3787oOo00OOO<R> interfaceC3787oOo00OOO = this.OooOOoo;
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            interfaceC3787oOo00OOO.OooOo0O(C1241Zm.OooO0O0(r));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    @InterfaceC1993ka
    public String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}
