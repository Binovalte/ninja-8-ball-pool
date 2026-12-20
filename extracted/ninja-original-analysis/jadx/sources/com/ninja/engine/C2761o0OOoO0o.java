package com.ninja.engine;

import android.app.Application;
import android.content.Context;
import com.app.framework.BlackBoxCore;
import com.app.framework.app.configuration.AppLifecycleCallback;
import com.app.framework.app.configuration.ClientConfiguration;
import com.ninja.engine.app.App;
import java.io.File;

/* JADX INFO: renamed from: com.ninja.engine.o0OOoO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2761o0OOoO0o {

    @InterfaceC1993ka
    public static final String OooO0o;

    @InterfaceC1993ka
    public final C2536o00oOoOO OooO00o;

    @InterfaceC1993ka
    public final C2536o00oOoOO OooO0O0;

    @InterfaceC1993ka
    public final C2536o00oOoOO OooO0OO;
    public static final /* synthetic */ InterfaceC4867ooooO00o<Object>[] OooO0o0 = {C1906jl.OooOO0O(new C5334v8(C2761o0OOoO0o.class, "mHideRoot", "getMHideRoot()Z", 0)), C1906jl.OooOO0O(new C5334v8(C2761o0OOoO0o.class, "mHideXposed", "getMHideXposed()Z", 0)), C1906jl.OooOO0O(new C5334v8(C2761o0OOoO0o.class, "mDaemonEnable", "getMDaemonEnable()Z", 0))};

    @InterfaceC1993ka
    public static final OooO00o OooO0Oo = new OooO00o(null);

    /* JADX INFO: renamed from: com.ninja.engine.o0OOoO0o$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        @InterfaceC1993ka
        public final String OooO00o() {
            return C2761o0OOoO0o.OooO0o;
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OOoO0o$OooO0O0 */
    public static final class OooO0O0 extends AppLifecycleCallback {
        @Override // com.app.framework.app.configuration.AppLifecycleCallback
        public void afterApplicationOnCreate(@InterfaceC0687Ja String str, @InterfaceC0687Ja String str2, @InterfaceC0687Ja Application application, int i) {
            C2761o0OOoO0o.OooO0Oo.OooO00o();
            StringBuilder sb = new StringBuilder();
            sb.append("afterApplicationOnCreate: pkg ");
            sb.append(str);
            sb.append(", process ");
            sb.append(str2);
        }

        @Override // com.app.framework.app.configuration.AppLifecycleCallback
        public void beforeApplicationOnCreate(@InterfaceC0687Ja String str, @InterfaceC0687Ja String str2, @InterfaceC0687Ja Application application, int i) {
            C2761o0OOoO0o.OooO0Oo.OooO00o();
            StringBuilder sb = new StringBuilder();
            sb.append("beforeApplicationOnCreate: pkg ");
            sb.append(str);
            sb.append(", process ");
            sb.append(str2);
        }

        @Override // com.app.framework.app.configuration.AppLifecycleCallback
        public void beforeCreateApplication(@InterfaceC0687Ja String str, @InterfaceC0687Ja String str2, @InterfaceC0687Ja Context context, int i) {
            C2761o0OOoO0o.OooO0Oo.OooO00o();
            StringBuilder sb = new StringBuilder();
            sb.append("beforeCreateApplication: pkg ");
            sb.append(str);
            sb.append(", process ");
            sb.append(str2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OOoO0o$OooO0OO */
    public static final class OooO0OO extends ClientConfiguration {
        public final /* synthetic */ Context OooO00o;
        public final /* synthetic */ C2761o0OOoO0o OooO0O0;

        public OooO0OO(Context context, C2761o0OOoO0o c2761o0OOoO0o) {
            this.OooO00o = context;
            this.OooO0O0 = c2761o0OOoO0o;
        }

        @Override // com.app.framework.app.configuration.ClientConfiguration
        @InterfaceC1993ka
        public String getHostPackageName() {
            String packageName = this.OooO00o.getPackageName();
            C4897ooooo0.OooOOOO(packageName, "getPackageName(...)");
            return packageName;
        }

        @Override // com.app.framework.app.configuration.ClientConfiguration
        public boolean isEnableDaemonService() {
            try {
                return this.OooO0O0.OooOO0O();
            } catch (Exception unused) {
                return false;
            }
        }

        @Override // com.app.framework.app.configuration.ClientConfiguration
        public boolean isEnableLauncherActivity() {
            return false;
        }

        @Override // com.app.framework.app.configuration.ClientConfiguration
        public boolean isHideRoot() {
            try {
                return this.OooO0O0.OooOO0o();
            } catch (Exception unused) {
                return false;
            }
        }

        @Override // com.app.framework.app.configuration.ClientConfiguration
        public boolean isHideXposed() {
            try {
                return this.OooO0O0.OooOOO0();
            } catch (Exception unused) {
                return false;
            }
        }

        @Override // com.app.framework.app.configuration.ClientConfiguration
        public boolean requestInstallPackage(@InterfaceC0687Ja File file, int i) {
            return false;
        }
    }

    static {
        String simpleName = C2761o0OOoO0o.class.getSimpleName();
        C4897ooooo0.OooOOOO(simpleName, "getSimpleName(...)");
        OooO0o = simpleName;
    }

    public C2761o0OOoO0o() {
        App.Companion companion = App.INSTANCE;
        Context contextOooO00o = companion.OooO00o();
        Boolean bool = Boolean.FALSE;
        this.OooO00o = new C2536o00oOoOO(contextOooO00o, bool, null, 4, null);
        int i = 4;
        C3469oOO000oo c3469oOO000oo = null;
        String str = null;
        this.OooO0O0 = new C2536o00oOoOO(companion.OooO00o(), bool, str, i, c3469oOO000oo);
        this.OooO0OO = new C2536o00oOoOO(companion.OooO00o(), bool, str, i, c3469oOO000oo);
    }

    public final void OooO0o() {
        try {
            BlackBoxCore.get().addAppLifecycleCallback(new OooO0O0());
        } catch (Exception e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder();
            sb.append("Error adding lifecycle callback: ");
            sb.append(message);
        }
    }

    public final void OooO0oO(@InterfaceC1993ka Context context) {
        C4897ooooo0.OooOOOo(context, "context");
        try {
            BlackBoxCore.get().doAttachBaseContext(context, new OooO0OO(context, this));
        } catch (Exception e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder();
            sb.append("Error in attachBaseContext: ");
            sb.append(message);
        }
    }

    public final void OooO0oo(@InterfaceC1993ka Context context) {
        C4897ooooo0.OooOOOo(context, "context");
        try {
            BlackBoxCore.get().doCreate();
            BlackBoxCore.get().addServiceAvailableCallback(new Runnable() { // from class: com.ninja.engine.o0OOoO0O
                @Override // java.lang.Runnable
                public final void run() {
                    C2761o0OOoO0o.OooO();
                }
            });
        } catch (Exception e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder();
            sb.append("Error in doOnCreate: ");
            sb.append(message);
        }
    }

    @InterfaceC1993ka
    public final BlackBoxCore OooOO0() {
        BlackBoxCore blackBoxCore = BlackBoxCore.get();
        C4897ooooo0.OooOOOO(blackBoxCore, "get(...)");
        return blackBoxCore;
    }

    public final boolean OooOO0O() {
        return ((Boolean) this.OooO0OO.OooO00o(this, OooO0o0[2])).booleanValue();
    }

    public final boolean OooOO0o() {
        return ((Boolean) this.OooO00o.OooO00o(this, OooO0o0[0])).booleanValue();
    }

    public final void OooOOO(boolean z) {
        this.OooO0OO.OooO0O0(this, OooO0o0[2], Boolean.valueOf(z));
    }

    public final boolean OooOOO0() {
        return ((Boolean) this.OooO0O0.OooO00o(this, OooO0o0[1])).booleanValue();
    }

    public final void OooOOOO(boolean z) {
        this.OooO00o.OooO0O0(this, OooO0o0[0], Boolean.valueOf(z));
    }

    public final void OooOOOo(boolean z) {
        this.OooO0O0.OooO0O0(this, OooO0o0[1], Boolean.valueOf(z));
    }

    public static final void OooO() {
    }
}
