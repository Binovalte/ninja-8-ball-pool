package com.ninja.engine;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.oOOooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3755oOOooo0 implements Map, Serializable, InterfaceC4855oooo0o0o {

    @InterfaceC1993ka
    public static final C3755oOOooo0 OooOOoo = new C3755oOOooo0();
    public static final long OooOo00 = 8246714829545688274L;

    private final Object OooOO0() {
        return OooOOoo;
    }

    public Void OooO(Object obj, Void r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean OooO00o(@InterfaceC1993ka Void r2) {
        C4897ooooo0.OooOOOo(r2, "value");
        return false;
    }

    @Override // java.util.Map
    @InterfaceC0687Ja
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public Void get(@InterfaceC0687Ja Object obj) {
        return null;
    }

    @InterfaceC1993ka
    public Set<Map.Entry> OooO0OO() {
        return C3759oOOoooO0.OooOOoo;
    }

    @InterfaceC1993ka
    public Set<Object> OooO0o0() {
        return C3759oOOoooO0.OooOOoo;
    }

    public int OooO0oO() {
        return 0;
    }

    @InterfaceC1993ka
    public Collection OooO0oo() {
        return C3756oOOooo00.OooOOoo;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
    public Void remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean containsKey(@InterfaceC0687Ja Object obj) {
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof Void) {
            return OooO00o((Void) obj);
        }
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry> entrySet() {
        return OooO0OO();
    }

    @Override // java.util.Map
    public boolean equals(@InterfaceC0687Ja Object obj) {
        return (obj instanceof Map) && ((Map) obj).isEmpty();
    }

    @Override // java.util.Map
    public int hashCode() {
        return 0;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return true;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Object> keySet() {
        return OooO0o0();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return OooO0oO();
    }

    @InterfaceC1993ka
    public String toString() {
        return "{}";
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return OooO0oo();
    }
}
