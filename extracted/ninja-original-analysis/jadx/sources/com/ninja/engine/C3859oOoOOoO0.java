package com.ninja.engine;

import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.system.ErrnoException;
import java.io.Closeable;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.ninja.engine.oOoOOoO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3859oOoOOoO0 {
    public static final String OooO00o = "ExifInterfaceUtils";

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOoO0$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        @InterfaceC3578oOOO0o0
        public static void OooO00o(FileDescriptor fileDescriptor) throws ErrnoException {
            android.system.Os.close(fileDescriptor);
        }

        @InterfaceC3578oOOO0o0
        public static FileDescriptor OooO0O0(FileDescriptor fileDescriptor) throws ErrnoException {
            return android.system.Os.dup(fileDescriptor);
        }

        @InterfaceC3578oOOO0o0
        public static long OooO0OO(FileDescriptor fileDescriptor, long j, int i) throws ErrnoException {
            return android.system.Os.lseek(fileDescriptor, j, i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOoO0$OooO0O0 */
    @InterfaceC1300am(23)
    public static class OooO0O0 {
        @InterfaceC3578oOOO0o0
        public static void OooO00o(MediaMetadataRetriever mediaMetadataRetriever, MediaDataSource mediaDataSource) {
            mediaMetadataRetriever.setDataSource(mediaDataSource);
        }
    }

    public static String OooO00o(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
        }
        return sb.toString();
    }

    public static void OooO0O0(FileDescriptor fileDescriptor) {
        try {
            OooO00o.OooO00o(fileDescriptor);
        } catch (Exception unused) {
        }
    }

    public static void OooO0OO(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static long[] OooO0Oo(Object obj) {
        if (!(obj instanceof int[])) {
            if (obj instanceof long[]) {
                return (long[]) obj;
            }
            return null;
        }
        int[] iArr = (int[]) obj;
        long[] jArr = new long[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            jArr[i] = iArr[i];
        }
        return jArr;
    }

    public static void OooO0o(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        byte[] bArr = new byte[8192];
        while (i > 0) {
            int iMin = Math.min(i, 8192);
            int i2 = inputStream.read(bArr, 0, iMin);
            if (i2 != iMin) {
                throw new IOException("Failed to copy the given amount of bytes from the inputstream to the output stream.");
            }
            i -= i2;
            outputStream.write(bArr, 0, i2);
        }
    }

    public static int OooO0o0(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        int i = 0;
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 == -1) {
                return i;
            }
            i += i2;
            outputStream.write(bArr, 0, i2);
        }
    }

    public static long OooO0oO(String str) {
        try {
            int iMin = Math.min(str.length(), 3);
            long j = Long.parseLong(str.substring(0, iMin));
            while (iMin < 3) {
                j *= 10;
                iMin++;
            }
            return j;
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    public static boolean OooO0oo(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null || bArr.length < bArr2.length) {
            return false;
        }
        for (int i = 0; i < bArr2.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }
}
