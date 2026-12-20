package com.app.framework.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
public class JarUtils {
    private static final String TAG = "JarUtils";

    public static String calculateFileHash(File file) {
        int i;
        if (file != null && file.exists()) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[8192];
                while (true) {
                    int i2 = fileInputStream.read(bArr);
                    if (i2 == -1) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i2);
                }
                fileInputStream.close();
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    String hexString = Integer.toHexString(b & 255);
                    if (hexString.length() == 1) {
                        sb.append('0');
                    }
                    sb.append(hexString);
                }
                return sb.toString();
            } catch (IOException | NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    public static void copyFileWithProgress(InputStream inputStream, File file, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        File fileCreateTempFile;
        if (inputStream == null) {
            throw new IOException("Input stream is null");
        }
        if (file == null) {
            throw new IOException("Target file is null");
        }
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create target directory: " + parentFile);
        }
        try {
            try {
                fileCreateTempFile = File.createTempFile(file.getName(), ".tmp", parentFile);
                try {
                    fileOutputStream = new FileOutputStream(fileCreateTempFile);
                    try {
                        byte[] bArr = new byte[8192];
                        long j = 0;
                        loop0: while (true) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            while (true) {
                                int i = inputStream.read(bArr);
                                if (i == -1) {
                                    break loop0;
                                }
                                fileOutputStream.write(bArr, 0, i);
                                j += (long) i;
                                if (j % 102400 != 0 || System.currentTimeMillis() - jCurrentTimeMillis <= 1000) {
                                }
                            }
                        }
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        if (fileCreateTempFile.renameTo(file)) {
                            return;
                        }
                        throw new IOException("Failed to move temporary file to target: " + file);
                    } catch (IOException e) {
                        e = e;
                    } catch (Throwable th) {
                        th = th;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException e2) {
                    e = e2;
                }
            } catch (IOException e3) {
                e = e3;
                fileCreateTempFile = null;
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
        if (fileCreateTempFile != null && fileCreateTempFile.exists() && !fileCreateTempFile.delete()) {
            fileCreateTempFile.toString();
        }
        throw e;
    }

    public static boolean createDirectory(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isDirectory();
        }
        if (!file.mkdirs()) {
            return false;
        }
        file.setReadable(true, true);
        file.setWritable(true, true);
        return true;
    }

    public static String getJarInfo(File file) {
        if (file == null || !file.exists()) {
            return "File not found";
        }
        StringBuilder sb = new StringBuilder("Size: ");
        sb.append(file.length());
        sb.append(" bytes, ");
        sb.append(verifyJarFile(file) ? "Valid JAR" : "Invalid JAR");
        String strCalculateFileHash = calculateFileHash(file);
        if (strCalculateFileHash != null) {
            sb.append(", Hash: ");
            sb.append(strCalculateFileHash.substring(0, Math.min(16, strCalculateFileHash.length())));
        }
        return sb.toString();
    }

    public static int getOptimalBufferSize() {
        long jMaxMemory = Runtime.getRuntime().maxMemory();
        if (jMaxMemory > 536870912) {
            return 32768;
        }
        return jMaxMemory > 268435456 ? 16384 : 8192;
    }

    public static boolean safeDelete(File file) {
        if (file == null || !file.exists()) {
            return true;
        }
        int i = 0;
        while (i < 3) {
            if (file.delete()) {
                return true;
            }
            i++;
            if (i < 3) {
                try {
                    Thread.sleep(i * 100);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        file.toString();
        return false;
    }

    public static boolean verifyJarFile(File file) {
        if (file == null || !file.exists() || file.length() == 0) {
            return false;
        }
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(file));
            int i = 0;
            while (zipInputStream.getNextEntry() != null && (i = i + 1) <= 10) {
                try {
                    zipInputStream.closeEntry();
                } catch (Throwable th) {
                    try {
                        zipInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            boolean z = i > 0;
            zipInputStream.close();
            return z;
        } catch (IOException unused) {
            file.getName();
            return false;
        }
    }
}
