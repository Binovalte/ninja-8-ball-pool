package com.ninja.engine;

import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.ku, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nSparseArrayCompat.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SparseArrayCompat.jvm.kt\nandroidx/collection/SparseArrayCompat\n+ 2 SparseArrayCompat.kt\nandroidx/collection/SparseArrayCompatKt\n*L\n1#1,273:1\n275#2,9:274\n288#2,5:283\n296#2,5:288\n304#2,8:293\n320#2,9:301\n353#2,40:310\n396#2,2:350\n353#2,47:352\n403#2,3:399\n353#2,40:402\n407#2:442\n412#2,4:443\n419#2:447\n423#2,4:448\n431#2,8:452\n443#2,5:460\n451#2,4:465\n459#2,9:469\n472#2:478\n477#2:479\n459#2,9:480\n482#2,8:489\n493#2,17:497\n513#2,21:514\n*S KotlinDebug\n*F\n+ 1 SparseArrayCompat.jvm.kt\nandroidx/collection/SparseArrayCompat\n*L\n130#1:274,9\n135#1:283,5\n144#1:288,5\n152#1:293,8\n163#1:301,9\n169#1:310,40\n176#1:350,2\n176#1:352,47\n186#1:399,3\n186#1:402,40\n186#1:442\n191#1:443,4\n205#1:447\n212#1:448,4\n218#1:452,8\n224#1:460,5\n234#1:465,4\n246#1:469,9\n249#1:478\n252#1:479\n252#1:480,9\n257#1:489,8\n263#1:497,17\n271#1:514,21\n*E\n"})
public class C2015ku<E> implements Cloneable {

    @InterfaceC4816oooOoo0
    public /* synthetic */ boolean OooOOoo;

    @InterfaceC4816oooOoo0
    public /* synthetic */ Object[] OooOo0;

    @InterfaceC4816oooOoo0
    public /* synthetic */ int[] OooOo00;

    @InterfaceC4816oooOoo0
    public /* synthetic */ int OooOo0O;

    @InterfaceC4823oooOooOo
    public C2015ku() {
        this(0, 1, null);
    }

    @InterfaceC3495oOO0O0o(message = "Alias for remove(int).", replaceWith = @InterfaceC0661Il(expression = "remove(key)", imports = {}))
    public void OooO(int i) {
        OooOo(i);
    }

    public void OooO0OO(int i, E e) {
        int i2 = this.OooOo0O;
        if (i2 != 0 && i <= this.OooOo00[i2 - 1]) {
            OooOo0(i, e);
            return;
        }
        if (this.OooOOoo && i2 >= this.OooOo00.length) {
            C2078lu.OooOoO(this);
        }
        int i3 = this.OooOo0O;
        if (i3 >= this.OooOo00.length) {
            int iOooO0o0 = C4554ooOOOOoO.OooO0o0(i3 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.OooOo00, iOooO0o0);
            C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(this, newSize)");
            this.OooOo00 = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.OooOo0, iOooO0o0);
            C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(this, newSize)");
            this.OooOo0 = objArrCopyOf;
        }
        this.OooOo00[i3] = i;
        this.OooOo0[i3] = e;
        this.OooOo0O = i3 + 1;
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

    public boolean OooO0o(int i) {
        return OooOOOo(i) >= 0;
    }

    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
    public C2015ku<E> clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        C4897ooooo0.OooOOO(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        C2015ku<E> c2015ku = (C2015ku) objClone;
        c2015ku.OooOo00 = (int[]) this.OooOo00.clone();
        c2015ku.OooOo0 = (Object[]) this.OooOo0.clone();
        return c2015ku;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    public boolean OooO0oO(E e) {
        if (this.OooOOoo) {
            C2078lu.OooOoO(this);
        }
        int i = this.OooOo0O;
        int i2 = 0;
        while (i2 < i) {
            if (this.OooOo0[i2] == e) {
                if (i2 >= 0) {
                    return true;
                }
                return false;
            }
            i2++;
        }
        i2 = -1;
        if (i2 >= 0) {
            return true;
        }
        return false;
    }

    @InterfaceC0687Ja
    public E OooOO0(int i) {
        return (E) C2078lu.OooO0oO(this, i);
    }

    public E OooOOO(int i, E e) {
        return (E) C2078lu.OooO0oo(this, i, e);
    }

    @InterfaceC4821oooOooO0(name = "getIsEmpty")
    public final boolean OooOOOO() {
        return OooOOoo();
    }

    public int OooOOOo(int i) {
        if (this.OooOOoo) {
            C2078lu.OooOoO(this);
        }
        return C4554ooOOOOoO.OooO00o(this.OooOo00, this.OooOo0O, i);
    }

    public int OooOOo0(E e) {
        if (this.OooOOoo) {
            C2078lu.OooOoO(this);
        }
        int i = this.OooOo0O;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.OooOo0[i2] == e) {
                return i2;
            }
        }
        return -1;
    }

    public boolean OooOOoo() {
        return Oooo000() == 0;
    }

    public void OooOo(int i) {
        C2078lu.OooOOOo(this, i);
    }

    public void OooOo0(int i, E e) {
        int iOooO00o = C4554ooOOOOoO.OooO00o(this.OooOo00, this.OooOo0O, i);
        if (iOooO00o >= 0) {
            this.OooOo0[iOooO00o] = e;
            return;
        }
        int i2 = ~iOooO00o;
        if (i2 < this.OooOo0O && this.OooOo0[i2] == C2078lu.OooO00o) {
            this.OooOo00[i2] = i;
            this.OooOo0[i2] = e;
            return;
        }
        if (this.OooOOoo && this.OooOo0O >= this.OooOo00.length) {
            C2078lu.OooOoO(this);
            i2 = ~C4554ooOOOOoO.OooO00o(this.OooOo00, this.OooOo0O, i);
        }
        int i3 = this.OooOo0O;
        if (i3 >= this.OooOo00.length) {
            int iOooO0o0 = C4554ooOOOOoO.OooO0o0(i3 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.OooOo00, iOooO0o0);
            C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(this, newSize)");
            this.OooOo00 = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.OooOo0, iOooO0o0);
            C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(this, newSize)");
            this.OooOo0 = objArrCopyOf;
        }
        int i4 = this.OooOo0O;
        if (i4 - i2 != 0) {
            int[] iArr = this.OooOo00;
            int i5 = i2 + 1;
            C2602o0O000o0.o0OO00O(iArr, iArr, i5, i2, i4);
            Object[] objArr = this.OooOo0;
            C2602o0O000o0.o0O0O00(objArr, objArr, i5, i2, this.OooOo0O);
        }
        this.OooOo00[i2] = i;
        this.OooOo0[i2] = e;
        this.OooOo0O++;
    }

    public int OooOo00(int i) {
        if (this.OooOOoo) {
            C2078lu.OooOoO(this);
        }
        return this.OooOo00[i];
    }

    public void OooOo0O(@InterfaceC1993ka C2015ku<? extends E> c2015ku) {
        C4897ooooo0.OooOOOo(c2015ku, "other");
        int iOooo000 = c2015ku.Oooo000();
        for (int i = 0; i < iOooo000; i++) {
            int iOooOo00 = c2015ku.OooOo00(i);
            E eOooo00O = c2015ku.Oooo00O(i);
            int iOooO00o = C4554ooOOOOoO.OooO00o(this.OooOo00, this.OooOo0O, iOooOo00);
            if (iOooO00o >= 0) {
                this.OooOo0[iOooO00o] = eOooo00O;
            } else {
                int i2 = ~iOooO00o;
                if (i2 >= this.OooOo0O || this.OooOo0[i2] != C2078lu.OooO00o) {
                    if (this.OooOOoo && this.OooOo0O >= this.OooOo00.length) {
                        C2078lu.OooOoO(this);
                        i2 = ~C4554ooOOOOoO.OooO00o(this.OooOo00, this.OooOo0O, iOooOo00);
                    }
                    int i3 = this.OooOo0O;
                    if (i3 >= this.OooOo00.length) {
                        int iOooO0o0 = C4554ooOOOOoO.OooO0o0(i3 + 1);
                        int[] iArrCopyOf = Arrays.copyOf(this.OooOo00, iOooO0o0);
                        C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(this, newSize)");
                        this.OooOo00 = iArrCopyOf;
                        Object[] objArrCopyOf = Arrays.copyOf(this.OooOo0, iOooO0o0);
                        C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(this, newSize)");
                        this.OooOo0 = objArrCopyOf;
                    }
                    int i4 = this.OooOo0O;
                    if (i4 - i2 != 0) {
                        int[] iArr = this.OooOo00;
                        int i5 = i2 + 1;
                        C2602o0O000o0.o0OO00O(iArr, iArr, i5, i2, i4);
                        Object[] objArr = this.OooOo0;
                        C2602o0O000o0.o0O0O00(objArr, objArr, i5, i2, this.OooOo0O);
                    }
                    this.OooOo00[i2] = iOooOo00;
                    this.OooOo0[i2] = eOooo00O;
                    this.OooOo0O++;
                } else {
                    this.OooOo00[i2] = iOooOo00;
                    this.OooOo0[i2] = eOooo00O;
                }
            }
        }
    }

    @InterfaceC0687Ja
    public E OooOo0o(int i, E e) {
        E e2 = (E) C2078lu.OooO0oO(this, i);
        if (e2 == null) {
            int iOooO00o = C4554ooOOOOoO.OooO00o(this.OooOo00, this.OooOo0O, i);
            if (iOooO00o >= 0) {
                this.OooOo0[iOooO00o] = e;
            } else {
                int i2 = ~iOooO00o;
                if (i2 >= this.OooOo0O || this.OooOo0[i2] != C2078lu.OooO00o) {
                    if (this.OooOOoo && this.OooOo0O >= this.OooOo00.length) {
                        C2078lu.OooOoO(this);
                        i2 = ~C4554ooOOOOoO.OooO00o(this.OooOo00, this.OooOo0O, i);
                    }
                    int i3 = this.OooOo0O;
                    if (i3 >= this.OooOo00.length) {
                        int iOooO0o0 = C4554ooOOOOoO.OooO0o0(i3 + 1);
                        int[] iArrCopyOf = Arrays.copyOf(this.OooOo00, iOooO0o0);
                        C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(this, newSize)");
                        this.OooOo00 = iArrCopyOf;
                        Object[] objArrCopyOf = Arrays.copyOf(this.OooOo0, iOooO0o0);
                        C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(this, newSize)");
                        this.OooOo0 = objArrCopyOf;
                    }
                    int i4 = this.OooOo0O;
                    if (i4 - i2 != 0) {
                        int[] iArr = this.OooOo00;
                        int i5 = i2 + 1;
                        C2602o0O000o0.o0OO00O(iArr, iArr, i5, i2, i4);
                        Object[] objArr = this.OooOo0;
                        C2602o0O000o0.o0O0O00(objArr, objArr, i5, i2, this.OooOo0O);
                    }
                    this.OooOo00[i2] = i;
                    this.OooOo0[i2] = e;
                    this.OooOo0O++;
                } else {
                    this.OooOo00[i2] = i;
                    this.OooOo0[i2] = e;
                }
            }
        }
        return e2;
    }

    public boolean OooOoO(int i, @InterfaceC0687Ja Object obj) {
        int iOooOOOo = OooOOOo(i);
        if (iOooOOOo < 0 || !C4897ooooo0.OooO0oO(obj, Oooo00O(iOooOOOo))) {
            return false;
        }
        OooOoOO(iOooOOOo);
        return true;
    }

    public void OooOoOO(int i) {
        if (this.OooOo0[i] != C2078lu.OooO00o) {
            this.OooOo0[i] = C2078lu.OooO00o;
            this.OooOOoo = true;
        }
    }

    @InterfaceC0687Ja
    public E OooOoo(int i, E e) {
        int iOooOOOo = OooOOOo(i);
        if (iOooOOOo < 0) {
            return null;
        }
        Object[] objArr = this.OooOo0;
        E e2 = (E) objArr[iOooOOOo];
        objArr[iOooOOOo] = e;
        return e2;
    }

    public void OooOoo0(int i, int i2) {
        int iMin = Math.min(i2, i + i2);
        while (i < iMin) {
            OooOoOO(i);
            i++;
        }
    }

    public boolean OooOooO(int i, E e, E e2) {
        int iOooOOOo = OooOOOo(i);
        if (iOooOOOo < 0 || !C4897ooooo0.OooO0oO(this.OooOo0[iOooOOOo], e)) {
            return false;
        }
        this.OooOo0[iOooOOOo] = e2;
        return true;
    }

    public void OooOooo(int i, E e) {
        if (this.OooOOoo) {
            C2078lu.OooOoO(this);
        }
        this.OooOo0[i] = e;
    }

    public int Oooo000() {
        if (this.OooOOoo) {
            C2078lu.OooOoO(this);
        }
        return this.OooOo0O;
    }

    public E Oooo00O(int i) {
        if (this.OooOOoo) {
            C2078lu.OooOoO(this);
        }
        return (E) this.OooOo0[i];
    }

    @InterfaceC1993ka
    public String toString() {
        if (Oooo000() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.OooOo0O * 28);
        sb.append('{');
        int i = this.OooOo0O;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(OooOo00(i2));
            sb.append('=');
            E eOooo00O = Oooo00O(i2);
            if (eOooo00O != this) {
                sb.append(eOooo00O);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "buffer.toString()");
        return string;
    }

    @InterfaceC4823oooOooOo
    public C2015ku(int i) {
        if (i == 0) {
            this.OooOo00 = C4554ooOOOOoO.OooO00o;
            this.OooOo0 = C4554ooOOOOoO.OooO0OO;
        } else {
            int iOooO0o0 = C4554ooOOOOoO.OooO0o0(i);
            this.OooOo00 = new int[iOooO0o0];
            this.OooOo0 = new Object[iOooO0o0];
        }
    }

    public /* synthetic */ C2015ku(int i, int i2, C3469oOO000oo c3469oOO000oo) {
        this((i2 & 1) != 0 ? 10 : i);
    }
}
