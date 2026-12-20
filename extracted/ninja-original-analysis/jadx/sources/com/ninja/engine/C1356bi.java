package com.ninja.engine;

import android.os.Bundle;
import android.os.CancellationSignal;

/* JADX INFO: renamed from: com.ninja.engine.bi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(api = 35)
public final class C1356bi {
    public final int OooO00o;

    @InterfaceC1993ka
    public final Bundle OooO0O0;

    @InterfaceC0687Ja
    public final String OooO0OO;

    @InterfaceC0687Ja
    public final CancellationSignal OooO0Oo;

    public C1356bi(int i, @InterfaceC1993ka Bundle bundle, @InterfaceC0687Ja String str, @InterfaceC0687Ja CancellationSignal cancellationSignal) {
        C4897ooooo0.OooOOOo(bundle, "params");
        this.OooO00o = i;
        this.OooO0O0 = bundle;
        this.OooO0OO = str;
        this.OooO0Oo = cancellationSignal;
    }

    @InterfaceC0687Ja
    public final CancellationSignal OooO00o() {
        return this.OooO0Oo;
    }

    @InterfaceC1993ka
    public final Bundle OooO0O0() {
        return this.OooO0O0;
    }

    public final int OooO0OO() {
        return this.OooO00o;
    }

    @InterfaceC0687Ja
    public final String OooO0Oo() {
        return this.OooO0OO;
    }
}
