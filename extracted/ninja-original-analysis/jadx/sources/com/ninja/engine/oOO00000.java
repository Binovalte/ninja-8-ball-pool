package com.ninja.engine;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4543ooOOO0oo
public final class oOO00000 extends InputStream {

    @InterfaceC1993ka
    public final InputStream OooOOoo;

    @InterfaceC1993ka
    public final byte[] OooOo;
    public boolean OooOo0;

    @InterfaceC1993ka
    public final C2680o0O0ooO0 OooOo00;
    public boolean OooOo0O;

    @InterfaceC1993ka
    public final byte[] OooOo0o;
    public int OooOoO;

    @InterfaceC1993ka
    public final byte[] OooOoO0;
    public int OooOoOO;

    public oOO00000(@InterfaceC1993ka InputStream inputStream, @InterfaceC1993ka C2680o0O0ooO0 c2680o0O0ooO0) {
        C4897ooooo0.OooOOOo(inputStream, "input");
        C4897ooooo0.OooOOOo(c2680o0O0ooO0, "base64");
        this.OooOOoo = inputStream;
        this.OooOo00 = c2680o0O0ooO0;
        this.OooOo0o = new byte[1];
        this.OooOo = new byte[1024];
        this.OooOoO0 = new byte[1024];
    }

    public final void OooO00o(byte[] bArr, int i, int i2) {
        byte[] bArr2 = this.OooOoO0;
        int i3 = this.OooOoO;
        C2602o0O000o0.o0ooOOo(bArr2, bArr, i, i3, i3 + i2);
        this.OooOoO += i2;
        OooO0oo();
    }

    public final int OooO0O0(byte[] bArr, int i, int i2, int i3) {
        int i4 = this.OooOoOO;
        this.OooOoOO = i4 + this.OooOo00.OooOOO(this.OooOo, this.OooOoO0, i4, 0, i3);
        int iMin = Math.min(OooO0OO(), i2 - i);
        OooO00o(bArr, i, iMin);
        OooOO0();
        return iMin;
    }

    public final int OooO0OO() {
        return this.OooOoOO - this.OooOoO;
    }

    public final int OooO0Oo(int i) throws IOException {
        this.OooOo[i] = C2680o0O0ooO0.OooO0oo;
        if ((i & 3) != 2) {
            return i + 1;
        }
        int iOooO0o0 = OooO0o0();
        if (iOooO0o0 >= 0) {
            this.OooOo[i + 1] = (byte) iOooO0o0;
        }
        return i + 2;
    }

    public final int OooO0o0() throws IOException {
        int i;
        if (!this.OooOo00.OooOooO()) {
            return this.OooOOoo.read();
        }
        do {
            i = this.OooOOoo.read();
            if (i == -1) {
                break;
            }
        } while (!C2682o0O0ooo.OooO0oO(i));
        return i;
    }

    public final void OooO0oo() {
        if (this.OooOoO == this.OooOoOO) {
            this.OooOoO = 0;
            this.OooOoOO = 0;
        }
    }

    public final void OooOO0() {
        byte[] bArr = this.OooOoO0;
        int length = bArr.length;
        int i = this.OooOoOO;
        if ((this.OooOo.length / 4) * 3 > length - i) {
            C2602o0O000o0.o0ooOOo(bArr, bArr, 0, this.OooOoO, i);
            this.OooOoOO -= this.OooOoO;
            this.OooOoO = 0;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.OooOo0) {
            return;
        }
        this.OooOo0 = true;
        this.OooOOoo.close();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i = this.OooOoO;
        if (i < this.OooOoOO) {
            int i2 = this.OooOoO0[i] & 255;
            this.OooOoO = i + 1;
            OooO0oo();
            return i2;
        }
        int i3 = read(this.OooOo0o, 0, 1);
        if (i3 == -1) {
            return -1;
        }
        if (i3 == 1) {
            return this.OooOo0o[0] & 255;
        }
        throw new IllegalStateException("Unreachable".toString());
    }

    @Override // java.io.InputStream
    public int read(@InterfaceC1993ka byte[] bArr, int i, int i2) throws IOException {
        int i3;
        boolean z;
        boolean z2;
        C4897ooooo0.OooOOOo(bArr, "destination");
        if (i < 0 || i2 < 0 || (i3 = i + i2) > bArr.length) {
            throw new IndexOutOfBoundsException("offset: " + i + ", length: " + i2 + ", buffer size: " + bArr.length);
        }
        if (this.OooOo0) {
            throw new IOException("The input stream is closed.");
        }
        if (this.OooOo0O) {
            return -1;
        }
        if (i2 == 0) {
            return 0;
        }
        if (OooO0OO() >= i2) {
            OooO00o(bArr, i, i2);
            return i2;
        }
        int iOooO0OO = (((i2 - OooO0OO()) + 2) / 3) * 4;
        int iOooO0O0 = i;
        while (true) {
            z = this.OooOo0O;
            if (z || iOooO0OO <= 0) {
                break;
            }
            int iMin = Math.min(this.OooOo.length, iOooO0OO);
            int iOooO0Oo = 0;
            while (true) {
                z2 = this.OooOo0O;
                if (z2 || iOooO0Oo >= iMin) {
                    break;
                }
                int iOooO0o0 = OooO0o0();
                if (iOooO0o0 != -1) {
                    if (iOooO0o0 != 61) {
                        this.OooOo[iOooO0Oo] = (byte) iOooO0o0;
                        iOooO0Oo++;
                    } else {
                        iOooO0Oo = OooO0Oo(iOooO0Oo);
                    }
                }
                this.OooOo0O = true;
            }
            if (!z2 && iOooO0Oo != iMin) {
                throw new IllegalStateException("Check failed.".toString());
            }
            iOooO0OO -= iOooO0Oo;
            iOooO0O0 += OooO0O0(bArr, iOooO0O0, i3, iOooO0Oo);
        }
        if (iOooO0O0 == i && z) {
            return -1;
        }
        return iOooO0O0 - i;
    }
}
