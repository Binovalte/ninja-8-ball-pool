package com.app.framework.fake.service;

import android.content.Context;
import android.os.Process;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.app.framework.BlackBoxCore;
import com.app.framework.app.BActivityThread;
import com.app.framework.fake.hook.ClassInvocationStub;
import com.app.framework.fake.hook.MethodHook;
import com.app.framework.fake.hook.ProxyMethod;
import java.io.File;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class WebViewProxy extends ClassInvocationStub {
    public static final String TAG = "WebViewProxy";

    @ProxyMethod("<init>")
    public static class Constructor extends MethodHook {
        private void configureWebView(WebView webView, Context context) {
            try {
                WebSettings settings = webView.getSettings();
                if (settings != null) {
                    settings.setJavaScriptEnabled(true);
                    settings.setDomStorageEnabled(true);
                    settings.setDatabaseEnabled(true);
                    settings.setCacheMode(-1);
                    settings.setMixedContentMode(0);
                    String userAgentString = settings.getUserAgentString();
                    if (userAgentString == null || userAgentString.contains("BlackBox")) {
                        return;
                    }
                    settings.setUserAgentString(userAgentString.concat(" BlackBox"));
                }
            } catch (Exception unused) {
            }
        }

        private WebView createFallbackWebView(Context context) {
            if (context == null) {
                return null;
            }
            try {
                WebView webView = new WebView(context);
                WebSettings settings = webView.getSettings();
                if (settings != null) {
                    settings.setJavaScriptEnabled(true);
                    settings.setDomStorageEnabled(true);
                }
                return webView;
            } catch (Exception unused) {
                return null;
            }
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0051 A[Catch: Exception -> 0x0095, TryCatch #0 {Exception -> 0x0095, blocks: (B:10:0x0015, B:12:0x0051, B:13:0x0054, B:14:0x0085, B:16:0x008d), top: B:22:0x0015 }] */
        /* JADX WARN: Code duplicated, block: B:16:0x008d A[Catch: Exception -> 0x0095, TRY_LEAVE, TryCatch #0 {Exception -> 0x0095, blocks: (B:10:0x0015, B:12:0x0051, B:13:0x0054, B:14:0x0085, B:16:0x008d), top: B:22:0x0015 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x0015 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:8:0x000f A[Catch: Exception -> 0x0094, TRY_LEAVE, TryCatch #1 {Exception -> 0x0094, blocks: (B:3:0x0002, B:5:0x0005, B:7:0x000c, B:8:0x000f), top: B:24:0x0002 }] */
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Context context;
            File file;
            Object objInvoke;
            if (objArr == null) {
                context = BlackBoxCore.getContext();
                if (context != null) {
                    context.getPackageName();
                    String str = context.getApplicationInfo().dataDir + "/webview_" + String.valueOf(BActivityThread.getUserId()) + "_" + Process.myPid();
                    file = new File(str);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    System.setProperty("webview.data.dir", str);
                    System.setProperty("webview.cache.dir", str + "/cache");
                    System.setProperty("webview.cookies.dir", str + "/cookies");
                }
                objInvoke = method.invoke(obj, objArr);
                if (objInvoke instanceof WebView) {
                    configureWebView((WebView) objInvoke, context);
                }
                return objInvoke;
            }
            try {
                if (objArr.length > 0) {
                    Object obj2 = objArr[0];
                    if (obj2 instanceof Context) {
                        context = (Context) obj2;
                    } else {
                        context = BlackBoxCore.getContext();
                    }
                } else {
                    context = BlackBoxCore.getContext();
                }
                if (context != null) {
                    try {
                        context.getPackageName();
                        String str2 = context.getApplicationInfo().dataDir + "/webview_" + String.valueOf(BActivityThread.getUserId()) + "_" + Process.myPid();
                        file = new File(str2);
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        System.setProperty("webview.data.dir", str2);
                        System.setProperty("webview.cache.dir", str2 + "/cache");
                        System.setProperty("webview.cookies.dir", str2 + "/cookies");
                    } catch (Exception unused) {
                    }
                }
                objInvoke = method.invoke(obj, objArr);
                if (objInvoke instanceof WebView) {
                    configureWebView((WebView) objInvoke, context);
                }
                return objInvoke;
            } catch (Exception unused2) {
                context = null;
            }
            return createFallbackWebView(context);
        }
    }

    @ProxyMethod("getDataDirectory")
    public static class GetDataDirectory extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Context context = BlackBoxCore.getContext();
                if (context == null) {
                    return method.invoke(obj, objArr);
                }
                context.getPackageName();
                String str = context.getApplicationInfo().dataDir + "/webview_" + String.valueOf(BActivityThread.getUserId()) + "_" + Process.myPid();
                File file = new File(str);
                if (!file.exists()) {
                    file.mkdirs();
                }
                return str;
            } catch (Exception unused) {
                return "/data/data/" + BlackBoxCore.getHostPkg() + "/webview_fallback";
            }
        }
    }

    @ProxyMethod("getInstance")
    public static class GetWebViewDatabaseInstance extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Context context = BlackBoxCore.getContext();
                if (context != null) {
                    context.getPackageName();
                    System.setProperty("webview.database.path", context.getApplicationInfo().dataDir + "/webview_db_" + String.valueOf(BActivityThread.getUserId()) + "_" + Process.myPid());
                }
                return method.invoke(obj, objArr);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    @ProxyMethod("loadUrl")
    public static class LoadUrl extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            String str;
            if (objArr != null && objArr.length > 0 && (str = (String) objArr[0]) != null) {
                str.startsWith("file://");
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setDataDirectorySuffix")
    public static class SetDataDirectorySuffix extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr != null) {
                try {
                    if (objArr.length > 0) {
                        String str = (String) objArr[0];
                        Context context = BlackBoxCore.getContext();
                        if (context != null) {
                            context.getPackageName();
                        }
                        objArr[0] = str + "_" + String.valueOf(BActivityThread.getUserId()) + "_" + Process.myPid();
                    }
                } catch (Exception unused) {
                    return null;
                }
            }
            return method.invoke(obj, objArr);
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
