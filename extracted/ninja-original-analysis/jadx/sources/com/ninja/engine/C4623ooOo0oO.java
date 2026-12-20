package com.ninja.engine;

import java.io.Serializable;

/* JADX INFO: renamed from: com.ninja.engine.ooOo0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4623ooOo0oO<T> implements O00O0O0<T>, Serializable {
    public final T OooOOoo;

    public C4623ooOo0oO(T t) {
        this.OooOOoo = t;
    }

    @Override // com.ninja.engine.O00O0O0
    public boolean OooO00o() {
        return true;
    }

    @Override // com.ninja.engine.O00O0O0
    public T getValue() {
        return this.OooOOoo;
    }

    @InterfaceC1993ka
    public String toString() {
        return String.valueOf(getValue());
    }
}
