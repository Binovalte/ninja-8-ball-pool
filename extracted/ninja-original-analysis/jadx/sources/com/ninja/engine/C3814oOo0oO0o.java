package com.ninja.engine;

import java.io.Serializable;
import java.lang.Enum;

/* JADX INFO: renamed from: com.ninja.engine.oOo0oO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.8")
public final class C3814oOo0oO0o<T extends Enum<T>> extends AbstractC0888OooOoo<T> implements InterfaceC3804oOo0O000<T>, Serializable {

    @InterfaceC1993ka
    public final T[] OooOo0;

    public C3814oOo0oO0o(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "entries");
        this.OooOo0 = tArr;
    }

    @Override // com.ninja.engine.AbstractC0888OooOoo, com.ninja.engine.AbstractC0883OooOo0O
    public int OooO00o() {
        return this.OooOo0.length;
    }

    public boolean OooO0O0(@InterfaceC1993ka T t) {
        C4897ooooo0.OooOOOo(t, "element");
        return ((Enum) C2585o0O000o.o0oooO0(this.OooOo0, t.ordinal())) == t;
    }

    @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public T get(int i) {
        AbstractC0888OooOoo.OooOOoo.OooO0O0(i, this.OooOo0.length);
        return this.OooOo0[i];
    }

    public int OooO0o0(@InterfaceC1993ka T t) {
        C4897ooooo0.OooOOOo(t, "element");
        int iOrdinal = t.ordinal();
        if (((Enum) C2585o0O000o.o0oooO0(this.OooOo0, iOrdinal)) == t) {
            return iOrdinal;
        }
        return -1;
    }

    public int OooO0oO(@InterfaceC1993ka T t) {
        C4897ooooo0.OooOOOo(t, "element");
        return indexOf(t);
    }

    public final Object OooO0oo() {
        return new C3806oOo0O00o(this.OooOo0);
    }

    @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return OooO0O0((Enum) obj);
        }
        return false;
    }

    @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return OooO0o0((Enum) obj);
        }
        return -1;
    }

    @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return OooO0oO((Enum) obj);
        }
        return -1;
    }
}
