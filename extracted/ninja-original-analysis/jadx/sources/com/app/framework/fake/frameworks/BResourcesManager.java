package com.app.framework.fake.frameworks;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.app.framework.BlackBoxCore;
import com.app.framework.fake.hook.IInjectHook;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class BResourcesManager implements IInjectHook {
    private static final String TAG = "BResourcesManager";

    public static Object createSafeResourceManager(Context context) {
        try {
            Class<?> cls = Class.forName("android.app.ResourcesManager");
            Object objNewInstance = cls.newInstance();
            try {
                Field declaredField = cls.getDeclaredField("mDisableOverlayLoading");
                declaredField.setAccessible(true);
                declaredField.setBoolean(objNewInstance, true);
            } catch (Exception e) {
                e.getMessage();
            }
            return objNewInstance;
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }

    private static Object getPackageManager() {
        try {
            String str = BlackBoxCore.TAG;
            return BlackBoxCore.class.getMethod("getPackageManager", null).invoke(null, null);
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    private static String getPackageName(Object obj) {
        String packageNameSafely = getPackageNameSafely(obj);
        return packageNameSafely != null ? packageNameSafely : "";
    }

    private static String getPackageNameSafely(Object obj) {
        try {
            Field declaredField = obj.getClass().getDeclaredField("packageName");
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            if (obj2 != null) {
                return obj2.toString();
            }
        } catch (Exception e) {
            e.getMessage();
        }
        try {
            Object objInvoke = obj.getClass().getMethod("getPackageName", null).invoke(obj, null);
            if (objInvoke != null) {
                return objInvoke.toString();
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
        try {
            String string = obj.toString();
            if (string.contains("packageName=")) {
                int iIndexOf = string.indexOf("packageName=") + 12;
                int iIndexOf2 = string.indexOf(" ", iIndexOf);
                if (iIndexOf2 == -1) {
                    iIndexOf2 = string.length();
                }
                return string.substring(iIndexOf, iIndexOf2);
            }
        } catch (Exception e3) {
            e3.getMessage();
        }
        return null;
    }

    public static boolean isProblematicOverlayPath(String str) {
        return str != null && str.contains("/data/resource-cache/") && str.contains(".frro");
    }

    public static Object safeLoadAppIcon(Object obj) {
        Object packageManager;
        if (obj != null) {
            try {
                Integer num = (Integer) obj.getClass().getMethod("getIcon", null).invoke(obj, null);
                if (num != null && num.intValue() != 0 && (packageManager = getPackageManager()) != null) {
                    try {
                        Object objInvoke = packageManager.getClass().getMethod("getDrawable", String.class, Integer.TYPE, ApplicationInfo.class).invoke(packageManager, getPackageName(obj), num, obj);
                        if (objInvoke != null) {
                            return objInvoke;
                        }
                    } catch (Exception e) {
                        e.getMessage();
                    }
                }
                Method method = obj.getClass().getMethod("loadIcon", PackageManager.class);
                Object packageManager2 = getPackageManager();
                if (packageManager2 != null) {
                    return method.invoke(obj, packageManager2);
                }
            } catch (Exception e2) {
                e2.getMessage();
            }
        }
        return null;
    }

    public static String safeLoadAppLabel(Object obj) {
        Object objInvoke;
        Object packageManager;
        Object objInvoke2;
        if (obj == null) {
            return "Unknown App";
        }
        String packageNameSafely = getPackageNameSafely(obj);
        if (packageNameSafely != null && !packageNameSafely.isEmpty()) {
            return packageNameSafely;
        }
        try {
            Integer num = (Integer) obj.getClass().getMethod("getLabelRes", null).invoke(obj, null);
            if (num != null && num.intValue() != 0 && (packageManager = getPackageManager()) != null && (objInvoke2 = packageManager.getClass().getMethod("getText", String.class, Integer.TYPE, ApplicationInfo.class).invoke(packageManager, packageNameSafely, num, obj)) != null) {
                return objInvoke2.toString();
            }
            Method method = obj.getClass().getMethod("loadLabel", PackageManager.class);
            Object packageManager2 = getPackageManager();
            if (packageManager2 != null && (objInvoke = method.invoke(obj, packageManager2)) != null) {
                return objInvoke.toString();
            }
            return "Unknown App";
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public void injectHook() {
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
