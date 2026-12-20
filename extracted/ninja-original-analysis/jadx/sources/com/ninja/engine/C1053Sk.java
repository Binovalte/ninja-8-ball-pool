package com.ninja.engine;

import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.ninja.engine.Sk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1053Sk implements InterfaceC2798o0Oo0o00 {
    public final C2794o0Oo0Oo OooOOoo = new C2794o0Oo0Oo();
    public boolean OooOo0;
    public final InterfaceC5498xt OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.Sk$OooO00o */
    public class OooO00o extends OutputStream {
        public OooO00o() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws Throwable {
            C1053Sk.this.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            C1053Sk c1053Sk = C1053Sk.this;
            if (c1053Sk.OooOo0) {
                return;
            }
            c1053Sk.flush();
        }

        public String toString() {
            return C1053Sk.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            C1053Sk c1053Sk = C1053Sk.this;
            if (c1053Sk.OooOo0) {
                throw new IOException("closed");
            }
            c1053Sk.OooOOoo.Oooo00o((byte) i);
            C1053Sk.this.OoooO00();
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            C1053Sk c1053Sk = C1053Sk.this;
            if (c1053Sk.OooOo0) {
                throw new IOException("closed");
            }
            c1053Sk.OooOOoo.OooO(bArr, i, i2);
            C1053Sk.this.OoooO00();
        }
    }

    public C1053Sk(InterfaceC5498xt interfaceC5498xt) {
        if (interfaceC5498xt == null) {
            throw new NullPointerException("sink == null");
        }
        this.OooOo00 = interfaceC5498xt;
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public InterfaceC2798o0Oo0o00 OooO(byte[] bArr, int i, int i2) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        this.OooOOoo.OooO(bArr, i, i2);
        return OoooO00();
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public C2794o0Oo0Oo OooO0o() {
        return this.OooOOoo;
    }

    @Override // com.ninja.engine.InterfaceC5498xt
    public Iz OooO0oO() {
        return this.OooOo00.OooO0oO();
    }

    @Override // com.ninja.engine.InterfaceC5498xt
    public void OooOOO(C2794o0Oo0Oo c2794o0Oo0Oo, long j) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        this.OooOOoo.OooOOO(c2794o0Oo0Oo, j);
        OoooO00();
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public InterfaceC2798o0Oo0o00 OooOo(int i) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        this.OooOOoo.OooOo(i);
        return OoooO00();
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public InterfaceC2798o0Oo0o00 OooOo0() throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        long jO00000oo = this.OooOOoo.o00000oo();
        if (jO00000oo > 0) {
            this.OooOo00.OooOOO(this.OooOOoo, jO00000oo);
        }
        return this;
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public InterfaceC2798o0Oo0o00 OooOo0O(int i) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        this.OooOOoo.OooOo0O(i);
        return OoooO00();
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public InterfaceC2798o0Oo0o00 OooOo0o(int i) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        this.OooOOoo.OooOo0o(i);
        return OoooO00();
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public InterfaceC2798o0Oo0o00 OooOoO(long j) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        this.OooOOoo.OooOoO(j);
        return OoooO00();
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public InterfaceC2798o0Oo0o00 OooOoo(InterfaceC1509du interfaceC1509du, long j) throws IOException {
        while (j > 0) {
            long jOooo0 = interfaceC1509du.Oooo0(this.OooOOoo, j);
            if (jOooo0 == -1) {
                throw new EOFException();
            }
            j -= jOooo0;
            OoooO00();
        }
        return this;
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public InterfaceC2798o0Oo0o00 Oooo000(int i) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        this.OooOOoo.Oooo000(i);
        return OoooO00();
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public InterfaceC2798o0Oo0o00 Oooo00o(int i) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        this.OooOOoo.Oooo00o(i);
        return OoooO00();
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public InterfaceC2798o0Oo0o00 OoooO00() throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        long jOooO0o0 = this.OooOOoo.OooO0o0();
        if (jOooO0o0 > 0) {
            this.OooOo00.OooOOO(this.OooOOoo, jOooO0o0);
        }
        return this;
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public InterfaceC2798o0Oo0o00 OoooOOo(int i) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        this.OooOOoo.OoooOOo(i);
        return OoooO00();
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public InterfaceC2798o0Oo0o00 OoooOoo(String str) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        this.OooOOoo.OoooOoo(str);
        return OoooO00();
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public long OooooOO(InterfaceC1509du interfaceC1509du) throws IOException {
        if (interfaceC1509du == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long jOooo0 = interfaceC1509du.Oooo0(this.OooOOoo, 8192L);
            if (jOooo0 == -1) {
                return j;
            }
            j += jOooo0;
            OoooO00();
        }
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public InterfaceC2798o0Oo0o00 Ooooooo(String str, int i, int i2) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        this.OooOOoo.Ooooooo(str, i, i2);
        return OoooO00();
    }

    @Override // com.ninja.engine.InterfaceC5498xt, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.OooOo0) {
            return;
        }
        C2794o0Oo0Oo c2794o0Oo0Oo = this.OooOOoo;
        long j = c2794o0Oo0Oo.OooOo00;
        if (j > 0) {
            this.OooOo00.OooOOO(c2794o0Oo0Oo, j);
        }
        th = null;
        try {
            this.OooOo00.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.OooOo0 = true;
        if (th != null) {
            C1539eF.OooO0o(th);
        }
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00, com.ninja.engine.InterfaceC5498xt, java.io.Flushable
    public void flush() throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        C2794o0Oo0Oo c2794o0Oo0Oo = this.OooOOoo;
        long j = c2794o0Oo0Oo.OooOo00;
        if (j > 0) {
            this.OooOo00.OooOOO(c2794o0Oo0Oo, j);
        }
        this.OooOo00.flush();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.OooOo0;
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public InterfaceC2798o0Oo0o00 o000000o(byte[] bArr) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        this.OooOOoo.o000000o(bArr);
        return OoooO00();
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public InterfaceC2798o0Oo0o00 o0000O0O(long j) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        this.OooOOoo.o0000O0O(j);
        return OoooO00();
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public InterfaceC2798o0Oo0o00 o0000oO(long j) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        this.OooOOoo.o0000oO(j);
        return OoooO00();
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public InterfaceC2798o0Oo0o00 o0000oo(String str, int i, int i2, Charset charset) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        this.OooOOoo.o0000oo(str, i, i2, charset);
        return OoooO00();
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public OutputStream o000OO() {
        return new OooO00o();
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public InterfaceC2798o0Oo0o00 o00O0O(String str, Charset charset) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        this.OooOOoo.o00O0O(str, charset);
        return OoooO00();
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public InterfaceC2798o0Oo0o00 o0OoOo0(long j) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        this.OooOOoo.o0OoOo0(j);
        return OoooO00();
    }

    @Override // com.ninja.engine.InterfaceC2798o0Oo0o00
    public InterfaceC2798o0Oo0o00 o0ooOO0(C2848o0Ooo00O c2848o0Ooo00O) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        this.OooOOoo.o0ooOO0(c2848o0Ooo00O);
        return OoooO00();
    }

    public String toString() {
        return "buffer(" + this.OooOo00 + C5333v7.OooO0Oo;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (this.OooOo0) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.OooOOoo.write(byteBuffer);
        OoooO00();
        return iWrite;
    }
}
