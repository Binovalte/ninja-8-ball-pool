package androidx.lifecycle;

import com.ninja.engine.C3112o0oooOo;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.C4989pw;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC2874o0o0000O;
import com.ninja.engine.InterfaceC4832oooo000O;
import com.ninja.engine.InterfaceC4892ooooOoOo;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public final class OooOOO0 {
    public static final int OooO0O0 = 1;
    public static final int OooO0OO = 2;

    @InterfaceC1993ka
    public static final OooOOO0 OooO00o = new OooOOO0();

    @InterfaceC1993ka
    public static final Map<Class<?>, Integer> OooO0Oo = new HashMap();

    @InterfaceC1993ka
    public static final Map<Class<?>, List<Constructor<? extends OooO0o>>> OooO0o0 = new HashMap();

    @InterfaceC4832oooo000O
    @InterfaceC1993ka
    public static final String OooO0OO(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "className");
        return C4989pw.o000oo0(str, ".", "_", false, 4, null) + "_LifecycleAdapter";
    }

    @InterfaceC4832oooo000O
    @InterfaceC1993ka
    public static final OooOO0O OooO0o(@InterfaceC1993ka Object obj) {
        C4897ooooo0.OooOOOo(obj, "object");
        boolean z = obj instanceof OooOO0O;
        boolean z2 = obj instanceof InterfaceC4892ooooOoOo;
        if (z && z2) {
            return new DefaultLifecycleObserverAdapter((InterfaceC4892ooooOoOo) obj, (OooOO0O) obj);
        }
        if (z2) {
            return new DefaultLifecycleObserverAdapter((InterfaceC4892ooooOoOo) obj, null);
        }
        if (z) {
            return (OooOO0O) obj;
        }
        Class<?> cls = obj.getClass();
        OooOOO0 oooOOO0 = OooO00o;
        if (oooOOO0.OooO0Oo(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(obj);
        }
        List<Constructor<? extends OooO0o>> list = OooO0o0.get(cls);
        C4897ooooo0.OooOOO0(list);
        List<Constructor<? extends OooO0o>> list2 = list;
        if (list2.size() == 1) {
            return new SingleGeneratedAdapterObserver(oooOOO0.OooO00o(list2.get(0), obj));
        }
        int size = list2.size();
        OooO0o[] oooO0oArr = new OooO0o[size];
        for (int i = 0; i < size; i++) {
            oooO0oArr[i] = OooO00o.OooO00o(list2.get(i), obj);
        }
        return new CompositeGeneratedAdaptersObserver(oooO0oArr);
    }

    public final OooO0o OooO00o(Constructor<? extends OooO0o> constructor, Object obj) {
        try {
            OooO0o oooO0oNewInstance = constructor.newInstance(obj);
            C4897ooooo0.OooOOOO(oooO0oNewInstance, "{\n            constructo…tance(`object`)\n        }");
            return oooO0oNewInstance;
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    public final Constructor<? extends OooO0o> OooO0O0(Class<?> cls) {
        try {
            Package r1 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r1 != null ? r1.getName() : "";
            C4897ooooo0.OooOOOO(name, "fullPackage");
            if (name.length() != 0) {
                C4897ooooo0.OooOOOO(canonicalName, "name");
                canonicalName = canonicalName.substring(name.length() + 1);
                C4897ooooo0.OooOOOO(canonicalName, "this as java.lang.String).substring(startIndex)");
            }
            C4897ooooo0.OooOOOO(canonicalName, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
            String strOooO0OO = OooO0OO(canonicalName);
            if (name.length() != 0) {
                strOooO0OO = name + '.' + strOooO0OO;
            }
            Class<?> cls2 = Class.forName(strOooO0OO);
            C4897ooooo0.OooOOO(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor declaredConstructor = cls2.getDeclaredConstructor(cls);
            if (declaredConstructor.isAccessible()) {
                return declaredConstructor;
            }
            declaredConstructor.setAccessible(true);
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }

    public final int OooO0Oo(Class<?> cls) {
        Map<Class<?>, Integer> map = OooO0Oo;
        Integer num = map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int iOooO0oO = OooO0oO(cls);
        map.put(cls, Integer.valueOf(iOooO0oO));
        return iOooO0oO;
    }

    public final boolean OooO0o0(Class<?> cls) {
        return cls != null && InterfaceC2874o0o0000O.class.isAssignableFrom(cls);
    }

    public final int OooO0oO(Class<?> cls) {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends OooO0o> constructorOooO0O0 = OooO0O0(cls);
        if (constructorOooO0O0 != null) {
            OooO0o0.put(cls, C3112o0oooOo.OooOO0O(constructorOooO0O0));
            return 2;
        }
        if (OooO0O0.OooO0OO.OooO0Oo(cls)) {
            return 1;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (OooO0o0(superclass)) {
            C4897ooooo0.OooOOOO(superclass, "superclass");
            if (OooO0Oo(superclass) == 1) {
                return 1;
            }
            List<Constructor<? extends OooO0o>> list = OooO0o0.get(superclass);
            C4897ooooo0.OooOOO0(list);
            arrayList = new ArrayList(list);
        } else {
            arrayList = null;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        C4897ooooo0.OooOOOO(interfaces, "klass.interfaces");
        for (Class<?> cls2 : interfaces) {
            if (OooO0o0(cls2)) {
                C4897ooooo0.OooOOOO(cls2, "intrface");
                if (OooO0Oo(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                List<Constructor<? extends OooO0o>> list2 = OooO0o0.get(cls2);
                C4897ooooo0.OooOOO0(list2);
                arrayList.addAll(list2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        OooO0o0.put(cls, arrayList);
        return 2;
    }
}
