package com.ninja.engine;

import android.util.SparseBooleanArray;
import android.util.SparseIntArray;

/* JADX INFO: renamed from: com.ninja.engine.o0OoO00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2812o0OoO00O<T> {
    public static final String OooOOoo = "AsyncListUtil";
    public static final boolean OooOo00 = false;
    public final Class<T> OooO00o;
    public final int OooO0O0;
    public final OooO0OO<T> OooO0OO;
    public final AbstractC2813OooO0Oo OooO0Oo;
    public final InterfaceC1844iz.OooO0O0<T> OooO0o;
    public final C5323uz<T> OooO0o0;
    public final InterfaceC1844iz.OooO00o<T> OooO0oO;
    public boolean OooOO0O;
    public final InterfaceC1844iz.OooO00o<T> OooOOo;
    public final InterfaceC1844iz.OooO0O0<T> OooOOo0;
    public final int[] OooO0oo = new int[2];
    public final int[] OooO = new int[2];
    public final int[] OooOO0 = new int[2];
    public int OooOO0o = 0;
    public int OooOOO0 = 0;
    public int OooOOO = 0;
    public int OooOOOO = 0;
    public final SparseIntArray OooOOOo = new SparseIntArray();

    /* JADX INFO: renamed from: com.ninja.engine.o0OoO00O$OooO00o */
    public class OooO00o implements InterfaceC1844iz.OooO0O0<T> {
        public OooO00o() {
        }

        @Override // com.ninja.engine.InterfaceC1844iz.OooO0O0
        public void OooO00o(int i, C5323uz.OooO00o<T> oooO00o) {
            if (!OooO0Oo(i)) {
                C2812o0OoO00O.this.OooO0oO.OooO0O0(oooO00o);
                return;
            }
            C5323uz.OooO00o<T> OooO00o = C2812o0OoO00O.this.OooO0o0.OooO00o(oooO00o);
            if (OooO00o != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("duplicate tile @");
                sb.append(OooO00o.OooO0O0);
                C2812o0OoO00O.this.OooO0oO.OooO0O0(OooO00o);
            }
            int i2 = oooO00o.OooO0O0 + oooO00o.OooO0OO;
            int i3 = 0;
            while (i3 < C2812o0OoO00O.this.OooOOOo.size()) {
                int iKeyAt = C2812o0OoO00O.this.OooOOOo.keyAt(i3);
                if (oooO00o.OooO0O0 > iKeyAt || iKeyAt >= i2) {
                    i3++;
                } else {
                    C2812o0OoO00O.this.OooOOOo.removeAt(i3);
                    C2812o0OoO00O.this.OooO0Oo.OooO0Oo(iKeyAt);
                }
            }
        }

        @Override // com.ninja.engine.InterfaceC1844iz.OooO0O0
        public void OooO0O0(int i, int i2) {
            if (OooO0Oo(i)) {
                C5323uz.OooO00o<T> oooO00oOooO0o0 = C2812o0OoO00O.this.OooO0o0.OooO0o0(i2);
                if (oooO00oOooO0o0 != null) {
                    C2812o0OoO00O.this.OooO0oO.OooO0O0(oooO00oOooO0o0);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("tile not found @");
                sb.append(i2);
            }
        }

        @Override // com.ninja.engine.InterfaceC1844iz.OooO0O0
        public void OooO0OO(int i, int i2) {
            if (OooO0Oo(i)) {
                C2812o0OoO00O c2812o0OoO00O = C2812o0OoO00O.this;
                c2812o0OoO00O.OooOOO0 = i2;
                c2812o0OoO00O.OooO0Oo.OooO0OO();
                C2812o0OoO00O c2812o0OoO00O2 = C2812o0OoO00O.this;
                c2812o0OoO00O2.OooOOO = c2812o0OoO00O2.OooOOOO;
                OooO0o0();
                C2812o0OoO00O c2812o0OoO00O3 = C2812o0OoO00O.this;
                c2812o0OoO00O3.OooOO0O = false;
                c2812o0OoO00O3.OooO0oO();
            }
        }

        public final boolean OooO0Oo(int i) {
            return i == C2812o0OoO00O.this.OooOOOO;
        }

        public final void OooO0o0() {
            for (int i = 0; i < C2812o0OoO00O.this.OooO0o0.OooO0o(); i++) {
                C2812o0OoO00O c2812o0OoO00O = C2812o0OoO00O.this;
                c2812o0OoO00O.OooO0oO.OooO0O0(c2812o0OoO00O.OooO0o0.OooO0OO(i));
            }
            C2812o0OoO00O.this.OooO0o0.OooO0O0();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OoO00O$OooO0O0 */
    public class OooO0O0 implements InterfaceC1844iz.OooO00o<T> {
        public C5323uz.OooO00o<T> OooO00o;
        public final SparseBooleanArray OooO0O0 = new SparseBooleanArray();
        public int OooO0OO;
        public int OooO0Oo;
        public int OooO0o;
        public int OooO0o0;

        public OooO0O0() {
        }

        public final boolean OooO(int i) {
            return this.OooO0O0.get(i);
        }

        @Override // com.ninja.engine.InterfaceC1844iz.OooO00o
        public void OooO00o(int i, int i2, int i3, int i4, int i5) {
            if (i > i2) {
                return;
            }
            int iOooO0oo = OooO0oo(i);
            int iOooO0oo2 = OooO0oo(i2);
            this.OooO0o0 = OooO0oo(i3);
            int iOooO0oo3 = OooO0oo(i4);
            this.OooO0o = iOooO0oo3;
            if (i5 == 1) {
                OooOO0o(this.OooO0o0, iOooO0oo2, i5, true);
                OooOO0o(iOooO0oo2 + C2812o0OoO00O.this.OooO0O0, this.OooO0o, i5, false);
            } else {
                OooOO0o(iOooO0oo, iOooO0oo3, i5, false);
                OooOO0o(this.OooO0o0, iOooO0oo - C2812o0OoO00O.this.OooO0O0, i5, true);
            }
        }

        @Override // com.ninja.engine.InterfaceC1844iz.OooO00o
        public void OooO0O0(C5323uz.OooO00o<T> oooO00o) {
            C2812o0OoO00O.this.OooO0OO.OooO0OO(oooO00o.OooO00o, oooO00o.OooO0OO);
            oooO00o.OooO0Oo = this.OooO00o;
            this.OooO00o = oooO00o;
        }

        @Override // com.ninja.engine.InterfaceC1844iz.OooO00o
        public void OooO0OO(int i, int i2) {
            if (OooO(i)) {
                return;
            }
            C5323uz.OooO00o<T> oooO00oOooO0o0 = OooO0o0();
            oooO00oOooO0o0.OooO0O0 = i;
            int iMin = Math.min(C2812o0OoO00O.this.OooO0O0, this.OooO0Oo - i);
            oooO00oOooO0o0.OooO0OO = iMin;
            C2812o0OoO00O.this.OooO0OO.OooO00o(oooO00oOooO0o0.OooO00o, oooO00oOooO0o0.OooO0O0, iMin);
            OooO0oO(i2);
            OooO0o(oooO00oOooO0o0);
        }

        @Override // com.ninja.engine.InterfaceC1844iz.OooO00o
        public void OooO0Oo(int i) {
            this.OooO0OO = i;
            this.OooO0O0.clear();
            int iOooO0Oo = C2812o0OoO00O.this.OooO0OO.OooO0Oo();
            this.OooO0Oo = iOooO0Oo;
            C2812o0OoO00O.this.OooO0o.OooO0OO(this.OooO0OO, iOooO0Oo);
        }

        public final void OooO0o(C5323uz.OooO00o<T> oooO00o) {
            this.OooO0O0.put(oooO00o.OooO0O0, true);
            C2812o0OoO00O.this.OooO0o.OooO00o(this.OooO0OO, oooO00o);
        }

        public final C5323uz.OooO00o<T> OooO0o0() {
            C5323uz.OooO00o<T> oooO00o = this.OooO00o;
            if (oooO00o != null) {
                this.OooO00o = oooO00o.OooO0Oo;
                return oooO00o;
            }
            C2812o0OoO00O c2812o0OoO00O = C2812o0OoO00O.this;
            return new C5323uz.OooO00o<>(c2812o0OoO00O.OooO00o, c2812o0OoO00O.OooO0O0);
        }

        public final void OooO0oO(int i) {
            int iOooO0O0 = C2812o0OoO00O.this.OooO0OO.OooO0O0();
            while (this.OooO0O0.size() >= iOooO0O0) {
                int iKeyAt = this.OooO0O0.keyAt(0);
                SparseBooleanArray sparseBooleanArray = this.OooO0O0;
                int iKeyAt2 = sparseBooleanArray.keyAt(sparseBooleanArray.size() - 1);
                int i2 = this.OooO0o0 - iKeyAt;
                int i3 = iKeyAt2 - this.OooO0o;
                if (i2 > 0 && (i2 >= i3 || i == 2)) {
                    OooOO0O(iKeyAt);
                } else {
                    if (i3 <= 0) {
                        return;
                    }
                    if (i2 >= i3 && i != 1) {
                        return;
                    } else {
                        OooOO0O(iKeyAt2);
                    }
                }
            }
        }

        public final int OooO0oo(int i) {
            return i - (i % C2812o0OoO00O.this.OooO0O0);
        }

        public final void OooOO0(String str, Object... objArr) {
            StringBuilder sb = new StringBuilder();
            sb.append("[BKGR] ");
            sb.append(String.format(str, objArr));
        }

        public final void OooOO0O(int i) {
            this.OooO0O0.delete(i);
            C2812o0OoO00O.this.OooO0o.OooO0O0(this.OooO0OO, i);
        }

        public final void OooOO0o(int i, int i2, int i3, boolean z) {
            int i4 = i;
            while (i4 <= i2) {
                C2812o0OoO00O.this.OooO0oO.OooO0OO(z ? (i2 + i) - i4 : i4, i3);
                i4 += C2812o0OoO00O.this.OooO0O0;
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OoO00O$OooO0Oo, reason: case insensitive filesystem */
    public static abstract class AbstractC2813OooO0Oo {
        public static final int OooO00o = 0;
        public static final int OooO0O0 = 1;
        public static final int OooO0OO = 2;

        @XD
        public void OooO00o(@InterfaceC1485da int[] iArr, @InterfaceC1485da int[] iArr2, int i) {
            int i2 = iArr[1];
            int i3 = iArr[0];
            int i4 = (i2 - i3) + 1;
            int i5 = i4 / 2;
            iArr2[0] = i3 - (i == 1 ? i4 : i5);
            if (i != 2) {
                i4 = i5;
            }
            iArr2[1] = i2 + i4;
        }

        @XD
        public abstract void OooO0O0(@InterfaceC1485da int[] iArr);

        @XD
        public abstract void OooO0OO();

        @XD
        public abstract void OooO0Oo(int i);
    }

    public C2812o0OoO00O(@InterfaceC1485da Class<T> cls, int i, @InterfaceC1485da OooO0OO<T> oooO0OO, @InterfaceC1485da AbstractC2813OooO0Oo abstractC2813OooO0Oo) {
        OooO00o oooO00o = new OooO00o();
        this.OooOOo0 = oooO00o;
        OooO0O0 oooO0O0 = new OooO0O0();
        this.OooOOo = oooO0O0;
        this.OooO00o = cls;
        this.OooO0O0 = i;
        this.OooO0OO = oooO0OO;
        this.OooO0Oo = abstractC2813OooO0Oo;
        this.OooO0o0 = new C5323uz<>(i);
        C5064r6 c5064r6 = new C5064r6();
        this.OooO0o = c5064r6.OooO00o(oooO00o);
        this.OooO0oO = c5064r6.OooO0O0(oooO0O0);
        OooO0o();
    }

    @InterfaceC0711Ka
    public T OooO00o(int i) {
        if (i < 0 || i >= this.OooOOO0) {
            throw new IndexOutOfBoundsException(i + " is not within 0 and " + this.OooOOO0);
        }
        T tOooO0Oo = this.OooO0o0.OooO0Oo(i);
        if (tOooO0Oo == null && !OooO0OO()) {
            this.OooOOOo.put(i, 0);
        }
        return tOooO0Oo;
    }

    public int OooO0O0() {
        return this.OooOOO0;
    }

    public final boolean OooO0OO() {
        return this.OooOOOO != this.OooOOO;
    }

    public void OooO0Oo(String str, Object... objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append("[MAIN] ");
        sb.append(String.format(str, objArr));
    }

    public void OooO0o() {
        this.OooOOOo.clear();
        InterfaceC1844iz.OooO00o<T> oooO00o = this.OooO0oO;
        int i = this.OooOOOO + 1;
        this.OooOOOO = i;
        oooO00o.OooO0Oo(i);
    }

    public void OooO0o0() {
        if (OooO0OO()) {
            return;
        }
        OooO0oO();
        this.OooOO0O = true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    public void OooO0oO() {
        int i;
        this.OooO0Oo.OooO0O0(this.OooO0oo);
        int[] iArr = this.OooO0oo;
        int i2 = iArr[0];
        int i3 = iArr[1];
        if (i2 > i3 || i2 < 0 || i3 >= this.OooOOO0) {
            return;
        }
        if (this.OooOO0O) {
            int[] iArr2 = this.OooO;
            if (i2 > iArr2[1] || (i = iArr2[0]) > i3) {
                this.OooOO0o = 0;
            } else if (i2 < i) {
                this.OooOO0o = 1;
            } else if (i2 > i) {
                this.OooOO0o = 2;
            }
        } else {
            this.OooOO0o = 0;
        }
        int[] iArr3 = this.OooO;
        iArr3[0] = i2;
        iArr3[1] = i3;
        this.OooO0Oo.OooO00o(iArr, this.OooOO0, this.OooOO0o);
        int[] iArr4 = this.OooOO0;
        iArr4[0] = Math.min(this.OooO0oo[0], Math.max(iArr4[0], 0));
        int[] iArr5 = this.OooOO0;
        iArr5[1] = Math.max(this.OooO0oo[1], Math.min(iArr5[1], this.OooOOO0 - 1));
        InterfaceC1844iz.OooO00o<T> oooO00o = this.OooO0oO;
        int[] iArr6 = this.OooO0oo;
        int i4 = iArr6[0];
        int i5 = iArr6[1];
        int[] iArr7 = this.OooOO0;
        oooO00o.OooO00o(i4, i5, iArr7[0], iArr7[1], this.OooOO0o);
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OoO00O$OooO0OO */
    public static abstract class OooO0OO<T> {
        @InterfaceC1612fK
        public abstract void OooO00o(@InterfaceC1485da T[] tArr, int i, int i2);

        @InterfaceC1612fK
        public int OooO0O0() {
            return 10;
        }

        @InterfaceC1612fK
        public abstract int OooO0Oo();

        @InterfaceC1612fK
        public void OooO0OO(@InterfaceC1485da T[] tArr, int i) {
        }
    }
}
