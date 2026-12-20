package com.app.framework.fake.service;

import android.app.ActivityManager;
import android.app.IServiceConnection;
import android.content.ComponentName;
import android.content.IIntentReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Binder;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.app.framework.BlackBoxCore;
import com.app.framework.app.BActivityThread;
import com.app.framework.core.GmsCore;
import com.app.framework.core.env.AppSystemEnv;
import com.app.framework.entity.am.RunningAppProcessInfo;
import com.app.framework.entity.am.RunningServiceInfo;
import com.app.framework.fake.delegate.ContentProviderDelegate;
import com.app.framework.fake.delegate.InnerReceiverDelegate;
import com.app.framework.fake.delegate.ServiceConnectionDelegate;
import com.app.framework.fake.frameworks.BActivityManager;
import com.app.framework.fake.frameworks.BPackageManager;
import com.app.framework.fake.hook.ClassInvocationStub;
import com.app.framework.fake.hook.MethodHook;
import com.app.framework.fake.hook.ProxyMethod;
import com.app.framework.fake.hook.ScanClass;
import com.app.framework.fake.service.base.PkgMethodProxy;
import com.app.framework.proxy.ProxyManifest;
import com.app.framework.proxy.record.ProxyBroadcastRecord;
import com.app.framework.proxy.record.ProxyPendingRecord;
import com.app.framework.utils.FakeAdvertisingId;
import com.app.framework.utils.MethodParameterUtils;
import com.app.framework.utils.compat.BuildCompat;
import com.app.framework.utils.compat.ParceledListSliceCompat;
import com.app.framework.utils.compat.TaskDescriptionCompat;
import com.ninja.engine.AbstractC3690oOOo0o;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.C3468oOO000oO;
import com.ninja.engine.C3819oOoO0oo;
import com.ninja.engine.EN;
import com.ninja.engine.InterfaceC0872OooOOO0;
import com.ninja.engine.InterfaceC2633o0O0OOOo;
import com.ninja.engine.InterfaceC3703oOOoO0o;
import com.ninja.engine.InterfaceC3895oOoOoooO;
import com.ninja.engine.InterfaceC5537yR;
import com.ninja.engine.UD;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@ScanClass({ActivityManagerCommonProxy.class})
public class IActivityManagerProxy extends ClassInvocationStub {
    private static final String ADVERTISING_ID_ACTION = "com.google.android.gms.ads.identifier.service.START";
    private static final String ADVERTISING_ID_DESCRIPTOR = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";
    public static final String TAG = "ActivityManagerStub";
    private static final Set<String> THREAT_EVENT_ACTIONS = new HashSet(Arrays.asList("HookFrameworkDetected", "IllegalDisplayEvent", "IllegalAccessibilityServiceEvent", "FridaDetected", "FridaCustomDetected", "MagiskManagerDetected", "RootedDevice", "UnknownSourcesEnabled", "DetectUnlockedBootloader", "OverlayDetected", "DeveloperOptionsEnabled", "ActiveADBDetected", "RuntimeBundleValidationViolation"));
    private static final int TRANSACTION_GET_ID = 1;
    private static final int TRANSACTION_IS_LIMIT_AD_TRACKING_ENABLED = 2;
    private static final int TRANSACTION_IS_LIMIT_AD_TRACKING_ENABLED_NO_ARG = 6;

    @ProxyMethod("bindIsolatedService")
    public static class BindIsolatedService extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            objArr[6] = null;
            return IActivityManagerProxy.BindServiceCommon(obj, method, objArr, 7);
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public boolean isEnable() {
            return BlackBoxCore.get().isBlackProcess() || BlackBoxCore.get().isServerProcess();
        }
    }

    @ProxyMethod("bindService")
    public static class BindService extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return IActivityManagerProxy.BindServiceCommon(obj, method, objArr, 6);
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public boolean isEnable() {
            return BlackBoxCore.get().isBlackProcess() || BlackBoxCore.get().isServerProcess();
        }
    }

    @ProxyMethod("broadcastIntent")
    public static class BroadcastIntent extends MethodHook {
        public int getIntentIndex(Object[] objArr) {
            for (int i = 0; i < objArr.length; i++) {
                if (objArr[i] instanceof Intent) {
                    return i;
                }
            }
            return 1;
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            int intentIndex = getIntentIndex(objArr);
            Intent intent = (Intent) objArr[intentIndex];
            if (intent != null && intent.getAction() != null && IActivityManagerProxy.THREAT_EVENT_ACTIONS.contains(intent.getAction())) {
                intent.getAction();
                return 0;
            }
            Intent intentSendBroadcast = BlackBoxCore.getBActivityManager().sendBroadcast(intent, (String) objArr[intentIndex + 1], BActivityThread.getUserId());
            if (intentSendBroadcast != null) {
                intentSendBroadcast.setExtrasClassLoader(BActivityThread.getApplication().getClassLoader());
                ProxyBroadcastRecord.saveStub(intentSendBroadcast, intent, BActivityThread.getUserId());
                objArr[intentIndex] = intentSendBroadcast;
            }
            for (int i = 0; i < objArr.length; i++) {
                if (objArr[i] instanceof String[]) {
                    objArr[i] = null;
                }
            }
            if (objArr.length > 0) {
                int length = objArr.length - 1;
                Object obj2 = objArr[length];
                if ((obj2 instanceof Integer) && ((Integer) obj2).intValue() == -1) {
                    objArr[length] = 0;
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("broadcastIntentWithFeature")
    public static class BroadcastIntentWithFeature extends BroadcastIntent {
    }

    @ProxyMethod("getContentProvider")
    public static class GetContentProvider extends MethodHook {
        private static boolean isGmsAuthority(String str) {
            if (str == null) {
                return false;
            }
            return str.startsWith("com.google.android.gms.") || str.equals(GmsCore.GSF_PKG) || str.startsWith("com.google.android.gsf.") || str.equals("com.google.settings");
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0010  */
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            String str;
            try {
                if (objArr.length > 2) {
                    Object obj2 = objArr[2];
                    if (obj2 instanceof String) {
                        str = (String) obj2;
                    } else {
                        str = C3819oOoO0oo.OooO00o;
                    }
                } else {
                    str = C3819oOoO0oo.OooO00o;
                }
                if (objArr.length > 2 && (objArr[1] instanceof String)) {
                    objArr[1] = BlackBoxCore.getHostPkg();
                }
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke == null) {
                    return null;
                }
                try {
                    ContentProviderDelegate.update(objInvoke, str);
                } catch (Exception e) {
                    e.getMessage();
                }
                return objInvoke;
            } catch (Exception e2) {
                e2.getMessage();
                return null;
            }
        }
    }

    @ProxyMethod("getIntentSender")
    public static class GetIntentSender extends MethodHook {
        private int getIntentsIndex(Object[] objArr) {
            for (int i = 0; i < objArr.length; i++) {
                if (objArr[i] instanceof Intent[]) {
                    return i;
                }
            }
            return BuildCompat.isR() ? 6 : 5;
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            int iIntValue = ((Integer) objArr[0]).intValue();
            Intent[] intentArr = (Intent[]) objArr[getIntentsIndex(objArr)];
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            for (int i = 0; i < intentArr.length; i++) {
                Intent intent = intentArr[i];
                if (iIntValue == 2) {
                    Intent intent2 = new Intent();
                    intent2.setComponent(new ComponentName(BlackBoxCore.getHostPkg(), ProxyManifest.getProxyPendingActivity(BActivityThread.getAppPid())));
                    ProxyPendingRecord.saveStub(intent2, intent, BActivityThread.getUserId());
                    intentArr[i] = intent2;
                }
            }
            IInterface iInterface = (IInterface) method.invoke(obj, objArr);
            if (iInterface != null) {
                String[] packagesForUid = BPackageManager.get().getPackagesForUid(BActivityThread.getCallingBUid());
                if (packagesForUid.length < 1) {
                    packagesForUid = new String[]{BlackBoxCore.getHostPkg()};
                }
                BlackBoxCore.getBActivityManager().getIntentSender(iInterface.asBinder(), packagesForUid[0], BActivityThread.getCallingBUid());
            }
            return iInterface;
        }
    }

    @ProxyMethod("getIntentSenderWithFeature")
    public static class GetIntentSenderWithFeature extends GetIntentSender {
    }

    @ProxyMethod("getIntentSenderWithSourceToken")
    public static class GetIntentSenderWithSourceToken extends GetIntentSender {
    }

    @ProxyMethod("getRunningAppProcesses")
    public static class GetRunningAppProcesses extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            RunningAppProcessInfo runningAppProcesses = BActivityManager.get().getRunningAppProcesses(BActivityThread.getAppPackageName(), BActivityThread.getUserId());
            return runningAppProcesses == null ? new ArrayList() : runningAppProcesses.mAppProcessInfoList;
        }
    }

    @ProxyMethod("getServices")
    public static class GetServices extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            RunningServiceInfo runningServices = BActivityManager.get().getRunningServices(BActivityThread.getAppPackageName(), BActivityThread.getUserId());
            return runningServices == null ? new ArrayList() : runningServices.mRunningServiceInfoList;
        }
    }

    @ProxyMethod("grantUriPermission")
    public static class GrantUriPermission extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            MethodParameterUtils.replaceLastUid(objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("peekService")
    public static class PeekService extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            MethodParameterUtils.replaceLastAppPkg(objArr);
            return BlackBoxCore.getBActivityManager().peekService((Intent) objArr[0], (String) objArr[1], BActivityThread.getUserId());
        }
    }

    @ProxyMethod("publishService")
    public static class PublishService extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("registerReceiver")
    public static class RegisterReceiver extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (IActivityManagerProxy.isThreatEventFilter(objArr, 3)) {
                IntentFilter intentFilter = (IntentFilter) objArr[3];
                if (intentFilter.countActions() > 0) {
                    intentFilter.getAction(0);
                }
                return null;
            }
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            Object obj2 = objArr[2];
            if (obj2 != null) {
                IIntentReceiver iIntentReceiver = (IIntentReceiver) obj2;
                IIntentReceiver iIntentReceiverCreateProxy = InnerReceiverDelegate.createProxy(iIntentReceiver);
                WeakReference<?> weakReferenceMDispatcher = ((InterfaceC2633o0O0OOOo) C2762o0OOoOO.create(InterfaceC2633o0O0OOOo.class, iIntentReceiver, false)).mDispatcher();
                if (weakReferenceMDispatcher != null) {
                    ((InterfaceC0872OooOOO0) C2762o0OOoOO.create(InterfaceC0872OooOOO0.class, weakReferenceMDispatcher.get(), false))._set_mIIntentReceiver(iIntentReceiverCreateProxy);
                }
                objArr[2] = iIntentReceiverCreateProxy;
            }
            if (objArr[4] != null) {
                objArr[4] = null;
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("registerReceiverWithFeature")
    public static class RegisterReceiverWithFeature extends MethodHook {
        public int getPermissionIndex() {
            return BuildCompat.isS() ? 6 : 5;
        }

        public int getReceiverIndex() {
            return BuildCompat.isS() ? 4 : 3;
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            int receiverIndex = getReceiverIndex() + 1;
            if (IActivityManagerProxy.isThreatEventFilter(objArr, receiverIndex)) {
                IntentFilter intentFilter = (IntentFilter) objArr[receiverIndex];
                if (intentFilter.countActions() > 0) {
                    intentFilter.getAction(0);
                }
                return null;
            }
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            int receiverIndex2 = getReceiverIndex();
            Object obj2 = objArr[receiverIndex2];
            if (obj2 != null) {
                IIntentReceiver iIntentReceiver = (IIntentReceiver) obj2;
                IIntentReceiver iIntentReceiverCreateProxy = InnerReceiverDelegate.createProxy(iIntentReceiver);
                WeakReference<?> weakReferenceMDispatcher = ((InterfaceC2633o0O0OOOo) C2762o0OOoOO.create(InterfaceC2633o0O0OOOo.class, iIntentReceiver, false)).mDispatcher();
                if (weakReferenceMDispatcher != null) {
                    ((InterfaceC0872OooOOO0) C2762o0OOoOO.create(InterfaceC0872OooOOO0.class, weakReferenceMDispatcher.get(), false))._set_mIIntentReceiver(iIntentReceiverCreateProxy);
                }
                objArr[receiverIndex2] = iIntentReceiverCreateProxy;
            }
            if (objArr[getPermissionIndex()] != null) {
                objArr[getPermissionIndex()] = null;
            }
            if (BuildCompat.isU()) {
                int length = objArr.length - 1;
                int iIntValue = ((Integer) objArr[length]).intValue();
                if ((iIntValue & 4) == 0 && (iIntValue & 2) == 0) {
                    iIntValue |= 4;
                }
                objArr[length] = Integer.valueOf(iIntValue);
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("sendIntentSender")
    public static class SendIntentSender extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return 0;
        }
    }

    @ProxyMethod("setActivityLocusContext")
    public static class SetActivityLocusContext extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr != null) {
                try {
                    if (objArr.length >= 2) {
                        String str = (String) objArr[1];
                        String appPackageName = BActivityThread.getAppPackageName();
                        if (str != null && !str.equals(appPackageName)) {
                            return null;
                        }
                    }
                } catch (SecurityException | Exception unused) {
                    return null;
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setTaskDescription")
    public static class SetTaskDescription extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            objArr[1] = TaskDescriptionCompat.fix((ActivityManager.TaskDescription) objArr[1]);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("startService")
    public static class StartService extends MethodHook {
        public int getRequireForeground() {
            return BuildCompat.isOreo() ? 3 : -1;
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Intent intent = (Intent) objArr[1];
            String str = (String) objArr[2];
            if (BlackBoxCore.getBPackageManager().resolveService(intent, 0, str, BActivityThread.getUserId()) == null) {
                return method.invoke(obj, objArr);
            }
            int requireForeground = getRequireForeground();
            return BlackBoxCore.getBActivityManager().startService(intent, str, requireForeground != -1 ? ((Boolean) objArr[requireForeground]).booleanValue() : false, BActivityThread.getUserId());
        }
    }

    @ProxyMethod("stopService")
    public static class StopService extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Intent intent = (Intent) objArr[1];
                return (intent == null || intent.getComponent() == null || intent.getComponent().getPackageName().equals(BActivityThread.getAppPackageName())) ? Integer.valueOf(BlackBoxCore.getBActivityManager().stopService(intent, (String) objArr[2], BActivityThread.getUserId())) : Boolean.FALSE;
            } catch (SecurityException unused) {
                return Boolean.FALSE;
            } catch (Exception unused2) {
                return Boolean.FALSE;
            }
        }
    }

    @ProxyMethod("stopServiceToken")
    public static class StopServiceToken extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                ComponentName componentName = (ComponentName) objArr[0];
                IBinder iBinder = (IBinder) objArr[1];
                if (componentName != null && !componentName.getPackageName().equals(BActivityThread.getAppPackageName())) {
                    return Boolean.TRUE;
                }
                BlackBoxCore.getBActivityManager().stopServiceToken(componentName, iBinder, BActivityThread.getUserId());
                return Boolean.TRUE;
            } catch (SecurityException unused) {
                return Boolean.TRUE;
            } catch (Exception unused2) {
                return Boolean.TRUE;
            }
        }
    }

    @ProxyMethod("unbindService")
    public static class UnbindService extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            IServiceConnection iServiceConnection = (IServiceConnection) objArr[0];
            if (iServiceConnection == null) {
                return method.invoke(obj, objArr);
            }
            BlackBoxCore.getBActivityManager().unbindService(iServiceConnection.asBinder(), BActivityThread.getUserId());
            ServiceConnectionDelegate delegate = ServiceConnectionDelegate.getDelegate(iServiceConnection.asBinder());
            if (delegate != null) {
                objArr[0] = delegate;
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("bindServiceInstance")
    public static class bindServiceInstance extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return IActivityManagerProxy.BindServiceCommon(obj, method, objArr, 7);
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public boolean isEnable() {
            return BlackBoxCore.get().isBlackProcess() || BlackBoxCore.get().isServerProcess();
        }
    }

    @ProxyMethod("checkPermission")
    public static class checkPermission extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            MethodParameterUtils.replaceLastUid(objArr);
            String str = (String) objArr[0];
            if (str.equals("android.permission.ACCOUNT_MANAGER") || str.equals("android.permission.SEND_SMS") || IActivityManagerProxy.isAudioPermission(str) || IActivityManagerProxy.isStorageOrMediaPermission(str) || IActivityManagerProxy.isNetworkPermission(str)) {
                return 0;
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("checkUriPermission")
    public static class checkUriPermission extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return 0;
        }
    }

    @ProxyMethod("finishReceiver")
    public static class finishReceiver extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getCurrentUser")
    public static class getCurrentUser extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return ((EN) C2762o0OOoOO.create(EN.class, null, false))._new(BActivityThread.getUserId(), "BlackBox", ((EN) C2762o0OOoOO.create(EN.class, null, false)).FLAG_PRIMARY().intValue());
        }
    }

    @ProxyMethod("getHistoricalProcessExitReasons")
    public static class getHistoricalProcessExitReasons extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return ParceledListSliceCompat.create(new ArrayList());
        }
    }

    @ProxyMethod("getPackageForIntentSender")
    public static class getPackageForIntentSender extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return BlackBoxCore.getBActivityManager().getPackageForIntentSender(((IInterface) objArr[0]).asBinder());
        }
    }

    @ProxyMethod("getUidForIntentSender")
    public static class getUidForIntentSender extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return Integer.valueOf(BlackBoxCore.getBActivityManager().getUidForIntentSender(((IInterface) objArr[0]).asBinder()));
        }
    }

    @ProxyMethod("registerUidObserver")
    public static class registerUidObserver extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return 0;
        }
    }

    @ProxyMethod("setRequestedOrientation")
    public static class setRequestedOrientation extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                return method.invoke(obj, objArr);
            } catch (Throwable th) {
                th.printStackTrace();
                return 0;
            }
        }
    }

    @ProxyMethod("setServiceForeground")
    public static class setServiceForeground extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            for (int length = objArr.length - 1; length >= 0; length--) {
                if (objArr[length] instanceof Integer) {
                    objArr[length] = 0;
                    break;
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("unregisterReceiver")
    public static class unregisterReceiver extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("unregisterUidObserver")
    public static class unregisterUidObserver extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return 0;
        }
    }

    @ProxyMethod("updateConfiguration")
    public static class updateConfiguration extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return 0;
        }
    }

    public static Object BindServiceCommon(Object obj, Method method, Object[] objArr, int i) {
        int flagsIndex;
        try {
            Intent intent = (Intent) objArr[2];
            String str = (String) objArr[3];
            IServiceConnection iServiceConnection = (IServiceConnection) objArr[4];
            if (intent == null) {
                return method.invoke(obj, objArr);
            }
            String action = intent.getAction();
            ComponentName component = intent.getComponent();
            IBinder iBinderAsBinder = null;
            String className = component != null ? component.getClassName() : null;
            boolean z = true;
            if ((action != null && ("com.google.android.play.core.integrityservice.BIND_INTEGRITY_SERVICE".equals(action) || "com.google.android.play.core.expressintegrityservice.BIND_EXPRESS_INTEGRITY_SERVICE".equals(action))) || (className != null && (className.contains("IntegrityService") || className.contains("IntegrityBroker")))) {
                deliverFakeConnected(iServiceConnection, new ComponentName(GmsCore.VENDING_PKG, "com.google.android.finsky.integrityservice.IntegrityService"), new Binder() { // from class: com.app.framework.fake.service.IActivityManagerProxy.1
                    @Override // android.os.Binder
                    public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws DeadObjectException {
                        throw new DeadObjectException("Integrity service unavailable in container");
                    }
                });
                return 1;
            }
            if (ADVERTISING_ID_ACTION.equals(action)) {
                final String str2 = FakeAdvertisingId.get();
                deliverFakeConnected(iServiceConnection, new ComponentName(GmsCore.GMS_PKG, "com.google.android.gms.ads.identifier.service.AdvertisingIdService"), new Binder() { // from class: com.app.framework.fake.service.IActivityManagerProxy.2
                    @Override // android.os.Binder
                    public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
                        if (parcel2 == null) {
                            return super.onTransact(i2, parcel, parcel2, i3);
                        }
                        try {
                            parcel.enforceInterface(IActivityManagerProxy.ADVERTISING_ID_DESCRIPTOR);
                        } catch (Throwable unused) {
                        }
                        if (i2 == 1) {
                            parcel2.writeNoException();
                            parcel2.writeString(str2);
                            return true;
                        }
                        if (i2 == 2 || i2 == 6) {
                            parcel2.writeNoException();
                            parcel2.writeInt(0);
                            return true;
                        }
                        if (i2 != 1598968902) {
                            return super.onTransact(i2, parcel, parcel2, i3);
                        }
                        parcel2.writeString(IActivityManagerProxy.ADVERTISING_ID_DESCRIPTOR);
                        return true;
                    }
                });
                return 1;
            }
            String lowerCase = action != null ? action.toLowerCase() : "";
            ComponentName component2 = intent.getComponent();
            String lowerCase2 = component2 != null ? component2.getClassName().toLowerCase() : "";
            if (!lowerCase.contains("games") && !lowerCase2.contains("games")) {
                String str3 = intent.getPackage();
                ComponentName component3 = intent.getComponent();
                boolean z2 = (str3 != null && (str3.equals(GmsCore.GMS_PKG) || str3.equals(GmsCore.GSF_PKG) || str3.equals(GmsCore.VENDING_PKG) || str3.equals("com.google.android.play.games"))) || (component3 != null && component3.getPackageName().equals(GmsCore.GMS_PKG));
                if (z2) {
                    intent.getAction();
                    Objects.toString(component3);
                }
                int intExtra = intent.getIntExtra("_B_|_UserId", -1);
                if (intExtra == -1) {
                    intExtra = BActivityThread.getUserId();
                }
                ResolveInfo resolveInfoResolveService = BlackBoxCore.getBPackageManager().resolveService(intent, 0, str, intExtra);
                if (!z2 || !AppSystemEnv.isGmsPackage(str3)) {
                    z = false;
                }
                if (resolveInfoResolveService != null || AppSystemEnv.isOpenPackage(intent.getComponent()) || z) {
                    BActivityManager bActivityManager = BlackBoxCore.getBActivityManager();
                    if (iServiceConnection != null) {
                        iBinderAsBinder = iServiceConnection.asBinder();
                    }
                    Intent intentBindService = bActivityManager.bindService(intent, iBinderAsBinder, str, intExtra);
                    if (z2) {
                        intent.getAction();
                        Objects.toString(component3);
                        if (intentBindService != null) {
                            intentBindService.toString();
                        }
                        if (resolveInfoResolveService != null) {
                            String str4 = resolveInfoResolveService.serviceInfo.name;
                        }
                    }
                    if (iServiceConnection != null) {
                        if (intent.getComponent() == null && resolveInfoResolveService != null) {
                            ServiceInfo serviceInfo = resolveInfoResolveService.serviceInfo;
                            intent.setComponent(new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        }
                        IServiceConnection iServiceConnectionCreateProxy = ServiceConnectionDelegate.createProxy(iServiceConnection, intent);
                        objArr[4] = iServiceConnectionCreateProxy;
                        WeakReference<?> weakReferenceMDispatcher = ((InterfaceC3895oOoOoooO) C2762o0OOoOO.create(InterfaceC3895oOoOoooO.class, iServiceConnection, false)).mDispatcher();
                        if (weakReferenceMDispatcher != null) {
                            ((InterfaceC3703oOOoO0o) C2762o0OOoOO.create(InterfaceC3703oOOoO0o.class, weakReferenceMDispatcher.get(), false))._set_mConnection(iServiceConnectionCreateProxy);
                        }
                    }
                    if (intentBindService != null && intentBindService.getComponent() != null && intentBindService.getComponent().getPackageName().equals(BlackBoxCore.getHostPkg()) && (flagsIndex = getFlagsIndex(objArr)) >= 0) {
                        objArr[flagsIndex] = Integer.valueOf(MethodParameterUtils.toInt(objArr[flagsIndex]) & Integer.MAX_VALUE);
                    }
                    objArr[i] = BlackBoxCore.getHostPkg();
                    if (intentBindService != null) {
                        objArr[2] = intentBindService;
                        Object objInvoke = method.invoke(obj, objArr);
                        if (z2) {
                            intent.getAction();
                            Objects.toString(objInvoke);
                        }
                        return objInvoke;
                    }
                    if (z2) {
                        intent.getAction();
                    }
                }
                if (str3 != null && AppSystemEnv.isGmsPackage(str3)) {
                    objArr[i] = BlackBoxCore.getHostPkg();
                }
                return method.invoke(obj, objArr);
            }
            return 0;
        } catch (Exception unused) {
            return method.invoke(obj, objArr);
        }
    }

    private static void deliverFakeConnected(IServiceConnection iServiceConnection, ComponentName componentName, IBinder iBinder) {
        try {
            if (iServiceConnection == null) {
                return;
            }
            try {
                iServiceConnection.getClass().getMethod("connected", ComponentName.class, IBinder.class, Boolean.TYPE).invoke(iServiceConnection, componentName, iBinder, Boolean.FALSE);
            } catch (NoSuchMethodException unused) {
                iServiceConnection.getClass().getMethod("connected", ComponentName.class, IBinder.class).invoke(iServiceConnection, componentName, iBinder);
            }
        } catch (Exception e) {
            Objects.toString(componentName);
            e.toString();
        }
    }

    private static int getFlagsIndex(Object[] objArr) {
        for (int i = 5; i < objArr.length; i++) {
            Object obj = objArr[i];
            if ((obj instanceof Integer) || (obj instanceof Long)) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isAudioPermission(String str) {
        if (str == null) {
            return false;
        }
        return str.equals("android.permission.RECORD_AUDIO") || str.equals("android.permission.CAPTURE_AUDIO_OUTPUT") || str.equals("android.permission.MODIFY_AUDIO_SETTINGS") || str.equals("android.permission.FOREGROUND_SERVICE_MICROPHONE") || str.equals("android.permission.FOREGROUND_SERVICE_MEDIA_PROJECTION") || str.equals("android.permission.FOREGROUND_SERVICE_CAMERA") || str.equals("android.permission.FOREGROUND_SERVICE_LOCATION") || str.equals("android.permission.FOREGROUND_SERVICE_HEALTH") || str.equals("android.permission.FOREGROUND_SERVICE_DATA_SYNC") || str.equals("android.permission.FOREGROUND_SERVICE_SPECIAL_USE") || str.equals("android.permission.FOREGROUND_SERVICE_SYSTEM_EXEMPTED") || str.equals("android.permission.FOREGROUND_SERVICE_PHONE_CALL") || str.equals("android.permission.FOREGROUND_SERVICE_CONNECTED_DEVICE");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isNetworkPermission(String str) {
        if (str == null) {
            return false;
        }
        return str.equals("android.permission.INTERNET") || str.equals(C3468oOO000oO.OooO0O0) || str.equals("android.permission.ACCESS_WIFI_STATE") || str.equals("android.permission.CHANGE_NETWORK_STATE") || str.equals("android.permission.CHANGE_WIFI_STATE");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isStorageOrMediaPermission(String str) {
        if (str == null) {
            return false;
        }
        return str.equals("android.permission.READ_EXTERNAL_STORAGE") || str.equals("android.permission.WRITE_EXTERNAL_STORAGE") || str.equals("android.permission.READ_MEDIA_AUDIO") || str.equals("android.permission.READ_MEDIA_VIDEO") || str.equals("android.permission.READ_MEDIA_IMAGES") || str.equals("android.permission.READ_MEDIA_VISUAL") || str.equals("android.permission.READ_MEDIA_AURAL") || str.equals("android.permission.ACCESS_MEDIA_LOCATION") || str.equals("android.permission.READ_MEDIA_AUDIO_USER_SELECTED") || str.equals("android.permission.READ_MEDIA_VIDEO_USER_SELECTED") || str.equals("android.permission.READ_MEDIA_IMAGES_USER_SELECTED") || str.equals("android.permission.READ_MEDIA_VISUAL_USER_SELECTED") || str.equals("android.permission.READ_MEDIA_AURAL_USER_SELECTED");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isThreatEventFilter(Object[] objArr, int i) {
        if (i >= 0 && i < objArr.length) {
            Object obj = objArr[i];
            if (obj instanceof IntentFilter) {
                IntentFilter intentFilter = (IntentFilter) obj;
                for (int i2 = 0; i2 < intentFilter.countActions(); i2++) {
                    if (THREAT_EVENT_ACTIONS.contains(intentFilter.getAction(i2))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public Object getWho() {
        Object objGDefault = null;
        if (BuildCompat.isOreo()) {
            objGDefault = ((InterfaceC5537yR) C2762o0OOoOO.create(InterfaceC5537yR.class, null, false)).IActivityManagerSingleton();
        } else if (BuildCompat.isL()) {
            objGDefault = AbstractC3690oOOo0o.OooO00o().gDefault();
        }
        return ((UD) C2762o0OOoOO.create(UD.class, objGDefault, false)).get();
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        Object objGDefault = null;
        if (BuildCompat.isOreo()) {
            objGDefault = ((InterfaceC5537yR) C2762o0OOoOO.create(InterfaceC5537yR.class, null, false)).IActivityManagerSingleton();
        } else if (BuildCompat.isL()) {
            objGDefault = AbstractC3690oOOo0o.OooO00o().gDefault();
        }
        ((UD) C2762o0OOoOO.create(UD.class, objGDefault, false))._set_mInstance(obj2);
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        try {
            return super.invoke(obj, method, objArr);
        } catch (SecurityException unused) {
            String name = method.getName();
            if (name.startsWith("set") || name.startsWith("update") || name.startsWith("get") || name.startsWith("query")) {
                return null;
            }
            if (name.startsWith("start") || name.startsWith("bind")) {
                return Boolean.FALSE;
            }
            if (name.startsWith("stop") || name.startsWith("unbind")) {
                return Boolean.TRUE;
            }
            return null;
        } catch (Exception unused2) {
            method.getName();
            return super.invoke(obj, method, objArr);
        }
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return getProxyInvocation() != getWho();
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void onBindMethod() {
        super.onBindMethod();
        addMethodHook(new PkgMethodProxy("getAppStartMode"));
        addMethodHook(new PkgMethodProxy("setAppLockedVerifying"));
        addMethodHook(new PkgMethodProxy("reportJunkFromApp"));
    }
}
