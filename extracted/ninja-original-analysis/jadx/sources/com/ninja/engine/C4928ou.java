package com.ninja.engine;

import android.util.SparseBooleanArray;

/* JADX INFO: renamed from: com.ninja.engine.ou, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nSparseBooleanArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SparseBooleanArray.kt\nandroidx/core/util/SparseBooleanArrayKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,102:1\n78#1,4:104\n1#2:103\n*S KotlinDebug\n*F\n+ 1 SparseBooleanArray.kt\nandroidx/core/util/SparseBooleanArrayKt\n*L\n74#1:104,4\n*E\n"})
public final class C4928ou {

    /* JADX INFO: renamed from: com.ninja.engine.ou$OooO00o */
    public static final class OooO00o extends AbstractC4652ooOoOOoO {
        public int OooOOoo;
        public final /* synthetic */ SparseBooleanArray OooOo00;

        public OooO00o(SparseBooleanArray sparseBooleanArray) {
            this.OooOo00 = sparseBooleanArray;
        }

        @Override // com.ninja.engine.AbstractC4652ooOoOOoO
        public int OooO0O0() {
            SparseBooleanArray sparseBooleanArray = this.OooOo00;
            int i = this.OooOOoo;
            this.OooOOoo = i + 1;
            return sparseBooleanArray.keyAt(i);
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

    /* JADX INFO: renamed from: com.ninja.engine.ou$OooO0O0 */
    public static final class OooO0O0 extends AbstractC2773o0OOooOo {
        public int OooOOoo;
        public final /* synthetic */ SparseBooleanArray OooOo00;

        public OooO0O0(SparseBooleanArray sparseBooleanArray) {
            this.OooOo00 = sparseBooleanArray;
        }

        @Override // com.ninja.engine.AbstractC2773o0OOooOo
        public boolean OooO0O0() {
            SparseBooleanArray sparseBooleanArray = this.OooOo00;
            int i = this.OooOOoo;
            this.OooOOoo = i + 1;
            return sparseBooleanArray.valueAt(i);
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

    public static final boolean OooO(@InterfaceC1993ka SparseBooleanArray sparseBooleanArray) {
        return sparseBooleanArray.size() != 0;
    }

    public static final boolean OooO00o(@InterfaceC1993ka SparseBooleanArray sparseBooleanArray, int i) {
        return sparseBooleanArray.indexOfKey(i) >= 0;
    }

    public static final boolean OooO0O0(@InterfaceC1993ka SparseBooleanArray sparseBooleanArray, int i) {
        return sparseBooleanArray.indexOfKey(i) >= 0;
    }

    public static final boolean OooO0OO(@InterfaceC1993ka SparseBooleanArray sparseBooleanArray, boolean z) {
        return sparseBooleanArray.indexOfValue(z) >= 0;
    }

    public static final void OooO0Oo(@InterfaceC1993ka SparseBooleanArray sparseBooleanArray, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Boolean, C1736hE> interfaceC4244oo0OO0oo) {
        int size = sparseBooleanArray.size();
        for (int i = 0; i < size; i++) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(sparseBooleanArray.keyAt(i)), Boolean.valueOf(sparseBooleanArray.valueAt(i)));
        }
    }

    public static final boolean OooO0o(@InterfaceC1993ka SparseBooleanArray sparseBooleanArray, int i, @InterfaceC1993ka InterfaceC4236oo0OO00o<Boolean> interfaceC4236oo0OO00o) {
        int iIndexOfKey = sparseBooleanArray.indexOfKey(i);
        return iIndexOfKey >= 0 ? sparseBooleanArray.valueAt(iIndexOfKey) : interfaceC4236oo0OO00o.OooOO0O().booleanValue();
    }

    public static final boolean OooO0o0(@InterfaceC1993ka SparseBooleanArray sparseBooleanArray, int i, boolean z) {
        return sparseBooleanArray.get(i, z);
    }

    public static final int OooO0oO(@InterfaceC1993ka SparseBooleanArray sparseBooleanArray) {
        return sparseBooleanArray.size();
    }

    public static final boolean OooO0oo(@InterfaceC1993ka SparseBooleanArray sparseBooleanArray) {
        return sparseBooleanArray.size() == 0;
    }

    @InterfaceC1993ka
    public static final AbstractC4652ooOoOOoO OooOO0(@InterfaceC1993ka SparseBooleanArray sparseBooleanArray) {
        return new OooO00o(sparseBooleanArray);
    }

    @InterfaceC1993ka
    public static final SparseBooleanArray OooOO0O(@InterfaceC1993ka SparseBooleanArray sparseBooleanArray, @InterfaceC1993ka SparseBooleanArray sparseBooleanArray2) {
        SparseBooleanArray sparseBooleanArray3 = new SparseBooleanArray(sparseBooleanArray.size() + sparseBooleanArray2.size());
        OooOO0o(sparseBooleanArray3, sparseBooleanArray);
        OooOO0o(sparseBooleanArray3, sparseBooleanArray2);
        return sparseBooleanArray3;
    }

    public static final void OooOO0o(@InterfaceC1993ka SparseBooleanArray sparseBooleanArray, @InterfaceC1993ka SparseBooleanArray sparseBooleanArray2) {
        int size = sparseBooleanArray2.size();
        for (int i = 0; i < size; i++) {
            sparseBooleanArray.put(sparseBooleanArray2.keyAt(i), sparseBooleanArray2.valueAt(i));
        }
    }

    public static final void OooOOO(@InterfaceC1993ka SparseBooleanArray sparseBooleanArray, int i, boolean z) {
        sparseBooleanArray.put(i, z);
    }

    public static final boolean OooOOO0(@InterfaceC1993ka SparseBooleanArray sparseBooleanArray, int i, boolean z) {
        int iIndexOfKey = sparseBooleanArray.indexOfKey(i);
        if (iIndexOfKey < 0 || z != sparseBooleanArray.valueAt(iIndexOfKey)) {
            return false;
        }
        sparseBooleanArray.delete(i);
        return true;
    }

    @InterfaceC1993ka
    public static final AbstractC2773o0OOooOo OooOOOO(@InterfaceC1993ka SparseBooleanArray sparseBooleanArray) {
        return new OooO0O0(sparseBooleanArray);
    }
}
