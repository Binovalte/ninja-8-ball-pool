package com.ninja.engine;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.ninja.engine.Tk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1078Tk implements InterfaceC2799o0Oo0o0O {
    public final C2794o0Oo0Oo OooOOoo = new C2794o0Oo0Oo();
    public boolean OooOo0;
    public final InterfaceC1509du OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.Tk$OooO00o */
    public class OooO00o extends InputStream {
        public OooO00o() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            C1078Tk c1078Tk = C1078Tk.this;
            if (c1078Tk.OooOo0) {
                throw new IOException("closed");
            }
            return (int) Math.min(c1078Tk.OooOOoo.OooOo00, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C1078Tk.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            C1078Tk c1078Tk = C1078Tk.this;
            if (c1078Tk.OooOo0) {
                throw new IOException("closed");
            }
            C2794o0Oo0Oo c2794o0Oo0Oo = c1078Tk.OooOOoo;
            if (c2794o0Oo0Oo.OooOo00 == 0 && c1078Tk.OooOo00.Oooo0(c2794o0Oo0Oo, 8192L) == -1) {
                return -1;
            }
            return C1078Tk.this.OooOOoo.readByte() & 255;
        }

        public String toString() {
            return C1078Tk.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            if (C1078Tk.this.OooOo0) {
                throw new IOException("closed");
            }
            C1539eF.OooO0O0(bArr.length, i, i2);
            C1078Tk c1078Tk = C1078Tk.this;
            C2794o0Oo0Oo c2794o0Oo0Oo = c1078Tk.OooOOoo;
            if (c2794o0Oo0Oo.OooOo00 == 0 && c1078Tk.OooOo00.Oooo0(c2794o0Oo0Oo, 8192L) == -1) {
                return -1;
            }
            return C1078Tk.this.OooOOoo.read(bArr, i, i2);
        }
    }

    public C1078Tk(InterfaceC1509du interfaceC1509du) {
        if (interfaceC1509du == null) {
            throw new NullPointerException("source == null");
        }
        this.OooOo00 = interfaceC1509du;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public C2794o0Oo0Oo OooO0o() {
        return this.OooOOoo;
    }

    @Override // com.ninja.engine.InterfaceC1509du
    public Iz OooO0oO() {
        return this.OooOo00.OooO0oO();
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public boolean OooOOOO(long j, C2848o0Ooo00O c2848o0Ooo00O, int i, int i2) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || i < 0 || i2 < 0 || c2848o0Ooo00O.OoooO0() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            long j2 = ((long) i3) + j;
            if (!o00Ooo(1 + j2) || this.OooOOoo.Oooo0OO(j2) != c2848o0Ooo00O.OooOOo(i + i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long OooOOOo(C2848o0Ooo00O c2848o0Ooo00O, long j) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jOooOOOo = this.OooOOoo.OooOOOo(c2848o0Ooo00O, j);
            if (jOooOOOo != -1) {
                return jOooOOOo;
            }
            C2794o0Oo0Oo c2794o0Oo0Oo = this.OooOOoo;
            long j2 = c2794o0Oo0Oo.OooOo00;
            if (this.OooOo00.Oooo0(c2794o0Oo0Oo, 8192L) == -1) {
                return -1L;
            }
            j = Math.max(j, (j2 - ((long) c2848o0Ooo00O.OoooO0())) + 1);
        }
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public String OooOOo0(long j) throws IOException {
        o0000O0(j);
        return this.OooOOoo.OooOOo0(j);
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public C2848o0Ooo00O OooOo00(long j) throws IOException {
        o0000O0(j);
        return this.OooOOoo.OooOo00(j);
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public byte[] OooOooO() throws IOException {
        this.OooOOoo.OooooOO(this.OooOo00);
        return this.OooOOoo.OooOooO();
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public C2794o0Oo0Oo OooOooo() {
        return this.OooOOoo;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    @Nullable
    public String Oooo() throws IOException {
        long jO0000OO0 = o0000OO0((byte) 10);
        if (jO0000OO0 != -1) {
            return this.OooOOoo.o00oO0O(jO0000OO0);
        }
        long j = this.OooOOoo.OooOo00;
        if (j != 0) {
            return OooOOo0(j);
        }
        return null;
    }

    @Override // com.ninja.engine.InterfaceC1509du
    public long Oooo0(C2794o0Oo0Oo c2794o0Oo0Oo, long j) throws IOException {
        if (c2794o0Oo0Oo == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        C2794o0Oo0Oo c2794o0Oo0Oo2 = this.OooOOoo;
        if (c2794o0Oo0Oo2.OooOo00 == 0 && this.OooOo00.Oooo0(c2794o0Oo0Oo2, 8192L) == -1) {
            return -1L;
        }
        return this.OooOOoo.Oooo0(c2794o0Oo0Oo, Math.min(j, this.OooOOoo.OooOo00));
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public boolean Oooo00O() throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        return this.OooOOoo.Oooo00O() && this.OooOo00.Oooo0(this.OooOOoo, 8192L) == -1;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long Oooo0o(byte b, long j) throws IOException {
        return Oooo0oo(b, j, Long.MAX_VALUE);
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public void Oooo0o0(C2794o0Oo0Oo c2794o0Oo0Oo, long j) throws IOException {
        try {
            o0000O0(j);
            this.OooOOoo.Oooo0o0(c2794o0Oo0Oo, j);
        } catch (EOFException e) {
            c2794o0Oo0Oo.OooooOO(this.OooOOoo);
            throw e;
        }
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long Oooo0oO(InterfaceC5498xt interfaceC5498xt) throws IOException {
        C2794o0Oo0Oo c2794o0Oo0Oo;
        if (interfaceC5498xt == null) {
            throw new IllegalArgumentException("sink == null");
        }
        long j = 0;
        while (true) {
            long jOooo0 = this.OooOo00.Oooo0(this.OooOOoo, 8192L);
            c2794o0Oo0Oo = this.OooOOoo;
            if (jOooo0 == -1) {
                break;
            }
            long jOooO0o0 = c2794o0Oo0Oo.OooO0o0();
            if (jOooO0o0 > 0) {
                j += jOooO0o0;
                interfaceC5498xt.OooOOO(this.OooOOoo, jOooO0o0);
            }
        }
        if (c2794o0Oo0Oo.o00000oo() <= 0) {
            return j;
        }
        long jO00000oo = j + this.OooOOoo.o00000oo();
        C2794o0Oo0Oo c2794o0Oo0Oo2 = this.OooOOoo;
        interfaceC5498xt.OooOOO(c2794o0Oo0Oo2, c2794o0Oo0Oo2.o00000oo());
        return jO00000oo;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long Oooo0oo(byte b, long j, long j2) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j), Long.valueOf(j2)));
        }
        while (j < j2) {
            long jOooo0oo = this.OooOOoo.Oooo0oo(b, j, j2);
            if (jOooo0oo != -1) {
                return jOooo0oo;
            }
            C2794o0Oo0Oo c2794o0Oo0Oo = this.OooOOoo;
            long j3 = c2794o0Oo0Oo.OooOo00;
            if (j3 >= j2 || this.OooOo00.Oooo0(c2794o0Oo0Oo, 8192L) == -1) {
                break;
            }
            j = Math.max(j, j3);
        }
        return -1L;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public String OoooO(long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: " + j);
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jOooo0oo = Oooo0oo((byte) 10, 0L, j2);
        if (jOooo0oo != -1) {
            return this.OooOOoo.o00oO0O(jOooo0oo);
        }
        if (j2 < Long.MAX_VALUE && o00Ooo(j2) && this.OooOOoo.Oooo0OO(j2 - 1) == 13 && o00Ooo(1 + j2) && this.OooOOoo.Oooo0OO(j2) == 10) {
            return this.OooOOoo.o00oO0O(j2);
        }
        C2794o0Oo0Oo c2794o0Oo0Oo = new C2794o0Oo0Oo();
        C2794o0Oo0Oo c2794o0Oo0Oo2 = this.OooOOoo;
        c2794o0Oo0Oo2.OooOO0(c2794o0Oo0Oo, 0L, Math.min(32L, c2794o0Oo0Oo2.o00000oo()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.OooOOoo.o00000oo(), j) + " content=" + c2794o0Oo0Oo.ooOO().OooOOoo() + KC.Oooo000);
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long OoooO0() throws IOException {
        o0000O0(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!o00Ooo(i2)) {
                break;
            }
            byte bOooo0OO = this.OooOOoo.Oooo0OO(i);
            if ((bOooo0OO < 48 || bOooo0OO > 57) && !(i == 0 && bOooo0OO == 45)) {
                if (i != 0) {
                    break;
                }
                throw new NumberFormatException(String.format("Expected leading [0-9] or '-' character but was %#x", Byte.valueOf(bOooo0OO)));
            }
            i = i2;
        }
        return this.OooOOoo.OoooO0();
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public String OooooO0(Charset charset) throws IOException {
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        this.OooOOoo.OooooOO(this.OooOo00);
        return this.OooOOoo.OooooO0(charset);
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public int Oooooo0() throws IOException {
        long j;
        o0000O0(1L);
        byte bOooo0OO = this.OooOOoo.Oooo0OO(0L);
        if ((bOooo0OO & 224) == 192) {
            j = 2;
        } else {
            if ((bOooo0OO & 240) != 224) {
                if ((bOooo0OO & 248) == 240) {
                    j = 4;
                }
                return this.OooOOoo.Oooooo0();
            }
            j = 3;
        }
        o0000O0(j);
        return this.OooOOoo.Oooooo0();
    }

    @Override // com.ninja.engine.InterfaceC1509du, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.OooOo0) {
            return;
        }
        this.OooOo0 = true;
        this.OooOo00.close();
        this.OooOOoo.OooO0OO();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.OooOo0;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public String o00000(long j, Charset charset) throws IOException {
        o0000O0(j);
        if (charset != null) {
            return this.OooOOoo.o00000(j, charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public String o000000() throws IOException {
        this.OooOOoo.OooooOO(this.OooOo00);
        return this.OooOOoo.o000000();
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long o000000O(C2848o0Ooo00O c2848o0Ooo00O) throws IOException {
        return OooOOOo(c2848o0Ooo00O, 0L);
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public boolean o00000O0(long j, C2848o0Ooo00O c2848o0Ooo00O) throws IOException {
        return OooOOOO(j, c2848o0Ooo00O, 0, c2848o0Ooo00O.OoooO0());
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public short o00000OO() throws IOException {
        o0000O0(2L);
        return this.OooOOoo.o00000OO();
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long o00000Oo(C2848o0Ooo00O c2848o0Ooo00O, long j) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jO00000Oo = this.OooOOoo.o00000Oo(c2848o0Ooo00O, j);
            if (jO00000Oo != -1) {
                return jO00000Oo;
            }
            C2794o0Oo0Oo c2794o0Oo0Oo = this.OooOOoo;
            long j2 = c2794o0Oo0Oo.OooOo00;
            if (this.OooOo00.Oooo0(c2794o0Oo0Oo, 8192L) == -1) {
                return -1L;
            }
            j = Math.max(j, j2);
        }
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long o00000o0() throws IOException {
        o0000O0(8L);
        return this.OooOOoo.o00000o0();
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long o00000oO(C2848o0Ooo00O c2848o0Ooo00O) throws IOException {
        return o00000Oo(c2848o0Ooo00O, 0L);
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public void o0000O0(long j) throws IOException {
        if (!o00Ooo(j)) {
            throw new EOFException();
        }
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public InterfaceC2799o0Oo0o0O o0000O00() {
        return C0544Eb.OooO0Oo(new C0803Nf(this));
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long o0000OO() throws IOException {
        o0000O0(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!o00Ooo(i2)) {
                break;
            }
            byte bOooo0OO = this.OooOOoo.Oooo0OO(i);
            if ((bOooo0OO < 48 || bOooo0OO > 57) && ((bOooo0OO < 97 || bOooo0OO > 102) && (bOooo0OO < 65 || bOooo0OO > 70))) {
                if (i != 0) {
                    break;
                }
                throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(bOooo0OO)));
            }
            i = i2;
        }
        return this.OooOOoo.o0000OO();
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long o0000OO0(byte b) throws IOException {
        return Oooo0oo(b, 0L, Long.MAX_VALUE);
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public InputStream o0000OOO() {
        return new OooO00o();
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public boolean o00Ooo(long j) throws IOException {
        C2794o0Oo0Oo c2794o0Oo0Oo;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        do {
            c2794o0Oo0Oo = this.OooOOoo;
            if (c2794o0Oo0Oo.OooOo00 >= j) {
                return true;
            }
        } while (this.OooOo00.Oooo0(c2794o0Oo0Oo, 8192L) != -1);
        return false;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public byte[] o0O0O00(long j) throws IOException {
        o0000O0(j);
        return this.OooOOoo.o0O0O00(j);
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public int o0OOO0o() throws IOException {
        o0000O0(4L);
        return this.OooOOoo.o0OOO0o();
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public String o0ooOOo() throws IOException {
        return OoooO(Long.MAX_VALUE);
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public int o0ooOoO(C0443Ac c0443Ac) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        do {
            int iO0OO00O = this.OooOOoo.o0OO00O(c0443Ac, true);
            if (iO0OO00O == -1) {
                return -1;
            }
            if (iO0OO00O != -2) {
                this.OooOOoo.skip(c0443Ac.OooOOoo[iO0OO00O].OoooO0());
                return iO0OO00O;
            }
        } while (this.OooOo00.Oooo0(this.OooOOoo, 8192L) != -1);
        return -1;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public C2848o0Ooo00O ooOO() throws IOException {
        this.OooOOoo.OooooOO(this.OooOo00);
        return this.OooOOoo.ooOO();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        C2794o0Oo0Oo c2794o0Oo0Oo = this.OooOOoo;
        if (c2794o0Oo0Oo.OooOo00 == 0 && this.OooOo00.Oooo0(c2794o0Oo0Oo, 8192L) == -1) {
            return -1;
        }
        return this.OooOOoo.read(byteBuffer);
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public byte readByte() throws IOException {
        o0000O0(1L);
        return this.OooOOoo.readByte();
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public void readFully(byte[] bArr) throws IOException {
        try {
            o0000O0(bArr.length);
            this.OooOOoo.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                C2794o0Oo0Oo c2794o0Oo0Oo = this.OooOOoo;
                long j = c2794o0Oo0Oo.OooOo00;
                if (j <= 0) {
                    throw e;
                }
                int i2 = c2794o0Oo0Oo.read(bArr, i, (int) j);
                if (i2 == -1) {
                    throw new AssertionError();
                }
                i += i2;
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public int readInt() throws IOException {
        o0000O0(4L);
        return this.OooOOoo.readInt();
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public long readLong() throws IOException {
        o0000O0(8L);
        return this.OooOOoo.readLong();
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public short readShort() throws IOException {
        o0000O0(2L);
        return this.OooOOoo.readShort();
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public void skip(long j) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            C2794o0Oo0Oo c2794o0Oo0Oo = this.OooOOoo;
            if (c2794o0Oo0Oo.OooOo00 == 0 && this.OooOo00.Oooo0(c2794o0Oo0Oo, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.OooOOoo.o00000oo());
            this.OooOOoo.skip(jMin);
            j -= jMin;
        }
    }

    public String toString() {
        return "buffer(" + this.OooOo00 + C5333v7.OooO0Oo;
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // com.ninja.engine.InterfaceC2799o0Oo0o0O
    public int read(byte[] bArr, int i, int i2) throws IOException {
        long j = i2;
        C1539eF.OooO0O0(bArr.length, i, j);
        C2794o0Oo0Oo c2794o0Oo0Oo = this.OooOOoo;
        if (c2794o0Oo0Oo.OooOo00 == 0 && this.OooOo00.Oooo0(c2794o0Oo0Oo, 8192L) == -1) {
            return -1;
        }
        return this.OooOOoo.read(bArr, i, (int) Math.min(j, this.OooOOoo.OooOo00));
    }
}
