package com.app.framework.fake.service;

import android.os.IInterface;
import com.app.framework.app.BActivityThread;
import com.app.framework.core.GmsCore;
import com.app.framework.fake.frameworks.BLocationManager;
import com.app.framework.fake.hook.BinderInvocationStub;
import com.app.framework.fake.hook.MethodHook;
import com.app.framework.fake.hook.ProxyMethod;
import com.app.framework.utils.MethodParameterUtils;
import com.ninja.engine.AbstractC4265oo0Oo00O;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.InterfaceC3439oO0ooO00;
import com.ninja.engine.InterfaceC4842oooo0O00;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class ILocationManagerProxy extends BinderInvocationStub {
    public static final String TAG = "ILocationManagerProxy";

    @ProxyMethod("getAllProviders")
    public static class GetAllProviders extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return Arrays.asList("gps", "network");
        }
    }

    @ProxyMethod("getBestProvider")
    public static class GetBestProvider extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return BLocationManager.isFakeLocationEnable() ? "gps" : method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getLastKnownLocation")
    public static class GetLastKnownLocation extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Exception {
            if (BLocationManager.isFakeLocationEnable()) {
                return BLocationManager.get().getLocation(BActivityThread.getUserId(), BActivityThread.getAppPackageName()).convert2SystemLocation();
            }
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e) {
                if (e.getCause() instanceof SecurityException) {
                    return null;
                }
                throw e;
            }
        }
    }

    @ProxyMethod("getLastLocation")
    public static class GetLastLocation extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Exception {
            if (BLocationManager.isFakeLocationEnable()) {
                return BLocationManager.get().getLocation(BActivityThread.getUserId(), BActivityThread.getAppPackageName()).convert2SystemLocation();
            }
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e) {
                if (e.getCause() instanceof SecurityException) {
                    return null;
                }
                throw e;
            }
        }
    }

    @ProxyMethod("getProviderProperties")
    public static class GetProviderProperties extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws IllegalAccessException, InvocationTargetException {
            Object objInvoke = method.invoke(obj, objArr);
            if (BLocationManager.isFakeLocationEnable()) {
                InterfaceC3439oO0ooO00 interfaceC3439oO0ooO00 = (InterfaceC3439oO0ooO00) C2762o0OOoOO.create(InterfaceC3439oO0ooO00.class, objInvoke, false);
                Boolean bool = Boolean.FALSE;
                interfaceC3439oO0ooO00._set_mHasNetworkRequirement(bool);
                if (BLocationManager.get().getCell(BActivityThread.getUserId(), BActivityThread.getAppPackageName()) == null) {
                    ((InterfaceC3439oO0ooO00) C2762o0OOoOO.create(InterfaceC3439oO0ooO00.class, objInvoke, false))._set_mHasCellRequirement(bool);
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("registerGnssStatusCallback")
    public static class RegisterGnssStatusCallback extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return Boolean.TRUE;
        }
    }

    @ProxyMethod("removeGpsStatusListener")
    public static class RemoveGpsStatusListener extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return 0;
        }
    }

    @ProxyMethod("removeUpdates")
    public static class RemoveUpdates extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Object obj2 = objArr[0];
            if (!(obj2 instanceof IInterface)) {
                return method.invoke(obj, objArr);
            }
            BLocationManager.get().removeUpdates(((IInterface) obj2).asBinder());
            return 0;
        }
    }

    @ProxyMethod("requestLocationUpdates")
    public static class RequestLocationUpdates extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Exception {
            if (BLocationManager.isFakeLocationEnable()) {
                Object obj2 = objArr[1];
                if (obj2 instanceof IInterface) {
                    BLocationManager.get().requestLocationUpdates(((IInterface) obj2).asBinder());
                    return 0;
                }
            }
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e) {
                if (e.getCause() instanceof SecurityException) {
                    return 0;
                }
                throw e;
            }
        }
    }

    @ProxyMethod("isProviderEnabledForUser")
    public static class isProviderEnabledForUser extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return Boolean.valueOf(Objects.equals((String) objArr[0], "gps"));
        }
    }

    @ProxyMethod("setExtraLocationControllerPackageEnabled")
    public static class setExtraLocationControllerPackageEnabled extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return 0;
        }
    }

    public ILocationManagerProxy() {
        super(AbstractC4265oo0Oo00O.OooO00o().getService("location"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public Object getWho() {
        return ((InterfaceC4842oooo0O00) C2762o0OOoOO.create(InterfaceC4842oooo0O00.class, null, false)).asInterface(AbstractC4265oo0Oo00O.OooO00o().getService("location"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService("location");
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        MethodParameterUtils.replaceFirstAppPkg(objArr);
        String appPackageName = BActivityThread.getAppPackageName();
        if (appPackageName != null && appPackageName.equals(GmsCore.GMS_PKG) && (method.getName().equals("getLastLocation") || method.getName().equals("getLastKnownLocation") || method.getName().equals("requestLocationUpdates"))) {
            return null;
        }
        return super.invoke(obj, method, objArr);
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
