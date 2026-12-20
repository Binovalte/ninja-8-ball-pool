package com.ninja.engine;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.ninja.engine.fl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1634fl extends FilterInputStream {
    public volatile byte[] OooOOoo;
    public final InterfaceC2573o00oooOO OooOo;
    public int OooOo0;
    public int OooOo00;
    public int OooOo0O;
    public int OooOo0o;

    /* JADX INFO: renamed from: com.ninja.engine.fl$OooO00o */
    public static class OooO00o extends IOException {
        public static final long OooOOoo = -4338378848813561757L;

        public OooO00o(String str) {
            super(str);
        }
    }

    public C1634fl(@InterfaceC1485da InputStream inputStream, @InterfaceC1485da InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
        this(inputStream, interfaceC2573o00oooOO, 65536);
    }

    public static IOException OooO0Oo() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    public final int OooO00o(InputStream inputStream, byte[] bArr) throws IOException {
        int i = this.OooOo0O;
        if (i != -1) {
            int i2 = this.OooOo0o - i;
            int i3 = this.OooOo0;
            if (i2 < i3) {
                if (i == 0 && i3 > bArr.length && this.OooOo00 == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i3) {
                        i3 = length;
                    }
                    byte[] bArr2 = (byte[]) this.OooOo.OooO0o(i3, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.OooOOoo = bArr2;
                    this.OooOo.OooO0Oo(bArr);
                    bArr = bArr2;
                } else if (i > 0) {
                    System.arraycopy(bArr, i, bArr, 0, bArr.length - i);
                }
                int i4 = this.OooOo0o - this.OooOo0O;
                this.OooOo0o = i4;
                this.OooOo0O = 0;
                this.OooOo00 = 0;
                int i5 = inputStream.read(bArr, i4, bArr.length - i4);
                int i6 = this.OooOo0o;
                if (i5 > 0) {
                    i6 += i5;
                }
                this.OooOo00 = i6;
                return i5;
            }
        }
        int i7 = inputStream.read(bArr);
        if (i7 > 0) {
            this.OooOo0O = -1;
            this.OooOo0o = 0;
            this.OooOo00 = i7;
        }
        return i7;
    }

    public synchronized void OooO0O0() {
        this.OooOo0 = this.OooOOoo.length;
    }

    public synchronized void OooO0OO() {
        if (this.OooOOoo != null) {
            this.OooOo.OooO0Oo(this.OooOOoo);
            this.OooOOoo = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.OooOOoo == null || inputStream == null) {
            throw OooO0Oo();
        }
        return (this.OooOo00 - this.OooOo0o) + inputStream.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.OooOOoo != null) {
            this.OooOo.OooO0Oo(this.OooOOoo);
            this.OooOOoo = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        this.OooOo0 = Math.max(this.OooOo0, i);
        this.OooOo0O = this.OooOo0o;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        byte[] bArr = this.OooOOoo;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            throw OooO0Oo();
        }
        if (this.OooOo0o >= this.OooOo00 && OooO00o(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.OooOOoo && (bArr = this.OooOOoo) == null) {
            throw OooO0Oo();
        }
        int i = this.OooOo00;
        int i2 = this.OooOo0o;
        if (i - i2 <= 0) {
            return -1;
        }
        this.OooOo0o = i2 + 1;
        return bArr[i2] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        if (this.OooOOoo == null) {
            throw new IOException("Stream is closed");
        }
        int i = this.OooOo0O;
        if (-1 == i) {
            throw new OooO00o("Mark has been invalidated, pos: " + this.OooOo0o + " markLimit: " + this.OooOo0);
        }
        this.OooOo0o = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) throws IOException {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.OooOOoo;
        if (bArr == null) {
            throw OooO0Oo();
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw OooO0Oo();
        }
        int i = this.OooOo00;
        int i2 = this.OooOo0o;
        if (i - i2 >= j) {
            this.OooOo0o = (int) (((long) i2) + j);
            return j;
        }
        long j2 = ((long) i) - ((long) i2);
        this.OooOo0o = i;
        if (this.OooOo0O == -1 || j > this.OooOo0) {
            long jSkip = inputStream.skip(j - j2);
            if (jSkip > 0) {
                this.OooOo0O = -1;
            }
            return j2 + jSkip;
        }
        if (OooO00o(inputStream, bArr) == -1) {
            return j2;
        }
        int i3 = this.OooOo00;
        int i4 = this.OooOo0o;
        if (i3 - i4 >= j - j2) {
            this.OooOo0o = (int) ((((long) i4) + j) - j2);
            return j;
        }
        long j3 = (j2 + ((long) i3)) - ((long) i4);
        this.OooOo0o = i3;
        return j3;
    }

    @PH
    public C1634fl(@InterfaceC1485da InputStream inputStream, @InterfaceC1485da InterfaceC2573o00oooOO interfaceC2573o00oooOO, int i) {
        super(inputStream);
        this.OooOo0O = -1;
        this.OooOo = interfaceC2573o00oooOO;
        this.OooOOoo = (byte[]) interfaceC2573o00oooOO.OooO0o(i, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(@InterfaceC1485da byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int i4;
        byte[] bArr2 = this.OooOOoo;
        if (bArr2 == null) {
            throw OooO0Oo();
        }
        if (i2 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw OooO0Oo();
        }
        int i5 = this.OooOo0o;
        int i6 = this.OooOo00;
        if (i5 < i6) {
            int i7 = i6 - i5 >= i2 ? i2 : i6 - i5;
            System.arraycopy(bArr2, i5, bArr, i, i7);
            this.OooOo0o += i7;
            if (i7 == i2 || inputStream.available() == 0) {
                return i7;
            }
            i += i7;
            i3 = i2 - i7;
        } else {
            i3 = i2;
        }
        while (true) {
            if (this.OooOo0O == -1 && i3 >= bArr2.length) {
                i4 = inputStream.read(bArr, i, i3);
                if (i4 == -1) {
                    return i3 != i2 ? i2 - i3 : -1;
                }
            } else {
                if (OooO00o(inputStream, bArr2) == -1) {
                    return i3 != i2 ? i2 - i3 : -1;
                }
                if (bArr2 != this.OooOOoo && (bArr2 = this.OooOOoo) == null) {
                    throw OooO0Oo();
                }
                int i8 = this.OooOo00;
                int i9 = this.OooOo0o;
                i4 = i8 - i9 >= i3 ? i3 : i8 - i9;
                System.arraycopy(bArr2, i9, bArr, i, i4);
                this.OooOo0o += i4;
            }
            i3 -= i4;
            if (i3 == 0) {
                return i2;
            }
            if (inputStream.available() == 0) {
                return i2 - i3;
            }
            i += i4;
        }
    }
}
