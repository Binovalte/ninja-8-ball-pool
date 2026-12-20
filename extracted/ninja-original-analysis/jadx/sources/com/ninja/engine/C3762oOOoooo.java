package com.ninja.engine;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.ninja.engine.oOOoooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4543ooOOO0oo
public final class C3762oOOoooo extends OutputStream {

    @InterfaceC1993ka
    public final OutputStream OooOOoo;

    @InterfaceC1993ka
    public final byte[] OooOo;
    public boolean OooOo0;

    @InterfaceC1993ka
    public final C2680o0O0ooO0 OooOo00;
    public int OooOo0O;

    @InterfaceC1993ka
    public final byte[] OooOo0o;
    public int OooOoO0;

    public C3762oOOoooo(@InterfaceC1993ka OutputStream outputStream, @InterfaceC1993ka C2680o0O0ooO0 c2680o0O0ooO0) {
        C4897ooooo0.OooOOOo(outputStream, "output");
        C4897ooooo0.OooOOOo(c2680o0O0ooO0, "base64");
        this.OooOOoo = outputStream;
        this.OooOo00 = c2680o0O0ooO0;
        this.OooOo0O = c2680o0O0ooO0.OooOooO() ? 76 : -1;
        this.OooOo0o = new byte[1024];
        this.OooOo = new byte[3];
    }

    public final void OooO00o() throws IOException {
        if (this.OooOo0) {
            throw new IOException("The output stream is closed.");
        }
    }

    public final int OooO0O0(byte[] bArr, int i, int i2) {
        int iMin = Math.min(3 - this.OooOoO0, i2 - i);
        C2602o0O000o0.o0ooOOo(bArr, this.OooOo, this.OooOoO0, i, i + iMin);
        int i3 = this.OooOoO0 + iMin;
        this.OooOoO0 = i3;
        if (i3 == 3) {
            OooO0OO();
        }
        return iMin;
    }

    public final void OooO0OO() {
        if (OooO0Oo(this.OooOo, 0, this.OooOoO0) != 4) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.OooOoO0 = 0;
    }

    public final int OooO0Oo(byte[] bArr, int i, int i2) throws IOException {
        int iOooOo00 = this.OooOo00.OooOo00(bArr, this.OooOo0o, 0, i, i2);
        if (this.OooOo0O == 0) {
            this.OooOOoo.write(C2680o0O0ooO0.OooO0OO.Oooo00o());
            this.OooOo0O = 76;
            if (iOooOo00 > 76) {
                throw new IllegalStateException("Check failed.".toString());
            }
        }
        this.OooOOoo.write(this.OooOo0o, 0, iOooOo00);
        this.OooOo0O -= iOooOo00;
        return iOooOo00;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.OooOo0) {
            return;
        }
        this.OooOo0 = true;
        if (this.OooOoO0 != 0) {
            OooO0OO();
        }
        this.OooOOoo.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        OooO00o();
        this.OooOOoo.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        OooO00o();
        byte[] bArr = this.OooOo;
        int i2 = this.OooOoO0;
        int i3 = i2 + 1;
        this.OooOoO0 = i3;
        bArr[i2] = (byte) i;
        if (i3 == 3) {
            OooO0OO();
        }
    }

    @Override // java.io.OutputStream
    public void write(@InterfaceC1993ka byte[] bArr, int i, int i2) throws IOException {
        int i3;
        C4897ooooo0.OooOOOo(bArr, ExecutorServiceC4317oo0o0OOO.OooOo00);
        OooO00o();
        if (i < 0 || i2 < 0 || (i3 = i + i2) > bArr.length) {
            throw new IndexOutOfBoundsException("offset: " + i + ", length: " + i2 + ", source size: " + bArr.length);
        }
        if (i2 == 0) {
            return;
        }
        int i4 = this.OooOoO0;
        if (i4 >= 3) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (i4 != 0) {
            i += OooO0O0(bArr, i, i3);
            if (this.OooOoO0 != 0) {
                return;
            }
        }
        while (i + 3 <= i3) {
            int iMin = Math.min((this.OooOo00.OooOooO() ? this.OooOo0O : this.OooOo0o.length) / 4, (i3 - i) / 3);
            int i5 = (iMin * 3) + i;
            if (OooO0Oo(bArr, i, i5) != iMin * 4) {
                throw new IllegalStateException("Check failed.".toString());
            }
            i = i5;
        }
        C2602o0O000o0.o0ooOOo(bArr, this.OooOo, 0, i, i3);
        this.OooOoO0 = i3 - i;
    }
}
