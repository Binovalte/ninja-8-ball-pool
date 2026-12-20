package com.ninja.engine;

import dalvik.system.VMRuntime;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.ninja.engine.ooO0Oooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1300am(28)
public final class C4463ooO0Oooo {
    public static final long OooO;
    public static final Unsafe OooO00o;
    public static final long OooO0O0;
    public static final long OooO0OO;
    public static final long OooO0Oo;
    public static final long OooO0o;
    public static final long OooO0o0;
    public static final long OooO0oO;
    public static final long OooO0oo;
    public static final long OooOO0;
    public static final long OooOO0O;
    public static final long OooOO0o;
    public static final Set OooOOO = new HashSet();
    public static final long OooOOO0;

    static {
        try {
            Unsafe unsafe = (Unsafe) Unsafe.class.getDeclaredMethod("getUnsafe", null).invoke(null, null);
            OooO00o = unsafe;
            OooO0O0 = unsafe.objectFieldOffset(C4446ooO0OOO.class.getDeclaredField("artMethod"));
            OooO0OO = unsafe.objectFieldOffset(C4446ooO0OOO.class.getDeclaredField("declaringClass"));
            long jObjectFieldOffset = unsafe.objectFieldOffset(C4606ooOo000O.class.getDeclaredField("artFieldOrMethod"));
            OooO0Oo = jObjectFieldOffset;
            OooO0o0 = unsafe.objectFieldOffset(C4443ooO0OO00.class.getDeclaredField("info"));
            long jObjectFieldOffset2 = unsafe.objectFieldOffset(C4439ooO0O0o0.class.getDeclaredField("methods"));
            OooO0o = jObjectFieldOffset2;
            long jObjectFieldOffset3 = unsafe.objectFieldOffset(C4439ooO0O0o0.class.getDeclaredField("iFields"));
            OooO0oO = jObjectFieldOffset3;
            OooO0oo = unsafe.objectFieldOffset(C4439ooO0O0o0.class.getDeclaredField("sFields"));
            OooO = unsafe.objectFieldOffset(C4438ooO0O0o.class.getDeclaredField("member"));
            Method declaredMethod = C4442ooO0OO0.class.getDeclaredMethod(C5236td.OooO00o, null);
            Method declaredMethod2 = C4442ooO0OO0.class.getDeclaredMethod("b", null);
            declaredMethod.setAccessible(true);
            declaredMethod2.setAccessible(true);
            MethodHandle methodHandleUnreflect = MethodHandles.lookup().unreflect(declaredMethod);
            MethodHandle methodHandleUnreflect2 = MethodHandles.lookup().unreflect(declaredMethod2);
            long j = unsafe.getLong(methodHandleUnreflect, jObjectFieldOffset);
            long j2 = unsafe.getLong(methodHandleUnreflect2, jObjectFieldOffset);
            long j3 = unsafe.getLong(C4442ooO0OO0.class, jObjectFieldOffset2);
            long j4 = j2 - j;
            OooOO0 = j4;
            OooOO0O = (j - j3) - j4;
            Field declaredField = C4442ooO0OO0.class.getDeclaredField("i");
            Field declaredField2 = C4442ooO0OO0.class.getDeclaredField("j");
            declaredField.setAccessible(true);
            declaredField2.setAccessible(true);
            MethodHandle methodHandleUnreflectGetter = MethodHandles.lookup().unreflectGetter(declaredField);
            MethodHandle methodHandleUnreflectGetter2 = MethodHandles.lookup().unreflectGetter(declaredField2);
            long j5 = unsafe.getLong(methodHandleUnreflectGetter, jObjectFieldOffset);
            long j6 = unsafe.getLong(methodHandleUnreflectGetter2, jObjectFieldOffset);
            long j7 = unsafe.getLong(C4442ooO0OO0.class, jObjectFieldOffset3);
            OooOO0o = j6 - j5;
            OooOOO0 = j5 - j7;
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static Object OooO(@InterfaceC1485da Class cls, @InterfaceC0711Ka Object obj, @InterfaceC1485da String str, Object... objArr) throws NoSuchMethodException {
        if (obj != null && !cls.isInstance(obj)) {
            throw new IllegalArgumentException("this object is not an instance of the given class");
        }
        Method declaredMethod = C4429ooO0O.class.getDeclaredMethod("invoke", Object[].class);
        declaredMethod.setAccessible(true);
        Unsafe unsafe = OooO00o;
        long j = unsafe.getLong(cls, OooO0o);
        if (j == 0) {
            throw new NoSuchMethodException("Cannot find matching method");
        }
        int i = unsafe.getInt(j);
        for (int i2 = 0; i2 < i; i2++) {
            OooO00o.putLong(declaredMethod, OooO0O0, (((long) i2) * OooOO0) + j + OooOO0O);
            if (str.equals(declaredMethod.getName()) && OooO00o(declaredMethod.getParameterTypes(), objArr)) {
                return declaredMethod.invoke(obj, objArr);
            }
        }
        throw new NoSuchMethodException("Cannot find matching method");
    }

    @PH
    public static boolean OooO00o(Class[] clsArr, Object[] objArr) {
        if (clsArr.length != objArr.length) {
            return false;
        }
        for (int i = 0; i < clsArr.length; i++) {
            if (clsArr[i].isPrimitive()) {
                Class cls = clsArr[i];
                if (cls == Integer.TYPE && !(objArr[i] instanceof Integer)) {
                    return false;
                }
                if (cls == Byte.TYPE && !(objArr[i] instanceof Byte)) {
                    return false;
                }
                if (cls == Character.TYPE && !(objArr[i] instanceof Character)) {
                    return false;
                }
                if (cls == Boolean.TYPE && !(objArr[i] instanceof Boolean)) {
                    return false;
                }
                if (cls == Double.TYPE && !(objArr[i] instanceof Double)) {
                    return false;
                }
                if (cls == Float.TYPE && !(objArr[i] instanceof Float)) {
                    return false;
                }
                if (cls == Long.TYPE && !(objArr[i] instanceof Long)) {
                    return false;
                }
                if (cls == Short.TYPE && !(objArr[i] instanceof Short)) {
                    return false;
                }
            } else {
                Object obj = objArr[i];
                if (obj != null && !clsArr[i].isInstance(obj)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean OooO0O0(String... strArr) {
        Set set = OooOOO;
        set.addAll(Arrays.asList(strArr));
        String[] strArr2 = new String[((HashSet) set).size()];
        set.toArray(strArr2);
        return OooOO0O(strArr2);
    }

    public static boolean OooO0OO() {
        ((HashSet) OooOOO).clear();
        return OooOO0O(new String[0]);
    }

    @InterfaceC1485da
    public static Constructor OooO0Oo(@InterfaceC1485da Class cls, @InterfaceC1485da Class... clsArr) throws NoSuchMethodException {
        Iterator it = OooO0o(cls).iterator();
        while (it.hasNext()) {
            Executable executableOooO00o = C4458ooO0OoO.OooO00o(it.next());
            if (executableOooO00o instanceof Constructor) {
                Class[] parameterTypes = executableOooO00o.getParameterTypes();
                if (parameterTypes.length == clsArr.length) {
                    for (int i = 0; i < clsArr.length; i++) {
                        if (clsArr[i] == parameterTypes[i]) {
                        }
                    }
                    return (Constructor) executableOooO00o;
                }
                continue;
            }
        }
        throw new NoSuchMethodException("Cannot find matching constructor");
    }

    @InterfaceC1485da
    public static List OooO0o(@InterfaceC1485da Class cls) {
        ArrayList arrayList = new ArrayList();
        if (!cls.isPrimitive() && !cls.isArray()) {
            try {
                Method declaredMethod = C4442ooO0OO0.class.getDeclaredMethod(C5236td.OooO00o, null);
                declaredMethod.setAccessible(true);
                MethodHandle methodHandleUnreflect = MethodHandles.lookup().unreflect(declaredMethod);
                Unsafe unsafe = OooO00o;
                long j = unsafe.getLong(cls, OooO0o);
                if (j == 0) {
                    return arrayList;
                }
                int i = unsafe.getInt(j);
                for (int i2 = 0; i2 < i; i2++) {
                    long j2 = (((long) i2) * OooOO0) + j + OooOO0O;
                    Unsafe unsafe2 = OooO00o;
                    unsafe2.putLong(methodHandleUnreflect, OooO0Oo, j2);
                    unsafe2.putObject(methodHandleUnreflect, OooO0o0, (Object) null);
                    try {
                        MethodHandles.lookup().revealDirect(methodHandleUnreflect);
                    } catch (Throwable unused) {
                    }
                    Unsafe unsafe3 = OooO00o;
                    arrayList.add(C4458ooO0OoO.OooO00o(unsafe3.getObject(C4459ooO0OoO0.OooO00o(unsafe3.getObject(methodHandleUnreflect, OooO0o0)), OooO)));
                }
            } catch (IllegalAccessException | NoSuchMethodException unused2) {
            }
        }
        return arrayList;
    }

    @InterfaceC1485da
    public static Method OooO0o0(@InterfaceC1485da Class cls, @InterfaceC1485da String str, @InterfaceC1485da Class... clsArr) throws NoSuchMethodException {
        Iterator it = OooO0o(cls).iterator();
        while (it.hasNext()) {
            Executable executableOooO00o = C4458ooO0OoO.OooO00o(it.next());
            if (executableOooO00o.getName().equals(str) && (executableOooO00o instanceof Method)) {
                Class[] parameterTypes = executableOooO00o.getParameterTypes();
                if (parameterTypes.length == clsArr.length) {
                    for (int i = 0; i < clsArr.length; i++) {
                        if (clsArr[i] == parameterTypes[i]) {
                        }
                    }
                    return (Method) executableOooO00o;
                }
                continue;
            }
        }
        throw new NoSuchMethodException("Cannot find matching method");
    }

    @InterfaceC1485da
    public static List OooO0oO(@InterfaceC1485da Class cls) {
        ArrayList arrayList = new ArrayList();
        if (!cls.isPrimitive() && !cls.isArray()) {
            try {
                Field declaredField = C4442ooO0OO0.class.getDeclaredField("i");
                declaredField.setAccessible(true);
                MethodHandle methodHandleUnreflectGetter = MethodHandles.lookup().unreflectGetter(declaredField);
                Unsafe unsafe = OooO00o;
                long j = unsafe.getLong(cls, OooO0oO);
                if (j == 0) {
                    return arrayList;
                }
                int i = unsafe.getInt(j);
                for (int i2 = 0; i2 < i; i2++) {
                    long j2 = (((long) i2) * OooOO0o) + j + OooOOO0;
                    Unsafe unsafe2 = OooO00o;
                    unsafe2.putLong(methodHandleUnreflectGetter, OooO0Oo, j2);
                    unsafe2.putObject(methodHandleUnreflectGetter, OooO0o0, (Object) null);
                    try {
                        MethodHandles.lookup().revealDirect(methodHandleUnreflectGetter);
                    } catch (Throwable unused) {
                    }
                    Unsafe unsafe3 = OooO00o;
                    arrayList.add((Field) unsafe3.getObject(C4459ooO0OoO0.OooO00o(unsafe3.getObject(methodHandleUnreflectGetter, OooO0o0)), OooO));
                }
            } catch (IllegalAccessException | NoSuchFieldException unused2) {
            }
        }
        return arrayList;
    }

    @InterfaceC1485da
    public static List OooO0oo(@InterfaceC1485da Class cls) {
        ArrayList arrayList = new ArrayList();
        if (!cls.isPrimitive() && !cls.isArray()) {
            try {
                Field declaredField = C4442ooO0OO0.class.getDeclaredField("s");
                declaredField.setAccessible(true);
                MethodHandle methodHandleUnreflectGetter = MethodHandles.lookup().unreflectGetter(declaredField);
                Unsafe unsafe = OooO00o;
                long j = unsafe.getLong(cls, OooO0oo);
                if (j == 0) {
                    return arrayList;
                }
                int i = unsafe.getInt(j);
                for (int i2 = 0; i2 < i; i2++) {
                    long j2 = (((long) i2) * OooOO0o) + j + OooOOO0;
                    Unsafe unsafe2 = OooO00o;
                    unsafe2.putLong(methodHandleUnreflectGetter, OooO0Oo, j2);
                    unsafe2.putObject(methodHandleUnreflectGetter, OooO0o0, (Object) null);
                    try {
                        MethodHandles.lookup().revealDirect(methodHandleUnreflectGetter);
                    } catch (Throwable unused) {
                    }
                    Unsafe unsafe3 = OooO00o;
                    arrayList.add((Field) unsafe3.getObject(C4459ooO0OoO0.OooO00o(unsafe3.getObject(methodHandleUnreflectGetter, OooO0o0)), OooO));
                }
            } catch (IllegalAccessException | NoSuchFieldException unused2) {
            }
        }
        return arrayList;
    }

    public static Object OooOO0(@InterfaceC1485da Class cls, Object... objArr) throws NoSuchMethodException {
        int i = 0;
        Method declaredMethod = C4429ooO0O.class.getDeclaredMethod("invoke", Object[].class);
        Constructor declaredConstructor = C4429ooO0O.class.getDeclaredConstructor(Object[].class);
        declaredConstructor.setAccessible(true);
        Unsafe unsafe = OooO00o;
        long j = unsafe.getLong(cls, OooO0o);
        String str = "Cannot find matching constructor";
        if (j == 0) {
            throw new NoSuchMethodException("Cannot find matching constructor");
        }
        int i2 = unsafe.getInt(j);
        while (i < i2) {
            long j2 = (((long) i) * OooOO0) + j + OooOO0O;
            Unsafe unsafe2 = OooO00o;
            long j3 = OooO0O0;
            String str2 = str;
            unsafe2.putLong(declaredMethod, j3, j2);
            if ("<init>".equals(declaredMethod.getName())) {
                unsafe2.putLong(declaredConstructor, j3, j2);
                unsafe2.putObject(declaredConstructor, OooO0OO, cls);
                if (OooO00o(declaredConstructor.getParameterTypes(), objArr)) {
                    return declaredConstructor.newInstance(objArr);
                }
            }
            i++;
            str = str2;
        }
        throw new NoSuchMethodException(str);
    }

    public static boolean OooOO0O(@InterfaceC1485da String... strArr) {
        try {
            OooO(VMRuntime.class, OooO(VMRuntime.class, null, "getRuntime", new Object[0]), "setHiddenApiExemptions", strArr);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
