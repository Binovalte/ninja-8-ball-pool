package com.ninja.engine;

import android.os.StrictMode;
import android.util.Log;
import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.ninja.engine.Hn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0632Hn {
    public static final String OooO00o = "GlideRuntimeCompat";
    public static final String OooO0O0 = "cpu[0-9]+";
    public static final String OooO0OO = "/sys/devices/system/cpu/";

    /* JADX INFO: renamed from: com.ninja.engine.Hn$OooO00o */
    public class OooO00o implements FilenameFilter {
        public final /* synthetic */ Pattern OooO00o;

        public OooO00o(Pattern pattern) {
            this.OooO00o = pattern;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return this.OooO00o.matcher(str).matches();
        }
    }

    public static int OooO00o() {
        return Runtime.getRuntime().availableProcessors();
    }

    public static int OooO0O0() {
        File[] fileArrListFiles;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                fileArrListFiles = new File(OooO0OO).listFiles(new OooO00o(Pattern.compile(OooO0O0)));
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            } catch (Throwable th) {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                throw th;
            }
        } catch (Throwable unused) {
            Log.isLoggable(OooO00o, 6);
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            fileArrListFiles = null;
        }
        return Math.max(1, fileArrListFiles != null ? fileArrListFiles.length : 0);
    }
}
