package com.ninja.engine;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.Fp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0581Fp extends C2848o0Ooo00O {
    public final transient int[] OooOoO;
    public final transient byte[][] OooOoO0;

    public C0581Fp(C2794o0Oo0Oo c2794o0Oo0Oo, int i) {
        super(null);
        C1539eF.OooO0O0(c2794o0Oo0Oo.OooOo00, 0L, i);
        C0481Bp c0481Bp = c2794o0Oo0Oo.OooOOoo;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = c0481Bp.OooO0OO;
            int i6 = c0481Bp.OooO0O0;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            c0481Bp = c0481Bp.OooO0o;
        }
        this.OooOoO0 = new byte[i4][];
        this.OooOoO = new int[i4 * 2];
        C0481Bp c0481Bp2 = c2794o0Oo0Oo.OooOOoo;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.OooOoO0;
            bArr[i7] = c0481Bp2.OooO00o;
            int i8 = c0481Bp2.OooO0OO;
            int i9 = c0481Bp2.OooO0O0;
            i2 += i8 - i9;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.OooOoO;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            c0481Bp2.OooO0Oo = true;
            i7++;
            c0481Bp2 = c0481Bp2.OooO0o;
        }
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public ByteBuffer OooO0OO() {
        return ByteBuffer.wrap(OoooOoO()).asReadOnlyBuffer();
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public String OooO0Oo() {
        return OooooOo().OooO0Oo();
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public String OooO0o0() {
        return OooooOo().OooO0o0();
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public byte OooOOo(int i) {
        C1539eF.OooO0O0(this.OooOoO[this.OooOoO0.length - 1], i, 1L);
        int iOooooOO = OooooOO(i);
        int i2 = iOooooOO == 0 ? 0 : this.OooOoO[iOooooOO - 1];
        int[] iArr = this.OooOoO;
        byte[][] bArr = this.OooOoO0;
        return bArr[iOooooOO][(i - i2) + iArr[bArr.length + iOooooOO]];
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public String OooOOoo() {
        return OooooOo().OooOOoo();
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public C2848o0Ooo00O OooOo0(C2848o0Ooo00O c2848o0Ooo00O) {
        return OooooOo().OooOo0(c2848o0Ooo00O);
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public C2848o0Ooo00O OooOo0O(C2848o0Ooo00O c2848o0Ooo00O) {
        return OooooOo().OooOo0O(c2848o0Ooo00O);
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public int OooOoOO(byte[] bArr, int i) {
        return OooooOo().OooOoOO(bArr, i);
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public byte[] OooOoo0() {
        return OoooOoO();
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public C2848o0Ooo00O Oooo() {
        return OooooOo().Oooo();
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public int Oooo000(byte[] bArr, int i) {
        return OooooOo().Oooo000(bArr, i);
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public C2848o0Ooo00O Oooo00O() {
        return OooooOo().Oooo00O();
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public boolean Oooo0OO(int i, C2848o0Ooo00O c2848o0Ooo00O, int i2, int i3) {
        if (i < 0 || i > OoooO0() - i3) {
            return false;
        }
        int iOooooOO = OooooOO(i);
        while (i3 > 0) {
            int i4 = iOooooOO == 0 ? 0 : this.OooOoO[iOooooOO - 1];
            int iMin = Math.min(i3, ((this.OooOoO[iOooooOO] - i4) + i4) - i);
            int[] iArr = this.OooOoO;
            byte[][] bArr = this.OooOoO0;
            if (!c2848o0Ooo00O.Oooo0o0(i2, bArr[iOooooOO], (i - i4) + iArr[bArr.length + iOooooOO], iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iOooooOO++;
        }
        return true;
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public boolean Oooo0o0(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > OoooO0() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iOooooOO = OooooOO(i);
        while (i3 > 0) {
            int i4 = iOooooOO == 0 ? 0 : this.OooOoO[iOooooOO - 1];
            int iMin = Math.min(i3, ((this.OooOoO[iOooooOO] - i4) + i4) - i);
            int[] iArr = this.OooOoO;
            byte[][] bArr2 = this.OooOoO0;
            if (!C1539eF.OooO00o(bArr2[iOooooOO], (i - i4) + iArr[bArr2.length + iOooooOO], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iOooooOO++;
        }
        return true;
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public C2848o0Ooo00O Oooo0oo() {
        return OooooOo().Oooo0oo();
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public int OoooO0() {
        return this.OooOoO[this.OooOoO0.length - 1];
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public String OoooOO0(Charset charset) {
        return OooooOo().OoooOO0(charset);
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public C2848o0Ooo00O OoooOOO(int i, int i2) {
        return OooooOo().OoooOOO(i, i2);
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public C2848o0Ooo00O OoooOOo() {
        return OooooOo().OoooOOo();
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public C2848o0Ooo00O OoooOo0() {
        return OooooOo().OoooOo0();
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public byte[] OoooOoO() {
        int[] iArr = this.OooOoO;
        byte[][] bArr = this.OooOoO0;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.OooOoO;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.OooOoO0[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public String OoooOoo() {
        return OooooOo().OoooOoo();
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public void Ooooo00(C2794o0Oo0Oo c2794o0Oo0Oo) {
        int length = this.OooOoO0.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.OooOoO;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            C0481Bp c0481Bp = new C0481Bp(this.OooOoO0[i], i3, (i3 + i4) - i2, true, false);
            C0481Bp c0481Bp2 = c2794o0Oo0Oo.OooOOoo;
            if (c0481Bp2 == null) {
                c0481Bp.OooO0oO = c0481Bp;
                c0481Bp.OooO0o = c0481Bp;
                c2794o0Oo0Oo.OooOOoo = c0481Bp;
            } else {
                c0481Bp2.OooO0oO.OooO0OO(c0481Bp);
            }
            i++;
            i2 = i4;
        }
        c2794o0Oo0Oo.OooOo00 += (long) i2;
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public void Ooooo0o(OutputStream outputStream) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        int length = this.OooOoO0.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.OooOoO;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            outputStream.write(this.OooOoO0[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
    }

    public final int OooooOO(int i) {
        int iBinarySearch = Arrays.binarySearch(this.OooOoO, 0, this.OooOoO0.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    public final C2848o0Ooo00O OooooOo() {
        return new C2848o0Ooo00O(OoooOoO());
    }

    public final Object Oooooo0() {
        return OooooOo();
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2848o0Ooo00O) {
            C2848o0Ooo00O c2848o0Ooo00O = (C2848o0Ooo00O) obj;
            if (c2848o0Ooo00O.OoooO0() == OoooO0() && Oooo0OO(0, c2848o0Ooo00O, 0, OoooO0())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public int hashCode() {
        int i = this.OooOo00;
        if (i != 0) {
            return i;
        }
        int length = this.OooOoO0.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < length) {
            byte[] bArr = this.OooOoO0[i2];
            int[] iArr = this.OooOoO;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i3) + i5;
            while (i5 < i7) {
                i4 = (i4 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i3 = i6;
        }
        this.OooOo00 = i4;
        return i4;
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public C2848o0Ooo00O o000oOoO(int i) {
        return OooooOo().o000oOoO(i);
    }

    @Override // com.ninja.engine.C2848o0Ooo00O
    public String toString() {
        return OooooOo().toString();
    }
}
