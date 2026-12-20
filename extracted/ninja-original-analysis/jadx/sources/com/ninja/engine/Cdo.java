package com.ninja.engine;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.do, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public final class Cdo<T> implements O00O0O0<T>, Serializable {

    @InterfaceC1993ka
    public static final OooO00o OooOo0O = new OooO00o(null);
    public static final AtomicReferenceFieldUpdater<Cdo<?>, Object> OooOo0o = AtomicReferenceFieldUpdater.newUpdater(Cdo.class, Object.class, "OooOo00");

    @InterfaceC0687Ja
    public volatile InterfaceC4236oo0OO00o<? extends T> OooOOoo;

    @InterfaceC1993ka
    public final Object OooOo0;

    @InterfaceC0687Ja
    public volatile Object OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.do$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public Cdo(@InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "initializer");
        this.OooOOoo = interfaceC4236oo0OO00o;
        ED ed = ED.OooO00o;
        this.OooOo00 = ed;
        this.OooOo0 = ed;
    }

    @Override // com.ninja.engine.O00O0O0
    public boolean OooO00o() {
        return this.OooOo00 != ED.OooO00o;
    }

    public final Object OooO0O0() {
        return new C4623ooOo0oO(getValue());
    }

    @Override // com.ninja.engine.O00O0O0
    public T getValue() {
        T t = (T) this.OooOo00;
        ED ed = ED.OooO00o;
        if (t != ed) {
            return t;
        }
        InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o = this.OooOOoo;
        if (interfaceC4236oo0OO00o != null) {
            T tOooOO0O = interfaceC4236oo0OO00o.OooOO0O();
            if (C0902Oooo0o.OooO00o(OooOo0o, this, ed, tOooOO0O)) {
                this.OooOOoo = null;
                return tOooOO0O;
            }
        }
        return (T) this.OooOo00;
    }

    @InterfaceC1993ka
    public String toString() {
        return OooO00o() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
