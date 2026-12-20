package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import com.ninja.engine.C5305um;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1612fK;
import com.ninja.engine.o0OOO000;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.profileinstaller.OooO0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0277OooO0Oo {
    public static final String OooO00o = "/data/misc/profiles/ref/";
    public static final String OooO0O0 = "/data/misc/profiles/cur/0/";
    public static final String OooO0OO = "primary.prof";
    public static final String OooO0Oo = "profileInstalled";
    public static final String OooO0oO = "ProfileVerifier";
    public static final C5305um<OooO0OO> OooO0o0 = C5305um.OooOo0O();
    public static final Object OooO0o = new Object();

    @InterfaceC0711Ka
    public static OooO0OO OooO0oo = null;

    /* JADX INFO: renamed from: androidx.profileinstaller.OooO0Oo$OooO00o */
    @InterfaceC1300am(33)
    public static class OooO00o {
        public static PackageInfo OooO00o(PackageManager packageManager, Context context) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.OooO0Oo$OooO0O0 */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static class OooO0O0 {
        public static final int OooO0o0 = 1;
        public final int OooO00o;
        public final int OooO0O0;
        public final long OooO0OO;
        public final long OooO0Oo;

        public OooO0O0(int i, int i2, long j, long j2) {
            this.OooO00o = i;
            this.OooO0O0 = i2;
            this.OooO0OO = j;
            this.OooO0Oo = j2;
        }

        public static OooO0O0 OooO00o(@InterfaceC1485da File file) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                OooO0O0 oooO0O0 = new OooO0O0(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return oooO0O0;
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        public void OooO0O0(@InterfaceC1485da File file) throws IOException {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.OooO00o);
                dataOutputStream.writeInt(this.OooO0O0);
                dataOutputStream.writeLong(this.OooO0OO);
                dataOutputStream.writeLong(this.OooO0Oo);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof OooO0O0)) {
                return false;
            }
            OooO0O0 oooO0O0 = (OooO0O0) obj;
            return this.OooO0O0 == oooO0O0.OooO0O0 && this.OooO0OO == oooO0O0.OooO0OO && this.OooO00o == oooO0O0.OooO00o && this.OooO0Oo == oooO0O0.OooO0Oo;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.OooO0O0), Long.valueOf(this.OooO0OO), Integer.valueOf(this.OooO00o), Long.valueOf(this.OooO0Oo));
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.OooO0Oo$OooO0OO */
    public static class OooO0OO {
        public static final int OooO = 2;
        public static final int OooO0o = 0;
        public static final int OooO0o0 = 16;

        @Deprecated
        public static final int OooO0oO = 0;
        public static final int OooO0oo = 1;
        public static final int OooOO0 = 3;
        public static final int OooOO0O = 65536;
        public static final int OooOO0o = 131072;
        public static final int OooOOO = 262144;
        public static final int OooOOO0 = 196608;
        public static final int OooOOOO = 327680;
        public final int OooO00o;
        public final boolean OooO0O0;
        public final boolean OooO0OO;
        public final boolean OooO0Oo;

        /* JADX INFO: renamed from: androidx.profileinstaller.OooO0Oo$OooO0OO$OooO00o */
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
        @Retention(RetentionPolicy.SOURCE)
        public @interface OooO00o {
        }

        public OooO0OO(int i, boolean z, boolean z2, boolean z3) {
            this.OooO00o = i;
            this.OooO0OO = z2;
            this.OooO0O0 = z;
            this.OooO0Oo = z3;
        }

        public boolean OooO00o() {
            return this.OooO0Oo;
        }

        public int OooO0O0() {
            return this.OooO00o;
        }

        public boolean OooO0OO() {
            return this.OooO0OO;
        }

        public boolean OooO0Oo() {
            return this.OooO0O0;
        }
    }

    @InterfaceC1485da
    public static o0OOO000<OooO0OO> OooO00o() {
        return OooO0o0;
    }

    public static long OooO0O0(Context context) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return (Build.VERSION.SDK_INT >= 33 ? OooO00o.OooO00o(packageManager, context) : packageManager.getPackageInfo(context.getPackageName(), 0)).lastUpdateTime;
    }

    public static OooO0OO OooO0OO(int i, boolean z, boolean z2, boolean z3) {
        OooO0OO oooO0OO = new OooO0OO(i, z, z2, z3);
        OooO0oo = oooO0OO;
        OooO0o0.OooOOo0(oooO0OO);
        return OooO0oo;
    }

    @InterfaceC1485da
    @InterfaceC1612fK
    public static OooO0OO OooO0Oo(@InterfaceC1485da Context context) {
        return OooO0o0(context, false);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x002b  */
    /* JADX WARN: Code duplicated, block: B:21:0x002d  */
    /* JADX WARN: Code duplicated, block: B:44:0x006f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0092  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1  */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC1485da
    @InterfaceC1612fK
    public static OooO0OO OooO0o0(@InterfaceC1485da Context context, boolean z) {
        int i;
        boolean z2;
        int i2;
        File file;
        boolean z3;
        File file2;
        long length;
        boolean z4;
        File file3;
        OooO0O0 oooO0O0OooO00o;
        OooO0O0 oooO0O0;
        int i3;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        OooO0OO oooO0OO;
        if (!z && (oooO0OO = OooO0oo) != null) {
            return oooO0OO;
        }
        synchronized (OooO0o) {
            if (z) {
                i = 0;
                assetFileDescriptorOpenFd = context.getAssets().openFd(androidx.profileinstaller.OooO0OO.OooO00o);
                if (assetFileDescriptorOpenFd.getLength() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                assetFileDescriptorOpenFd.close();
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 28) {
                    file = new File(new File(OooO00o, context.getPackageName()), "primary.prof");
                    long length2 = file.length();
                    if (file.exists()) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    file2 = new File(new File(OooO0O0, context.getPackageName()), "primary.prof");
                    length = file2.length();
                    if (file2.exists()) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    long jOooO0O0 = OooO0O0(context);
                    file3 = new File(context.getFilesDir(), OooO0Oo);
                    if (file3.exists()) {
                        oooO0O0OooO00o = OooO0O0.OooO00o(file3);
                    } else {
                        oooO0O0OooO00o = null;
                    }
                    if (oooO0O0OooO00o == null) {
                        if (!z2) {
                            i = OooO0OO.OooOOOO;
                        } else if (z3) {
                            i = 1;
                        } else if (z4) {
                            i = 2;
                        }
                    } else if (!z2) {
                        i = OooO0OO.OooOOOO;
                    } else if (z3) {
                        i = 1;
                    } else if (z4) {
                        i = 2;
                    }
                    if (z) {
                        i = 2;
                    }
                    if (oooO0O0OooO00o != null) {
                        i = 3;
                    }
                    oooO0O0 = new OooO0O0(1, i, jOooO0O0, length);
                    if (oooO0O0OooO00o != null) {
                        oooO0O0.OooO0O0(file3);
                    } else {
                        oooO0O0.OooO0O0(file3);
                    }
                    return OooO0OO(i, z3, z4, z2);
                }
                return OooO0OO(262144, false, false, z2);
            }
            OooO0OO oooO0OO2 = OooO0oo;
            if (oooO0OO2 != null) {
                return oooO0OO2;
            }
            i = 0;
            try {
                assetFileDescriptorOpenFd = context.getAssets().openFd(androidx.profileinstaller.OooO0OO.OooO00o);
                try {
                    if (assetFileDescriptorOpenFd.getLength() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    assetFileDescriptorOpenFd.close();
                } catch (Throwable th) {
                    if (assetFileDescriptorOpenFd == null) {
                        throw th;
                    }
                    try {
                        assetFileDescriptorOpenFd.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (IOException unused) {
                z2 = false;
            }
            i2 = Build.VERSION.SDK_INT;
            if (i2 >= 28 && i2 != 30) {
                file = new File(new File(OooO00o, context.getPackageName()), "primary.prof");
                long length3 = file.length();
                if (file.exists() || length3 <= 0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                file2 = new File(new File(OooO0O0, context.getPackageName()), "primary.prof");
                length = file2.length();
                if (file2.exists() || length <= 0) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                try {
                    long jOooO0O1 = OooO0O0(context);
                    file3 = new File(context.getFilesDir(), OooO0Oo);
                    if (file3.exists()) {
                        try {
                            oooO0O0OooO00o = OooO0O0.OooO00o(file3);
                        } catch (IOException unused2) {
                            return OooO0OO(131072, z3, z4, z2);
                        }
                    } else {
                        oooO0O0OooO00o = null;
                    }
                    if (oooO0O0OooO00o == null && oooO0O0OooO00o.OooO0OO == jOooO0O1 && (i3 = oooO0O0OooO00o.OooO0O0) != 2) {
                        i = i3;
                    } else if (!z2) {
                        i = OooO0OO.OooOOOO;
                    } else if (z3) {
                        i = 1;
                    } else if (z4) {
                        i = 2;
                    }
                    if (z && z4 && i != 1) {
                        i = 2;
                    }
                    if (oooO0O0OooO00o != null && oooO0O0OooO00o.OooO0O0 == 2 && i == 1 && length3 < oooO0O0OooO00o.OooO0Oo) {
                        i = 3;
                    }
                    oooO0O0 = new OooO0O0(1, i, jOooO0O1, length);
                    if (oooO0O0OooO00o != null || !oooO0O0OooO00o.equals(oooO0O0)) {
                        try {
                            oooO0O0.OooO0O0(file3);
                        } catch (IOException unused3) {
                            i = OooO0OO.OooOOO0;
                        }
                    }
                    return OooO0OO(i, z3, z4, z2);
                } catch (PackageManager.NameNotFoundException unused4) {
                    return OooO0OO(65536, z3, z4, z2);
                }
            }
            return OooO0OO(262144, false, false, z2);
            throw th;
        }
    }
}
