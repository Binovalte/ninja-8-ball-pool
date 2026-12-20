package com.ninja.engine;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.hz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1788hz implements InterfaceC4234oo0OO00<Throwable, C1736hE> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater OooOo0O = AtomicIntegerFieldUpdater.newUpdater(C1788hz.class, "_state");

    @InterfaceC1993ka
    public final InterfaceC4709oooO OooOOoo;

    @InterfaceC0687Ja
    public oOOO0OO0 OooOo0;

    @InterfaceC1993ka
    private volatile /* synthetic */ int _state = 0;
    public final Thread OooOo00 = Thread.currentThread();

    public C1788hz(@InterfaceC1993ka InterfaceC4709oooO interfaceC4709oooO) {
        this.OooOOoo = interfaceC4709oooO;
    }

    public final void OooO0OO() {
        while (true) {
            int i = this._state;
            if (i != 0) {
                if (i != 2) {
                    if (i == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        OooO0Oo(i);
                        throw new O000000O();
                    }
                }
            } else if (OooOo0O.compareAndSet(this, i, 1)) {
                oOOO0OO0 oooo0oo0 = this.OooOo0;
                if (oooo0oo0 != null) {
                    oooo0oo0.OooO0Oo();
                    return;
                }
                return;
            }
        }
    }

    public final Void OooO0Oo(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    public void OooO0o0(@InterfaceC0687Ja Throwable th) {
        int i;
        do {
            i = this._state;
            if (i != 0) {
                if (i == 1 || i == 2 || i == 3) {
                    return;
                }
                OooO0Oo(i);
                throw new O000000O();
            }
        } while (!OooOo0O.compareAndSet(this, i, 2));
        this.OooOo00.interrupt();
        this._state = 3;
    }

    public final void OooO0oO() {
        int i;
        this.OooOo0 = this.OooOOoo.Oooo0O0(true, true, this);
        do {
            i = this._state;
            if (i != 0) {
                if (i == 2 || i == 3) {
                    return;
                }
                OooO0Oo(i);
                throw new O000000O();
            }
        } while (!OooOo0O.compareAndSet(this, i, 0));
    }

    @Override // com.ninja.engine.InterfaceC4234oo0OO00
    public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
        OooO0o0(th);
        return C1736hE.OooO00o;
    }
}
