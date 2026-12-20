package com.ninja.engine;

import java.io.Serializable;

/* JADX INFO: renamed from: com.ninja.engine.gx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1718gx<T> implements O00O0O0<T>, Serializable {

    @InterfaceC0687Ja
    public InterfaceC4236oo0OO00o<? extends T> OooOOoo;

    @InterfaceC1993ka
    public final Object OooOo0;

    @InterfaceC0687Ja
    public volatile Object OooOo00;

    public C1718gx(@InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o, @InterfaceC0687Ja Object obj) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "initializer");
        this.OooOOoo = interfaceC4236oo0OO00o;
        this.OooOo00 = ED.OooO00o;
        this.OooOo0 = obj == null ? this : obj;
    }

    private final Object OooO0O0() {
        return new C4623ooOo0oO(getValue());
    }

    @Override // com.ninja.engine.O00O0O0
    public boolean OooO00o() {
        return this.OooOo00 != ED.OooO00o;
    }

    @Override // com.ninja.engine.O00O0O0
    public T getValue() {
        T tOooOO0O;
        T t = (T) this.OooOo00;
        ED ed = ED.OooO00o;
        if (t != ed) {
            return t;
        }
        synchronized (this.OooOo0) {
            tOooOO0O = (T) this.OooOo00;
            if (tOooOO0O == ed) {
                InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o = this.OooOOoo;
                C4897ooooo0.OooOOO0(interfaceC4236oo0OO00o);
                tOooOO0O = interfaceC4236oo0OO00o.OooOO0O();
                this.OooOo00 = tOooOO0O;
                this.OooOOoo = null;
            }
        }
        return tOooOO0O;
    }

    @InterfaceC1993ka
    public String toString() {
        return OooO00o() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ C1718gx(InterfaceC4236oo0OO00o interfaceC4236oo0OO00o, Object obj, int i, C3469oOO000oo c3469oOO000oo) {
        this(interfaceC4236oo0OO00o, (i & 2) != 0 ? null : obj);
    }
}
