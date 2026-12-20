package com.ninja.engine;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.ninja.engine.qn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,206:1\n204#1:208\n204#1:209\n204#1:210\n1#2:207\n*S KotlinDebug\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer\n*L\n106#1:208\n175#1:209\n188#1:210\n*E\n"})
public final class C5042qn<T> extends AbstractC0888OooOoo<T> implements RandomAccess {
    public int OooOo;

    @InterfaceC1993ka
    public final Object[] OooOo0;
    public final int OooOo0O;
    public int OooOo0o;

    /* JADX INFO: renamed from: com.ninja.engine.qn$OooO00o */
    @InterfaceC1585eu({"SMAP\nSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer$iterator$1\n+ 2 SlidingWindow.kt\nkotlin/collections/RingBuffer\n*L\n1#1,206:1\n204#2:207\n*S KotlinDebug\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer$iterator$1\n*L\n121#1:207\n*E\n"})
    public static final class OooO00o extends AbstractC0890OooOoo0<T> {
        public int OooOo0;
        public int OooOo0O;
        public final /* synthetic */ C5042qn<T> OooOo0o;

        public OooO00o(C5042qn<T> c5042qn) {
            this.OooOo0o = c5042qn;
            this.OooOo0 = c5042qn.size();
            this.OooOo0O = c5042qn.OooOo0o;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.AbstractC0890OooOoo0
        public void OooO00o() {
            if (this.OooOo0 == 0) {
                OooO0O0();
                return;
            }
            OooO0OO(this.OooOo0o.OooOo0[this.OooOo0O]);
            this.OooOo0O = (this.OooOo0O + 1) % this.OooOo0o.OooOo0O;
            this.OooOo0--;
        }
    }

    public C5042qn(int i) {
        this(new Object[i], 0);
    }

    public final int OooO(int i, int i2) {
        return (i + i2) % this.OooOo0O;
    }

    @Override // com.ninja.engine.AbstractC0888OooOoo, com.ninja.engine.AbstractC0883OooOo0O
    public int OooO00o() {
        return this.OooOo;
    }

    public final void OooO0oO(T t) {
        if (OooOO0()) {
            throw new IllegalStateException("ring buffer is full");
        }
        this.OooOo0[(this.OooOo0o + size()) % this.OooOo0O] = t;
        this.OooOo = size() + 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public final C5042qn<T> OooO0oo(int i) {
        Object[] array;
        int i2 = this.OooOo0O;
        int iOooOoo0 = C0555Ek.OooOoo0(i2 + (i2 >> 1) + 1, i);
        if (this.OooOo0o == 0) {
            array = Arrays.copyOf(this.OooOo0, iOooOoo0);
            C4897ooooo0.OooOOOO(array, "copyOf(...)");
        } else {
            array = toArray(new Object[iOooOoo0]);
        }
        return new C5042qn<>(array, size());
    }

    public final boolean OooOO0() {
        return size() == this.OooOo0O;
    }

    public final void OooOO0O(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(("n shouldn't be negative but it is " + i).toString());
        }
        if (i > size()) {
            throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = " + i + ", size = " + size()).toString());
        }
        if (i > 0) {
            int i2 = this.OooOo0o;
            int i3 = (i2 + i) % this.OooOo0O;
            Object[] objArr = this.OooOo0;
            if (i2 > i3) {
                C2602o0O000o0.o000Oo0o(objArr, null, i2, this.OooOo0O);
                C2602o0O000o0.o000Oo0o(this.OooOo0, null, 0, i3);
            } else {
                C2602o0O000o0.o000Oo0o(objArr, null, i2, i3);
            }
            this.OooOo0o = i3;
            this.OooOo = size() - i;
        }
    }

    @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
    public T get(int i) {
        AbstractC0888OooOoo.OooOOoo.OooO0O0(i, size());
        return (T) this.OooOo0[(this.OooOo0o + i) % this.OooOo0O];
    }

    @Override // com.ninja.engine.AbstractC0888OooOoo, com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection, java.lang.Iterable
    @InterfaceC1993ka
    public Iterator<T> iterator() {
        return new OooO00o(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
    @InterfaceC1993ka
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }

    public C5042qn(@InterfaceC1993ka Object[] objArr, int i) {
        C4897ooooo0.OooOOOo(objArr, "buffer");
        this.OooOo0 = objArr;
        if (i < 0) {
            throw new IllegalArgumentException(("ring buffer filled size should not be negative but it is " + i).toString());
        }
        if (i <= objArr.length) {
            this.OooOo0O = objArr.length;
            this.OooOo = i;
            return;
        }
        throw new IllegalArgumentException(("ring buffer filled size: " + i + " cannot be larger than the buffer size: " + objArr.length).toString());
    }

    @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
    @InterfaceC1993ka
    public <T> T[] toArray(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "array");
        int length = tArr.length;
        Object[] objArr = tArr;
        if (length < size()) {
            Object[] objArr2 = (T[]) Arrays.copyOf(tArr, size());
            C4897ooooo0.OooOOOO(objArr2, "copyOf(...)");
            objArr = objArr2;
        }
        int size = size();
        int i = 0;
        int i2 = 0;
        for (int i3 = this.OooOo0o; i2 < size && i3 < this.OooOo0O; i3++) {
            objArr[i2] = this.OooOo0[i3];
            i2++;
        }
        while (i2 < size) {
            objArr[i2] = this.OooOo0[i];
            i2++;
            i++;
        }
        return (T[]) C3112o0oooOo.OooOOO(size, objArr);
    }
}
