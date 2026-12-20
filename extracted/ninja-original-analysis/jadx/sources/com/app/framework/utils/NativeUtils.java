package com.app.framework.utils;

import android.os.Build;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public class NativeUtils {
    public static final String TAG = "VirtualM";

    public static void copyNativeLib(File file, File file2) {
        System.currentTimeMillis();
        if (!file2.exists()) {
            file2.mkdirs();
        }
        try {
            ZipFile zipFile = new ZipFile(file.getAbsolutePath());
            try {
                if (findAndCopyNativeLib(zipFile, Build.CPU_ABI, file2)) {
                    zipFile.close();
                    System.currentTimeMillis();
                    return;
                } else {
                    findAndCopyNativeLib(zipFile, "armeabi", file2);
                    zipFile.close();
                    System.currentTimeMillis();
                    return;
                }
            } catch (Throwable th) {
                try {
                    zipFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            System.currentTimeMillis();
            throw th3;
        }
        System.currentTimeMillis();
        throw th3;
    }

    private static void copySo(byte[] bArr, InputStream inputStream, OutputStream outputStream) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream);
        while (true) {
            int i = bufferedInputStream.read(bArr);
            if (i <= 0) {
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                outputStream.close();
                bufferedInputStream.close();
                inputStream.close();
                return;
            }
            bufferedOutputStream.write(bArr, 0, i);
        }
    }

    private static boolean findAndCopyNativeLib(ZipFile zipFile, String str, File file) throws IOException {
        String str2 = "lib/" + str + "/";
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        boolean z = false;
        byte[] bArr = null;
        boolean z2 = false;
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            String name = zipEntryNextElement.getName();
            if (z || name.startsWith("lib/")) {
                if (name.endsWith(".so") && name.startsWith(str2)) {
                    if (bArr == null) {
                        bArr = new byte[8192];
                        z2 = true;
                    }
                    File file2 = new File(file, name.substring(name.lastIndexOf(47) + 1));
                    if (!file2.exists() || file2.length() != zipEntryNextElement.getSize()) {
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        zipEntryNextElement.getName();
                        copySo(bArr, zipFile.getInputStream(zipEntryNextElement), fileOutputStream);
                    }
                }
                z = true;
            }
        }
        if (z) {
            return z2;
        }
        return true;
    }
}
