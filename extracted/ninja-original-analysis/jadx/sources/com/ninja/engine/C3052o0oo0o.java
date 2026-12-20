package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0oo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nCircularArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CircularArray.kt\nandroidx/collection/CircularArray\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CollectionPlatformUtils.jvm.kt\nandroidx/collection/CollectionPlatformUtils\n*L\n1#1,270:1\n1#2:271\n26#3:272\n26#3:273\n26#3:274\n26#3:275\n26#3:276\n26#3:277\n26#3:278\n*S KotlinDebug\n*F\n+ 1 CircularArray.kt\nandroidx/collection/CircularArray\n*L\n104#1:272\n122#1:273\n152#1:274\n187#1:275\n221#1:276\n235#1:277\n249#1:278\n*E\n"})
public final class C3052o0oo0o<E> {

    @InterfaceC1993ka
    public E[] OooO00o;
    public int OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;

    @InterfaceC4823oooOooOo
    public C3052o0oo0o() {
        this(0, 1, null);
    }

    public final E OooO() {
        int i = this.OooO0O0;
        if (i == this.OooO0OO) {
            C3108o0oooO0o c3108o0oooO0o = C3108o0oooO0o.OooO00o;
            throw new ArrayIndexOutOfBoundsException();
        }
        E[] eArr = this.OooO00o;
        E e = eArr[i];
        eArr[i] = null;
        this.OooO0O0 = (i + 1) & this.OooO0Oo;
        return e;
    }

    public final void OooO00o(E e) {
        int i = (this.OooO0O0 - 1) & this.OooO0Oo;
        this.OooO0O0 = i;
        this.OooO00o[i] = e;
        if (i == this.OooO0OO) {
            OooO0Oo();
        }
    }

    public final void OooO0O0(E e) {
        E[] eArr = this.OooO00o;
        int i = this.OooO0OO;
        eArr[i] = e;
        int i2 = this.OooO0Oo & (i + 1);
        this.OooO0OO = i2;
        if (i2 == this.OooO0O0) {
            OooO0Oo();
        }
    }

    public final void OooO0OO() {
        OooOO0o(OooOOO0());
    }

    public final void OooO0Oo() {
        E[] eArr = this.OooO00o;
        int length = eArr.length;
        int i = this.OooO0O0;
        int i2 = length - i;
        int i3 = length << 1;
        if (i3 < 0) {
            throw new RuntimeException("Max array capacity exceeded");
        }
        E[] eArr2 = (E[]) new Object[i3];
        C2602o0O000o0.o0O0O00(eArr, eArr2, 0, i, length);
        C2602o0O000o0.o0O0O00(this.OooO00o, eArr2, i2, 0, this.OooO0O0);
        this.OooO00o = eArr2;
        this.OooO0O0 = 0;
        this.OooO0OO = length;
        this.OooO0Oo = i3 - 1;
    }

    public final E OooO0o() {
        int i = this.OooO0O0;
        if (i == this.OooO0OO) {
            C3108o0oooO0o c3108o0oooO0o = C3108o0oooO0o.OooO00o;
            throw new ArrayIndexOutOfBoundsException();
        }
        E e = this.OooO00o[i];
        C4897ooooo0.OooOOO0(e);
        return e;
    }

    public final E OooO0o0(int i) {
        if (i < 0 || i >= OooOOO0()) {
            C3108o0oooO0o c3108o0oooO0o = C3108o0oooO0o.OooO00o;
            throw new ArrayIndexOutOfBoundsException();
        }
        E e = this.OooO00o[this.OooO0Oo & (this.OooO0O0 + i)];
        C4897ooooo0.OooOOO0(e);
        return e;
    }

    public final E OooO0oO() {
        int i = this.OooO0O0;
        int i2 = this.OooO0OO;
        if (i == i2) {
            C3108o0oooO0o c3108o0oooO0o = C3108o0oooO0o.OooO00o;
            throw new ArrayIndexOutOfBoundsException();
        }
        E e = this.OooO00o[(i2 - 1) & this.OooO0Oo];
        C4897ooooo0.OooOOO0(e);
        return e;
    }

    public final boolean OooO0oo() {
        return this.OooO0O0 == this.OooO0OO;
    }

    public final E OooOO0() {
        int i = this.OooO0O0;
        int i2 = this.OooO0OO;
        if (i == i2) {
            C3108o0oooO0o c3108o0oooO0o = C3108o0oooO0o.OooO00o;
            throw new ArrayIndexOutOfBoundsException();
        }
        int i3 = this.OooO0Oo & (i2 - 1);
        E[] eArr = this.OooO00o;
        E e = eArr[i3];
        eArr[i3] = null;
        this.OooO0OO = i3;
        return e;
    }

    public final void OooOO0O(int i) {
        if (i <= 0) {
            return;
        }
        if (i > OooOOO0()) {
            C3108o0oooO0o c3108o0oooO0o = C3108o0oooO0o.OooO00o;
            throw new ArrayIndexOutOfBoundsException();
        }
        int i2 = this.OooO0OO;
        int i3 = i < i2 ? i2 - i : 0;
        for (int i4 = i3; i4 < i2; i4++) {
            this.OooO00o[i4] = null;
        }
        int i5 = this.OooO0OO;
        int i6 = i5 - i3;
        int i7 = i - i6;
        this.OooO0OO = i5 - i6;
        if (i7 > 0) {
            int length = this.OooO00o.length;
            this.OooO0OO = length;
            int i8 = length - i7;
            for (int i9 = i8; i9 < length; i9++) {
                this.OooO00o[i9] = null;
            }
            this.OooO0OO = i8;
        }
    }

    public final void OooOO0o(int i) {
        if (i <= 0) {
            return;
        }
        if (i > OooOOO0()) {
            C3108o0oooO0o c3108o0oooO0o = C3108o0oooO0o.OooO00o;
            throw new ArrayIndexOutOfBoundsException();
        }
        int length = this.OooO00o.length;
        int i2 = this.OooO0O0;
        if (i < length - i2) {
            length = i2 + i;
        }
        while (i2 < length) {
            this.OooO00o[i2] = null;
            i2++;
        }
        int i3 = this.OooO0O0;
        int i4 = length - i3;
        int i5 = i - i4;
        this.OooO0O0 = this.OooO0Oo & (i3 + i4);
        if (i5 > 0) {
            for (int i6 = 0; i6 < i5; i6++) {
                this.OooO00o[i6] = null;
            }
            this.OooO0O0 = i5;
        }
    }

    public final int OooOOO0() {
        return (this.OooO0OO - this.OooO0O0) & this.OooO0Oo;
    }

    @InterfaceC4823oooOooOo
    public C3052o0oo0o(int i) {
        if (i < 1) {
            throw new IllegalArgumentException("capacity must be >= 1".toString());
        }
        if (i > 1073741824) {
            throw new IllegalArgumentException("capacity must be <= 2^30".toString());
        }
        i = Integer.bitCount(i) != 1 ? Integer.highestOneBit(i - 1) << 1 : i;
        this.OooO0Oo = i - 1;
        this.OooO00o = (E[]) new Object[i];
    }

    public /* synthetic */ C3052o0oo0o(int i, int i2, C3469oOO000oo c3469oOO000oo) {
        this((i2 & 1) != 0 ? 8 : i);
    }
}
