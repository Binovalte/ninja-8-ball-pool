package com.app.framework.fake.service;

import android.webkit.WebView;
import com.app.framework.fake.hook.ClassInvocationStub;
import com.app.framework.fake.hook.MethodHook;
import com.app.framework.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class WebViewFactoryProxy extends ClassInvocationStub {
    public static final String TAG = "WebViewFactoryProxy";

    @ProxyMethod("getWebViewPackage")
    public static class GetWebViewPackage extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : "com.google.android.webview";
            } catch (Exception unused) {
                return "com.google.android.webview";
            }
        }
    }

    @ProxyMethod("getWebViewProviderClass")
    public static class GetWebViewProviderClass extends MethodHook {
        /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : WebView.class;
            } catch (Exception unused) {
                return WebView.class;
            }
        }
    }

    @ProxyMethod("getWebViewProviderClassLoader")
    public static class GetWebViewProviderClassLoader extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
            } catch (Exception unused) {
            }
            try {
                ClassLoader classLoader = WebView.class.getClassLoader();
                Objects.toString(classLoader);
                return classLoader;
            } catch (Exception unused2) {
                return null;
            }
        }
    }

    @ProxyMethod("getWebViewProviderClassLoader")
    public static class GetWebViewProviderClassLoaderWithPackage extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr != null && objArr.length > 0) {
            }
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
            } catch (Exception unused) {
            }
            try {
                ClassLoader classLoader = WebView.class.getClassLoader();
                Objects.toString(classLoader);
                return classLoader;
            } catch (Exception unused2) {
                return null;
            }
        }
    }

    @ProxyMethod("getWebViewProviderClass")
    public static class GetWebViewProviderClassWithPackage extends MethodHook {
        /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr != null && objArr.length > 0) {
            }
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : WebView.class;
            } catch (Exception unused) {
                return WebView.class;
            }
        }
    }

    @ProxyMethod("getWebViewProviderInfo")
    public static class GetWebViewProviderInfo extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                return null;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    @ProxyMethod("getWebViewProviderPackage")
    public static class GetWebViewProviderPackage extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : "com.google.android.webview";
            } catch (Exception unused) {
                return "com.google.android.webview";
            }
        }
    }

    @ProxyMethod("getWebViewProviderPackageInfo")
    public static class GetWebViewProviderPackageInfo extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                return null;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    @ProxyMethod("isWebViewSupported")
    public static class IsWebViewSupported extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return Boolean.TRUE;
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
