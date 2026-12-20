package com.app.framework.utils.compat;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.app.framework.BlackBoxCore;
import com.app.framework.entity.pm.InstalledModule;
import com.app.framework.utils.CloseUtils;
import com.app.framework.utils.ShellUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public class XposedParserCompat {
    private static String getInputStreamContent(InputStream inputStream) throws Throwable {
        BufferedReader bufferedReader;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (!line.startsWith("#")) {
                            sb.append(line);
                            sb.append(ShellUtils.COMMAND_LINE_END);
                        }
                    } catch (Exception e) {
                        e = e;
                        bufferedReader2 = bufferedReader;
                        e.printStackTrace();
                        CloseUtils.close(bufferedReader2);
                    } catch (Throwable th) {
                        th = th;
                        CloseUtils.close(bufferedReader);
                        throw th;
                    }
                }
                CloseUtils.close(bufferedReader);
            } catch (Exception e2) {
                e = e2;
            }
            return sb.toString();
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = bufferedReader2;
        }
    }

    public static boolean isXPModule(String str) {
        try {
            return readMain(str) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static InstalledModule parseModule(ApplicationInfo applicationInfo) {
        try {
            PackageManager packageManager = BlackBoxCore.getPackageManager();
            InstalledModule installedModule = new InstalledModule();
            installedModule.packageName = applicationInfo.packageName;
            installedModule.enable = false;
            installedModule.desc = applicationInfo.metaData.getString("xposeddescription");
            installedModule.name = applicationInfo.loadLabel(packageManager).toString();
            installedModule.main = readMain(applicationInfo.sourceDir);
            return installedModule;
        } catch (RuntimeException unused) {
            return null;
        }
    }

    private static String readMain(String str) throws Throwable {
        ZipFile zipFile;
        ZipFile zipFile2 = null;
        try {
            zipFile = new ZipFile(new File(str));
            try {
                ZipEntry entry = zipFile.getEntry("assets/xposed_init");
                if (entry == null) {
                    throw new RuntimeException();
                }
                String strTrim = getInputStreamContent(zipFile.getInputStream(entry)).trim();
                CloseUtils.close(zipFile);
                return strTrim;
            } catch (IOException e) {
                e = e;
                try {
                    e.printStackTrace();
                    CloseUtils.close(zipFile);
                    return null;
                } catch (Throwable th) {
                    th = th;
                    zipFile2 = zipFile;
                    zipFile = zipFile2;
                    CloseUtils.close(zipFile);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                CloseUtils.close(zipFile);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            zipFile = null;
        } catch (Throwable th3) {
            th = th3;
            zipFile = zipFile2;
            CloseUtils.close(zipFile);
            throw th;
        }
    }
}
