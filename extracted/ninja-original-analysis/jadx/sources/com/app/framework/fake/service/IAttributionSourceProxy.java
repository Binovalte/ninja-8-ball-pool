package com.app.framework.fake.service;

import android.os.Process;
import com.app.framework.BlackBoxCore;
import com.app.framework.fake.hook.ClassInvocationStub;
import com.app.framework.fake.hook.MethodHook;
import com.app.framework.fake.hook.ProxyMethod;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class IAttributionSourceProxy extends ClassInvocationStub {
    public static final String TAG = "IAttributionSourceProxy";

    @ProxyMethod("AttributionSource")
    public static class AttributionSourceConstructor extends MethodHook {
        private Object createSafeAttributionSource(int i, String str) {
            Constructor<?> declaredConstructor;
            try {
                Class<?> cls = Class.forName("android.content.AttributionSource");
                try {
                    try {
                        declaredConstructor = cls.getDeclaredConstructor(Integer.TYPE, String.class, String.class);
                    } catch (NoSuchMethodException unused) {
                        declaredConstructor = cls.getDeclaredConstructor(null);
                    }
                } catch (NoSuchMethodException unused2) {
                    declaredConstructor = cls.getDeclaredConstructor(Integer.TYPE, String.class);
                }
                if (declaredConstructor == null) {
                    return null;
                }
                declaredConstructor.setAccessible(true);
                if (declaredConstructor.getParameterCount() == 3) {
                    return declaredConstructor.newInstance(Integer.valueOf(i), str, null);
                }
                return declaredConstructor.getParameterCount() == 2 ? declaredConstructor.newInstance(Integer.valueOf(i), str) : declaredConstructor.newInstance(null);
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objCreateSafeAttributionSource = createSafeAttributionSource(Process.myUid(), BlackBoxCore.getHostPkg());
                return objCreateSafeAttributionSource != null ? objCreateSafeAttributionSource : method.invoke(obj, objArr);
            } catch (Exception e) {
                e.getMessage();
                return createSafeAttributionSource(Process.myUid(), BlackBoxCore.getHostPkg());
            }
        }
    }

    @ProxyMethod("enforceCallingUid")
    public static class EnforceCallingUid extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return null;
        }
    }

    @ProxyMethod("enforceCallingUidAndPid")
    public static class EnforceCallingUidAndPid extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return null;
        }
    }

    @ProxyMethod("fromParcel")
    public static class FromParcel extends MethodHook {
        private Object createSafeAttributionSource(int i, String str) {
            try {
                Constructor<?> declaredConstructor = Class.forName("android.content.AttributionSource").getDeclaredConstructor(Integer.TYPE, String.class, String.class);
                declaredConstructor.setAccessible(true);
                return declaredConstructor.newInstance(Integer.valueOf(i), str, null);
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        private void fixAttributionSourceUid(Object obj) {
            try {
                Method declaredMethod = obj.getClass().getDeclaredMethod("setUid", Integer.TYPE);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(obj, Integer.valueOf(Process.myUid()));
                Process.myUid();
            } catch (Exception e) {
                e.getMessage();
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke == null) {
                    return createSafeAttributionSource(Process.myUid(), BlackBoxCore.getHostPkg());
                }
                fixAttributionSourceUid(objInvoke);
                return objInvoke;
            } catch (Exception e) {
                e.getMessage();
                return createSafeAttributionSource(Process.myUid(), BlackBoxCore.getHostPkg());
            }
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
