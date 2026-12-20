package com.ninja.engine;

import java.util.Map;
import java.util.Map.Entry;

/* JADX INFO: renamed from: com.ninja.engine.Oooo000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0896Oooo000<E extends Map.Entry<? extends K, ? extends V>, K, V> extends AbstractC0899Oooo0O0<E> {
    public final boolean OooO0O0(@InterfaceC1993ka E e) {
        C4897ooooo0.OooOOOo(e, "element");
        return OooO0OO(e);
    }

    public abstract boolean OooO0OO(@InterfaceC1993ka Map.Entry<? extends K, ? extends V> entry);

    public /* bridge */ boolean OooO0o0(Map.Entry<?, ?> entry) {
        return super.remove(entry);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return OooO0O0((Map.Entry) obj);
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof Map.Entry) {
            return OooO0o0((Map.Entry) obj);
        }
        return false;
    }
}
