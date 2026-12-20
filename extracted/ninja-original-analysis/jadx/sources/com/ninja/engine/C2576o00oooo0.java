package com.ninja.engine;

import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.o00oooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2576o00oooo0 implements InterfaceC0848Ok {
    public byte[] OooO00o;
    public int OooO0O0;

    public C2576o00oooo0() {
        this(10);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooO(int i, float f) {
        OooOOO(i + 4);
        int iFloatToRawIntBits = Float.floatToRawIntBits(f);
        byte[] bArr = this.OooO00o;
        bArr[i] = (byte) (iFloatToRawIntBits & 255);
        bArr[i + 1] = (byte) ((iFloatToRawIntBits >> 8) & 255);
        bArr[i + 2] = (byte) ((iFloatToRawIntBits >> 16) & 255);
        bArr[i + 3] = (byte) ((iFloatToRawIntBits >> 24) & 255);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok, com.ninja.engine.InterfaceC0782Mk
    public int OooO00o() {
        return this.OooO0O0;
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooO0O0(int i, byte[] bArr, int i2, int i3) {
        OooOOO((i3 - i2) + i);
        System.arraycopy(bArr, i2, this.OooO00o, i, i3);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooO0OO(int i, double d) {
        OooOOO(i + 8);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d);
        int i2 = (int) jDoubleToRawLongBits;
        byte[] bArr = this.OooO00o;
        bArr[i] = (byte) (i2 & 255);
        bArr[i + 1] = (byte) ((i2 >> 8) & 255);
        bArr[i + 2] = (byte) ((i2 >> 16) & 255);
        bArr[i + 3] = (byte) ((i2 >> 24) & 255);
        int i3 = (int) (jDoubleToRawLongBits >> 32);
        bArr[i + 4] = (byte) (i3 & 255);
        bArr[i + 5] = (byte) ((i3 >> 8) & 255);
        bArr[i + 6] = (byte) ((i3 >> 16) & 255);
        bArr[i + 7] = (byte) ((i3 >> 24) & 255);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooO0Oo(int i, int i2) {
        OooOOO(i + 4);
        byte[] bArr = this.OooO00o;
        bArr[i] = (byte) (i2 & 255);
        bArr[i + 1] = (byte) ((i2 >> 8) & 255);
        bArr[i + 2] = (byte) ((i2 >> 16) & 255);
        bArr[i + 3] = (byte) ((i2 >> 24) & 255);
    }

    @Override // com.ninja.engine.InterfaceC0782Mk
    public long OooO0o(int i) {
        byte[] bArr = this.OooO00o;
        int i2 = i + 6;
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i2]) & 255) << 48) | (((long) bArr[i + 7]) << 56);
    }

    @Override // com.ninja.engine.InterfaceC0782Mk
    public boolean OooO0o0(int i) {
        return this.OooO00o[i] != 0;
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooO0oO(double d) {
        OooO0OO(this.OooO0O0, d);
        this.OooO0O0 += 8;
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooO0oo(short s) {
        OooOO0o(this.OooO0O0, s);
        this.OooO0O0 += 2;
    }

    @Override // com.ninja.engine.InterfaceC0782Mk
    public byte[] OooOO0() {
        return this.OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC0782Mk
    public String OooOO0O(int i, int i2) {
        return C1394cF.OooO0oO(this.OooO00o, i, i2);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooOO0o(int i, short s) {
        OooOOO(i + 2);
        byte[] bArr = this.OooO00o;
        bArr[i] = (byte) (s & 255);
        bArr[i + 1] = (byte) ((s >> 8) & 255);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public boolean OooOOO(int i) {
        byte[] bArr = this.OooO00o;
        if (bArr.length > i) {
            return true;
        }
        int length = bArr.length;
        this.OooO00o = Arrays.copyOf(bArr, length + (length >> 1));
        return true;
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooOOO0(boolean z) {
        OooOo00(this.OooO0O0, z);
        this.OooO0O0++;
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooOOOO(int i, byte b) {
        OooOOO(i + 1);
        this.OooO00o[i] = b;
    }

    @Override // com.ninja.engine.InterfaceC0782Mk
    public double OooOOOo(int i) {
        return Double.longBitsToDouble(OooO0o(i));
    }

    @Override // com.ninja.engine.InterfaceC0782Mk
    public int OooOOo(int i) {
        byte[] bArr = this.OooO00o;
        return (bArr[i] & 255) | (bArr[i + 3] << 24) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 1] & 255) << 8);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooOOo0(int i, long j) {
        OooOOO(i + 8);
        int i2 = (int) j;
        byte[] bArr = this.OooO00o;
        bArr[i] = (byte) (i2 & 255);
        bArr[i + 1] = (byte) ((i2 >> 8) & 255);
        bArr[i + 2] = (byte) ((i2 >> 16) & 255);
        bArr[i + 3] = (byte) ((i2 >> 24) & 255);
        int i3 = (int) (j >> 32);
        bArr[i + 4] = (byte) (i3 & 255);
        bArr[i + 5] = (byte) ((i3 >> 8) & 255);
        bArr[i + 6] = (byte) ((i3 >> 16) & 255);
        bArr[i + 7] = (byte) ((i3 >> 24) & 255);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public int OooOOoo() {
        return this.OooO0O0;
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooOo(byte[] bArr, int i, int i2) {
        OooO0O0(this.OooO0O0, bArr, i, i2);
        this.OooO0O0 += i2;
    }

    @Override // com.ninja.engine.InterfaceC0782Mk
    public float OooOo0(int i) {
        return Float.intBitsToFloat(OooOOo(i));
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooOo00(int i, boolean z) {
        OooOOOO(i, z ? (byte) 1 : (byte) 0);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooOo0O(float f) {
        OooO(this.OooO0O0, f);
        this.OooO0O0 += 4;
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooOo0o(int i) {
        OooO0Oo(this.OooO0O0, i);
        this.OooO0O0 += 4;
    }

    @Override // com.ninja.engine.InterfaceC0782Mk
    public short OooOoO(int i) {
        byte[] bArr = this.OooO00o;
        return (short) ((bArr[i] & 255) | (bArr[i + 1] << 8));
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooOoO0(byte b) {
        OooOOOO(this.OooO0O0, b);
        this.OooO0O0++;
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooOoOO(long j) {
        OooOOo0(this.OooO0O0, j);
        this.OooO0O0 += 8;
    }

    @Override // com.ninja.engine.InterfaceC0782Mk
    public byte get(int i) {
        return this.OooO00o[i];
    }

    public C2576o00oooo0(int i) {
        this(new byte[i]);
    }

    public C2576o00oooo0(byte[] bArr) {
        this.OooO00o = bArr;
        this.OooO0O0 = 0;
    }

    public C2576o00oooo0(byte[] bArr, int i) {
        this.OooO00o = bArr;
        this.OooO0O0 = i;
    }
}
