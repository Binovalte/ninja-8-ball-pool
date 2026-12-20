package com.ninja.engine;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nFloatList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatList.kt\nandroidx/collection/MutableFloatList\n+ 2 FloatList.kt\nandroidx/collection/FloatList\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,969:1\n549#1:970\n70#2:971\n253#2,6:974\n70#2:980\n70#2:981\n70#2:982\n70#2:989\n70#2:990\n13614#3,2:972\n1687#3,6:983\n*S KotlinDebug\n*F\n+ 1 FloatList.kt\nandroidx/collection/MutableFloatList\n*L\n692#1:970\n753#1:971\n772#1:974,6\n783#1:980\n787#1:981\n834#1:982\n850#1:989\n869#1:990\n763#1:972,2\n836#1:983,6\n*E\n"})
public final class S7 extends AbstractC4047oo0000o0 {
    public S7() {
        this(0, 1, null);
    }

    public static /* synthetic */ void o0ooOoO(S7 s7, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = s7.OooO0O0;
        }
        s7.o0ooOOo(i);
    }

    public final void OoooOOO(@InterfaceC4663ooOoOooO(from = 0) int i, float f) {
        int i2;
        if (i < 0 || i > (i2 = this.OooO0O0)) {
            throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.OooO0O0);
        }
        OooooO0(i2 + 1);
        float[] fArr = this.OooO00o;
        int i3 = this.OooO0O0;
        if (i != i3) {
            C2602o0O000o0.o0Oo0oo(fArr, fArr, i + 1, i, i3);
        }
        fArr[i] = f;
        this.OooO0O0++;
    }

    public final boolean OoooOOo(float f) {
        OooooO0(this.OooO0O0 + 1);
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        fArr[i] = f;
        this.OooO0O0 = i + 1;
        return true;
    }

    public final boolean OoooOo0(@InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC1993ka AbstractC4047oo0000o0 abstractC4047oo0000o0) {
        C4897ooooo0.OooOOOo(abstractC4047oo0000o0, "elements");
        if (i < 0 || i > this.OooO0O0) {
            throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.OooO0O0);
        }
        if (abstractC4047oo0000o0.OooOoo0()) {
            return false;
        }
        OooooO0(this.OooO0O0 + abstractC4047oo0000o0.OooO0O0);
        float[] fArr = this.OooO00o;
        int i2 = this.OooO0O0;
        if (i != i2) {
            C2602o0O000o0.o0Oo0oo(fArr, fArr, abstractC4047oo0000o0.OooO0O0 + i, i, i2);
        }
        C2602o0O000o0.o0Oo0oo(abstractC4047oo0000o0.OooO00o, fArr, i, 0, abstractC4047oo0000o0.OooO0O0);
        this.OooO0O0 += abstractC4047oo0000o0.OooO0O0;
        return true;
    }

    public final boolean OoooOoO(@InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC1993ka float[] fArr) {
        int i2;
        C4897ooooo0.OooOOOo(fArr, "elements");
        if (i < 0 || i > (i2 = this.OooO0O0)) {
            throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.OooO0O0);
        }
        if (fArr.length == 0) {
            return false;
        }
        OooooO0(i2 + fArr.length);
        float[] fArr2 = this.OooO00o;
        int i3 = this.OooO0O0;
        if (i != i3) {
            C2602o0O000o0.o0Oo0oo(fArr2, fArr2, fArr.length + i, i, i3);
        }
        C2602o0O000o0.o00000O0(fArr, fArr2, i, 0, 0, 12, null);
        this.OooO0O0 += fArr.length;
        return true;
    }

    public final boolean OoooOoo(@InterfaceC1993ka AbstractC4047oo0000o0 abstractC4047oo0000o0) {
        C4897ooooo0.OooOOOo(abstractC4047oo0000o0, "elements");
        return OoooOo0(this.OooO0O0, abstractC4047oo0000o0);
    }

    public final boolean Ooooo00(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "elements");
        return OoooOoO(this.OooO0O0, fArr);
    }

    public final void Ooooo0o() {
        this.OooO0O0 = 0;
    }

    public final void OooooO0(int i) {
        float[] fArr = this.OooO00o;
        if (fArr.length < i) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, Math.max(i, (fArr.length * 3) / 2));
            C4897ooooo0.OooOOOO(fArrCopyOf, "copyOf(this, newSize)");
            this.OooO00o = fArrCopyOf;
        }
    }

    public final int OooooOO() {
        return this.OooO00o.length;
    }

    public final void OooooOo(float f) {
        ooOO(f);
    }

    public final void Oooooo(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "elements");
        for (float f : fArr) {
            ooOO(f);
        }
    }

    public final void Oooooo0(@InterfaceC1993ka AbstractC4047oo0000o0 abstractC4047oo0000o0) {
        C4897ooooo0.OooOOOo(abstractC4047oo0000o0, "elements");
        float[] fArr = abstractC4047oo0000o0.OooO00o;
        int i = abstractC4047oo0000o0.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            ooOO(fArr[i2]);
        }
    }

    public final void OoooooO(float f) {
        OoooOOo(f);
    }

    public final void Ooooooo(@InterfaceC1993ka AbstractC4047oo0000o0 abstractC4047oo0000o0) {
        C4897ooooo0.OooOOOo(abstractC4047oo0000o0, "elements");
        OoooOo0(this.OooO0O0, abstractC4047oo0000o0);
    }

    public final boolean o00O0O(@InterfaceC1993ka AbstractC4047oo0000o0 abstractC4047oo0000o0) {
        C4897ooooo0.OooOOOo(abstractC4047oo0000o0, "elements");
        int i = this.OooO0O0;
        int i2 = abstractC4047oo0000o0.OooO0O0 - 1;
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                ooOO(abstractC4047oo0000o0.OooOOoo(i3));
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        return i != this.OooO0O0;
    }

    public final boolean o00Oo0(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "elements");
        int i = this.OooO0O0;
        for (float f : fArr) {
            ooOO(f);
        }
        return i != this.OooO0O0;
    }

    public final float o00Ooo(@InterfaceC4663ooOoOooO(from = 0) int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.OooO0O0)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Index ");
            sb.append(i);
            sb.append(" must be in 0..");
            sb.append(this.OooO0O0 - 1);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        float[] fArr = this.OooO00o;
        float f = fArr[i];
        if (i != i2 - 1) {
            C2602o0O000o0.o0Oo0oo(fArr, fArr, i, i + 1, i2);
        }
        this.OooO0O0--;
        return f;
    }

    public final void o00o0O(@InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC4663ooOoOooO(from = 0) int i2) {
        int i3;
        if (i < 0 || i > (i3 = this.OooO0O0) || i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException("Start (" + i + ") and end (" + i2 + ") must be in 0.." + this.OooO0O0);
        }
        if (i2 >= i) {
            if (i2 != i) {
                if (i2 < i3) {
                    float[] fArr = this.OooO00o;
                    C2602o0O000o0.o0Oo0oo(fArr, fArr, i, i2, i3);
                }
                this.OooO0O0 -= i2 - i;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Start (" + i + ") is more than end (" + i2 + ')');
    }

    public final void o00oO0O() {
        C2602o0O000o0.o00Oo000(this.OooO00o, 0, this.OooO0O0);
    }

    public final float o00oO0o(@InterfaceC4663ooOoOooO(from = 0) int i, float f) {
        if (i >= 0 && i < this.OooO0O0) {
            float[] fArr = this.OooO00o;
            float f2 = fArr[i];
            fArr[i] = f;
            return f2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("set index ");
        sb.append(i);
        sb.append(" must be between 0 .. ");
        sb.append(this.OooO0O0 - 1);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final boolean o00ooo(@InterfaceC1993ka AbstractC4047oo0000o0 abstractC4047oo0000o0) {
        C4897ooooo0.OooOOOo(abstractC4047oo0000o0, "elements");
        int i = this.OooO0O0;
        float[] fArr = this.OooO00o;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!abstractC4047oo0000o0.OooO0OO(fArr[i2])) {
                o00Ooo(i2);
            }
        }
        return i != this.OooO0O0;
    }

    public final void o0OoOo0(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "elements");
        OoooOoO(this.OooO0O0, fArr);
    }

    public final void o0ooOO0() {
        C2585o0O000o.oo0000o(this.OooO00o, 0, this.OooO0O0);
    }

    public final void o0ooOOo(int i) {
        int iMax = Math.max(i, this.OooO0O0);
        float[] fArr = this.OooO00o;
        if (fArr.length > iMax) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, iMax);
            C4897ooooo0.OooOOOO(fArrCopyOf, "copyOf(this, newSize)");
            this.OooO00o = fArrCopyOf;
        }
    }

    public final boolean oo000o(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "elements");
        int i = this.OooO0O0;
        float[] fArr2 = this.OooO00o;
        int i2 = i - 1;
        while (true) {
            int i3 = -1;
            if (-1 >= i2) {
                break;
            }
            float f = fArr2[i2];
            int length = fArr.length;
            for (int i4 = 0; i4 < length; i4++) {
                if (fArr[i4] == f) {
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

    public final boolean ooOO(float f) {
        int iOooOoO0 = OooOoO0(f);
        if (iOooOoO0 < 0) {
            return false;
        }
        o00Ooo(iOooOoO0);
        return true;
    }

    public S7(int i) {
        super(i, null);
    }

    public /* synthetic */ S7(int i, int i2, C3469oOO000oo c3469oOO000oo) {
        this((i2 & 1) != 0 ? 16 : i);
    }
}
