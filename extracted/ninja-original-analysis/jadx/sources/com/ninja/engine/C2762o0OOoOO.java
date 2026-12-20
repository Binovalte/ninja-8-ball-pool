package com.ninja.engine;

import java.lang.annotation.Annotation;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.ninja.engine.o0OOoOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2762o0OOoOO {
    public static boolean CACHE = false;
    public static boolean DEBUG = false;
    private static final Map<Class<?>, Object> sProxyCache = new HashMap();
    private static final WeakHashMap<Object, Map<Class<?>, Object>> sCallerProxyCache = new WeakHashMap<>();

    /* JADX INFO: renamed from: com.ninja.engine.o0OOoOO$OooO00o */
    public static class OooO00o implements InvocationHandler {
        final /* synthetic */ Class val$aClass;
        final /* synthetic */ WeakReference val$weakCaller;
        final /* synthetic */ boolean val$withException;

        public OooO00o(WeakReference weakReference, Class cls, boolean z) {
            this.val$weakCaller = weakReference;
            this.val$aClass = cls;
            this.val$withException = z;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            try {
                WeakReference weakReference = this.val$weakCaller;
                boolean z = weakReference == null;
                Object obj2 = z ? null : weakReference.get();
                InterfaceC2644o0O0OoOo interfaceC2644o0O0OoOo = (InterfaceC2644o0O0OoOo) method.getAnnotation(InterfaceC2644o0O0OoOo.class);
                InterfaceC2645o0O0Ooo interfaceC2645o0O0Ooo = (InterfaceC2645o0O0Ooo) method.getAnnotation(InterfaceC2645o0O0Ooo.class);
                if (interfaceC2644o0O0OoOo == null && interfaceC2645o0O0Ooo == null) {
                    if (((InterfaceC2647o0O0OooO) method.getAnnotation(InterfaceC2647o0O0OooO.class)) != null) {
                        C2141ml c2141mlField = C2141ml.on((Class<?>) this.val$aClass).field(name.substring(5));
                        if (z) {
                            c2141mlField.set(objArr[0]);
                        } else {
                            if (obj2 == null) {
                                return 0;
                            }
                            c2141mlField.set(obj2, objArr[0]);
                        }
                        return 0;
                    }
                    if (((InterfaceC2646o0O0Ooo0) method.getAnnotation(InterfaceC2646o0O0Ooo0.class)) != null) {
                        try {
                            return C2141ml.on((Class<?>) this.val$aClass).field(name.substring(7)).getField();
                        } catch (Throwable unused) {
                            return null;
                        }
                    }
                    Class<?>[] paramClass = C2762o0OOoOO.getParamClass(method);
                    if (((InterfaceC2654o0O0o00o) method.getAnnotation(InterfaceC2654o0O0o00o.class)) != null) {
                        try {
                            return C2141ml.on((Class<?>) this.val$aClass).method(name.substring(7), paramClass).getMethod();
                        } catch (Throwable unused2) {
                            return null;
                        }
                    }
                    InterfaceC4258oo0OOoo interfaceC4258oo0OOoo = (InterfaceC4258oo0OOoo) method.getAnnotation(InterfaceC4258oo0OOoo.class);
                    InterfaceC2642o0O0OoO interfaceC2642o0O0OoO = (InterfaceC2642o0O0OoO) method.getAnnotation(InterfaceC2642o0O0OoO.class);
                    if (interfaceC4258oo0OOoo == null && interfaceC2642o0O0OoO == null) {
                        C2141ml c2141mlMethod = C2141ml.on((Class<?>) this.val$aClass).method(name, paramClass);
                        if (z) {
                            return c2141mlMethod.call(objArr);
                        }
                        return obj2 == null ? C2762o0OOoOO.generateNullValue(returnType) : c2141mlMethod.callByCaller(obj2, objArr);
                    }
                    return C2141ml.on((Class<?>) this.val$aClass).constructor(paramClass).newInstance(objArr);
                }
                C2141ml c2141mlField2 = C2141ml.on((Class<?>) this.val$aClass).field(name);
                if (z) {
                    return c2141mlField2.get();
                }
                return obj2 == null ? C2762o0OOoOO.generateNullValue(returnType) : c2141mlField2.get(obj2);
            } catch (Throwable th) {
                if (C2762o0OOoOO.DEBUG) {
                    if (th.getCause() != null) {
                        th.getCause().printStackTrace();
                    } else {
                        th.printStackTrace();
                    }
                }
                if (th instanceof C2757o0OOoO) {
                    throw new NullPointerException(th.getMessage());
                }
                if (this.val$withException) {
                    throw th;
                }
                return C2762o0OOoOO.generateNullValue(returnType);
            }
        }
    }

    public static <T> T create(Class<T> cls, Object obj, boolean z) {
        try {
            T t = (T) getProxy(cls, obj, z);
            if (t != null) {
                return t;
            }
            T t2 = (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new OooO00o(obj == null ? null : new WeakReference(obj), getClassNameByBlackClass(cls), z));
            if (obj == null) {
                sProxyCache.put((Class<?>) cls, t2);
            } else {
                WeakHashMap<Object, Map<Class<?>, Object>> weakHashMap = sCallerProxyCache;
                Map<Class<?>, Object> map = weakHashMap.get(obj);
                if (map == null) {
                    map = new HashMap<>();
                    weakHashMap.put(obj, map);
                }
                map.put(cls, t2);
            }
            return t2;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object generateNullValue(Class<?> cls) {
        if (cls == Void.TYPE) {
            return 0;
        }
        if (cls.isPrimitive()) {
            throw new C2757o0OOoO("value is null!");
        }
        return null;
    }

    private static Class<?> getClassNameByBlackClass(Class<?> cls) throws ClassNotFoundException {
        InterfaceC2638o0O0Oo interfaceC2638o0O0Oo = (InterfaceC2638o0O0Oo) cls.getAnnotation(InterfaceC2638o0O0Oo.class);
        InterfaceC2648o0O0Oooo interfaceC2648o0O0Oooo = (InterfaceC2648o0O0Oooo) cls.getAnnotation(InterfaceC2648o0O0Oooo.class);
        InterfaceC2643o0O0OoO0 interfaceC2643o0O0OoO0 = (InterfaceC2643o0O0OoO0) cls.getAnnotation(InterfaceC2643o0O0OoO0.class);
        if (interfaceC2638o0O0Oo == null && interfaceC2648o0O0Oooo == null && interfaceC2643o0O0OoO0 == null) {
            throw new RuntimeException("Not found @BlackClass or @BlackStrClass");
        }
        if (interfaceC2638o0O0Oo != null) {
            return interfaceC2638o0O0Oo.value();
        }
        return Class.forName(interfaceC2648o0O0Oooo != null ? interfaceC2648o0O0Oooo.value() : interfaceC2643o0O0OoO0.value());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Class<?>[] getParamClass(Method method) throws Throwable {
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        Class<?>[] parameterTypes = method.getParameterTypes();
        Class<?>[] clsArr = new Class[parameterTypes.length];
        for (int i = 0; i < parameterTypes.length; i++) {
            Annotation[] annotationArr = parameterAnnotations[i];
            int length = annotationArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    clsArr[i] = parameterTypes[i];
                    break;
                }
                Annotation annotation = annotationArr[i2];
                if (annotation instanceof InterfaceC2663o0O0oO0) {
                    clsArr[i] = Class.forName(((InterfaceC2663o0O0oO0) annotation).value());
                    break;
                }
                if (annotation instanceof InterfaceC4761oooOO0) {
                    clsArr[i] = ((InterfaceC4761oooOO0) annotation).value();
                    break;
                }
                i2++;
            }
        }
        return clsArr;
    }

    private static <T> T getProxy(Class<T> cls, Object obj, boolean z) {
        T t;
        if (CACHE && !z) {
            try {
                if (obj == null) {
                    T t2 = (T) sProxyCache.get(cls);
                    if (t2 != null) {
                        return t2;
                    }
                } else {
                    Map<Class<?>, Object> map = sCallerProxyCache.get(obj);
                    if (map != null && (t = (T) map.get(cls)) != null) {
                        return t;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
