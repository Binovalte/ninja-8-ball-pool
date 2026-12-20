package com.ninja.engine;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.o0o00oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2904o0o00oo extends C3790oOo00Oo0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater OooO0OO = AtomicIntegerFieldUpdater.newUpdater(C2904o0o00oo.class, "_resumed");

    @InterfaceC1993ka
    private volatile /* synthetic */ int _resumed;

    public C2904o0o00oo(@InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO, @InterfaceC0687Ja Throwable th, boolean z) {
        if (th == null) {
            th = new CancellationException("Continuation " + interfaceC3787oOo00OOO + " was cancelled normally");
        }
        super(th, z);
        this._resumed = 0;
    }

    public final boolean OooO0OO() {
        return OooO0OO.compareAndSet(this, 0, 1);
    }
}
