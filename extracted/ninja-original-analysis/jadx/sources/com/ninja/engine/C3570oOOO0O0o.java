package com.ninja.engine;

import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.ninja.engine.oOOO0O0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3570oOOO0O0o implements oOOO0OO0 {

    @InterfaceC1993ka
    public final Future<?> OooOOoo;

    public C3570oOOO0O0o(@InterfaceC1993ka Future<?> future) {
        this.OooOOoo = future;
    }

    @Override // com.ninja.engine.oOOO0OO0
    public void OooO0Oo() {
        this.OooOOoo.cancel(false);
    }

    @InterfaceC1993ka
    public String toString() {
        return "DisposableFutureHandle[" + this.OooOOoo + ']';
    }
}
