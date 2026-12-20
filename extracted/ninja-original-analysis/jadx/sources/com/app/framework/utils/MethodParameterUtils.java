package com.app.framework.utils;

import com.app.framework.BlackBoxCore;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class MethodParameterUtils {
    public static Class<?>[] getAllInterface(Class cls) {
        HashSet hashSet = new HashSet();
        getAllInterfaces(cls, hashSet);
        Class<?>[] clsArr = new Class[hashSet.size()];
        hashSet.toArray(clsArr);
        return clsArr;
    }

    public static void getAllInterfaces(Class cls, HashSet<Class<?>> hashSet) {
        Class<?>[] interfaces = cls.getInterfaces();
        if (interfaces.length != 0) {
            hashSet.addAll(Arrays.asList(interfaces));
        }
        if (cls.getSuperclass() != Object.class) {
            getAllInterfaces(cls.getSuperclass(), hashSet);
        }
    }

    public static <T> T getFirstParam(Object[] objArr, Class<T> cls) {
        int iIndexOfFirst;
        if (objArr == null || (iIndexOfFirst = ArrayUtils.indexOfFirst(objArr, cls)) == -1) {
            return null;
        }
        return (T) objArr[iIndexOfFirst];
    }

    public static int getIndex(Object[] objArr, Class<?> cls) {
        return getIndex(objArr, cls, 0);
    }

    public static int getParamsIndex(Class[] clsArr, Class<?> cls) {
        for (int i = 0; i < clsArr.length; i++) {
            if (clsArr[i].equals(cls)) {
                return i;
            }
        }
        return -1;
    }

    public static void replaceAllAppPkg(Object[] objArr) {
        if (objArr == null) {
            return;
        }
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj != null && (obj instanceof String)) {
                if (BlackBoxCore.get().isInstalled((String) obj, BlackBoxCore.getUserId())) {
                    objArr[i] = BlackBoxCore.getHostPkg();
                }
            }
        }
    }

    public static String replaceFirstAppPkg(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj instanceof String) {
                String str = (String) obj;
                if (BlackBoxCore.get().isInstalled(str, BlackBoxCore.getUserId())) {
                    objArr[i] = BlackBoxCore.getHostPkg();
                    return str;
                }
            }
        }
        return null;
    }

    public static void replaceFirstUid(Object[] objArr) {
        if (objArr == null) {
            return;
        }
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if ((obj instanceof Integer) && ((Integer) obj).intValue() == BlackBoxCore.getBUid()) {
                objArr[i] = Integer.valueOf(BlackBoxCore.getHostUid());
            }
        }
    }

    public static String replaceLastAppPkg(Object[] objArr) {
        int iIndexOfLast = ArrayUtils.indexOfLast(objArr, String.class);
        if (iIndexOfLast == -1) {
            return null;
        }
        String str = (String) objArr[iIndexOfLast];
        if (BlackBoxCore.get().isInstalled(str, BlackBoxCore.getUserId())) {
            objArr[iIndexOfLast] = BlackBoxCore.getHostPkg();
        }
        return str;
    }

    public static void replaceLastUid(Object[] objArr) {
        int iIndexOfLast = ArrayUtils.indexOfLast(objArr, Integer.class);
        if (iIndexOfLast == -1 || ((Integer) objArr[iIndexOfLast]).intValue() != BlackBoxCore.getBUid()) {
            return;
        }
        objArr[iIndexOfLast] = Integer.valueOf(BlackBoxCore.getHostUid());
    }

    public static String replaceSequenceAppPkg(Object[] objArr, int i) {
        int iIndexOf = ArrayUtils.indexOf(objArr, String.class, i);
        if (iIndexOf == -1) {
            return null;
        }
        String str = (String) objArr[iIndexOf];
        if (BlackBoxCore.get().isInstalled(str, BlackBoxCore.getUserId())) {
            objArr[iIndexOf] = BlackBoxCore.getHostPkg();
        }
        return str;
    }

    public static int toInt(Object obj) {
        return obj instanceof Long ? ((Long) obj).intValue() : ((Integer) obj).intValue();
    }

    public static int getIndex(Object[] objArr, Class<?> cls, int i) {
        while (i < objArr.length) {
            Object obj = objArr[i];
            if ((obj != null && obj.getClass() == cls) || cls.isInstance(obj)) {
                return i;
            }
            i++;
        }
        return -1;
    }
}
