package com.ninja.engine;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class Jz extends CancellationException implements InterfaceC3315oO0OOoO<Jz> {

    @InterfaceC0687Ja
    @InterfaceC4816oooOoo0
    public final transient InterfaceC4709oooO OooOOoo;

    public Jz(@InterfaceC1993ka String str) {
        this(str, null);
    }

    @Override // com.ninja.engine.InterfaceC3315oO0OOoO
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public Jz OooO00o() {
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        Jz jz = new Jz(message, this.OooOOoo);
        jz.initCause(this);
        return jz;
    }

    public Jz(@InterfaceC1993ka String str, @InterfaceC0687Ja InterfaceC4709oooO interfaceC4709oooO) {
        super(str);
        this.OooOOoo = interfaceC4709oooO;
    }
}
