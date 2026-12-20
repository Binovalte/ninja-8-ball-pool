package com.ninja.engine;

import java.lang.annotation.Annotation;

/* JADX INFO: renamed from: com.ninja.engine.oooOoOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4821oooOooO0(name = "JvmClassMappingKt")
public final class C4812oooOoOo {
    @InterfaceC4821oooOooO0(name = "getKotlinClass")
    @InterfaceC1993ka
    public static final <T> InterfaceC4849oooo0Oo0<T> OooO(@InterfaceC1993ka Class<T> cls) {
        C4897ooooo0.OooOOOo(cls, "<this>");
        return C1906jl.OooO0Oo(cls);
    }

    @InterfaceC1993ka
    public static final <T extends Annotation> InterfaceC4849oooo0Oo0<? extends T> OooO00o(@InterfaceC1993ka T t) {
        C4897ooooo0.OooOOOo(t, "<this>");
        Class<? extends Annotation> clsAnnotationType = t.annotationType();
        C4897ooooo0.OooOOOO(clsAnnotationType, "annotationType(...)");
        InterfaceC4849oooo0Oo0<? extends T> interfaceC4849oooo0Oo0OooO = OooO(clsAnnotationType);
        C4897ooooo0.OooOOO(interfaceC4849oooo0Oo0OooO, "null cannot be cast to non-null type kotlin.reflect.KClass<out T of kotlin.jvm.JvmClassMappingKt.<get-annotationClass>>");
        return interfaceC4849oooo0Oo0OooO;
    }

    public static final <E extends Enum<E>> Class<E> OooO0O0(Enum<E> r1) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        Class<E> declaringClass = r1.getDeclaringClass();
        C4897ooooo0.OooOOOO(declaringClass, "getDeclaringClass(...)");
        return declaringClass;
    }

    @InterfaceC4821oooOooO0(name = "getJavaClass")
    @InterfaceC1993ka
    public static final <T> Class<T> OooO0Oo(@InterfaceC1993ka InterfaceC4849oooo0Oo0<T> interfaceC4849oooo0Oo0) {
        C4897ooooo0.OooOOOo(interfaceC4849oooo0Oo0, "<this>");
        Class<T> cls = (Class<T>) ((InterfaceC3062o0oo0oo) interfaceC4849oooo0Oo0).OooOOOO();
        C4897ooooo0.OooOOO(cls, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return cls;
    }

    @InterfaceC1993ka
    public static final <T> Class<T> OooO0o0(@InterfaceC1993ka T t) {
        C4897ooooo0.OooOOOo(t, "<this>");
        Class<T> cls = (Class<T>) t.getClass();
        C4897ooooo0.OooOOO(cls, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaClass>>");
        return cls;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @InterfaceC1993ka
    public static final <T> Class<T> OooO0oO(@InterfaceC1993ka InterfaceC4849oooo0Oo0<T> interfaceC4849oooo0Oo0) {
        C4897ooooo0.OooOOOo(interfaceC4849oooo0Oo0, "<this>");
        Class<T> cls = (Class<T>) ((InterfaceC3062o0oo0oo) interfaceC4849oooo0Oo0).OooOOOO();
        if (!cls.isPrimitive()) {
            C4897ooooo0.OooOOO(cls, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
            return cls;
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    cls = (Class<T>) Double.class;
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    cls = (Class<T>) Integer.class;
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    cls = (Class<T>) Byte.class;
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    cls = (Class<T>) Character.class;
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    cls = (Class<T>) Long.class;
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    cls = (Class<T>) Void.class;
                }
                break;
            case 64711720:
                if (name.equals(InterfaceC1967kC.OooO0O0.OooO0o)) {
                    cls = (Class<T>) Boolean.class;
                }
                break;
            case 97526364:
                if (name.equals(InterfaceC1967kC.OooO0O0.OooO0OO)) {
                    cls = (Class<T>) Float.class;
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    cls = (Class<T>) Short.class;
                }
                break;
        }
        C4897ooooo0.OooOOO(cls, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return cls;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @InterfaceC0687Ja
    public static final <T> Class<T> OooO0oo(@InterfaceC1993ka InterfaceC4849oooo0Oo0<T> interfaceC4849oooo0Oo0) {
        C4897ooooo0.OooOOOo(interfaceC4849oooo0Oo0, "<this>");
        Class<T> cls = (Class<T>) ((InterfaceC3062o0oo0oo) interfaceC4849oooo0Oo0).OooOOOO();
        if (cls.isPrimitive()) {
            C4897ooooo0.OooOOO(cls, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaPrimitiveType>>");
            return cls;
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -2056817302:
                if (name.equals("java.lang.Integer")) {
                    return Integer.TYPE;
                }
                return null;
            case -527879800:
                if (name.equals("java.lang.Float")) {
                    return Float.TYPE;
                }
                return null;
            case -515992664:
                if (name.equals("java.lang.Short")) {
                    return Short.TYPE;
                }
                return null;
            case 155276373:
                if (name.equals("java.lang.Character")) {
                    return Character.TYPE;
                }
                return null;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    return Boolean.TYPE;
                }
                return null;
            case 398507100:
                if (name.equals("java.lang.Byte")) {
                    return Byte.TYPE;
                }
                return null;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    return Long.TYPE;
                }
                return null;
            case 399092968:
                if (name.equals("java.lang.Void")) {
                    return Void.TYPE;
                }
                return null;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    return Double.TYPE;
                }
                return null;
            default:
                return null;
        }
    }

    @InterfaceC4821oooOooO0(name = "getRuntimeClassOfKClassInstance")
    @InterfaceC1993ka
    public static final <T> Class<InterfaceC4849oooo0Oo0<T>> OooOO0(@InterfaceC1993ka InterfaceC4849oooo0Oo0<T> interfaceC4849oooo0Oo0) {
        C4897ooooo0.OooOOOo(interfaceC4849oooo0Oo0, "<this>");
        Class<InterfaceC4849oooo0Oo0<T>> cls = (Class<InterfaceC4849oooo0Oo0<T>>) interfaceC4849oooo0Oo0.getClass();
        C4897ooooo0.OooOOO(cls, "null cannot be cast to non-null type java.lang.Class<kotlin.reflect.KClass<T of kotlin.jvm.JvmClassMappingKt.<get-javaClass>>>");
        return cls;
    }

    public static final /* synthetic */ boolean OooOO0o(Object[] objArr) {
        C4897ooooo0.OooOOOo(objArr, "<this>");
        C4897ooooo0.OooOoO0(4, C3854oOoOOo0o.o00o0ooo);
        return Object.class.isAssignableFrom(objArr.getClass().getComponentType());
    }

    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4629ooOoO0
    public static /* synthetic */ void OooO0OO(Enum r0) {
    }

    public static /* synthetic */ void OooO0o(InterfaceC4849oooo0Oo0 interfaceC4849oooo0Oo0) {
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Use 'java' property to get Java class corresponding to this Kotlin class or cast this instance to Any if you really want to get the runtime Java class of this implementation of KClass.", replaceWith = @InterfaceC0661Il(expression = "(this as Any).javaClass", imports = {}))
    public static /* synthetic */ void OooOO0O(InterfaceC4849oooo0Oo0 interfaceC4849oooo0Oo0) {
    }
}
