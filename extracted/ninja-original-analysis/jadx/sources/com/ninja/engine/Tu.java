package com.ninja.engine;

import android.graphics.Bitmap;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class Tu implements InterfaceC4298oo0o00 {
    public static final String OooOoOO = "Tu";
    public static final int OooOoo = -1;
    public static final int OooOoo0 = 4096;
    public static final int OooOooO = -1;
    public static final int OooOooo = 4;
    public static final int Oooo000 = 255;

    @InterfaceC3158oO0000O
    public static final int Oooo00O = 0;
    public ByteBuffer OooO;

    @InterfaceC3158oO0000O
    public int[] OooO0o;

    @InterfaceC3158oO0000O
    public final int[] OooO0oO;
    public final InterfaceC4298oo0o00.OooO00o OooO0oo;
    public byte[] OooOO0;
    public C4315oo0o0O0o OooOO0O;
    public short[] OooOO0o;
    public byte[] OooOOO;
    public byte[] OooOOO0;
    public byte[] OooOOOO;

    @InterfaceC3158oO0000O
    public int[] OooOOOo;
    public C4313oo0o0O00 OooOOo;
    public int OooOOo0;
    public Bitmap OooOOoo;
    public int OooOo;
    public int OooOo0;
    public boolean OooOo00;
    public int OooOo0O;
    public int OooOo0o;

    @InterfaceC1485da
    public Bitmap.Config OooOoO;

    @InterfaceC0711Ka
    public Boolean OooOoO0;

    public Tu(@InterfaceC1485da InterfaceC4298oo0o00.OooO00o oooO00o) {
        this.OooO0oO = new int[256];
        this.OooOoO = Bitmap.Config.ARGB_8888;
        this.OooO0oo = oooO00o;
        this.OooOOo = new C4313oo0o0O00();
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public void OooO(@InterfaceC1485da Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.OooOoO = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int OooO00o() {
        return this.OooOOo.OooO0oO;
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int OooO0O0() {
        return this.OooOOo.OooO0o;
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    @InterfaceC0711Ka
    public synchronized Bitmap OooO0OO() {
        try {
            if (this.OooOOo.OooO0OO <= 0 || this.OooOOo0 < 0) {
                if (Log.isLoggable(OooOoOO, 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Unable to decode frame, frameCount=");
                    sb.append(this.OooOOo.OooO0OO);
                    sb.append(", framePointer=");
                    sb.append(this.OooOOo0);
                }
                this.OooOo0 = 1;
            }
            int i = this.OooOo0;
            if (i != 1 && i != 2) {
                this.OooOo0 = 0;
                if (this.OooOO0 == null) {
                    this.OooOO0 = this.OooO0oo.OooO0o0(255);
                }
                C4308oo0o00o0 c4308oo0o00o0 = this.OooOOo.OooO0o0.get(this.OooOOo0);
                int i2 = this.OooOOo0 - 1;
                C4308oo0o00o0 c4308oo0o00o1 = i2 >= 0 ? this.OooOOo.OooO0o0.get(i2) : null;
                int[] iArr = c4308oo0o00o0.OooOO0O;
                if (iArr == null) {
                    iArr = this.OooOOo.OooO00o;
                }
                this.OooO0o = iArr;
                if (iArr == null) {
                    if (Log.isLoggable(OooOoOO, 3)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("No valid color table found for frame #");
                        sb2.append(this.OooOOo0);
                    }
                    this.OooOo0 = 1;
                    return null;
                }
                if (c4308oo0o00o0.OooO0o) {
                    System.arraycopy(iArr, 0, this.OooO0oO, 0, iArr.length);
                    int[] iArr2 = this.OooO0oO;
                    this.OooO0o = iArr2;
                    iArr2[c4308oo0o00o0.OooO0oo] = 0;
                    if (c4308oo0o00o0.OooO0oO == 2 && this.OooOOo0 == 0) {
                        this.OooOoO0 = Boolean.TRUE;
                    }
                }
                return OooOoo(c4308oo0o00o0, c4308oo0o00o1);
            }
            if (Log.isLoggable(OooOoOO, 3)) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Unable to decode frame, status=");
                sb3.append(this.OooOo0);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public void OooO0Oo() {
        this.OooOOo0 = (this.OooOOo0 + 1) % this.OooOOo.OooO0OO;
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int OooO0o() {
        int i;
        if (this.OooOOo.OooO0OO <= 0 || (i = this.OooOOo0) < 0) {
            return 0;
        }
        return OooOO0(i);
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int OooO0o0() {
        return this.OooOOo.OooO0OO;
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public synchronized void OooO0oO(@InterfaceC1485da C4313oo0o0O00 c4313oo0o0O00, @InterfaceC1485da ByteBuffer byteBuffer) {
        OooO0oo(c4313oo0o0O00, byteBuffer, 1);
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public synchronized void OooO0oo(@InterfaceC1485da C4313oo0o0O00 c4313oo0o0O00, @InterfaceC1485da ByteBuffer byteBuffer, int i) {
        try {
            if (i <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
            }
            int iHighestOneBit = Integer.highestOneBit(i);
            this.OooOo0 = 0;
            this.OooOOo = c4313oo0o0O00;
            this.OooOOo0 = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.OooO = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.OooO.order(ByteOrder.LITTLE_ENDIAN);
            this.OooOo00 = false;
            Iterator<C4308oo0o00o0> it = c4313oo0o0O00.OooO0o0.iterator();
            while (it.hasNext()) {
                if (it.next().OooO0oO == 3) {
                    this.OooOo00 = true;
                    break;
                }
            }
            this.OooOo0O = iHighestOneBit;
            int i2 = c4313oo0o0O00.OooO0o;
            this.OooOo = i2 / iHighestOneBit;
            int i3 = c4313oo0o0O00.OooO0oO;
            this.OooOo0o = i3 / iHighestOneBit;
            this.OooOOOO = this.OooO0oo.OooO0o0(i2 * i3);
            this.OooOOOo = this.OooO0oo.OooO0O0(this.OooOo * this.OooOo0o);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int OooOO0(int i) {
        if (i >= 0) {
            C4313oo0o0O00 c4313oo0o0O00 = this.OooOOo;
            if (i < c4313oo0o0O00.OooO0OO) {
                return c4313oo0o0O00.OooO0o0.get(i).OooO;
            }
        }
        return -1;
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public synchronized void OooOO0O(@InterfaceC1485da C4313oo0o0O00 c4313oo0o0O00, @InterfaceC1485da byte[] bArr) {
        OooO0oO(c4313oo0o0O00, ByteBuffer.wrap(bArr));
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    @InterfaceC1485da
    public ByteBuffer OooOO0o() {
        return this.OooO;
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int OooOOO() {
        return this.OooOOo0;
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public void OooOOO0() {
        this.OooOOo0 = -1;
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int OooOOOO() {
        return this.OooOOo.OooOOO0;
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int OooOOOo() {
        return this.OooOo0;
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int OooOOo() {
        return this.OooO.limit() + this.OooOOOO.length + (this.OooOOOo.length * 4);
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int OooOOo0(@InterfaceC0711Ka InputStream inputStream, int i) {
        if (inputStream != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i > 0 ? i + 4096 : 16384);
                byte[] bArr = new byte[16384];
                while (true) {
                    int i2 = inputStream.read(bArr, 0, 16384);
                    if (i2 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                }
                byteArrayOutputStream.flush();
                read(byteArrayOutputStream.toByteArray());
            } catch (IOException unused) {
            }
        } else {
            this.OooOo0 = 2;
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused2) {
            }
        }
        return this.OooOo0;
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int OooOOoo() {
        int i = this.OooOOo.OooOOO0;
        if (i == -1) {
            return 1;
        }
        if (i == 0) {
            return 0;
        }
        return i + 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v15, types: [short] */
    /* JADX WARN: Type inference failed for: r7v17 */
    public final void OooOo(C4308oo0o00o0 c4308oo0o00o0) {
        int i;
        int i2;
        short s;
        this = this;
        if (c4308oo0o00o0 != null) {
            this.OooO.position(c4308oo0o00o0.OooOO0);
        }
        if (c4308oo0o00o0 == null) {
            C4313oo0o0O00 c4313oo0o0O00 = this.OooOOo;
            i = c4313oo0o0O00.OooO0o;
            i2 = c4313oo0o0O00.OooO0oO;
        } else {
            i = c4308oo0o00o0.OooO0OO;
            i2 = c4308oo0o00o0.OooO0Oo;
        }
        int i3 = i * i2;
        byte[] bArr = this.OooOOOO;
        if (bArr == null || bArr.length < i3) {
            this.OooOOOO = this.OooO0oo.OooO0o0(i3);
        }
        byte[] bArr2 = this.OooOOOO;
        if (this.OooOO0o == null) {
            this.OooOO0o = new short[4096];
        }
        short[] sArr = this.OooOO0o;
        if (this.OooOOO0 == null) {
            this.OooOOO0 = new byte[4096];
        }
        byte[] bArr3 = this.OooOOO0;
        if (this.OooOOO == null) {
            this.OooOOO = new byte[androidx.fragment.app.OooOO0.Oooo0];
        }
        byte[] bArr4 = this.OooOOO;
        int iOooOoo0 = OooOoo0();
        int i4 = 1 << iOooOoo0;
        int i5 = i4 + 1;
        int i6 = i4 + 2;
        int i7 = iOooOoo0 + 1;
        int i8 = (1 << i7) - 1;
        int i9 = 0;
        for (int i10 = 0; i10 < i4; i10++) {
            sArr[i10] = 0;
            bArr3[i10] = (byte) i10;
        }
        byte[] bArr5 = this.OooOO0;
        int i11 = i7;
        int i12 = i6;
        int i13 = i8;
        int iOooOoOO = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = -1;
        int i19 = 0;
        int i20 = 0;
        while (i9 < i3) {
            if (iOooOoOO == 0) {
                iOooOoOO = OooOoOO();
                if (iOooOoOO <= 0) {
                    this.OooOo0 = 3;
                    break;
                }
                i14 = 0;
            }
            i16 += (bArr5[i14] & 255) << i15;
            i14++;
            iOooOoOO--;
            int i21 = i15 + 8;
            i12 = i12;
            i11 = i11;
            i18 = i18;
            i7 = i7;
            i19 = i19;
            while (true) {
                if (i21 < i11) {
                    i15 = i21;
                    break;
                }
                int i22 = i6;
                int i23 = i16 & i13;
                i16 >>= i11;
                i21 -= i11;
                if (i23 == i4) {
                    i13 = i8;
                    i11 = i7;
                    i12 = i22;
                    i6 = i12;
                    i18 = -1;
                } else {
                    if (i23 == i5) {
                        i15 = i21;
                        i6 = i22;
                        break;
                    }
                    if (i18 == -1) {
                        bArr2[i17] = bArr3[i23];
                        i17++;
                        i9++;
                        i18 = i23;
                        i19 = i18;
                        i6 = i22;
                        i21 = i21;
                    } else {
                        if (i23 >= i12) {
                            bArr4[i20] = (byte) i19;
                            i20++;
                            s = i18;
                        } else {
                            s = i23;
                        }
                        while (s >= i4) {
                            bArr4[i20] = bArr3[s];
                            i20++;
                            s = sArr[s];
                        }
                        i19 = bArr3[s] & 255;
                        byte b = (byte) i19;
                        bArr2[i17] = b;
                        while (true) {
                            i17++;
                            i9++;
                            if (i20 <= 0) {
                                break;
                            }
                            i20--;
                            bArr2[i17] = bArr4[i20];
                        }
                        byte[] bArr6 = bArr4;
                        if (i12 < 4096) {
                            sArr[i12] = (short) i18;
                            bArr3[i12] = b;
                            i12++;
                            if ((i12 & i13) == 0 && i12 < 4096) {
                                i11++;
                                i13 += i12;
                            }
                        }
                        i18 = i23;
                        i6 = i22;
                        i21 = i21;
                        bArr4 = bArr6;
                    }
                }
            }
        }
        Arrays.fill(bArr2, i17, i3, (byte) 0);
    }

    @InterfaceC3158oO0000O
    public final int OooOo0(int i, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = i; i9 < this.OooOo0O + i; i9++) {
            byte[] bArr = this.OooOOOO;
            if (i9 >= bArr.length || i9 >= i2) {
                break;
            }
            int i10 = this.OooO0o[bArr[i9] & 255];
            if (i10 != 0) {
                i4 += (i10 >> 24) & 255;
                i5 += (i10 >> 16) & 255;
                i6 += (i10 >> 8) & 255;
                i7 += i10 & 255;
                i8++;
            }
        }
        int i11 = i + i3;
        for (int i12 = i11; i12 < this.OooOo0O + i11; i12++) {
            byte[] bArr2 = this.OooOOOO;
            if (i12 >= bArr2.length || i12 >= i2) {
                break;
            }
            int i13 = this.OooO0o[bArr2[i12] & 255];
            if (i13 != 0) {
                i4 += (i13 >> 24) & 255;
                i5 += (i13 >> 16) & 255;
                i6 += (i13 >> 8) & 255;
                i7 += i13 & 255;
                i8++;
            }
        }
        if (i8 == 0) {
            return 0;
        }
        return ((i4 / i8) << 24) | ((i5 / i8) << 16) | ((i6 / i8) << 8) | (i7 / i8);
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    @Deprecated
    public int OooOo00() {
        int i = this.OooOOo.OooOOO0;
        if (i == -1) {
            return 1;
        }
        return i;
    }

    public final void OooOo0O(C4308oo0o00o0 c4308oo0o00o0) {
        Boolean bool;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr = this.OooOOOo;
        int i6 = c4308oo0o00o0.OooO0Oo;
        int i7 = this.OooOo0O;
        int i8 = i6 / i7;
        int i9 = c4308oo0o00o0.OooO0O0 / i7;
        int i10 = c4308oo0o00o0.OooO0OO / i7;
        int i11 = c4308oo0o00o0.OooO00o / i7;
        boolean z = this.OooOOo0 == 0;
        int i12 = this.OooOo;
        int i13 = this.OooOo0o;
        byte[] bArr = this.OooOOOO;
        int[] iArr2 = this.OooO0o;
        Boolean bool2 = this.OooOoO0;
        int i14 = 8;
        int i15 = 0;
        int i16 = 0;
        int i17 = 1;
        while (true) {
            bool = bool2;
            if (i16 >= i8) {
                break;
            }
            if (c4308oo0o00o0.OooO0o0) {
                if (i15 >= i8) {
                    int i18 = i17 + 1;
                    i = i8;
                    if (i18 == 2) {
                        i17 = i18;
                        i15 = 4;
                    } else if (i18 != 3) {
                        i17 = i18;
                        if (i18 == 4) {
                            i15 = 1;
                            i14 = 2;
                        }
                    } else {
                        i17 = i18;
                        i15 = 2;
                        i14 = 4;
                    }
                } else {
                    i = i8;
                }
                i2 = i15 + i14;
            } else {
                i = i8;
                i2 = i15;
                i15 = i16;
            }
            int i19 = i15 + i9;
            boolean z2 = i7 == 1;
            if (i19 < i13) {
                int i20 = i19 * i12;
                int i21 = i20 + i11;
                int i22 = i21 + i10;
                int i23 = i20 + i12;
                if (i23 < i22) {
                    i22 = i23;
                }
                i3 = i2;
                int i24 = i16 * i7 * c4308oo0o00o0.OooO0OO;
                if (!z2) {
                    i4 = i9;
                    int i25 = ((i22 - i21) * i7) + i24;
                    int i26 = i21;
                    while (true) {
                        i5 = i10;
                        if (i26 >= i22) {
                            break;
                        }
                        int iOooOo0 = OooOo0(i24, i25, c4308oo0o00o0.OooO0OO);
                        if (iOooOo0 != 0) {
                            iArr[i26] = iOooOo0;
                        } else if (z && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i24 += i7;
                        i26++;
                        i10 = i5;
                    }
                } else {
                    int i27 = i21;
                    while (true) {
                        i4 = i9;
                        if (i27 >= i22) {
                            break;
                        }
                        int i28 = iArr2[bArr[i24] & 255];
                        if (i28 != 0) {
                            iArr[i27] = i28;
                        } else if (z && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i24 += i7;
                        i27++;
                        i9 = i4;
                    }
                }
                bool2 = bool;
                i16++;
                i9 = i4;
                i8 = i;
                i10 = i5;
                i15 = i3;
            } else {
                i3 = i2;
                i4 = i9;
            }
            i5 = i10;
            bool2 = bool;
            i16++;
            i9 = i4;
            i8 = i;
            i10 = i5;
            i15 = i3;
        }
        if (this.OooOoO0 == null) {
            this.OooOoO0 = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    public final void OooOo0o(C4308oo0o00o0 c4308oo0o00o0) {
        C4308oo0o00o0 c4308oo0o00o1 = c4308oo0o00o0;
        int[] iArr = this.OooOOOo;
        int i = c4308oo0o00o1.OooO0Oo;
        int i2 = c4308oo0o00o1.OooO0O0;
        int i3 = c4308oo0o00o1.OooO0OO;
        int i4 = c4308oo0o00o1.OooO00o;
        boolean z = this.OooOOo0 == 0;
        int i5 = this.OooOo;
        byte[] bArr = this.OooOOOO;
        int[] iArr2 = this.OooO0o;
        int i6 = 0;
        byte b = -1;
        while (i6 < i) {
            int i7 = (i6 + i2) * i5;
            int i8 = i7 + i4;
            int i9 = i8 + i3;
            int i10 = i7 + i5;
            if (i10 < i9) {
                i9 = i10;
            }
            int i11 = c4308oo0o00o1.OooO0OO * i6;
            int i12 = i8;
            while (i12 < i9) {
                byte b2 = bArr[i11];
                int i13 = i;
                int i14 = b2 & 255;
                if (i14 != b) {
                    int i15 = iArr2[i14];
                    if (i15 != 0) {
                        iArr[i12] = i15;
                    } else {
                        b = b2;
                    }
                }
                i11++;
                i12++;
                i = i13;
            }
            i6++;
            c4308oo0o00o1 = c4308oo0o00o0;
        }
        Boolean bool = this.OooOoO0;
        this.OooOoO0 = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.OooOoO0 == null && z && b != -1));
    }

    public final Bitmap OooOoO() {
        Boolean bool = this.OooOoO0;
        Bitmap bitmapOooO00o = this.OooO0oo.OooO00o(this.OooOo, this.OooOo0o, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.OooOoO);
        bitmapOooO00o.setHasAlpha(true);
        return bitmapOooO00o;
    }

    @InterfaceC1485da
    public final C4315oo0o0O0o OooOoO0() {
        if (this.OooOO0O == null) {
            this.OooOO0O = new C4315oo0o0O0o();
        }
        return this.OooOO0O;
    }

    public final int OooOoOO() {
        int iOooOoo0 = OooOoo0();
        if (iOooOoo0 <= 0) {
            return iOooOoo0;
        }
        ByteBuffer byteBuffer = this.OooO;
        byteBuffer.get(this.OooOO0, 0, Math.min(iOooOoo0, byteBuffer.remaining()));
        return iOooOoo0;
    }

    public final Bitmap OooOoo(C4308oo0o00o0 c4308oo0o00o0, C4308oo0o00o0 c4308oo0o00o1) {
        int i;
        int i2;
        Bitmap bitmap;
        int[] iArr = this.OooOOOo;
        int i3 = 0;
        if (c4308oo0o00o1 == null) {
            Bitmap bitmap2 = this.OooOOoo;
            if (bitmap2 != null) {
                this.OooO0oo.OooO0OO(bitmap2);
            }
            this.OooOOoo = null;
            Arrays.fill(iArr, 0);
        }
        if (c4308oo0o00o1 != null && c4308oo0o00o1.OooO0oO == 3 && this.OooOOoo == null) {
            Arrays.fill(iArr, 0);
        }
        if (c4308oo0o00o1 != null && (i2 = c4308oo0o00o1.OooO0oO) > 0) {
            if (i2 == 2) {
                if (!c4308oo0o00o0.OooO0o) {
                    C4313oo0o0O00 c4313oo0o0O00 = this.OooOOo;
                    int i4 = c4313oo0o0O00.OooOO0o;
                    if (c4308oo0o00o0.OooOO0O == null || c4313oo0o0O00.OooOO0 != c4308oo0o00o0.OooO0oo) {
                        i3 = i4;
                    }
                }
                int i5 = c4308oo0o00o1.OooO0Oo;
                int i6 = this.OooOo0O;
                int i7 = i5 / i6;
                int i8 = c4308oo0o00o1.OooO0O0 / i6;
                int i9 = c4308oo0o00o1.OooO0OO / i6;
                int i10 = c4308oo0o00o1.OooO00o / i6;
                int i11 = this.OooOo;
                int i12 = (i8 * i11) + i10;
                int i13 = (i7 * i11) + i12;
                while (i12 < i13) {
                    int i14 = i12 + i9;
                    for (int i15 = i12; i15 < i14; i15++) {
                        iArr[i15] = i3;
                    }
                    i12 += this.OooOo;
                }
            } else if (i2 == 3 && (bitmap = this.OooOOoo) != null) {
                int i16 = this.OooOo;
                bitmap.getPixels(iArr, 0, i16, 0, 0, i16, this.OooOo0o);
            }
        }
        OooOo(c4308oo0o00o0);
        if (c4308oo0o00o0.OooO0o0 || this.OooOo0O != 1) {
            OooOo0O(c4308oo0o00o0);
        } else {
            OooOo0o(c4308oo0o00o0);
        }
        if (this.OooOo00 && ((i = c4308oo0o00o0.OooO0oO) == 0 || i == 1)) {
            if (this.OooOOoo == null) {
                this.OooOOoo = OooOoO();
            }
            Bitmap bitmap3 = this.OooOOoo;
            int i17 = this.OooOo;
            bitmap3.setPixels(iArr, 0, i17, 0, 0, i17, this.OooOo0o);
        }
        Bitmap bitmapOooOoO = OooOoO();
        int i18 = this.OooOo;
        bitmapOooOoO.setPixels(iArr, 0, i18, 0, 0, i18, this.OooOo0o);
        return bitmapOooOoO;
    }

    public final int OooOoo0() {
        return this.OooO.get() & 255;
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public void clear() {
        this.OooOOo = null;
        byte[] bArr = this.OooOOOO;
        if (bArr != null) {
            this.OooO0oo.OooO0Oo(bArr);
        }
        int[] iArr = this.OooOOOo;
        if (iArr != null) {
            this.OooO0oo.OooO0o(iArr);
        }
        Bitmap bitmap = this.OooOOoo;
        if (bitmap != null) {
            this.OooO0oo.OooO0OO(bitmap);
        }
        this.OooOOoo = null;
        this.OooO = null;
        this.OooOoO0 = null;
        byte[] bArr2 = this.OooOO0;
        if (bArr2 != null) {
            this.OooO0oo.OooO0Oo(bArr2);
        }
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public synchronized int read(@InterfaceC0711Ka byte[] bArr) {
        try {
            C4313oo0o0O00 c4313oo0o0O00OooO0Oo = OooOoO0().OooOOo(bArr).OooO0Oo();
            this.OooOOo = c4313oo0o0O00OooO0Oo;
            if (bArr != null) {
                OooOO0O(c4313oo0o0O00OooO0Oo, bArr);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.OooOo0;
    }

    public Tu(@InterfaceC1485da InterfaceC4298oo0o00.OooO00o oooO00o, C4313oo0o0O00 c4313oo0o0O00, ByteBuffer byteBuffer) {
        this(oooO00o, c4313oo0o0O00, byteBuffer, 1);
    }

    public Tu(@InterfaceC1485da InterfaceC4298oo0o00.OooO00o oooO00o, C4313oo0o0O00 c4313oo0o0O00, ByteBuffer byteBuffer, int i) {
        this(oooO00o);
        OooO0oo(c4313oo0o0O00, byteBuffer, i);
    }
}
