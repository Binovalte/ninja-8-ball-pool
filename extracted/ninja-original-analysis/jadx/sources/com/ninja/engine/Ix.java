package com.ninja.engine;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class Ix {
    public int OooO00o;
    public ByteBuffer OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;
    public XE OooO0o0 = XE.OooO0Oo();

    public class OooO00o implements Comparator<Integer> {
        public final /* synthetic */ ByteBuffer OooO00o;

        public OooO00o(ByteBuffer byteBuffer) {
            this.OooO00o = byteBuffer;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public int compare(Integer num, Integer num2) {
            return Ix.this.OooOOoo(num, num2, this.OooO00o);
        }
    }

    public static String OooO(int i, ByteBuffer byteBuffer, XE xe) {
        int i2 = i + byteBuffer.getInt(i);
        return xe.OooO00o(byteBuffer, i2 + 4, byteBuffer.getInt(i2));
    }

    public static boolean OooO00o(ByteBuffer byteBuffer, String str) {
        if (str.length() != 4) {
            throw new AssertionError("FlatBuffers: file identifier must be length 4");
        }
        for (int i = 0; i < 4; i++) {
            if (str.charAt(i) != ((char) byteBuffer.get(byteBuffer.position() + 4 + i))) {
                return false;
            }
        }
        return true;
    }

    public static int OooO0OO(int i, ByteBuffer byteBuffer) {
        return i + byteBuffer.getInt(i);
    }

    public static int OooO0o0(int i, int i2, ByteBuffer byteBuffer) {
        int iCapacity = byteBuffer.capacity() - i2;
        return byteBuffer.getShort((i + iCapacity) - byteBuffer.getInt(iCapacity)) + iCapacity;
    }

    public static Ix OooOO0O(Ix ix, int i, ByteBuffer byteBuffer) {
        ix.OooO0oO(OooO0OO(i, byteBuffer), byteBuffer);
        return ix;
    }

    public static int OooOOOo(int i, int i2, ByteBuffer byteBuffer) {
        int i3 = i + byteBuffer.getInt(i);
        int i4 = i2 + byteBuffer.getInt(i2);
        int i5 = byteBuffer.getInt(i3);
        int i6 = byteBuffer.getInt(i4);
        int i7 = i3 + 4;
        int i8 = i4 + 4;
        int iMin = Math.min(i5, i6);
        for (int i9 = 0; i9 < iMin; i9++) {
            int i10 = i9 + i7;
            int i11 = i9 + i8;
            if (byteBuffer.get(i10) != byteBuffer.get(i11)) {
                return byteBuffer.get(i10) - byteBuffer.get(i11);
            }
        }
        return i5 - i6;
    }

    public static int OooOOo0(int i, byte[] bArr, ByteBuffer byteBuffer) {
        int i2 = i + byteBuffer.getInt(i);
        int i3 = byteBuffer.getInt(i2);
        int length = bArr.length;
        int i4 = i2 + 4;
        int iMin = Math.min(i3, length);
        for (int i5 = 0; i5 < iMin; i5++) {
            int i6 = i5 + i4;
            if (byteBuffer.get(i6) != bArr[i5]) {
                return byteBuffer.get(i6) - bArr[i5];
            }
        }
        return i3 - length;
    }

    public int OooO0O0(int i) {
        return i + this.OooO0O0.getInt(i);
    }

    public int OooO0Oo(int i) {
        if (i < this.OooO0Oo) {
            return this.OooO0O0.getShort(this.OooO0OO + i);
        }
        return 0;
    }

    public void OooO0o() {
        OooO0oO(0, null);
    }

    public void OooO0oO(int i, ByteBuffer byteBuffer) {
        short s;
        this.OooO0O0 = byteBuffer;
        if (byteBuffer != null) {
            this.OooO00o = i;
            int i2 = i - byteBuffer.getInt(i);
            this.OooO0OO = i2;
            s = this.OooO0O0.getShort(i2);
        } else {
            s = 0;
            this.OooO00o = 0;
            this.OooO0OO = 0;
        }
        this.OooO0Oo = s;
    }

    public String OooO0oo(int i) {
        return OooO(i, this.OooO0O0, this.OooO0o0);
    }

    public Ix OooOO0(Ix ix, int i) {
        return OooOO0O(ix, i, this.OooO0O0);
    }

    public int OooOO0o(int i) {
        int i2 = i + this.OooO00o;
        return i2 + this.OooO0O0.getInt(i2) + 4;
    }

    public ByteBuffer OooOOO(ByteBuffer byteBuffer, int i, int i2) {
        int iOooO0Oo = OooO0Oo(i);
        if (iOooO0Oo == 0) {
            return null;
        }
        int iOooOO0o = OooOO0o(iOooO0Oo);
        byteBuffer.rewind();
        byteBuffer.limit((OooOOOO(iOooO0Oo) * i2) + iOooOO0o);
        byteBuffer.position(iOooOO0o);
        return byteBuffer;
    }

    public ByteBuffer OooOOO0(int i, int i2) {
        int iOooO0Oo = OooO0Oo(i);
        if (iOooO0Oo == 0) {
            return null;
        }
        ByteBuffer byteBufferOrder = this.OooO0O0.duplicate().order(ByteOrder.LITTLE_ENDIAN);
        int iOooOO0o = OooOO0o(iOooO0Oo);
        byteBufferOrder.position(iOooOO0o);
        byteBufferOrder.limit(iOooOO0o + (OooOOOO(iOooO0Oo) * i2));
        return byteBufferOrder;
    }

    public int OooOOOO(int i) {
        int i2 = i + this.OooO00o;
        return this.OooO0O0.getInt(i2 + this.OooO0O0.getInt(i2));
    }

    public ByteBuffer OooOOo() {
        return this.OooO0O0;
    }

    public int OooOOoo(Integer num, Integer num2, ByteBuffer byteBuffer) {
        return 0;
    }

    public void OooOo00(int[] iArr, ByteBuffer byteBuffer) {
        Integer[] numArr = new Integer[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            numArr[i] = Integer.valueOf(iArr[i]);
        }
        Arrays.sort(numArr, new OooO00o(byteBuffer));
        for (int i2 = 0; i2 < iArr.length; i2++) {
            iArr[i2] = numArr[i2].intValue();
        }
    }
}
