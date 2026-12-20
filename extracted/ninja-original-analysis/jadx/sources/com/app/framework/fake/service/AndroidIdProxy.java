package com.app.framework.fake.service;

import com.app.framework.fake.hook.ClassInvocationStub;
import com.app.framework.fake.hook.MethodHook;
import com.app.framework.fake.hook.ProxyMethod;
import com.ninja.engine.C1956k9;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class AndroidIdProxy extends ClassInvocationStub {
    public static final String TAG = "AndroidIdProxy";

    @ProxyMethod("get")
    public static class Get extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objArr != null && objArr.length > 0) {
                    Object obj2 = objArr[0];
                    if (obj2 instanceof String) {
                        String str = (String) obj2;
                        if ((str.contains("android_id") || str.contains("ANDROID_ID") || str.contains("secure_id") || str.contains("device_id")) && (objInvoke == null || C1956k9.o0000Ooo.equals(objInvoke.toString()) || "".equals(objInvoke.toString()))) {
                            return AndroidIdProxy.generateMockAndroidId();
                        }
                    }
                }
                return objInvoke;
            } catch (Exception unused) {
                return method.invoke(obj, objArr);
            }
        }
    }

    @ProxyMethod("getAndroidId")
    public static class GetAndroidId extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null && !C1956k9.o0000Ooo.equals(objInvoke.toString()) && !"".equals(objInvoke.toString())) {
                    return objInvoke;
                }
                return AndroidIdProxy.generateMockAndroidId();
            } catch (Exception unused) {
                return AndroidIdProxy.generateMockAndroidId();
            }
        }
    }

    @ProxyMethod("getLong")
    public static class GetLong extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objArr != null && objArr.length > 0) {
                    Object obj2 = objArr[0];
                    if (obj2 instanceof String) {
                        String str = (String) obj2;
                        if ((str.contains("android_id") || str.contains("ANDROID_ID") || str.contains("secure_id") || str.contains("device_id")) && (objInvoke == null || ((Number) objInvoke).longValue() == 0)) {
                            return AndroidIdProxy.generateMockAndroidIdLong();
                        }
                    }
                }
                return objInvoke;
            } catch (Exception unused) {
                return method.invoke(obj, objArr);
            }
        }
    }

    @ProxyMethod("getString")
    public static class GetString extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objArr != null && objArr.length > 0) {
                    Object obj2 = objArr[0];
                    if (obj2 instanceof String) {
                        String str = (String) obj2;
                        if ((str.contains("android_id") || str.contains("ANDROID_ID") || str.contains("secure_id") || str.contains("device_id")) && (objInvoke == null || C1956k9.o0000Ooo.equals(objInvoke.toString()) || "".equals(objInvoke.toString()))) {
                            return AndroidIdProxy.generateMockAndroidId();
                        }
                    }
                }
                return objInvoke;
            } catch (Exception unused) {
                return method.invoke(obj, objArr);
            }
        }
    }

    @ProxyMethod("read")
    public static class Read extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objArr != null && objArr.length > 0) {
                    Object obj2 = objArr[0];
                    if (obj2 instanceof String) {
                        String str = (String) obj2;
                        if ((str.contains("android_id") || str.contains("ANDROID_ID") || str.contains("secure_id") || str.contains("device_id")) && (objInvoke == null || C1956k9.o0000Ooo.equals(objInvoke.toString()) || "".equals(objInvoke.toString()))) {
                            return AndroidIdProxy.generateMockAndroidId();
                        }
                    }
                }
                return objInvoke;
            } catch (Exception unused) {
                return method.invoke(obj, objArr);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String generateMockAndroidId() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 16; i++) {
            sb.append(Integer.toHexString((int) (Math.random() * 16.0d)));
        }
        return sb.toString().toUpperCase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Long generateMockAndroidIdLong() {
        return Long.valueOf((long) (Math.random() * 9.223372036854776E18d));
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
