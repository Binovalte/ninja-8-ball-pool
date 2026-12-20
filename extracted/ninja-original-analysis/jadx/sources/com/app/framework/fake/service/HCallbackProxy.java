package com.app.framework.fake.service;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.app.framework.BlackBoxCore;
import com.app.framework.app.BActivityThread;
import com.app.framework.fake.hook.IInjectHook;
import com.app.framework.proxy.ProxyManifest;
import com.app.framework.proxy.record.ProxyActivityRecord;
import com.app.framework.utils.compat.BuildCompat;
import com.ninja.engine.AbstractC3690oOOo0o;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.C3065o0oo0ooo;
import com.ninja.engine.GS;
import com.ninja.engine.InterfaceC0725Kn;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1745hN;
import com.ninja.engine.InterfaceC1812iM;
import com.ninja.engine.InterfaceC2634o0O0OOo;
import com.ninja.engine.InterfaceC3896oOoOoooo;
import com.ninja.engine.InterfaceC4276oo0OoO00;
import com.ninja.engine.InterfaceC4733oooO0OO;
import com.ninja.engine.InterfaceC5354vQ;
import com.ninja.engine.ON;
import com.ninja.engine.QM;
import java.lang.reflect.Proxy;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class HCallbackProxy implements IInjectHook, Handler.Callback {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String TAG = "HCallbackStub";
    private AtomicBoolean mBeing = new AtomicBoolean(false);
    private Handler.Callback mOtherCallback;

    private void checkActivityClient() {
        try {
            Object activityClientController = ((InterfaceC1745hN) C2762o0OOoOO.create(InterfaceC1745hN.class, null, false)).getActivityClientController();
            if (activityClientController instanceof Proxy) {
                return;
            }
            IActivityClientProxy iActivityClientProxy = new IActivityClientProxy(activityClientController);
            iActivityClientProxy.onlyProxy(true);
            iActivityClientProxy.injectHook();
            ((InterfaceC1812iM) C2762o0OOoOO.create(InterfaceC1812iM.class, ((QM) C2762o0OOoOO.create(QM.class, ((InterfaceC1745hN) C2762o0OOoOO.create(InterfaceC1745hN.class, null, false)).getInstance(), false)).INTERFACE_SINGLETON(), false))._set_mKnownInstance(iActivityClientProxy.getProxyInvocation());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void fixLaunchActivityConfiguration(ON on, ActivityInfo activityInfo) {
        Display defaultDisplay;
        int iMax;
        int iMax2;
        int i;
        try {
            int i2 = activityInfo.screenOrientation;
            boolean z = i2 == 0 || i2 == 6 || i2 == 8 || i2 == 11;
            boolean z2 = i2 == 1 || i2 == 7 || i2 == 9 || i2 == 12;
            if (z || z2) {
                try {
                    WindowManager windowManager = (WindowManager) BlackBoxCore.getContext().getSystemService("window");
                    defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
                } catch (Throwable unused) {
                }
                if (defaultDisplay == null) {
                    return;
                }
                DisplayMetrics displayMetrics = new DisplayMetrics();
                defaultDisplay.getRealMetrics(displayMetrics);
                int i3 = displayMetrics.widthPixels;
                int i4 = displayMetrics.heightPixels;
                if (z) {
                    iMax2 = Math.max(i3, i4);
                    iMax = Math.min(i3, i4);
                    i = 2;
                } else {
                    int iMin = Math.min(i3, i4);
                    iMax = Math.max(i3, i4);
                    iMax2 = iMin;
                    i = 1;
                }
                Configuration configuration = new Configuration();
                try {
                    Configuration configurationMCurConfig = on.mCurConfig();
                    if (configurationMCurConfig != null) {
                        configuration.setTo(configurationMCurConfig);
                    }
                } catch (Throwable unused2) {
                }
                configuration.orientation = i;
                float f = displayMetrics.density;
                int i5 = (int) (iMax2 / f);
                configuration.screenWidthDp = i5;
                int i6 = (int) (iMax / f);
                configuration.screenHeightDp = i6;
                configuration.smallestScreenWidthDp = Math.min(i5, i6);
                try {
                    on._set_mCurConfig(configuration);
                } catch (Throwable unused3) {
                }
                try {
                    Configuration configuration2 = new Configuration();
                    configuration2.orientation = i;
                    configuration2.screenWidthDp = configuration.screenWidthDp;
                    configuration2.screenHeightDp = configuration.screenHeightDp;
                    configuration2.smallestScreenWidthDp = configuration.smallestScreenWidthDp;
                    on._set_mOverrideConfig(configuration2);
                } catch (Throwable unused4) {
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private Handler getH() {
        return ((InterfaceC3896oOoOoooo) C2762o0OOoOO.create(InterfaceC3896oOoOoooo.class, BlackBoxCore.mainThread(), false)).mH();
    }

    private Handler.Callback getHCallback() {
        return ((InterfaceC0725Kn) C2762o0OOoOO.create(InterfaceC0725Kn.class, getH(), false)).mCallback();
    }

    private Object getLaunchActivityItem(Object obj) {
        List<Object> listMActivityCallbacks = ((GS) C2762o0OOoOO.create(GS.class, obj, false)).mActivityCallbacks();
        if (listMActivityCallbacks == null) {
            Objects.toString(obj);
            return null;
        }
        for (Object obj2 : listMActivityCallbacks) {
            if (C3065o0oo0ooo.classReady((Class<?>) ON.class).getName().equals(obj2.getClass().getCanonicalName())) {
                return obj2;
            }
        }
        return null;
    }

    private boolean handleCreateService(Object obj) {
        if (BActivityThread.getAppConfig() != null) {
            String appPackageName = BActivityThread.getAppPackageName();
            ServiceInfo serviceInfoInfo = ((InterfaceC4276oo0OoO00) C2762o0OOoOO.create(InterfaceC4276oo0OoO00.class, obj, false)).info();
            if (!serviceInfoInfo.name.equals(ProxyManifest.getProxyService(BActivityThread.getAppPid())) && !serviceInfoInfo.name.equals(ProxyManifest.getProxyJobService(BActivityThread.getAppPid()))) {
                Objects.toString(obj);
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(appPackageName, serviceInfoInfo.name));
                BlackBoxCore.getBActivityManager().startService(intent, null, false, BActivityThread.getUserId());
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0119  */
    private boolean handleLaunchActivity(Object obj) {
        Intent intent;
        IBinder iBinderMActivityToken;
        ProxyActivityRecord proxyActivityRecordCreate;
        ActivityInfo activityInfo;
        Object launchActivityItem = BuildCompat.isPie() ? getLaunchActivityItem(obj) : obj;
        if (launchActivityItem == null) {
            return false;
        }
        if (BuildCompat.isPie()) {
            intent = ((ON) C2762o0OOoOO.create(ON.class, launchActivityItem, false)).mIntent();
            iBinderMActivityToken = ((GS) C2762o0OOoOO.create(GS.class, obj, false)).mActivityToken();
        } else {
            InterfaceC2634o0O0OOo interfaceC2634o0O0OOo = (InterfaceC2634o0O0OOo) C2762o0OOoOO.create(InterfaceC2634o0O0OOo.class, launchActivityItem, false);
            intent = interfaceC2634o0O0OOo.intent();
            iBinderMActivityToken = interfaceC2634o0O0OOo.token();
        }
        if (intent != null && (activityInfo = (proxyActivityRecordCreate = ProxyActivityRecord.create(intent)).mActivityInfo) != null) {
            if (BActivityThread.getAppConfig() == null) {
                BlackBoxCore.getBActivityManager().restartProcess(activityInfo.packageName, activityInfo.processName, proxyActivityRecordCreate.mUserId);
                Intent launchIntentForPackage = proxyActivityRecordCreate.mTarget;
                if (launchIntentForPackage == null) {
                    launchIntentForPackage = BlackBoxCore.getBPackageManager().getLaunchIntentForPackage(activityInfo.packageName, proxyActivityRecordCreate.mUserId);
                }
                intent.setExtrasClassLoader(getClass().getClassLoader());
                ProxyActivityRecord.saveStub(intent, launchIntentForPackage, proxyActivityRecordCreate.mActivityInfo, proxyActivityRecordCreate.mActivityRecord, proxyActivityRecordCreate.mUserId);
                if (BuildCompat.isPie()) {
                    ON on = (ON) C2762o0OOoOO.create(ON.class, launchActivityItem, false);
                    on._set_mIntent(intent);
                    on._set_mInfo(activityInfo);
                } else {
                    InterfaceC2634o0O0OOo interfaceC2634o0O0OOo2 = (InterfaceC2634o0O0OOo) C2762o0OOoOO.create(InterfaceC2634o0O0OOo.class, launchActivityItem, false);
                    interfaceC2634o0O0OOo2._set_intent(intent);
                    interfaceC2634o0O0OOo2._set_activityInfo(activityInfo);
                }
                return true;
            }
            if (!BActivityThread.currentActivityThread().isInit()) {
                BActivityThread.currentActivityThread().bindApplication(activityInfo.packageName, activityInfo.processName);
                return true;
            }
            BlackBoxCore.getBActivityManager().onActivityCreated(((InterfaceC5354vQ) C2762o0OOoOO.create(InterfaceC5354vQ.class, AbstractC3690oOOo0o.OooO00o().getDefault(), false)).getTaskForActivity(iBinderMActivityToken, false).intValue(), iBinderMActivityToken, proxyActivityRecordCreate.mActivityRecord);
            if (BuildCompat.isTiramisu()) {
                ON on2 = (ON) C2762o0OOoOO.create(ON.class, launchActivityItem, false);
                on2._set_mIntent(proxyActivityRecordCreate.mTarget);
                on2._set_mInfo(activityInfo);
                fixLaunchActivityConfiguration(on2, activityInfo);
            } else if (BuildCompat.isS()) {
                InterfaceC2634o0O0OOo interfaceC2634o0O0OOo3 = (InterfaceC2634o0O0OOo) C2762o0OOoOO.create(InterfaceC2634o0O0OOo.class, ((InterfaceC3896oOoOoooo) C2762o0OOoOO.create(InterfaceC3896oOoOoooo.class, BlackBoxCore.mainThread(), false)).getLaunchingActivity(iBinderMActivityToken), false);
                interfaceC2634o0O0OOo3._set_intent(proxyActivityRecordCreate.mTarget);
                interfaceC2634o0O0OOo3._set_activityInfo(activityInfo);
                interfaceC2634o0O0OOo3._set_packageInfo(BActivityThread.currentActivityThread().getPackageInfo());
                checkActivityClient();
            } else if (BuildCompat.isPie()) {
                ON on3 = (ON) C2762o0OOoOO.create(ON.class, launchActivityItem, false);
                on3._set_mIntent(proxyActivityRecordCreate.mTarget);
                on3._set_mInfo(activityInfo);
                fixLaunchActivityConfiguration(on3, activityInfo);
            } else {
                InterfaceC2634o0O0OOo interfaceC2634o0O0OOo4 = (InterfaceC2634o0O0OOo) C2762o0OOoOO.create(InterfaceC2634o0O0OOo.class, launchActivityItem, false);
                interfaceC2634o0O0OOo4._set_intent(proxyActivityRecordCreate.mTarget);
                interfaceC2634o0O0OOo4._set_activityInfo(activityInfo);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0075 A[Catch: all -> 0x003e, TRY_LEAVE, TryCatch #0 {all -> 0x003e, blocks: (B:4:0x000a, B:7:0x0013, B:9:0x0025, B:11:0x002d, B:12:0x0035, B:22:0x0063, B:24:0x0075, B:27:0x0081, B:29:0x0085, B:17:0x0040, B:19:0x0052, B:21:0x005a), top: B:36:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0081 A[Catch: all -> 0x003e, TRY_ENTER, TryCatch #0 {all -> 0x003e, blocks: (B:4:0x000a, B:7:0x0013, B:9:0x0025, B:11:0x002d, B:12:0x0035, B:22:0x0063, B:24:0x0075, B:27:0x0081, B:29:0x0085, B:17:0x0040, B:19:0x0052, B:21:0x005a), top: B:36:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0085 A[Catch: all -> 0x003e, TRY_LEAVE, TryCatch #0 {all -> 0x003e, blocks: (B:4:0x000a, B:7:0x0013, B:9:0x0025, B:11:0x002d, B:12:0x0035, B:22:0x0063, B:24:0x0075, B:27:0x0081, B:29:0x0085, B:17:0x0040, B:19:0x0052, B:21:0x005a), top: B:36:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:31:0x008a A[DONT_GENERATE] */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(@InterfaceC1485da Message message) {
        Handler h;
        Message messageObtain;
        Handler.Callback callback;
        boolean zHandleMessage;
        if (this.mBeing.getAndSet(true)) {
            return false;
        }
        try {
            if (BuildCompat.isPie()) {
                if (message.what == ((InterfaceC4733oooO0OO) C2762o0OOoOO.create(InterfaceC4733oooO0OO.class, null, false)).EXECUTE_TRANSACTION().intValue() && handleLaunchActivity(message.obj)) {
                    h = getH();
                    messageObtain = Message.obtain(message);
                    h.sendMessageAtFrontOfQueue(messageObtain);
                    return true;
                }
                if (message.what == ((InterfaceC4733oooO0OO) C2762o0OOoOO.create(InterfaceC4733oooO0OO.class, null, false)).CREATE_SERVICE().intValue()) {
                    zHandleMessage = handleCreateService(message.obj);
                } else {
                    callback = this.mOtherCallback;
                    if (callback != null) {
                        return false;
                    }
                    zHandleMessage = callback.handleMessage(message);
                }
                return zHandleMessage;
            }
            if (message.what == ((InterfaceC4733oooO0OO) C2762o0OOoOO.create(InterfaceC4733oooO0OO.class, null, false)).LAUNCH_ACTIVITY().intValue() && handleLaunchActivity(message.obj)) {
                h = getH();
                messageObtain = Message.obtain(message);
                h.sendMessageAtFrontOfQueue(messageObtain);
                return true;
            }
            if (message.what == ((InterfaceC4733oooO0OO) C2762o0OOoOO.create(InterfaceC4733oooO0OO.class, null, false)).CREATE_SERVICE().intValue()) {
                zHandleMessage = handleCreateService(message.obj);
            } else {
                callback = this.mOtherCallback;
                if (callback != null) {
                    return false;
                }
                zHandleMessage = callback.handleMessage(message);
            }
            return zHandleMessage;
        } finally {
            this.mBeing.set(false);
        }
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public void injectHook() {
        Handler.Callback hCallback = getHCallback();
        this.mOtherCallback = hCallback;
        if (hCallback != null && (hCallback == this || hCallback.getClass().getName().equals(getClass().getName()))) {
            this.mOtherCallback = null;
        }
        ((InterfaceC0725Kn) C2762o0OOoOO.create(InterfaceC0725Kn.class, getH(), false))._set_mCallback(this);
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        Handler.Callback hCallback = getHCallback();
        return (hCallback == null || hCallback == this) ? false : true;
    }
}
