package com.ninja.engine;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.ninja.engine.o0ooOOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3088o0ooOOoo implements InterfaceC0848Ok {
    public final ByteBuffer OooO00o;

    public C3088o0ooOOoo(ByteBuffer byteBuffer) {
        this.OooO00o = byteBuffer;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooO(int i, float f) {
        OooOOO(i + 4);
        this.OooO00o.putFloat(i, f);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok, com.ninja.engine.InterfaceC0782Mk
    public int OooO00o() {
        return this.OooO00o.limit();
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooO0O0(int i, byte[] bArr, int i2, int i3) {
        OooOOO((i3 - i2) + i);
        int iPosition = this.OooO00o.position();
        this.OooO00o.position(i);
        this.OooO00o.put(bArr, i2, i3);
        this.OooO00o.position(iPosition);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooO0OO(int i, double d) {
        OooOOO(i + 8);
        this.OooO00o.putDouble(i, d);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooO0Oo(int i, int i2) {
        OooOOO(i + 4);
        this.OooO00o.putInt(i, i2);
    }

    @Override // com.ninja.engine.InterfaceC0782Mk
    public long OooO0o(int i) {
        return this.OooO00o.getLong(i);
    }

    @Override // com.ninja.engine.InterfaceC0782Mk
    public boolean OooO0o0(int i) {
        return get(i) != 0;
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooO0oO(double d) {
        this.OooO00o.putDouble(d);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooO0oo(short s) {
        this.OooO00o.putShort(s);
    }

    @Override // com.ninja.engine.InterfaceC0782Mk
    public byte[] OooOO0() {
        return this.OooO00o.array();
    }

    @Override // com.ninja.engine.InterfaceC0782Mk
    public String OooOO0O(int i, int i2) {
        return C1394cF.OooO0oo(this.OooO00o, i, i2);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooOO0o(int i, short s) {
        OooOOO(i + 2);
        this.OooO00o.putShort(i, s);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public boolean OooOOO(int i) {
        return i <= this.OooO00o.limit();
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooOOO0(boolean z) {
        this.OooO00o.put(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooOOOO(int i, byte b) {
        OooOOO(i + 1);
        this.OooO00o.put(i, b);
    }

    @Override // com.ninja.engine.InterfaceC0782Mk
    public double OooOOOo(int i) {
        return this.OooO00o.getDouble(i);
    }

    @Override // com.ninja.engine.InterfaceC0782Mk
    public int OooOOo(int i) {
        return this.OooO00o.getInt(i);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooOOo0(int i, long j) {
        OooOOO(i + 8);
        this.OooO00o.putLong(i, j);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public int OooOOoo() {
        return this.OooO00o.position();
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooOo(byte[] bArr, int i, int i2) {
        this.OooO00o.put(bArr, i, i2);
    }

    @Override // com.ninja.engine.InterfaceC0782Mk
    public float OooOo0(int i) {
        return this.OooO00o.getFloat(i);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooOo00(int i, boolean z) {
        OooOOOO(i, z ? (byte) 1 : (byte) 0);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooOo0O(float f) {
        this.OooO00o.putFloat(f);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooOo0o(int i) {
        this.OooO00o.putInt(i);
    }

    @Override // com.ninja.engine.InterfaceC0782Mk
    public short OooOoO(int i) {
        return this.OooO00o.getShort(i);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooOoO0(byte b) {
        this.OooO00o.put(b);
    }

    @Override // com.ninja.engine.InterfaceC0848Ok
    public void OooOoOO(long j) {
        this.OooO00o.putLong(j);
    }

    @Override // com.ninja.engine.InterfaceC0782Mk
    public byte get(int i) {
        return this.OooO00o.get(i);
    }
}
