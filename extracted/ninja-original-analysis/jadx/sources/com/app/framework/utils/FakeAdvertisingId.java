package com.app.framework.utils;

import android.content.Context;
import android.provider.Settings;
import com.app.framework.BlackBoxCore;
import com.ninja.engine.C1956k9;
import com.ninja.engine.InterfaceC4889ooooOoO;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class FakeAdvertisingId {
    private static final String FILE_NAME = "adid";
    private static final String TAG = "FakeAdvertisingId";
    private static final Charset UTF8 = Charset.forName(InterfaceC4889ooooOoO.OooO00o);
    private static volatile String sId;

    public static String get() {
        String str;
        String str2 = sId;
        if (str2 != null) {
            return str2;
        }
        synchronized (FakeAdvertisingId.class) {
            try {
                if (sId == null) {
                    sId = resolve();
                }
                str = sId;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    private static boolean isWellFormed(String str) {
        if (str != null && str.length() == 36) {
            try {
                return UUID.fromString(str).toString().equals(str);
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    private static String readFile(File file) {
        if (!file.isFile()) {
            return null;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[64];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i <= 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
            return new String(byteArrayOutputStream.toByteArray(), UTF8).trim();
        } finally {
            try {
                fileInputStream.close();
            } catch (Throwable unused) {
            }
        }
    }

    private static String resolve() {
        Context context;
        try {
            context = BlackBoxCore.getContext();
        } catch (Throwable unused) {
            context = null;
        }
        if (context != null) {
            try {
                File file = new File(context.getFilesDir(), FILE_NAME);
                String file2 = readFile(file);
                if (isWellFormed(file2)) {
                    return file2;
                }
                String string = UUID.randomUUID().toString();
                writeFile(file, string);
                return string;
            } catch (Throwable th) {
                th.toString();
            }
        }
        if (context != null) {
            try {
                String string2 = Settings.Secure.getString(context.getContentResolver(), "android_id");
                if (string2 != null && !string2.isEmpty() && !C1956k9.o0000Ooo.equals(string2)) {
                    return UUID.nameUUIDFromBytes("bcore-adid:".concat(string2).getBytes(UTF8)).toString();
                }
            } catch (Throwable th2) {
                th2.toString();
            }
        }
        return UUID.randomUUID().toString();
    }

    private static void writeFile(File file, String str) {
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.isDirectory()) {
            parentFile.mkdirs();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(str.getBytes(UTF8));
            fileOutputStream.flush();
        } finally {
            try {
                fileOutputStream.close();
            } catch (Throwable unused) {
            }
        }
    }
}
