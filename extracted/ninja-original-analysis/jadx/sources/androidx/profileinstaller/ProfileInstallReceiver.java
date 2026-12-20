package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import com.ninja.engine.ExecutorC0978Qh;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {

    @InterfaceC1485da
    public static final String OooO = "DROP_SHADER_CACHE";

    @InterfaceC1485da
    public static final String OooO00o = "androidx.profileinstaller.action.INSTALL_PROFILE";

    @InterfaceC1485da
    public static final String OooO0O0 = "androidx.profileinstaller.action.SAVE_PROFILE";

    @InterfaceC1485da
    public static final String OooO0OO = "androidx.profileinstaller.action.SKIP_FILE";

    @InterfaceC1485da
    public static final String OooO0Oo = "androidx.profileinstaller.action.BENCHMARK_OPERATION";

    @InterfaceC1485da
    public static final String OooO0o = "WRITE_SKIP_FILE";

    @InterfaceC1485da
    public static final String OooO0o0 = "EXTRA_SKIP_FILE_OPERATION";

    @InterfaceC1485da
    public static final String OooO0oO = "DELETE_SKIP_FILE";

    @InterfaceC1485da
    public static final String OooO0oo = "EXTRA_BENCHMARK_OPERATION";

    public class OooO00o implements OooO0OO.OooO0Oo {
        public OooO00o() {
        }

        @Override // androidx.profileinstaller.OooO0OO.OooO0Oo
        public void OooO00o(int i, @InterfaceC0711Ka Object obj) {
            OooO0OO.OooO0oo.OooO00o(i, obj);
        }

        @Override // androidx.profileinstaller.OooO0OO.OooO0Oo
        public void OooO0O0(int i, @InterfaceC0711Ka Object obj) {
            OooO0OO.OooO0oo.OooO0O0(i, obj);
            ProfileInstallReceiver.this.setResultCode(i);
        }
    }

    public static void OooO00o(@InterfaceC1485da OooO0OO.OooO0Oo oooO0Oo) {
        int i;
        if (Build.VERSION.SDK_INT >= 24) {
            Process.sendSignal(Process.myPid(), 10);
            i = 12;
        } else {
            i = 13;
        }
        oooO0Oo.OooO0O0(i, null);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@InterfaceC1485da Context context, @InterfaceC0711Ka Intent intent) {
        Bundle extras;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if (OooO00o.equals(action)) {
            OooO0OO.OooOOO(context, new ExecutorC0978Qh(), new OooO00o(), true);
            return;
        }
        if (OooO0OO.equals(action)) {
            Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                String string = extras2.getString(OooO0o0);
                if (OooO0o.equals(string)) {
                    OooO0OO.OooOOOO(context, new ExecutorC0978Qh(), new OooO00o());
                    return;
                } else {
                    if (OooO0oO.equals(string)) {
                        OooO0OO.OooO0Oo(context, new ExecutorC0978Qh(), new OooO00o());
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (OooO0O0.equals(action)) {
            OooO00o(new OooO00o());
            return;
        }
        if (!OooO0Oo.equals(action) || (extras = intent.getExtras()) == null) {
            return;
        }
        String string2 = extras.getString(OooO0oo);
        OooO00o oooO00o = new OooO00o();
        if (OooO.equals(string2)) {
            androidx.profileinstaller.OooO00o.OooO0O0(context, oooO00o);
        } else {
            oooO00o.OooO0O0(16, null);
        }
    }
}
