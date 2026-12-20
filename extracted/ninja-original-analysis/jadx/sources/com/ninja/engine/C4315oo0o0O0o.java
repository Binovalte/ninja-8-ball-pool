package com.ninja.engine;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.oo0o0O0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4315oo0o0O0o {
    public static final int OooO = 59;
    public static final int OooO0o = 255;
    public static final String OooO0o0 = "GifHeaderParser";
    public static final int OooO0oO = 44;
    public static final int OooO0oo = 33;
    public static final int OooOO0 = 249;
    public static final int OooOO0O = 255;
    public static final int OooOO0o = 254;
    public static final int OooOOO = 28;
    public static final int OooOOO0 = 1;
    public static final int OooOOOO = 2;
    public static final int OooOOOo = 1;
    public static final int OooOOo = 64;
    public static final int OooOOo0 = 128;
    public static final int OooOOoo = 7;
    public static final int OooOo = 256;
    public static final int OooOo0 = 7;
    public static final int OooOo00 = 128;
    public static final int OooOo0O = 2;
    public static final int OooOo0o = 10;
    public ByteBuffer OooO0O0;
    public C4313oo0o0O00 OooO0OO;
    public final byte[] OooO00o = new byte[256];
    public int OooO0Oo = 0;

    public final void OooO() {
        OooOO0(Integer.MAX_VALUE);
    }

    public void OooO00o() {
        this.OooO0O0 = null;
        this.OooO0OO = null;
    }

    public final boolean OooO0O0() {
        return this.OooO0OO.OooO0O0 != 0;
    }

    public boolean OooO0OO() {
        OooOO0o();
        if (!OooO0O0()) {
            OooOO0(2);
        }
        return this.OooO0OO.OooO0OO > 1;
    }

    @InterfaceC1485da
    public C4313oo0o0O00 OooO0Oo() {
        if (this.OooO0O0 == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (OooO0O0()) {
            return this.OooO0OO;
        }
        OooOO0o();
        if (!OooO0O0()) {
            OooO();
            C4313oo0o0O00 c4313oo0o0O00 = this.OooO0OO;
            if (c4313oo0o0O00.OooO0OO < 0) {
                c4313oo0o0O00.OooO0O0 = 1;
            }
        }
        return this.OooO0OO;
    }

    public final void OooO0o() {
        this.OooO0OO.OooO0Oo.OooO00o = OooOOOO();
        this.OooO0OO.OooO0Oo.OooO0O0 = OooOOOO();
        this.OooO0OO.OooO0Oo.OooO0OO = OooOOOO();
        this.OooO0OO.OooO0Oo.OooO0Oo = OooOOOO();
        int iOooO0o0 = OooO0o0();
        boolean z = (iOooO0o0 & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iOooO0o0 & 7) + 1);
        C4308oo0o00o0 c4308oo0o00o0 = this.OooO0OO.OooO0Oo;
        c4308oo0o00o0.OooO0o0 = (iOooO0o0 & 64) != 0;
        if (z) {
            c4308oo0o00o0.OooOO0O = OooO0oo(iPow);
        } else {
            c4308oo0o00o0.OooOO0O = null;
        }
        this.OooO0OO.OooO0Oo.OooOO0 = this.OooO0O0.position();
        OooOo00();
        if (OooO0O0()) {
            return;
        }
        C4313oo0o0O00 c4313oo0o0O00 = this.OooO0OO;
        c4313oo0o0O00.OooO0OO++;
        c4313oo0o0O00.OooO0o0.add(c4313oo0o0O00.OooO0Oo);
    }

    public final int OooO0o0() {
        try {
            return this.OooO0O0.get() & 255;
        } catch (Exception unused) {
            this.OooO0OO.OooO0O0 = 1;
            return 0;
        }
    }

    public final void OooO0oO() {
        int iOooO0o0 = OooO0o0();
        this.OooO0Oo = iOooO0o0;
        if (iOooO0o0 <= 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int i3 = this.OooO0Oo;
                if (i >= i3) {
                    return;
                }
                i2 = i3 - i;
                this.OooO0O0.get(this.OooO00o, i, i2);
                i += i2;
            } catch (Exception unused) {
                if (Log.isLoggable(OooO0o0, 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Error Reading Block n: ");
                    sb.append(i);
                    sb.append(" count: ");
                    sb.append(i2);
                    sb.append(" blockSize: ");
                    sb.append(this.OooO0Oo);
                }
                this.OooO0OO.OooO0O0 = 1;
                return;
            }
        }
    }

    @InterfaceC0711Ka
    public final int[] OooO0oo(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.OooO0O0.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = bArr[i3] & 255;
                int i5 = i3 + 2;
                int i6 = bArr[i3 + 1] & 255;
                i3 += 3;
                int i7 = i2 + 1;
                iArr[i2] = (i6 << 8) | (i4 << 16) | C1864jG.OooOoO0 | (bArr[i5] & 255);
                i2 = i7;
            }
        } catch (BufferUnderflowException unused) {
            Log.isLoggable(OooO0o0, 3);
            this.OooO0OO.OooO0O0 = 1;
        }
        return iArr;
    }

    public final void OooOO0(int i) {
        boolean z = false;
        while (!z && !OooO0O0() && this.OooO0OO.OooO0OO <= i) {
            int iOooO0o0 = OooO0o0();
            if (iOooO0o0 == 33) {
                int iOooO0o1 = OooO0o0();
                if (iOooO0o1 != 1) {
                    if (iOooO0o1 == 249) {
                        this.OooO0OO.OooO0Oo = new C4308oo0o00o0();
                        OooOO0O();
                    } else if (iOooO0o1 != 254 && iOooO0o1 == 255) {
                        OooO0oO();
                        StringBuilder sb = new StringBuilder();
                        for (int i2 = 0; i2 < 11; i2++) {
                            sb.append((char) this.OooO00o[i2]);
                        }
                        if (sb.toString().equals("NETSCAPE2.0")) {
                            OooOOO();
                        }
                    }
                }
                OooOOoo();
            } else if (iOooO0o0 == 44) {
                C4313oo0o0O00 c4313oo0o0O00 = this.OooO0OO;
                if (c4313oo0o0O00.OooO0Oo == null) {
                    c4313oo0o0O00.OooO0Oo = new C4308oo0o00o0();
                }
                OooO0o();
            } else if (iOooO0o0 != 59) {
                this.OooO0OO.OooO0O0 = 1;
            } else {
                z = true;
            }
        }
    }

    public final void OooOO0O() {
        OooO0o0();
        int iOooO0o0 = OooO0o0();
        C4308oo0o00o0 c4308oo0o00o0 = this.OooO0OO.OooO0Oo;
        int i = (iOooO0o0 & 28) >> 2;
        c4308oo0o00o0.OooO0oO = i;
        if (i == 0) {
            c4308oo0o00o0.OooO0oO = 1;
        }
        c4308oo0o00o0.OooO0o = (iOooO0o0 & 1) != 0;
        int iOooOOOO = OooOOOO();
        if (iOooOOOO < 2) {
            iOooOOOO = 10;
        }
        C4308oo0o00o0 c4308oo0o00o1 = this.OooO0OO.OooO0Oo;
        c4308oo0o00o1.OooO = iOooOOOO * 10;
        c4308oo0o00o1.OooO0oo = OooO0o0();
        OooO0o0();
    }

    public final void OooOO0o() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) OooO0o0());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.OooO0OO.OooO0O0 = 1;
            return;
        }
        OooOOO0();
        if (!this.OooO0OO.OooO0oo || OooO0O0()) {
            return;
        }
        C4313oo0o0O00 c4313oo0o0O00 = this.OooO0OO;
        c4313oo0o0O00.OooO00o = OooO0oo(c4313oo0o0O00.OooO);
        C4313oo0o0O00 c4313oo0o0O01 = this.OooO0OO;
        c4313oo0o0O01.OooOO0o = c4313oo0o0O01.OooO00o[c4313oo0o0O01.OooOO0];
    }

    public final void OooOOO() {
        do {
            OooO0oO();
            byte[] bArr = this.OooO00o;
            if (bArr[0] == 1) {
                this.OooO0OO.OooOOO0 = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.OooO0Oo <= 0) {
                return;
            }
        } while (!OooO0O0());
    }

    public final void OooOOO0() {
        this.OooO0OO.OooO0o = OooOOOO();
        this.OooO0OO.OooO0oO = OooOOOO();
        int iOooO0o0 = OooO0o0();
        C4313oo0o0O00 c4313oo0o0O00 = this.OooO0OO;
        c4313oo0o0O00.OooO0oo = (iOooO0o0 & 128) != 0;
        c4313oo0o0O00.OooO = (int) Math.pow(2.0d, (iOooO0o0 & 7) + 1);
        this.OooO0OO.OooOO0 = OooO0o0();
        this.OooO0OO.OooOO0O = OooO0o0();
    }

    public final int OooOOOO() {
        return this.OooO0O0.getShort();
    }

    public final void OooOOOo() {
        this.OooO0O0 = null;
        Arrays.fill(this.OooO00o, (byte) 0);
        this.OooO0OO = new C4313oo0o0O00();
        this.OooO0Oo = 0;
    }

    public C4315oo0o0O0o OooOOo(@InterfaceC0711Ka byte[] bArr) {
        if (bArr != null) {
            OooOOo0(ByteBuffer.wrap(bArr));
        } else {
            this.OooO0O0 = null;
            this.OooO0OO.OooO0O0 = 2;
        }
        return this;
    }

    public C4315oo0o0O0o OooOOo0(@InterfaceC1485da ByteBuffer byteBuffer) {
        OooOOOo();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.OooO0O0 = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.OooO0O0.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    public final void OooOOoo() {
        int iOooO0o0;
        do {
            iOooO0o0 = OooO0o0();
            this.OooO0O0.position(Math.min(this.OooO0O0.position() + iOooO0o0, this.OooO0O0.limit()));
        } while (iOooO0o0 > 0);
    }

    public final void OooOo00() {
        OooO0o0();
        OooOOoo();
    }
}
