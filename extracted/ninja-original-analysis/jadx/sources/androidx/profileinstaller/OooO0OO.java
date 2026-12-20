package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import com.ninja.engine.ExecutorC0978Qh;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1612fK;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class OooO0OO {
    public static final int OooO = 1;
    public static final String OooO00o = "dexopt/baseline.prof";
    public static final String OooO0O0 = "ProfileInstaller";
    public static final String OooO0OO = "/data/misc/profiles/cur/0";
    public static final String OooO0Oo = "primary.prof";
    public static final String OooO0o = "profileinstaller_profileWrittenFor_lastUpdateTime.dat";
    public static final String OooO0o0 = "dexopt/baseline.profm";
    public static final OooO0Oo OooO0oO = new OooO00o();

    @InterfaceC1485da
    public static final OooO0Oo OooO0oo = new OooO0O0();
    public static final int OooOO0 = 2;
    public static final int OooOO0O = 3;
    public static final int OooOO0o = 4;
    public static final int OooOOO = 1;
    public static final int OooOOO0 = 5;
    public static final int OooOOOO = 2;
    public static final int OooOOOo = 3;
    public static final int OooOOo = 5;
    public static final int OooOOo0 = 4;
    public static final int OooOOoo = 6;
    public static final int OooOo = 11;
    public static final int OooOo0 = 8;
    public static final int OooOo00 = 7;
    public static final int OooOo0O = 9;
    public static final int OooOo0o = 10;
    public static final int OooOoO = 13;
    public static final int OooOoO0 = 12;
    public static final int OooOoOO = 14;
    public static final int OooOoo = 16;
    public static final int OooOoo0 = 15;

    public class OooO00o implements OooO0Oo {
        @Override // androidx.profileinstaller.OooO0OO.OooO0Oo
        public void OooO00o(int i, @InterfaceC0711Ka Object obj) {
        }

        @Override // androidx.profileinstaller.OooO0OO.OooO0Oo
        public void OooO0O0(int i, @InterfaceC0711Ka Object obj) {
        }
    }

    public class OooO0O0 implements OooO0Oo {
        public static final String OooO00o = "ProfileInstaller";

        @Override // androidx.profileinstaller.OooO0OO.OooO0Oo
        public void OooO00o(int i, @InterfaceC0711Ka Object obj) {
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0000. Please report as an issue. */
        @Override // androidx.profileinstaller.OooO0OO.OooO0Oo
        public void OooO0O0(int i, @InterfaceC0711Ka Object obj) {
            switch (i) {
            }
            if (i == 6 || i == 7 || i == 8) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.OooO0OO$OooO0OO, reason: collision with other inner class name */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0025OooO0OO {
    }

    public interface OooO0Oo {
        void OooO00o(int i, @InterfaceC0711Ka Object obj);

        void OooO0O0(int i, @InterfaceC0711Ka Object obj);
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.OooO0OO$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0276OooO0o0 {
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static void OooO(@InterfaceC1485da PackageInfo packageInfo, @InterfaceC1485da File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, OooO0o)));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static boolean OooO0OO(@InterfaceC1485da File file) {
        return new File(file, OooO0o).delete();
    }

    @InterfaceC1612fK
    public static void OooO0Oo(@InterfaceC1485da Context context, @InterfaceC1485da Executor executor, @InterfaceC1485da OooO0Oo oooO0Oo) {
        OooO0OO(context.getFilesDir());
        OooOO0(executor, oooO0Oo, 11, null);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC1612fK
    public static boolean OooO0o(PackageInfo packageInfo, File file, OooO0Oo oooO0Oo) {
        File file2 = new File(file, OooO0o);
        if (!file2.exists()) {
            return false;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file2));
            try {
                long j = dataInputStream.readLong();
                dataInputStream.close();
                boolean z = j == packageInfo.lastUpdateTime;
                if (z) {
                    oooO0Oo.OooO0O0(2, null);
                }
                return z;
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    public static void OooO0o0(@InterfaceC1485da Executor executor, @InterfaceC1485da final OooO0Oo oooO0Oo, final int i, @InterfaceC0711Ka final Object obj) {
        executor.execute(new Runnable() { // from class: com.ninja.engine.Sh
            @Override // java.lang.Runnable
            public final void run() {
                oooO0Oo.OooO00o(i, obj);
            }
        });
    }

    public static void OooOO0(@InterfaceC1485da Executor executor, @InterfaceC1485da final OooO0Oo oooO0Oo, final int i, @InterfaceC0711Ka final Object obj) {
        executor.execute(new Runnable() { // from class: com.ninja.engine.Rh
            @Override // java.lang.Runnable
            public final void run() {
                oooO0Oo.OooO0O0(i, obj);
            }
        });
    }

    public static boolean OooOO0O(@InterfaceC1485da AssetManager assetManager, @InterfaceC1485da String str, @InterfaceC1485da PackageInfo packageInfo, @InterfaceC1485da File file, @InterfaceC1485da String str2, @InterfaceC1485da Executor executor, @InterfaceC1485da OooO0Oo oooO0Oo) {
        androidx.profileinstaller.OooO0O0 oooO0O0 = new androidx.profileinstaller.OooO0O0(assetManager, executor, oooO0Oo, str2, OooO00o, OooO0o0, new File(new File(OooO0OO, str), "primary.prof"));
        if (!oooO0O0.OooO0o0()) {
            return false;
        }
        boolean zOooOOO = oooO0O0.OooO().OooOOO0().OooOOO();
        if (zOooOOO) {
            OooO(packageInfo, file);
        }
        return zOooOOO;
    }

    @InterfaceC1612fK
    public static void OooOO0o(@InterfaceC1485da Context context) {
        OooOOO0(context, new ExecutorC0978Qh(), OooO0oO);
    }

    @InterfaceC1612fK
    public static void OooOOO(@InterfaceC1485da Context context, @InterfaceC1485da Executor executor, @InterfaceC1485da OooO0Oo oooO0Oo, boolean z) {
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        boolean z2 = false;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (z || !OooO0o(packageInfo, filesDir, oooO0Oo)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Installing profile for ");
                sb.append(context.getPackageName());
                if (OooOO0O(assets, packageName, packageInfo, filesDir, name, executor, oooO0Oo) && z) {
                    z2 = true;
                }
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Skipping profile installation for ");
                sb2.append(context.getPackageName());
            }
            C0277OooO0Oo.OooO0o0(context, z2);
        } catch (PackageManager.NameNotFoundException e) {
            oooO0Oo.OooO0O0(7, e);
            C0277OooO0Oo.OooO0o0(context, false);
        }
    }

    @InterfaceC1612fK
    public static void OooOOO0(@InterfaceC1485da Context context, @InterfaceC1485da Executor executor, @InterfaceC1485da OooO0Oo oooO0Oo) {
        OooOOO(context, executor, oooO0Oo, false);
    }

    @InterfaceC1612fK
    public static void OooOOOO(@InterfaceC1485da Context context, @InterfaceC1485da Executor executor, @InterfaceC1485da OooO0Oo oooO0Oo) {
        try {
            OooO(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
            OooOO0(executor, oooO0Oo, 10, null);
        } catch (PackageManager.NameNotFoundException e) {
            OooOO0(executor, oooO0Oo, 7, e);
        }
    }
}
