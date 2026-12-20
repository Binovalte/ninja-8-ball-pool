package com.ninja.engine;

import android.text.TextUtils;
import android.util.Log;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.ninja.engine.oO0O00oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3272oO0O00oo extends FilterInputStream {
    public static final String OooOo0 = "ContentLengthStream";
    public static final int OooOo0O = -1;
    public final long OooOOoo;
    public int OooOo00;

    public C3272oO0O00oo(@InterfaceC1485da InputStream inputStream, long j) {
        super(inputStream);
        this.OooOOoo = j;
    }

    @InterfaceC1485da
    public static InputStream OooO0O0(@InterfaceC1485da InputStream inputStream, long j) {
        return new C3272oO0O00oo(inputStream, j);
    }

    @InterfaceC1485da
    public static InputStream OooO0OO(@InterfaceC1485da InputStream inputStream, @InterfaceC0711Ka String str) {
        return OooO0O0(inputStream, OooO0Oo(str));
    }

    public static int OooO0Oo(@InterfaceC0711Ka String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                if (Log.isLoggable(OooOo0, 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("failed to parse content length header: ");
                    sb.append(str);
                }
            }
        }
        return -1;
    }

    public final int OooO00o(int i) throws IOException {
        if (i >= 0) {
            this.OooOo00 += i;
        } else if (this.OooOOoo - ((long) this.OooOo00) > 0) {
            throw new IOException("Failed to read all expected data, expected: " + this.OooOOoo + ", but read: " + this.OooOo00);
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        return (int) Math.max(this.OooOOoo - ((long) this.OooOo00), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        int i;
        i = super.read();
        OooO00o(i >= 0 ? 1 : -1);
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) throws IOException {
        return OooO00o(super.read(bArr, i, i2));
    }
}
