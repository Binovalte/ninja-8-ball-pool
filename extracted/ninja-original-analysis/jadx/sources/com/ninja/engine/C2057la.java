package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.la, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2057la<T> implements InterfaceC0957Pk<Object, T> {

    @InterfaceC0687Ja
    public T OooO00o;

    @Override // com.ninja.engine.InterfaceC0957Pk, com.ninja.engine.InterfaceC0812Nk
    @InterfaceC1993ka
    public T OooO00o(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC4867ooooO00o<?> interfaceC4867ooooO00o) {
        C4897ooooo0.OooOOOo(interfaceC4867ooooO00o, "property");
        T t = this.OooO00o;
        if (t != null) {
            return t;
        }
        throw new IllegalStateException("Property " + interfaceC4867ooooO00o.getName() + " should be initialized before get.");
    }

    @Override // com.ninja.engine.InterfaceC0957Pk
    public void OooO0O0(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC4867ooooO00o<?> interfaceC4867ooooO00o, @InterfaceC1993ka T t) {
        C4897ooooo0.OooOOOo(interfaceC4867ooooO00o, "property");
        C4897ooooo0.OooOOOo(t, "value");
        this.OooO00o = t;
    }

    @InterfaceC1993ka
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("NotNullProperty(");
        if (this.OooO00o != null) {
            str = "value=" + this.OooO00o;
        } else {
            str = "value not initialized yet";
        }
        sb.append(str);
        sb.append(')');
        return sb.toString();
    }
}
