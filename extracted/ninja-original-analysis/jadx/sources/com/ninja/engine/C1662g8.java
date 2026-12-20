package com.ninja.engine;

import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.g8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nLongList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongList.kt\nandroidx/collection/MutableLongList\n+ 2 LongList.kt\nandroidx/collection/LongList\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,969:1\n549#1:970\n70#2:971\n253#2,6:974\n70#2:980\n70#2:981\n70#2:982\n70#2:989\n70#2:990\n13607#3,2:972\n1675#3,6:983\n*S KotlinDebug\n*F\n+ 1 LongList.kt\nandroidx/collection/MutableLongList\n*L\n692#1:970\n753#1:971\n772#1:974,6\n783#1:980\n787#1:981\n834#1:982\n850#1:989\n869#1:990\n763#1:972,2\n836#1:983,6\n*E\n"})
public final class C1662g8 extends oOOO0O0O {
    public C1662g8() {
        this(0, 1, null);
    }

    public static /* synthetic */ void o0ooOoO(C1662g8 c1662g8, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = c1662g8.OooO0O0;
        }
        c1662g8.o0ooOOo(i);
    }

    public final void OoooOOO(@InterfaceC4663ooOoOooO(from = 0) int i, long j) {
        int i2;
        if (i < 0 || i > (i2 = this.OooO0O0)) {
            throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.OooO0O0);
        }
        OooooO0(i2 + 1);
        long[] jArr = this.OooO00o;
        int i3 = this.OooO0O0;
        if (i != i3) {
            C2602o0O000o0.oo0o0Oo(jArr, jArr, i + 1, i, i3);
        }
        jArr[i] = j;
        this.OooO0O0++;
    }

    public final boolean OoooOOo(long j) {
        OooooO0(this.OooO0O0 + 1);
        long[] jArr = this.OooO00o;
        int i = this.OooO0O0;
        jArr[i] = j;
        this.OooO0O0 = i + 1;
        return true;
    }

    public final boolean OoooOo0(@InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC1993ka oOOO0O0O oooo0o0o) {
        C4897ooooo0.OooOOOo(oooo0o0o, "elements");
        if (i < 0 || i > this.OooO0O0) {
            throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.OooO0O0);
        }
        if (oooo0o0o.OooOoo0()) {
            return false;
        }
        OooooO0(this.OooO0O0 + oooo0o0o.OooO0O0);
        long[] jArr = this.OooO00o;
        int i2 = this.OooO0O0;
        if (i != i2) {
            C2602o0O000o0.oo0o0Oo(jArr, jArr, oooo0o0o.OooO0O0 + i, i, i2);
        }
        C2602o0O000o0.oo0o0Oo(oooo0o0o.OooO00o, jArr, i, 0, oooo0o0o.OooO0O0);
        this.OooO0O0 += oooo0o0o.OooO0O0;
        return true;
    }

    public final boolean OoooOoO(@InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC1993ka long[] jArr) {
        int i2;
        C4897ooooo0.OooOOOo(jArr, "elements");
        if (i < 0 || i > (i2 = this.OooO0O0)) {
            throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.OooO0O0);
        }
        if (jArr.length == 0) {
            return false;
        }
        OooooO0(i2 + jArr.length);
        long[] jArr2 = this.OooO00o;
        int i3 = this.OooO0O0;
        if (i != i3) {
            C2602o0O000o0.oo0o0Oo(jArr2, jArr2, jArr.length + i, i, i3);
        }
        C2602o0O000o0.o00000OO(jArr, jArr2, i, 0, 0, 12, null);
        this.OooO0O0 += jArr.length;
        return true;
    }

    public final boolean OoooOoo(@InterfaceC1993ka oOOO0O0O oooo0o0o) {
        C4897ooooo0.OooOOOo(oooo0o0o, "elements");
        return OoooOo0(this.OooO0O0, oooo0o0o);
    }

    public final boolean Ooooo00(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "elements");
        return OoooOoO(this.OooO0O0, jArr);
    }

    public final void Ooooo0o() {
        this.OooO0O0 = 0;
    }

    public final void OooooO0(int i) {
        long[] jArr = this.OooO00o;
        if (jArr.length < i) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i, (jArr.length * 3) / 2));
            C4897ooooo0.OooOOOO(jArrCopyOf, "copyOf(this, newSize)");
            this.OooO00o = jArrCopyOf;
        }
    }

    public final int OooooOO() {
        return this.OooO00o.length;
    }

    public final void OooooOo(long j) {
        ooOO(j);
    }

    public final void Oooooo(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "elements");
        for (long j : jArr) {
            ooOO(j);
        }
    }

    public final void Oooooo0(@InterfaceC1993ka oOOO0O0O oooo0o0o) {
        C4897ooooo0.OooOOOo(oooo0o0o, "elements");
        long[] jArr = oooo0o0o.OooO00o;
        int i = oooo0o0o.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            ooOO(jArr[i2]);
        }
    }

    public final void OoooooO(long j) {
        OoooOOo(j);
    }

    public final void Ooooooo(@InterfaceC1993ka oOOO0O0O oooo0o0o) {
        C4897ooooo0.OooOOOo(oooo0o0o, "elements");
        OoooOo0(this.OooO0O0, oooo0o0o);
    }

    public final boolean o00O0O(@InterfaceC1993ka oOOO0O0O oooo0o0o) {
        C4897ooooo0.OooOOOo(oooo0o0o, "elements");
        int i = this.OooO0O0;
        int i2 = oooo0o0o.OooO0O0 - 1;
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                ooOO(oooo0o0o.OooOOoo(i3));
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        return i != this.OooO0O0;
    }

    public final boolean o00Oo0(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "elements");
        int i = this.OooO0O0;
        for (long j : jArr) {
            ooOO(j);
        }
        return i != this.OooO0O0;
    }

    public final long o00Ooo(@InterfaceC4663ooOoOooO(from = 0) int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.OooO0O0)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Index ");
            sb.append(i);
            sb.append(" must be in 0..");
            sb.append(this.OooO0O0 - 1);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        long[] jArr = this.OooO00o;
        long j = jArr[i];
        if (i != i2 - 1) {
            C2602o0O000o0.oo0o0Oo(jArr, jArr, i, i + 1, i2);
        }
        this.OooO0O0--;
        return j;
    }

    public final void o00o0O(@InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC4663ooOoOooO(from = 0) int i2) {
        int i3;
        if (i < 0 || i > (i3 = this.OooO0O0) || i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException("Start (" + i + ") and end (" + i2 + ") must be in 0.." + this.OooO0O0);
        }
        if (i2 >= i) {
            if (i2 != i) {
                if (i2 < i3) {
                    long[] jArr = this.OooO00o;
                    C2602o0O000o0.oo0o0Oo(jArr, jArr, i, i2, i3);
                }
                this.OooO0O0 -= i2 - i;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Start (" + i + ") is more than end (" + i2 + ')');
    }

    public final void o00oO0O() {
        C2602o0O000o0.o00Oo0O(this.OooO00o, 0, this.OooO0O0);
    }

    public final long o00oO0o(@InterfaceC4663ooOoOooO(from = 0) int i, long j) {
        if (i >= 0 && i < this.OooO0O0) {
            long[] jArr = this.OooO00o;
            long j2 = jArr[i];
            jArr[i] = j;
            return j2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("set index ");
        sb.append(i);
        sb.append(" must be between 0 .. ");
        sb.append(this.OooO0O0 - 1);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final boolean o00ooo(@InterfaceC1993ka oOOO0O0O oooo0o0o) {
        C4897ooooo0.OooOOOo(oooo0o0o, "elements");
        int i = this.OooO0O0;
        long[] jArr = this.OooO00o;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!oooo0o0o.OooO0OO(jArr[i2])) {
                o00Ooo(i2);
            }
        }
        return i != this.OooO0O0;
    }

    public final void o0OoOo0(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "elements");
        OoooOoO(this.OooO0O0, jArr);
    }

    public final void o0ooOO0() {
        C2585o0O000o.oo000O0(this.OooO00o, 0, this.OooO0O0);
    }

    public final void o0ooOOo(int i) {
        int iMax = Math.max(i, this.OooO0O0);
        long[] jArr = this.OooO00o;
        if (jArr.length > iMax) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            C4897ooooo0.OooOOOO(jArrCopyOf, "copyOf(this, newSize)");
            this.OooO00o = jArrCopyOf;
        }
    }

    public final boolean oo000o(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "elements");
        int i = this.OooO0O0;
        long[] jArr2 = this.OooO00o;
        int i2 = i - 1;
        while (true) {
            int i3 = -1;
            if (-1 >= i2) {
                break;
            }
            long j = jArr2[i2];
            int length = jArr.length;
            for (int i4 = 0; i4 < length; i4++) {
                if (jArr[i4] == j) {
                    i3 = i4;
                    break;
                }
            }
            if (i3 < 0) {
                o00Ooo(i2);
            }
            i2--;
        }
        return i != this.OooO0O0;
    }

    public final boolean ooOO(long j) {
        int iOooOoO0 = OooOoO0(j);
        if (iOooOoO0 < 0) {
            return false;
        }
        o00Ooo(iOooOoO0);
        return true;
    }

    public C1662g8(int i) {
        super(i, null);
    }

    public /* synthetic */ C1662g8(int i, int i2, C3469oOO000oo c3469oOO000oo) {
        this((i2 & 1) != 0 ? 16 : i);
    }
}
