package com.app.framework.fake.service.context.providers;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Process;
import com.app.framework.BlackBoxCore;
import com.app.framework.app.BActivityThread;
import com.app.framework.fake.hook.ClassInvocationStub;
import com.app.framework.utils.compat.ContextCompat;
import com.ninja.engine.C3065o0oo0ooo;
import com.ninja.engine.C5090ra;
import com.ninja.engine.WS;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ContentProviderStub extends ClassInvocationStub implements BContentProvider {
    public static final String TAG = "ContentProviderStub";
    private String mAppPkg;
    private IInterface mBase;

    private void fixAttributionSourceUid(Object obj) {
        if (obj == null) {
            return;
        }
        try {
            int hostUid = BlackBoxCore.getHostUid();
            Class<?> cls = obj.getClass();
            try {
                try {
                    try {
                        Field declaredField = cls.getDeclaredField("mUid");
                        declaredField.setAccessible(true);
                        declaredField.set(obj, Integer.valueOf(hostUid));
                    } catch (Exception e) {
                        e.getMessage();
                    }
                } catch (NoSuchFieldException unused) {
                    Method declaredMethod = cls.getDeclaredMethod("setUid", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(obj, Integer.valueOf(hostUid));
                }
            } catch (NoSuchFieldException unused2) {
                Field declaredField2 = cls.getDeclaredField("uid");
                declaredField2.setAccessible(true);
                declaredField2.set(obj, Integer.valueOf(hostUid));
            }
            try {
                Field declaredField3 = cls.getDeclaredField("mPackageName");
                declaredField3.setAccessible(true);
                declaredField3.set(obj, this.mAppPkg);
            } catch (Exception unused3) {
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x0010  */
    private Object getSafeDefaultValue(String str) {
        str.getClass();
        switch (str) {
            case "delete":
            case "bulkInsert":
            case "update":
                return 0;
            default:
                return null;
        }
    }

    private boolean isConfigStyleCall(Method method, Object[] objArr) {
        if (method == null || !C5090ra.o000000O.equals(method.getName()) || objArr == null || objArr.length == 0) {
            return false;
        }
        boolean z = false;
        boolean z2 = false;
        for (Object obj : objArr) {
            if (obj instanceof String) {
                String lowerCase = ((String) obj).toLowerCase();
                if ("settings".equals(lowerCase) || lowerCase.contains("settings")) {
                    z2 = true;
                }
                if (lowerCase.contains("config")) {
                    z = true;
                }
            }
        }
        if (z) {
            return z2 || objArr.length >= 3;
        }
        return false;
    }

    private boolean isSystemProviderAuthority(String str) {
        if (str == null) {
            return false;
        }
        return str.equals("settings") || str.equals("settings_global") || str.equals("settings_system") || str.equals("settings_secure") || str.equals("media") || str.equals("telephony") || str.startsWith("android.provider.Settings");
    }

    private boolean isUidMismatchError(Throwable th) {
        String message;
        if (th == null || (message = th.getMessage()) == null) {
            return false;
        }
        return (message.contains("Calling uid") && message.contains("doesn't match source uid")) || (message.contains("uid") && message.contains("permission")) || message.contains("SecurityException") || message.contains("UID mismatch");
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public Object getWho() {
        return this.mBase;
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        String message;
        Class<?> clsClassReady;
        if ("asBinder".equals(method.getName())) {
            return method.invoke(this.mBase, objArr);
        }
        String appPackageName = BActivityThread.getAppPackageName();
        String name = method.getName();
        if (objArr != null && objArr.length > 0) {
            if (C5090ra.o000000O.equals(name)) {
                new StringBuilder("ContentProvider." + name + " args: ");
                for (Object obj2 : objArr) {
                    if (obj2 != null) {
                        if (!(obj2 instanceof String)) {
                            obj2 = "...";
                        }
                        obj2.toString();
                    }
                }
            }
            try {
                clsClassReady = C3065o0oo0ooo.classReady((Class<?>) WS.class);
            } catch (Throwable th) {
                th.toString();
                clsClassReady = null;
            }
            for (int i = 0; i < objArr.length; i++) {
                Object obj3 = objArr[i];
                if (obj3 instanceof String) {
                    String str = (String) obj3;
                    if (appPackageName != null && appPackageName.equals(str)) {
                        objArr[i] = this.mAppPkg;
                    }
                } else if (obj3 != null && clsClassReady != null && clsClassReady.isInstance(obj3)) {
                    int hostUid = BlackBoxCore.getHostUid();
                    Process.myUid();
                    try {
                        ContextCompat.fixAttributionSourceState(obj3, hostUid);
                    } catch (Exception e) {
                        e.getMessage();
                        fixAttributionSourceUid(obj3);
                    }
                } else if (obj3 != null && obj3.getClass().getName().contains("AttributionSource")) {
                    try {
                        fixAttributionSourceUid(obj3);
                    } catch (Exception e2) {
                        e2.getMessage();
                    }
                }
            }
        }
        if (!name.equals("query") && !name.equals("insert") && !name.equals("update") && !name.equals("delete") && !name.equals("bulkInsert") && !name.equals(C5090ra.o000000O)) {
            try {
                return method.invoke(this.mBase, objArr);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (!isUidMismatchError(cause)) {
                    throw th2.getCause();
                }
                cause.getMessage();
                return getSafeDefaultValue(name, method.getReturnType());
            }
        }
        try {
            Object objInvoke = method.invoke(this.mBase, objArr);
            if (isConfigStyleCall(method, objArr)) {
                if (objInvoke == null) {
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("value", new HashMap());
                    return bundle;
                }
                if (objInvoke instanceof Bundle) {
                    Bundle bundle2 = (Bundle) objInvoke;
                    if (!(bundle2.get("value") instanceof Map)) {
                        bundle2.putSerializable("value", new HashMap());
                    }
                }
            }
            return objInvoke;
        } catch (Throwable th3) {
            Throwable cause2 = th3.getCause();
            if (isUidMismatchError(cause2)) {
                cause2.getMessage();
                return getSafeDefaultValue(name, method.getReturnType());
            }
            if ((cause2 instanceof RuntimeException) && (message = cause2.getMessage()) != null && (message.contains("uid") || message.contains("permission"))) {
                return getSafeDefaultValue(name, method.getReturnType());
            }
            if (!name.equals(C5090ra.o000000O)) {
                throw th3.getCause();
            }
            th3.getMessage();
            return getSafeDefaultValue(name, method.getReturnType());
        }
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void onBindMethod() {
    }

    @Override // com.app.framework.fake.service.context.providers.BContentProvider
    public IInterface wrapper(IInterface iInterface, String str) {
        this.mBase = iInterface;
        this.mAppPkg = str;
        injectHook();
        return (IInterface) getProxyInvocation();
    }

    private Object getSafeDefaultValue(String str, Class<?> cls) {
        if (cls == null) {
            return getSafeDefaultValue(str);
        }
        if (cls == String.class) {
            return "true";
        }
        if (cls == Integer.TYPE || cls == Integer.class) {
            return 1;
        }
        if (cls == Long.TYPE || cls == Long.class) {
            return 1L;
        }
        if (cls == Float.TYPE || cls == Float.class) {
            return Float.valueOf(1.0f);
        }
        if (cls == Boolean.TYPE || cls == Boolean.class) {
            return Boolean.TRUE;
        }
        return cls == Bundle.class ? new Bundle() : getSafeDefaultValue(str);
    }
}
