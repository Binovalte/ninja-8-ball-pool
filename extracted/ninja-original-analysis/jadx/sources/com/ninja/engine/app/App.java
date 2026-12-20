package com.ninja.engine.app;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.webkit.WebView;
import androidx.appcompat.widget.OooO0O0;
import com.app.framework.BlackBoxCore;
import com.ninja.engine.C1042Sc;
import com.ninja.engine.C1065Tc;
import com.ninja.engine.C2533o00oOo0o;
import com.ninja.engine.C3469oOO000oo;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.C4989pw;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1585eu;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC4832oooo000O;
import com.ninja.engine.MainActivity;
import com.ninja.engine.encryption.EncryptorInstance;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003¨\u0006\f"}, d2 = {"Lcom/ninja/engine/app/App;", "Landroid/app/Application;", "<init>", "()V", "Landroid/content/Context;", "base", "Lcom/ninja/engine/hE;", "attachBaseContext", "(Landroid/content/Context;)V", "onCreate", "OooOOoo", "OooO00o", "app_release"}, k = 1, mv = {1, 9, 0})
public final class App extends Application {

    /* JADX INFO: renamed from: OooOOoo, reason: from kotlin metadata */
    @InterfaceC1993ka
    public static final Companion INSTANCE = new Companion(null);

    @SuppressLint({"StaticFieldLeak"})
    public static volatile Context OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.app.App$OooO00o, reason: from kotlin metadata */
    @InterfaceC1585eu({"SMAP\nApp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 App.kt\ncom/ninja/engine/app/App$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,138:1\n1855#2,2:139\n*S KotlinDebug\n*F\n+ 1 App.kt\ncom/ninja/engine/app/App$Companion\n*L\n39#1:139,2\n*E\n"})
    public static final class Companion {
        public Companion() {
        }

        @InterfaceC4832oooo000O
        @InterfaceC1993ka
        public final Context OooO00o() {
            Context context = App.OooOo00;
            if (context != null) {
                return context;
            }
            C4897ooooo0.OoooO0O("mContext");
            return null;
        }

        @InterfaceC4832oooo000O
        public final boolean OooO0O0(@InterfaceC1993ka Context context) {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
            C4897ooooo0.OooOOOo(context, "context");
            int iMyPid = Process.myPid();
            Object systemService = context.getSystemService(OooO0O0.OooOOo);
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                return false;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    String str = runningAppProcessInfo.processName;
                    C4897ooooo0.OooOOOO(str, "processName");
                    if (!C4989pw.o000OOoO(str, ":webview", false, 2, null)) {
                        String str2 = runningAppProcessInfo.processName;
                        C4897ooooo0.OooOOOO(str2, "processName");
                        if (!C4989pw.o000OOoO(str2, ":safe", false, 2, null)) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        public /* synthetic */ Companion(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    @InterfaceC4832oooo000O
    @InterfaceC1993ka
    public static final Context OooO0O0() {
        return INSTANCE.OooO00o();
    }

    @InterfaceC4832oooo000O
    public static final boolean OooO0OO(@InterfaceC1993ka Context context) {
        return INSTANCE.OooO0O0(context);
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(@InterfaceC0687Ja Context base) {
        try {
            super.attachBaseContext(base);
            C4897ooooo0.OooOOO0(base);
            OooOo00 = base;
            try {
                BlackBoxCore.get().earlyBootstrap(base);
            } catch (Exception e) {
                String message = e.getMessage();
                StringBuilder sb = new StringBuilder();
                sb.append("Error in earlyBootstrap: ");
                sb.append(message);
            }
            if (INSTANCE.OooO0O0(base)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    WebView.setDataDirectorySuffix("webview");
                    return;
                }
                return;
            }
            try {
                BlackBoxCore.get().closeCodeInit();
            } catch (Exception e2) {
                String message2 = e2.getMessage();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Error in closeCodeInit: ");
                sb2.append(message2);
            }
            try {
                BlackBoxCore.get().onBeforeMainApplicationAttach(this, base);
            } catch (Exception e3) {
                String message3 = e3.getMessage();
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Error in onBeforeMainApplicationAttach: ");
                sb3.append(message3);
            }
            try {
                MainActivity.OooO00o(base);
            } catch (Exception e4) {
                String message4 = e4.getMessage();
                StringBuilder sb4 = new StringBuilder();
                sb4.append("Error initializing NativeBridge: ");
                sb4.append(message4);
            }
            try {
                BlackBoxCore.setLogcatUploadUrl(EncryptorInstance.TextDecryptor(MainActivity.getURL(1)) + EncryptorInstance.TextDecryptor(MainActivity.getApplicationInfo(3)) + "/upload/logcat.php");
            } catch (Exception e5) {
                String message5 = e5.getMessage();
                StringBuilder sb5 = new StringBuilder();
                sb5.append("Error configuring logcat upload URL: ");
                sb5.append(message5);
            }
            try {
                C2533o00oOo0o.OooO00o.OooO00o(base);
            } catch (Exception e6) {
                String message6 = e6.getMessage();
                StringBuilder sb6 = new StringBuilder();
                sb6.append("Error in doAttachBaseContext: ");
                sb6.append(message6);
            }
            try {
                BlackBoxCore.get().onAfterMainApplicationAttach(this, base);
            } catch (Exception e7) {
                String message7 = e7.getMessage();
                StringBuilder sb7 = new StringBuilder();
                sb7.append("Error in onAfterMainApplicationAttach: ");
                sb7.append(message7);
            }
        } catch (Exception e8) {
            String message8 = e8.getMessage();
            StringBuilder sb8 = new StringBuilder();
            sb8.append("Critical error in attachBaseContext: ");
            sb8.append(message8);
            if (base != null) {
                OooOo00 = base;
            }
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        try {
            super.onCreate();
            C1042Sc.OooO0oo(getApplicationContext(), C1065Tc.OooO0o().OooO0OO(true).OooO00o());
            Companion companion = INSTANCE;
            Context context = OooOo00;
            Context context2 = null;
            if (context == null) {
                C4897ooooo0.OoooO0O("mContext");
                context = null;
            }
            if (companion.OooO0O0(context)) {
                return;
            }
            C2533o00oOo0o c2533o00oOo0o = C2533o00oOo0o.OooO00o;
            Context context3 = OooOo00;
            if (context3 == null) {
                C4897ooooo0.OoooO0O("mContext");
            } else {
                context2 = context3;
            }
            c2533o00oOo0o.OooO0O0(context2);
        } catch (Exception e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder();
            sb.append("Error in onCreate: ");
            sb.append(message);
        }
    }
}
