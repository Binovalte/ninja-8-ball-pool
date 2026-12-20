package com.ninja.engine;

import android.util.LongSparseArray;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.ooooOO0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nLongSparseArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongSparseArray.kt\nandroidx/core/util/LongSparseArrayKt\n*L\n1#1,101:1\n77#1,4:102\n*S KotlinDebug\n*F\n+ 1 LongSparseArray.kt\nandroidx/core/util/LongSparseArrayKt\n*L\n73#1:102,4\n*E\n"})
public final class C4877ooooOO0O {

    /* JADX INFO: renamed from: com.ninja.engine.ooooOO0O$OooO00o */
    public static final class OooO00o extends oOOO0O00 {
        public int OooOOoo;
        public final /* synthetic */ LongSparseArray<T> OooOo00;

        public OooO00o(LongSparseArray<T> longSparseArray) {
            this.OooOo00 = longSparseArray;
        }

        @Override // com.ninja.engine.oOOO0O00
        public long OooO0O0() {
            LongSparseArray<T> longSparseArray = this.OooOo00;
            int i = this.OooOOoo;
            this.OooOOoo = i + 1;
            return longSparseArray.keyAt(i);
        }

        public final int OooO0OO() {
            return this.OooOOoo;
        }

        public final void OooO0o0(int i) {
            this.OooOOoo = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOOoo < this.OooOo00.size();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.ooooOO0O$OooO0O0 */
    public static final class OooO0O0<T> implements Iterator<T>, InterfaceC4855oooo0o0o {
        public int OooOOoo;
        public final /* synthetic */ LongSparseArray<T> OooOo00;

        public OooO0O0(LongSparseArray<T> longSparseArray) {
            this.OooOo00 = longSparseArray;
        }

        public final int OooO00o() {
            return this.OooOOoo;
        }

        public final void OooO0O0(int i) {
            this.OooOOoo = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOOoo < this.OooOo00.size();
        }

        @Override // java.util.Iterator
        public T next() {
            LongSparseArray<T> longSparseArray = this.OooOo00;
            int i = this.OooOOoo;
            this.OooOOoo = i + 1;
            return longSparseArray.valueAt(i);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public static final <T> boolean OooO(@InterfaceC1993ka LongSparseArray<T> longSparseArray) {
        return longSparseArray.size() != 0;
    }

    public static final <T> boolean OooO00o(@InterfaceC1993ka LongSparseArray<T> longSparseArray, long j) {
        return longSparseArray.indexOfKey(j) >= 0;
    }

    public static final <T> boolean OooO0O0(@InterfaceC1993ka LongSparseArray<T> longSparseArray, long j) {
        return longSparseArray.indexOfKey(j) >= 0;
    }

    public static final <T> boolean OooO0OO(@InterfaceC1993ka LongSparseArray<T> longSparseArray, T t) {
        return longSparseArray.indexOfValue(t) >= 0;
    }

    public static final <T> void OooO0Oo(@InterfaceC1993ka LongSparseArray<T> longSparseArray, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Long, ? super T, C1736hE> interfaceC4244oo0OO0oo) {
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(longSparseArray.keyAt(i)), longSparseArray.valueAt(i));
        }
    }

    public static final <T> T OooO0o(@InterfaceC1993ka LongSparseArray<T> longSparseArray, long j, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) {
        T t = longSparseArray.get(j);
        return t == null ? interfaceC4236oo0OO00o.OooOO0O() : t;
    }

    public static final <T> T OooO0o0(@InterfaceC1993ka LongSparseArray<T> longSparseArray, long j, T t) {
        T t2 = longSparseArray.get(j);
        return t2 == null ? t : t2;
    }

    public static final <T> int OooO0oO(@InterfaceC1993ka LongSparseArray<T> longSparseArray) {
        return longSparseArray.size();
    }

    public static final <T> boolean OooO0oo(@InterfaceC1993ka LongSparseArray<T> longSparseArray) {
        return longSparseArray.size() == 0;
    }

    @InterfaceC1993ka
    public static final <T> oOOO0O00 OooOO0(@InterfaceC1993ka LongSparseArray<T> longSparseArray) {
        return new OooO00o(longSparseArray);
    }

    @InterfaceC1993ka
    public static final <T> LongSparseArray<T> OooOO0O(@InterfaceC1993ka LongSparseArray<T> longSparseArray, @InterfaceC1993ka LongSparseArray<T> longSparseArray2) {
        LongSparseArray<T> longSparseArray3 = new LongSparseArray<>(longSparseArray.size() + longSparseArray2.size());
        OooOO0o(longSparseArray3, longSparseArray);
        OooOO0o(longSparseArray3, longSparseArray2);
        return longSparseArray3;
    }

    public static final <T> void OooOO0o(@InterfaceC1993ka LongSparseArray<T> longSparseArray, @InterfaceC1993ka LongSparseArray<T> longSparseArray2) {
        int size = longSparseArray2.size();
        for (int i = 0; i < size; i++) {
            longSparseArray.put(longSparseArray2.keyAt(i), longSparseArray2.valueAt(i));
        }
    }

    public static final <T> void OooOOO(@InterfaceC1993ka LongSparseArray<T> longSparseArray, long j, T t) {
        longSparseArray.put(j, t);
    }

    public static final <T> boolean OooOOO0(@InterfaceC1993ka LongSparseArray<T> longSparseArray, long j, T t) {
        int iIndexOfKey = longSparseArray.indexOfKey(j);
        if (iIndexOfKey < 0 || !C4897ooooo0.OooO0oO(t, longSparseArray.valueAt(iIndexOfKey))) {
            return false;
        }
        longSparseArray.removeAt(iIndexOfKey);
        return true;
    }

    @InterfaceC1993ka
    public static final <T> Iterator<T> OooOOOO(@InterfaceC1993ka LongSparseArray<T> longSparseArray) {
        return new OooO0O0(longSparseArray);
    }
}
