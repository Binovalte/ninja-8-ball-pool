package com.ninja.engine;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nTypesJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/WildcardTypeImpl\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,230:1\n26#2:231\n*S KotlinDebug\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/WildcardTypeImpl\n*L\n163#1:231\n*E\n"})
@InterfaceC4564ooOOOooo
public final class FI implements WildcardType, XB {

    @InterfaceC1993ka
    public static final OooO00o OooOo0 = new OooO00o(null);

    @InterfaceC1993ka
    public static final FI OooOo0O = new FI(null, null);

    @InterfaceC0687Ja
    public final Type OooOOoo;

    @InterfaceC0687Ja
    public final Type OooOo00;

    public static final class OooO00o {
        public OooO00o() {
        }

        @InterfaceC1993ka
        public final FI OooO00o() {
            return FI.OooOo0O;
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public FI(@InterfaceC0687Ja Type type, @InterfaceC0687Ja Type type2) {
        this.OooOOoo = type;
        this.OooOo00 = type2;
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) obj;
            if (Arrays.equals(getUpperBounds(), wildcardType.getUpperBounds()) && Arrays.equals(getLowerBounds(), wildcardType.getLowerBounds())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.WildcardType
    @InterfaceC1993ka
    public Type[] getLowerBounds() {
        Type type = this.OooOo00;
        return type == null ? new Type[0] : new Type[]{type};
    }

    @Override // java.lang.reflect.Type, com.ninja.engine.XB
    @InterfaceC1993ka
    public String getTypeName() {
        StringBuilder sb;
        Type type;
        if (this.OooOo00 != null) {
            sb = new StringBuilder();
            sb.append("? super ");
            type = this.OooOo00;
        } else {
            Type type2 = this.OooOOoo;
            if (type2 == null || C4897ooooo0.OooO0oO(type2, Object.class)) {
                return "?";
            }
            sb = new StringBuilder();
            sb.append("? extends ");
            type = this.OooOOoo;
        }
        sb.append(JC.OooOO0(type));
        return sb.toString();
    }

    @Override // java.lang.reflect.WildcardType
    @InterfaceC1993ka
    public Type[] getUpperBounds() {
        Type type = this.OooOOoo;
        if (type == null) {
            type = Object.class;
        }
        return new Type[]{type};
    }

    public int hashCode() {
        return Arrays.hashCode(getUpperBounds()) ^ Arrays.hashCode(getLowerBounds());
    }

    @InterfaceC1993ka
    public String toString() {
        return getTypeName();
    }
}
