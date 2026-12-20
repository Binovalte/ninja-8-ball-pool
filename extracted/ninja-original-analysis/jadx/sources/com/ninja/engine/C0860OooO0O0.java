package com.ninja.engine;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Properties;

/* JADX INFO: renamed from: com.ninja.engine.OooO0O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0860OooO0O0 {
    public static final Type[] OooO00o = new Type[0];

    /* JADX INFO: renamed from: com.ninja.engine.OooO0O0$OooO00o */
    public static final class OooO00o implements GenericArrayType, Serializable {
        public static final long OooOo00 = 0;
        public final Type OooOOoo;

        public OooO00o(Type type) {
            this.OooOOoo = C0860OooO0O0.OooO0O0(type);
        }

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && C0860OooO0O0.OooO0o(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.OooOOoo;
        }

        public int hashCode() {
            return this.OooOOoo.hashCode();
        }

        public String toString() {
            return C0860OooO0O0.OooOo00(this.OooOOoo) + "[]";
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooO0O0$OooO0O0, reason: collision with other inner class name */
    public static final class C0072OooO0O0 implements ParameterizedType, Serializable {
        public static final long OooOo0O = 0;
        public final Type OooOOoo;
        public final Type[] OooOo0;
        public final Type OooOo00;

        public C0072OooO0O0(Type type, Type type2, Type... typeArr) {
            if (type2 instanceof Class) {
                Class cls = (Class) type2;
                boolean z = true;
                boolean z2 = Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null;
                if (type == null && !z2) {
                    z = false;
                }
                com.ninja.engine.OooO00o.OooO00o(z);
            }
            this.OooOOoo = type == null ? null : C0860OooO0O0.OooO0O0(type);
            this.OooOo00 = C0860OooO0O0.OooO0O0(type2);
            Type[] typeArr2 = (Type[]) typeArr.clone();
            this.OooOo0 = typeArr2;
            int length = typeArr2.length;
            for (int i = 0; i < length; i++) {
                com.ninja.engine.OooO00o.OooO0O0(this.OooOo0[i]);
                C0860OooO0O0.OooO0OO(this.OooOo0[i]);
                Type[] typeArr3 = this.OooOo0;
                typeArr3[i] = C0860OooO0O0.OooO0O0(typeArr3[i]);
            }
        }

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && C0860OooO0O0.OooO0o(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.OooOo0.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.OooOOoo;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.OooOo00;
        }

        public int hashCode() {
            return (Arrays.hashCode(this.OooOo0) ^ this.OooOo00.hashCode()) ^ C0860OooO0O0.OooOOO0(this.OooOOoo);
        }

        public String toString() {
            int length = this.OooOo0.length;
            if (length == 0) {
                return C0860OooO0O0.OooOo00(this.OooOo00);
            }
            StringBuilder sb = new StringBuilder((length + 1) * 30);
            sb.append(C0860OooO0O0.OooOo00(this.OooOo00));
            sb.append("<");
            sb.append(C0860OooO0O0.OooOo00(this.OooOo0[0]));
            for (int i = 1; i < length; i++) {
                sb.append(", ");
                sb.append(C0860OooO0O0.OooOo00(this.OooOo0[i]));
            }
            sb.append(">");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooO0O0$OooO0OO */
    public static final class OooO0OO implements WildcardType, Serializable {
        public static final long OooOo0 = 0;
        public final Type OooOOoo;
        public final Type OooOo00;

        public OooO0OO(Type[] typeArr, Type[] typeArr2) {
            com.ninja.engine.OooO00o.OooO00o(typeArr2.length <= 1);
            com.ninja.engine.OooO00o.OooO00o(typeArr.length == 1);
            if (typeArr2.length != 1) {
                com.ninja.engine.OooO00o.OooO0O0(typeArr[0]);
                C0860OooO0O0.OooO0OO(typeArr[0]);
                this.OooOo00 = null;
                this.OooOOoo = C0860OooO0O0.OooO0O0(typeArr[0]);
                return;
            }
            com.ninja.engine.OooO00o.OooO0O0(typeArr2[0]);
            C0860OooO0O0.OooO0OO(typeArr2[0]);
            com.ninja.engine.OooO00o.OooO00o(typeArr[0] == Object.class);
            this.OooOo00 = C0860OooO0O0.OooO0O0(typeArr2[0]);
            this.OooOOoo = Object.class;
        }

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && C0860OooO0O0.OooO0o(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.OooOo00;
            return type != null ? new Type[]{type} : C0860OooO0O0.OooO00o;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.OooOOoo};
        }

        public int hashCode() {
            Type type = this.OooOo00;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.OooOOoo.hashCode() + 31);
        }

        public String toString() {
            StringBuilder sb;
            Type type;
            if (this.OooOo00 != null) {
                sb = new StringBuilder();
                sb.append("? super ");
                type = this.OooOo00;
            } else {
                if (this.OooOOoo == Object.class) {
                    return "?";
                }
                sb = new StringBuilder();
                sb.append("? extends ");
                type = this.OooOOoo;
            }
            sb.append(C0860OooO0O0.OooOo00(type));
            return sb.toString();
        }
    }

    public C0860OooO0O0() {
        throw new UnsupportedOperationException();
    }

    public static Type OooO(Type type, Class<?> cls, Class<?> cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i = 0; i < length; i++) {
                Class<?> cls3 = interfaces[i];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return OooO(cls.getGenericInterfaces()[i], interfaces[i], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<? super Object> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return OooO(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static GenericArrayType OooO00o(Type type) {
        return new OooO00o(type);
    }

    public static Type OooO0O0(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new OooO00o(OooO0O0(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new C0072OooO0O0(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new OooO00o(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new OooO0OO(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    public static void OooO0OO(Type type) {
        com.ninja.engine.OooO00o.OooO00o(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true);
    }

    public static Class<?> OooO0Oo(TypeVariable<?> typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    public static boolean OooO0o(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            return OooO0o0(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return OooO0o(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    public static boolean OooO0o0(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static Type OooO0oO(Type type) {
        return type instanceof GenericArrayType ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
    }

    public static Type OooO0oo(Type type, Class<?> cls) {
        Type typeOooOO0o = OooOO0o(type, cls, Collection.class);
        if (typeOooOO0o instanceof WildcardType) {
            typeOooOO0o = ((WildcardType) typeOooOO0o).getUpperBounds()[0];
        }
        return typeOooOO0o instanceof ParameterizedType ? ((ParameterizedType) typeOooOO0o).getActualTypeArguments()[0] : Object.class;
    }

    public static Type[] OooOO0(Type type, Class<?> cls) {
        if (type == Properties.class) {
            return new Type[]{String.class, String.class};
        }
        Type typeOooOO0o = OooOO0o(type, cls, Map.class);
        return typeOooOO0o instanceof ParameterizedType ? ((ParameterizedType) typeOooOO0o).getActualTypeArguments() : new Type[]{Object.class, Object.class};
    }

    public static Class<?> OooOO0O(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            com.ninja.engine.OooO00o.OooO00o(rawType instanceof Class);
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance(OooOO0O(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return OooOO0O(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    public static Type OooOO0o(Type type, Class<?> cls, Class<?> cls2) {
        com.ninja.engine.OooO00o.OooO00o(cls2.isAssignableFrom(cls));
        return OooOOOo(type, cls, OooO(type, cls, cls2));
    }

    public static int OooOOO(Object[] objArr, Object obj) {
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            if (obj.equals(objArr[i])) {
                return i;
            }
        }
        throw new NoSuchElementException();
    }

    public static int OooOOO0(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public static ParameterizedType OooOOOO(Type type, Type type2, Type... typeArr) {
        return new C0072OooO0O0(type, type2, typeArr);
    }

    public static Type OooOOOo(Type type, Class<?> cls, Type type2) {
        Type type3 = type2;
        while (type3 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type3;
            Type typeOooOOo0 = OooOOo0(type, cls, typeVariable);
            if (typeOooOOo0 == typeVariable) {
                return typeOooOOo0;
            }
            type3 = typeOooOOo0;
        }
        if (type3 instanceof Class) {
            Class cls2 = (Class) type3;
            if (cls2.isArray()) {
                Class<?> componentType = cls2.getComponentType();
                Type typeOooOOOo = OooOOOo(type, cls, componentType);
                return componentType == typeOooOOOo ? cls2 : OooO00o(typeOooOOOo);
            }
        }
        if (type3 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type3;
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type typeOooOOOo2 = OooOOOo(type, cls, genericComponentType);
            return genericComponentType == typeOooOOOo2 ? genericArrayType : OooO00o(typeOooOOOo2);
        }
        if (type3 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type3;
            Type ownerType = parameterizedType.getOwnerType();
            Type typeOooOOOo3 = OooOOOo(type, cls, ownerType);
            boolean z = typeOooOOOo3 != ownerType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            for (int i = 0; i < length; i++) {
                Type typeOooOOOo4 = OooOOOo(type, cls, actualTypeArguments[i]);
                if (typeOooOOOo4 != actualTypeArguments[i]) {
                    if (!z) {
                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                        z = true;
                    }
                    actualTypeArguments[i] = typeOooOOOo4;
                }
            }
            return z ? OooOOOO(typeOooOOOo3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean z2 = type3 instanceof WildcardType;
        Type type4 = type3;
        if (z2) {
            WildcardType wildcardType = (WildcardType) type3;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type typeOooOOOo5 = OooOOOo(type, cls, lowerBounds[0]);
                type4 = wildcardType;
                if (typeOooOOOo5 != lowerBounds[0]) {
                    return OooOOoo(typeOooOOOo5);
                }
            } else {
                type4 = wildcardType;
                if (upperBounds.length == 1) {
                    Type typeOooOOOo6 = OooOOOo(type, cls, upperBounds[0]);
                    type4 = wildcardType;
                    if (typeOooOOOo6 != upperBounds[0]) {
                        return OooOOo(typeOooOOOo6);
                    }
                }
            }
        }
        return type4;
    }

    public static WildcardType OooOOo(Type type) {
        return new OooO0OO(type instanceof WildcardType ? ((WildcardType) type).getUpperBounds() : new Type[]{type}, OooO00o);
    }

    public static Type OooOOo0(Type type, Class<?> cls, TypeVariable<?> typeVariable) {
        Class<?> clsOooO0Oo = OooO0Oo(typeVariable);
        if (clsOooO0Oo == null) {
            return typeVariable;
        }
        Type typeOooO = OooO(type, cls, clsOooO0Oo);
        if (!(typeOooO instanceof ParameterizedType)) {
            return typeVariable;
        }
        return ((ParameterizedType) typeOooO).getActualTypeArguments()[OooOOO(clsOooO0Oo.getTypeParameters(), typeVariable)];
    }

    public static WildcardType OooOOoo(Type type) {
        return new OooO0OO(new Type[]{Object.class}, type instanceof WildcardType ? ((WildcardType) type).getLowerBounds() : new Type[]{type});
    }

    public static String OooOo00(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
