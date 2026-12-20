package com.ninja.engine;

import androidx.lifecycle.C0269OooOOo;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.k8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1955k8<K, V> implements Map.Entry<K, V>, InterfaceC4861oooo0oo0.OooO00o {

    @InterfaceC1993ka
    public final Object[] OooOOoo;
    public final int OooOo0;

    @InterfaceC1993ka
    public final Object[] OooOo00;

    public C1955k8(@InterfaceC1993ka Object[] objArr, @InterfaceC1993ka Object[] objArr2, int i) {
        C4897ooooo0.OooOOOo(objArr, C0269OooOOo.OooO0oo);
        C4897ooooo0.OooOOOo(objArr2, C0269OooOOo.OooO0oO);
        this.OooOOoo = objArr;
        this.OooOo00 = objArr2;
        this.OooOo0 = i;
    }

    public final int OooO00o() {
        return this.OooOo0;
    }

    @InterfaceC1993ka
    public final Object[] OooO0OO() {
        return this.OooOOoo;
    }

    @InterfaceC1993ka
    public final Object[] OooO0oO() {
        return this.OooOo00;
    }

    @Override // java.util.Map.Entry
    public K getKey() {
        return (K) this.OooOOoo[this.OooOo0];
    }

    @Override // java.util.Map.Entry
    public V getValue() {
        return (V) this.OooOo00[this.OooOo0];
    }

    @Override // java.util.Map.Entry
    public V setValue(V v) {
        Object[] objArr = this.OooOo00;
        int i = this.OooOo0;
        V v2 = (V) objArr[i];
        objArr[i] = v;
        return v2;
    }

    public static /* synthetic */ void OooO0O0() {
    }

    public static /* synthetic */ void OooO0o0() {
    }
}
