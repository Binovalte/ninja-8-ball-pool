package com.ninja.engine;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class C<V> {

    @InterfaceC0711Ka
    public final V OooO00o;

    @InterfaceC0711Ka
    public final Throwable OooO0O0;

    public C(V v) {
        this.OooO00o = v;
        this.OooO0O0 = null;
    }

    @InterfaceC0711Ka
    public Throwable OooO00o() {
        return this.OooO0O0;
    }

    @InterfaceC0711Ka
    public V OooO0O0() {
        return this.OooO00o;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c = (C) obj;
        if (OooO0O0() != null && OooO0O0().equals(c.OooO0O0())) {
            return true;
        }
        if (OooO00o() == null || c.OooO00o() == null) {
            return false;
        }
        return OooO00o().toString().equals(OooO00o().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{OooO0O0(), OooO00o()});
    }

    public C(Throwable th) {
        this.OooO0O0 = th;
        this.OooO00o = null;
    }
}
