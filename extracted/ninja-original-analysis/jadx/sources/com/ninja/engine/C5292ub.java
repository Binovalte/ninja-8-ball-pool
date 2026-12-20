package com.ninja.engine;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.ub, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5292ub implements DF {
    public static final DF OooO00o = new C5292ub();

    public static Object OooO0O0(Field field, Object obj) {
        Object obj2;
        boolean zIsAccessible = field.isAccessible();
        field.setAccessible(true);
        try {
            obj2 = field.get(obj);
        } catch (IllegalAccessException unused) {
            obj2 = null;
        }
        field.setAccessible(zIsAccessible);
        return obj2;
    }

    public static Set<Field> OooO0Oo(Class<?> cls) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(cls.getDeclaredFields()));
        while (cls != Object.class) {
            linkedHashSet.addAll(Arrays.asList(cls.getDeclaredFields()));
            cls = cls.getSuperclass();
        }
        OooO0o(linkedHashSet);
        return linkedHashSet;
    }

    public static void OooO0o(Set<Field> set) {
        Iterator<Field> it = set.iterator();
        while (it.hasNext()) {
            Field next = it.next();
            if ((Modifier.isFinal(next.getModifiers()) && Modifier.isStatic(next.getModifiers())) || next.isSynthetic() || Modifier.isTransient(next.getModifiers())) {
                it.remove();
            }
        }
    }

    @Override // com.ninja.engine.DF
    public void OooO00o(Object obj, C2046lK c2046lK) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Field field : OooO0Oo(obj.getClass())) {
            linkedHashMap.put(field.getName(), OooO0O0(field, obj));
        }
        G0.OooO00o.OooO00o(linkedHashMap, c2046lK);
    }

    @Override // com.ninja.engine.DF
    public boolean OooO0OO() {
        return false;
    }

    @Override // com.ninja.engine.DF
    public boolean OooO0o0(Object obj) {
        return true;
    }
}
