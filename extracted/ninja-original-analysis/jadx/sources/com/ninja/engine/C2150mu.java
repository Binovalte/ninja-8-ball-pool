package com.ninja.engine;

import android.util.SparseArray;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.mu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nSparseArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SparseArray.kt\nandroidx/core/util/SparseArrayKt\n*L\n1#1,101:1\n77#1,4:102\n*S KotlinDebug\n*F\n+ 1 SparseArray.kt\nandroidx/core/util/SparseArrayKt\n*L\n73#1:102,4\n*E\n"})
public final class C2150mu {

    /* JADX INFO: renamed from: com.ninja.engine.mu$OooO00o */
    public static final class OooO00o extends AbstractC4652ooOoOOoO {
        public int OooOOoo;
        public final /* synthetic */ SparseArray<T> OooOo00;

        public OooO00o(SparseArray<T> sparseArray) {
            this.OooOo00 = sparseArray;
        }

        @Override // com.ninja.engine.AbstractC4652ooOoOOoO
        public int OooO0O0() {
            SparseArray<T> sparseArray = this.OooOo00;
            int i = this.OooOOoo;
            this.OooOOoo = i + 1;
            return sparseArray.keyAt(i);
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
    /* JADX INFO: renamed from: com.ninja.engine.mu$OooO0O0 */
    public static final class OooO0O0<T> implements Iterator<T>, InterfaceC4855oooo0o0o {
        public int OooOOoo;
        public final /* synthetic */ SparseArray<T> OooOo00;

        public OooO0O0(SparseArray<T> sparseArray) {
            this.OooOo00 = sparseArray;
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
            SparseArray<T> sparseArray = this.OooOo00;
            int i = this.OooOOoo;
            this.OooOOoo = i + 1;
            return sparseArray.valueAt(i);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public static final <T> boolean OooO(@InterfaceC1993ka SparseArray<T> sparseArray) {
        return sparseArray.size() != 0;
    }

    public static final <T> boolean OooO00o(@InterfaceC1993ka SparseArray<T> sparseArray, int i) {
        return sparseArray.indexOfKey(i) >= 0;
    }

    public static final <T> boolean OooO0O0(@InterfaceC1993ka SparseArray<T> sparseArray, int i) {
        return sparseArray.indexOfKey(i) >= 0;
    }

    public static final <T> boolean OooO0OO(@InterfaceC1993ka SparseArray<T> sparseArray, T t) {
        return sparseArray.indexOfValue(t) >= 0;
    }

    public static final <T> void OooO0Oo(@InterfaceC1993ka SparseArray<T> sparseArray, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, C1736hE> interfaceC4244oo0OO0oo) {
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(sparseArray.keyAt(i)), sparseArray.valueAt(i));
        }
    }

    public static final <T> T OooO0o(@InterfaceC1993ka SparseArray<T> sparseArray, int i, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) {
        T t = sparseArray.get(i);
        return t == null ? interfaceC4236oo0OO00o.OooOO0O() : t;
    }

    public static final <T> T OooO0o0(@InterfaceC1993ka SparseArray<T> sparseArray, int i, T t) {
        T t2 = sparseArray.get(i);
        return t2 == null ? t : t2;
    }

    public static final <T> int OooO0oO(@InterfaceC1993ka SparseArray<T> sparseArray) {
        return sparseArray.size();
    }

    public static final <T> boolean OooO0oo(@InterfaceC1993ka SparseArray<T> sparseArray) {
        return sparseArray.size() == 0;
    }

    @InterfaceC1993ka
    public static final <T> AbstractC4652ooOoOOoO OooOO0(@InterfaceC1993ka SparseArray<T> sparseArray) {
        return new OooO00o(sparseArray);
    }

    @InterfaceC1993ka
    public static final <T> SparseArray<T> OooOO0O(@InterfaceC1993ka SparseArray<T> sparseArray, @InterfaceC1993ka SparseArray<T> sparseArray2) {
        SparseArray<T> sparseArray3 = new SparseArray<>(sparseArray.size() + sparseArray2.size());
        OooOO0o(sparseArray3, sparseArray);
        OooOO0o(sparseArray3, sparseArray2);
        return sparseArray3;
    }

    public static final <T> void OooOO0o(@InterfaceC1993ka SparseArray<T> sparseArray, @InterfaceC1993ka SparseArray<T> sparseArray2) {
        int size = sparseArray2.size();
        for (int i = 0; i < size; i++) {
            sparseArray.put(sparseArray2.keyAt(i), sparseArray2.valueAt(i));
        }
    }

    public static final <T> void OooOOO(@InterfaceC1993ka SparseArray<T> sparseArray, int i, T t) {
        sparseArray.put(i, t);
    }

    public static final <T> boolean OooOOO0(@InterfaceC1993ka SparseArray<T> sparseArray, int i, T t) {
        int iIndexOfKey = sparseArray.indexOfKey(i);
        if (iIndexOfKey < 0 || !C4897ooooo0.OooO0oO(t, sparseArray.valueAt(iIndexOfKey))) {
            return false;
        }
        sparseArray.removeAt(iIndexOfKey);
        return true;
    }

    @InterfaceC1993ka
    public static final <T> Iterator<T> OooOOOO(@InterfaceC1993ka SparseArray<T> sparseArray) {
        return new OooO0O0(sparseArray);
    }
}
