package com.ninja.engine;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: com.ninja.engine.oOo000O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3771oOo000O {
    public static final int OooO00o = 8;
    public static final int OooO0O0 = 1;
    public static final int OooO0OO = 2;
    public static final int OooO0Oo = 4;

    public static long OooO(@InterfaceC1485da InputStream inputStream) throws IOException {
        return OooO0oO(inputStream, 4);
    }

    public static int OooO00o(int i) {
        return ((i + 7) & (-8)) / 8;
    }

    public static byte[] OooO0O0(@InterfaceC1485da byte[] bArr) throws IOException {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    @InterfaceC1485da
    public static RuntimeException OooO0OO(@InterfaceC0711Ka String str) {
        return new IllegalStateException(str);
    }

    @InterfaceC1485da
    public static byte[] OooO0Oo(@InterfaceC1485da InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 < 0) {
                throw OooO0OO("Not enough bytes to read: " + i);
            }
            i2 += i3;
        }
        return bArr;
    }

    @InterfaceC1485da
    public static String OooO0o(InputStream inputStream, int i) throws IOException {
        return new String(OooO0Oo(inputStream, i), StandardCharsets.UTF_8);
    }

    @InterfaceC1485da
    public static byte[] OooO0o0(@InterfaceC1485da InputStream inputStream, int i, int i2) throws IOException {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i2];
            byte[] bArr2 = new byte[2048];
            int i3 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i3 < i) {
                int i4 = inputStream.read(bArr2);
                if (i4 < 0) {
                    throw OooO0OO("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i + " bytes");
                }
                inflater.setInput(bArr2, 0, i4);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i2 - iInflate);
                    i3 += i4;
                } catch (DataFormatException e) {
                    throw OooO0OO(e.getMessage());
                }
            }
            if (i3 == i) {
                if (!inflater.finished()) {
                    throw OooO0OO("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw OooO0OO("Didn't read enough bytes during decompression. expected=" + i + " actual=" + i3);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static long OooO0oO(@InterfaceC1485da InputStream inputStream, int i) throws IOException {
        byte[] bArrOooO0Oo = OooO0Oo(inputStream, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += ((long) (bArrOooO0Oo[i2] & 255)) << (i2 * 8);
        }
        return j;
    }

    public static int OooO0oo(@InterfaceC1485da InputStream inputStream) throws IOException {
        return (int) OooO0oO(inputStream, 2);
    }

    public static int OooOO0(@InterfaceC1485da InputStream inputStream) throws IOException {
        return (int) OooO0oO(inputStream, 1);
    }

    public static int OooOO0O(@InterfaceC1485da String str) {
        return str.getBytes(StandardCharsets.UTF_8).length;
    }

    public static void OooOO0o(@InterfaceC1485da InputStream inputStream, @InterfaceC1485da OutputStream outputStream, @InterfaceC0711Ka FileLock fileLock) throws IOException {
        if (fileLock == null || !fileLock.isValid()) {
            throw new IOException("Unable to acquire a lock on the underlying file channel.");
        }
        byte[] bArr = new byte[512];
        while (true) {
            int i = inputStream.read(bArr);
            if (i <= 0) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    public static void OooOOO(@InterfaceC1485da OutputStream outputStream, @InterfaceC1485da String str) throws IOException {
        outputStream.write(str.getBytes(StandardCharsets.UTF_8));
    }

    public static void OooOOO0(@InterfaceC1485da OutputStream outputStream, byte[] bArr) throws IOException {
        OooOOo0(outputStream, bArr.length);
        byte[] bArrOooO0O0 = OooO0O0(bArr);
        OooOOo0(outputStream, bArrOooO0O0.length);
        outputStream.write(bArrOooO0O0);
    }

    public static void OooOOOO(@InterfaceC1485da OutputStream outputStream, long j, int i) throws IOException {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((j >> (i2 * 8)) & 255);
        }
        outputStream.write(bArr);
    }

    public static void OooOOOo(@InterfaceC1485da OutputStream outputStream, int i) throws IOException {
        OooOOOO(outputStream, i, 2);
    }

    public static void OooOOo(@InterfaceC1485da OutputStream outputStream, int i) throws IOException {
        OooOOOO(outputStream, i, 1);
    }

    public static void OooOOo0(@InterfaceC1485da OutputStream outputStream, long j) throws IOException {
        OooOOOO(outputStream, j, 4);
    }
}
