package com.ninja.engine;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.ninja.engine.o0Oo0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2794o0Oo0Oo implements InterfaceC2799o0Oo0o0O, InterfaceC2798o0Oo0o00, Cloneable, ByteChannel {
    public static final byte[] OooOo0 = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    public static final int OooOo0O = 65533;

    @Nullable
    public C0481Bp OooOOoo;
    public long OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.o0Oo0Oo$OooO00o */
    public class OooO00o extends OutputStream {
        public OooO00o() {
        }

        public String toString() {
            return C2794o0Oo0Oo.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            C2794o0Oo0Oo.this.Oooo00o((byte) i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            C2794o0Oo0Oo.this.OooO(bArr, i, i2);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0Oo0Oo$OooO0O0 */
    public class OooO0O0 extends InputStream {
        public OooO0O0() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(C2794o0Oo0Oo.this.OooOo00, 2147483647L);
        }

        @Override // java.io.InputStream
        public int read() {
            C2794o0Oo0Oo c2794o0Oo0Oo = C2794o0Oo0Oo.this;
            if (c2794o0Oo0Oo.OooOo00 > 0) {
                return c2794o0Oo0Oo.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return C2794o0Oo0Oo.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            return C2794o0Oo0Oo.this.read(bArr, i, i2);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0Oo0Oo$OooO0OO */
    public static final class OooO0OO implements Closeable {
        public C2794o0Oo0Oo OooOOoo;
        public C0481Bp OooOo0;
        public boolean OooOo00;
        public byte[] OooOo0o;
        public long OooOo0O = -1;
        public int OooOo = -1;
        public int OooOoO0 = -1;

        public final long OooO00o(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("minByteCount <= 0: " + i);
            }
            if (i > 8192) {
                throw new IllegalArgumentException("minByteCount > Segment.SIZE: " + i);
            }
            C2794o0Oo0Oo c2794o0Oo0Oo = this.OooOOoo;
            if (c2794o0Oo0Oo == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.OooOo00) {
                throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
            }
            long j = c2794o0Oo0Oo.OooOo00;
            C0481Bp c0481BpO0000OOo = c2794o0Oo0Oo.o0000OOo(i);
            int i2 = 8192 - c0481BpO0000OOo.OooO0OO;
            c0481BpO0000OOo.OooO0OO = 8192;
            long j2 = i2;
            this.OooOOoo.OooOo00 = j + j2;
            this.OooOo0 = c0481BpO0000OOo;
            this.OooOo0O = j;
            this.OooOo0o = c0481BpO0000OOo.OooO00o;
            this.OooOo = 8192 - i2;
            this.OooOoO0 = 8192;
            return j2;
        }

        public final int OooO0O0() {
            long j = this.OooOo0O;
            if (j != this.OooOOoo.OooOo00) {
                return OooO0Oo(j == -1 ? 0L : j + ((long) (this.OooOoO0 - this.OooOo)));
            }
            throw new IllegalStateException();
        }

        public final long OooO0OO(long j) {
            C2794o0Oo0Oo c2794o0Oo0Oo = this.OooOOoo;
            if (c2794o0Oo0Oo == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.OooOo00) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            long j2 = c2794o0Oo0Oo.OooOo00;
            if (j <= j2) {
                if (j < 0) {
                    throw new IllegalArgumentException("newSize < 0: " + j);
                }
                long j3 = j2 - j;
                while (j3 > 0) {
                    C2794o0Oo0Oo c2794o0Oo0Oo2 = this.OooOOoo;
                    C0481Bp c0481Bp = c2794o0Oo0Oo2.OooOOoo.OooO0oO;
                    int i = c0481Bp.OooO0OO;
                    long j4 = i - c0481Bp.OooO0O0;
                    if (j4 > j3) {
                        c0481Bp.OooO0OO = (int) (((long) i) - j3);
                        break;
                    }
                    c2794o0Oo0Oo2.OooOOoo = c0481Bp.OooO0O0();
                    C0560Ep.OooO00o(c0481Bp);
                    j3 -= j4;
                }
                this.OooOo0 = null;
                this.OooOo0O = j;
                this.OooOo0o = null;
                this.OooOo = -1;
                this.OooOoO0 = -1;
            } else if (j > j2) {
                long j5 = j - j2;
                boolean z = true;
                while (j5 > 0) {
                    C0481Bp c0481BpO0000OOo = this.OooOOoo.o0000OOo(1);
                    int iMin = (int) Math.min(j5, 8192 - c0481BpO0000OOo.OooO0OO);
                    int i2 = c0481BpO0000OOo.OooO0OO + iMin;
                    c0481BpO0000OOo.OooO0OO = i2;
                    j5 -= (long) iMin;
                    if (z) {
                        this.OooOo0 = c0481BpO0000OOo;
                        this.OooOo0O = j2;
                        this.OooOo0o = c0481BpO0000OOo.OooO00o;
                        this.OooOo = i2 - iMin;
                        this.OooOoO0 = i2;
                        z = false;
                    }
                }
            }
            this.OooOOoo.OooOo00 = j;
            return j2;
        }

        public final int OooO0Oo(long j) {
            if (j >= -1) {
                C2794o0Oo0Oo c2794o0Oo0Oo = this.OooOOoo;
                long j2 = c2794o0Oo0Oo.OooOo00;
                if (j <= j2) {
                    if (j == -1 || j == j2) {
                        this.OooOo0 = null;
                        this.OooOo0O = j;
                        this.OooOo0o = null;
                        this.OooOo = -1;
                        this.OooOoO0 = -1;
                        return -1;
                    }
                    C0481Bp c0481Bp = c2794o0Oo0Oo.OooOOoo;
                    C0481Bp c0481BpOooO0OO = this.OooOo0;
                    long j3 = 0;
                    if (c0481BpOooO0OO != null) {
                        long j4 = this.OooOo0O - ((long) (this.OooOo - c0481BpOooO0OO.OooO0O0));
                        if (j4 > j) {
                            j2 = j4;
                            c0481BpOooO0OO = c0481Bp;
                            c0481Bp = c0481BpOooO0OO;
                        } else {
                            j3 = j4;
                        }
                    } else {
                        c0481BpOooO0OO = c0481Bp;
                    }
                    if (j2 - j > j - j3) {
                        while (true) {
                            int i = c0481BpOooO0OO.OooO0OO;
                            int i2 = c0481BpOooO0OO.OooO0O0;
                            if (j < ((long) (i - i2)) + j3) {
                                break;
                            }
                            j3 += (long) (i - i2);
                            c0481BpOooO0OO = c0481BpOooO0OO.OooO0o;
                        }
                    } else {
                        while (j2 > j) {
                            c0481Bp = c0481Bp.OooO0oO;
                            j2 -= (long) (c0481Bp.OooO0OO - c0481Bp.OooO0O0);
                        }
                        c0481BpOooO0OO = c0481Bp;
                        j3 = j2;
                    }
                    if (this.OooOo00 && c0481BpOooO0OO.OooO0Oo) {
                        C0481Bp c0481BpOooO0o = c0481BpOooO0OO.OooO0o();
                        C2794o0Oo0Oo c2794o0Oo0Oo2 = this.OooOOoo;
                        if (c2794o0Oo0Oo2.OooOOoo == c0481BpOooO0OO) {
                            c2794o0Oo0Oo2.OooOOoo = c0481BpOooO0o;
                        }
                        c0481BpOooO0OO = c0481BpOooO0OO.OooO0OO(c0481BpOooO0o);
                        c0481BpOooO0OO.OooO0oO.OooO0O0();
                    }
                    this.OooOo0 = c0481BpOooO0OO;
                    this.OooOo0O = j;
                    this.OooOo0o = c0481BpOooO0OO.OooO00o;
                    int i3 = c0481BpOooO0OO.OooO0O0 + ((int) (j - j3));
                    this.OooOo = i3;
                    int i4 = c0481BpOooO0OO.OooO0OO;
                    this.OooOoO0 = i4;
                    return i4 - i3;
                }
            }
            throw new ArrayIndexOutOfBoundsException(String.format("offset=%s > size=%s", Long.valueOf(j), Long.valueOf(this.OooOOoo.OooOo00)));
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.OooOOoo == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.OooOOoo = null;
            this.OooOo0 = null;
            this.OooOo0O = -1L;
            this.OooOo0o = null;
            this.OooOo = -1;
            this.OooOoO0 = -1;
        }
    }

    public final void OooO0OO() {
        try {
            skip(this.OooOo00);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public C2794o0Oo0Oo clone() {
        C2794o0Oo0Oo c2794o0Oo0Oo = new C2794o0Oo0Oo();
        if (this.OooOo00 == 0) {
            return c2794o0Oo0Oo;
        }
        C0481Bp c0481BpOooO0Oo = this.OooOOoo.OooO0Oo();
        c2794o0Oo0Oo.OooOOoo = c0481BpOooO0Oo;
        c0481BpOooO0Oo.OooO0oO = c0481BpOooO0Oo;
        c0481BpOooO0Oo.OooO0o = c0481BpOooO0Oo;
        C0481Bp c0481Bp = this.OooOOoo;
        while (true) {
            c0481Bp = c0481Bp.OooO0o;
            if (c0481Bp == this.OooOOoo) {
                c2794o0Oo0Oo.OooOo00 = this.OooOo00;
                return c2794o0Oo0Oo;
            }
            c2794o0Oo0Oo.OooOOoo.OooO0oO.OooO0OO(c0481Bp.OooO0Oo());
        }
    }

    public final long OooO0o0() {
        long j = this.OooOo00;
        if (j == 0) {
            return 0L;
        }
        C0481Bp c0481Bp = this.OooOOoo.OooO0oO;
        int i = c0481Bp.OooO0OO;
        return (i >= 8192 || !c0481Bp.OooO0o0) ? j : j - ((long) (i - c0481Bp.OooO0O0));
    }

    @Override // com.ninja.engine.InterfaceC1509du
    public Iz OooO0oO() {
        return Iz.OooO0Oo;
    }

    public final C2794o0Oo0Oo OooOO0(C2794o0Oo0Oo c2794o0Oo0Oo, long j, long j2) {
        if (c2794o0Oo0Oo == null) {
            throw new IllegalArgumentException("out == null");
        }
        C1539eF.OooO0O0(this.OooOo00, j, j2);
        if (j2 == 0) {
            return this;
        }
        c2794o0Oo0Oo.OooOo00 += j2;
        C0481Bp c0481Bp = this.OooOOoo;
        while (true) {
            int i = c0481Bp.OooO0OO;
            int i2 = c0481Bp.OooO0O0;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            c0481Bp = c0481Bp.OooO0o;
        }
        while (j2 > 0) {
            C0481Bp c0481BpOooO0Oo = c0481Bp.OooO0Oo();
            int i3 = (int) (((long) c0481BpOooO0Oo.OooO0O0) + j);
            c0481BpOooO0Oo.OooO0O0 = i3;
            c0481BpOooO0Oo.OooO0OO = Math.min(i3 + ((int) j2), c0481BpOooO0Oo.OooO0OO);
            C0481Bp c0481Bp2 = c2794o0Oo0Oo.OooOOoo;
            if (c0481Bp2 == null) {
                c0481BpOooO0Oo.OooO0oO = c0481BpOooO0Oo;
                c0481BpOooO0Oo.OooO0o = c0481BpOooO0Oo;
                c2794o0Oo0Oo.OooOOoo = c0481BpOooO0Oo;
            } else {
                c0481Bp2.OooO0oO.OooO0OO(c0481BpOooO0Oo);
            }
            j2 -= (long) (c0481BpOooO0Oo.OooO0OO - c0481BpOooO0Oo.OooO0O0);
            c0481Bp = c0481Bp.OooO0o;
            j = 0;
        }
        return this;
    }

    @Override // com.ninja.engine.InterfaceC5498xt
    public void OooOOO(C2794o0Oo0Oo c2794o0Oo0Oo, long j) {
        if (c2794o0Oo0Oo == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (c2794o0Oo0Oo == this) {
            throw new IllegalArgumentException("source == this");
        }
        C1539eF.OooO0O0(c2794o0Oo0Oo.OooOo00, 0L, j);
        while (j > 0) {
            C0481Bp c0481Bp = c2794o0Oo0Oo.OooOOoo;
            if (j < c0481Bp.OooO0OO - c0481Bp.OooO0O0) {
                C0481Bp c0481Bp2 = this.OooOOoo;
                C0481Bp c0481Bp3 = c0481Bp2 != null ? c0481Bp2.OooO0oO : null;
                if (c0481Bp3 != null && c0481Bp3.OooO0o0) {
                    if ((((long) c0481Bp3.OooO0OO) + j) - ((long) (c0481Bp3.OooO0Oo ? 0 : c0481Bp3.OooO0O0)) <= 8192) {
                        c0481Bp.OooO0oO(c0481Bp3, (int) j);
                        c2794o0Oo0Oo.OooOo00 -= j;
                        this.OooOo00 += j;
                        return;
                    }
                }
                c2794o0Oo0Oo.OooOOoo = c0481Bp.OooO0o0((int) j);
            }
            C0481Bp c0481Bp4 = c2794o0Oo0Oo.OooOOoo;
            long j2 = c0481Bp4.OooO0OO - c0481Bp4.OooO0O0;
            c2794o0Oo0Oo.OooOOoo = c0481Bp4.OooO0O0();
            C0481Bp c0481Bp5 = this.OooOOoo;
            if (c0481Bp5 == null) {
                this.OooOOoo = c0481Bp4;
                c0481Bp4.OooO0oO = c0481Bp4;
                c0481Bp4.OooO0o = c0481Bp4;
            } else {
                c0481Bp5.OooO0oO.OooO0OO(c0481Bp4).OooO00o();
            }
            c2794o0Oo0Oo.OooOo00 -= j2;
            this.OooOo00 += j2;
            j -= j2;
        }
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public boolean OooOOOO(long j, C2848o0Ooo00O c2848o0Ooo00O, int i, int i2) {
        if (j < 0 || i < 0 || i2 < 0 || this.OooOo00 - j < i2 || c2848o0Ooo00O.OoooO0() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (Oooo0OO(((long) i3) + j) != c2848o0Ooo00O.OooOOo(i + i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long OooOOOo(C2848o0Ooo00O c2848o0Ooo00O, long j) throws IOException {
        if (c2848o0Ooo00O.OoooO0() == 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long j2 = 0;
        if (j < 0) {
            throw new IllegalArgumentException("fromIndex < 0");
        }
        C0481Bp c0481Bp = this.OooOOoo;
        long j3 = -1;
        if (c0481Bp == null) {
            return -1L;
        }
        long j4 = this.OooOo00;
        if (j4 - j < j) {
            while (j4 > j) {
                c0481Bp = c0481Bp.OooO0oO;
                j4 -= (long) (c0481Bp.OooO0OO - c0481Bp.OooO0O0);
            }
        } else {
            while (true) {
                long j5 = ((long) (c0481Bp.OooO0OO - c0481Bp.OooO0O0)) + j2;
                if (j5 >= j) {
                    break;
                }
                c0481Bp = c0481Bp.OooO0o;
                j2 = j5;
            }
            j4 = j2;
        }
        byte bOooOOo = c2848o0Ooo00O.OooOOo(0);
        int iOoooO0 = c2848o0Ooo00O.OoooO0();
        long j6 = 1 + (this.OooOo00 - ((long) iOoooO0));
        long j7 = j;
        C0481Bp c0481Bp2 = c0481Bp;
        long j8 = j4;
        while (j8 < j6) {
            byte[] bArr = c0481Bp2.OooO00o;
            int iMin = (int) Math.min(c0481Bp2.OooO0OO, (((long) c0481Bp2.OooO0O0) + j6) - j8);
            int i = (int) ((((long) c0481Bp2.OooO0O0) + j7) - j8);
            while (i < iMin) {
                if (bArr[i] == bOooOOo) {
                    if (Ooooo0o(c0481Bp2, i + 1, c2848o0Ooo00O, 1, iOoooO0)) {
                        return ((long) (i - c0481Bp2.OooO0O0)) + j8;
                    }
                }
                i++;
                bArr = bArr;
            }
            j8 += (long) (c0481Bp2.OooO0OO - c0481Bp2.OooO0O0);
            c0481Bp2 = c0481Bp2.OooO0o;
            j7 = j8;
            j3 = -1;
        }
        return j3;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public String OooOOo0(long j) throws EOFException {
        return o00000(j, C1539eF.OooO00o);
    }

    public final C2794o0Oo0Oo OooOOoo(OutputStream outputStream) throws IOException {
        return OooOoOO(outputStream, 0L, this.OooOo00);
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public C2848o0Ooo00O OooOo00(long j) throws EOFException {
        return new C2848o0Ooo00O(o0O0O00(j));
    }

    public final C2794o0Oo0Oo OooOoOO(OutputStream outputStream, long j, long j2) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        C1539eF.OooO0O0(this.OooOo00, j, j2);
        if (j2 == 0) {
            return this;
        }
        C0481Bp c0481Bp = this.OooOOoo;
        while (true) {
            int i = c0481Bp.OooO0OO;
            int i2 = c0481Bp.OooO0O0;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            c0481Bp = c0481Bp.OooO0o;
        }
        while (j2 > 0) {
            int i3 = (int) (((long) c0481Bp.OooO0O0) + j);
            int iMin = (int) Math.min(c0481Bp.OooO0OO - i3, j2);
            outputStream.write(c0481Bp.OooO00o, i3, iMin);
            j2 -= (long) iMin;
            c0481Bp = c0481Bp.OooO0o;
            j = 0;
        }
        return this;
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public InterfaceC2798o0Oo0o00 OooOoo(InterfaceC1509du interfaceC1509du, long j) throws IOException {
        while (j > 0) {
            long jOooo0 = interfaceC1509du.Oooo0(this, j);
            if (jOooo0 == -1) {
                throw new EOFException();
            }
            j -= jOooo0;
        }
        return this;
    }

    public final C2848o0Ooo00O OooOoo0(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            C0481Bp c0481Bp = this.OooOOoo;
            if (c0481Bp != null) {
                byte[] bArr = c0481Bp.OooO00o;
                int i = c0481Bp.OooO0O0;
                messageDigest.update(bArr, i, c0481Bp.OooO0OO - i);
                C0481Bp c0481Bp2 = this.OooOOoo;
                while (true) {
                    c0481Bp2 = c0481Bp2.OooO0o;
                    if (c0481Bp2 == this.OooOOoo) {
                        break;
                    }
                    byte[] bArr2 = c0481Bp2.OooO00o;
                    int i2 = c0481Bp2.OooO0O0;
                    messageDigest.update(bArr2, i2, c0481Bp2.OooO0OO - i2);
                }
            }
            return C2848o0Ooo00O.Oooo0(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public byte[] OooOooO() {
        try {
            return o0O0O00(this.OooOo00);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    @Nullable
    public String Oooo() throws EOFException {
        long jO0000OO0 = o0000OO0((byte) 10);
        if (jO0000OO0 != -1) {
            return o00oO0O(jO0000OO0);
        }
        long j = this.OooOo00;
        if (j != 0) {
            return OooOOo0(j);
        }
        return null;
    }

    @Override // com.ninja.engine.InterfaceC1509du
    public long Oooo0(C2794o0Oo0Oo c2794o0Oo0Oo, long j) {
        if (c2794o0Oo0Oo == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        long j2 = this.OooOo00;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        c2794o0Oo0Oo.OooOOO(this, j);
        return j;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public boolean Oooo00O() {
        return this.OooOo00 == 0;
    }

    public final byte Oooo0OO(long j) {
        int i;
        C1539eF.OooO0O0(this.OooOo00, j, 1L);
        long j2 = this.OooOo00;
        if (j2 - j <= j) {
            long j3 = j - j2;
            C0481Bp c0481Bp = this.OooOOoo;
            do {
                c0481Bp = c0481Bp.OooO0oO;
                int i2 = c0481Bp.OooO0OO;
                i = c0481Bp.OooO0O0;
                j3 += (long) (i2 - i);
            } while (j3 < 0);
            return c0481Bp.OooO00o[i + ((int) j3)];
        }
        C0481Bp c0481Bp2 = this.OooOOoo;
        while (true) {
            int i3 = c0481Bp2.OooO0OO;
            int i4 = c0481Bp2.OooO0O0;
            long j4 = i3 - i4;
            if (j < j4) {
                return c0481Bp2.OooO00o[i4 + ((int) j)];
            }
            j -= j4;
            c0481Bp2 = c0481Bp2.OooO0o;
        }
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long Oooo0o(byte b, long j) {
        return Oooo0oo(b, j, Long.MAX_VALUE);
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public void Oooo0o0(C2794o0Oo0Oo c2794o0Oo0Oo, long j) throws EOFException {
        long j2 = this.OooOo00;
        if (j2 >= j) {
            c2794o0Oo0Oo.OooOOO(this, j);
        } else {
            c2794o0Oo0Oo.OooOOO(this, j2);
            throw new EOFException();
        }
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long Oooo0oO(InterfaceC5498xt interfaceC5498xt) throws IOException {
        long j = this.OooOo00;
        if (j > 0) {
            interfaceC5498xt.OooOOO(this, j);
        }
        return j;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long Oooo0oo(byte b, long j, long j2) {
        C0481Bp c0481Bp;
        long j3 = 0;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.OooOo00), Long.valueOf(j), Long.valueOf(j2)));
        }
        long j4 = this.OooOo00;
        long j5 = j2 > j4 ? j4 : j2;
        if (j == j5 || (c0481Bp = this.OooOOoo) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                c0481Bp = c0481Bp.OooO0oO;
                j4 -= (long) (c0481Bp.OooO0OO - c0481Bp.OooO0O0);
            }
        } else {
            while (true) {
                long j6 = ((long) (c0481Bp.OooO0OO - c0481Bp.OooO0O0)) + j3;
                if (j6 >= j) {
                    break;
                }
                c0481Bp = c0481Bp.OooO0o;
                j3 = j6;
            }
            j4 = j3;
        }
        long j7 = j;
        while (j4 < j5) {
            byte[] bArr = c0481Bp.OooO00o;
            int iMin = (int) Math.min(c0481Bp.OooO0OO, (((long) c0481Bp.OooO0O0) + j5) - j4);
            for (int i = (int) ((((long) c0481Bp.OooO0O0) + j7) - j4); i < iMin; i++) {
                if (bArr[i] == b) {
                    return ((long) (i - c0481Bp.OooO0O0)) + j4;
                }
            }
            j4 += (long) (c0481Bp.OooO0OO - c0481Bp.OooO0O0);
            c0481Bp = c0481Bp.OooO0o;
            j7 = j4;
        }
        return -1L;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public String OoooO(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: " + j);
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jOooo0oo = Oooo0oo((byte) 10, 0L, j2);
        if (jOooo0oo != -1) {
            return o00oO0O(jOooo0oo);
        }
        if (j2 < o00000oo() && Oooo0OO(j2 - 1) == 13 && Oooo0OO(j2) == 10) {
            return o00oO0O(j2);
        }
        C2794o0Oo0Oo c2794o0Oo0Oo = new C2794o0Oo0Oo();
        OooOO0(c2794o0Oo0Oo, 0L, Math.min(32L, o00000oo()));
        throw new EOFException("\\n not found: limit=" + Math.min(o00000oo(), j) + " content=" + c2794o0Oo0Oo.ooOO().OooOOoo() + KC.Oooo000);
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long OoooO0() {
        if (this.OooOo00 == 0) {
            throw new IllegalStateException("size == 0");
        }
        int i = 0;
        long j = -7;
        boolean z = false;
        long j2 = 0;
        boolean z2 = false;
        do {
            C0481Bp c0481Bp = this.OooOOoo;
            byte[] bArr = c0481Bp.OooO00o;
            int i2 = c0481Bp.OooO0O0;
            int i3 = c0481Bp.OooO0OO;
            while (i2 < i3) {
                byte b = bArr[i2];
                if (b >= 48 && b <= 57) {
                    int i4 = 48 - b;
                    if (j2 < -922337203685477580L || (j2 == -922337203685477580L && i4 < j)) {
                        C2794o0Oo0Oo c2794o0Oo0OoOooo00o = new C2794o0Oo0Oo().o0000O0O(j2).Oooo00o(b);
                        if (!z) {
                            c2794o0Oo0OoOooo00o.readByte();
                        }
                        throw new NumberFormatException("Number too large: " + c2794o0Oo0OoOooo00o.o000000());
                    }
                    j2 = (j2 * 10) + ((long) i4);
                } else {
                    if (b != 45 || i != 0) {
                        if (i != 0) {
                            z2 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9] or '-' character but was 0x" + Integer.toHexString(b));
                    }
                    j--;
                    z = true;
                }
                i2++;
                i++;
            }
            if (i2 == i3) {
                this.OooOOoo = c0481Bp.OooO0O0();
                C0560Ep.OooO00o(c0481Bp);
            } else {
                c0481Bp.OooO0O0 = i2;
            }
            if (z2) {
                break;
            }
        } while (this.OooOOoo != null);
        this.OooOo00 -= (long) i;
        return z ? j2 : -j2;
    }

    public final C2848o0Ooo00O OoooO0O(String str, C2848o0Ooo00O c2848o0Ooo00O) {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(c2848o0Ooo00O.OoooOoO(), str));
            C0481Bp c0481Bp = this.OooOOoo;
            if (c0481Bp != null) {
                byte[] bArr = c0481Bp.OooO00o;
                int i = c0481Bp.OooO0O0;
                mac.update(bArr, i, c0481Bp.OooO0OO - i);
                C0481Bp c0481Bp2 = this.OooOOoo;
                while (true) {
                    c0481Bp2 = c0481Bp2.OooO0o;
                    if (c0481Bp2 == this.OooOOoo) {
                        break;
                    }
                    byte[] bArr2 = c0481Bp2.OooO00o;
                    int i2 = c0481Bp2.OooO0O0;
                    mac.update(bArr2, i2, c0481Bp2.OooO0OO - i2);
                }
            }
            return C2848o0Ooo00O.Oooo0(mac.doFinal());
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public final C2848o0Ooo00O OoooOO0(C2848o0Ooo00O c2848o0Ooo00O) {
        return OoooO0O("HmacSHA1", c2848o0Ooo00O);
    }

    public final C2848o0Ooo00O OoooOOO(C2848o0Ooo00O c2848o0Ooo00O) {
        return OoooO0O("HmacSHA512", c2848o0Ooo00O);
    }

    public final C2848o0Ooo00O OoooOo0() {
        return OooOoo0("MD5");
    }

    public final boolean Ooooo0o(C0481Bp c0481Bp, int i, C2848o0Ooo00O c2848o0Ooo00O, int i2, int i3) {
        int i4 = c0481Bp.OooO0OO;
        byte[] bArr = c0481Bp.OooO00o;
        while (i2 < i3) {
            if (i == i4) {
                c0481Bp = c0481Bp.OooO0o;
                byte[] bArr2 = c0481Bp.OooO00o;
                bArr = bArr2;
                i = c0481Bp.OooO0O0;
                i4 = c0481Bp.OooO0OO;
            }
            if (bArr[i] != c2848o0Ooo00O.OooOOo(i2)) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public String OooooO0(Charset charset) {
        try {
            return o00000(this.OooOo00, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public long OooooOO(InterfaceC1509du interfaceC1509du) throws IOException {
        if (interfaceC1509du == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long jOooo0 = interfaceC1509du.Oooo0(this, 8192L);
            if (jOooo0 == -1) {
                return j;
            }
            j += jOooo0;
        }
    }

    public final OooO0OO OooooOo() {
        return Oooooo(new OooO0OO());
    }

    public final OooO0OO Oooooo(OooO0OO oooO0OO) {
        if (oooO0OO.OooOOoo != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        oooO0OO.OooOOoo = this;
        oooO0OO.OooOo00 = true;
        return oooO0OO;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public int Oooooo0() throws EOFException {
        int i;
        int i2;
        int i3;
        if (this.OooOo00 == 0) {
            throw new EOFException();
        }
        byte bOooo0OO = Oooo0OO(0L);
        if ((bOooo0OO & C2841o0OoOoo.OooO0O0) == 0) {
            i = bOooo0OO & 127;
            i2 = 1;
            i3 = 0;
        } else if ((bOooo0OO & 224) == 192) {
            i = bOooo0OO & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bOooo0OO & 240) == 224) {
            i = bOooo0OO & 15;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((bOooo0OO & 248) != 240) {
                skip(1L);
                return OooOo0O;
            }
            i = bOooo0OO & 7;
            i2 = 4;
            i3 = 65536;
        }
        long j = i2;
        if (this.OooOo00 < j) {
            throw new EOFException("size < " + i2 + ": " + this.OooOo00 + " (to read code point prefixed 0x" + Integer.toHexString(bOooo0OO) + C5333v7.OooO0Oo);
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bOooo0OO2 = Oooo0OO(j2);
            if ((bOooo0OO2 & C3854oOoOOo0o.oo0OOoo) != 128) {
                skip(j2);
                return OooOo0O;
            }
            i = (i << 6) | (bOooo0OO2 & 63);
        }
        skip(j);
        if (i > 1114111) {
            return OooOo0O;
        }
        return ((i < 55296 || i > 57343) && i >= i3) ? i : OooOo0O;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2794o0Oo0Oo)) {
            return false;
        }
        C2794o0Oo0Oo c2794o0Oo0Oo = (C2794o0Oo0Oo) obj;
        long j = this.OooOo00;
        if (j != c2794o0Oo0Oo.OooOo00) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        C0481Bp c0481Bp = this.OooOOoo;
        C0481Bp c0481Bp2 = c2794o0Oo0Oo.OooOOoo;
        int i = c0481Bp.OooO0O0;
        int i2 = c0481Bp2.OooO0O0;
        while (j2 < this.OooOo00) {
            long jMin = Math.min(c0481Bp.OooO0OO - i, c0481Bp2.OooO0OO - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (c0481Bp.OooO00o[i] != c0481Bp2.OooO00o[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == c0481Bp.OooO0OO) {
                c0481Bp = c0481Bp.OooO0o;
                i = c0481Bp.OooO0O0;
            }
            if (i2 == c0481Bp2.OooO0OO) {
                c0481Bp2 = c0481Bp2.OooO0o;
                i2 = c0481Bp2.OooO0O0;
            }
            j2 += jMin;
        }
        return true;
    }

    public int hashCode() {
        C0481Bp c0481Bp = this.OooOOoo;
        if (c0481Bp == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = c0481Bp.OooO0OO;
            for (int i3 = c0481Bp.OooO0O0; i3 < i2; i3++) {
                i = (i * 31) + c0481Bp.OooO00o[i3];
            }
            c0481Bp = c0481Bp.OooO0o;
        } while (c0481Bp != this.OooOOoo);
        return i;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    /* JADX INFO: renamed from: o000, reason: merged with bridge method [inline-methods] */
    public C2794o0Oo0Oo o0000oo(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 <= str.length()) {
            if (charset == null) {
                throw new IllegalArgumentException("charset == null");
            }
            if (charset.equals(C1539eF.OooO00o)) {
                return Ooooooo(str, i, i2);
            }
            byte[] bytes = str.substring(i, i2).getBytes(charset);
            return OooO(bytes, 0, bytes.length);
        }
        throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
    }

    public final C2848o0Ooo00O o0000() {
        long j = this.OooOo00;
        if (j <= 2147483647L) {
            return o0000O((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.OooOo00);
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public String o00000(long j, Charset charset) throws EOFException {
        C1539eF.OooO0O0(this.OooOo00, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        if (j == 0) {
            return "";
        }
        C0481Bp c0481Bp = this.OooOOoo;
        int i = c0481Bp.OooO0O0;
        if (((long) i) + j > c0481Bp.OooO0OO) {
            return new String(o0O0O00(j), charset);
        }
        String str = new String(c0481Bp.OooO00o, i, (int) j, charset);
        int i2 = (int) (((long) c0481Bp.OooO0O0) + j);
        c0481Bp.OooO0O0 = i2;
        this.OooOo00 -= j;
        if (i2 == c0481Bp.OooO0OO) {
            this.OooOOoo = c0481Bp.OooO0O0();
            C0560Ep.OooO00o(c0481Bp);
        }
        return str;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public String o000000() {
        try {
            return o00000(this.OooOo00, C1539eF.OooO00o);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long o000000O(C2848o0Ooo00O c2848o0Ooo00O) throws IOException {
        return OooOOOo(c2848o0Ooo00O, 0L);
    }

    public final C2848o0Ooo00O o00000O() {
        return OooOoo0("SHA-256");
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public boolean o00000O0(long j, C2848o0Ooo00O c2848o0Ooo00O) {
        return OooOOOO(j, c2848o0Ooo00O, 0, c2848o0Ooo00O.OoooO0());
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public short o00000OO() {
        return C1539eF.OooO0o0(readShort());
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long o00000Oo(C2848o0Ooo00O c2848o0Ooo00O, long j) {
        int i;
        long j2 = 0;
        if (j < 0) {
            throw new IllegalArgumentException("fromIndex < 0");
        }
        C0481Bp c0481Bp = this.OooOOoo;
        if (c0481Bp == null) {
            return -1L;
        }
        long j3 = this.OooOo00;
        if (j3 - j < j) {
            while (j3 > j) {
                c0481Bp = c0481Bp.OooO0oO;
                j3 -= (long) (c0481Bp.OooO0OO - c0481Bp.OooO0O0);
            }
        } else {
            while (true) {
                long j4 = ((long) (c0481Bp.OooO0OO - c0481Bp.OooO0O0)) + j2;
                if (j4 >= j) {
                    break;
                }
                c0481Bp = c0481Bp.OooO0o;
                j2 = j4;
            }
            j3 = j2;
        }
        if (c2848o0Ooo00O.OoooO0() == 2) {
            byte bOooOOo = c2848o0Ooo00O.OooOOo(0);
            byte bOooOOo2 = c2848o0Ooo00O.OooOOo(1);
            while (j3 < this.OooOo00) {
                byte[] bArr = c0481Bp.OooO00o;
                i = (int) ((((long) c0481Bp.OooO0O0) + j) - j3);
                int i2 = c0481Bp.OooO0OO;
                while (i < i2) {
                    byte b = bArr[i];
                    if (b == bOooOOo || b == bOooOOo2) {
                        return ((long) (i - c0481Bp.OooO0O0)) + j3;
                    }
                    i++;
                }
                j3 += (long) (c0481Bp.OooO0OO - c0481Bp.OooO0O0);
                c0481Bp = c0481Bp.OooO0o;
                j = j3;
            }
            return -1L;
        }
        byte[] bArrOooOoo0 = c2848o0Ooo00O.OooOoo0();
        while (j3 < this.OooOo00) {
            byte[] bArr2 = c0481Bp.OooO00o;
            i = (int) ((((long) c0481Bp.OooO0O0) + j) - j3);
            int i3 = c0481Bp.OooO0OO;
            while (i < i3) {
                byte b2 = bArr2[i];
                for (byte b3 : bArrOooOoo0) {
                    if (b2 == b3) {
                        return ((long) (i - c0481Bp.OooO0O0)) + j3;
                    }
                }
                i++;
            }
            j3 += (long) (c0481Bp.OooO0OO - c0481Bp.OooO0O0);
            c0481Bp = c0481Bp.OooO0o;
            j = j3;
        }
        return -1L;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long o00000o0() {
        return C1539eF.OooO0Oo(readLong());
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long o00000oO(C2848o0Ooo00O c2848o0Ooo00O) {
        return o00000Oo(c2848o0Ooo00O, 0L);
    }

    public final long o00000oo() {
        return this.OooOo00;
    }

    public final C2848o0Ooo00O o0000O(int i) {
        return i == 0 ? C2848o0Ooo00O.OooOo : new C0581Fp(this, i);
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public void o0000O0(long j) throws EOFException {
        if (this.OooOo00 < j) {
            throw new EOFException();
        }
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public InterfaceC2799o0Oo0o0O o0000O00() {
        return C0544Eb.OooO0Oo(new C0803Nf(this));
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long o0000OO() {
        int i;
        if (this.OooOo00 == 0) {
            throw new IllegalStateException("size == 0");
        }
        int i2 = 0;
        long j = 0;
        boolean z = false;
        do {
            C0481Bp c0481Bp = this.OooOOoo;
            byte[] bArr = c0481Bp.OooO00o;
            int i3 = c0481Bp.OooO0O0;
            int i4 = c0481Bp.OooO0OO;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        if (i2 != 0) {
                            z = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + Integer.toHexString(b));
                    }
                    i = b + C3854oOoOOo0o.o0O0o00;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    throw new NumberFormatException("Number too large: " + new C2794o0Oo0Oo().o0OoOo0(j).Oooo00o(b).o000000());
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.OooOOoo = c0481Bp.OooO0O0();
                C0560Ep.OooO00o(c0481Bp);
            } else {
                c0481Bp.OooO0O0 = i3;
            }
            if (z) {
                break;
            }
        } while (this.OooOOoo != null);
        this.OooOo00 -= (long) i2;
        return j;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long o0000OO0(byte b) {
        return Oooo0oo(b, 0L, Long.MAX_VALUE);
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public InputStream o0000OOO() {
        return new OooO0O0();
    }

    public C0481Bp o0000OOo(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        C0481Bp c0481Bp = this.OooOOoo;
        if (c0481Bp != null) {
            C0481Bp c0481Bp2 = c0481Bp.OooO0oO;
            return (c0481Bp2.OooO0OO + i > 8192 || !c0481Bp2.OooO0o0) ? c0481Bp2.OooO0OO(C0560Ep.OooO0O0()) : c0481Bp2;
        }
        C0481Bp c0481BpOooO0O0 = C0560Ep.OooO0O0();
        this.OooOOoo = c0481BpOooO0O0;
        c0481BpOooO0O0.OooO0oO = c0481BpOooO0O0;
        c0481BpOooO0O0.OooO0o = c0481BpOooO0O0;
        return c0481BpOooO0O0;
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    /* JADX INFO: renamed from: o0000Oo, reason: merged with bridge method [inline-methods] */
    public C2794o0Oo0Oo o000000o(byte[] bArr) {
        if (bArr != null) {
            return OooO(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    /* JADX INFO: renamed from: o0000Oo0, reason: merged with bridge method [inline-methods] */
    public C2794o0Oo0Oo o0ooOO0(C2848o0Ooo00O c2848o0Ooo00O) {
        if (c2848o0Ooo00O == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        c2848o0Ooo00O.Ooooo00(this);
        return this;
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    /* JADX INFO: renamed from: o0000OoO, reason: merged with bridge method [inline-methods] */
    public C2794o0Oo0Oo OooO(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = i2;
        C1539eF.OooO0O0(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            C0481Bp c0481BpO0000OOo = o0000OOo(1);
            int iMin = Math.min(i3 - i, 8192 - c0481BpO0000OOo.OooO0OO);
            System.arraycopy(bArr, i, c0481BpO0000OOo.OooO00o, c0481BpO0000OOo.OooO0OO, iMin);
            i += iMin;
            c0481BpO0000OOo.OooO0OO += iMin;
        }
        this.OooOo00 += j;
        return this;
    }

    public final C2848o0Ooo00O o0000Ooo() {
        return OooOoo0("SHA-512");
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    /* JADX INFO: renamed from: o0000o, reason: merged with bridge method [inline-methods] */
    public C2794o0Oo0Oo OooOo(int i) {
        C0481Bp c0481BpO0000OOo = o0000OOo(4);
        byte[] bArr = c0481BpO0000OOo.OooO00o;
        int i2 = c0481BpO0000OOo.OooO0OO;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        c0481BpO0000OOo.OooO0OO = i2 + 4;
        this.OooOo00 += 4;
        return this;
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    /* JADX INFO: renamed from: o0000o0, reason: merged with bridge method [inline-methods] */
    public C2794o0Oo0Oo Oooo00o(int i) {
        C0481Bp c0481BpO0000OOo = o0000OOo(1);
        byte[] bArr = c0481BpO0000OOo.OooO00o;
        int i2 = c0481BpO0000OOo.OooO0OO;
        c0481BpO0000OOo.OooO0OO = i2 + 1;
        bArr[i2] = (byte) i;
        this.OooOo00++;
        return this;
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    /* JADX INFO: renamed from: o0000o0O, reason: merged with bridge method [inline-methods] */
    public C2794o0Oo0Oo o0000O0O(long j) {
        boolean z;
        if (j == 0) {
            return Oooo00o(48);
        }
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return OoooOoo("-9223372036854775808");
            }
            z = true;
        } else {
            z = false;
        }
        if (j < 100000000) {
            if (j < 10000) {
                if (j >= 100) {
                    i = j < 1000 ? 3 : 4;
                } else if (j >= 10) {
                    i = 2;
                }
            } else if (j < C3827oOoOO00o.OooO0o0) {
                i = j < 100000 ? 5 : 6;
            } else {
                i = j < 10000000 ? 7 : 8;
            }
        } else if (j < C2713o0OO0oOO.OooO0o0) {
            if (j < 10000000000L) {
                i = j < 1000000000 ? 9 : 10;
            } else {
                i = j < 100000000000L ? 11 : 12;
            }
        } else if (j < 1000000000000000L) {
            if (j < 10000000000000L) {
                i = 13;
            } else {
                i = j < 100000000000000L ? 14 : 15;
            }
        } else if (j < 100000000000000000L) {
            i = j < 10000000000000000L ? 16 : 17;
        } else {
            i = j < 1000000000000000000L ? 18 : 19;
        }
        if (z) {
            i++;
        }
        C0481Bp c0481BpO0000OOo = o0000OOo(i);
        byte[] bArr = c0481BpO0000OOo.OooO00o;
        int i2 = c0481BpO0000OOo.OooO0OO + i;
        while (j != 0) {
            i2--;
            bArr[i2] = OooOo0[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        c0481BpO0000OOo.OooO0OO += i;
        this.OooOo00 += (long) i;
        return this;
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    /* JADX INFO: renamed from: o0000o0o, reason: merged with bridge method [inline-methods] */
    public C2794o0Oo0Oo o0OoOo0(long j) {
        if (j == 0) {
            return Oooo00o(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        C0481Bp c0481BpO0000OOo = o0000OOo(iNumberOfTrailingZeros);
        byte[] bArr = c0481BpO0000OOo.OooO00o;
        int i = c0481BpO0000OOo.OooO0OO;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = OooOo0[(int) (15 & j)];
            j >>>= 4;
        }
        c0481BpO0000OOo.OooO0OO += iNumberOfTrailingZeros;
        this.OooOo00 += (long) iNumberOfTrailingZeros;
        return this;
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    /* JADX INFO: renamed from: o0000oO0, reason: merged with bridge method [inline-methods] */
    public C2794o0Oo0Oo Oooo000(int i) {
        return OooOo(C1539eF.OooO0OO(i));
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    /* JADX INFO: renamed from: o0000oOO, reason: merged with bridge method [inline-methods] */
    public C2794o0Oo0Oo o0000oO(long j) {
        C0481Bp c0481BpO0000OOo = o0000OOo(8);
        byte[] bArr = c0481BpO0000OOo.OooO00o;
        int i = c0481BpO0000OOo.OooO0OO;
        bArr[i] = (byte) ((j >>> 56) & 255);
        bArr[i + 1] = (byte) ((j >>> 48) & 255);
        bArr[i + 2] = (byte) ((j >>> 40) & 255);
        bArr[i + 3] = (byte) ((j >>> 32) & 255);
        bArr[i + 4] = (byte) ((j >>> 24) & 255);
        bArr[i + 5] = (byte) ((j >>> 16) & 255);
        bArr[i + 6] = (byte) ((j >>> 8) & 255);
        bArr[i + 7] = (byte) (j & 255);
        c0481BpO0000OOo.OooO0OO = i + 8;
        this.OooOo00 += 8;
        return this;
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    /* JADX INFO: renamed from: o0000oOo, reason: merged with bridge method [inline-methods] */
    public C2794o0Oo0Oo OooOoO(long j) {
        return o0000oO(C1539eF.OooO0Oo(j));
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    /* JADX INFO: renamed from: o0000oo0, reason: merged with bridge method [inline-methods] */
    public C2794o0Oo0Oo OooOo0O(int i) {
        C0481Bp c0481BpO0000OOo = o0000OOo(2);
        byte[] bArr = c0481BpO0000OOo.OooO00o;
        int i2 = c0481BpO0000OOo.OooO0OO;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        c0481BpO0000OOo.OooO0OO = i2 + 2;
        this.OooOo00 += 2;
        return this;
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    /* JADX INFO: renamed from: o0000ooO, reason: merged with bridge method [inline-methods] */
    public C2794o0Oo0Oo OoooOOo(int i) {
        return OooOo0O(C1539eF.OooO0o0((short) i));
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    /* JADX INFO: renamed from: o000O000, reason: merged with bridge method [inline-methods] */
    public C2794o0Oo0Oo o00O0O(String str, Charset charset) {
        return o0000oo(str, 0, str.length(), charset);
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    /* JADX INFO: renamed from: o000O0O, reason: merged with bridge method [inline-methods] */
    public C2794o0Oo0Oo Ooooooo(String str, int i, int i2) {
        int i3;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                C0481Bp c0481BpO0000OOo = o0000OOo(1);
                byte[] bArr = c0481BpO0000OOo.OooO00o;
                int i4 = c0481BpO0000OOo.OooO0OO - i;
                int iMin = Math.min(i2, 8192 - i4);
                int i5 = i + 1;
                bArr[i + i4] = (byte) cCharAt;
                while (i5 < iMin) {
                    char cCharAt2 = str.charAt(i5);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i5 + i4] = (byte) cCharAt2;
                    i5++;
                }
                int i6 = c0481BpO0000OOo.OooO0OO;
                int i7 = (i4 + i5) - i6;
                c0481BpO0000OOo.OooO0OO = i6 + i7;
                this.OooOo00 += (long) i7;
                i = i5;
            } else {
                if (cCharAt < 2048) {
                    i3 = (cCharAt >> 6) | 192;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    Oooo00o((cCharAt >> '\f') | 224);
                    i3 = ((cCharAt >> 6) & 63) | 128;
                } else {
                    int i8 = i + 1;
                    char cCharAt3 = i8 < i2 ? str.charAt(i8) : (char) 0;
                    if (cCharAt > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        Oooo00o(63);
                        i = i8;
                    } else {
                        int i9 = (((cCharAt & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        Oooo00o((i9 >> 18) | 240);
                        Oooo00o(((i9 >> 12) & 63) | 128);
                        Oooo00o(((i9 >> 6) & 63) | 128);
                        Oooo00o((i9 & 63) | 128);
                        i += 2;
                    }
                }
                Oooo00o(i3);
                Oooo00o((cCharAt & '?') | 128);
                i++;
            }
        }
        return this;
    }

    public final C2794o0Oo0Oo o000O0o(OutputStream outputStream, long j) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        C1539eF.OooO0O0(this.OooOo00, 0L, j);
        C0481Bp c0481Bp = this.OooOOoo;
        while (j > 0) {
            int iMin = (int) Math.min(j, c0481Bp.OooO0OO - c0481Bp.OooO0O0);
            outputStream.write(c0481Bp.OooO00o, c0481Bp.OooO0O0, iMin);
            int i = c0481Bp.OooO0O0 + iMin;
            c0481Bp.OooO0O0 = i;
            long j2 = iMin;
            this.OooOo00 -= j2;
            j -= j2;
            if (i == c0481Bp.OooO0OO) {
                C0481Bp c0481BpOooO0O0 = c0481Bp.OooO0O0();
                this.OooOOoo = c0481BpOooO0O0;
                C0560Ep.OooO00o(c0481Bp);
                c0481Bp = c0481BpOooO0O0;
            }
        }
        return this;
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public OutputStream o000OO() {
        return new OooO00o();
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    /* JADX INFO: renamed from: o000Oo0, reason: merged with bridge method [inline-methods] */
    public C2794o0Oo0Oo OooOo0o(int i) {
        int i2;
        int i3;
        if (i >= 128) {
            if (i < 2048) {
                i3 = (i >> 6) | 192;
            } else {
                if (i < 65536) {
                    if (i < 55296 || i > 57343) {
                        i2 = (i >> 12) | 224;
                    } else {
                        Oooo00o(63);
                    }
                } else {
                    if (i > 1114111) {
                        throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
                    }
                    Oooo00o((i >> 18) | 240);
                    i2 = ((i >> 12) & 63) | 128;
                }
                Oooo00o(i2);
                i3 = ((i >> 6) & 63) | 128;
            }
            Oooo00o(i3);
            i = (i & 63) | 128;
            Oooo00o(i);
        } else {
            Oooo00o(i);
        }
        return this;
    }

    public final C2794o0Oo0Oo o000OoO(OutputStream outputStream) throws IOException {
        return o000O0o(outputStream, this.OooOo00);
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    /* JADX INFO: renamed from: o000Ooo, reason: merged with bridge method [inline-methods] */
    public C2794o0Oo0Oo OoooOoo(String str) {
        return Ooooooo(str, 0, str.length());
    }

    public final C2848o0Ooo00O o000oOoO(C2848o0Ooo00O c2848o0Ooo00O) {
        return OoooO0O("HmacSHA256", c2848o0Ooo00O);
    }

    public final C2794o0Oo0Oo o00Oo0(InputStream inputStream) throws IOException {
        o00ooo(inputStream, Long.MAX_VALUE, true);
        return this;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public boolean o00Ooo(long j) {
        return this.OooOo00 >= j;
    }

    public final C2794o0Oo0Oo o00o0O(InputStream inputStream, long j) throws IOException {
        if (j >= 0) {
            o00ooo(inputStream, j, false);
            return this;
        }
        throw new IllegalArgumentException("byteCount < 0: " + j);
    }

    public String o00oO0O(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (Oooo0OO(j2) == 13) {
                String strOooOOo0 = OooOOo0(j2);
                skip(2L);
                return strOooOOo0;
            }
        }
        String strOooOOo1 = OooOOo0(j);
        skip(1L);
        return strOooOOo1;
    }

    public final OooO0OO o00oO0o(OooO0OO oooO0OO) {
        if (oooO0OO.OooOOoo != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        oooO0OO.OooOOoo = this;
        oooO0OO.OooOo00 = false;
        return oooO0OO;
    }

    public final void o00ooo(InputStream inputStream, long j, boolean z) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        while (true) {
            if (j <= 0 && !z) {
                return;
            }
            C0481Bp c0481BpO0000OOo = o0000OOo(1);
            int i = inputStream.read(c0481BpO0000OOo.OooO00o, c0481BpO0000OOo.OooO0OO, (int) Math.min(j, 8192 - c0481BpO0000OOo.OooO0OO));
            if (i == -1) {
                if (!z) {
                    throw new EOFException();
                }
                return;
            } else {
                c0481BpO0000OOo.OooO0OO += i;
                long j2 = i;
                this.OooOo00 += j2;
                j -= j2;
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public byte[] o0O0O00(long j) throws EOFException {
        C1539eF.OooO0O0(this.OooOo00, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            readFully(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
    }

    public int o0OO00O(C0443Ac c0443Ac, boolean z) {
        int i;
        int i2;
        C0481Bp c0481Bp;
        int i3;
        int i4;
        C0481Bp c0481Bp2 = this.OooOOoo;
        int i5 = -2;
        if (c0481Bp2 == null) {
            if (z) {
                return -2;
            }
            return c0443Ac.indexOf(C2848o0Ooo00O.OooOo);
        }
        byte[] bArr = c0481Bp2.OooO00o;
        int i6 = c0481Bp2.OooO0O0;
        int i7 = c0481Bp2.OooO0OO;
        int[] iArr = c0443Ac.OooOo00;
        C0481Bp c0481Bp3 = c0481Bp2;
        int i8 = 0;
        int i9 = -1;
        loop0: while (true) {
            int i10 = i8 + 1;
            int i11 = iArr[i8];
            int i12 = i8 + 2;
            int i13 = iArr[i10];
            if (i13 != -1) {
                i9 = i13;
            }
            if (c0481Bp3 == null) {
                break;
            }
            if (i11 >= 0) {
                int i14 = i6 + 1;
                int i15 = bArr[i6] & 255;
                int i16 = i12 + i11;
                while (i12 != i16) {
                    if (i15 == iArr[i12]) {
                        i = iArr[i12 + i11];
                        if (i14 == i7) {
                            c0481Bp3 = c0481Bp3.OooO0o;
                            i2 = c0481Bp3.OooO0O0;
                            bArr = c0481Bp3.OooO00o;
                            i7 = c0481Bp3.OooO0OO;
                            if (c0481Bp3 == c0481Bp2) {
                                c0481Bp3 = null;
                            }
                        } else {
                            i2 = i14;
                        }
                    } else {
                        i12++;
                    }
                }
                return i9;
            }
            int i17 = i12 + (i11 * (-1));
            while (true) {
                int i18 = i6 + 1;
                int i19 = i12 + 1;
                if ((bArr[i6] & 255) != iArr[i12]) {
                    return i9;
                }
                boolean z2 = i19 == i17;
                if (i18 == i7) {
                    C0481Bp c0481Bp4 = c0481Bp3.OooO0o;
                    i4 = c0481Bp4.OooO0O0;
                    byte[] bArr2 = c0481Bp4.OooO00o;
                    i3 = c0481Bp4.OooO0OO;
                    if (c0481Bp4 != c0481Bp2) {
                        c0481Bp = c0481Bp4;
                        bArr = bArr2;
                    } else {
                        if (!z2) {
                            break loop0;
                        }
                        bArr = bArr2;
                        c0481Bp = null;
                    }
                } else {
                    c0481Bp = c0481Bp3;
                    i3 = i7;
                    i4 = i18;
                }
                if (z2) {
                    i = iArr[i19];
                    i2 = i4;
                    i7 = i3;
                    c0481Bp3 = c0481Bp;
                    break;
                }
                i6 = i4;
                i7 = i3;
                c0481Bp3 = c0481Bp;
                i12 = i19;
            }
            if (i >= 0) {
                return i;
            }
            i8 = -i;
            i6 = i2;
            i5 = -2;
        }
        return z ? i5 : i9;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public int o0OOO0o() {
        return C1539eF.OooO0OO(readInt());
    }

    public List<Integer> o0Oo0oo() {
        if (this.OooOOoo == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        C0481Bp c0481Bp = this.OooOOoo;
        arrayList.add(Integer.valueOf(c0481Bp.OooO0OO - c0481Bp.OooO0O0));
        C0481Bp c0481Bp2 = this.OooOOoo;
        while (true) {
            c0481Bp2 = c0481Bp2.OooO0o;
            if (c0481Bp2 == this.OooOOoo) {
                return arrayList;
            }
            arrayList.add(Integer.valueOf(c0481Bp2.OooO0OO - c0481Bp2.OooO0O0));
        }
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public String o0ooOOo() throws EOFException {
        return OoooO(Long.MAX_VALUE);
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public int o0ooOoO(C0443Ac c0443Ac) {
        int iO0OO00O = o0OO00O(c0443Ac, false);
        if (iO0OO00O == -1) {
            return -1;
        }
        try {
            skip(c0443Ac.OooOOoo[iO0OO00O].OoooO0());
            return iO0OO00O;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    public final OooO0OO oo000o() {
        return o00oO0o(new OooO0OO());
    }

    public final C2848o0Ooo00O oo0o0Oo() {
        return OooOoo0("SHA-1");
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public C2848o0Ooo00O ooOO() {
        return new C2848o0Ooo00O(OooOooO());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        C0481Bp c0481Bp = this.OooOOoo;
        if (c0481Bp == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), c0481Bp.OooO0OO - c0481Bp.OooO0O0);
        byteBuffer.put(c0481Bp.OooO00o, c0481Bp.OooO0O0, iMin);
        int i = c0481Bp.OooO0O0 + iMin;
        c0481Bp.OooO0O0 = i;
        this.OooOo00 -= (long) iMin;
        if (i == c0481Bp.OooO0OO) {
            this.OooOOoo = c0481Bp.OooO0O0();
            C0560Ep.OooO00o(c0481Bp);
        }
        return iMin;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public byte readByte() {
        long j = this.OooOo00;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        C0481Bp c0481Bp = this.OooOOoo;
        int i = c0481Bp.OooO0O0;
        int i2 = c0481Bp.OooO0OO;
        int i3 = i + 1;
        byte b = c0481Bp.OooO00o[i];
        this.OooOo00 = j - 1;
        if (i3 == i2) {
            this.OooOOoo = c0481Bp.OooO0O0();
            C0560Ep.OooO00o(c0481Bp);
        } else {
            c0481Bp.OooO0O0 = i3;
        }
        return b;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public void readFully(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public int readInt() {
        long j = this.OooOo00;
        if (j < 4) {
            throw new IllegalStateException("size < 4: " + this.OooOo00);
        }
        C0481Bp c0481Bp = this.OooOOoo;
        int i = c0481Bp.OooO0O0;
        int i2 = c0481Bp.OooO0OO;
        if (i2 - i < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = c0481Bp.OooO00o;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.OooOo00 = j - 4;
        if (i5 == i2) {
            this.OooOOoo = c0481Bp.OooO0O0();
            C0560Ep.OooO00o(c0481Bp);
        } else {
            c0481Bp.OooO0O0 = i5;
        }
        return i6;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long readLong() {
        long j = this.OooOo00;
        if (j < 8) {
            throw new IllegalStateException("size < 8: " + this.OooOo00);
        }
        C0481Bp c0481Bp = this.OooOOoo;
        int i = c0481Bp.OooO0O0;
        int i2 = c0481Bp.OooO0OO;
        if (i2 - i < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = c0481Bp.OooO00o;
        int i3 = i + 7;
        long j2 = ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
        int i4 = i + 8;
        long j3 = j2 | (((long) bArr[i3]) & 255);
        this.OooOo00 = j - 8;
        if (i4 == i2) {
            this.OooOOoo = c0481Bp.OooO0O0();
            C0560Ep.OooO00o(c0481Bp);
        } else {
            c0481Bp.OooO0O0 = i4;
        }
        return j3;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public short readShort() {
        long j = this.OooOo00;
        if (j < 2) {
            throw new IllegalStateException("size < 2: " + this.OooOo00);
        }
        C0481Bp c0481Bp = this.OooOOoo;
        int i = c0481Bp.OooO0O0;
        int i2 = c0481Bp.OooO0OO;
        if (i2 - i < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = c0481Bp.OooO00o;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.OooOo00 = j - 2;
        if (i5 == i2) {
            this.OooOOoo = c0481Bp.OooO0O0();
            C0560Ep.OooO00o(c0481Bp);
        } else {
            c0481Bp.OooO0O0 = i5;
        }
        return (short) i6;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public void skip(long j) throws EOFException {
        while (j > 0) {
            C0481Bp c0481Bp = this.OooOOoo;
            if (c0481Bp == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, c0481Bp.OooO0OO - c0481Bp.OooO0O0);
            long j2 = iMin;
            this.OooOo00 -= j2;
            j -= j2;
            C0481Bp c0481Bp2 = this.OooOOoo;
            int i = c0481Bp2.OooO0O0 + iMin;
            c0481Bp2.OooO0O0 = i;
            if (i == c0481Bp2.OooO0OO) {
                this.OooOOoo = c0481Bp2.OooO0O0();
                C0560Ep.OooO00o(c0481Bp2);
            }
        }
    }

    public String toString() {
        return o0000().toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            C0481Bp c0481BpO0000OOo = o0000OOo(1);
            int iMin = Math.min(i, 8192 - c0481BpO0000OOo.OooO0OO);
            byteBuffer.get(c0481BpO0000OOo.OooO00o, c0481BpO0000OOo.OooO0OO, iMin);
            i -= iMin;
            c0481BpO0000OOo.OooO0OO += iMin;
        }
        this.OooOo00 += (long) iRemaining;
        return iRemaining;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public int read(byte[] bArr, int i, int i2) {
        C1539eF.OooO0O0(bArr.length, i, i2);
        C0481Bp c0481Bp = this.OooOOoo;
        if (c0481Bp == null) {
            return -1;
        }
        int iMin = Math.min(i2, c0481Bp.OooO0OO - c0481Bp.OooO0O0);
        System.arraycopy(c0481Bp.OooO00o, c0481Bp.OooO0O0, bArr, i, iMin);
        int i3 = c0481Bp.OooO0O0 + iMin;
        c0481Bp.OooO0O0 = i3;
        this.OooOo00 -= (long) iMin;
        if (i3 == c0481Bp.OooO0OO) {
            this.OooOOoo = c0481Bp.OooO0O0();
            C0560Ep.OooO00o(c0481Bp);
        }
        return iMin;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public C2794o0Oo0Oo OooO0o() {
        return this;
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public InterfaceC2798o0Oo0o00 OooOo0() {
        return this;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public C2794o0Oo0Oo OooOooo() {
        return this;
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    /* JADX INFO: renamed from: Oooo0O0, reason: merged with bridge method [inline-methods] */
    public C2794o0Oo0Oo OoooO00() {
        return this;
    }

    @Override // com.ninja.engine.InterfaceC1509du, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00, com.ninja.engine.InterfaceC5498xt, java.io.Flushable
    public void flush() {
    }
}
