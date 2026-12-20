package com.ninja.engine;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* JADX INFO: renamed from: com.ninja.engine.oo0OoOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4564ooOOOooo
public final class C4285oo0OoOoo implements GenericArrayType, XB {

    @InterfaceC1993ka
    public final Type OooOOoo;

    public C4285oo0OoOoo(@InterfaceC1993ka Type type) {
        C4897ooooo0.OooOOOo(type, "elementType");
        this.OooOOoo = type;
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        return (obj instanceof GenericArrayType) && C4897ooooo0.OooO0oO(getGenericComponentType(), ((GenericArrayType) obj).getGenericComponentType());
    }

    @Override // java.lang.reflect.GenericArrayType
    @InterfaceC1993ka
    public Type getGenericComponentType() {
        return this.OooOOoo;
    }

    @Override // java.lang.reflect.Type, com.ninja.engine.XB
    @InterfaceC1993ka
    public String getTypeName() {
        return JC.OooOO0(this.OooOOoo) + "[]";
    }

    public int hashCode() {
        return getGenericComponentType().hashCode();
    }

    @InterfaceC1993ka
    public String toString() {
        return getTypeName();
    }
}
