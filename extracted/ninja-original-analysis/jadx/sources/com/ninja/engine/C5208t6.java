package com.ninja.engine;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.ninja.engine.t6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5208t6 extends Ix {

    /* JADX INFO: renamed from: com.ninja.engine.t6$OooO00o */
    public static final class OooO00o extends o0OO0oO0 {
        public OooO00o OooO0o(int i, int i2, ByteBuffer byteBuffer) {
            OooO0O0(i, i2, byteBuffer);
            return this;
        }

        public C5208t6 OooO0oO(int i) {
            return OooO0oo(new C5208t6(), i);
        }

        public C5208t6 OooO0oo(C5208t6 c5208t6, int i) {
            return c5208t6.OooOo0O(Ix.OooO0OO(OooO00o(i), this.OooO0Oo), this.OooO0Oo);
        }
    }

    public static void OooOo0() {
        C3796oOo00o0o.OooO00o();
    }

    public static void OooOoO(C3994oOoooO0O c3994oOoooO0O, short s) {
        c3994oOoooO0O.OooOOOo(3, s, 0);
    }

    public static void OooOoO0(C3994oOoooO0O c3994oOoooO0O, int i) {
        c3994oOoooO0O.OooOOOO(6, i, 0);
    }

    public static void OooOoOO(C3994oOoooO0O c3994oOoooO0O, boolean z) {
        c3994oOoooO0O.OooO0O0(1, z, false);
    }

    public static void OooOoo(C3994oOoooO0O c3994oOoooO0O, int i) {
        c3994oOoooO0O.OooOO0O(0, i, 0);
    }

    public static void OooOoo0(C3994oOoooO0O c3994oOoooO0O, short s) {
        c3994oOoooO0O.OooOOOo(5, s, 0);
    }

    public static void OooOooO(C3994oOoooO0O c3994oOoooO0O, short s) {
        c3994oOoooO0O.OooOOOo(2, s, 0);
    }

    public static void OooOooo(C3994oOoooO0O c3994oOoooO0O, short s) {
        c3994oOoooO0O.OooOOOo(4, s, 0);
    }

    public static int Oooo(C3994oOoooO0O c3994oOoooO0O) {
        return c3994oOoooO0O.OooOooO();
    }

    public static int Oooo0o(C3994oOoooO0O c3994oOoooO0O, int[] iArr) {
        c3994oOoooO0O.Oooooo(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            c3994oOoooO0O.OooOO0(iArr[length]);
        }
        return c3994oOoooO0O.OooOooo();
    }

    public static int Oooo0oO(C3994oOoooO0O c3994oOoooO0O, int i, boolean z, short s, short s2, short s3, short s4, int i2) {
        c3994oOoooO0O.Oooooo0(7);
        OooOoO0(c3994oOoooO0O, i2);
        OooOoo(c3994oOoooO0O, i);
        OooOoo0(c3994oOoooO0O, s4);
        OooOooo(c3994oOoooO0O, s3);
        OooOoO(c3994oOoooO0O, s2);
        OooOooO(c3994oOoooO0O, s);
        OooOoOO(c3994oOoooO0O, z);
        return Oooo(c3994oOoooO0O);
    }

    public static C5208t6 OoooO0(ByteBuffer byteBuffer, C5208t6 c5208t6) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return c5208t6.OooOo0O(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public static C5208t6 OoooO00(ByteBuffer byteBuffer) {
        return OoooO0(byteBuffer, new C5208t6());
    }

    public static void OoooOOO(C3994oOoooO0O c3994oOoooO0O) {
        c3994oOoooO0O.Oooooo0(7);
    }

    public static void o000oOoO(C3994oOoooO0O c3994oOoooO0O, int i) {
        c3994oOoooO0O.Oooooo(4, i, 4);
    }

    public C5208t6 OooOo0O(int i, ByteBuffer byteBuffer) {
        OooOo0o(i, byteBuffer);
        return this;
    }

    public void OooOo0o(int i, ByteBuffer byteBuffer) {
        OooO0oO(i, byteBuffer);
    }

    public int Oooo0() {
        int iOooO0Oo = OooO0Oo(16);
        if (iOooO0Oo != 0) {
            return OooOOOO(iOooO0Oo);
        }
        return 0;
    }

    public int Oooo000(int i) {
        int iOooO0Oo = OooO0Oo(16);
        if (iOooO0Oo != 0) {
            return this.OooO0O0.getInt(OooOO0o(iOooO0Oo) + (i * 4));
        }
        return 0;
    }

    public ByteBuffer Oooo00O() {
        return OooOOO0(16, 4);
    }

    public ByteBuffer Oooo00o(ByteBuffer byteBuffer) {
        return OooOOO(byteBuffer, 16, 4);
    }

    public C4693ooOooo0o Oooo0O0() {
        return Oooo0OO(new C4693ooOooo0o());
    }

    public C4693ooOooo0o Oooo0OO(C4693ooOooo0o c4693ooOooo0o) {
        int iOooO0Oo = OooO0Oo(16);
        if (iOooO0Oo != 0) {
            return c4693ooOooo0o.OooO0o(OooOO0o(iOooO0Oo), this.OooO0O0);
        }
        return null;
    }

    public short Oooo0o0() {
        int iOooO0Oo = OooO0Oo(10);
        if (iOooO0Oo != 0) {
            return this.OooO0O0.getShort(iOooO0Oo + this.OooO00o);
        }
        return (short) 0;
    }

    public boolean Oooo0oo() {
        int iOooO0Oo = OooO0Oo(6);
        return (iOooO0Oo == 0 || this.OooO0O0.get(iOooO0Oo + this.OooO00o) == 0) ? false : true;
    }

    public int OoooO() {
        int iOooO0Oo = OooO0Oo(4);
        if (iOooO0Oo != 0) {
            return this.OooO0O0.getInt(iOooO0Oo + this.OooO00o);
        }
        return 0;
    }

    public short OoooO0O() {
        int iOooO0Oo = OooO0Oo(14);
        if (iOooO0Oo != 0) {
            return this.OooO0O0.getShort(iOooO0Oo + this.OooO00o);
        }
        return (short) 0;
    }

    public short OoooOO0() {
        int iOooO0Oo = OooO0Oo(8);
        if (iOooO0Oo != 0) {
            return this.OooO0O0.getShort(iOooO0Oo + this.OooO00o);
        }
        return (short) 0;
    }

    public short OoooOOo() {
        int iOooO0Oo = OooO0Oo(12);
        if (iOooO0Oo != 0) {
            return this.OooO0O0.getShort(iOooO0Oo + this.OooO00o);
        }
        return (short) 0;
    }
}
