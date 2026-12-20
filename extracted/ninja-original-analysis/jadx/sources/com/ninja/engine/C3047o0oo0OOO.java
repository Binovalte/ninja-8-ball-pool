package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0oo0OOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nCircularIntArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CircularIntArray.kt\nandroidx/collection/CircularIntArray\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CollectionPlatformUtils.jvm.kt\nandroidx/collection/CollectionPlatformUtils\n*L\n1#1,213:1\n1#2:214\n26#3:215\n26#3:216\n26#3:217\n26#3:218\n26#3:219\n26#3:220\n26#3:221\n*S KotlinDebug\n*F\n+ 1 CircularIntArray.kt\nandroidx/collection/CircularIntArray\n*L\n100#1:215\n113#1:216\n139#1:217\n156#1:218\n169#1:219\n181#1:220\n193#1:221\n*E\n"})
public final class C3047o0oo0OOO {

    @InterfaceC1993ka
    public int[] OooO00o;
    public int OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;

    @InterfaceC4823oooOooOo
    public C3047o0oo0OOO() {
        this(0, 1, null);
    }

    public final int OooO() {
        int i = this.OooO0O0;
        if (i == this.OooO0OO) {
            C3108o0oooO0o c3108o0oooO0o = C3108o0oooO0o.OooO00o;
            throw new ArrayIndexOutOfBoundsException();
        }
        int i2 = this.OooO00o[i];
        this.OooO0O0 = (i + 1) & this.OooO0Oo;
        return i2;
    }

    public final void OooO00o(int i) {
        int i2 = (this.OooO0O0 - 1) & this.OooO0Oo;
        this.OooO0O0 = i2;
        this.OooO00o[i2] = i;
        if (i2 == this.OooO0OO) {
            OooO0Oo();
        }
    }

    public final void OooO0O0(int i) {
        int[] iArr = this.OooO00o;
        int i2 = this.OooO0OO;
        iArr[i2] = i;
        int i3 = this.OooO0Oo & (i2 + 1);
        this.OooO0OO = i3;
        if (i3 == this.OooO0O0) {
            OooO0Oo();
        }
    }

    public final void OooO0OO() {
        this.OooO0OO = this.OooO0O0;
    }

    public final void OooO0Oo() {
        int[] iArr = this.OooO00o;
        int length = iArr.length;
        int i = this.OooO0O0;
        int i2 = length - i;
        int i3 = length << 1;
        if (i3 < 0) {
            throw new RuntimeException("Max array capacity exceeded");
        }
        int[] iArr2 = new int[i3];
        C2602o0O000o0.o0OO00O(iArr, iArr2, 0, i, length);
        C2602o0O000o0.o0OO00O(this.OooO00o, iArr2, i2, 0, this.OooO0O0);
        this.OooO00o = iArr2;
        this.OooO0O0 = 0;
        this.OooO0OO = length;
        this.OooO0Oo = i3 - 1;
    }

    public final int OooO0o() {
        int i = this.OooO0O0;
        if (i != this.OooO0OO) {
            return this.OooO00o[i];
        }
        C3108o0oooO0o c3108o0oooO0o = C3108o0oooO0o.OooO00o;
        throw new ArrayIndexOutOfBoundsException();
    }

    public final int OooO0o0(int i) {
        if (i < 0 || i >= OooOOO0()) {
            C3108o0oooO0o c3108o0oooO0o = C3108o0oooO0o.OooO00o;
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.OooO00o[this.OooO0Oo & (this.OooO0O0 + i)];
    }

    public final int OooO0oO() {
        int i = this.OooO0O0;
        int i2 = this.OooO0OO;
        if (i != i2) {
            return this.OooO00o[(i2 - 1) & this.OooO0Oo];
        }
        C3108o0oooO0o c3108o0oooO0o = C3108o0oooO0o.OooO00o;
        throw new ArrayIndexOutOfBoundsException();
    }

    public final boolean OooO0oo() {
        return this.OooO0O0 == this.OooO0OO;
    }

    public final int OooOO0() {
        int i = this.OooO0O0;
        int i2 = this.OooO0OO;
        if (i == i2) {
            C3108o0oooO0o c3108o0oooO0o = C3108o0oooO0o.OooO00o;
            throw new ArrayIndexOutOfBoundsException();
        }
        int i3 = this.OooO0Oo & (i2 - 1);
        int i4 = this.OooO00o[i3];
        this.OooO0OO = i3;
        return i4;
    }

    public final void OooOO0O(int i) {
        if (i <= 0) {
            return;
        }
        if (i > OooOOO0()) {
            C3108o0oooO0o c3108o0oooO0o = C3108o0oooO0o.OooO00o;
            throw new ArrayIndexOutOfBoundsException();
        }
        this.OooO0OO = this.OooO0Oo & (this.OooO0OO - i);
    }

    public final void OooOO0o(int i) {
        if (i <= 0) {
            return;
        }
        if (i > OooOOO0()) {
            C3108o0oooO0o c3108o0oooO0o = C3108o0oooO0o.OooO00o;
            throw new ArrayIndexOutOfBoundsException();
        }
        this.OooO0O0 = this.OooO0Oo & (this.OooO0O0 + i);
    }

    public final int OooOOO0() {
        return (this.OooO0OO - this.OooO0O0) & this.OooO0Oo;
    }

    @InterfaceC4823oooOooOo
    public C3047o0oo0OOO(int i) {
        if (i < 1) {
            throw new IllegalArgumentException("capacity must be >= 1".toString());
        }
        if (i > 1073741824) {
            throw new IllegalArgumentException("capacity must be <= 2^30".toString());
        }
        i = Integer.bitCount(i) != 1 ? Integer.highestOneBit(i - 1) << 1 : i;
        this.OooO0Oo = i - 1;
        this.OooO00o = new int[i];
    }

    public /* synthetic */ C3047o0oo0OOO(int i, int i2, C3469oOO000oo c3469oOO000oo) {
        this((i2 & 1) != 0 ? 8 : i);
    }
}
