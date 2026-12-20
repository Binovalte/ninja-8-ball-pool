package com.app.framework.fake.service;

import android.os.IBinder;
import android.os.IInterface;
import com.app.framework.fake.hook.BinderInvocationStub;
import com.app.framework.fake.hook.MethodHook;
import com.app.framework.fake.hook.ProxyMethod;
import com.app.framework.utils.Reflector;
import com.ninja.engine.AbstractC4265oo0Oo00O;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class ISensorPrivacyManagerProxy extends BinderInvocationStub {
    public static final String TAG = "SensorPrivacyProxy";

    @ProxyMethod("isSensorPrivacyEnabled")
    public static class IsSensorPrivacyEnabled extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return Boolean.FALSE;
        }
    }

    @ProxyMethod("isSensorPrivacyEnabledForProfile")
    public static class IsSensorPrivacyEnabledForProfile extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return Boolean.FALSE;
        }
    }

    @ProxyMethod("isSensorPrivacyEnabledForUser")
    public static class IsSensorPrivacyEnabledForUser extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return Boolean.FALSE;
        }
    }

    @ProxyMethod("setSensorPrivacy")
    public static class SetSensorPrivacy extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setSensorPrivacyForProfile")
    public static class SetSensorPrivacyForProfile extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return method.invoke(obj, objArr);
        }
    }

    public ISensorPrivacyManagerProxy() {
        super(AbstractC4265oo0Oo00O.OooO00o().getService("sensor_privacy"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public Object getWho() {
        Object objInvoke;
        try {
            try {
                objInvoke = Reflector.on("android.hardware.ISensorPrivacyManager$Stub").call("asInterface", AbstractC4265oo0Oo00O.OooO00o().getService("sensor_privacy"));
            } catch (Exception e) {
                e.getMessage();
                try {
                    objInvoke = Reflector.on("android.hardware.ISensorPrivacyManager").call("asInterface", AbstractC4265oo0Oo00O.OooO00o().getService("sensor_privacy"));
                } catch (Exception e2) {
                    e2.getMessage();
                    objInvoke = Class.forName("android.hardware.ISensorPrivacyManager$Stub").getMethod("asInterface", IBinder.class).invoke(null, AbstractC4265oo0Oo00O.OooO00o().getService("sensor_privacy"));
                }
            }
            if (objInvoke != null) {
                return (IInterface) objInvoke;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService("sensor_privacy");
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
