package com.app.framework.app;

import android.app.Activity;
import android.app.Application;
import android.app.Instrumentation;
import android.app.Service;
import android.app.job.JobService;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.os.Binder;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.os.StrictMode;
import android.text.TextUtils;
import android.webkit.WebView;
import com.app.framework.BlackBoxCore;
import com.app.framework.app.BActivityThread;
import com.app.framework.app.configuration.AppLifecycleCallback;
import com.app.framework.app.dispatcher.AppServiceDispatcher;
import com.app.framework.core.CrashHandler;
import com.app.framework.core.IBActivityThread;
import com.app.framework.core.IOCore;
import com.app.framework.core.NativeCore;
import com.app.framework.core.env.VirtualRuntime;
import com.app.framework.core.system.JarManager;
import com.app.framework.core.system.user.BUserHandle;
import com.app.framework.entity.AppConfig;
import com.app.framework.entity.am.ReceiverData;
import com.app.framework.entity.pm.InstalledModule;
import com.app.framework.fake.delegate.AppInstrumentation;
import com.app.framework.fake.delegate.ContentProviderDelegate;
import com.app.framework.fake.frameworks.BXposedManager;
import com.app.framework.fake.hook.HookManager;
import com.app.framework.fake.service.HCallbackProxy;
import com.app.framework.utils.Reflector;
import com.app.framework.utils.compat.ActivityManagerCompat;
import com.app.framework.utils.compat.BuildCompat;
import com.app.framework.utils.compat.ContextCompat;
import com.app.framework.utils.compat.StrictModeCompat;
import com.ninja.engine.AK;
import com.ninja.engine.AbstractC3690oOOo0o;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.C3065o0oo0ooo;
import com.ninja.engine.G8;
import com.ninja.engine.InterfaceC0449Ai;
import com.ninja.engine.InterfaceC1093Ua;
import com.ninja.engine.InterfaceC1681gR;
import com.ninja.engine.InterfaceC2634o0O0OOo;
import com.ninja.engine.InterfaceC3401oO0oOO0;
import com.ninja.engine.InterfaceC3896oOoOoooo;
import com.ninja.engine.InterfaceC3904oOoo0000;
import com.ninja.engine.InterfaceC4009oQ;
import com.ninja.engine.InterfaceC4275oo0OoO0;
import com.ninja.engine.InterfaceC5024qQ;
import com.ninja.engine.InterfaceC5468xK;
import com.ninja.engine.InterfaceC5533yN;
import com.ninja.engine.O0000OO;
import com.ninja.engine.VP;
import com.ninja.engine.ZM;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.Security;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class BActivityThread extends IBActivityThread.Stub {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String TAG = "BActivityThread";
    private static final Object mConfigLock = new Object();
    private static BActivityThread sBActivityThread;
    private AppConfig mAppConfig;
    private AppBindData mBoundApplication;
    private Application mInitialApplication;
    private final List<ProviderInfo> mProviders = new ArrayList();
    private final Handler mH = BlackBoxCore.get().getHandler();

    public static class AppBindData {
        ApplicationInfo appInfo;
        Object info;
        String processName;
        List<ProviderInfo> providers;
    }

    private Application createApplication(ApplicationInfo applicationInfo) {
        try {
            Application application = (Application) getClassLoader(applicationInfo).loadClass(applicationInfo.className).newInstance();
            ensureApplicationBaseContext(application, applicationInfo);
            return application;
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    private Application createApplicationWithFallback(ApplicationInfo applicationInfo) {
        try {
            Application applicationCreateApplication = createApplication(applicationInfo);
            if (applicationCreateApplication != null) {
                String str = applicationInfo.className;
                return applicationCreateApplication;
            }
        } catch (Exception e) {
            e.getMessage();
        }
        try {
            ClassLoader classLoader = getClassLoader(applicationInfo);
            if (classLoader == null) {
                classLoader = ClassLoader.getSystemClassLoader();
            }
            Application application = (Application) classLoader.loadClass(applicationInfo.className).newInstance();
            ensureApplicationBaseContext(application, applicationInfo);
            return application;
        } catch (Exception e2) {
            e2.getMessage();
            try {
                Application application2 = new Application() { // from class: com.app.framework.app.BActivityThread.4
                    @Override // android.app.Application
                    public void onCreate() {
                        super.onCreate();
                    }
                };
                ensureApplicationBaseContext(application2, applicationInfo);
                return application2;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    private Object createBindApplicationData(String str, String str2) {
        try {
            final PackageInfo packageInfo = BlackBoxCore.getBPackageManager().getPackageInfo(str, 8, getUserId());
            final ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            return new Object() { // from class: com.app.framework.app.BActivityThread.2
                public ApplicationInfo getInfo() {
                    return applicationInfo;
                }

                public List<ProviderInfo> getProviders() {
                    ProviderInfo[] providerInfoArr = packageInfo.providers;
                    return providerInfoArr != null ? Arrays.asList(providerInfoArr) : new ArrayList();
                }
            };
        } catch (Exception unused) {
            return new Object() { // from class: com.app.framework.app.BActivityThread.3
                public ApplicationInfo getInfo() {
                    return null;
                }

                public List<ProviderInfo> getProviders() {
                    return new ArrayList();
                }
            };
        }
    }

    private Context createFallbackContext(final String str) {
        try {
            final Context context = BlackBoxCore.getContext();
            if (context == null) {
                return null;
            }
            return new ContextWrapper(context) { // from class: com.app.framework.app.BActivityThread.5
                @Override // android.content.ContextWrapper, android.content.Context
                public Context getApplicationContext() {
                    try {
                        return context.getApplicationContext();
                    } catch (Exception e) {
                        e.getMessage();
                        return this;
                    }
                }

                @Override // android.content.ContextWrapper, android.content.Context
                public ClassLoader getClassLoader() {
                    try {
                        return context.getClassLoader();
                    } catch (Exception e) {
                        e.getMessage();
                        try {
                            return ClassLoader.getSystemClassLoader();
                        } catch (Exception e2) {
                            e2.getMessage();
                            return null;
                        }
                    }
                }

                @Override // android.content.ContextWrapper, android.content.Context
                public PackageManager getPackageManager() {
                    try {
                        return context.getPackageManager();
                    } catch (Exception e) {
                        e.getMessage();
                        return null;
                    }
                }

                @Override // android.content.ContextWrapper, android.content.Context
                public String getPackageName() {
                    return str;
                }

                @Override // android.content.ContextWrapper, android.content.Context
                public Resources getResources() {
                    try {
                        return context.getResources();
                    } catch (Exception e) {
                        e.getMessage();
                        try {
                            return Resources.getSystem();
                        } catch (Exception e2) {
                            e2.getMessage();
                            return null;
                        }
                    }
                }
            };
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    private Application createMinimalApplication(Context context, final String str) {
        try {
            Application application = new Application() { // from class: com.app.framework.app.BActivityThread.7
                @Override // android.content.ContextWrapper, android.content.Context
                public Context getApplicationContext() {
                    return this;
                }

                @Override // android.content.ContextWrapper, android.content.Context
                public String getPackageName() {
                    return str;
                }

                @Override // android.app.Application
                public void onCreate() {
                    super.onCreate();
                }
            };
            if (context != null) {
                try {
                    Method declaredMethod = Application.class.getDeclaredMethod("attachBaseContext", Context.class);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(application, context);
                } catch (Exception e) {
                    e.getMessage();
                }
            }
            return application;
        } catch (Exception unused) {
            return null;
        }
    }

    private static Context createMinimalPackageContext(ApplicationInfo applicationInfo) {
        try {
            Context context = BlackBoxCore.getContext();
            try {
                Context contextCreatePackageContext = context.createPackageContext(applicationInfo.packageName, 0);
                if (contextCreatePackageContext != null) {
                    return contextCreatePackageContext;
                }
            } catch (Exception e) {
                String str = applicationInfo.packageName;
                e.getMessage();
            }
            try {
                Context contextCreatePackageContext2 = context.createPackageContext(applicationInfo.packageName, 2);
                if (contextCreatePackageContext2 != null) {
                    return contextCreatePackageContext2;
                }
            } catch (Exception e2) {
                String str2 = applicationInfo.packageName;
                e2.getMessage();
            }
            try {
                Context contextCreatePackageContext3 = context.createPackageContext(applicationInfo.packageName, 1);
                if (contextCreatePackageContext3 != null) {
                    return contextCreatePackageContext3;
                }
            } catch (Exception e3) {
                String str3 = applicationInfo.packageName;
                e3.getMessage();
            }
        } catch (Exception e4) {
            String str4 = applicationInfo.packageName;
            e4.getMessage();
        }
        return createWrappedBaseContext(applicationInfo.packageName);
    }

    public static Context createPackageContext(ApplicationInfo applicationInfo) {
        try {
            return BlackBoxCore.getContext().createPackageContext(applicationInfo.packageName, 3);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static Context createWrappedBaseContext(final String str) {
        try {
            final Context context = BlackBoxCore.getContext();
            return new ContextWrapper(context) { // from class: com.app.framework.app.BActivityThread.6
                @Override // android.content.ContextWrapper, android.content.Context
                public Context getApplicationContext() {
                    return context.getApplicationContext();
                }

                @Override // android.content.ContextWrapper, android.content.Context
                public ClassLoader getClassLoader() {
                    return context.getClassLoader();
                }

                @Override // android.content.ContextWrapper, android.content.Context
                public PackageManager getPackageManager() {
                    return context.getPackageManager();
                }

                @Override // android.content.ContextWrapper, android.content.Context
                public String getPackageName() {
                    return str;
                }

                @Override // android.content.ContextWrapper, android.content.Context
                public Resources getResources() {
                    return context.getResources();
                }
            };
        } catch (Exception e) {
            e.getMessage();
            return BlackBoxCore.getContext();
        }
    }

    public static BActivityThread currentActivityThread() {
        if (sBActivityThread == null) {
            synchronized (BActivityThread.class) {
                try {
                    if (sBActivityThread == null) {
                        sBActivityThread = new BActivityThread();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sBActivityThread;
    }

    public static void ensureActivityContext(Activity activity) {
        Context context;
        if (activity == null) {
            return;
        }
        try {
            if (activity.getBaseContext() != null) {
                return;
            }
            try {
                context = getApplication();
                if (context == null) {
                    context = BlackBoxCore.getContext();
                }
            } catch (Exception e) {
                e.getMessage();
                context = BlackBoxCore.getContext();
            }
            if (context != null) {
                try {
                    Context contextCreatePackageContext = context.createPackageContext(activity.getPackageName(), 3);
                    Method declaredMethod = Activity.class.getDeclaredMethod("attachBaseContext", Context.class);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(activity, contextCreatePackageContext);
                } catch (Exception e2) {
                    e2.getMessage();
                }
            }
        } catch (Exception e3) {
            e3.getMessage();
        }
    }

    private void ensureApplicationBaseContext(Application application, ApplicationInfo applicationInfo) {
        try {
            if (application.getBaseContext() != null) {
                String str = applicationInfo.className;
                return;
            }
            Context contextCreatePackageContext = createPackageContext(applicationInfo);
            if (contextCreatePackageContext == null) {
                String str2 = applicationInfo.className;
                contextCreatePackageContext = createFallbackContext(applicationInfo.packageName);
            }
            if (contextCreatePackageContext == null) {
                String str3 = applicationInfo.className;
                return;
            }
            try {
                Method declaredMethod = Application.class.getDeclaredMethod("attachBaseContext", Context.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(application, contextCreatePackageContext);
                String str4 = applicationInfo.className;
            } catch (Exception e) {
                e.getMessage();
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    public static Activity getActivityByToken(IBinder iBinder) {
        return ((InterfaceC2634o0O0OOo) C2762o0OOoOO.create(InterfaceC2634o0O0OOo.class, ((InterfaceC3896oOoOoooo) C2762o0OOoOO.create(InterfaceC3896oOoOoooo.class, BlackBoxCore.mainThread(), false)).mActivities().get(iBinder), false)).activity();
    }

    public static AppConfig getAppConfig() {
        AppConfig appConfig;
        synchronized (mConfigLock) {
            appConfig = currentActivityThread().mAppConfig;
        }
        return appConfig;
    }

    public static String getAppPackageName() {
        if (getAppConfig() != null) {
            return getAppConfig().packageName;
        }
        if (currentActivityThread().mInitialApplication != null) {
            return currentActivityThread().mInitialApplication.getPackageName();
        }
        return null;
    }

    public static int getAppPid() {
        if (getAppConfig() == null) {
            return -1;
        }
        return getAppConfig().bpid;
    }

    public static String getAppProcessName() {
        if (getAppConfig() != null) {
            return getAppConfig().processName;
        }
        if (currentActivityThread().mBoundApplication != null) {
            return currentActivityThread().mBoundApplication.processName;
        }
        return null;
    }

    public static Application getApplication() {
        return currentActivityThread().mInitialApplication;
    }

    private ApplicationInfo getApplicationInfo(Object obj) {
        try {
            if (obj != null) {
                try {
                    ApplicationInfo applicationInfo = (ApplicationInfo) obj.getClass().getMethod("getInfo", null).invoke(obj, null);
                    if (applicationInfo != null) {
                        return applicationInfo;
                    }
                } catch (Exception e) {
                    e.getMessage();
                }
            }
            String appPackageName = BlackBoxCore.getAppPackageName();
            if (appPackageName != null) {
                return BlackBoxCore.getBPackageManager().getPackageInfo(appPackageName, 0, getUserId()).applicationInfo;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static int getBAppId() {
        return BUserHandle.getAppId(getBUid());
    }

    public static int getBUid() {
        if (getAppConfig() == null) {
            return 10000;
        }
        return getAppConfig().buid;
    }

    public static int getCallingBUid() {
        return getAppConfig() == null ? BlackBoxCore.getHostUid() : getAppConfig().callingBUid;
    }

    private ClassLoader getClassLoader(ApplicationInfo applicationInfo) {
        try {
            String str = applicationInfo.sourceDir;
            return str != null ? new PathClassLoader(str, ClassLoader.getSystemClassLoader()) : ClassLoader.getSystemClassLoader();
        } catch (Exception e) {
            e.getMessage();
            return ClassLoader.getSystemClassLoader();
        }
    }

    private List<ProviderInfo> getProviderInfoList(Object obj) {
        try {
            if (obj != null) {
                try {
                    List<ProviderInfo> list = (List) obj.getClass().getMethod("getProviders", null).invoke(obj, null);
                    if (list != null) {
                        return list;
                    }
                } catch (Exception e) {
                    e.getMessage();
                }
            }
            return new ArrayList();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public static List<ProviderInfo> getProviders() {
        return currentActivityThread().mProviders;
    }

    public static int getUid() {
        if (getAppConfig() == null) {
            return -1;
        }
        return getAppConfig().uid;
    }

    public static int getUserId() {
        if (getAppConfig() == null) {
            return 0;
        }
        return getAppConfig().userId;
    }

    private void handleSecurityException(SecurityException securityException, String str, String str2, Context context) {
        try {
            Application applicationCreateMinimalApplication = createMinimalApplication(context, str);
            if (applicationCreateMinimalApplication != null) {
                this.mInitialApplication = applicationCreateMinimalApplication;
                ((InterfaceC3896oOoOoooo) C2762o0OOoOO.create(InterfaceC3896oOoOoooo.class, BlackBoxCore.mainThread(), false))._set_mInitialApplication(this.mInitialApplication);
                ContextCompat.fix(this.mInitialApplication);
                return;
            }
        } catch (Exception e) {
            e.getMessage();
        }
        throw new RuntimeException("Unable to handle SecurityException", securityException);
    }

    public static void hookActivityThread() {
        Instrumentation instrumentationMInstrumentation;
        try {
            Object objMainThread = BlackBoxCore.mainThread();
            if (objMainThread != null && (instrumentationMInstrumentation = ((InterfaceC3896oOoOoooo) C2762o0OOoOO.create(InterfaceC3896oOoOoooo.class, objMainThread, false)).mInstrumentation()) != null && !(instrumentationMInstrumentation instanceof AppInstrumentation)) {
                try {
                    AppInstrumentation.get().injectHook();
                } catch (Exception e) {
                    e.getMessage();
                }
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    private void initializeJarEnvironment() {
        try {
            JarManager jarManager = JarManager.getInstance();
            if (!jarManager.isReady()) {
                jarManager.initializeSync();
            }
            File emptyJar = jarManager.getEmptyJar();
            if (emptyJar == null || !emptyJar.exists()) {
                jarManager.clearCache();
                jarManager.initializeSync();
                emptyJar = jarManager.getEmptyJar();
            }
            if (emptyJar == null || !emptyJar.exists()) {
                return;
            }
            emptyJar.getAbsolutePath();
        } catch (Exception unused) {
        }
    }

    private void installContentProvider(Application application, ProviderInfo providerInfo) {
        try {
            if (application == null) {
                String str = providerInfo.name;
                return;
            }
            ClassLoader classLoader = application.getClassLoader();
            if (classLoader == null) {
                String str2 = providerInfo.name;
                classLoader = ClassLoader.getSystemClassLoader();
            }
            ((ContentProvider) classLoader.loadClass(providerInfo.name).newInstance()).attachInfo(application, providerInfo);
        } catch (Exception unused) {
            String str3 = providerInfo.name;
        }
    }

    private void installContentProvidersWithFallback(Application application, Object obj) {
        try {
            List<ProviderInfo> providerInfoList = getProviderInfoList(obj);
            if (providerInfoList != null && !providerInfoList.isEmpty()) {
                providerInfoList.size();
                for (ProviderInfo providerInfo : providerInfoList) {
                    try {
                        installContentProvider(application, providerInfo);
                        String str = providerInfo.name;
                    } catch (Exception e) {
                        String str2 = providerInfo.name;
                        e.getMessage();
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public static void installProvider(Object obj, Context context, ProviderInfo providerInfo, Object obj2) throws IllegalAccessException, InvocationTargetException {
        Method methodFindMethodByFirstName = Reflector.findMethodByFirstName(obj.getClass(), "installProvider");
        if (methodFindMethodByFirstName != null) {
            methodFindMethodByFirstName.setAccessible(true);
            Boolean bool = Boolean.TRUE;
            methodFindMethodByFirstName.invoke(obj, context, obj2, providerInfo, Boolean.FALSE, bool, bool);
        }
    }

    private void installProviders(Context context, String str, List<ProviderInfo> list) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            context.getPackageName();
            list.size();
            for (ProviderInfo providerInfo : list) {
                try {
                    if (str.equals(providerInfo.processName) || providerInfo.processName.equals(context.getPackageName()) || providerInfo.multiprocess) {
                        installProvider(BlackBoxCore.mainThread(), context, providerInfo, null);
                    }
                } catch (Throwable th) {
                    String str2 = providerInfo.name;
                    th.toString();
                }
            }
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            ContentProviderDelegate.init();
        } catch (Throwable th2) {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            ContentProviderDelegate.init();
            throw th2;
        }
    }

    private void installProvidersWithErrorHandling(Context context, String str, List<ProviderInfo> list) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            for (ProviderInfo providerInfo : list) {
                try {
                    try {
                        if (str.equals(providerInfo.processName) || providerInfo.processName.equals(context.getPackageName()) || providerInfo.multiprocess) {
                            installProvider(BlackBoxCore.mainThread(), context, providerInfo, null);
                        }
                    } catch (Throwable th) {
                        th = th;
                        String str2 = providerInfo.name;
                        th.getMessage();
                    }
                } catch (SecurityException e) {
                    th = e;
                    String str3 = providerInfo.name;
                    th.getMessage();
                }
            }
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            try {
                ContentProviderDelegate.init();
            } catch (Exception e2) {
                e2.getMessage();
            }
        } catch (Throwable th2) {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            try {
                ContentProviderDelegate.init();
            } catch (Exception e3) {
                e3.getMessage();
            }
            throw th2;
        }
    }

    public static boolean isThreadInit() {
        return sBActivityThread != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindApplication$0(String str, String str2, ConditionVariable conditionVariable) {
        createBindApplicationData(str, str2);
        handleBindApplication(str, str2);
        conditionVariable.open();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$finishActivity$1(IBinder iBinder) {
        Map<IBinder, Object> mapMActivities = ((InterfaceC3896oOoOoooo) C2762o0OOoOO.create(InterfaceC3896oOoOoooo.class, BlackBoxCore.mainThread(), false)).mActivities();
        if (mapMActivities.isEmpty() || mapMActivities.get(iBinder) == null) {
            return;
        }
        Activity activityByToken = getActivityByToken(iBinder);
        while (activityByToken.getParent() != null) {
            activityByToken = activityByToken.getParent();
        }
        ActivityManagerCompat.finishActivity(iBinder, ((InterfaceC5533yN) C2762o0OOoOO.create(InterfaceC5533yN.class, activityByToken, false)).mResultCode().intValue(), ((InterfaceC5533yN) C2762o0OOoOO.create(InterfaceC5533yN.class, activityByToken, false)).mResultData());
        ((InterfaceC5533yN) C2762o0OOoOO.create(InterfaceC5533yN.class, activityByToken, false))._set_mFinished(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$handleNewIntent$2(Intent intent, IBinder iBinder) {
        if (Build.VERSION.SDK_INT >= 22) {
            intent = ((AK) C2762o0OOoOO.create(AK.class, null, false))._new(intent, BlackBoxCore.getHostPkg());
        }
        Object objMainThread = BlackBoxCore.mainThread();
        if (((InterfaceC3896oOoOoooo) C2762o0OOoOO.create(InterfaceC3896oOoOoooo.class, BlackBoxCore.mainThread(), false))._check_performNewIntents(null, null) != null) {
            ((InterfaceC3896oOoOoooo) C2762o0OOoOO.create(InterfaceC3896oOoOoooo.class, objMainThread, false)).performNewIntents(iBinder, Collections.singletonList(intent));
        } else if (((O0000OO) C2762o0OOoOO.create(O0000OO.class, objMainThread, false))._check_performNewIntents(null, null, false) != null) {
            ((O0000OO) C2762o0OOoOO.create(O0000OO.class, objMainThread, false)).performNewIntents(iBinder, Collections.singletonList(intent), true);
        } else if (((InterfaceC5468xK) C2762o0OOoOO.create(InterfaceC5468xK.class, objMainThread, false))._check_handleNewIntent(null, null) != null) {
            ((InterfaceC5468xK) C2762o0OOoOO.create(InterfaceC5468xK.class, objMainThread, false)).handleNewIntent(iBinder, Collections.singletonList(intent));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$scheduleReceiver$3(ReceiverData receiverData) {
        Intent intent = receiverData.intent;
        ActivityInfo activityInfo = receiverData.activityInfo;
        BroadcastReceiver.PendingResult pendingResultBuild = receiverData.data.build();
        BroadcastReceiver broadcastReceiver = null;
        try {
            Context baseContext = this.mInitialApplication.getBaseContext();
            ClassLoader classLoader = baseContext.getClassLoader();
            intent.setExtrasClassLoader(classLoader);
            BroadcastReceiver broadcastReceiver2 = (BroadcastReceiver) classLoader.loadClass(activityInfo.name).newInstance();
            try {
                ((G8) C2762o0OOoOO.create(G8.class, broadcastReceiver2, false)).setPendingResult(pendingResultBuild);
                broadcastReceiver2.onReceive(baseContext, intent);
                BroadcastReceiver.PendingResult pendingResult = ((G8) C2762o0OOoOO.create(G8.class, broadcastReceiver2, false)).getPendingResult();
                if (pendingResult != null) {
                    pendingResult.finish();
                }
                BlackBoxCore.getBActivityManager().finishBroadcast(receiverData.data);
            } catch (Throwable th) {
                th = th;
                broadcastReceiver = broadcastReceiver2;
                th.printStackTrace();
                Objects.toString(intent);
                Objects.toString(broadcastReceiver);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void onAfterApplicationOnCreate(String str, String str2, Application application) {
        Iterator<AppLifecycleCallback> it = BlackBoxCore.get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().afterApplicationOnCreate(str, str2, application, getUserId());
        }
    }

    private void onBeforeApplicationOnCreate(String str, String str2, Application application) {
        Objects.toString(application);
        Objects.toString(application != null ? application.getClassLoader() : "null");
        Iterator<AppLifecycleCallback> it = BlackBoxCore.get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().beforeApplicationOnCreate(str, str2, application, getUserId());
        }
    }

    private void onBeforeCreateApplication(String str, String str2, Context context) {
        Iterator<AppLifecycleCallback> it = BlackBoxCore.get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().beforeCreateApplication(str, str2, context, getUserId());
        }
    }

    private void setApplication(Application application) {
        try {
            this.mInitialApplication = application;
            ((InterfaceC3896oOoOoooo) C2762o0OOoOO.create(InterfaceC3896oOoOoooo.class, BlackBoxCore.mainThread(), false))._set_mInitialApplication(application);
        } catch (Exception unused) {
        }
    }

    @Override // com.app.framework.core.IBActivityThread
    public IBinder acquireContentProviderClient(ProviderInfo providerInfo) {
        if (!isInit()) {
            bindApplication(getAppConfig().packageName, getAppConfig().processName);
        }
        for (String str : providerInfo.authority.split(";")) {
            IInterface iInterfaceMContentProvider = ((InterfaceC0449Ai) C2762o0OOoOO.create(InterfaceC0449Ai.class, BlackBoxCore.getContext().getContentResolver().acquireContentProviderClient(str), false)).mContentProvider();
            if (iInterfaceMContentProvider != null) {
                return iInterfaceMContentProvider.asBinder();
            }
        }
        return null;
    }

    @Override // com.app.framework.core.IBActivityThread
    public void bindApplication() {
        if (isInit()) {
            return;
        }
        bindApplication(getAppPackageName(), getAppProcessName());
    }

    public JobService createJobService(ServiceInfo serviceInfo) {
        if (!currentActivityThread().isInit()) {
            currentActivityThread().bindApplication(serviceInfo.packageName, serviceInfo.processName);
        }
        try {
            JobService jobService = (JobService) ((InterfaceC1681gR) C2762o0OOoOO.create(InterfaceC1681gR.class, this.mBoundApplication.info, false)).getClassLoader().loadClass(serviceInfo.name).newInstance();
            try {
                Context contextCreatePackageContext = BlackBoxCore.getContext().createPackageContext(serviceInfo.packageName, 3);
                ((ZM) C2762o0OOoOO.create(ZM.class, contextCreatePackageContext, false)).setOuterContext(jobService);
                ((InterfaceC4009oQ) C2762o0OOoOO.create(InterfaceC4009oQ.class, jobService, false)).attach(contextCreatePackageContext, BlackBoxCore.mainThread(), serviceInfo.name, currentActivityThread().getActivityThread(), this.mInitialApplication, AbstractC3690oOOo0o.OooO00o().getDefault());
                ContextCompat.fix(contextCreatePackageContext);
                jobService.onCreate();
                jobService.onBind(null);
                return jobService;
            } catch (Exception e) {
                if (!serviceInfo.name.contains("google.android.gms") && !serviceInfo.name.contains("google.android.location")) {
                    e.getMessage();
                }
                return null;
            }
        } catch (ClassNotFoundException e2) {
            e = e2;
            if (serviceInfo.name.contains("google.android.gms") || serviceInfo.name.contains("google.android.location")) {
                return null;
            }
            e.printStackTrace();
            e.toString();
            return null;
        } catch (Exception e3) {
            e = e3;
            e.printStackTrace();
            String str = serviceInfo.name;
            e.toString();
            return null;
        }
    }

    public Service createService(ServiceInfo serviceInfo, IBinder iBinder) {
        if (!currentActivityThread().isInit()) {
            currentActivityThread().bindApplication(serviceInfo.packageName, serviceInfo.processName);
        }
        try {
            Service service = (Service) ((InterfaceC1681gR) C2762o0OOoOO.create(InterfaceC1681gR.class, this.mBoundApplication.info, false)).getClassLoader().loadClass(serviceInfo.name).newInstance();
            try {
                Context contextCreatePackageContext = BlackBoxCore.getContext().createPackageContext(serviceInfo.packageName, 3);
                ((ZM) C2762o0OOoOO.create(ZM.class, contextCreatePackageContext, false)).setOuterContext(service);
                ((InterfaceC4009oQ) C2762o0OOoOO.create(InterfaceC4009oQ.class, service, false)).attach(contextCreatePackageContext, BlackBoxCore.mainThread(), serviceInfo.name, iBinder, this.mInitialApplication, AbstractC3690oOOo0o.OooO00o().getDefault());
                ContextCompat.fix(contextCreatePackageContext);
                service.onCreate();
                return service;
            } catch (Exception e) {
                if (!serviceInfo.name.contains("google.android.gms") && !serviceInfo.name.contains("google.android.location")) {
                    e.getMessage();
                }
                return null;
            }
        } catch (ClassNotFoundException e2) {
            e = e2;
            if (serviceInfo.name.contains("google.android.gms") || serviceInfo.name.contains("google.android.location")) {
                return null;
            }
            e.printStackTrace();
            e.toString();
            return null;
        } catch (Exception e3) {
            e = e3;
            e.printStackTrace();
            String str = serviceInfo.name;
            e.toString();
            return null;
        }
    }

    @Override // com.app.framework.core.IBActivityThread
    public void finishActivity(final IBinder iBinder) {
        this.mH.post(new Runnable() { // from class: com.ninja.engine.o0OooO0
            @Override // java.lang.Runnable
            public final void run() {
                BActivityThread.lambda$finishActivity$1(iBinder);
            }
        });
    }

    @Override // com.app.framework.core.IBActivityThread
    public IBinder getActivityThread() {
        return ((InterfaceC3896oOoOoooo) C2762o0OOoOO.create(InterfaceC3896oOoOoooo.class, BlackBoxCore.mainThread(), false)).getApplicationThread();
    }

    public Object getPackageInfo() {
        return this.mBoundApplication.info;
    }

    public synchronized void handleBindApplication(String str, String str2) {
        Application applicationMakeApplication;
        try {
            if (isInit()) {
                return;
            }
            try {
                CrashHandler.create();
            } catch (Throwable unused) {
            }
            PackageInfo packageInfo = BlackBoxCore.getBPackageManager().getPackageInfo(str, 8, getUserId());
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (packageInfo.providers == null) {
                packageInfo.providers = new ProviderInfo[0];
            }
            this.mProviders.addAll(Arrays.asList(packageInfo.providers));
            Object objMBoundApplication = ((InterfaceC3896oOoOoooo) C2762o0OOoOO.create(InterfaceC3896oOoOoooo.class, BlackBoxCore.mainThread(), false)).mBoundApplication();
            Context contextCreatePackageContext = createPackageContext(applicationInfo);
            Object objMPackageInfo = ((ZM) C2762o0OOoOO.create(ZM.class, contextCreatePackageContext, false)).mPackageInfo();
            ((InterfaceC1681gR) C2762o0OOoOO.create(InterfaceC1681gR.class, objMPackageInfo, false))._set_mSecurityViolation(Boolean.FALSE);
            ((InterfaceC1681gR) C2762o0OOoOO.create(InterfaceC1681gR.class, objMPackageInfo, false))._set_mApplicationInfo(applicationInfo);
            int i = applicationInfo.targetSdkVersion;
            if (i < 9) {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(StrictMode.getThreadPolicy()).permitNetwork().build());
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 24 && i < 24) {
                StrictModeCompat.disableDeathOnFileUriExposure();
            }
            if (i2 >= 28) {
                WebView.setDataDirectorySuffix(getUserId() + ":" + str + ":" + str2);
            }
            VirtualRuntime.setupRuntime(str2, applicationInfo);
            ((VP) C2762o0OOoOO.create(VP.class, ((InterfaceC5024qQ) C2762o0OOoOO.create(InterfaceC5024qQ.class, null, false)).getRuntime(), false)).setTargetSdkVersion(applicationInfo.targetSdkVersion);
            if (BuildCompat.isS()) {
                ((InterfaceC1093Ua) C2762o0OOoOO.create(InterfaceC1093Ua.class, null, false)).setTargetSdkVersion(applicationInfo.targetSdkVersion);
            }
            NativeCore.init(i2);
            IOCore.get().enableRedirect(contextCreatePackageContext);
            AppBindData appBindData = new AppBindData();
            appBindData.appInfo = applicationInfo;
            appBindData.processName = str2;
            appBindData.info = objMPackageInfo;
            appBindData.providers = this.mProviders;
            InterfaceC3401oO0oOO0 interfaceC3401oO0oOO0 = (InterfaceC3401oO0oOO0) C2762o0OOoOO.create(InterfaceC3401oO0oOO0.class, objMBoundApplication, false);
            interfaceC3401oO0oOO0._set_instrumentationName(new ComponentName(appBindData.appInfo.packageName, Instrumentation.class.getName()));
            interfaceC3401oO0oOO0._set_appInfo(appBindData.appInfo);
            interfaceC3401oO0oOO0._set_info(appBindData.info);
            interfaceC3401oO0oOO0._set_processName(appBindData.processName);
            interfaceC3401oO0oOO0._set_providers(appBindData.providers);
            this.mBoundApplication = appBindData;
            if (C3065o0oo0ooo.classReady((Class<?>) InterfaceC3904oOoo0000.class) != null) {
                Security.removeProvider("AndroidNSSP");
                ((InterfaceC4275oo0OoO0) C2762o0OOoOO.create(InterfaceC4275oo0OoO0.class, null, false)).install(contextCreatePackageContext);
            }
            try {
                onBeforeCreateApplication(str, str2, contextCreatePackageContext);
                try {
                    applicationMakeApplication = ((InterfaceC1681gR) C2762o0OOoOO.create(InterfaceC1681gR.class, objMPackageInfo, false)).makeApplication(false, null);
                } catch (Exception unused2) {
                    applicationMakeApplication = null;
                }
                if (applicationMakeApplication == null) {
                    try {
                        applicationMakeApplication = ((InterfaceC1681gR) C2762o0OOoOO.create(InterfaceC1681gR.class, objMPackageInfo, false)).makeApplication(true, null);
                    } catch (Exception unused3) {
                    }
                    if (applicationMakeApplication == null) {
                        try {
                            applicationMakeApplication = (Application) contextCreatePackageContext;
                            if (applicationMakeApplication == null) {
                                throw new RuntimeException("Unable to create application context");
                            }
                        } catch (Exception e) {
                            throw new RuntimeException("Unable to makeApplication - all fallback attempts failed", e);
                        }
                    }
                }
                this.mInitialApplication = applicationMakeApplication;
                ((InterfaceC3896oOoOoooo) C2762o0OOoOO.create(InterfaceC3896oOoOoooo.class, BlackBoxCore.mainThread(), false))._set_mInitialApplication(this.mInitialApplication);
                ContextCompat.fix((Context) ((InterfaceC3896oOoOoooo) C2762o0OOoOO.create(InterfaceC3896oOoOoooo.class, BlackBoxCore.mainThread(), false)).getSystemContext());
                ContextCompat.fix(this.mInitialApplication);
                appBindData.providers.size();
                installProviders(this.mInitialApplication, appBindData.processName, appBindData.providers);
                onBeforeApplicationOnCreate(str, str2, applicationMakeApplication);
                AppInstrumentation.get().callApplicationOnCreate(applicationMakeApplication);
                onAfterApplicationOnCreate(str, str2, applicationMakeApplication);
                HookManager.get().checkEnv(HCallbackProxy.class);
            } catch (Exception e2) {
                throw new RuntimeException("Unable to makeApplication", e2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.app.framework.core.IBActivityThread
    public void handleNewIntent(final IBinder iBinder, final Intent intent) {
        this.mH.post(new Runnable() { // from class: com.ninja.engine.o0O0Oo0O
            @Override // java.lang.Runnable
            public final void run() {
                BActivityThread.lambda$handleNewIntent$2(intent, iBinder);
            }
        });
    }

    public void initProcess(AppConfig appConfig) {
        synchronized (mConfigLock) {
            try {
                AppConfig appConfig2 = this.mAppConfig;
                if (appConfig2 != null && !appConfig2.packageName.equals(appConfig.packageName)) {
                    throw new RuntimeException("reject init process: " + appConfig.processName + ", this process is : " + this.mAppConfig.processName);
                }
                this.mAppConfig = appConfig;
                final IBinder iBinderAsBinder = asBinder();
                try {
                    iBinderAsBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.app.framework.app.BActivityThread.1
                        @Override // android.os.IBinder.DeathRecipient
                        public void binderDied() {
                            synchronized (BActivityThread.mConfigLock) {
                                try {
                                    iBinderAsBinder.linkToDeath(this, 0);
                                } catch (RemoteException unused) {
                                }
                                BActivityThread.this.mAppConfig = null;
                            }
                        }
                    }, 0);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean isInit() {
        return this.mBoundApplication != null;
    }

    public void loadXposed(Context context) {
        String appPackageName = getAppPackageName();
        String appProcessName = getAppProcessName();
        if (!TextUtils.isEmpty(appPackageName) && !TextUtils.isEmpty(appProcessName) && BXposedManager.get().isXPEnable()) {
            appPackageName.equals(appProcessName);
            Iterator<InstalledModule> it = BXposedManager.get().getInstalledModules().iterator();
            while (it.hasNext()) {
                boolean z = it.next().enable;
            }
        }
        if (BlackBoxCore.get().isHideXposed()) {
            NativeCore.hideXposed();
        }
    }

    @Override // com.app.framework.core.IBActivityThread
    public IBinder peekService(Intent intent) {
        return AppServiceDispatcher.get().peekService(intent);
    }

    @Override // com.app.framework.core.IBActivityThread
    public void restartJobService(String str) {
    }

    @Override // com.app.framework.core.IBActivityThread
    public void scheduleReceiver(final ReceiverData receiverData) {
        if (!isInit()) {
            bindApplication();
        }
        this.mH.post(new Runnable() { // from class: com.ninja.engine.o0O0Oo0
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.lambda$scheduleReceiver$3(receiverData);
            }
        });
    }

    @Override // com.app.framework.core.IBActivityThread
    public void stopService(Intent intent) {
        AppServiceDispatcher.get().stopService(intent);
    }

    public void bindApplication(final String str, final String str2) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            createBindApplicationData(str, str2);
            handleBindApplication(str, str2);
        } else {
            final ConditionVariable conditionVariable = new ConditionVariable();
            BlackBoxCore.get().getHandler().post(new Runnable() { // from class: com.ninja.engine.o0O0Oo0o
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.lambda$bindApplication$0(str, str2, conditionVariable);
                }
            });
            conditionVariable.block();
        }
    }
}
