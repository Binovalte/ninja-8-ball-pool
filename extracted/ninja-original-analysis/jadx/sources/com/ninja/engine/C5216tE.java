package com.ninja.engine;

import java.io.Serializable;

/* JADX INFO: renamed from: com.ninja.engine.tE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5216tE<T> implements O00O0O0<T>, Serializable {

    @InterfaceC0687Ja
    public InterfaceC4236oo0OO00o<? extends T> OooOOoo;

    @InterfaceC0687Ja
    public Object OooOo00;

    public C5216tE(@InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "initializer");
        this.OooOOoo = interfaceC4236oo0OO00o;
        this.OooOo00 = ED.OooO00o;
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
        if (this.OooOo00 == ED.OooO00o) {
            InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o = this.OooOOoo;
            C4897ooooo0.OooOOO0(interfaceC4236oo0OO00o);
            this.OooOo00 = interfaceC4236oo0OO00o.OooOO0O();
            this.OooOOoo = null;
        }
        return (T) this.OooOo00;
    }

    @InterfaceC1993ka
    public String toString() {
        return OooO00o() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
