package com.ninja.engine;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.ninja.engine.u6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5266u6 extends Ix {

    /* JADX INFO: renamed from: com.ninja.engine.u6$OooO00o */
    public static final class OooO00o extends o0OO0oO0 {
        public OooO00o OooO0o(int i, int i2, ByteBuffer byteBuffer) {
            OooO0O0(i, i2, byteBuffer);
            return this;
        }

        public C5266u6 OooO0oO(int i) {
            return OooO0oo(new C5266u6(), i);
        }

        public C5266u6 OooO0oo(C5266u6 c5266u6, int i) {
            return c5266u6.OooOo0O(Ix.OooO0OO(OooO00o(i), this.OooO0Oo), this.OooO0Oo);
        }
    }

    public static void OooOo0() {
        C3796oOo00o0o.OooO00o();
    }

    public static void OooOoO(C3994oOoooO0O c3994oOoooO0O, int i) {
        c3994oOoooO0O.OooOOOO(2, i, 0);
    }

    public static void OooOoO0(C3994oOoooO0O c3994oOoooO0O, int i) {
        c3994oOoooO0O.OooOOOO(1, i, 0);
    }

    public static void OooOoOO(C3994oOoooO0O c3994oOoooO0O, int i) {
        c3994oOoooO0O.OooOO0O(0, i, 0);
    }

    public static int OooOoo(C3994oOoooO0O c3994oOoooO0O, int i, int i2, int i3) {
        c3994oOoooO0O.Oooooo0(3);
        OooOoO(c3994oOoooO0O, i3);
        OooOoO0(c3994oOoooO0O, i2);
        OooOoOO(c3994oOoooO0O, i);
        return OooOooO(c3994oOoooO0O);
    }

    public static int OooOoo0(C3994oOoooO0O c3994oOoooO0O, int[] iArr) {
        c3994oOoooO0O.Oooooo(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            c3994oOoooO0O.OooOOO(iArr[length]);
        }
        return c3994oOoooO0O.OooOooo();
    }

    public static int OooOooO(C3994oOoooO0O c3994oOoooO0O) {
        return c3994oOoooO0O.OooOooO();
    }

    public static void OooOooo(C3994oOoooO0O c3994oOoooO0O, int i) {
        c3994oOoooO0O.Oooo000(i);
    }

    public static void Oooo000(C3994oOoooO0O c3994oOoooO0O, int i) {
        c3994oOoooO0O.Oooo0O0(i);
    }

    public static C5266u6 Oooo00O(ByteBuffer byteBuffer) {
        return Oooo00o(byteBuffer, new C5266u6());
    }

    public static C5266u6 Oooo00o(ByteBuffer byteBuffer, C5266u6 c5266u6) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return c5266u6.OooOo0O(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public static void OoooO0(C3994oOoooO0O c3994oOoooO0O) {
        c3994oOoooO0O.Oooooo0(3);
    }

    public static void OoooO00(C3994oOoooO0O c3994oOoooO0O, int i) {
        c3994oOoooO0O.Oooooo(4, i, 4);
    }

    public C5266u6 OooOo0O(int i, ByteBuffer byteBuffer) {
        OooOo0o(i, byteBuffer);
        return this;
    }

    public void OooOo0o(int i, ByteBuffer byteBuffer) {
        OooO0oO(i, byteBuffer);
    }

    public ByteBuffer Oooo(ByteBuffer byteBuffer) {
        return OooOOO(byteBuffer, 8, 1);
    }

    public C5208t6 Oooo0(int i) {
        return Oooo0O0(new C5208t6(), i);
    }

    public C5208t6 Oooo0O0(C5208t6 c5208t6, int i) {
        int iOooO0Oo = OooO0Oo(6);
        if (iOooO0Oo != 0) {
            return c5208t6.OooOo0O(OooO0O0(OooOO0o(iOooO0Oo) + (i * 4)), this.OooO0O0);
        }
        return null;
    }

    public int Oooo0OO() {
        int iOooO0Oo = OooO0Oo(6);
        if (iOooO0Oo != 0) {
            return OooOOOO(iOooO0Oo);
        }
        return 0;
    }

    public C5208t6.OooO00o Oooo0o(C5208t6.OooO00o oooO00o) {
        int iOooO0Oo = OooO0Oo(6);
        if (iOooO0Oo != 0) {
            return oooO00o.OooO0o(OooOO0o(iOooO0Oo), 4, this.OooO0O0);
        }
        return null;
    }

    public C5208t6.OooO00o Oooo0o0() {
        return Oooo0o(new C5208t6.OooO00o());
    }

    public String Oooo0oO() {
        int iOooO0Oo = OooO0Oo(8);
        if (iOooO0Oo != 0) {
            return OooO0oo(iOooO0Oo + this.OooO00o);
        }
        return null;
    }

    public ByteBuffer Oooo0oo() {
        return OooOOO0(8, 1);
    }

    public int OoooO0O() {
        int iOooO0Oo = OooO0Oo(4);
        if (iOooO0Oo != 0) {
            return this.OooO0O0.getInt(iOooO0Oo + this.OooO00o);
        }
        return 0;
    }
}
