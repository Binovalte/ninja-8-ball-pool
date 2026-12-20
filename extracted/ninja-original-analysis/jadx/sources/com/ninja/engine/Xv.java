package com.ninja.engine;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class Xv implements Closeable {
    public static final byte OooOo = 13;
    public static final byte OooOoO0 = 10;
    public final InputStream OooOOoo;
    public byte[] OooOo0;
    public final Charset OooOo00;
    public int OooOo0O;
    public int OooOo0o;

    public class OooO00o extends ByteArrayOutputStream {
        public OooO00o(int i) {
            super(i);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i = ((ByteArrayOutputStream) this).count;
            if (i > 0 && ((ByteArrayOutputStream) this).buf[i - 1] == 13) {
                i--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i, Xv.this.OooOo00.name());
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError(e);
            }
        }
    }

    public Xv(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(C1607fF.OooO00o)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.OooOOoo = inputStream;
        this.OooOo00 = charset;
        this.OooOo0 = new byte[i];
    }

    public final void OooO0O0() throws IOException {
        InputStream inputStream = this.OooOOoo;
        byte[] bArr = this.OooOo0;
        int i = inputStream.read(bArr, 0, bArr.length);
        if (i == -1) {
            throw new EOFException();
        }
        this.OooOo0O = 0;
        this.OooOo0o = i;
    }

    public boolean OooO0OO() {
        return this.OooOo0o == -1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    public String OooO0Oo() throws IOException {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.OooOOoo) {
            try {
                if (this.OooOo0 == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.OooOo0O >= this.OooOo0o) {
                    OooO0O0();
                }
                for (int i3 = this.OooOo0O; i3 != this.OooOo0o; i3++) {
                    byte[] bArr2 = this.OooOo0;
                    if (bArr2[i3] == 10) {
                        int i4 = this.OooOo0O;
                        if (i3 != i4) {
                            i2 = i3 - 1;
                            if (bArr2[i2] != 13) {
                                i2 = i3;
                            }
                        } else {
                            i2 = i3;
                        }
                        String str = new String(bArr2, i4, i2 - i4, this.OooOo00.name());
                        this.OooOo0O = i3 + 1;
                        return str;
                    }
                }
                OooO00o oooO00o = new OooO00o((this.OooOo0o - this.OooOo0O) + 80);
                loop1: while (true) {
                    byte[] bArr3 = this.OooOo0;
                    int i5 = this.OooOo0O;
                    oooO00o.write(bArr3, i5, this.OooOo0o - i5);
                    this.OooOo0o = -1;
                    OooO0O0();
                    i = this.OooOo0O;
                    while (i != this.OooOo0o) {
                        bArr = this.OooOo0;
                        if (bArr[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                int i6 = this.OooOo0O;
                if (i != i6) {
                    oooO00o.write(bArr, i6, i - i6);
                }
                this.OooOo0O = i + 1;
                return oooO00o.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.OooOOoo) {
            try {
                if (this.OooOo0 != null) {
                    this.OooOo0 = null;
                    this.OooOOoo.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Xv(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }
}
