package androidx.lifecycle;

import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.O0O000O;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class OooO0O0 {
    public static OooO0O0 OooO0OO = new OooO0O0();
    public static final int OooO0Oo = 0;
    public static final int OooO0o = 2;
    public static final int OooO0o0 = 1;
    public final Map<Class<?>, OooO00o> OooO00o = new HashMap();
    public final Map<Class<?>, Boolean> OooO0O0 = new HashMap();

    @Deprecated
    public static class OooO00o {
        public final Map<AbstractC0265OooO0oo.OooO00o, List<C0015OooO0O0>> OooO00o = new HashMap();
        public final Map<C0015OooO0O0, AbstractC0265OooO0oo.OooO00o> OooO0O0;

        public OooO00o(Map<C0015OooO0O0, AbstractC0265OooO0oo.OooO00o> map) {
            this.OooO0O0 = map;
            for (Map.Entry<C0015OooO0O0, AbstractC0265OooO0oo.OooO00o> entry : map.entrySet()) {
                AbstractC0265OooO0oo.OooO00o value = entry.getValue();
                List<C0015OooO0O0> arrayList = this.OooO00o.get(value);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.OooO00o.put(value, arrayList);
                }
                arrayList.add(entry.getKey());
            }
        }

        public static void OooO0O0(List<C0015OooO0O0> list, O0O000O o0o000o, AbstractC0265OooO0oo.OooO00o oooO00o, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).OooO00o(o0o000o, oooO00o, obj);
                }
            }
        }

        public void OooO00o(O0O000O o0o000o, AbstractC0265OooO0oo.OooO00o oooO00o, Object obj) {
            OooO0O0(this.OooO00o.get(oooO00o), o0o000o, oooO00o, obj);
            OooO0O0(this.OooO00o.get(AbstractC0265OooO0oo.OooO00o.ON_ANY), o0o000o, oooO00o, obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.OooO0O0$OooO0O0, reason: collision with other inner class name */
    @Deprecated
    public static final class C0015OooO0O0 {
        public final int OooO00o;
        public final Method OooO0O0;

        public C0015OooO0O0(int i, Method method) {
            this.OooO00o = i;
            this.OooO0O0 = method;
            method.setAccessible(true);
        }

        public void OooO00o(O0O000O o0o000o, AbstractC0265OooO0oo.OooO00o oooO00o, Object obj) {
            try {
                int i = this.OooO00o;
                if (i == 0) {
                    this.OooO0O0.invoke(obj, null);
                } else if (i == 1) {
                    this.OooO0O0.invoke(obj, o0o000o);
                } else {
                    if (i != 2) {
                        return;
                    }
                    this.OooO0O0.invoke(obj, o0o000o, oooO00o);
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InvocationTargetException e2) {
                throw new RuntimeException("Failed to call observer method", e2.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0015OooO0O0)) {
                return false;
            }
            C0015OooO0O0 c0015OooO0O0 = (C0015OooO0O0) obj;
            return this.OooO00o == c0015OooO0O0.OooO00o && this.OooO0O0.getName().equals(c0015OooO0O0.OooO0O0.getName());
        }

        public int hashCode() {
            return (this.OooO00o * 31) + this.OooO0O0.getName().hashCode();
        }
    }

    public final OooO00o OooO00o(Class<?> cls, @InterfaceC0711Ka Method[] methodArr) {
        int i;
        OooO00o oooO00oOooO0OO;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (oooO00oOooO0OO = OooO0OO(superclass)) != null) {
            map.putAll(oooO00oOooO0OO.OooO0O0);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<C0015OooO0O0, AbstractC0265OooO0oo.OooO00o> entry : OooO0OO(cls2).OooO0O0.entrySet()) {
                OooO0o0(map, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = OooO0O0(cls);
        }
        boolean z = false;
        for (Method method : methodArr) {
            OooOOO oooOOO = (OooOOO) method.getAnnotation(OooOOO.class);
            if (oooOOO != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!O0O000O.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i = 1;
                }
                AbstractC0265OooO0oo.OooO00o oooO00oValue = oooOOO.value();
                if (parameterTypes.length > 1) {
                    if (!AbstractC0265OooO0oo.OooO00o.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (oooO00oValue != AbstractC0265OooO0oo.OooO00o.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                OooO0o0(map, new C0015OooO0O0(i, method), oooO00oValue, cls);
                z = true;
            }
        }
        OooO00o oooO00o = new OooO00o(map);
        this.OooO00o.put(cls, oooO00o);
        this.OooO0O0.put(cls, Boolean.valueOf(z));
        return oooO00o;
    }

    public final Method[] OooO0O0(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
        }
    }

    public OooO00o OooO0OO(Class<?> cls) {
        OooO00o oooO00o = this.OooO00o.get(cls);
        return oooO00o != null ? oooO00o : OooO00o(cls, null);
    }

    public boolean OooO0Oo(Class<?> cls) {
        Boolean bool = this.OooO0O0.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrOooO0O0 = OooO0O0(cls);
        for (Method method : methodArrOooO0O0) {
            if (((OooOOO) method.getAnnotation(OooOOO.class)) != null) {
                OooO00o(cls, methodArrOooO0O0);
                return true;
            }
        }
        this.OooO0O0.put(cls, Boolean.FALSE);
        return false;
    }

    public final void OooO0o0(Map<C0015OooO0O0, AbstractC0265OooO0oo.OooO00o> map, C0015OooO0O0 c0015OooO0O0, AbstractC0265OooO0oo.OooO00o oooO00o, Class<?> cls) {
        AbstractC0265OooO0oo.OooO00o oooO00o2 = map.get(c0015OooO0O0);
        if (oooO00o2 == null || oooO00o == oooO00o2) {
            if (oooO00o2 == null) {
                map.put(c0015OooO0O0, oooO00o);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0015OooO0O0.OooO0O0.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + oooO00o2 + ", new value " + oooO00o);
    }
}
