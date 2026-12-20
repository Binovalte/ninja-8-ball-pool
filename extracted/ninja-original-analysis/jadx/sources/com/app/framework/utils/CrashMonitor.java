package com.app.framework.utils;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.app.framework.BlackBoxCore;
import com.app.framework.app.BActivityThread;
import com.ninja.engine.C3819oOoO0oo;
import com.ninja.engine.OO0O00O;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class CrashMonitor {
    private static final String TAG = "CrashMonitor";
    private static boolean sIsInitialized = false;
    private static Handler sMainHandler;
    private static final AtomicInteger sTotalCrashes = new AtomicInteger(0);
    private static final AtomicInteger sJavaCrashes = new AtomicInteger(0);
    private static final AtomicInteger sNativeCrashes = new AtomicInteger(0);
    private static final AtomicInteger sRecoveredCrashes = new AtomicInteger(0);
    private static final Map<String, CrashInfo> sCrashHistory = new HashMap();
    private static final Map<String, RecoveryStrategy> sRecoveryStrategies = new HashMap();
    private static boolean sIsMonitoring = false;

    public static class CrashInfo {
        public final String crashType;
        public final String errorMessage;
        public final String packageName;
        public final String stackTrace;
        public final long timestamp = System.currentTimeMillis();
        public final boolean wasRecovered;

        public CrashInfo(String str, String str2, String str3, String str4, boolean z) {
            this.crashType = str;
            this.packageName = str2;
            this.errorMessage = str3;
            this.stackTrace = str4;
            this.wasRecovered = z;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Crash[");
            sb.append(this.crashType);
            sb.append("] ");
            sb.append(this.packageName);
            sb.append(" - ");
            sb.append(this.wasRecovered ? "RECOVERED" : "FAILED");
            sb.append(" at ");
            sb.append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(this.timestamp)));
            return sb.toString();
        }
    }

    public static class DexCorruptionRecovery implements RecoveryStrategy {
        private DexCorruptionRecovery() {
        }

        @Override // com.app.framework.utils.CrashMonitor.RecoveryStrategy
        public boolean attemptRecovery(CrashInfo crashInfo) {
            return true;
        }

        @Override // com.app.framework.utils.CrashMonitor.RecoveryStrategy
        public boolean canHandle(String str, String str2) {
            return str2 != null && (str2.contains("classes.dex") || str2.contains("ClassNotFoundException"));
        }

        @Override // com.app.framework.utils.CrashMonitor.RecoveryStrategy
        public String getName() {
            return "DEX Corruption Recovery";
        }

        @Override // com.app.framework.utils.CrashMonitor.RecoveryStrategy
        public int getPriority() {
            return 80;
        }
    }

    public static class JavaExceptionRecovery implements RecoveryStrategy {
        private JavaExceptionRecovery() {
        }

        @Override // com.app.framework.utils.CrashMonitor.RecoveryStrategy
        public boolean attemptRecovery(CrashInfo crashInfo) {
            return true;
        }

        @Override // com.app.framework.utils.CrashMonitor.RecoveryStrategy
        public boolean canHandle(String str, String str2) {
            return str.equals("JavaException");
        }

        @Override // com.app.framework.utils.CrashMonitor.RecoveryStrategy
        public String getName() {
            return "Java Exception Recovery";
        }

        @Override // com.app.framework.utils.CrashMonitor.RecoveryStrategy
        public int getPriority() {
            return 100;
        }
    }

    public static class MemoryCrashRecovery implements RecoveryStrategy {
        private MemoryCrashRecovery() {
        }

        @Override // com.app.framework.utils.CrashMonitor.RecoveryStrategy
        public boolean attemptRecovery(CrashInfo crashInfo) {
            try {
                System.gc();
                return true;
            } catch (Exception e) {
                e.getMessage();
                return false;
            }
        }

        @Override // com.app.framework.utils.CrashMonitor.RecoveryStrategy
        public boolean canHandle(String str, String str2) {
            return str2 != null && (str2.contains("OutOfMemoryError") || str2.contains("Memory") || str2.contains("SIGSEGV"));
        }

        @Override // com.app.framework.utils.CrashMonitor.RecoveryStrategy
        public String getName() {
            return "Memory Crash Recovery";
        }

        @Override // com.app.framework.utils.CrashMonitor.RecoveryStrategy
        public int getPriority() {
            return 60;
        }
    }

    public static class NativeCrashRecovery implements RecoveryStrategy {
        private NativeCrashRecovery() {
        }

        @Override // com.app.framework.utils.CrashMonitor.RecoveryStrategy
        public boolean attemptRecovery(CrashInfo crashInfo) {
            return true;
        }

        @Override // com.app.framework.utils.CrashMonitor.RecoveryStrategy
        public boolean canHandle(String str, String str2) {
            return str.equals("NativeCrash");
        }

        @Override // com.app.framework.utils.CrashMonitor.RecoveryStrategy
        public String getName() {
            return "Native Crash Recovery";
        }

        @Override // com.app.framework.utils.CrashMonitor.RecoveryStrategy
        public int getPriority() {
            return 90;
        }
    }

    public interface RecoveryStrategy {
        boolean attemptRecovery(CrashInfo crashInfo);

        boolean canHandle(String str, String str2);

        String getName();

        int getPriority();
    }

    public static class WebViewCrashRecovery implements RecoveryStrategy {
        private WebViewCrashRecovery() {
        }

        @Override // com.app.framework.utils.CrashMonitor.RecoveryStrategy
        public boolean attemptRecovery(CrashInfo crashInfo) {
            return true;
        }

        @Override // com.app.framework.utils.CrashMonitor.RecoveryStrategy
        public boolean canHandle(String str, String str2) {
            return str2 != null && (str2.contains("WebView") || str2.contains("webview"));
        }

        @Override // com.app.framework.utils.CrashMonitor.RecoveryStrategy
        public String getName() {
            return "WebView Crash Recovery";
        }

        @Override // com.app.framework.utils.CrashMonitor.RecoveryStrategy
        public int getPriority() {
            return 70;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void analyzeCrashPatterns() {
        try {
            Map<String, CrashInfo> map = sCrashHistory;
            if (map.isEmpty()) {
                return;
            }
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            for (CrashInfo crashInfo : map.values()) {
                String str = crashInfo.crashType;
                map2.put(str, Integer.valueOf(((Integer) map2.getOrDefault(str, 0)).intValue() + 1));
                String str2 = crashInfo.packageName;
                map3.put(str2, Integer.valueOf(((Integer) map3.getOrDefault(str2, 0)).intValue() + 1));
            }
            map2.toString();
            map3.toString();
            for (Map.Entry entry : map2.entrySet()) {
                if (((Integer) entry.getValue()).intValue() > 5) {
                    Objects.toString(entry.getValue());
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private static boolean attemptCrashRecovery(CrashInfo crashInfo) {
        try {
            String str = crashInfo.crashType;
            for (RecoveryStrategy recoveryStrategy : sRecoveryStrategies.values()) {
                if (recoveryStrategy.canHandle(crashInfo.crashType, crashInfo.errorMessage)) {
                    recoveryStrategy.getName();
                    if (recoveryStrategy.attemptRecovery(crashInfo)) {
                        recoveryStrategy.getName();
                        return true;
                    }
                    recoveryStrategy.getName();
                }
            }
            return false;
        } catch (Exception e) {
            e.getMessage();
            return false;
        }
    }

    public static void clearCrashHistory() {
        sCrashHistory.clear();
        sTotalCrashes.set(0);
        sJavaCrashes.set(0);
        sNativeCrashes.set(0);
        sRecoveredCrashes.set(0);
    }

    private static CrashInfo createCrashInfo(String str, Thread thread, Throwable th) {
        try {
            return new CrashInfo(str, getCurrentPackageName(), th != null ? th.getMessage() : "Unknown error", getStackTrace(th), false);
        } catch (Exception e) {
            e.getMessage();
            return new CrashInfo(str, C3819oOoO0oo.OooO00o, "Error creating crash info", "", false);
        }
    }

    public static String getCrashStats() {
        StringBuilder sb = new StringBuilder("Crash Statistics:\nTotal Crashes: ");
        AtomicInteger atomicInteger = sTotalCrashes;
        sb.append(atomicInteger.get());
        sb.append("\nJava Crashes: ");
        sb.append(sJavaCrashes.get());
        sb.append("\nNative Crashes: ");
        sb.append(sNativeCrashes.get());
        sb.append("\nRecovered Crashes: ");
        AtomicInteger atomicInteger2 = sRecoveredCrashes;
        sb.append(atomicInteger2.get());
        sb.append("\nRecovery Rate: ");
        sb.append(String.format("%.1f%%", Double.valueOf(atomicInteger.get() > 0 ? (((double) atomicInteger2.get()) / ((double) atomicInteger.get())) * 100.0d : 0.0d)));
        return sb.toString();
    }

    private static String getCurrentPackageName() {
        try {
            try {
                return BActivityThread.getAppPackageName();
            } catch (Exception unused) {
                return C3819oOoO0oo.OooO00o;
            }
        } catch (Exception unused2) {
            Context context = BlackBoxCore.getContext();
            return context != null ? context.getPackageName() : C3819oOoO0oo.OooO00o;
        }
    }

    private static String getStackTrace(Throwable th) {
        if (th == null) {
            return "";
        }
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            return stringWriter.toString();
        } catch (Exception e) {
            return "Error getting stack trace: " + e.getMessage();
        }
    }

    public static String getStatus() {
        return "Crash Monitoring Status:\nInitialized: " + sIsInitialized + "\nMonitoring: " + sIsMonitoring + "\nRecovery Strategies: " + sRecoveryStrategies.size() + "\nCrash History Size: " + sCrashHistory.size() + "\n\n" + getCrashStats();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0049 A[Catch: Exception -> 0x0010, TryCatch #0 {Exception -> 0x0010, blocks: (B:2:0x0000, B:4:0x000d, B:10:0x001c, B:11:0x001f, B:13:0x0049, B:14:0x0061, B:7:0x0012, B:9:0x001a), top: B:18:0x0000 }] */
    public static void handleCrash(String str, Thread thread, Throwable th) {
        AtomicInteger atomicInteger;
        CrashInfo crashInfoCreateCrashInfo;
        String str2;
        Map<String, CrashInfo> map;
        try {
            sTotalCrashes.incrementAndGet();
            if (!str.equals("JavaException")) {
                if (str.equals("NativeCrash")) {
                    atomicInteger = sNativeCrashes;
                }
                crashInfoCreateCrashInfo = createCrashInfo(str, thread, th);
                Objects.toString(crashInfoCreateCrashInfo);
                str2 = str + "_" + System.currentTimeMillis();
                map = sCrashHistory;
                map.put(str2, crashInfoCreateCrashInfo);
                if (attemptCrashRecovery(crashInfoCreateCrashInfo)) {
                    sRecoveredCrashes.incrementAndGet();
                    CrashInfo crashInfo = new CrashInfo(crashInfoCreateCrashInfo.crashType, crashInfoCreateCrashInfo.packageName, crashInfoCreateCrashInfo.errorMessage, crashInfoCreateCrashInfo.stackTrace, true);
                    map.put(str2, crashInfo);
                    crashInfoCreateCrashInfo = crashInfo;
                }
                writeCrashLog(crashInfoCreateCrashInfo);
            }
            atomicInteger = sJavaCrashes;
            atomicInteger.incrementAndGet();
            crashInfoCreateCrashInfo = createCrashInfo(str, thread, th);
            Objects.toString(crashInfoCreateCrashInfo);
            str2 = str + "_" + System.currentTimeMillis();
            map = sCrashHistory;
            map.put(str2, crashInfoCreateCrashInfo);
            if (attemptCrashRecovery(crashInfoCreateCrashInfo)) {
                sRecoveredCrashes.incrementAndGet();
                CrashInfo crashInfo2 = new CrashInfo(crashInfoCreateCrashInfo.crashType, crashInfoCreateCrashInfo.packageName, crashInfoCreateCrashInfo.errorMessage, crashInfoCreateCrashInfo.stackTrace, true);
                map.put(str2, crashInfo2);
                crashInfoCreateCrashInfo = crashInfo2;
            }
            writeCrashLog(crashInfoCreateCrashInfo);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public static void initialize() {
        if (sIsInitialized) {
            return;
        }
        try {
            sMainHandler = new Handler(Looper.getMainLooper());
            registerRecoveryStrategies();
            installGlobalCrashHandlers();
            startMonitoring();
            sIsInitialized = true;
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private static void installGlobalCrashHandlers() {
        try {
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.app.framework.utils.CrashMonitor.1
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public void uncaughtException(Thread thread, Throwable th) {
                    CrashMonitor.handleCrash("JavaException", thread, th);
                }
            });
            installSystemErrorHandler();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private static void installSystemErrorHandler() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void performHealthCheck() {
        try {
            Runtime runtime = Runtime.getRuntime();
            double dFreeMemory = ((runtime.totalMemory() - runtime.freeMemory()) / runtime.maxMemory()) * 100.0d;
            if (dFreeMemory > 80.0d) {
                String.format("%.1f%%", Double.valueOf(dFreeMemory));
                System.gc();
            }
            ThreadGroup threadGroup = Thread.currentThread().getThreadGroup();
            while (threadGroup.getParent() != null) {
                threadGroup = threadGroup.getParent();
            }
            threadGroup.activeCount();
            String.format("%.1f%%", Double.valueOf(dFreeMemory));
        } catch (Exception e) {
            e.getMessage();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void registerRecoveryStrategies() {
        try {
            Map<String, RecoveryStrategy> map = sRecoveryStrategies;
            map.put("JavaException", new JavaExceptionRecovery());
            map.put("NativeCrash", new NativeCrashRecovery());
            map.put("DexCorruption", new DexCorruptionRecovery());
            map.put("WebViewCrash", new WebViewCrashRecovery());
            map.put("MemoryCrash", new MemoryCrashRecovery());
            map.size();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private static void startCrashPatternAnalysis() {
        Handler handler = sMainHandler;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: com.app.framework.utils.CrashMonitor.3
                @Override // java.lang.Runnable
                public void run() {
                    CrashMonitor.analyzeCrashPatterns();
                    CrashMonitor.sMainHandler.postDelayed(this, 60000L);
                }
            }, 60000L);
        }
    }

    private static void startMonitoring() {
        if (sIsMonitoring) {
            return;
        }
        try {
            sIsMonitoring = true;
            startPeriodicHealthChecks();
            startCrashPatternAnalysis();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private static void startPeriodicHealthChecks() {
        Handler handler = sMainHandler;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: com.app.framework.utils.CrashMonitor.2
                @Override // java.lang.Runnable
                public void run() {
                    CrashMonitor.performHealthCheck();
                    CrashMonitor.sMainHandler.postDelayed(this, OO0O00O.OooO00o);
                }
            }, OO0O00O.OooO00o);
        }
    }

    private static void writeCrashLog(CrashInfo crashInfo) {
        try {
            Context context = BlackBoxCore.getContext();
            if (context == null) {
                return;
            }
            File file = new File(context.getFilesDir(), "crash_logs");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, "crash_" + new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date(crashInfo.timestamp)) + ".log");
            PrintWriter printWriter = new PrintWriter(new FileWriter(file2));
            try {
                printWriter.println("=== CRASH LOG ===");
                printWriter.println("Timestamp: " + new Date(crashInfo.timestamp));
                printWriter.println("Crash Type: " + crashInfo.crashType);
                printWriter.println("Package: " + crashInfo.packageName);
                printWriter.println("Error: " + crashInfo.errorMessage);
                printWriter.println("Recovered: " + crashInfo.wasRecovered);
                printWriter.println("=== STACK TRACE ===");
                printWriter.println(crashInfo.stackTrace);
                printWriter.println("=== END ===");
                printWriter.close();
                file2.getAbsolutePath();
            } catch (Throwable th) {
                try {
                    printWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
