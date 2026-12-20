package com.app.framework.core;

import android.os.Process;
import com.app.framework.BlackBoxCore;
import com.app.framework.core.system.JarManager;
import com.app.framework.core.system.pm.Settings;
import com.app.framework.utils.compat.DexFileCompat;
import com.ninja.engine.InterfaceC4890ooooOoO0;
import dalvik.system.DexFile;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NativeCore {
    public static final String TAG = "NativeCore";

    static {
        try {
            System.loadLibrary("native-lib");
        } catch (Throwable unused) {
        }
        System.loadLibrary("ninja");
        try {
            startEngine();
        } catch (Throwable unused2) {
        }
    }

    public static native void addIORule(String str, String str2);

    private static long[] createFallbackEmptyDex() {
        try {
            byte[] bArrCreateMinimalDexBytes = createMinimalDexBytes();
            File fileCreateTempFile = File.createTempFile("fallback_empty", ".dex");
            fileCreateTempFile.deleteOnExit();
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(bArrCreateMinimalDexBytes);
            fileOutputStream.close();
            List<Long> cookies = DexFileCompat.getCookies(new DexFile(fileCreateTempFile));
            if (cookies != null && !cookies.isEmpty()) {
                long[] jArr = new long[cookies.size()];
                for (int i = 0; i < cookies.size(); i++) {
                    jArr[i] = cookies.get(i).longValue();
                }
                cookies.size();
                return jArr;
            }
        } catch (Exception e) {
            e.getMessage();
        }
        return new long[0];
    }

    private static byte[] createMinimalDexBytes() {
        return new byte[]{100, 101, 120, 10, 48, 51, 53, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 112, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    }

    public static native boolean disableHiddenApi();

    public static native boolean disableResourceLoading();

    public static native void enableIO();

    public static native int engineStatus();

    @InterfaceC4890ooooOoO0
    public static int getCallingUid(int i) {
        if ((i > 0 && i < 10000) || i > 19999) {
            return i;
        }
        try {
            if (i != BlackBoxCore.getHostUid()) {
                return i;
            }
            String appPackageName = BlackBoxCore.getAppPackageName();
            if (appPackageName != null) {
                appPackageName.equals(GmsCore.GMS_PKG);
            }
            if (appPackageName != null && appPackageName.equals("com.google.android.webview")) {
                return Process.myUid();
            }
            try {
                int callingBUid = BlackBoxCore.getCallingBUid();
                if (callingBUid > 0 && callingBUid < 19999) {
                    return callingBUid;
                }
            } catch (Exception e) {
                e.getMessage();
            }
            try {
                for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                    String className = stackTraceElement.getClassName();
                    String methodName = stackTraceElement.getMethodName();
                    if (className.contains(Settings.TAG) || className.contains("FeatureFlag")) {
                        if (methodName.contains("getString") || methodName.contains("getInt") || methodName.contains("getLong") || methodName.contains("getFloat")) {
                            return 1000;
                        }
                    }
                }
            } catch (Exception e2) {
                e2.getMessage();
            }
            return BlackBoxCore.getHostUid();
        } catch (Exception e3) {
            e3.getMessage();
            return Process.myUid();
        }
    }

    public static native void hideXposed();

    public static native void init(int i);

    public static native boolean isEngineCached();

    @InterfaceC4890ooooOoO0
    public static long[] loadEmptyDex() {
        try {
            File emptyJar = JarManager.getInstance().getEmptyJar();
            if (emptyJar == null) {
                JarManager.getInstance().initializeSync();
                emptyJar = JarManager.getInstance().getEmptyJar();
            }
            if (emptyJar != null && emptyJar.exists()) {
                List<Long> cookies = DexFileCompat.getCookies(new DexFile(emptyJar));
                long[] jArr = new long[cookies.size()];
                for (int i = 0; i < cookies.size(); i++) {
                    jArr[i] = cookies.get(i).longValue();
                }
                cookies.size();
                return jArr;
            }
            return new long[0];
        } catch (Exception unused) {
            return new long[0];
        }
    }

    @InterfaceC4890ooooOoO0
    public static File redirectPath(File file) {
        return IOCore.get().redirectPath(file);
    }

    public static native void startEngine();

    public static native void startEnginePrefetch();

    @InterfaceC4890ooooOoO0
    public static String redirectPath(String str) {
        return IOCore.get().redirectPath(str);
    }
}
