package com.app.framework;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.provider.Settings;
import android.view.WindowManager;
import androidx.appcompat.widget.OooO0O0;
import androidx.recyclerview.widget.RecyclerView;
import com.android.volley.toolbox.HttpHeaderParser;
import com.app.framework.BlackBoxCore;
import com.app.framework.app.BActivityThread;
import com.app.framework.app.LauncherActivity;
import com.app.framework.app.configuration.AppLifecycleCallback;
import com.app.framework.app.configuration.ClientConfiguration;
import com.app.framework.closecode.Entry;
import com.app.framework.core.GmsCore;
import com.app.framework.core.NativeCore;
import com.app.framework.core.env.BEnvironment;
import com.app.framework.core.system.DaemonService;
import com.app.framework.core.system.ServiceManager;
import com.app.framework.core.system.am.ActivityRecord;
import com.app.framework.core.system.am.ActivityStack;
import com.app.framework.core.system.am.TaskRecord;
import com.app.framework.core.system.user.BUserInfo;
import com.app.framework.entity.AppConfig;
import com.app.framework.entity.pm.InstallOption;
import com.app.framework.entity.pm.InstallResult;
import com.app.framework.entity.pm.InstalledModule;
import com.app.framework.fake.delegate.ContentProviderDelegate;
import com.app.framework.fake.frameworks.BActivityManager;
import com.app.framework.fake.frameworks.BJobManager;
import com.app.framework.fake.frameworks.BPackageManager;
import com.app.framework.fake.frameworks.BStorageManager;
import com.app.framework.fake.frameworks.BUserManager;
import com.app.framework.fake.frameworks.BXposedManager;
import com.app.framework.fake.hook.HookManager;
import com.app.framework.proxy.ProxyManifest;
import com.app.framework.proxy.ProxyVpnService;
import com.app.framework.utils.CrashMonitor;
import com.app.framework.utils.DexCrashPrevention;
import com.app.framework.utils.NativeCrashPrevention;
import com.app.framework.utils.Reflector;
import com.app.framework.utils.ShellUtils;
import com.app.framework.utils.SimpleCrashFix;
import com.app.framework.utils.SocialMediaAppCrashPrevention;
import com.app.framework.utils.StackTraceFilter;
import com.app.framework.utils.compat.BuildCompat;
import com.app.framework.utils.compat.BundleCompat;
import com.app.framework.utils.compat.XposedParserCompat;
import com.app.framework.utils.provider.ProviderCall;
import com.ninja.engine.C2746o0OOo000;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.C3819oOoO0oo;
import com.ninja.engine.C4463ooO0Oooo;
import com.ninja.engine.FM;
import com.ninja.engine.InterfaceC1811iL;
import com.ninja.engine.InterfaceC4889ooooOoO;
import com.ninja.engine.ViewOnLongClickListenerC5149sA;
import com.ninja.engine.oO000000;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import me.weishu.reflection.Reflection;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"StaticFieldLeak", "NewApi"})
public class BlackBoxCore extends ClientConfiguration {
    private static final long ANR_HEARTBEAT_MS = 1000;
    private static final long ANR_POLL_MS = 2000;
    private static final long ANR_TIMEOUT_MS = 10000;
    private static final long SERVICE_INIT_TIMEOUT_MS = 10000;
    public static final String TAG = "BlackBoxCore";
    private static volatile boolean sAnrWatchdogStarted;
    private static final BlackBoxCore sBlackBoxCore = new BlackBoxCore();
    private static Context sContext;
    private static volatile boolean sCrashHandlerInstalled;
    private static volatile String sLogcatUploadUrl;
    private static volatile boolean sStartupLogcatBootstrapDone;
    private volatile boolean mAnrReported;
    private ClientConfiguration mClientConfiguration;
    private volatile File mCurrentLogcatFile;
    private Thread.UncaughtExceptionHandler mExceptionHandler;
    private volatile Process mLogcatProcess;
    private volatile long mMainThreadHeartbeatMs;
    private ProcessType mProcessType;
    private final Map<String, IBinder> mServices = new HashMap();
    private final List<AppLifecycleCallback> mAppLifecycleCallbacks = new ArrayList();
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final int mHostUid = Process.myUid();
    private final int mHostUserId = ((FM) C2762o0OOoOO.create(FM.class, null, false)).myUserId().intValue();
    private boolean mServicesInitialized = false;
    private long mLastServiceInitAttempt = 0;
    private final List<Runnable> mServiceAvailableCallbacks = new ArrayList();
    private final Object mServiceCallbackLock = new Object();
    private int mCurrentAppUid = -1;
    private String mCurrentAppPackage = null;
    private boolean mIsSandboxedEnvironment = false;

    public enum ProcessType {
        Server,
        BAppClient,
        Main
    }

    static {
        try {
            SimpleCrashFix.installSimpleFix();
            StackTraceFilter.install();
            SocialMediaAppCrashPrevention.initialize();
            DexCrashPrevention.initialize();
            NativeCrashPrevention.initialize();
            CrashMonitor.initialize();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void appendAnrInfo(File file, long j) {
        try {
            FileWriter fileWriter = new FileWriter(file, true);
            try {
                fileWriter.write("\n\n=== POTENTIAL ANR DETECTED ===\n");
                fileWriter.write("Time: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date()) + ShellUtils.COMMAND_LINE_END);
                fileWriter.write("Main thread stalled ms: " + j + ShellUtils.COMMAND_LINE_END);
                Thread thread = Looper.getMainLooper().getThread();
                fileWriter.write("Main thread name: " + thread.getName() + ShellUtils.COMMAND_LINE_END);
                fileWriter.write("Main thread state: " + thread.getState() + ShellUtils.COMMAND_LINE_END);
                fileWriter.write("Main thread stack:\n");
                for (StackTraceElement stackTraceElement : thread.getStackTrace()) {
                    fileWriter.write("    at " + stackTraceElement.toString() + ShellUtils.COMMAND_LINE_END);
                }
                fileWriter.write("==============================\n");
                fileWriter.close();
            } catch (Throwable th) {
                try {
                    fileWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void appendCrashInfo(File file, Throwable th) {
        try {
            FileWriter fileWriter = new FileWriter(file, true);
            try {
                fileWriter.write("\n\n=== CRASH DETECTED ===\n");
                fileWriter.write("Time: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date()) + ShellUtils.COMMAND_LINE_END);
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                fileWriter.write(stringWriter.toString());
                fileWriter.write("======================\n");
                fileWriter.close();
            } catch (Throwable th2) {
                try {
                    fileWriter.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void bootstrapStartupLogcatCapture(final Context context) {
        if (context == null || sStartupLogcatBootstrapDone) {
            return;
        }
        sStartupLogcatBootstrapDone = true;
        new Thread(new Runnable() { // from class: com.ninja.engine.o0OOo0o
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.lambda$bootstrapStartupLogcatCapture$3(context);
            }
        }, "StartupLogcatBootstrap").start();
    }

    private void cleanStalePendingLogcats(Context context) {
        File[] fileArrListFiles;
        try {
            File file = new File(context.getCacheDir(), "logcat_pending");
            if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    if (System.currentTimeMillis() - file2.lastModified() > 172800000) {
                        file2.delete();
                    }
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private IBinder createFallbackService(String str) {
        return null;
    }

    public static BActivityThread currentActivityThread() {
        try {
            return BActivityThread.currentActivityThread();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private void dumpLogcatSnapshot(File file) {
        if (file == null) {
            return;
        }
        try {
            InputStream inputStream = Runtime.getRuntime().exec("logcat -d").getInputStream();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file, true);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            fileOutputStream.close();
                            inputStream.close();
                            return;
                        }
                        fileOutputStream.write(bArr, 0, i);
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th4;
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public static void ensureActivityContext(Activity activity) {
        try {
            BActivityThread.ensureActivityContext(activity);
        } catch (Exception unused) {
        }
    }

    private static void ensureProperInitialization() {
        try {
            try {
                NativeCore.init(Build.VERSION.SDK_INT);
            } catch (Exception e) {
                e.getMessage();
            }
            try {
                ServiceManager.initVirtualManagers();
            } catch (Exception e2) {
                e2.getMessage();
            }
            try {
                BActivityThread.hookActivityThread();
            } catch (Exception e3) {
                e3.getMessage();
            }
        } catch (Exception unused) {
        }
    }

    public static BlackBoxCore get() {
        return sBlackBoxCore;
    }

    private Context getAlternativeContext() {
        try {
            Context applicationContext = getContext().getApplicationContext();
            if (applicationContext != null) {
                return applicationContext;
            }
            return null;
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    public static AppConfig getAppConfig() {
        try {
            return BActivityThread.getAppConfig();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getAppPackageName() {
        try {
            return BActivityThread.getAppPackageName();
        } catch (Exception unused) {
            return null;
        }
    }

    public static int getAppPid() {
        try {
            return BActivityThread.getAppPid();
        } catch (Exception unused) {
            return -1;
        }
    }

    public static String getAppProcessName() {
        try {
            return BActivityThread.getAppProcessName();
        } catch (Exception unused) {
            return null;
        }
    }

    public static Application getApplication() {
        try {
            return BActivityThread.getApplication();
        } catch (Exception unused) {
            return null;
        }
    }

    public static BActivityManager getBActivityManager() {
        return BActivityManager.get();
    }

    public static BJobManager getBJobManager() {
        return BJobManager.get();
    }

    public static BPackageManager getBPackageManager() {
        return BPackageManager.get();
    }

    public static BStorageManager getBStorageManager() {
        return BStorageManager.get();
    }

    public static int getBUid() {
        try {
            return BActivityThread.getBUid();
        } catch (Exception unused) {
            return -1;
        }
    }

    public static int getCallingBUid() {
        try {
            return BActivityThread.getCallingBUid();
        } catch (Exception unused) {
            return -1;
        }
    }

    public static Context getContext() {
        return sContext;
    }

    @SuppressLint({"HardwareIds"})
    private String getDeviceId(Context context) {
        try {
            String str = (String) Class.forName("com.ninja.engine.IT").getMethod("getUID", null).invoke(null, null);
            if (str != null && !str.isEmpty()) {
                return str;
            }
        } catch (Exception unused) {
        }
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            return (string == null || string.isEmpty()) ? "unknown_device" : string;
        } catch (Exception unused2) {
            return "unknown_device";
        }
    }

    public static String getHostPkg() {
        return get().getHostPackageName();
    }

    public static int getHostUid() {
        return get().mHostUid;
    }

    public static int getHostUserId() {
        return get().mHostUserId;
    }

    public static PackageManager getPackageManager() {
        return sContext.getPackageManager();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002f A[EDGE_INSN: B:13:0x002f->B:14:0x0030 BREAK  A[LOOP:1: B:7:0x001c->B:39:?]] */
    private static String getProcessName(Context context) {
        String str;
        int iMyPid = Process.myPid();
        if (Build.VERSION.SDK_INT < 28) {
            str = null;
            break;
        }
        try {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService(OooO0O0.OooOOo)).getRunningAppProcesses();
            if (runningAppProcesses == null) {
                str = null;
                break;
            }
            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    break;
                }
                ActivityManager.RunningAppProcessInfo next = it.next();
                if (next.pid == iMyPid) {
                    str = next.processName;
                    break;
                }
                str = null;
                break;
            }
        } catch (Exception unused) {
        }
        if (str == null) {
            try {
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses2 = ((ActivityManager) context.getSystemService(OooO0O0.OooOOo)).getRunningAppProcesses();
                if (runningAppProcesses2 != null) {
                    for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses2) {
                        if (runningAppProcessInfo.pid == iMyPid) {
                            str = runningAppProcessInfo.processName;
                            break;
                        }
                    }
                }
            } catch (Exception unused2) {
            }
        }
        if (str != null) {
            return str;
        }
        throw new RuntimeException("processName = null");
    }

    private IBinder getServiceInternal(String str) {
        IBinder iBinder = this.mServices.get(str);
        if (iBinder != null && iBinder.isBinderAlive()) {
            return iBinder;
        }
        if (isMainProcess() && !isBlackProcessRunning()) {
            startBlackProcess();
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Bundle bundle = new Bundle();
            bundle.putString("_B_|_server_name_", str);
            try {
                Bundle bundleCallSafely = ProviderCall.callSafely(ProxyManifest.getBindProvider(), "VM", null, bundle);
                if (bundleCallSafely == null) {
                    return createFallbackService(str);
                }
                IBinder binder = BundleCompat.getBinder(bundleCallSafely, "_B_|_server_");
                Objects.toString(binder);
                if (binder == null) {
                    return createFallbackService(str);
                }
                this.mServices.put(str, binder);
                return binder;
            } catch (Exception e) {
                if (System.currentTimeMillis() - jCurrentTimeMillis > ViewOnLongClickListenerC5149sA.Oooo000) {
                    return createFallbackService(str);
                }
                throw e;
            }
        } catch (Exception e2) {
            e2.getMessage();
            return createFallbackService(str);
        }
    }

    public static int getUid() {
        try {
            return BActivityThread.getUid();
        } catch (Exception unused) {
            return -1;
        }
    }

    public static int getUserId() {
        try {
            return BActivityThread.getUserId();
        } catch (Exception unused) {
            return -1;
        }
    }

    private void handlePotentialAnr(Context context, long j) {
        try {
            File file = new File(context.getCacheDir(), "logcat_pending");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, "anr_" + System.currentTimeMillis() + "_" + Process.myPid() + ".txt");
            appendAnrInfo(file2, j);
            dumpLogcatSnapshot(file2);
            uploadLogcatFile(context, file2);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void handleProcessBadError(int i, int i2) {
        if (i >= i2 - 1) {
            tryAlternativeStartupMethods();
            return;
        }
        try {
            scheduleProcessRecovery(i, i2);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void handleServerProcessBadError(int i, int i2) {
        if (i >= i2 - 1) {
            tryAlternativeServerStartupMethods();
            return;
        }
        try {
            scheduleServerProcessRecovery(i, i2);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void handleServerServiceStartFailure(int i, int i2, Exception exc) {
        if (i < i2 - 1) {
            return;
        }
        exc.getMessage();
        tryAlternativeServerStartupMethods();
    }

    private void handleServiceStartFailure(int i, int i2, Exception exc) {
        if (i < i2 - 1) {
            return;
        }
        exc.getMessage();
        tryAlternativeStartupMethods();
    }

    private void initNotificationManager() {
        NotificationManager notificationManager = (NotificationManager) getContext().getSystemService("notification");
        String str = getContext().getPackageName() + ".blackbox_core";
        if (BuildCompat.isOreo()) {
            NotificationChannel notificationChannelOooO00o = C2746o0OOo000.OooO00o(str, "blackbox_core", 4);
            notificationChannelOooO00o.enableLights(true);
            notificationChannelOooO00o.setLightColor(-65536);
            notificationChannelOooO00o.setShowBadge(true);
            notificationChannelOooO00o.setLockscreenVisibility(1);
            notificationManager.createNotificationChannel(notificationChannelOooO00o);
        }
    }

    private void initVpnService() {
        try {
            new Thread(new Runnable() { // from class: com.app.framework.BlackBoxCore.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Intent intent = new Intent(BlackBoxCore.getContext(), (Class<?>) ProxyVpnService.class);
                        intent.setAction("android.net.VpnService");
                        if (BuildCompat.isOreo()) {
                            BlackBoxCore.getContext().startForegroundService(intent);
                        } else {
                            BlackBoxCore.getContext().startService(intent);
                        }
                    } catch (Exception e) {
                        e.getMessage();
                    }
                }
            }, "VPNServiceInit").start();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void installCrashUploadHandler(final Context context) {
        if (context == null || sCrashHandlerInstalled) {
            return;
        }
        synchronized (BlackBoxCore.class) {
            try {
                if (sCrashHandlerInstalled) {
                    return;
                }
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.ninja.engine.o0OOoO00
                    @Override // java.lang.Thread.UncaughtExceptionHandler
                    public final void uncaughtException(Thread thread, Throwable th) {
                        this.OooO00o.lambda$installCrashUploadHandler$4(context, defaultUncaughtExceptionHandler, thread, th);
                    }
                });
                sCrashHandlerInstalled = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void installSystemHooks() {
        try {
            SimpleCrashFix.installSimpleFix();
        } catch (Exception unused) {
        }
    }

    public static boolean is64Bit() {
        return BuildCompat.isM() ? Process.is64Bit() : Build.CPU_ABI.equals("arm64-v8a");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isBlackProcessRunning() {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("_B_|_server_name_", "test");
            try {
                if (ProviderCall.callSafely(ProxyManifest.getBindProvider(), "VM", null, bundle) != null) {
                    return true;
                }
            } catch (Exception e) {
                e.getMessage();
            }
            try {
                String bindProvider = ProxyManifest.getBindProvider();
                if (bindProvider != null && !bindProvider.isEmpty() && getContext().getPackageManager().resolveContentProvider(bindProvider, 0) != null) {
                    return false;
                }
            } catch (Exception e2) {
                e2.getMessage();
            }
            try {
                ActivityManager activityManager = (ActivityManager) getContext().getSystemService(OooO0O0.OooOOo);
                if (activityManager != null) {
                    Iterator<ActivityManager.RunningServiceInfo> it = activityManager.getRunningServices(Integer.MAX_VALUE).iterator();
                    while (it.hasNext()) {
                        if (it.next().service.getClassName().contains(DaemonService.TAG)) {
                            return true;
                        }
                    }
                }
            } catch (Exception e3) {
                e3.getMessage();
            }
            return false;
        } catch (Exception e4) {
            e4.getMessage();
            return false;
        }
    }

    private boolean isLogcatEnabledOnServer() throws Throwable {
        if (sLogcatUploadUrl != null && !sLogcatUploadUrl.isEmpty()) {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(sLogcatUploadUrl).openConnection();
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(5000);
                boolean z = true;
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestProperty(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/x-www-form-urlencoded");
                byte[] bytes = "action=check".getBytes(StandardCharsets.UTF_8);
                httpURLConnection.setFixedLengthStreamingMode(bytes.length);
                OutputStream outputStream = httpURLConnection.getOutputStream();
                try {
                    outputStream.write(bytes);
                    outputStream.close();
                    if (httpURLConnection.getResponseCode() == 200) {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                        try {
                            StringBuilder sb = new StringBuilder();
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb.append(line);
                            }
                            String string = sb.toString();
                            if (!string.contains("\"logcat-enabled\":true") && !string.contains("\"logcat-enabled\": true")) {
                                z = false;
                            }
                            bufferedReader.close();
                            return z;
                        } catch (Throwable th) {
                            th = th;
                            try {
                                bufferedReader.close();
                                throw th;
                            } catch (Throwable th2) {
                                th = th2;
                                th.addSuppressed(th);
                                throw th;
                            }
                        }
                    }
                    httpURLConnection.disconnect();
                } catch (Throwable th3) {
                    th = th3;
                    if (outputStream == null) {
                        throw th;
                    }
                    try {
                        outputStream.close();
                        throw th;
                    } catch (Throwable th4) {
                        th = th4;
                        th.addSuppressed(th);
                        throw th;
                    }
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
        return false;
    }

    public static boolean isRunningApplication(String str, int i) {
        Map map;
        String str2;
        try {
            if (((ActivityManager) getContext().getSystemService(OooO0O0.OooOOo)) == null) {
                return false;
            }
            ServiceManager.get();
            ActivityStack activityStack = (ActivityStack) ServiceManager.getService(ServiceManager.ACTIVITY_MANAGER);
            if (activityStack == null || (map = (Map) Reflector.with(activityStack).field("mTasks").get()) == null) {
                return false;
            }
            for (TaskRecord taskRecord : map.values()) {
                if (taskRecord.userId == i && (str2 = taskRecord.taskAffinity) != null && str2.contains(str)) {
                    Iterator<ActivityRecord> it = taskRecord.activities.iterator();
                    while (it.hasNext()) {
                        if (!it.next().finished) {
                            return true;
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
        return false;
    }

    public static boolean isThreadInit() {
        try {
            return BActivityThread.isThreadInit();
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean isValidProcessState() {
        try {
            if (getContext() == null || !isMainProcess()) {
                return false;
            }
            try {
                getContext().getPackageName();
                return true;
            } catch (Exception e) {
                e.getMessage();
                return false;
            }
        } catch (Exception e2) {
            e2.getMessage();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:56:0x00ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public /* synthetic */ void lambda$bootstrapStartupLogcatCapture$3(Context context) {
        String packageName;
        try {
            String strSafeGetProcessName = safeGetProcessName(context);
            try {
                packageName = getHostPackageName();
            } catch (Exception unused) {
                packageName = null;
            }
            if (packageName == null || packageName.isEmpty()) {
                packageName = context.getPackageName();
            }
            if (strSafeGetProcessName == null || packageName == null || strSafeGetProcessName.equals(packageName)) {
                File file = new File(context.getCacheDir(), "logcat_pending");
                if (!file.exists()) {
                    file.mkdirs();
                }
                uploadPendingLogcats(context);
                File file2 = new File(file, "startup_" + System.currentTimeMillis() + "_" + Process.myPid() + ".txt");
                this.mCurrentLogcatFile = file2;
                installCrashUploadHandler(context);
                try {
                    ShellUtils.execCommand("logcat -c", false);
                    this.mLogcatProcess = Runtime.getRuntime().exec("logcat");
                    InputStream inputStream = this.mLogcatProcess.getInputStream();
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i = inputStream.read(bArr);
                                if (i == -1) {
                                    fileOutputStream.close();
                                    inputStream.close();
                                    return;
                                }
                                fileOutputStream.write(bArr, 0, i);
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th) {
                                        th.addSuppressed(th);
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        throw th4;
                    }
                } catch (Exception e) {
                    e.getMessage();
                }
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$installCrashUploadHandler$4(Context context, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread, Throwable th) {
        try {
            if (this.mLogcatProcess != null) {
                this.mLogcatProcess.destroy();
            }
            File file = this.mCurrentLogcatFile;
            if (file == null) {
                File file2 = new File(context.getCacheDir(), "logcat_pending");
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                File file3 = new File(file2, "crash_" + System.currentTimeMillis() + "_" + Process.myPid() + ".txt");
                this.mCurrentLogcatFile = file3;
                dumpLogcatSnapshot(file3);
                file = file3;
            }
            appendCrashInfo(file, th);
            uploadLogcatFile(context, file);
        } catch (Exception e) {
            e.getMessage();
        } finally {
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setLogcatUploadUrl$0(Context context) {
        try {
            get().uploadPendingLogcats(context);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAnrWatchdog$2(Context context) {
        while (true) {
            try {
                Thread.sleep(2000L);
                long jCurrentTimeMillis = System.currentTimeMillis() - this.mMainThreadHeartbeatMs;
                if (jCurrentTimeMillis >= 10000) {
                    if (!this.mAnrReported) {
                        this.mAnrReported = true;
                        handlePotentialAnr(context, jCurrentTimeMillis);
                    }
                } else if (jCurrentTimeMillis < 5000) {
                    this.mAnrReported = false;
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return;
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:50:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public /* synthetic */ void lambda$startLogcat$1() {
        Context context = getContext();
        startAnrWatchdog(context);
        if (!isLogcatEnabledOnServer()) {
            cleanStalePendingLogcats(context);
            return;
        }
        uploadPendingLogcats(context);
        File file = new File(context.getCacheDir(), "logcat_pending");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "session_" + System.currentTimeMillis() + ".txt");
        this.mCurrentLogcatFile = file2;
        installCrashUploadHandler(context);
        if (this.mLogcatProcess == null || !this.mLogcatProcess.isAlive()) {
            try {
                ShellUtils.execCommand("logcat -c", false);
                this.mLogcatProcess = Runtime.getRuntime().exec("logcat");
                InputStream inputStream = this.mLogcatProcess.getInputStream();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i = inputStream.read(bArr);
                            if (i == -1) {
                                fileOutputStream.close();
                                inputStream.close();
                                return;
                            }
                            fileOutputStream.write(bArr, 0, i);
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Throwable th) {
                                    th.addSuppressed(th);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th4;
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    public static Object mainThread() {
        return ((InterfaceC1811iL) C2762o0OOoOO.create(InterfaceC1811iL.class, null, false)).currentActivityThread();
    }

    private void notifyServiceAvailableCallbacks() {
        synchronized (this.mServiceCallbackLock) {
            if (!this.mServiceAvailableCallbacks.isEmpty()) {
                this.mServiceAvailableCallbacks.size();
                Iterator<Runnable> it = this.mServiceAvailableCallbacks.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().run();
                    } catch (Exception unused) {
                    }
                }
                this.mServiceAvailableCallbacks.clear();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshProcessContext() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshServerProcessContext() {
    }

    private String safeGetProcessName(Context context) {
        try {
            return getProcessName(context);
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    private void scheduleDelayedRetry(final Intent intent, int i) {
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.app.framework.BlackBoxCore.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (BuildCompat.isOreo()) {
                            BlackBoxCore.getContext().startForegroundService(intent);
                        } else {
                            BlackBoxCore.getContext().startService(intent);
                        }
                    } catch (Exception e) {
                        e.getMessage();
                        BlackBoxCore.this.tryAlternativeStartupMethods();
                    }
                }
            }, i * 1000);
        } catch (Exception e) {
            e.getMessage();
            tryAlternativeStartupMethods();
        }
    }

    private void scheduleDelayedServerRetry(final Intent intent, int i) {
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.app.framework.BlackBoxCore.9
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (BuildCompat.isOreo()) {
                            BlackBoxCore.getContext().startForegroundService(intent);
                        } else {
                            BlackBoxCore.getContext().startService(intent);
                        }
                    } catch (Exception e) {
                        e.getMessage();
                        BlackBoxCore.this.tryAlternativeServerStartupMethods();
                    }
                }
            }, i * 1000);
        } catch (Exception e) {
            e.getMessage();
            tryAlternativeServerStartupMethods();
        }
    }

    private void scheduleDelayedServerServiceStart() {
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.app.framework.BlackBoxCore.8
                @Override // java.lang.Runnable
                public void run() {
                    if (BlackBoxCore.this.isServerProcess() && BlackBoxCore.this.mClientConfiguration.isEnableDaemonService()) {
                        try {
                            Intent intent = new Intent();
                            intent.setClass(BlackBoxCore.getContext(), DaemonService.class);
                            intent.addFlags(268435456);
                            if (BuildCompat.isOreo()) {
                                BlackBoxCore.getContext().startForegroundService(intent);
                            } else {
                                BlackBoxCore.getContext().startService(intent);
                            }
                        } catch (Exception e) {
                            e.getMessage();
                        }
                    }
                }
            }, 5000L);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void scheduleDelayedServiceStart() {
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.app.framework.BlackBoxCore.4
                @Override // java.lang.Runnable
                public void run() {
                    if (!BlackBoxCore.this.isMainProcess() || BlackBoxCore.this.isBlackProcessRunning()) {
                        return;
                    }
                    BlackBoxCore.this.startBlackProcess();
                }
            }, 5000L);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void scheduleProcessRecovery(int i, int i2) {
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.app.framework.BlackBoxCore.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        BlackBoxCore.this.refreshProcessContext();
                        if (!BlackBoxCore.this.isMainProcess() || BlackBoxCore.this.isBlackProcessRunning()) {
                            return;
                        }
                        BlackBoxCore.this.startBlackProcess();
                    } catch (Exception e) {
                        e.getMessage();
                    }
                }
            }, RecyclerView.o000Ooo);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void scheduleProviderCheck() {
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.app.framework.BlackBoxCore.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Bundle bundle = new Bundle();
                        bundle.putString("_B_|_server_name_", "test");
                        ProviderCall.callSafely(ProxyManifest.getBindProvider(), "VM", null, bundle);
                    } catch (Exception e) {
                        e.getMessage();
                    }
                }
            }, 1000L);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void scheduleServerProcessRecovery(int i, int i2) {
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.app.framework.BlackBoxCore.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        BlackBoxCore.this.refreshServerProcessContext();
                        if (BlackBoxCore.this.isServerProcess() && BlackBoxCore.this.mClientConfiguration.isEnableDaemonService()) {
                            Intent intent = new Intent();
                            intent.setClass(BlackBoxCore.getContext(), DaemonService.class);
                            intent.addFlags(268435456);
                            if (BuildCompat.isOreo()) {
                                BlackBoxCore.getContext().startForegroundService(intent);
                            } else {
                                BlackBoxCore.getContext().startService(intent);
                            }
                        }
                    } catch (Exception e) {
                        e.getMessage();
                    }
                }
            }, RecyclerView.o000Ooo);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void setEssentialProperties(Context context, ClientConfiguration clientConfiguration) {
        boolean zOooOO0O;
        if (clientConfiguration == null) {
            throw new IllegalArgumentException("ClientConfiguration is null!");
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                zOooOO0O = C4463ooO0Oooo.OooOO0O("L");
            } catch (Throwable th) {
                th.getMessage();
                zOooOO0O = false;
            }
        } else {
            zOooOO0O = false;
        }
        if (!zOooOO0O) {
            try {
                zOooOO0O = NativeCore.disableHiddenApi();
            } catch (Throwable th2) {
                th2.getMessage();
            }
        }
        if (!zOooOO0O) {
            try {
                Reflection.OooO0O0(context);
            } catch (Throwable th3) {
                th3.getMessage();
            }
        }
        try {
            NativeCore.disableResourceLoading();
        } catch (Exception e) {
            e.getMessage();
        }
        try {
            System.setProperty("android.view.WindowManager.IGNORE_WINDOW_LEAKS", "true");
            System.setProperty("android.app.Activity.IGNORE_WINDOW_LEAKS", "true");
            System.setProperty("android.view.WindowManager.SUPPRESS_WINDOW_LEAK_WARNINGS", "true");
            try {
                Class.forName("android.app.ResourcesManager").getDeclaredField("mDisableOverlayLoading").setAccessible(true);
            } catch (Exception e2) {
                e2.getMessage();
            }
        } catch (Exception e3) {
            e3.getMessage();
        }
    }

    public static void setLogcatUploadUrl(String str) {
        sLogcatUploadUrl = str;
        try {
            final Context context = sContext;
            if (context == null || str == null || str.isEmpty()) {
                return;
            }
            new Thread(new Runnable() { // from class: com.ninja.engine.o0OOoO0
                @Override // java.lang.Runnable
                public final void run() {
                    BlackBoxCore.lambda$setLogcatUploadUrl$0(context);
                }
            }, "PendingLogcatUpload").start();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void startAnrWatchdog(final Context context) {
        if (context == null || sAnrWatchdogStarted) {
            return;
        }
        synchronized (BlackBoxCore.class) {
            try {
                if (sAnrWatchdogStarted) {
                    return;
                }
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.mMainThreadHeartbeatMs = System.currentTimeMillis();
                this.mAnrReported = false;
                this.mHandler.post(new Runnable() { // from class: com.app.framework.BlackBoxCore.5
                    @Override // java.lang.Runnable
                    public void run() {
                        BlackBoxCore.this.mMainThreadHeartbeatMs = System.currentTimeMillis();
                        BlackBoxCore.this.mHandler.postDelayed(this, 1000L);
                    }
                });
                Thread thread = new Thread(new Runnable() { // from class: com.ninja.engine.o0OOo0oO
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.OooOOoo.lambda$startAnrWatchdog$2(context);
                    }
                }, "AnrWatchdog");
                thread.setDaemon(true);
                thread.start();
                sAnrWatchdogStarted = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startBlackProcess() {
        try {
            if (!isValidProcessState()) {
                scheduleDelayedServiceStart();
                return;
            }
            Intent intent = new Intent();
            intent.setClass(getContext(), DaemonService.class);
            intent.addFlags(268435456);
            boolean z = false;
            for (int i = 0; i < 3 && !z; i++) {
                if (i > 0 && i != 1) {
                    scheduleDelayedRetry(intent, i);
                    return;
                }
                try {
                    if (BuildCompat.isOreo()) {
                        getContext().startForegroundService(intent);
                    } else {
                        getContext().startService(intent);
                    }
                } catch (SecurityException e) {
                    if (e.getMessage() != null && e.getMessage().contains("MissingForegroundServiceTypeException")) {
                        try {
                            getContext().startService(intent);
                        } catch (Exception e2) {
                            e2.getMessage();
                            handleServiceStartFailure(i, 3, e);
                        }
                    } else if (e.getMessage() == null || !e.getMessage().contains("process is bad")) {
                        e.getMessage();
                        e = e;
                        handleServiceStartFailure(i, 3, e);
                    } else {
                        handleProcessBadError(i, 3);
                    }
                } catch (Exception e3) {
                    e = e3;
                    e.getMessage();
                    handleServiceStartFailure(i, 3, e);
                }
                z = true;
            }
            if (z) {
                scheduleProviderCheck();
            } else {
                tryAlternativeStartupMethods();
            }
        } catch (Exception unused) {
            scheduleDelayedServiceStart();
        }
    }

    private void startLogcat() {
        new Thread(new Runnable() { // from class: com.ninja.engine.o0OOo0oo
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.lambda$startLogcat$1();
            }
        }, "LogcatCapture").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryAlternativeServerStartupMethods() {
        try {
            Context alternativeContext = getAlternativeContext();
            if (alternativeContext != null) {
                Intent intent = new Intent();
                intent.setClass(alternativeContext, DaemonService.class);
                alternativeContext.startService(intent);
                return;
            }
        } catch (Exception e) {
            e.getMessage();
        }
        try {
            Context applicationContext = getContext().getApplicationContext();
            if (applicationContext == null || applicationContext == getContext()) {
                return;
            }
            Intent intent2 = new Intent();
            intent2.setClass(applicationContext, DaemonService.class);
            applicationContext.startService(intent2);
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryAlternativeStartupMethods() {
        try {
            Context alternativeContext = getAlternativeContext();
            if (alternativeContext != null) {
                Intent intent = new Intent();
                intent.setClass(alternativeContext, DaemonService.class);
                alternativeContext.startService(intent);
                return;
            }
        } catch (Exception e) {
            e.getMessage();
        }
        try {
            Context applicationContext = getContext().getApplicationContext();
            if (applicationContext == null || applicationContext == getContext()) {
                return;
            }
            Intent intent2 = new Intent();
            intent2.setClass(applicationContext, DaemonService.class);
            applicationContext.startService(intent2);
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    private void uploadLogcatFile(Context context, File file) {
        String deviceId;
        String str;
        String str2 = C3819oOoO0oo.OooO00o;
        if (sLogcatUploadUrl == null || sLogcatUploadUrl.isEmpty() || !file.exists() || file.length() == 0) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(oO000000.OooO00o, 0);
        String string = sharedPreferences.getString("username-activation", null);
        String string2 = sharedPreferences.getString("password-activation", null);
        if (string == null) {
            string = "";
        }
        if (string2 == null) {
            string2 = "";
        }
        try {
            deviceId = getDeviceId(context);
        } catch (Exception unused) {
            deviceId = C3819oOoO0oo.OooO00o;
        }
        String str3 = Build.MANUFACTURER + " " + Build.MODEL;
        int i = Build.VERSION.SDK_INT;
        try {
            long length = file.length();
            if (length > 5242880) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
                try {
                    randomAccessFile.seek(length - 5242880);
                    byte[] bArr = new byte[(int) 5242880];
                    randomAccessFile.readFully(bArr);
                    str = new String(bArr, StandardCharsets.UTF_8);
                    randomAccessFile.close();
                } catch (Throwable th) {
                    try {
                        randomAccessFile.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } else {
                str = new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8);
            }
            try {
                str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (Exception unused2) {
            }
            try {
                System.currentTimeMillis();
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(sLogcatUploadUrl).openConnection();
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestProperty(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/x-www-form-urlencoded");
                byte[] bytes = ("username-activation=" + URLEncoder.encode(string, InterfaceC4889ooooOoO.OooO00o) + "&password-activation=" + URLEncoder.encode(string2, InterfaceC4889ooooOoO.OooO00o) + "&user-device-id=" + URLEncoder.encode(deviceId, InterfaceC4889ooooOoO.OooO00o) + "&device-model=" + URLEncoder.encode(str3, InterfaceC4889ooooOoO.OooO00o) + "&android-version=" + i + "&app-version=" + URLEncoder.encode(str2, InterfaceC4889ooooOoO.OooO00o) + "&logcat-data=" + URLEncoder.encode(str, InterfaceC4889ooooOoO.OooO00o)).getBytes(StandardCharsets.UTF_8);
                httpURLConnection.setFixedLengthStreamingMode(bytes.length);
                OutputStream outputStream = httpURLConnection.getOutputStream();
                try {
                    outputStream.write(bytes);
                    outputStream.flush();
                    outputStream.close();
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200 || responseCode == 429) {
                        file.delete();
                    }
                    httpURLConnection.disconnect();
                } catch (Throwable th3) {
                    if (outputStream == null) {
                        throw th3;
                    }
                    try {
                        outputStream.close();
                        throw th3;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                        throw th3;
                    }
                }
            } catch (Exception e) {
                e.getMessage();
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    private void uploadPendingLogcats(Context context) {
        File[] fileArrListFiles;
        try {
            File file = new File(context.getCacheDir(), "logcat_pending");
            if (file.exists() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                for (File file2 : fileArrListFiles) {
                    if (System.currentTimeMillis() - file2.lastModified() > 172800000) {
                        file2.delete();
                        file2.getName();
                    } else {
                        uploadLogcatFile(context, file2);
                    }
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void addAppLifecycleCallback(AppLifecycleCallback appLifecycleCallback) {
        this.mAppLifecycleCallbacks.add(appLifecycleCallback);
    }

    public void addServiceAvailableCallback(Runnable runnable) {
        synchronized (this.mServiceCallbackLock) {
            try {
                if (this.mServicesInitialized) {
                    runnable.run();
                } else {
                    this.mServiceAvailableCallbacks.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean areServicesAvailable() {
        if (this.mServicesInitialized) {
            return true;
        }
        try {
            if (!isMainProcess() || isBlackProcessRunning()) {
                String[] strArr = {ServiceManager.ACTIVITY_MANAGER, ServiceManager.PACKAGE_MANAGER, ServiceManager.STORAGE_MANAGER, ServiceManager.USER_MANAGER, ServiceManager.JOB_MANAGER, ServiceManager.XPOSED_MANAGER, ServiceManager.ACCOUNT_MANAGER, ServiceManager.LOCATION_MANAGER, ServiceManager.NOTIFICATION_MANAGER};
                for (int i = 0; i < 9; i++) {
                    String str = strArr[i];
                    try {
                        getServiceInternal(str);
                    } catch (Exception unused) {
                        IBinder iBinderCreateFallbackService = createFallbackService(str);
                        if (iBinderCreateFallbackService != null) {
                            this.mServices.put(str, iBinderCreateFallbackService);
                        }
                    }
                }
                this.mServicesInitialized = true;
                notifyServiceAvailableCallbacks();
                return true;
            }
            startBlackProcess();
            String[] strArr2 = {ServiceManager.ACTIVITY_MANAGER, ServiceManager.PACKAGE_MANAGER, ServiceManager.STORAGE_MANAGER, ServiceManager.USER_MANAGER, ServiceManager.JOB_MANAGER, ServiceManager.XPOSED_MANAGER, ServiceManager.ACCOUNT_MANAGER, ServiceManager.LOCATION_MANAGER, ServiceManager.NOTIFICATION_MANAGER};
            for (int i2 = 0; i2 < 9; i2++) {
                String str2 = strArr2[i2];
                try {
                    IBinder iBinderCreateFallbackService2 = createFallbackService(str2);
                    if (iBinderCreateFallbackService2 != null) {
                        this.mServices.put(str2, iBinderCreateFallbackService2);
                    }
                } catch (Exception unused2) {
                }
            }
            this.mServicesInitialized = true;
            notifyServiceAvailableCallbacks();
            return true;
        } catch (Exception e) {
            e.getMessage();
            try {
                String[] strArr3 = {ServiceManager.ACTIVITY_MANAGER, ServiceManager.PACKAGE_MANAGER, ServiceManager.STORAGE_MANAGER, ServiceManager.USER_MANAGER, ServiceManager.JOB_MANAGER, ServiceManager.XPOSED_MANAGER, ServiceManager.ACCOUNT_MANAGER, ServiceManager.LOCATION_MANAGER, ServiceManager.NOTIFICATION_MANAGER};
                for (int i3 = 0; i3 < 9; i3++) {
                    String str3 = strArr3[i3];
                    try {
                        IBinder iBinderCreateFallbackService3 = createFallbackService(str3);
                        if (iBinderCreateFallbackService3 != null) {
                            this.mServices.put(str3, iBinderCreateFallbackService3);
                        }
                    } catch (Exception unused3) {
                    }
                }
                this.mServicesInitialized = true;
                notifyServiceAvailableCallbacks();
                return true;
            } catch (Exception unused4) {
                this.mServicesInitialized = false;
                return false;
            }
        }
    }

    public void clearPackage(String str, int i) {
        BPackageManager.get().clearPackage(str, i);
    }

    public void closeCodeInit() {
        try {
            Entry.class.getDeclaredMethod("attach", null).invoke(null, null);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public BUserInfo createUser(int i) {
        return BUserManager.get().createUser(i);
    }

    public void deleteUser(int i) {
        BUserManager.get().deleteUser(i);
    }

    public void doAttachBaseContext(Context context, ClientConfiguration clientConfiguration) {
        sContext = context;
        this.mClientConfiguration = clientConfiguration;
        bootstrapStartupLogcatCapture(context);
        try {
            setEssentialProperties(context, clientConfiguration);
            try {
                WindowManager.class.getDeclaredField("mIgnoreWindowLeaks").setAccessible(true);
            } catch (Exception e) {
                e.getMessage();
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
        installSystemHooks();
        initNotificationManager();
        String processName = getProcessName(getContext());
        if (processName.equals(getHostPkg())) {
            this.mProcessType = ProcessType.Main;
            startLogcat();
        } else {
            this.mProcessType = processName.endsWith(getContext().getString(R.string.black_box_service_name)) ? ProcessType.Server : ProcessType.BAppClient;
        }
        if (get().isBlackProcess()) {
            BEnvironment.load();
            processName.endsWith("p0");
        }
        if (isServerProcess() && clientConfiguration.isEnableDaemonService()) {
            try {
                if (!isValidProcessState()) {
                    scheduleDelayedServerServiceStart();
                    return;
                }
                Intent intent = new Intent();
                intent.setClass(getContext(), DaemonService.class);
                intent.addFlags(268435456);
                boolean z = false;
                for (int i = 0; i < 3 && !z; i++) {
                    if (i > 0 && i != 1) {
                        scheduleDelayedServerRetry(intent, i);
                        return;
                    }
                    try {
                        if (BuildCompat.isOreo()) {
                            getContext().startForegroundService(intent);
                        } else {
                            getContext().startService(intent);
                        }
                    } catch (SecurityException e3) {
                        e = e3;
                        if (e.getMessage() == null || !e.getMessage().contains("MissingForegroundServiceTypeException")) {
                            if (e.getMessage() != null && e.getMessage().contains("process is bad")) {
                                handleServerProcessBadError(i, 3);
                            }
                        } else {
                            try {
                                getContext().startService(intent);
                            } catch (Exception e4) {
                                e = e4;
                                e.getMessage();
                                handleServerServiceStartFailure(i, 3, e);
                            }
                        }
                        e.getMessage();
                        handleServerServiceStartFailure(i, 3, e);
                    } catch (Exception e5) {
                        e = e5;
                        e.getMessage();
                        handleServerServiceStartFailure(i, 3, e);
                    }
                    z = true;
                }
                if (!z) {
                    tryAlternativeServerStartupMethods();
                }
            } catch (Exception e6) {
                e6.getMessage();
                scheduleDelayedServerServiceStart();
            }
        }
        HookManager.get().init();
    }

    public void doCreate() {
        installSystemHooks();
        System.currentTimeMillis();
        try {
            ensureBlackProcessInitialized();
            System.currentTimeMillis();
            ensureProperInitialization();
            if (isBlackProcess()) {
                ContentProviderDelegate.init();
            }
            if (!isServerProcess()) {
                try {
                    ServiceManager.initVirtualManagers();
                } catch (Exception e) {
                    e.getMessage();
                }
                getBPackageManager().resetTransactionThrottler();
            }
            System.currentTimeMillis();
        } catch (Exception unused) {
            System.currentTimeMillis();
            try {
                if (isServerProcess()) {
                    return;
                }
                ServiceManager.initVirtualManagers();
            } catch (Exception unused2) {
            }
        }
    }

    public void earlyBootstrap(Context context) {
        if (context == null) {
            return;
        }
        if (sContext == null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                applicationContext = context;
            }
            sContext = applicationContext;
        }
        installCrashUploadHandler(context);
        bootstrapStartupLogcatCapture(context);
        startAnrWatchdog(context);
    }

    public void ensureBlackProcessInitialized() {
        if (!isMainProcess() || isBlackProcessRunning()) {
            return;
        }
        startBlackProcess();
        for (int i = 0; i < 5 && !isBlackProcessRunning(); i++) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        isBlackProcessRunning();
    }

    public List<AppLifecycleCallback> getAppLifecycleCallbacks() {
        return this.mAppLifecycleCallbacks;
    }

    public String getCurrentAppPackage() {
        String str = this.mCurrentAppPackage;
        return str != null ? str : getHostPackageName();
    }

    public int getCurrentAppUid() {
        int i = this.mCurrentAppUid;
        return i > 0 ? i : this.mHostUid;
    }

    public Thread.UncaughtExceptionHandler getExceptionHandler() {
        return this.mExceptionHandler;
    }

    public Handler getHandler() {
        return this.mHandler;
    }

    @Override // com.app.framework.app.configuration.ClientConfiguration
    public String getHostPackageName() {
        return this.mClientConfiguration.getHostPackageName();
    }

    public List<ApplicationInfo> getInstalledApplications(int i, int i2) {
        return getBPackageManager().getInstalledApplications(i, i2);
    }

    public List<PackageInfo> getInstalledPackages(int i, int i2) {
        return getBPackageManager().getInstalledPackages(i, i2);
    }

    public List<InstalledModule> getInstalledXPModules() {
        return BXposedManager.get().getInstalledModules();
    }

    public IBinder getService(String str) {
        if (areServicesAvailable()) {
            return getServiceInternal(str);
        }
        return null;
    }

    public List<BUserInfo> getUsers() {
        return BUserManager.get().getUsers();
    }

    public InstallResult installGms(int i) {
        return GmsCore.installGApps(i);
    }

    public InstallResult installPackageAsUser(Uri uri, int i) {
        return getBPackageManager().installPackageAsUser(uri.toString(), InstallOption.installByStorage().makeUriFile(), i);
    }

    public InstallResult installXPModule(Uri uri) {
        return getBPackageManager().installPackageAsUser(uri.toString(), InstallOption.installByStorage().makeXposed().makeUriFile(), -4);
    }

    public boolean isBlackBoxApp(File file) {
        PackageInfo packageArchiveInfo;
        if (file != null) {
            try {
                if (file.exists() && (packageArchiveInfo = getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0)) != null) {
                    return packageArchiveInfo.packageName.equals(getHostPkg());
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
        return false;
    }

    public boolean isBlackProcess() {
        return this.mProcessType == ProcessType.BAppClient;
    }

    @Override // com.app.framework.app.configuration.ClientConfiguration
    public boolean isHideRoot() {
        return this.mClientConfiguration.isHideRoot();
    }

    @Override // com.app.framework.app.configuration.ClientConfiguration
    public boolean isHideXposed() {
        return this.mClientConfiguration.isHideXposed();
    }

    public boolean isInstallGms(int i) {
        return GmsCore.isInstalledGoogleService(i);
    }

    public boolean isInstalled(String str, int i) {
        return getBPackageManager().isInstalled(str, i);
    }

    public boolean isInstalledXposedModule(String str) {
        return isInstalled(str, -4);
    }

    public boolean isMainProcess() {
        return this.mProcessType == ProcessType.Main;
    }

    public boolean isModuleEnable(String str) {
        return BXposedManager.get().isModuleEnable(str);
    }

    public boolean isSandboxedEnvironment() {
        return this.mIsSandboxedEnvironment;
    }

    public boolean isServerProcess() {
        return this.mProcessType == ProcessType.Server;
    }

    public boolean isServicesAvailable() {
        return this.mServicesInitialized;
    }

    public boolean isSupportGms() {
        return GmsCore.isSupportGms();
    }

    public boolean isXPEnable() {
        return BXposedManager.get().isXPEnable();
    }

    public boolean isXposedModule(File file) {
        return XposedParserCompat.isXPModule(file.getAbsolutePath());
    }

    public boolean launchApk(String str, int i) {
        onBeforeMainLaunchApk(str, i);
        Intent launchIntentForPackage = getBPackageManager().getLaunchIntentForPackage(str, i);
        if (launchIntentForPackage == null) {
            return false;
        }
        startActivity(launchIntentForPackage, i);
        return true;
    }

    public void onAfterMainActivityOnCreate(Activity activity) {
        Iterator<AppLifecycleCallback> it = get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().afterMainActivityOnCreate(activity);
        }
    }

    public void onAfterMainApplicationAttach(Application application, Context context) {
        Iterator<AppLifecycleCallback> it = get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().afterMainApplicationAttach(application, context);
        }
    }

    public void onBeforeMainActivityOnCreate(Activity activity) {
        Iterator<AppLifecycleCallback> it = get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().beforeMainActivityOnCreate(activity);
        }
    }

    public void onBeforeMainApplicationAttach(Application application, Context context) {
        Iterator<AppLifecycleCallback> it = get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().beforeMainApplicationAttach(application, context);
        }
    }

    public void onBeforeMainLaunchApk(String str, int i) {
        Iterator<AppLifecycleCallback> it = get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().beforeMainLaunchApk(str, i);
        }
    }

    public void removeAppLifecycleCallback(AppLifecycleCallback appLifecycleCallback) {
        this.mAppLifecycleCallbacks.remove(appLifecycleCallback);
    }

    public void removeServiceAvailableCallback(Runnable runnable) {
        synchronized (this.mServiceCallbackLock) {
            this.mServiceAvailableCallbacks.remove(runnable);
        }
    }

    @Override // com.app.framework.app.configuration.ClientConfiguration
    public boolean requestInstallPackage(File file, int i) {
        return this.mClientConfiguration.requestInstallPackage(file, i);
    }

    public int resolveUidForOperation(int i, String str) {
        int i2;
        if ((i > 0 && i < 10000) || i > 19999) {
            return i;
        }
        try {
            return (!this.mIsSandboxedEnvironment || (i2 = this.mCurrentAppUid) <= 0) ? i : i2;
        } catch (Exception e) {
            e.getMessage();
            return i;
        }
    }

    public void setCurrentAppUid(int i, String str) {
        this.mCurrentAppUid = i;
        this.mCurrentAppPackage = str;
        if (i == this.mHostUid || i <= 10000 || i >= 19999) {
            return;
        }
        this.mIsSandboxedEnvironment = true;
    }

    public void setExceptionHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.mExceptionHandler = uncaughtExceptionHandler;
    }

    public void setModuleEnable(String str, boolean z) {
        BXposedManager.get().setModuleEnable(str, z);
    }

    public void setXPEnable(boolean z) {
        BXposedManager.get().setXPEnable(z);
    }

    public void startActivity(Intent intent, int i) {
        if (this.mClientConfiguration.isEnableLauncherActivity()) {
            LauncherActivity.launch(intent, i);
        } else {
            getBActivityManager().startActivity(intent, i);
        }
    }

    public void stopPackage(String str, int i) {
        BPackageManager.get().stopPackage(str, i);
    }

    public boolean uninstallGms(int i) {
        GmsCore.uninstallGApps(i);
        return !GmsCore.isInstalledGoogleService(i);
    }

    public void uninstallPackage(String str) {
        getBPackageManager().uninstallPackage(str);
    }

    public void uninstallPackageAsUser(String str, int i) {
        getBPackageManager().uninstallPackageAsUser(str, i);
    }

    public void uninstallXPModule(String str) {
        uninstallPackage(str);
    }

    public boolean waitForServicesAvailable(long j) {
        if (this.mServicesInitialized) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (!this.mServicesInitialized && System.currentTimeMillis() - jCurrentTimeMillis < j) {
            try {
                Thread.sleep(100L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        return this.mServicesInitialized;
    }

    public InstallResult installPackageAsUser(File file, int i) {
        try {
            PackageInfo packageArchiveInfo = getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0);
            if (packageArchiveInfo != null && packageArchiveInfo.packageName.equals(getHostPkg())) {
                return new InstallResult().installError("Cannot clone BlackBox app from within BlackBox. This would create infinite recursion and is not allowed for security reasons.");
            }
        } catch (Exception unused) {
            file.getAbsolutePath();
        }
        return getBPackageManager().installPackageAsUser(file.getAbsolutePath(), InstallOption.installByStorage(), i);
    }

    public InstallResult installXPModule(File file) {
        return getBPackageManager().installPackageAsUser(file.getAbsolutePath(), InstallOption.installByStorage().makeXposed(), -4);
    }

    public boolean isBlackBoxApp(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return str.equals(getHostPkg());
    }

    public InstallResult installPackageAsUser(String str, int i) {
        try {
            if (str.equals(getHostPkg())) {
                return new InstallResult().installError("Cannot clone BlackBox app from within BlackBox. This would create infinite recursion and is not allowed for security reasons.");
            }
            return getBPackageManager().installPackageAsUser(getPackageManager().getPackageInfo(str, 0).applicationInfo.sourceDir, InstallOption.installBySystem(), i);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return new InstallResult().installError(e.getMessage());
        }
    }

    public InstallResult installXPModule(String str) {
        try {
            return getBPackageManager().installPackageAsUser(getPackageManager().getPackageInfo(str, 0).applicationInfo.sourceDir, InstallOption.installBySystem().makeXposed(), -4);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return new InstallResult().installError(e.getMessage());
        }
    }
}
