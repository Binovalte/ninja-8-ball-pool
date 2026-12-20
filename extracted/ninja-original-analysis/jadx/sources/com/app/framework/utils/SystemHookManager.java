package com.app.framework.utils;

import android.app.Activity;
import android.app.ActivityThread;
import android.content.Intent;
import androidx.lifecycle.C0269OooOOo;
import com.app.framework.BlackBoxCore;
import com.app.framework.utils.SystemHookManager;
import com.ninja.engine.C1782ht;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SystemHookManager {
    private static final String TAG = "SystemHookManager";

    private static void ensureAllActivitiesHaveContext() {
        try {
            Object objMainThread = BlackBoxCore.mainThread();
            if (objMainThread != null) {
                try {
                    for (Field field : objMainThread.getClass().getDeclaredFields()) {
                        if (field.getType().getName().contains(C1782ht.OooO0O0) || field.getType().getName().contains("HashMap")) {
                            field.setAccessible(true);
                            Object obj = field.get(objMainThread);
                            if (obj != null) {
                                try {
                                    Object objInvoke = obj.getClass().getMethod(C0269OooOOo.OooO0oO, null).invoke(obj, null);
                                    if (objInvoke instanceof Collection) {
                                        for (Object obj2 : (Collection) objInvoke) {
                                            if (obj2 != null) {
                                                try {
                                                    Field declaredField = obj2.getClass().getDeclaredField(androidx.appcompat.widget.OooO0O0.OooOOo);
                                                    declaredField.setAccessible(true);
                                                    Object obj3 = declaredField.get(obj2);
                                                    if (obj3 instanceof Activity) {
                                                        BlackBoxCore.ensureActivityContext((Activity) obj3);
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    e.getMessage();
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    e2.getMessage();
                }
            }
        } catch (Exception e3) {
            e3.getMessage();
        }
    }

    private static void hookActivityThread() {
        try {
            if (BlackBoxCore.mainThread() != null) {
                try {
                    Class cls = Boolean.TYPE;
                    Method declaredMethod = ActivityThread.class.getDeclaredMethod("handleLaunchActivity", Object.class, Intent.class, Object.class, Object.class, Object.class, String.class, Object.class, Object.class, Object.class, List.class, List.class, cls, cls, Object.class);
                    if (declaredMethod != null) {
                        declaredMethod.setAccessible(true);
                    }
                } catch (Exception e) {
                    e.getMessage();
                }
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    private static void hookClientTransactionListenerController() {
        try {
            Class<?> cls = Class.forName("android.app.servertransaction.ClientTransactionListenerController");
            replaceControllerInstance(cls, Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.ninja.engine.kx
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    return SystemHookManager.lambda$hookClientTransactionListenerController$0(obj, method, objArr);
                }
            }), "ClientTransactionListenerController");
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private static void hookConfigurationController() {
        try {
            Class<?> cls = Class.forName("android.app.ConfigurationController");
            replaceControllerInstance(cls, Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.ninja.engine.lx
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    return SystemHookManager.lambda$hookConfigurationController$1(obj, method, objArr);
                }
            }), "ConfigurationController");
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public static void installAllHooks() {
        try {
            hookClientTransactionListenerController();
            hookConfigurationController();
            hookActivityThread();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$hookClientTransactionListenerController$0(Object obj, Method method, Object[] objArr) {
        if (!"onContextConfigurationPreChanged".equals(method.getName())) {
            return method.invoke(obj, objArr);
        }
        try {
            ensureAllActivitiesHaveContext();
            if (objArr == null || objArr.length <= 0) {
                return null;
            }
            return method.invoke(obj, objArr);
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$hookConfigurationController$1(Object obj, Method method, Object[] objArr) {
        if (!"handleConfigurationChanged".equals(method.getName())) {
            return method.invoke(obj, objArr);
        }
        try {
            ensureAllActivitiesHaveContext();
            if (objArr == null || objArr.length <= 0) {
                return null;
            }
            return method.invoke(obj, objArr);
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    private static void replaceControllerInstance(Class<?> cls, Object obj, String str) {
        try {
            Object objMainThread = BlackBoxCore.mainThread();
            if (objMainThread != null) {
                for (Field field : objMainThread.getClass().getDeclaredFields()) {
                    if (field.getType().equals(cls)) {
                        field.setAccessible(true);
                        if (field.get(objMainThread) != null) {
                            field.set(objMainThread, obj);
                            return;
                        }
                    }
                }
                try {
                    Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
                    if (declaredConstructors.length > 0) {
                        declaredConstructors[0].setAccessible(true);
                        declaredConstructors[0].newInstance(null);
                    }
                } catch (Exception e) {
                    e.getMessage();
                }
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }
}
