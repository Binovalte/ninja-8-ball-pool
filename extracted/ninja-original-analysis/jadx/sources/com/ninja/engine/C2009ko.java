package com.ninja.engine;

import android.app.Application;
import androidx.lifecycle.C0269OooOOo;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.ko, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public final class C2009ko {

    @InterfaceC1993ka
    public static final List<Class<?>> OooO00o = C3114o0oooOoO.Oooo0oo(Application.class, C0269OooOOo.class);

    @InterfaceC1993ka
    public static final List<Class<?>> OooO0O0 = C3112o0oooOo.OooOO0O(C0269OooOOo.class);

    @InterfaceC0687Ja
    public static final <T> Constructor<T> OooO0OO(@InterfaceC1993ka Class<T> cls, @InterfaceC1993ka List<? extends Class<?>> list) {
        C4897ooooo0.OooOOOo(cls, "modelClass");
        C4897ooooo0.OooOOOo(list, "signature");
        Object[] constructors = cls.getConstructors();
        C4897ooooo0.OooOOOO(constructors, "modelClass.constructors");
        for (Object obj : constructors) {
            Constructor<T> constructor = (Constructor<T>) obj;
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            C4897ooooo0.OooOOOO(parameterTypes, "constructor.parameterTypes");
            List listOo0o0oO = C2585o0O000o.oo0o0oO(parameterTypes);
            if (C4897ooooo0.OooO0oO(list, listOo0o0oO)) {
                C4897ooooo0.OooOOO(constructor, "null cannot be cast to non-null type java.lang.reflect.Constructor<T of androidx.lifecycle.SavedStateViewModelFactoryKt.findMatchingConstructor>");
                return constructor;
            }
            if (list.size() == listOo0o0oO.size() && listOo0o0oO.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final <T extends AbstractC5596zG> T OooO0Oo(@InterfaceC1993ka Class<T> cls, @InterfaceC1993ka Constructor<T> constructor, @InterfaceC1993ka Object... objArr) {
        C4897ooooo0.OooOOOo(cls, "modelClass");
        C4897ooooo0.OooOOOo(constructor, "constructor");
        C4897ooooo0.OooOOOo(objArr, "params");
        try {
            return constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Failed to access " + cls, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e3.getCause());
        }
    }
}
