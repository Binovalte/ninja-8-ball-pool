package com.ninja.engine;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.o0O0oooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2684o0O0oooO<V, O> implements InterfaceC2377o00O0O0o<V, O> {
    public final List<O0<V>> OooO00o;

    public AbstractC2684o0O0oooO(V v) {
        this(Collections.singletonList(new O0(v)));
    }

    @Override // com.ninja.engine.InterfaceC2377o00O0O0o
    public List<O0<V>> OooO0O0() {
        return this.OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC2377o00O0O0o
    public boolean OooO0OO() {
        if (this.OooO00o.isEmpty()) {
            return true;
        }
        return this.OooO00o.size() == 1 && this.OooO00o.get(0).OooO0oo();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.OooO00o.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.OooO00o.toArray()));
        }
        return sb.toString();
    }

    public AbstractC2684o0O0oooO(List<O0<V>> list) {
        this.OooO00o = list;
    }
}
