package com.ninja.engine;

import java.lang.reflect.Type;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.zh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5618zh {
    public static final Map<Class<?>, Class<?>> OooO00o;
    public static final Map<Class<?>, Class<?>> OooO0O0;

    static {
        HashMap map = new HashMap(16);
        HashMap map2 = new HashMap(16);
        OooO00o(map, map2, Boolean.TYPE, Boolean.class);
        OooO00o(map, map2, Byte.TYPE, Byte.class);
        OooO00o(map, map2, Character.TYPE, Character.class);
        OooO00o(map, map2, Double.TYPE, Double.class);
        OooO00o(map, map2, Float.TYPE, Float.class);
        OooO00o(map, map2, Integer.TYPE, Integer.class);
        OooO00o(map, map2, Long.TYPE, Long.class);
        OooO00o(map, map2, Short.TYPE, Short.class);
        OooO00o(map, map2, Void.TYPE, Void.class);
        OooO00o = Collections.unmodifiableMap(map);
        OooO0O0 = Collections.unmodifiableMap(map2);
    }

    public C5618zh() {
        throw new UnsupportedOperationException();
    }

    public static void OooO00o(Map<Class<?>, Class<?>> map, Map<Class<?>, Class<?>> map2, Class<?> cls, Class<?> cls2) {
        map.put(cls, cls2);
        map2.put(cls2, cls);
    }

    public static boolean OooO0O0(Type type) {
        return OooO00o.containsKey(type);
    }

    public static boolean OooO0OO(Type type) {
        return OooO0O0.containsKey(OooO00o.OooO0O0(type));
    }

    public static <T> Class<T> OooO0Oo(Class<T> cls) {
        Class<T> cls2 = (Class) OooO0O0.get(OooO00o.OooO0O0(cls));
        return cls2 == null ? cls : cls2;
    }

    public static <T> Class<T> OooO0o0(Class<T> cls) {
        Class<T> cls2 = (Class) OooO00o.get(OooO00o.OooO0O0(cls));
        return cls2 == null ? cls : cls2;
    }
}
