package com.ninja.engine;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.cC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1391cC<T> {
    public final Class<? super T> OooO00o;
    public final Type OooO0O0;
    public final int OooO0OO;

    public C1391cC() {
        Type typeOooO0oO = OooO0oO(getClass());
        this.OooO0O0 = typeOooO0oO;
        this.OooO00o = (Class<? super T>) C0860OooO0O0.OooOO0O(typeOooO0oO);
        this.OooO0OO = typeOooO0oO.hashCode();
    }

    public static AssertionError OooO00o(Type type, Class<?>... clsArr) {
        StringBuilder sb = new StringBuilder("Unexpected type. Expected one of: ");
        for (Class<?> cls : clsArr) {
            sb.append(cls.getName());
            sb.append(", ");
        }
        sb.append("but got: ");
        sb.append(type.getClass().getName());
        sb.append(", for type token: ");
        sb.append(type.toString());
        sb.append('.');
        return new AssertionError(sb.toString());
    }

    public static <T> C1391cC<T> OooO0O0(Class<T> cls) {
        return new C1391cC<>(cls);
    }

    public static C1391cC<?> OooO0OO(Type type) {
        return new C1391cC<>(type);
    }

    public static C1391cC<?> OooO0Oo(Type type) {
        return new C1391cC<>(C0860OooO0O0.OooO00o(type));
    }

    public static C1391cC<?> OooO0o0(Type type, Type... typeArr) {
        return new C1391cC<>(C0860OooO0O0.OooOOOO(null, type, typeArr));
    }

    public static Type OooO0oO(Class<?> cls) {
        Type genericSuperclass = cls.getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw new RuntimeException("Missing type parameter.");
        }
        return C0860OooO0O0.OooO0O0(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static boolean OooOO0o(Type type, GenericArrayType genericArrayType) {
        Type genericComponentType = genericArrayType.getGenericComponentType();
        if (!(genericComponentType instanceof ParameterizedType)) {
            return true;
        }
        if (type instanceof GenericArrayType) {
            type = ((GenericArrayType) type).getGenericComponentType();
        } else if (type instanceof Class) {
            type = (Class) type;
            while (type.isArray()) {
                type = type.getComponentType();
            }
        }
        return OooOOO0(type, (ParameterizedType) genericComponentType, new HashMap());
    }

    public static boolean OooOOO(Type type, Type type2, Map<String, Type> map) {
        return type2.equals(type) || ((type instanceof TypeVariable) && type2.equals(map.get(((TypeVariable) type).getName())));
    }

    public static boolean OooOOO0(Type type, ParameterizedType parameterizedType, Map<String, Type> map) {
        if (type == null) {
            return false;
        }
        if (parameterizedType.equals(type)) {
            return true;
        }
        Class<?> clsOooOO0O = C0860OooO0O0.OooOO0O(type);
        ParameterizedType parameterizedType2 = type instanceof ParameterizedType ? (ParameterizedType) type : null;
        if (parameterizedType2 != null) {
            Type[] actualTypeArguments = parameterizedType2.getActualTypeArguments();
            TypeVariable<Class<?>>[] typeParameters = clsOooOO0O.getTypeParameters();
            for (int i = 0; i < actualTypeArguments.length; i++) {
                Type type2 = actualTypeArguments[i];
                TypeVariable<Class<?>> typeVariable = typeParameters[i];
                while (type2 instanceof TypeVariable) {
                    type2 = map.get(((TypeVariable) type2).getName());
                }
                map.put(typeVariable.getName(), type2);
            }
            if (OooOOOO(parameterizedType2, parameterizedType, map)) {
                return true;
            }
        }
        for (Type type3 : clsOooOO0O.getGenericInterfaces()) {
            if (OooOOO0(type3, parameterizedType, new HashMap(map))) {
                return true;
            }
        }
        return OooOOO0(clsOooOO0O.getGenericSuperclass(), parameterizedType, new HashMap(map));
    }

    public static boolean OooOOOO(ParameterizedType parameterizedType, ParameterizedType parameterizedType2, Map<String, Type> map) {
        if (!parameterizedType.getRawType().equals(parameterizedType2.getRawType())) {
            return false;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
        for (int i = 0; i < actualTypeArguments.length; i++) {
            if (!OooOOO(actualTypeArguments[i], actualTypeArguments2[i], map)) {
                return false;
            }
        }
        return true;
    }

    @Deprecated
    public boolean OooO(C1391cC<?> c1391cC) {
        return OooOO0O(c1391cC.OooO0oo());
    }

    public final Class<? super T> OooO0o() {
        return this.OooO00o;
    }

    public final Type OooO0oo() {
        return this.OooO0O0;
    }

    @Deprecated
    public boolean OooOO0(Class<?> cls) {
        return OooOO0O(cls);
    }

    @Deprecated
    public boolean OooOO0O(Type type) {
        if (type == null) {
            return false;
        }
        if (this.OooO0O0.equals(type)) {
            return true;
        }
        Type type2 = this.OooO0O0;
        if (type2 instanceof Class) {
            return this.OooO00o.isAssignableFrom(C0860OooO0O0.OooOO0O(type));
        }
        if (type2 instanceof ParameterizedType) {
            return OooOOO0(type, (ParameterizedType) type2, new HashMap());
        }
        if (type2 instanceof GenericArrayType) {
            return this.OooO00o.isAssignableFrom(C0860OooO0O0.OooOO0O(type)) && OooOO0o(type, (GenericArrayType) this.OooO0O0);
        }
        throw OooO00o(type2, Class.class, ParameterizedType.class, GenericArrayType.class);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1391cC) && C0860OooO0O0.OooO0o(this.OooO0O0, ((C1391cC) obj).OooO0O0);
    }

    public final int hashCode() {
        return this.OooO0OO;
    }

    public final String toString() {
        return C0860OooO0O0.OooOo00(this.OooO0O0);
    }

    public C1391cC(Type type) {
        Type typeOooO0O0 = C0860OooO0O0.OooO0O0((Type) OooO00o.OooO0O0(type));
        this.OooO0O0 = typeOooO0O0;
        this.OooO00o = (Class<? super T>) C0860OooO0O0.OooOO0O(typeOooO0O0);
        this.OooO0OO = typeOooO0O0.hashCode();
    }
}
