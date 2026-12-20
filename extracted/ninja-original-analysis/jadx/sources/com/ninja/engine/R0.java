package com.ninja.engine;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class R0 extends FilterInputStream {
    public static final int OooOo0 = -1;
    public static final int OooOo00 = Integer.MIN_VALUE;
    public int OooOOoo;

    public R0(@InterfaceC1485da InputStream inputStream) {
        super(inputStream);
        this.OooOOoo = Integer.MIN_VALUE;
    }

    public final long OooO00o(long j) {
        int i = this.OooOOoo;
        if (i == 0) {
            return -1L;
        }
        return (i == Integer.MIN_VALUE || j <= ((long) i)) ? j : i;
    }

    public final void OooO0O0(long j) {
        int i = this.OooOOoo;
        if (i == Integer.MIN_VALUE || j == -1) {
            return;
        }
        this.OooOOoo = (int) (((long) i) - j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        int i = this.OooOOoo;
        return i == Integer.MIN_VALUE ? super.available() : Math.min(i, super.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        super.mark(i);
        this.OooOOoo = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (OooO00o(1L) == -1) {
            return -1;
        }
        int i = super.read();
        OooO0O0(1L);
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        super.reset();
        this.OooOOoo = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long jOooO00o = OooO00o(j);
        if (jOooO00o == -1) {
            return 0L;
        }
        long jSkip = super.skip(jOooO00o);
        OooO0O0(jSkip);
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(@InterfaceC1485da byte[] bArr, int i, int i2) throws IOException {
        int iOooO00o = (int) OooO00o(i2);
        if (iOooO00o == -1) {
            return -1;
        }
        int i3 = super.read(bArr, i, iOooO00o);
        OooO0O0(i3);
        return i3;
    }
}
