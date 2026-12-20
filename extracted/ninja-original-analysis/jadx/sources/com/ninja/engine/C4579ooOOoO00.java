package com.ninja.engine;

import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.ooOOoO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nLongSparseArray.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongSparseArray.jvm.kt\nandroidx/collection/LongSparseArray\n+ 2 LongSparseArray.kt\nandroidx/collection/LongSparseArrayKt\n*L\n1#1,255:1\n243#2:256\n256#2,6:257\n248#2,14:263\n267#2,8:277\n267#2,8:285\n278#2,9:293\n291#2,5:302\n299#2,8:307\n315#2,9:315\n349#2,12:324\n328#2,18:336\n363#2,26:354\n392#2,5:380\n400#2,5:385\n409#2,2:390\n328#2,18:392\n412#2:410\n416#2:411\n420#2,6:412\n328#2,18:418\n427#2:436\n432#2,6:437\n328#2,18:443\n441#2:461\n446#2,6:462\n328#2,18:468\n453#2,2:486\n458#2,2:488\n328#2,18:490\n461#2:508\n466#2,2:509\n328#2,18:511\n469#2,6:529\n479#2:535\n484#2:536\n489#2,8:537\n500#2,6:545\n328#2,18:551\n507#2,10:569\n520#2,21:579\n*S KotlinDebug\n*F\n+ 1 LongSparseArray.jvm.kt\nandroidx/collection/LongSparseArray\n*L\n93#1:256\n93#1:257,6\n100#1:263,14\n106#1:277,8\n111#1:285,8\n120#1:293,9\n125#1:302,5\n134#1:307,8\n145#1:315,9\n151#1:324,12\n151#1:336,18\n151#1:354,26\n157#1:380,5\n168#1:385,5\n173#1:390,2\n173#1:392,18\n173#1:410\n180#1:411\n192#1:412,6\n192#1:418,18\n192#1:436\n204#1:437,6\n204#1:443,18\n204#1:461\n212#1:462,6\n212#1:468,18\n212#1:486,2\n219#1:488,2\n219#1:490,18\n219#1:508\n228#1:509,2\n228#1:511,18\n228#1:529,6\n231#1:535\n234#1:536\n239#1:537,8\n245#1:545,6\n245#1:551,18\n245#1:569,10\n253#1:579,21\n*E\n"})
public class C4579ooOOoO00<E> implements Cloneable {

    @InterfaceC4816oooOoo0
    public /* synthetic */ boolean OooOOoo;

    @InterfaceC4816oooOoo0
    public /* synthetic */ Object[] OooOo0;

    @InterfaceC4816oooOoo0
    public /* synthetic */ long[] OooOo00;

    @InterfaceC4816oooOoo0
    public /* synthetic */ int OooOo0O;

    @InterfaceC4823oooOooOo
    public C4579ooOOoO00() {
        this(0, 1, null);
    }

    @InterfaceC3495oOO0O0o(message = "Alias for `remove(key)`.", replaceWith = @InterfaceC0661Il(expression = "remove(key)", imports = {}))
    public void OooO(long j) {
        int iOooO0O0 = C4554ooOOOOoO.OooO0O0(this.OooOo00, this.OooOo0O, j);
        if (iOooO0O0 < 0 || this.OooOo0[iOooO0O0] == C4581ooOOoOO.OooO00o) {
            return;
        }
        this.OooOo0[iOooO0O0] = C4581ooOOoOO.OooO00o;
        this.OooOOoo = true;
    }

    public void OooO0OO(long j, E e) {
        int i = this.OooOo0O;
        if (i != 0 && j <= this.OooOo00[i - 1]) {
            OooOo00(j, e);
            return;
        }
        if (this.OooOOoo) {
            long[] jArr = this.OooOo00;
            if (i >= jArr.length) {
                Object[] objArr = this.OooOo0;
                int i2 = 0;
                for (int i3 = 0; i3 < i; i3++) {
                    Object obj = objArr[i3];
                    if (obj != C4581ooOOoOO.OooO00o) {
                        if (i3 != i2) {
                            jArr[i2] = jArr[i3];
                            objArr[i2] = obj;
                            objArr[i3] = null;
                        }
                        i2++;
                    }
                }
                this.OooOOoo = false;
                this.OooOo0O = i2;
            }
        }
        int i4 = this.OooOo0O;
        if (i4 >= this.OooOo00.length) {
            int iOooO0o = C4554ooOOOOoO.OooO0o(i4 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.OooOo00, iOooO0o);
            C4897ooooo0.OooOOOO(jArrCopyOf, "copyOf(this, newSize)");
            this.OooOo00 = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.OooOo0, iOooO0o);
            C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(this, newSize)");
            this.OooOo0 = objArrCopyOf;
        }
        this.OooOo00[i4] = j;
        this.OooOo0[i4] = e;
        this.OooOo0O = i4 + 1;
    }

    public void OooO0Oo() {
        int i = this.OooOo0O;
        Object[] objArr = this.OooOo0;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.OooOo0O = 0;
        this.OooOOoo = false;
    }

    public boolean OooO0o(long j) {
        return OooOOOO(j) >= 0;
    }

    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
    public C4579ooOOoO00<E> clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        C4897ooooo0.OooOOO(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        C4579ooOOoO00<E> c4579ooOOoO00 = (C4579ooOOoO00) objClone;
        c4579ooOOoO00.OooOo00 = (long[]) this.OooOo00.clone();
        c4579ooOOoO00.OooOo0 = (Object[]) this.OooOo0.clone();
        return c4579ooOOoO00;
    }

    public boolean OooO0oO(E e) {
        return OooOOOo(e) >= 0;
    }

    @InterfaceC0687Ja
    public E OooOO0(long j) {
        int iOooO0O0 = C4554ooOOOOoO.OooO0O0(this.OooOo00, this.OooOo0O, j);
        if (iOooO0O0 < 0 || this.OooOo0[iOooO0O0] == C4581ooOOoOO.OooO00o) {
            return null;
        }
        return (E) this.OooOo0[iOooO0O0];
    }

    public E OooOOO(long j, E e) {
        int iOooO0O0 = C4554ooOOOOoO.OooO0O0(this.OooOo00, this.OooOo0O, j);
        return (iOooO0O0 < 0 || this.OooOo0[iOooO0O0] == C4581ooOOoOO.OooO00o) ? e : (E) this.OooOo0[iOooO0O0];
    }

    public int OooOOOO(long j) {
        if (this.OooOOoo) {
            int i = this.OooOo0O;
            long[] jArr = this.OooOo00;
            Object[] objArr = this.OooOo0;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != C4581ooOOoOO.OooO00o) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.OooOOoo = false;
            this.OooOo0O = i2;
        }
        return C4554ooOOOOoO.OooO0O0(this.OooOo00, this.OooOo0O, j);
    }

    public int OooOOOo(E e) {
        if (this.OooOOoo) {
            int i = this.OooOo0O;
            long[] jArr = this.OooOo00;
            Object[] objArr = this.OooOo0;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != C4581ooOOoOO.OooO00o) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.OooOOoo = false;
            this.OooOo0O = i2;
        }
        int i4 = this.OooOo0O;
        for (int i5 = 0; i5 < i4; i5++) {
            if (this.OooOo0[i5] == e) {
                return i5;
            }
        }
        return -1;
    }

    public boolean OooOOo0() {
        return OooOooO() == 0;
    }

    public long OooOOoo(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.OooOo0O)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i).toString());
        }
        if (this.OooOOoo) {
            long[] jArr = this.OooOo00;
            Object[] objArr = this.OooOo0;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != C4581ooOOoOO.OooO00o) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.OooOOoo = false;
            this.OooOo0O = i3;
        }
        return this.OooOo00[i];
    }

    public boolean OooOo(long j, E e) {
        int iOooOOOO = OooOOOO(j);
        if (iOooOOOO < 0 || !C4897ooooo0.OooO0oO(e, OooOooo(iOooOOOO))) {
            return false;
        }
        OooOoO(iOooOOOO);
        return true;
    }

    public void OooOo0(@InterfaceC1993ka C4579ooOOoO00<? extends E> c4579ooOOoO00) {
        C4897ooooo0.OooOOOo(c4579ooOOoO00, "other");
        int iOooOooO = c4579ooOOoO00.OooOooO();
        for (int i = 0; i < iOooOooO; i++) {
            OooOo00(c4579ooOOoO00.OooOOoo(i), c4579ooOOoO00.OooOooo(i));
        }
    }

    public void OooOo00(long j, E e) {
        int iOooO0O0 = C4554ooOOOOoO.OooO0O0(this.OooOo00, this.OooOo0O, j);
        if (iOooO0O0 >= 0) {
            this.OooOo0[iOooO0O0] = e;
            return;
        }
        int i = ~iOooO0O0;
        if (i < this.OooOo0O && this.OooOo0[i] == C4581ooOOoOO.OooO00o) {
            this.OooOo00[i] = j;
            this.OooOo0[i] = e;
            return;
        }
        if (this.OooOOoo) {
            int i2 = this.OooOo0O;
            long[] jArr = this.OooOo00;
            if (i2 >= jArr.length) {
                Object[] objArr = this.OooOo0;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj = objArr[i4];
                    if (obj != C4581ooOOoOO.OooO00o) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr[i3] = obj;
                            objArr[i4] = null;
                        }
                        i3++;
                    }
                }
                this.OooOOoo = false;
                this.OooOo0O = i3;
                i = ~C4554ooOOOOoO.OooO0O0(this.OooOo00, i3, j);
            }
        }
        int i5 = this.OooOo0O;
        if (i5 >= this.OooOo00.length) {
            int iOooO0o = C4554ooOOOOoO.OooO0o(i5 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.OooOo00, iOooO0o);
            C4897ooooo0.OooOOOO(jArrCopyOf, "copyOf(this, newSize)");
            this.OooOo00 = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.OooOo0, iOooO0o);
            C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(this, newSize)");
            this.OooOo0 = objArrCopyOf;
        }
        int i6 = this.OooOo0O;
        if (i6 - i != 0) {
            long[] jArr2 = this.OooOo00;
            int i7 = i + 1;
            C2602o0O000o0.oo0o0Oo(jArr2, jArr2, i7, i, i6);
            Object[] objArr2 = this.OooOo0;
            C2602o0O000o0.o0O0O00(objArr2, objArr2, i7, i, this.OooOo0O);
        }
        this.OooOo00[i] = j;
        this.OooOo0[i] = e;
        this.OooOo0O++;
    }

    @InterfaceC0687Ja
    public E OooOo0O(long j, E e) {
        E eOooOO0 = OooOO0(j);
        if (eOooOO0 == null) {
            OooOo00(j, e);
        }
        return eOooOO0;
    }

    public void OooOo0o(long j) {
        int iOooO0O0 = C4554ooOOOOoO.OooO0O0(this.OooOo00, this.OooOo0O, j);
        if (iOooO0O0 < 0 || this.OooOo0[iOooO0O0] == C4581ooOOoOO.OooO00o) {
            return;
        }
        this.OooOo0[iOooO0O0] = C4581ooOOoOO.OooO00o;
        this.OooOOoo = true;
    }

    public void OooOoO(int i) {
        if (this.OooOo0[i] != C4581ooOOoOO.OooO00o) {
            this.OooOo0[i] = C4581ooOOoOO.OooO00o;
            this.OooOOoo = true;
        }
    }

    @InterfaceC0687Ja
    public E OooOoOO(long j, E e) {
        int iOooOOOO = OooOOOO(j);
        if (iOooOOOO < 0) {
            return null;
        }
        Object[] objArr = this.OooOo0;
        E e2 = (E) objArr[iOooOOOO];
        objArr[iOooOOOO] = e;
        return e2;
    }

    public void OooOoo(int i, E e) {
        int i2;
        if (i < 0 || i >= (i2 = this.OooOo0O)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i).toString());
        }
        if (this.OooOOoo) {
            long[] jArr = this.OooOo00;
            Object[] objArr = this.OooOo0;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != C4581ooOOoOO.OooO00o) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.OooOOoo = false;
            this.OooOo0O = i3;
        }
        this.OooOo0[i] = e;
    }

    public boolean OooOoo0(long j, E e, E e2) {
        int iOooOOOO = OooOOOO(j);
        if (iOooOOOO < 0 || !C4897ooooo0.OooO0oO(this.OooOo0[iOooOOOO], e)) {
            return false;
        }
        this.OooOo0[iOooOOOO] = e2;
        return true;
    }

    public int OooOooO() {
        if (this.OooOOoo) {
            int i = this.OooOo0O;
            long[] jArr = this.OooOo00;
            Object[] objArr = this.OooOo0;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != C4581ooOOoOO.OooO00o) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.OooOOoo = false;
            this.OooOo0O = i2;
        }
        return this.OooOo0O;
    }

    public E OooOooo(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.OooOo0O)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i).toString());
        }
        if (this.OooOOoo) {
            long[] jArr = this.OooOo00;
            Object[] objArr = this.OooOo0;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != C4581ooOOoOO.OooO00o) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.OooOOoo = false;
            this.OooOo0O = i3;
        }
        return (E) this.OooOo0[i];
    }

    @InterfaceC1993ka
    public String toString() {
        if (OooOooO() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.OooOo0O * 28);
        sb.append('{');
        int i = this.OooOo0O;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(OooOOoo(i2));
            sb.append('=');
            E eOooOooo = OooOooo(i2);
            if (eOooOooo != sb) {
                sb.append(eOooOooo);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    @InterfaceC4823oooOooOo
    public C4579ooOOoO00(int i) {
        if (i == 0) {
            this.OooOo00 = C4554ooOOOOoO.OooO0O0;
            this.OooOo0 = C4554ooOOOOoO.OooO0OO;
        } else {
            int iOooO0o = C4554ooOOOOoO.OooO0o(i);
            this.OooOo00 = new long[iOooO0o];
            this.OooOo0 = new Object[iOooO0o];
        }
    }

    public /* synthetic */ C4579ooOOoO00(int i, int i2, C3469oOO000oo c3469oOO000oo) {
        this((i2 & 1) != 0 ? 10 : i);
    }
}
