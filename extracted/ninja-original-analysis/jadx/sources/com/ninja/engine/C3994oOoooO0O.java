package com.ninja.engine;

import java.io.IOException;
import java.io.InputStream;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.oOoooO0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3994oOoooO0O {
    public static final /* synthetic */ boolean OooOOOO = false;
    public int[] OooO;
    public ByteBuffer OooO00o;
    public int OooO0O0;
    public int OooO0OO;
    public int[] OooO0Oo;
    public boolean OooO0o;
    public int OooO0o0;
    public boolean OooO0oO;
    public int OooO0oo;
    public int OooOO0;
    public int OooOO0O;
    public boolean OooOO0o;
    public final XE OooOOO;
    public OooO0O0 OooOOO0;

    /* JADX INFO: renamed from: com.ninja.engine.oOoooO0O$OooO00o */
    public static class OooO00o extends InputStream {
        public ByteBuffer OooOOoo;

        public OooO00o(ByteBuffer byteBuffer) {
            this.OooOOoo = byteBuffer;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            try {
                return this.OooOOoo.get() & 255;
            } catch (BufferUnderflowException unused) {
                return -1;
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoooO0O$OooO0OO */
    public static final class OooO0OO extends OooO0O0 {
        public static final OooO0OO OooO00o = new OooO0OO();

        @Override // com.ninja.engine.C3994oOoooO0O.OooO0O0
        public ByteBuffer OooO00o(int i) {
            return ByteBuffer.allocate(i).order(ByteOrder.LITTLE_ENDIAN);
        }
    }

    public C3994oOoooO0O() {
        this(1024);
    }

    public static boolean Oooo(Ix ix, int i) {
        return ix.OooO0Oo(i) != 0;
    }

    public static ByteBuffer Oooo0oO(ByteBuffer byteBuffer, OooO0O0 oooO0O0) {
        int iCapacity = byteBuffer.capacity();
        if (((-1073741824) & iCapacity) != 0) {
            throw new AssertionError("FlatBuffers: cannot grow buffer beyond 2 gigabytes.");
        }
        int i = iCapacity == 0 ? 1 : iCapacity << 1;
        byteBuffer.position(0);
        ByteBuffer byteBufferOooO00o = oooO0O0.OooO00o(i);
        byteBufferOooO00o.position(byteBufferOooO00o.clear().capacity() - iCapacity);
        byteBufferOooO00o.put(byteBuffer);
        return byteBufferOooO00o;
    }

    public void OooO(int i, float f, double d) {
        if (this.OooOO0o || f != d) {
            OooO0oo(f);
            OooooOo(i);
        }
    }

    public void OooO00o(int i) {
        if (i != OoooO0()) {
            throw new AssertionError("FlatBuffers: struct must be serialized inline.");
        }
    }

    public void OooO0O0(int i, boolean z, boolean z2) {
        if (this.OooOO0o || z != z2) {
            OooO0OO(z);
            OooooOo(i);
        }
    }

    public void OooO0OO(boolean z) {
        OoooO(1, 0);
        OoooOO0(z);
    }

    public void OooO0Oo(byte b) {
        OoooO(1, 0);
        o000oOoO(b);
    }

    public void OooO0o(double d) {
        OoooO(8, 0);
        OoooOOO(d);
    }

    public void OooO0o0(int i, byte b, int i2) {
        if (this.OooOO0o || b != i2) {
            OooO0Oo(b);
            OooooOo(i);
        }
    }

    public void OooO0oO(int i, double d, double d2) {
        if (this.OooOO0o || d != d2) {
            OooO0o(d);
            OooooOo(i);
        }
    }

    public void OooO0oo(float f) {
        OoooO(4, 0);
        OoooOOo(f);
    }

    public void OooOO0(int i) {
        OoooO(4, 0);
        OoooOo0(i);
    }

    public void OooOO0O(int i, int i2, int i3) {
        if (this.OooOO0o || i2 != i3) {
            OooOO0(i2);
            OooooOo(i);
        }
    }

    public void OooOO0o(int i, long j, long j2) {
        if (this.OooOO0o || j != j2) {
            OooOOO0(j);
            OooooOo(i);
        }
    }

    public void OooOOO(int i) {
        OoooO(4, 0);
        OoooOo0((OoooO0() - i) + 4);
    }

    public void OooOOO0(long j) {
        OoooO(8, 0);
        OoooOoO(j);
    }

    public void OooOOOO(int i, int i2, int i3) {
        if (this.OooOO0o || i2 != i3) {
            OooOOO(i2);
            OooooOo(i);
        }
    }

    public void OooOOOo(int i, short s, int i2) {
        if (this.OooOO0o || s != i2) {
            OooOOo0(s);
            OooooOo(i);
        }
    }

    public void OooOOo(int i, int i2, int i3) {
        if (i2 != i3) {
            OooO00o(i2);
            OooooOo(i);
        }
    }

    public void OooOOo0(short s) {
        OoooO(2, 0);
        OoooOoo(s);
    }

    public void OooOOoo() {
        this.OooO0O0 = this.OooO00o.capacity();
        this.OooO00o.clear();
        this.OooO0OO = 1;
        while (true) {
            int i = this.OooO0o0;
            if (i <= 0) {
                this.OooO0o0 = 0;
                this.OooO0o = false;
                this.OooO0oO = false;
                this.OooO0oo = 0;
                this.OooOO0 = 0;
                this.OooOO0O = 0;
                return;
            }
            int[] iArr = this.OooO0Oo;
            int i2 = i - 1;
            this.OooO0o0 = i2;
            iArr[i2] = 0;
        }
    }

    public int OooOo(CharSequence charSequence) {
        int iOooO0OO = this.OooOOO.OooO0OO(charSequence);
        OooO0Oo((byte) 0);
        Oooooo(1, iOooO0OO, 1);
        ByteBuffer byteBuffer = this.OooO00o;
        int i = this.OooO0O0 - iOooO0OO;
        this.OooO0O0 = i;
        byteBuffer.position(i);
        this.OooOOO.OooO0O0(charSequence, this.OooO00o);
        return OooOooo();
    }

    public int OooOo0(byte[] bArr) {
        int length = bArr.length;
        Oooooo(1, length, 1);
        ByteBuffer byteBuffer = this.OooO00o;
        int i = this.OooO0O0 - length;
        this.OooO0O0 = i;
        byteBuffer.position(i);
        this.OooO00o.put(bArr);
        return OooOooo();
    }

    public int OooOo00(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        Oooooo(1, iRemaining, 1);
        ByteBuffer byteBuffer2 = this.OooO00o;
        int i = this.OooO0O0 - iRemaining;
        this.OooO0O0 = i;
        byteBuffer2.position(i);
        this.OooO00o.put(byteBuffer);
        return OooOooo();
    }

    public int OooOo0O(byte[] bArr, int i, int i2) {
        Oooooo(1, i2, 1);
        ByteBuffer byteBuffer = this.OooO00o;
        int i3 = this.OooO0O0 - i2;
        this.OooO0O0 = i3;
        byteBuffer.position(i3);
        this.OooO00o.put(bArr, i, i2);
        return OooOooo();
    }

    public <T extends Ix> int OooOo0o(T t, int[] iArr) {
        t.OooOo00(iArr, this.OooO00o);
        return OooOoOO(iArr);
    }

    public ByteBuffer OooOoO(int i, int i2, int i3) {
        int i4 = i * i2;
        Oooooo(i, i2, i3);
        ByteBuffer byteBuffer = this.OooO00o;
        int i5 = this.OooO0O0 - i4;
        this.OooO0O0 = i5;
        byteBuffer.position(i5);
        ByteBuffer byteBufferOrder = this.OooO00o.slice().order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.limit(i4);
        return byteBufferOrder;
    }

    public int OooOoO0(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        OooO0Oo((byte) 0);
        Oooooo(1, iRemaining, 1);
        ByteBuffer byteBuffer2 = this.OooO00o;
        int i = this.OooO0O0 - iRemaining;
        this.OooO0O0 = i;
        byteBuffer2.position(i);
        this.OooO00o.put(byteBuffer);
        return OooOooo();
    }

    public int OooOoOO(int[] iArr) {
        OoooO00();
        Oooooo(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            OooOOO(iArr[length]);
        }
        return OooOooo();
    }

    @Deprecated
    public final int OooOoo() {
        Oooo0o0();
        return this.OooO0O0;
    }

    public ByteBuffer OooOoo0() {
        Oooo0o0();
        return this.OooO00o;
    }

    public int OooOooO() {
        int i;
        if (this.OooO0Oo == null || !this.OooO0o) {
            throw new AssertionError("FlatBuffers: endTable called without startTable");
        }
        OooOO0(0);
        int iOoooO0 = OoooO0();
        int i2 = this.OooO0o0 - 1;
        while (i2 >= 0 && this.OooO0Oo[i2] == 0) {
            i2--;
        }
        for (int i3 = i2; i3 >= 0; i3--) {
            int i4 = this.OooO0Oo[i3];
            OooOOo0((short) (i4 != 0 ? iOoooO0 - i4 : 0));
        }
        OooOOo0((short) (iOoooO0 - this.OooO0oo));
        OooOOo0((short) ((i2 + 3) * 2));
        int i5 = 0;
        loop2: while (true) {
            if (i5 >= this.OooOO0) {
                i = 0;
                break;
            }
            int iCapacity = this.OooO00o.capacity() - this.OooO[i5];
            int i6 = this.OooO0O0;
            short s = this.OooO00o.getShort(iCapacity);
            if (s == this.OooO00o.getShort(i6)) {
                int i7 = 2;
                while (true) {
                    if (i7 >= s) {
                        i = this.OooO[i5];
                        break loop2;
                    }
                    if (this.OooO00o.getShort(iCapacity + i7) != this.OooO00o.getShort(i6 + i7)) {
                        break;
                    }
                    i7 += 2;
                }
            }
            i5++;
        }
        if (i != 0) {
            int iCapacity2 = this.OooO00o.capacity() - iOoooO0;
            this.OooO0O0 = iCapacity2;
            this.OooO00o.putInt(iCapacity2, i - iOoooO0);
        } else {
            int i8 = this.OooOO0;
            int[] iArr = this.OooO;
            if (i8 == iArr.length) {
                this.OooO = Arrays.copyOf(iArr, i8 * 2);
            }
            int[] iArr2 = this.OooO;
            int i9 = this.OooOO0;
            this.OooOO0 = i9 + 1;
            iArr2[i9] = OoooO0();
            ByteBuffer byteBuffer = this.OooO00o;
            byteBuffer.putInt(byteBuffer.capacity() - iOoooO0, OoooO0() - iOoooO0);
        }
        this.OooO0o = false;
        return iOoooO0;
    }

    public int OooOooo() {
        if (!this.OooO0o) {
            throw new AssertionError("FlatBuffers: endVector called without startVector");
        }
        this.OooO0o = false;
        OoooOo0(this.OooOO0O);
        return OoooO0();
    }

    public void Oooo0(int i, boolean z) {
        OoooO(this.OooO0OO, (z ? 4 : 0) + 4);
        OooOOO(i);
        if (z) {
            OooOO0(this.OooO00o.capacity() - this.OooO0O0);
        }
        this.OooO00o.position(this.OooO0O0);
        this.OooO0oO = true;
    }

    public void Oooo000(int i) {
        Oooo0(i, false);
    }

    public void Oooo00O(int i, String str) {
        Oooo00o(i, str, false);
    }

    public void Oooo00o(int i, String str, boolean z) {
        OoooO(this.OooO0OO, (z ? 4 : 0) + 8);
        if (str.length() != 4) {
            throw new AssertionError("FlatBuffers: file identifier must be length 4");
        }
        for (int i2 = 3; i2 >= 0; i2--) {
            OooO0Oo((byte) str.charAt(i2));
        }
        Oooo0(i, z);
    }

    public void Oooo0O0(int i) {
        Oooo0(i, true);
    }

    public void Oooo0OO(int i, String str) {
        Oooo00o(i, str, true);
    }

    public C3994oOoooO0O Oooo0o(boolean z) {
        this.OooOO0o = z;
        return this;
    }

    public void Oooo0o0() {
        if (!this.OooO0oO) {
            throw new AssertionError("FlatBuffers: you can only access the serialized buffer after it has been finished by FlatBufferBuilder.finish().");
        }
    }

    public C3994oOoooO0O Oooo0oo(ByteBuffer byteBuffer, OooO0O0 oooO0O0) {
        this.OooOOO0 = oooO0O0;
        this.OooO00o = byteBuffer;
        byteBuffer.clear();
        this.OooO00o.order(ByteOrder.LITTLE_ENDIAN);
        this.OooO0OO = 1;
        this.OooO0O0 = this.OooO00o.capacity();
        this.OooO0o0 = 0;
        this.OooO0o = false;
        this.OooO0oO = false;
        this.OooO0oo = 0;
        this.OooOO0 = 0;
        this.OooOO0O = 0;
        return this;
    }

    public void OoooO(int i, int i2) {
        if (i > this.OooO0OO) {
            this.OooO0OO = i;
        }
        int i3 = ((~((this.OooO00o.capacity() - this.OooO0O0) + i2)) + 1) & (i - 1);
        while (this.OooO0O0 < i3 + i + i2) {
            int iCapacity = this.OooO00o.capacity();
            ByteBuffer byteBuffer = this.OooO00o;
            ByteBuffer byteBufferOooo0oO = Oooo0oO(byteBuffer, this.OooOOO0);
            this.OooO00o = byteBufferOooo0oO;
            if (byteBuffer != byteBufferOooo0oO) {
                this.OooOOO0.OooO0O0(byteBuffer);
            }
            this.OooO0O0 += this.OooO00o.capacity() - iCapacity;
        }
        OoooO0O(i3);
    }

    public int OoooO0() {
        return this.OooO00o.capacity() - this.OooO0O0;
    }

    public void OoooO00() {
        if (this.OooO0o) {
            throw new AssertionError("FlatBuffers: object serialization must not be nested.");
        }
    }

    public void OoooO0O(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            ByteBuffer byteBuffer = this.OooO00o;
            int i3 = this.OooO0O0 - 1;
            this.OooO0O0 = i3;
            byteBuffer.put(i3, (byte) 0);
        }
    }

    public void OoooOO0(boolean z) {
        ByteBuffer byteBuffer = this.OooO00o;
        int i = this.OooO0O0 - 1;
        this.OooO0O0 = i;
        byteBuffer.put(i, z ? (byte) 1 : (byte) 0);
    }

    public void OoooOOO(double d) {
        ByteBuffer byteBuffer = this.OooO00o;
        int i = this.OooO0O0 - 8;
        this.OooO0O0 = i;
        byteBuffer.putDouble(i, d);
    }

    public void OoooOOo(float f) {
        ByteBuffer byteBuffer = this.OooO00o;
        int i = this.OooO0O0 - 4;
        this.OooO0O0 = i;
        byteBuffer.putFloat(i, f);
    }

    public void OoooOo0(int i) {
        ByteBuffer byteBuffer = this.OooO00o;
        int i2 = this.OooO0O0 - 4;
        this.OooO0O0 = i2;
        byteBuffer.putInt(i2, i);
    }

    public void OoooOoO(long j) {
        ByteBuffer byteBuffer = this.OooO00o;
        int i = this.OooO0O0 - 8;
        this.OooO0O0 = i;
        byteBuffer.putLong(i, j);
    }

    public void OoooOoo(short s) {
        ByteBuffer byteBuffer = this.OooO00o;
        int i = this.OooO0O0 - 2;
        this.OooO0O0 = i;
        byteBuffer.putShort(i, s);
    }

    public void Ooooo00(int i, int i2) {
        int iCapacity = this.OooO00o.capacity() - i;
        if (this.OooO00o.getShort((iCapacity - this.OooO00o.getInt(iCapacity)) + i2) != 0) {
            return;
        }
        throw new AssertionError("FlatBuffers: field " + i2 + " must be set");
    }

    public byte[] Ooooo0o() {
        return OooooO0(this.OooO0O0, this.OooO00o.capacity() - this.OooO0O0);
    }

    public byte[] OooooO0(int i, int i2) {
        Oooo0o0();
        byte[] bArr = new byte[i2];
        this.OooO00o.position(i);
        this.OooO00o.get(bArr);
        return bArr;
    }

    public InputStream OooooOO() {
        Oooo0o0();
        ByteBuffer byteBufferDuplicate = this.OooO00o.duplicate();
        byteBufferDuplicate.position(this.OooO0O0);
        byteBufferDuplicate.limit(this.OooO00o.capacity());
        return new OooO00o(byteBufferDuplicate);
    }

    public void OooooOo(int i) {
        this.OooO0Oo[i] = OoooO0();
    }

    public void Oooooo(int i, int i2, int i3) {
        OoooO00();
        this.OooOO0O = i2;
        int i4 = i * i2;
        OoooO(4, i4);
        OoooO(i3, i4);
        this.OooO0o = true;
    }

    public void Oooooo0(int i) {
        OoooO00();
        int[] iArr = this.OooO0Oo;
        if (iArr == null || iArr.length < i) {
            this.OooO0Oo = new int[i];
        }
        this.OooO0o0 = i;
        Arrays.fill(this.OooO0Oo, 0, i, 0);
        this.OooO0o = true;
        this.OooO0oo = OoooO0();
    }

    public void o000oOoO(byte b) {
        ByteBuffer byteBuffer = this.OooO00o;
        int i = this.OooO0O0 - 1;
        this.OooO0O0 = i;
        byteBuffer.put(i, b);
    }

    public C3994oOoooO0O(int i) {
        this(i, OooO0OO.OooO00o, null, XE.OooO0Oo());
    }

    public C3994oOoooO0O(int i, OooO0O0 oooO0O0) {
        this(i, oooO0O0, null, XE.OooO0Oo());
    }

    public C3994oOoooO0O(int i, OooO0O0 oooO0O0, ByteBuffer byteBuffer, XE xe) {
        this.OooO0OO = 1;
        this.OooO0Oo = null;
        this.OooO0o0 = 0;
        this.OooO0o = false;
        this.OooO0oO = false;
        this.OooO = new int[16];
        this.OooOO0 = 0;
        this.OooOO0O = 0;
        this.OooOO0o = false;
        i = i <= 0 ? 1 : i;
        this.OooOOO0 = oooO0O0;
        if (byteBuffer != null) {
            this.OooO00o = byteBuffer;
            byteBuffer.clear();
            this.OooO00o.order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.OooO00o = oooO0O0.OooO00o(i);
        }
        this.OooOOO = xe;
        this.OooO0O0 = this.OooO00o.capacity();
    }

    public C3994oOoooO0O(ByteBuffer byteBuffer) {
        this(byteBuffer, new OooO0OO());
    }

    public C3994oOoooO0O(ByteBuffer byteBuffer, OooO0O0 oooO0O0) {
        this(byteBuffer.capacity(), oooO0O0, byteBuffer, XE.OooO0Oo());
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoooO0O$OooO0O0 */
    public static abstract class OooO0O0 {
        public abstract ByteBuffer OooO00o(int i);

        public void OooO0O0(ByteBuffer byteBuffer) {
        }
    }
}
