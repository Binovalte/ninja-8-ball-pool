package com.ninja.engine;

import android.util.SparseLongArray;

/* JADX INFO: renamed from: com.ninja.engine.qu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nSparseLongArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SparseLongArray.kt\nandroidx/core/util/SparseLongArrayKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n76#1,4:102\n1#2:101\n*S KotlinDebug\n*F\n+ 1 SparseLongArray.kt\nandroidx/core/util/SparseLongArrayKt\n*L\n72#1:102,4\n*E\n"})
public final class C5049qu {

    /* JADX INFO: renamed from: com.ninja.engine.qu$OooO00o */
    public static final class OooO00o extends AbstractC4652ooOoOOoO {
        public int OooOOoo;
        public final /* synthetic */ SparseLongArray OooOo00;

        public OooO00o(SparseLongArray sparseLongArray) {
            this.OooOo00 = sparseLongArray;
        }

        @Override // com.ninja.engine.AbstractC4652ooOoOOoO
        public int OooO0O0() {
            SparseLongArray sparseLongArray = this.OooOo00;
            int i = this.OooOOoo;
            this.OooOOoo = i + 1;
            return sparseLongArray.keyAt(i);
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

    /* JADX INFO: renamed from: com.ninja.engine.qu$OooO0O0 */
    public static final class OooO0O0 extends oOOO0O00 {
        public int OooOOoo;
        public final /* synthetic */ SparseLongArray OooOo00;

        public OooO0O0(SparseLongArray sparseLongArray) {
            this.OooOo00 = sparseLongArray;
        }

        @Override // com.ninja.engine.oOOO0O00
        public long OooO0O0() {
            SparseLongArray sparseLongArray = this.OooOo00;
            int i = this.OooOOoo;
            this.OooOOoo = i + 1;
            return sparseLongArray.valueAt(i);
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

    public static final boolean OooO(@InterfaceC1993ka SparseLongArray sparseLongArray) {
        return sparseLongArray.size() != 0;
    }

    public static final boolean OooO00o(@InterfaceC1993ka SparseLongArray sparseLongArray, int i) {
        return sparseLongArray.indexOfKey(i) >= 0;
    }

    public static final boolean OooO0O0(@InterfaceC1993ka SparseLongArray sparseLongArray, int i) {
        return sparseLongArray.indexOfKey(i) >= 0;
    }

    public static final boolean OooO0OO(@InterfaceC1993ka SparseLongArray sparseLongArray, long j) {
        return sparseLongArray.indexOfValue(j) >= 0;
    }

    public static final void OooO0Oo(@InterfaceC1993ka SparseLongArray sparseLongArray, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Long, C1736hE> interfaceC4244oo0OO0oo) {
        int size = sparseLongArray.size();
        for (int i = 0; i < size; i++) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(sparseLongArray.keyAt(i)), Long.valueOf(sparseLongArray.valueAt(i)));
        }
    }

    public static final long OooO0o(@InterfaceC1993ka SparseLongArray sparseLongArray, int i, @InterfaceC1993ka InterfaceC4236oo0OO00o<Long> interfaceC4236oo0OO00o) {
        int iIndexOfKey = sparseLongArray.indexOfKey(i);
        return iIndexOfKey >= 0 ? sparseLongArray.valueAt(iIndexOfKey) : interfaceC4236oo0OO00o.OooOO0O().longValue();
    }

    public static final long OooO0o0(@InterfaceC1993ka SparseLongArray sparseLongArray, int i, long j) {
        return sparseLongArray.get(i, j);
    }

    public static final int OooO0oO(@InterfaceC1993ka SparseLongArray sparseLongArray) {
        return sparseLongArray.size();
    }

    public static final boolean OooO0oo(@InterfaceC1993ka SparseLongArray sparseLongArray) {
        return sparseLongArray.size() == 0;
    }

    @InterfaceC1993ka
    public static final AbstractC4652ooOoOOoO OooOO0(@InterfaceC1993ka SparseLongArray sparseLongArray) {
        return new OooO00o(sparseLongArray);
    }

    @InterfaceC1993ka
    public static final SparseLongArray OooOO0O(@InterfaceC1993ka SparseLongArray sparseLongArray, @InterfaceC1993ka SparseLongArray sparseLongArray2) {
        SparseLongArray sparseLongArray3 = new SparseLongArray(sparseLongArray.size() + sparseLongArray2.size());
        OooOO0o(sparseLongArray3, sparseLongArray);
        OooOO0o(sparseLongArray3, sparseLongArray2);
        return sparseLongArray3;
    }

    public static final void OooOO0o(@InterfaceC1993ka SparseLongArray sparseLongArray, @InterfaceC1993ka SparseLongArray sparseLongArray2) {
        int size = sparseLongArray2.size();
        for (int i = 0; i < size; i++) {
            sparseLongArray.put(sparseLongArray2.keyAt(i), sparseLongArray2.valueAt(i));
        }
    }

    public static final void OooOOO(@InterfaceC1993ka SparseLongArray sparseLongArray, int i, long j) {
        sparseLongArray.put(i, j);
    }

    public static final boolean OooOOO0(@InterfaceC1993ka SparseLongArray sparseLongArray, int i, long j) {
        int iIndexOfKey = sparseLongArray.indexOfKey(i);
        if (iIndexOfKey < 0 || j != sparseLongArray.valueAt(iIndexOfKey)) {
            return false;
        }
        sparseLongArray.removeAt(iIndexOfKey);
        return true;
    }

    @InterfaceC1993ka
    public static final oOOO0O00 OooOOOO(@InterfaceC1993ka SparseLongArray sparseLongArray) {
        return new OooO0O0(sparseLongArray);
    }
}
