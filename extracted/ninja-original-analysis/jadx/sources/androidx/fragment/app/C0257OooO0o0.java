package androidx.fragment.app;

import com.ninja.engine.C1714gt;
import com.ninja.engine.InterfaceC1485da;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: androidx.fragment.app.OooO0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0257OooO0o0 {
    public static final C1714gt<ClassLoader, C1714gt<String, Class<?>>> OooO00o = new C1714gt<>();

    public static boolean OooO0O0(@InterfaceC1485da ClassLoader classLoader, @InterfaceC1485da String str) {
        try {
            return Fragment.class.isAssignableFrom(OooO0OO(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @InterfaceC1485da
    public static Class<?> OooO0OO(@InterfaceC1485da ClassLoader classLoader, @InterfaceC1485da String str) throws ClassNotFoundException {
        C1714gt<ClassLoader, C1714gt<String, Class<?>>> c1714gt = OooO00o;
        C1714gt<String, Class<?>> c1714gt2 = c1714gt.get(classLoader);
        if (c1714gt2 == null) {
            c1714gt2 = new C1714gt<>();
            c1714gt.put(classLoader, c1714gt2);
        }
        Class<?> cls = c1714gt2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        c1714gt2.put(str, cls2);
        return cls2;
    }

    @InterfaceC1485da
    public static Class<? extends Fragment> OooO0Oo(@InterfaceC1485da ClassLoader classLoader, @InterfaceC1485da String str) {
        try {
            return OooO0OO(classLoader, str);
        } catch (ClassCastException e) {
            throw new Fragment.C0242OooOO0o("Unable to instantiate fragment " + str + ": make sure class is a valid subclass of Fragment", e);
        } catch (ClassNotFoundException e2) {
            throw new Fragment.C0242OooOO0o("Unable to instantiate fragment " + str + ": make sure class name exists", e2);
        }
    }

    @InterfaceC1485da
    public Fragment OooO00o(@InterfaceC1485da ClassLoader classLoader, @InterfaceC1485da String str) {
        try {
            return OooO0Oo(classLoader, str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new Fragment.C0242OooOO0o("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e);
        } catch (InstantiationException e2) {
            throw new Fragment.C0242OooOO0o("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e2);
        } catch (NoSuchMethodException e3) {
            throw new Fragment.C0242OooOO0o("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e3);
        } catch (InvocationTargetException e4) {
            throw new Fragment.C0242OooOO0o("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e4);
        }
    }
}
