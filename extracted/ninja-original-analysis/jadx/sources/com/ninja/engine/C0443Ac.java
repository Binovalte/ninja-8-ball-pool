package com.ninja.engine;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.ninja.engine.Ac, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0443Ac extends AbstractList<C2848o0Ooo00O> implements RandomAccess {
    public final C2848o0Ooo00O[] OooOOoo;
    public final int[] OooOo00;

    public C0443Ac(C2848o0Ooo00O[] c2848o0Ooo00OArr, int[] iArr) {
        this.OooOOoo = c2848o0Ooo00OArr;
        this.OooOo00 = iArr;
    }

    public static void OooO00o(long j, C2794o0Oo0Oo c2794o0Oo0Oo, int i, List<C2848o0Ooo00O> list, int i2, int i3, List<Integer> list2) {
        int iIntValue;
        int i4;
        int i5;
        int i6;
        if (i2 >= i3) {
            throw new AssertionError();
        }
        for (int i7 = i2; i7 < i3; i7++) {
            if (list.get(i7).OoooO0() < i) {
                throw new AssertionError();
            }
        }
        C2848o0Ooo00O c2848o0Ooo00O = list.get(i2);
        C2848o0Ooo00O c2848o0Ooo00O2 = list.get(i3 - 1);
        if (i == c2848o0Ooo00O.OoooO0()) {
            int i8 = i2 + 1;
            i4 = i8;
            iIntValue = list2.get(i2).intValue();
            c2848o0Ooo00O = list.get(i8);
        } else {
            iIntValue = -1;
            i4 = i2;
        }
        if (c2848o0Ooo00O.OooOOo(i) == c2848o0Ooo00O2.OooOOo(i)) {
            int iMin = Math.min(c2848o0Ooo00O.OoooO0(), c2848o0Ooo00O2.OoooO0());
            int i9 = 0;
            for (int i10 = i; i10 < iMin && c2848o0Ooo00O.OooOOo(i10) == c2848o0Ooo00O2.OooOOo(i10); i10++) {
                i9++;
            }
            long jOooO0OO = 1 + j + ((long) OooO0OO(c2794o0Oo0Oo)) + 2 + ((long) i9);
            c2794o0Oo0Oo.OooOo(-i9);
            c2794o0Oo0Oo.OooOo(iIntValue);
            int i11 = i;
            while (true) {
                i5 = i + i9;
                if (i11 >= i5) {
                    break;
                }
                c2794o0Oo0Oo.OooOo(c2848o0Ooo00O.OooOOo(i11) & 255);
                i11++;
            }
            if (i4 + 1 == i3) {
                if (i5 != list.get(i4).OoooO0()) {
                    throw new AssertionError();
                }
                c2794o0Oo0Oo.OooOo(list2.get(i4).intValue());
                return;
            } else {
                C2794o0Oo0Oo c2794o0Oo0Oo2 = new C2794o0Oo0Oo();
                c2794o0Oo0Oo.OooOo((int) ((((long) OooO0OO(c2794o0Oo0Oo2)) + jOooO0OO) * (-1)));
                OooO00o(jOooO0OO, c2794o0Oo0Oo2, i5, list, i4, i3, list2);
                c2794o0Oo0Oo.OooOOO(c2794o0Oo0Oo2, c2794o0Oo0Oo2.o00000oo());
                return;
            }
        }
        int i12 = 1;
        for (int i13 = i4 + 1; i13 < i3; i13++) {
            if (list.get(i13 - 1).OooOOo(i) != list.get(i13).OooOOo(i)) {
                i12++;
            }
        }
        long jOooO0OO2 = j + ((long) OooO0OO(c2794o0Oo0Oo)) + 2 + ((long) (i12 * 2));
        c2794o0Oo0Oo.OooOo(i12);
        c2794o0Oo0Oo.OooOo(iIntValue);
        for (int i14 = i4; i14 < i3; i14++) {
            byte bOooOOo = list.get(i14).OooOOo(i);
            if (i14 == i4 || bOooOOo != list.get(i14 - 1).OooOOo(i)) {
                c2794o0Oo0Oo.OooOo(bOooOOo & 255);
            }
        }
        C2794o0Oo0Oo c2794o0Oo0Oo3 = new C2794o0Oo0Oo();
        int i15 = i4;
        while (i15 < i3) {
            byte bOooOOo2 = list.get(i15).OooOOo(i);
            int i16 = i15 + 1;
            int i17 = i16;
            while (true) {
                if (i17 >= i3) {
                    i6 = i3;
                    break;
                } else {
                    if (bOooOOo2 != list.get(i17).OooOOo(i)) {
                        i6 = i17;
                        break;
                    }
                    i17++;
                }
            }
            if (i16 == i6 && i + 1 == list.get(i15).OoooO0()) {
                c2794o0Oo0Oo.OooOo(list2.get(i15).intValue());
            } else {
                c2794o0Oo0Oo.OooOo((int) ((((long) OooO0OO(c2794o0Oo0Oo3)) + jOooO0OO2) * (-1)));
                OooO00o(jOooO0OO2, c2794o0Oo0Oo3, i + 1, list, i15, i6, list2);
            }
            c2794o0Oo0Oo3 = c2794o0Oo0Oo3;
            i15 = i6;
        }
        C2794o0Oo0Oo c2794o0Oo0Oo4 = c2794o0Oo0Oo3;
        c2794o0Oo0Oo.OooOOO(c2794o0Oo0Oo4, c2794o0Oo0Oo4.o00000oo());
    }

    public static int OooO0OO(C2794o0Oo0Oo c2794o0Oo0Oo) {
        return (int) (c2794o0Oo0Oo.o00000oo() / 4);
    }

    public static C0443Ac OooO0Oo(C2848o0Ooo00O... c2848o0Ooo00OArr) {
        if (c2848o0Ooo00OArr.length == 0) {
            return new C0443Ac(new C2848o0Ooo00O[0], new int[]{0, -1});
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(c2848o0Ooo00OArr));
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(-1);
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList2.set(Collections.binarySearch(arrayList, c2848o0Ooo00OArr[i2]), Integer.valueOf(i2));
        }
        if (((C2848o0Ooo00O) arrayList.get(0)).OoooO0() == 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }
        int i3 = 0;
        while (i3 < arrayList.size()) {
            C2848o0Ooo00O c2848o0Ooo00O = (C2848o0Ooo00O) arrayList.get(i3);
            int i4 = i3 + 1;
            int i5 = i4;
            while (i5 < arrayList.size()) {
                C2848o0Ooo00O c2848o0Ooo00O2 = (C2848o0Ooo00O) arrayList.get(i5);
                if (!c2848o0Ooo00O2.OoooO0O(c2848o0Ooo00O)) {
                    break;
                }
                if (c2848o0Ooo00O2.OoooO0() == c2848o0Ooo00O.OoooO0()) {
                    throw new IllegalArgumentException("duplicate option: " + c2848o0Ooo00O2);
                }
                if (((Integer) arrayList2.get(i5)).intValue() > ((Integer) arrayList2.get(i3)).intValue()) {
                    arrayList.remove(i5);
                    arrayList2.remove(i5);
                } else {
                    i5++;
                }
            }
            i3 = i4;
        }
        C2794o0Oo0Oo c2794o0Oo0Oo = new C2794o0Oo0Oo();
        OooO00o(0L, c2794o0Oo0Oo, 0, arrayList, 0, arrayList.size(), arrayList2);
        int iOooO0OO = OooO0OO(c2794o0Oo0Oo);
        int[] iArr = new int[iOooO0OO];
        for (int i6 = 0; i6 < iOooO0OO; i6++) {
            iArr[i6] = c2794o0Oo0Oo.readInt();
        }
        if (c2794o0Oo0Oo.Oooo00O()) {
            return new C0443Ac((C2848o0Ooo00O[]) c2848o0Ooo00OArr.clone(), iArr);
        }
        throw new AssertionError();
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public C2848o0Ooo00O get(int i) {
        return this.OooOOoo[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.OooOOoo.length;
    }
}
