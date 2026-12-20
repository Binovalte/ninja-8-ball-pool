package com.ninja.engine;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.pd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nTypesJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/ParameterizedTypeImpl\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,230:1\n37#2,2:231\n*S KotlinDebug\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/ParameterizedTypeImpl\n*L\n190#1:231,2\n*E\n"})
@InterfaceC4564ooOOOooo
public final class C4969pd implements ParameterizedType, XB {

    @InterfaceC1993ka
    public final Class<?> OooOOoo;

    @InterfaceC1993ka
    public final Type[] OooOo0;

    @InterfaceC0687Ja
    public final Type OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.pd$OooO00o */
    public /* synthetic */ class OooO00o extends C4260oo0OOooo implements InterfaceC4234oo0OO00<Type, String> {
        public static final OooO00o OooOoo0 = new OooO00o();

        public OooO00o() {
            super(1, JC.class, "typeToString", "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;", 1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: o000OOo, reason: merged with bridge method [inline-methods] */
        public final String OooOoO(@InterfaceC1993ka Type type) {
            C4897ooooo0.OooOOOo(type, "p0");
            return JC.OooOO0(type);
        }
    }

    public C4969pd(@InterfaceC1993ka Class<?> cls, @InterfaceC0687Ja Type type, @InterfaceC1993ka List<? extends Type> list) {
        C4897ooooo0.OooOOOo(cls, "rawType");
        C4897ooooo0.OooOOOo(list, "typeArguments");
        this.OooOOoo = cls;
        this.OooOo00 = type;
        this.OooOo0 = (Type[]) list.toArray(new Type[0]);
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) obj;
            if (C4897ooooo0.OooO0oO(this.OooOOoo, parameterizedType.getRawType()) && C4897ooooo0.OooO0oO(this.OooOo00, parameterizedType.getOwnerType()) && Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.ParameterizedType
    @InterfaceC1993ka
    public Type[] getActualTypeArguments() {
        return this.OooOo0;
    }

    @Override // java.lang.reflect.ParameterizedType
    @InterfaceC0687Ja
    public Type getOwnerType() {
        return this.OooOo00;
    }

    @Override // java.lang.reflect.ParameterizedType
    @InterfaceC1993ka
    public Type getRawType() {
        return this.OooOOoo;
    }

    @Override // java.lang.reflect.Type, com.ninja.engine.XB
    @InterfaceC1993ka
    public String getTypeName() throws IOException {
        String strOooOO0;
        StringBuilder sb = new StringBuilder();
        Type type = this.OooOo00;
        if (type != null) {
            sb.append(JC.OooOO0(type));
            sb.append("$");
            strOooOO0 = this.OooOOoo.getSimpleName();
        } else {
            strOooOO0 = JC.OooOO0(this.OooOOoo);
        }
        sb.append(strOooOO0);
        Type[] typeArr = this.OooOo0;
        if (!(typeArr.length == 0)) {
            C2585o0O000o.oOOoOOO0(typeArr, sb, (null & 2) != 0 ? ", " : null, (null & 4) != 0 ? "" : "<", (null & 8) == 0 ? ">" : "", (null & 16) != 0 ? -1 : 0, (null & 32) != 0 ? "..." : null, (null & 64) != 0 ? null : OooO00o.OooOoo0);
        }
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    public int hashCode() {
        int iHashCode = this.OooOOoo.hashCode();
        Type type = this.OooOo00;
        return (iHashCode ^ (type != null ? type.hashCode() : 0)) ^ Arrays.hashCode(getActualTypeArguments());
    }

    @InterfaceC1993ka
    public String toString() {
        return getTypeName();
    }
}
