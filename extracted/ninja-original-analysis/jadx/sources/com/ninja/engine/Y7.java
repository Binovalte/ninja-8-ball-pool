package com.ninja.engine;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nIntList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntList.kt\nandroidx/collection/MutableIntList\n+ 2 IntList.kt\nandroidx/collection/IntList\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,969:1\n549#1:970\n70#2:971\n253#2,6:974\n70#2:980\n70#2:981\n70#2:982\n70#2:989\n70#2:990\n13600#3,2:972\n1663#3,6:983\n*S KotlinDebug\n*F\n+ 1 IntList.kt\nandroidx/collection/MutableIntList\n*L\n692#1:970\n753#1:971\n772#1:974,6\n783#1:980\n787#1:981\n834#1:982\n850#1:989\n869#1:990\n763#1:972,2\n836#1:983,6\n*E\n"})
public final class Y7 extends AbstractC4653ooOoOOoo {
    public Y7() {
        this(0, 1, null);
    }

    public static /* synthetic */ void o0ooOoO(Y7 y7, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = y7.OooO0O0;
        }
        y7.o0ooOOo(i);
    }

    public final void OoooOOO(@InterfaceC4663ooOoOooO(from = 0) int i, int i2) {
        int i3;
        if (i < 0 || i > (i3 = this.OooO0O0)) {
            throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.OooO0O0);
        }
        OooooO0(i3 + 1);
        int[] iArr = this.OooO00o;
        int i4 = this.OooO0O0;
        if (i != i4) {
            C2602o0O000o0.o0OO00O(iArr, iArr, i + 1, i, i4);
        }
        iArr[i] = i2;
        this.OooO0O0++;
    }

    public final boolean OoooOOo(int i) {
        OooooO0(this.OooO0O0 + 1);
        int[] iArr = this.OooO00o;
        int i2 = this.OooO0O0;
        iArr[i2] = i;
        this.OooO0O0 = i2 + 1;
        return true;
    }

    public final boolean OoooOo0(@InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC1993ka AbstractC4653ooOoOOoo abstractC4653ooOoOOoo) {
        C4897ooooo0.OooOOOo(abstractC4653ooOoOOoo, "elements");
        if (i < 0 || i > this.OooO0O0) {
            throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.OooO0O0);
        }
        if (abstractC4653ooOoOOoo.OooOoo0()) {
            return false;
        }
        OooooO0(this.OooO0O0 + abstractC4653ooOoOOoo.OooO0O0);
        int[] iArr = this.OooO00o;
        int i2 = this.OooO0O0;
        if (i != i2) {
            C2602o0O000o0.o0OO00O(iArr, iArr, abstractC4653ooOoOOoo.OooO0O0 + i, i, i2);
        }
        C2602o0O000o0.o0OO00O(abstractC4653ooOoOOoo.OooO00o, iArr, i, 0, abstractC4653ooOoOOoo.OooO0O0);
        this.OooO0O0 += abstractC4653ooOoOOoo.OooO0O0;
        return true;
    }

    public final boolean OoooOoO(@InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC1993ka int[] iArr) {
        int i2;
        C4897ooooo0.OooOOOo(iArr, "elements");
        if (i < 0 || i > (i2 = this.OooO0O0)) {
            throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.OooO0O0);
        }
        if (iArr.length == 0) {
            return false;
        }
        OooooO0(i2 + iArr.length);
        int[] iArr2 = this.OooO00o;
        int i3 = this.OooO0O0;
        if (i != i3) {
            C2602o0O000o0.o0OO00O(iArr2, iArr2, iArr.length + i, i, i3);
        }
        C2602o0O000o0.o00000O(iArr, iArr2, i, 0, 0, 12, null);
        this.OooO0O0 += iArr.length;
        return true;
    }

    public final boolean OoooOoo(@InterfaceC1993ka AbstractC4653ooOoOOoo abstractC4653ooOoOOoo) {
        C4897ooooo0.OooOOOo(abstractC4653ooOoOOoo, "elements");
        return OoooOo0(this.OooO0O0, abstractC4653ooOoOOoo);
    }

    public final boolean Ooooo00(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "elements");
        return OoooOoO(this.OooO0O0, iArr);
    }

    public final void Ooooo0o() {
        this.OooO0O0 = 0;
    }

    public final void OooooO0(int i) {
        int[] iArr = this.OooO00o;
        if (iArr.length < i) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(i, (iArr.length * 3) / 2));
            C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(this, newSize)");
            this.OooO00o = iArrCopyOf;
        }
    }

    public final int OooooOO() {
        return this.OooO00o.length;
    }

    public final void OooooOo(int i) {
        ooOO(i);
    }

    public final void Oooooo(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "elements");
        for (int i : iArr) {
            ooOO(i);
        }
    }

    public final void Oooooo0(@InterfaceC1993ka AbstractC4653ooOoOOoo abstractC4653ooOoOOoo) {
        C4897ooooo0.OooOOOo(abstractC4653ooOoOOoo, "elements");
        int[] iArr = abstractC4653ooOoOOoo.OooO00o;
        int i = abstractC4653ooOoOOoo.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            ooOO(iArr[i2]);
        }
    }

    public final void OoooooO(int i) {
        OoooOOo(i);
    }

    public final void Ooooooo(@InterfaceC1993ka AbstractC4653ooOoOOoo abstractC4653ooOoOOoo) {
        C4897ooooo0.OooOOOo(abstractC4653ooOoOOoo, "elements");
        OoooOo0(this.OooO0O0, abstractC4653ooOoOOoo);
    }

    public final boolean o00O0O(@InterfaceC1993ka AbstractC4653ooOoOOoo abstractC4653ooOoOOoo) {
        C4897ooooo0.OooOOOo(abstractC4653ooOoOOoo, "elements");
        int i = this.OooO0O0;
        int i2 = abstractC4653ooOoOOoo.OooO0O0 - 1;
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                ooOO(abstractC4653ooOoOOoo.OooOOoo(i3));
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        return i != this.OooO0O0;
    }

    public final boolean o00Oo0(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "elements");
        int i = this.OooO0O0;
        for (int i2 : iArr) {
            ooOO(i2);
        }
        return i != this.OooO0O0;
    }

    public final int o00Ooo(@InterfaceC4663ooOoOooO(from = 0) int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.OooO0O0)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Index ");
            sb.append(i);
            sb.append(" must be in 0..");
            sb.append(this.OooO0O0 - 1);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        int[] iArr = this.OooO00o;
        int i3 = iArr[i];
        if (i != i2 - 1) {
            C2602o0O000o0.o0OO00O(iArr, iArr, i, i + 1, i2);
        }
        this.OooO0O0--;
        return i3;
    }

    public final void o00o0O(@InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC4663ooOoOooO(from = 0) int i2) {
        int i3;
        if (i < 0 || i > (i3 = this.OooO0O0) || i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException("Start (" + i + ") and end (" + i2 + ") must be in 0.." + this.OooO0O0);
        }
        if (i2 >= i) {
            if (i2 != i) {
                if (i2 < i3) {
                    int[] iArr = this.OooO00o;
                    C2602o0O000o0.o0OO00O(iArr, iArr, i, i2, i3);
                }
                this.OooO0O0 -= i2 - i;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Start (" + i + ") is more than end (" + i2 + ')');
    }

    public final void o00oO0O() {
        C2602o0O000o0.o00Oo00o(this.OooO00o, 0, this.OooO0O0);
    }

    public final int o00oO0o(@InterfaceC4663ooOoOooO(from = 0) int i, int i2) {
        if (i >= 0 && i < this.OooO0O0) {
            int[] iArr = this.OooO00o;
            int i3 = iArr[i];
            iArr[i] = i2;
            return i3;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("set index ");
        sb.append(i);
        sb.append(" must be between 0 .. ");
        sb.append(this.OooO0O0 - 1);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final boolean o00ooo(@InterfaceC1993ka AbstractC4653ooOoOOoo abstractC4653ooOoOOoo) {
        C4897ooooo0.OooOOOo(abstractC4653ooOoOOoo, "elements");
        int i = this.OooO0O0;
        int[] iArr = this.OooO00o;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!abstractC4653ooOoOOoo.OooO0OO(iArr[i2])) {
                o00Ooo(i2);
            }
        }
        return i != this.OooO0O0;
    }

    public final void o0OoOo0(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "elements");
        OoooOoO(this.OooO0O0, iArr);
    }

    public final void o0ooOO0() {
        C2585o0O000o.oo0000oo(this.OooO00o, 0, this.OooO0O0);
    }

    public final void o0ooOOo(int i) {
        int iMax = Math.max(i, this.OooO0O0);
        int[] iArr = this.OooO00o;
        if (iArr.length > iMax) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(this, newSize)");
            this.OooO00o = iArrCopyOf;
        }
    }

    public final boolean oo000o(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "elements");
        int i = this.OooO0O0;
        int[] iArr2 = this.OooO00o;
        int i2 = i - 1;
        while (true) {
            int i3 = -1;
            if (-1 >= i2) {
                break;
            }
            int i4 = iArr2[i2];
            int length = iArr.length;
            for (int i5 = 0; i5 < length; i5++) {
                if (iArr[i5] == i4) {
                    i3 = i5;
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

    public final boolean ooOO(int i) {
        int iOooOoO0 = OooOoO0(i);
        if (iOooOoO0 < 0) {
            return false;
        }
        o00Ooo(iOooOoO0);
        return true;
    }

    public Y7(int i) {
        super(i, null);
    }

    public /* synthetic */ Y7(int i, int i2, C3469oOO000oo c3469oOO000oo) {
        this((i2 & 1) != 0 ? 16 : i);
    }
}
