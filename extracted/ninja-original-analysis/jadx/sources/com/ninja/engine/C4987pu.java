package com.ninja.engine;

import android.util.SparseIntArray;

/* JADX INFO: renamed from: com.ninja.engine.pu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nSparseIntArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SparseIntArray.kt\nandroidx/core/util/SparseIntArrayKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n76#1,4:102\n1#2:101\n*S KotlinDebug\n*F\n+ 1 SparseIntArray.kt\nandroidx/core/util/SparseIntArrayKt\n*L\n72#1:102,4\n*E\n"})
public final class C4987pu {

    /* JADX INFO: renamed from: com.ninja.engine.pu$OooO00o */
    public static final class OooO00o extends AbstractC4652ooOoOOoO {
        public int OooOOoo;
        public final /* synthetic */ SparseIntArray OooOo00;

        public OooO00o(SparseIntArray sparseIntArray) {
            this.OooOo00 = sparseIntArray;
        }

        @Override // com.ninja.engine.AbstractC4652ooOoOOoO
        public int OooO0O0() {
            SparseIntArray sparseIntArray = this.OooOo00;
            int i = this.OooOOoo;
            this.OooOOoo = i + 1;
            return sparseIntArray.keyAt(i);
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

    /* JADX INFO: renamed from: com.ninja.engine.pu$OooO0O0 */
    public static final class OooO0O0 extends AbstractC4652ooOoOOoO {
        public int OooOOoo;
        public final /* synthetic */ SparseIntArray OooOo00;

        public OooO0O0(SparseIntArray sparseIntArray) {
            this.OooOo00 = sparseIntArray;
        }

        @Override // com.ninja.engine.AbstractC4652ooOoOOoO
        public int OooO0O0() {
            SparseIntArray sparseIntArray = this.OooOo00;
            int i = this.OooOOoo;
            this.OooOOoo = i + 1;
            return sparseIntArray.valueAt(i);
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

    public static final boolean OooO(@InterfaceC1993ka SparseIntArray sparseIntArray) {
        return sparseIntArray.size() != 0;
    }

    public static final boolean OooO00o(@InterfaceC1993ka SparseIntArray sparseIntArray, int i) {
        return sparseIntArray.indexOfKey(i) >= 0;
    }

    public static final boolean OooO0O0(@InterfaceC1993ka SparseIntArray sparseIntArray, int i) {
        return sparseIntArray.indexOfKey(i) >= 0;
    }

    public static final boolean OooO0OO(@InterfaceC1993ka SparseIntArray sparseIntArray, int i) {
        return sparseIntArray.indexOfValue(i) >= 0;
    }

    public static final void OooO0Oo(@InterfaceC1993ka SparseIntArray sparseIntArray, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Integer, C1736hE> interfaceC4244oo0OO0oo) {
        int size = sparseIntArray.size();
        for (int i = 0; i < size; i++) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(sparseIntArray.keyAt(i)), Integer.valueOf(sparseIntArray.valueAt(i)));
        }
    }

    public static final int OooO0o(@InterfaceC1993ka SparseIntArray sparseIntArray, int i, @InterfaceC1993ka InterfaceC4236oo0OO00o<Integer> interfaceC4236oo0OO00o) {
        int iIndexOfKey = sparseIntArray.indexOfKey(i);
        return iIndexOfKey >= 0 ? sparseIntArray.valueAt(iIndexOfKey) : interfaceC4236oo0OO00o.OooOO0O().intValue();
    }

    public static final int OooO0o0(@InterfaceC1993ka SparseIntArray sparseIntArray, int i, int i2) {
        return sparseIntArray.get(i, i2);
    }

    public static final int OooO0oO(@InterfaceC1993ka SparseIntArray sparseIntArray) {
        return sparseIntArray.size();
    }

    public static final boolean OooO0oo(@InterfaceC1993ka SparseIntArray sparseIntArray) {
        return sparseIntArray.size() == 0;
    }

    @InterfaceC1993ka
    public static final AbstractC4652ooOoOOoO OooOO0(@InterfaceC1993ka SparseIntArray sparseIntArray) {
        return new OooO00o(sparseIntArray);
    }

    @InterfaceC1993ka
    public static final SparseIntArray OooOO0O(@InterfaceC1993ka SparseIntArray sparseIntArray, @InterfaceC1993ka SparseIntArray sparseIntArray2) {
        SparseIntArray sparseIntArray3 = new SparseIntArray(sparseIntArray.size() + sparseIntArray2.size());
        OooOO0o(sparseIntArray3, sparseIntArray);
        OooOO0o(sparseIntArray3, sparseIntArray2);
        return sparseIntArray3;
    }

    public static final void OooOO0o(@InterfaceC1993ka SparseIntArray sparseIntArray, @InterfaceC1993ka SparseIntArray sparseIntArray2) {
        int size = sparseIntArray2.size();
        for (int i = 0; i < size; i++) {
            sparseIntArray.put(sparseIntArray2.keyAt(i), sparseIntArray2.valueAt(i));
        }
    }

    public static final void OooOOO(@InterfaceC1993ka SparseIntArray sparseIntArray, int i, int i2) {
        sparseIntArray.put(i, i2);
    }

    public static final boolean OooOOO0(@InterfaceC1993ka SparseIntArray sparseIntArray, int i, int i2) {
        int iIndexOfKey = sparseIntArray.indexOfKey(i);
        if (iIndexOfKey < 0 || i2 != sparseIntArray.valueAt(iIndexOfKey)) {
            return false;
        }
        sparseIntArray.removeAt(iIndexOfKey);
        return true;
    }

    @InterfaceC1993ka
    public static final AbstractC4652ooOoOOoO OooOOOO(@InterfaceC1993ka SparseIntArray sparseIntArray) {
        return new OooO0O0(sparseIntArray);
    }
}
