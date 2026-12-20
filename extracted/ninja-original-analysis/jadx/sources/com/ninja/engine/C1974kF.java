package com.ninja.engine;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.ninja.engine.kF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1974kF {
    public static final String OooO00o = "Utils";

    public static int OooO00o(int i, int i2, int i3, int i4) {
        int iMin = Math.min(i2 / i4, i / i3);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable(OooO00o, 2) && iMax > 1) {
            StringBuilder sb = new StringBuilder();
            sb.append("Downsampling WEBP, sampleSize: ");
            sb.append(iMax);
            sb.append(", target dimens: [");
            sb.append(i3);
            sb.append("x");
            sb.append(i4);
            sb.append("], actual dimens: [");
            sb.append(i);
            sb.append("x");
            sb.append(i2);
            sb.append("]");
        }
        return iMax;
    }

    public static byte[] OooO0O0(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (IOException unused) {
            Log.isLoggable(OooO00o, 5);
            return null;
        }
    }
}
