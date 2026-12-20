package com.ninja.engine;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.ninja.engine.o0Oo0Ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2797o0Oo0Ooo extends OutputStream {

    @InterfaceC1485da
    public final OutputStream OooOOoo;
    public InterfaceC2573o00oooOO OooOo0;
    public byte[] OooOo00;
    public int OooOo0O;

    public C2797o0Oo0Ooo(@InterfaceC1485da OutputStream outputStream, @InterfaceC1485da InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
        this(outputStream, interfaceC2573o00oooOO, 65536);
    }

    public final void OooO00o() throws IOException {
        int i = this.OooOo0O;
        if (i > 0) {
            this.OooOOoo.write(this.OooOo00, 0, i);
            this.OooOo0O = 0;
        }
    }

    public final void OooO0O0() throws IOException {
        if (this.OooOo0O == this.OooOo00.length) {
            OooO00o();
        }
    }

    public final void OooO0OO() {
        byte[] bArr = this.OooOo00;
        if (bArr != null) {
            this.OooOo0.OooO0Oo(bArr);
            this.OooOo00 = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.OooOOoo.close();
            OooO0OO();
        } catch (Throwable th) {
            this.OooOOoo.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        OooO00o();
        this.OooOOoo.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.OooOo00;
        int i2 = this.OooOo0O;
        this.OooOo0O = i2 + 1;
        bArr[i2] = (byte) i;
        OooO0O0();
    }

    @PH
    public C2797o0Oo0Ooo(@InterfaceC1485da OutputStream outputStream, InterfaceC2573o00oooOO interfaceC2573o00oooOO, int i) {
        this.OooOOoo = outputStream;
        this.OooOo0 = interfaceC2573o00oooOO;
        this.OooOo00 = (byte[]) interfaceC2573o00oooOO.OooO0o(i, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(@InterfaceC1485da byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(@InterfaceC1485da byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            int i6 = this.OooOo0O;
            if (i6 == 0 && i4 >= this.OooOo00.length) {
                this.OooOOoo.write(bArr, i5, i4);
                return;
            }
            int iMin = Math.min(i4, this.OooOo00.length - i6);
            System.arraycopy(bArr, i5, this.OooOo00, this.OooOo0O, iMin);
            this.OooOo0O += iMin;
            i3 += iMin;
            OooO0O0();
        } while (i3 < i2);
    }
}
