package com.ninja.engine;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.oOOO000o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3562oOOO000o<T> extends C0852Oo<T> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater OooOo0O = AtomicIntegerFieldUpdater.newUpdater(C3562oOOO000o.class, "_decision");

    @InterfaceC1993ka
    private volatile /* synthetic */ int _decision;

    public C3562oOOO000o(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        super(interfaceC3333oO0OoO, interfaceC3787oOo00OOO);
        this._decision = 0;
    }

    @Override // com.ninja.engine.C0852Oo, com.ninja.engine.C4779oooOOO0O
    public void OoooooO(@InterfaceC0687Ja Object obj) {
        o000OOO(obj);
    }

    @Override // com.ninja.engine.C0852Oo, com.ninja.engine.AbstractC0884OooOo0o
    public void o000OOO(@InterfaceC0687Ja Object obj) {
        if (o000OoOO()) {
            return;
        }
        C3558oOOO000.OooO0oO(C4711oooO00.OooO0o0(this.OooOo0), C3204oO00OOoo.OooO00o(obj, this.OooOo0), null, 2, null);
    }

    @InterfaceC0687Ja
    public final Object o000Oo() {
        if (o000OoOo()) {
            return C4721oooO00O0.OooOO0o();
        }
        Object objOooOOOO = C4782oooOOO0o.OooOOOO(o0000O0O());
        if (objOooOOOO instanceof C3790oOo00Oo0) {
            throw ((C3790oOo00Oo0) objOooOOOO).OooO00o;
        }
        return objOooOOOO;
    }

    public final boolean o000OoOO() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!OooOo0O.compareAndSet(this, 0, 2));
        return true;
    }

    public final boolean o000OoOo() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!OooOo0O.compareAndSet(this, 0, 1));
        return true;
    }
}
