package com.ninja.engine;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: renamed from: com.ninja.engine.o0O000O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2583o0O000O implements DF {
    public static boolean OooO0O0(Object obj) {
        Object objOooO0oO = OooO0oO(obj);
        return objOooO0oO == null || EF.OooO00o.OooO00o(objOooO0oO).OooO0OO() || OooO0Oo(objOooO0oO);
    }

    public static boolean OooO0Oo(Object obj) {
        return (obj instanceof Collection) || obj.getClass().isArray();
    }

    public static Object OooO0oO(Object obj) {
        if (obj.getClass().isArray()) {
            if (Array.getLength(obj) > 0) {
                return Array.get(obj, 0);
            }
            return null;
        }
        Collection collection = (Collection) obj;
        if (collection.size() > 0) {
            return collection.iterator().next();
        }
        return null;
    }

    @Override // com.ninja.engine.DF
    public boolean OooO0OO() {
        return false;
    }

    public Collection<?> OooO0o(Object obj) {
        if (!obj.getClass().isArray()) {
            return (Collection) obj;
        }
        ArrayList arrayList = new ArrayList(Array.getLength(obj));
        for (int i = 0; i < Array.getLength(obj); i++) {
            arrayList.add(Array.get(obj, i));
        }
        return arrayList;
    }
}
