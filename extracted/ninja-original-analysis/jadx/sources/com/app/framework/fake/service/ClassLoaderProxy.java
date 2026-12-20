package com.app.framework.fake.service;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.app.framework.BlackBoxCore;
import com.app.framework.fake.hook.ClassInvocationStub;
import com.app.framework.fake.hook.MethodHook;
import com.app.framework.fake.hook.ProxyMethod;
import com.app.framework.utils.DexFileRecovery;
import com.ninja.engine.C3827oOoOO00o;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ClassLoaderProxy extends ClassInvocationStub {
    private static final String TAG = "ClassLoaderProxy";
    private static final Map<String, Class<?>> sClassCache = new HashMap();
    private static final Map<String, Boolean> sDexFileCache = new HashMap();
    private static final List<ClassLoader> sFallbackClassLoaders = new ArrayList();

    @ProxyMethod("findClass")
    public static class FindClass extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            String str = (String) objArr[0];
            Map map = ClassLoaderProxy.sClassCache;
            if (map.containsKey(str)) {
                return map.get(str);
            }
            if (ClassLoaderProxy.isProblematicClass(str)) {
                return null;
            }
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    map.put(str, (Class) objInvoke);
                    return objInvoke;
                }
            } catch (Exception e) {
                e.getMessage();
            }
            Class clsTryFallbackClassLoaders = ClassLoaderProxy.tryFallbackClassLoaders(str);
            if (clsTryFallbackClassLoaders == null) {
                return null;
            }
            ClassLoaderProxy.sClassCache.put(str, clsTryFallbackClassLoaders);
            return clsTryFallbackClassLoaders;
        }
    }

    @ProxyMethod("forName")
    public static class ForName extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            String str = (String) objArr[0];
            Map map = ClassLoaderProxy.sClassCache;
            if (map.containsKey(str)) {
                return map.get(str);
            }
            if (ClassLoaderProxy.isProblematicClass(str)) {
                return null;
            }
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    map.put(str, (Class) objInvoke);
                    return objInvoke;
                }
            } catch (Exception e) {
                e.getMessage();
            }
            Class clsTryFallbackClassLoaders = ClassLoaderProxy.tryFallbackClassLoaders(str);
            if (clsTryFallbackClassLoaders == null) {
                return null;
            }
            ClassLoaderProxy.sClassCache.put(str, clsTryFallbackClassLoaders);
            return clsTryFallbackClassLoaders;
        }
    }

    @ProxyMethod("loadClass")
    public static class LoadClass extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            String str = (String) objArr[0];
            if (objArr.length > 1) {
                ((Boolean) objArr[1]).getClass();
            }
            Map map = ClassLoaderProxy.sClassCache;
            if (map.containsKey(str)) {
                return map.get(str);
            }
            if (ClassLoaderProxy.isProblematicClass(str)) {
                return null;
            }
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    map.put(str, (Class) objInvoke);
                    return objInvoke;
                }
            } catch (Exception e) {
                e.getMessage();
            }
            Class clsTryFallbackClassLoaders = ClassLoaderProxy.tryFallbackClassLoaders(str);
            if (clsTryFallbackClassLoaders == null) {
                return null;
            }
            ClassLoaderProxy.sClassCache.put(str, clsTryFallbackClassLoaders);
            return clsTryFallbackClassLoaders;
        }
    }

    @ProxyMethod("loadDexFile")
    public static class LoadDexFile extends MethodHook {
        private String extractCorruptedFilePathFromError(Exception exc, Object obj) {
            int iIndexOf;
            try {
                String message = exc.getMessage();
                if (message != null && message.contains("/data/app/") && (iIndexOf = message.indexOf("/data/app/")) >= 0) {
                    int iIndexOf2 = message.indexOf(" ", iIndexOf);
                    if (iIndexOf2 < 0) {
                        iIndexOf2 = message.length();
                    }
                    return message.substring(iIndexOf, iIndexOf2);
                }
                try {
                    Field declaredField = obj.getClass().getDeclaredField("pathList");
                    declaredField.setAccessible(true);
                    Object obj2 = declaredField.get(obj);
                    if (obj2 == null) {
                        return null;
                    }
                    Field declaredField2 = obj2.getClass().getDeclaredField("dexElements");
                    declaredField2.setAccessible(true);
                    Object[] objArr = (Object[]) declaredField2.get(obj2);
                    if (objArr == null || objArr.length <= 0) {
                        return null;
                    }
                    Field declaredField3 = objArr[0].getClass().getDeclaredField("path");
                    declaredField3.setAccessible(true);
                    return (String) declaredField3.get(objArr[0]);
                } catch (Exception e) {
                    e.getMessage();
                    return null;
                }
            } catch (Exception e2) {
                e2.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            String strExtractCorruptedFilePathFromError;
            Object objCreateFallbackDexPathList;
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e) {
                String message = e.getMessage();
                if (message != null && message.contains("classes.dex") && message.contains("Entry not found") && (strExtractCorruptedFilePathFromError = extractCorruptedFilePathFromError(e, obj)) != null) {
                    DexFileRecovery.RecoveryResult recoveryResultRecoverDexFile = DexFileRecovery.recoverDexFile(strExtractCorruptedFilePathFromError);
                    if (recoveryResultRecoverDexFile.success && (objCreateFallbackDexPathList = ClassLoaderProxy.createFallbackDexPathList(obj, recoveryResultRecoverDexFile.recoveredFilePath)) != null) {
                        return objCreateFallbackDexPathList;
                    }
                }
                e.getMessage();
                return null;
            }
        }
    }

    @ProxyMethod("openDexFile")
    public static class OpenDexFile extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            String str = (String) objArr[0];
            if (!ClassLoaderProxy.isValidDexFile(str)) {
                String strRecoverDexFile = ClassLoaderProxy.recoverDexFile(str);
                if (strRecoverDexFile == null) {
                    return null;
                }
                objArr[0] = strRecoverDexFile;
            }
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }
    }

    public ClassLoaderProxy() {
        initializeFallbackClassLoaders();
    }

    public static void clearClassCache() {
        sClassCache.clear();
        sDexFileCache.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object createFallbackDexPathList(Object obj, String str) {
        return null;
    }

    private static String findAlternativeApkFile(String str) {
        File[] fileArrListFiles;
        try {
            File parentFile = new File(str).getParentFile();
            if (parentFile == null || !parentFile.exists() || (fileArrListFiles = parentFile.listFiles()) == null) {
                return null;
            }
            for (File file : fileArrListFiles) {
                if (file.getName().endsWith(".apk") && file.length() > C3827oOoOO00o.OooO0o0) {
                    file.getAbsolutePath();
                    return file.getAbsolutePath();
                }
            }
            return null;
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    public static String getCacheStats() {
        return "Class Cache: " + sClassCache.size() + " entries, DEX Cache: " + sDexFileCache.size() + " entries";
    }

    private void initializeFallbackClassLoaders() {
        ClassLoader classLoader;
        try {
            Context context = BlackBoxCore.getContext();
            if (context != null && (classLoader = context.getClassLoader()) != null) {
                sFallbackClassLoaders.add(classLoader);
            }
            ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
            if (systemClassLoader != null) {
                sFallbackClassLoaders.add(systemClassLoader);
            }
            ClassLoader classLoader2 = Object.class.getClassLoader();
            if (classLoader2 != null) {
                sFallbackClassLoaders.add(classLoader2);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isProblematicClass(String str) {
        if (str == null) {
            return false;
        }
        return str.contains("kotlinx.coroutines.test") || str.contains("com.mediatek.perfservice") || str.contains("com.mediatek.powerhalmgr") || str.contains("androidx.datastore.preferences.protobuf") || str.contains("NewInstanceSchemaFull") || str.contains("ExtensionSchemaFull") || str.contains("org.robolectric") || str.contains("Robolectric") || str.contains("TestMainDispatcherFactory") || str.contains("PerfServiceWrapper") || str.contains("PowerHalMgrFactory");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isValidDexFile(String str) {
        if (str == null) {
            return false;
        }
        Map<String, Boolean> map = sDexFileCache;
        if (map.containsKey(str)) {
            return map.get(str).booleanValue();
        }
        try {
            File file = new File(str);
            if (!file.exists()) {
                map.put(str, Boolean.FALSE);
                return false;
            }
            if (!str.endsWith(".apk") && !str.endsWith(".zip")) {
                map.put(str, Boolean.TRUE);
                return true;
            }
            boolean zValidateApkFile = validateApkFile(file);
            map.put(str, Boolean.valueOf(zValidateApkFile));
            return zValidateApkFile;
        } catch (Exception e) {
            e.getMessage();
            sDexFileCache.put(str, Boolean.FALSE);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String recoverDexFile(String str) {
        ApplicationInfo applicationInfo;
        String str2;
        try {
            String strFindAlternativeApkFile = findAlternativeApkFile(str);
            if (strFindAlternativeApkFile != null) {
                return strFindAlternativeApkFile;
            }
            Context context = BlackBoxCore.getContext();
            if (context == null || (applicationInfo = context.getApplicationInfo()) == null || (str2 = applicationInfo.sourceDir) == null) {
                return null;
            }
            return str2;
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    private static Object recoverDexPathList(Object obj, Object[] objArr) {
        ApplicationInfo applicationInfo;
        String str;
        try {
            Context context = BlackBoxCore.getContext();
            if (context == null || (applicationInfo = context.getApplicationInfo()) == null || (str = applicationInfo.sourceDir) == null) {
                return null;
            }
            return createFallbackDexPathList(obj, str);
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Class<?> tryFallbackClassLoaders(String str) {
        Iterator<ClassLoader> it = sFallbackClassLoaders.iterator();
        while (it.hasNext()) {
            try {
                Class<?> clsLoadClass = it.next().loadClass(str);
                if (clsLoadClass != null) {
                    return clsLoadClass;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private static boolean validateApkFile(File file) {
        try {
            return file.length() > 1000;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public Object getWho() {
        return null;
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
