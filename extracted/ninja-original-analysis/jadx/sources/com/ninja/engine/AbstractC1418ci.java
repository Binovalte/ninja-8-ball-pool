package com.ninja.engine;

import android.os.Bundle;
import android.os.CancellationSignal;
import com.ninja.engine.AbstractC1418ci;

/* JADX INFO: renamed from: com.ninja.engine.ci, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(api = 35)
public abstract class AbstractC1418ci<T extends AbstractC1418ci<T>> {

    @InterfaceC0687Ja
    public String OooO00o;

    @InterfaceC0687Ja
    public CancellationSignal OooO0O0;

    @InterfaceC1993ka
    public final C1356bi OooO00o() {
        return new C1356bi(OooO0OO(), OooO0O0(), this.OooO00o, this.OooO0O0);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.SUBCLASSES})
    @InterfaceC1993ka
    public abstract Bundle OooO0O0();

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.SUBCLASSES})
    public abstract int OooO0OO();

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.SUBCLASSES})
    @InterfaceC1993ka
    public abstract T OooO0Oo();

    @InterfaceC1993ka
    public final T OooO0o(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "tag");
        this.OooO00o = str;
        return (T) OooO0Oo();
    }

    @InterfaceC1993ka
    public final T OooO0o0(@InterfaceC1993ka CancellationSignal cancellationSignal) {
        C4897ooooo0.OooOOOo(cancellationSignal, "cancellationSignal");
        this.OooO0O0 = cancellationSignal;
        return (T) OooO0Oo();
    }
}
