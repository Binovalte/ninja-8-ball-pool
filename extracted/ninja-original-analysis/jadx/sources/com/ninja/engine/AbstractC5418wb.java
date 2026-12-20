package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.wb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5418wb<V> implements InterfaceC0957Pk<Object, V> {
    public V OooO00o;

    public AbstractC5418wb(V v) {
        this.OooO00o = v;
    }

    @Override // com.ninja.engine.InterfaceC0957Pk, com.ninja.engine.InterfaceC0812Nk
    public V OooO00o(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC4867ooooO00o<?> interfaceC4867ooooO00o) {
        C4897ooooo0.OooOOOo(interfaceC4867ooooO00o, "property");
        return this.OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC0957Pk
    public void OooO0O0(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC4867ooooO00o<?> interfaceC4867ooooO00o, V v) {
        C4897ooooo0.OooOOOo(interfaceC4867ooooO00o, "property");
        V v2 = this.OooO00o;
        if (OooO0Oo(interfaceC4867ooooO00o, v2, v)) {
            this.OooO00o = v;
            OooO0OO(interfaceC4867ooooO00o, v2, v);
        }
    }

    public void OooO0OO(@InterfaceC1993ka InterfaceC4867ooooO00o<?> interfaceC4867ooooO00o, V v, V v2) {
        C4897ooooo0.OooOOOo(interfaceC4867ooooO00o, "property");
    }

    public boolean OooO0Oo(@InterfaceC1993ka InterfaceC4867ooooO00o<?> interfaceC4867ooooO00o, V v, V v2) {
        C4897ooooo0.OooOOOo(interfaceC4867ooooO00o, "property");
        return true;
    }

    @InterfaceC1993ka
    public String toString() {
        return "ObservableProperty(value=" + this.OooO00o + ')';
    }
}
