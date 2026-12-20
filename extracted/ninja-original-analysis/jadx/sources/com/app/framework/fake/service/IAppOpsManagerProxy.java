package com.app.framework.fake.service;

import android.app.AppOpsManager;
import com.app.framework.BlackBoxCore;
import com.app.framework.fake.hook.BinderInvocationStub;
import com.app.framework.fake.hook.MethodHook;
import com.app.framework.fake.hook.ProxyMethod;
import com.app.framework.utils.MethodParameterUtils;
import com.ninja.engine.AbstractC4265oo0Oo00O;
import com.ninja.engine.C0538Ea;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.GM;
import com.ninja.engine.O000O;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class IAppOpsManagerProxy extends BinderInvocationStub {

    @ProxyMethod(C0538Ea.OooO0Oo)
    public static class CheckOpNoThrow extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                String str = (String) objArr[0];
                if (str != null && IAppOpsManagerProxy.isMediaStorageOrAudioOp(str)) {
                    return 0;
                }
            } catch (Throwable unused) {
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("checkOperation")
    public static class CheckOperation extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            MethodParameterUtils.replaceLastUid(objArr);
            try {
                String opPublicName = IAppOpsManagerProxy.getOpPublicName(((Integer) objArr[0]).intValue());
                if (opPublicName != null && IAppOpsManagerProxy.isMediaStorageOrAudioOp(opPublicName)) {
                    return 0;
                }
            } catch (Throwable unused) {
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("checkPackage")
    public static class CheckPackage extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return 0;
        }
    }

    @ProxyMethod("finishOp")
    public static class FinishOp extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                String opPublicName = IAppOpsManagerProxy.getOpPublicName(((Integer) objArr[0]).intValue());
                if (opPublicName == null) {
                    return null;
                }
                IAppOpsManagerProxy.isMediaStorageOrAudioOp(opPublicName);
                return null;
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    @ProxyMethod("noteOp")
    public static class NoteOp extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                String opPublicName = IAppOpsManagerProxy.getOpPublicName(((Integer) objArr[0]).intValue());
                if (opPublicName != null && (opPublicName.contains("RECORD_AUDIO") || opPublicName.contains("AUDIO") || opPublicName.contains("MICROPHONE"))) {
                    return 0;
                }
            } catch (Throwable unused) {
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("noteOpNoThrow")
    public static class NoteOpNoThrow extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                String opPublicName = IAppOpsManagerProxy.getOpPublicName(((Integer) objArr[0]).intValue());
                if (opPublicName != null && (opPublicName.contains("RECORD_AUDIO") || opPublicName.contains("AUDIO") || opPublicName.contains("MICROPHONE"))) {
                    return 0;
                }
            } catch (Throwable unused) {
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("noteOperation")
    public static class NoteOperation extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                String opPublicName = IAppOpsManagerProxy.getOpPublicName(((Integer) objArr[0]).intValue());
                if (opPublicName != null && IAppOpsManagerProxy.isMediaStorageOrAudioOp(opPublicName)) {
                    return 0;
                }
            } catch (Throwable unused) {
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("noteProxyOperation")
    public static class NoteProxyOperation extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return 0;
        }
    }

    @ProxyMethod("startOp")
    public static class StartOp extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                String opPublicName = IAppOpsManagerProxy.getOpPublicName(((Integer) objArr[0]).intValue());
                if (opPublicName != null && IAppOpsManagerProxy.isMediaStorageOrAudioOp(opPublicName)) {
                    return 0;
                }
            } catch (Throwable unused) {
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("startOpNoThrow")
    public static class StartOpNoThrow extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                String str = (String) objArr[0];
                if (str != null && IAppOpsManagerProxy.isMediaStorageOrAudioOp(str)) {
                    return 0;
                }
            } catch (Throwable unused) {
            }
            return method.invoke(obj, objArr);
        }
    }

    public IAppOpsManagerProxy() {
        super(AbstractC4265oo0Oo00O.OooO00o().getService("appops"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getOpPublicName(int i) {
        try {
            Object objInvoke = AppOpsManager.class.getMethod("opToPublicName", Integer.TYPE).invoke(null, Integer.valueOf(i));
            if (objInvoke != null) {
                return objInvoke.toString();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isMediaStorageOrAudioOp(String str) {
        if (str == null) {
            return false;
        }
        String upperCase = str.toUpperCase();
        return upperCase.contains("READ_MEDIA") || upperCase.contains("READ_EXTERNAL_STORAGE") || upperCase.contains("RECORD_AUDIO") || upperCase.contains("CAPTURE_AUDIO_OUTPUT") || upperCase.contains("MODIFY_AUDIO_SETTINGS") || upperCase.contains("AUDIO") || upperCase.contains("MICROPHONE") || upperCase.contains("FOREGROUND_SERVICE") || upperCase.contains("SYSTEM_ALERT_WINDOW") || upperCase.contains("WRITE_SETTINGS") || upperCase.contains("ACCESS_FINE_LOCATION") || upperCase.contains("ACCESS_COARSE_LOCATION") || upperCase.contains("CAMERA") || upperCase.contains("BODY_SENSORS") || upperCase.contains("BLUETOOTH_SCAN") || upperCase.contains("BLUETOOTH_CONNECT") || upperCase.contains("BLUETOOTH_ADVERTISE") || upperCase.contains("NEARBY_WIFI_DEVICES") || upperCase.contains("POST_NOTIFICATIONS");
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public Object getWho() {
        return ((O000O) C2762o0OOoOO.create(O000O.class, null, false)).asInterface(AbstractC4265oo0Oo00O.OooO00o().getService("appops"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        if (((GM) C2762o0OOoOO.create(GM.class, null, false))._check_mService() != null) {
            try {
                ((GM) C2762o0OOoOO.create(GM.class, (AppOpsManager) BlackBoxCore.getContext().getSystemService("appops"), false))._set_mService(getProxyInvocation());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        replaceSystemService("appops");
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        try {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            MethodParameterUtils.replaceLastUid(objArr);
            return super.invoke(obj, method, objArr);
        } catch (SecurityException unused) {
            return 0;
        } catch (Exception unused2) {
            method.getName();
            return super.invoke(obj, method, objArr);
        }
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
