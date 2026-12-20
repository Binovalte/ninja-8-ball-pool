package com.ninja.engine;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ninja.engine.oOoooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4001oOoooo {
    public static final int OooO = 1;
    public static final int OooO0oo = 0;
    public static final int OooOO0 = 2;
    public static final int OooOO0O = 3;
    public static final int OooOO0o = 4;
    public static final int OooOOO = 0;
    public static final int OooOOO0 = 7;
    public static final int OooOOOO = 1;
    public static final int OooOOOo = 2;
    public static final /* synthetic */ boolean OooOOo = false;
    public static final int OooOOo0 = 3;
    public final InterfaceC0848Ok OooO00o;
    public final ArrayList<OooO0O0> OooO0O0;
    public final HashMap<String, Integer> OooO0OO;
    public final HashMap<String, Integer> OooO0Oo;
    public boolean OooO0o;
    public final int OooO0o0;
    public Comparator<OooO0O0> OooO0oO;

    /* JADX INFO: renamed from: com.ninja.engine.oOoooo$OooO00o */
    public class OooO00o implements Comparator<OooO0O0> {
        public OooO00o() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public int compare(OooO0O0 oooO0O0, OooO0O0 oooO0O1) {
            byte b;
            byte b2;
            int i = oooO0O0.OooO0o0;
            int i2 = oooO0O1.OooO0o0;
            do {
                b = C4001oOoooo.this.OooO00o.get(i);
                b2 = C4001oOoooo.this.OooO00o.get(i2);
                if (b == 0) {
                    return b - b2;
                }
                i++;
                i2++;
            } while (b == b2);
            return b - b2;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoooo$OooO0O0 */
    public static class OooO0O0 {
        public static final /* synthetic */ boolean OooO0o = false;
        public final int OooO00o;
        public final int OooO0O0;
        public final double OooO0OO;
        public long OooO0Oo;
        public int OooO0o0;

        public OooO0O0(int i, int i2, int i3, double d) {
            this.OooO0o0 = i;
            this.OooO00o = i2;
            this.OooO0O0 = i3;
            this.OooO0OO = d;
            this.OooO0Oo = Long.MIN_VALUE;
        }

        public static int OooO(int i, int i2, long j, int i3, int i4) {
            if (C3996oOoooOO0.OooOO0(i)) {
                return i2;
            }
            for (int i5 = 1; i5 <= 32; i5 *= 2) {
                int iOooOooo = C4001oOoooo.OooOooo((int) (((long) ((OooOOo0(i3, i5) + i3) + (i4 * i5))) - j));
                if ((1 << iOooOooo) == i5) {
                    return iOooOooo;
                }
            }
            return 3;
        }

        public static OooO0O0 OooO0o(int i, int i2, int i3, int i4) {
            return new OooO0O0(i, i3, i4, i2);
        }

        public static OooO0O0 OooO0oO(int i, boolean z) {
            return new OooO0O0(i, 26, 0, z ? 1L : 0L);
        }

        public static OooO0O0 OooOO0(int i, float f) {
            return new OooO0O0(i, 3, 2, f);
        }

        public static OooO0O0 OooOO0O(int i, double d) {
            return new OooO0O0(i, 3, 3, d);
        }

        public static OooO0O0 OooOO0o(int i, int i2) {
            return new OooO0O0(i, 1, 1, i2);
        }

        public static OooO0O0 OooOOO(int i, long j) {
            return new OooO0O0(i, 1, 3, j);
        }

        public static OooO0O0 OooOOO0(int i, int i2) {
            return new OooO0O0(i, 1, 2, i2);
        }

        public static OooO0O0 OooOOOO(int i, int i2) {
            return new OooO0O0(i, 1, 0, i2);
        }

        public static byte OooOOOo(int i, int i2) {
            return (byte) (i | (i2 << 2));
        }

        public static int OooOOo0(int i, int i2) {
            return ((~i) + 1) & (i2 - 1);
        }

        public static OooO0O0 OooOo(int i, int i2) {
            return new OooO0O0(i, 2, 0, i2);
        }

        public static OooO0O0 OooOo0(int i, int i2) {
            return new OooO0O0(i, 2, 1, i2);
        }

        public static OooO0O0 OooOo0O(int i, int i2) {
            return new OooO0O0(i, 2, 2, i2);
        }

        public static OooO0O0 OooOo0o(int i, long j) {
            return new OooO0O0(i, 2, 3, j);
        }

        public final int OooO0oo(int i, int i2) {
            return OooO(this.OooO00o, this.OooO0O0, this.OooO0Oo, i, i2);
        }

        public final byte OooOOo() {
            return OooOOoo(0);
        }

        public final byte OooOOoo(int i) {
            return OooOOOo(OooOo00(i), this.OooO00o);
        }

        public final int OooOo00(int i) {
            return C3996oOoooOO0.OooOO0(this.OooO00o) ? Math.max(this.OooO0O0, i) : this.OooO0O0;
        }

        public OooO0O0(int i, int i2, int i3, long j) {
            this.OooO0o0 = i;
            this.OooO00o = i2;
            this.OooO0O0 = i3;
            this.OooO0Oo = j;
            this.OooO0OO = Double.MIN_VALUE;
        }
    }

    public C4001oOoooo() {
        this(256);
    }

    public static int OooOooo(long j) {
        if (j <= C3996oOoooOO0.OooOO0.OooO00o((byte) -1)) {
            return 0;
        }
        if (j <= C3996oOoooOO0.OooOO0.OooO0OO((short) -1)) {
            return 1;
        }
        return j <= C3996oOoooOO0.OooOO0.OooO0O0(-1) ? 2 : 3;
    }

    public int OooO(String str, byte[] bArr) {
        OooO0O0 oooO0O0Oooo00O = Oooo00O(OooOo0(str), bArr, 25, false);
        this.OooO0O0.add(oooO0O0Oooo00O);
        return (int) oooO0O0Oooo00O.OooO0Oo;
    }

    public final int OooO0O0(int i) {
        int i2 = 1 << i;
        int iOooOOo0 = OooO0O0.OooOOo0(this.OooO00o.OooOOoo(), i2);
        while (true) {
            int i3 = iOooOOo0 - 1;
            if (iOooOOo0 == 0) {
                return i2;
            }
            this.OooO00o.OooOoO0((byte) 0);
            iOooOOo0 = i3;
        }
    }

    public final OooO0O0 OooO0OO(int i, int i2) {
        long j = i2;
        int iMax = Math.max(0, OooOooo(j));
        int i3 = i;
        while (i3 < this.OooO0O0.size()) {
            i3++;
            iMax = Math.max(iMax, OooO0O0.OooO(4, 0, this.OooO0O0.get(i3).OooO0o0, this.OooO00o.OooOOoo(), i3));
        }
        int iOooO0O0 = OooO0O0(iMax);
        Oooo0(j, iOooO0O0);
        int iOooOOoo = this.OooO00o.OooOOoo();
        while (i < this.OooO0O0.size()) {
            int i4 = this.OooO0O0.get(i).OooO0o0;
            Oooo0O0(this.OooO0O0.get(i).OooO0o0, iOooO0O0);
            i++;
        }
        return new OooO0O0(-1, C3996oOoooOO0.OooOOo0(4, 0), iMax, iOooOOoo);
    }

    public final OooO0O0 OooO0Oo(int i, int i2, int i3, boolean z, boolean z2, OooO0O0 oooO0O0) {
        int i4;
        int iOooOOo0;
        int i5 = i3;
        long j = i5;
        int iMax = Math.max(0, OooOooo(j));
        if (oooO0O0 != null) {
            iMax = Math.max(iMax, oooO0O0.OooO0oo(this.OooO00o.OooOOoo(), 0));
            i4 = 3;
        } else {
            i4 = 1;
        }
        int i6 = 4;
        int iMax2 = iMax;
        for (int i7 = i2; i7 < this.OooO0O0.size(); i7++) {
            iMax2 = Math.max(iMax2, this.OooO0O0.get(i7).OooO0oo(this.OooO00o.OooOOoo(), i7 + i4));
            if (z && i7 == i2) {
                i6 = this.OooO0O0.get(i7).OooO00o;
                if (!C3996oOoooOO0.OooOO0o(i6)) {
                    throw new C3996oOoooOO0.OooO0O0("TypedVector does not support this element type");
                }
            }
        }
        int i8 = i2;
        int iOooO0O0 = OooO0O0(iMax2);
        if (oooO0O0 != null) {
            Oooo0O0(oooO0O0.OooO0Oo, iOooO0O0);
            Oooo0(1 << oooO0O0.OooO0O0, iOooO0O0);
        }
        if (!z2) {
            Oooo0(j, iOooO0O0);
        }
        int iOooOOoo = this.OooO00o.OooOOoo();
        for (int i9 = i8; i9 < this.OooO0O0.size(); i9++) {
            Oooo000(this.OooO0O0.get(i9), iOooO0O0);
        }
        if (!z) {
            while (i8 < this.OooO0O0.size()) {
                this.OooO00o.OooOoO0(this.OooO0O0.get(i8).OooOOoo(iMax2));
                i8++;
            }
        }
        if (oooO0O0 != null) {
            iOooOOo0 = 9;
        } else if (z) {
            if (!z2) {
                i5 = 0;
            }
            iOooOOo0 = C3996oOoooOO0.OooOOo0(i6, i5);
        } else {
            iOooOOo0 = 10;
        }
        return new OooO0O0(i, iOooOOo0, iMax2, iOooOOoo);
    }

    public int OooO0o(String str, int i, boolean z, boolean z2) {
        OooO0O0 oooO0O0OooO0Oo = OooO0Oo(OooOo0(str), i, this.OooO0O0.size() - i, z, z2, null);
        while (this.OooO0O0.size() > i) {
            ArrayList<OooO0O0> arrayList = this.OooO0O0;
            arrayList.remove(arrayList.size() - 1);
        }
        this.OooO0O0.add(oooO0O0OooO0Oo);
        return (int) oooO0O0OooO0Oo.OooO0Oo;
    }

    public int OooO0o0(String str, int i) {
        int iOooOo0 = OooOo0(str);
        ArrayList<OooO0O0> arrayList = this.OooO0O0;
        Collections.sort(arrayList.subList(i, arrayList.size()), this.OooO0oO);
        OooO0O0 oooO0O0OooO0Oo = OooO0Oo(iOooOo0, i, this.OooO0O0.size() - i, false, false, OooO0OO(i, this.OooO0O0.size() - i));
        while (this.OooO0O0.size() > i) {
            ArrayList<OooO0O0> arrayList2 = this.OooO0O0;
            arrayList2.remove(arrayList2.size() - 1);
        }
        this.OooO0O0.add(oooO0O0OooO0Oo);
        return (int) oooO0O0OooO0Oo.OooO0Oo;
    }

    public ByteBuffer OooO0oO() {
        int iOooO0O0 = OooO0O0(this.OooO0O0.get(0).OooO0oo(this.OooO00o.OooOOoo(), 0));
        Oooo000(this.OooO0O0.get(0), iOooO0O0);
        this.OooO00o.OooOoO0(this.OooO0O0.get(0).OooOOo());
        this.OooO00o.OooOoO0((byte) iOooO0O0);
        this.OooO0o = true;
        return ByteBuffer.wrap(this.OooO00o.OooOO0(), 0, this.OooO00o.OooOOoo());
    }

    public InterfaceC0848Ok OooO0oo() {
        return this.OooO00o;
    }

    public int OooOO0(byte[] bArr) {
        return OooO(null, bArr);
    }

    public void OooOO0O(String str, boolean z) {
        this.OooO0O0.add(OooO0O0.OooO0oO(OooOo0(str), z));
    }

    public void OooOO0o(boolean z) {
        OooOO0O(null, z);
    }

    public void OooOOO(float f) {
        OooOOOo(null, f);
    }

    public void OooOOO0(double d) {
        OooOOOO(null, d);
    }

    public void OooOOOO(String str, double d) {
        this.OooO0O0.add(OooO0O0.OooOO0O(OooOo0(str), d));
    }

    public void OooOOOo(String str, float f) {
        this.OooO0O0.add(OooO0O0.OooOO0(OooOo0(str), f));
    }

    public void OooOOo(long j) {
        OooOo00(null, j);
    }

    public void OooOOo0(int i) {
        OooOOoo(null, i);
    }

    public void OooOOoo(String str, int i) {
        OooOo00(str, i);
    }

    public void OooOo(int i) {
        OooOoO(null, i);
    }

    public final int OooOo0(String str) {
        if (str == null) {
            return -1;
        }
        int iOooOOoo = this.OooO00o.OooOOoo();
        if ((this.OooO0o0 & 1) != 0) {
            Integer num = this.OooO0OO.get(str);
            if (num != null) {
                return num.intValue();
            }
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            this.OooO00o.OooOo(bytes, 0, bytes.length);
        } else {
            byte[] bytes2 = str.getBytes(StandardCharsets.UTF_8);
            this.OooO00o.OooOo(bytes2, 0, bytes2.length);
        }
        this.OooO00o.OooOoO0((byte) 0);
        this.OooO0OO.put(str, Integer.valueOf(iOooOOoo));
        return iOooOOoo;
    }

    public void OooOo00(String str, long j) {
        ArrayList<OooO0O0> arrayList;
        OooO0O0 oooO0O0OooOOO;
        int iOooOo0 = OooOo0(str);
        if (-128 <= j && j <= 127) {
            arrayList = this.OooO0O0;
            oooO0O0OooOOO = OooO0O0.OooOOOO(iOooOo0, (int) j);
        } else if (-32768 <= j && j <= 32767) {
            arrayList = this.OooO0O0;
            oooO0O0OooOOO = OooO0O0.OooOO0o(iOooOo0, (int) j);
        } else if (-2147483648L > j || j > 2147483647L) {
            arrayList = this.OooO0O0;
            oooO0O0OooOOO = OooO0O0.OooOOO(iOooOo0, j);
        } else {
            arrayList = this.OooO0O0;
            oooO0O0OooOOO = OooO0O0.OooOOO0(iOooOo0, (int) j);
        }
        arrayList.add(oooO0O0OooOOO);
    }

    public int OooOo0O(String str) {
        return OooOo0o(null, str);
    }

    public int OooOo0o(String str, String str2) {
        OooO0O0 oooO0O0Oooo0OO;
        int iOooOo0 = OooOo0(str);
        if ((this.OooO0o0 & 2) != 0) {
            Integer num = this.OooO0Oo.get(str2);
            if (num != null) {
                this.OooO0O0.add(OooO0O0.OooO0o(iOooOo0, num.intValue(), 5, OooOooo(str2.length())));
                return num.intValue();
            }
            oooO0O0Oooo0OO = Oooo0OO(iOooOo0, str2);
            this.OooO0Oo.put(str2, Integer.valueOf((int) oooO0O0Oooo0OO.OooO0Oo));
        } else {
            oooO0O0Oooo0OO = Oooo0OO(iOooOo0, str2);
        }
        this.OooO0O0.add(oooO0O0Oooo0OO);
        return (int) oooO0O0Oooo0OO.OooO0Oo;
    }

    public final void OooOoO(String str, long j) {
        OooO0O0 oooO0O0OooOo0O;
        int iOooOo0 = OooOo0(str);
        int iOooOooo = OooOooo(j);
        if (iOooOooo == 0) {
            oooO0O0OooOo0O = OooO0O0.OooOo(iOooOo0, (int) j);
        } else if (iOooOooo == 1) {
            oooO0O0OooOo0O = OooO0O0.OooOo0(iOooOo0, (int) j);
        } else {
            oooO0O0OooOo0O = iOooOooo == 2 ? OooO0O0.OooOo0O(iOooOo0, (int) j) : OooO0O0.OooOo0o(iOooOo0, j);
        }
        this.OooO0O0.add(oooO0O0OooOo0O);
    }

    public void OooOoO0(long j) {
        OooOoO(null, j);
    }

    public final void OooOoOO(String str, long j) {
        this.OooO0O0.add(OooO0O0.OooOo0o(OooOo0(str), j));
    }

    public int OooOoo() {
        return this.OooO0O0.size();
    }

    public void OooOoo0(BigInteger bigInteger) {
        OooOoOO(null, bigInteger.longValue());
    }

    public int OooOooO() {
        return this.OooO0O0.size();
    }

    public final void Oooo0(long j, int i) {
        if (i == 1) {
            this.OooO00o.OooOoO0((byte) j);
            return;
        }
        if (i == 2) {
            this.OooO00o.OooO0oo((short) j);
        } else if (i == 4) {
            this.OooO00o.OooOo0o((int) j);
        } else {
            if (i != 8) {
                return;
            }
            this.OooO00o.OooOoOO(j);
        }
    }

    public final void Oooo000(OooO0O0 oooO0O0, int i) {
        int i2 = oooO0O0.OooO00o;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            if (i2 == 3) {
                Oooo00o(oooO0O0.OooO0OO, i);
                return;
            } else if (i2 != 26) {
                Oooo0O0(oooO0O0.OooO0Oo, i);
                return;
            }
        }
        Oooo0(oooO0O0.OooO0Oo, i);
    }

    public final OooO0O0 Oooo00O(int i, byte[] bArr, int i2, boolean z) {
        int iOooOooo = OooOooo(bArr.length);
        Oooo0(bArr.length, OooO0O0(iOooOooo));
        int iOooOOoo = this.OooO00o.OooOOoo();
        this.OooO00o.OooOo(bArr, 0, bArr.length);
        if (z) {
            this.OooO00o.OooOoO0((byte) 0);
        }
        return OooO0O0.OooO0o(i, iOooOOoo, i2, iOooOooo);
    }

    public final void Oooo00o(double d, int i) {
        if (i == 4) {
            this.OooO00o.OooOo0O((float) d);
        } else if (i == 8) {
            this.OooO00o.OooO0oO(d);
        }
    }

    public final void Oooo0O0(long j, int i) {
        Oooo0((int) (((long) this.OooO00o.OooOOoo()) - j), i);
    }

    public final OooO0O0 Oooo0OO(int i, String str) {
        return Oooo00O(i, str.getBytes(StandardCharsets.UTF_8), 5, true);
    }

    public C4001oOoooo(int i) {
        this(new C2576o00oooo0(i), 1);
    }

    public C4001oOoooo(InterfaceC0848Ok interfaceC0848Ok, int i) {
        this.OooO0O0 = new ArrayList<>();
        this.OooO0OO = new HashMap<>();
        this.OooO0Oo = new HashMap<>();
        this.OooO0o = false;
        this.OooO0oO = new OooO00o();
        this.OooO00o = interfaceC0848Ok;
        this.OooO0o0 = i;
    }

    public C4001oOoooo(ByteBuffer byteBuffer) {
        this(byteBuffer, 1);
    }

    @Deprecated
    public C4001oOoooo(ByteBuffer byteBuffer, int i) {
        this(new C2576o00oooo0(byteBuffer.array()), i);
    }
}
