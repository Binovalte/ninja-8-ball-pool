package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class OooO00o {

    /* JADX INFO: renamed from: androidx.profileinstaller.OooO00o$OooO00o, reason: collision with other inner class name */
    @InterfaceC1300am(api = 21)
    public static class C0024OooO00o {
        public static File OooO00o(Context context) {
            return context.getCodeCacheDir();
        }
    }

    @InterfaceC1300am(api = 24)
    public static class OooO0O0 {
        public static Context OooO00o(Context context) {
            return context.createDeviceProtectedStorageContext();
        }
    }

    public static boolean OooO00o(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = OooO00o(file2) && z;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:17:0x002e  */
    public static void OooO0O0(@InterfaceC1485da Context context, @InterfaceC1485da ProfileInstallReceiver.OooO00o oooO00o) {
        File fileOooO00o;
        int i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 34) {
            if (i2 < 24) {
                if (i2 == 23) {
                }
                if (OooO00o(fileOooO00o)) {
                    i = 14;
                } else {
                    i = 15;
                }
                oooO00o.OooO0O0(i, null);
            }
            context = OooO0O0.OooO00o(context);
            fileOooO00o = C0024OooO00o.OooO00o(context);
            if (OooO00o(fileOooO00o)) {
                i = 14;
            } else {
                i = 15;
            }
            oooO00o.OooO0O0(i, null);
        }
        context = OooO0O0.OooO00o(context);
        fileOooO00o = context.getCacheDir();
        if (OooO00o(fileOooO00o)) {
            i = 14;
        } else {
            i = 15;
        }
        oooO00o.OooO0O0(i, null);
    }
}
