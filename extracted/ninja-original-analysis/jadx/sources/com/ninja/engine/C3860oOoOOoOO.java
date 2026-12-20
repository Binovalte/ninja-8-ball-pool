package com.ninja.engine;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.ninja.engine.oOoOOoOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3860oOoOOoOO extends FilterInputStream {
    public static final int OooOo;
    public static final int OooOo0 = 2;
    public static final byte[] OooOo0O;
    public static final int OooOo0o;
    public final byte OooOOoo;
    public int OooOo00;

    static {
        byte[] bArr = {-1, C3854oOoOOo0o.o0O0o0o0, 0, C3173oO000o00.OooO0o.OooO0o, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        OooOo0O = bArr;
        int length = bArr.length;
        OooOo0o = length;
        OooOo = length + 2;
    }

    public C3860oOoOOoOO(InputStream inputStream, int i) {
        super(inputStream);
        if (i >= -1 && i <= 8) {
            this.OooOOoo = (byte) i;
            return;
        }
        throw new IllegalArgumentException("Cannot add invalid orientation: " + i);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i;
        int i2;
        int i3 = this.OooOo00;
        if (i3 < 2 || i3 > (i2 = OooOo)) {
            i = super.read();
        } else {
            i = i3 == i2 ? this.OooOOoo : OooOo0O[i3 - 2] & 255;
        }
        if (i != -1) {
            this.OooOo00++;
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long jSkip = super.skip(j);
        if (jSkip > 0) {
            this.OooOo00 = (int) (((long) this.OooOo00) + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(@InterfaceC1485da byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int i4 = this.OooOo00;
        int i5 = OooOo;
        if (i4 > i5) {
            i3 = super.read(bArr, i, i2);
        } else if (i4 == i5) {
            bArr[i] = this.OooOOoo;
            i3 = 1;
        } else if (i4 < 2) {
            i3 = super.read(bArr, i, 2 - i4);
        } else {
            int iMin = Math.min(i5 - i4, i2);
            System.arraycopy(OooOo0O, this.OooOo00 - 2, bArr, i, iMin);
            i3 = iMin;
        }
        if (i3 > 0) {
            this.OooOo00 += i3;
        }
        return i3;
    }
}
