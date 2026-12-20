package com.app.framework.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Process;
import com.app.framework.BlackBoxCore;

/* JADX INFO: loaded from: classes.dex */
public class UIDSpoofingHelper {
    private static final String TAG = "UIDSpoofingHelper";

    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int getBestUIDForOperation(String str, String str2) {
        byte b;
        try {
            switch (str.hashCode()) {
                case -2109357178:
                    if (!str.equals("job_enqueue")) {
                        b = -1;
                    } else {
                        b = 1;
                    }
                    break;
                case -1315792640:
                    if (!str.equals("settings_access")) {
                        b = -1;
                    } else {
                        b = 3;
                    }
                    break;
                case -782042377:
                    if (!str.equals("content_provider")) {
                        b = -1;
                    } else {
                        b = 2;
                    }
                    break;
                case 513871065:
                    if (!str.equals("job_schedule")) {
                        b = -1;
                    } else {
                        b = 0;
                    }
                    break;
                case 718857390:
                    if (!str.equals("package_operation")) {
                        b = -1;
                    } else {
                        b = 4;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            if (b == 0 || b == 1) {
                return getJobSchedulingUID(str2);
            }
            if (b == 2 || b == 3) {
                return getSystemUID();
            }
            if (b == 4) {
                return getPackageUID(str2);
            }
            int packageUID = getPackageUID(str2);
            return packageUID > 0 ? packageUID : getSystemUID();
        } catch (Exception unused) {
            return getSystemUID();
        }
    }

    public static int getJobSchedulingUID(String str) {
        try {
            int packageUID = getPackageUID(str);
            return packageUID > 0 ? packageUID : getSystemUID();
        } catch (Exception unused) {
            return getSystemUID();
        }
    }

    public static int getPackageUID(String str) {
        PackageManager packageManager;
        int packageUid;
        try {
            Context context = BlackBoxCore.getContext();
            return (context == null || (packageManager = context.getPackageManager()) == null || (packageUid = packageManager.getPackageUid(str, 0)) <= 0) ? getSystemUID() : packageUid;
        } catch (Exception unused) {
            return getSystemUID();
        }
    }

    public static int getSystemUID() {
        return 1000;
    }

    public static void logUIDInfo(String str, String str2) {
        try {
            String.format("UID Info - Operation: %s, Package: %s, Current: %d, Best: %d, NeedsSpoofing: %s", str, str2, Integer.valueOf(Process.myUid()), Integer.valueOf(getBestUIDForOperation(str, str2)), Boolean.valueOf(needsUIDSpoofing(str, str2)));
        } catch (Exception unused) {
        }
    }

    public static boolean needsUIDSpoofing(String str, String str2) {
        try {
            return Process.myUid() != getPackageUID(str2);
        } catch (Exception unused) {
            return true;
        }
    }
}
