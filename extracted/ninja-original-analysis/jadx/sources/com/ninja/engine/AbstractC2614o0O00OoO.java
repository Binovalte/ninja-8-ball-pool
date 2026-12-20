package com.ninja.engine;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.o0O00OoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4717oooO0000
public abstract class AbstractC2614o0O00OoO<T> extends AbstractC1995kc {
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooO00o = AtomicReferenceFieldUpdater.newUpdater(AbstractC2614o0O00OoO.class, Object.class, "_consensus");

    @InterfaceC1993ka
    private volatile /* synthetic */ Object _consensus = C2954o0oO0Ooo.OooO00o;

    @InterfaceC0687Ja
    public abstract Object OooO(T t);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.AbstractC1995kc
    @InterfaceC0687Ja
    public final Object OooO0OO(@InterfaceC0687Ja Object obj) {
        Object objOooO0o0 = this._consensus;
        if (objOooO0o0 == C2954o0oO0Ooo.OooO00o) {
            objOooO0o0 = OooO0o0(OooO(obj));
        }
        OooO0Oo(obj, objOooO0o0);
        return objOooO0o0;
    }

    public abstract void OooO0Oo(T t, @InterfaceC0687Ja Object obj);

    @InterfaceC0687Ja
    public final Object OooO0o() {
        return this._consensus;
    }

    @InterfaceC0687Ja
    public final Object OooO0o0(@InterfaceC0687Ja Object obj) {
        Object obj2 = this._consensus;
        Object obj3 = C2954o0oO0Ooo.OooO00o;
        if (obj2 != obj3) {
            return obj2;
        }
        return C0902Oooo0o.OooO00o(OooO00o, this, obj3, obj) ? obj : this._consensus;
    }

    public long OooO0oO() {
        return 0L;
    }

    public final boolean OooO0oo() {
        return this._consensus != C2954o0oO0Ooo.OooO00o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.AbstractC1995kc
    @InterfaceC1993ka
    public AbstractC2614o0O00OoO<?> OooO00o() {
        return this;
    }
}
