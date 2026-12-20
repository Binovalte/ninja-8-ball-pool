package com.app.framework.utils.compat;

import com.ninja.engine.BO;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.C3065o0oo0ooo;
import com.ninja.engine.InterfaceC1884jO;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ParceledListSliceCompat {
    public static Object create(List<?> list) {
        Object obj_new = ((BO) C2762o0OOoOO.create(BO.class, null, false))._new(list);
        if (obj_new != null) {
            return obj_new;
        }
        Object obj_new2 = ((BO) C2762o0OOoOO.create(BO.class, null, false))._new();
        Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC1884jO) C2762o0OOoOO.create(InterfaceC1884jO.class, obj_new2, false)).append(it.next());
        }
        ((InterfaceC1884jO) C2762o0OOoOO.create(InterfaceC1884jO.class, obj_new2, false)).setLastSlice(true);
        return obj_new2;
    }

    public static boolean isParceledListSlice(Object obj) {
        return obj != null && obj.getClass() == C3065o0oo0ooo.classReady((Class<?>) InterfaceC1884jO.class);
    }

    public static boolean isReturnParceledListSlice(Method method) {
        return method != null && method.getReturnType() == C3065o0oo0ooo.classReady((Class<?>) InterfaceC1884jO.class);
    }
}
