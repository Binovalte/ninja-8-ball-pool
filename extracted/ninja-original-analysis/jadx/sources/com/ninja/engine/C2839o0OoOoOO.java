package com.ninja.engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.o0OoOoOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nArrays.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrays.kt\nkotlin/collections/ArraysKt__ArraysKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1#2:162\n*E\n"})
public class C2839o0OoOoOO extends C2584o0O000Oo {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> void OooO(T[] tArr, StringBuilder sb, List<Object[]> list) {
        String strO0000OoO;
        if (list.contains(tArr)) {
            sb.append("[...]");
            return;
        }
        list.add(tArr);
        sb.append('[');
        int length = tArr.length;
        for (int i = 0; i < length; i++) {
            if (i != 0) {
                sb.append(", ");
            }
            Object[] objArr = tArr[i];
            if (objArr == 0) {
                strO0000OoO = "null";
            } else {
                if (objArr instanceof Object[]) {
                    OooO(objArr, sb, list);
                } else {
                    if (objArr instanceof byte[]) {
                        strO0000OoO = Arrays.toString((byte[]) objArr);
                    } else if (objArr instanceof short[]) {
                        strO0000OoO = Arrays.toString((short[]) objArr);
                    } else if (objArr instanceof int[]) {
                        strO0000OoO = Arrays.toString((int[]) objArr);
                    } else if (objArr instanceof long[]) {
                        strO0000OoO = Arrays.toString((long[]) objArr);
                    } else if (objArr instanceof float[]) {
                        strO0000OoO = Arrays.toString((float[]) objArr);
                    } else if (objArr instanceof double[]) {
                        strO0000OoO = Arrays.toString((double[]) objArr);
                    } else if (objArr instanceof char[]) {
                        strO0000OoO = Arrays.toString((char[]) objArr);
                    } else if (objArr instanceof boolean[]) {
                        strO0000OoO = Arrays.toString((boolean[]) objArr);
                    } else if (objArr instanceof C1667gD) {
                        strO0000OoO = ZC.o0000OOo(((C1667gD) objArr).OooOo0());
                    } else if (objArr instanceof ND) {
                        strO0000OoO = ZC.o0000Oo(((ND) objArr).OooOo0());
                    } else if (objArr instanceof C5008qD) {
                        strO0000OoO = ZC.o0000Oo0(((C5008qD) objArr).OooOo0());
                    } else {
                        strO0000OoO = objArr instanceof C5457xD ? ZC.o0000OoO(((C5457xD) objArr).OooOo0()) : objArr.toString();
                    }
                    C4897ooooo0.OooOOOO(strO0000OoO, "toString(...)");
                }
            }
            sb.append(strO0000OoO);
        }
        sb.append(']');
        list.remove(C3114o0oooOoO.Oooo0O0(list));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC4821oooOooO0(name = "contentDeepEquals")
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC5299ui
    public static final <T> boolean OooO0oO(@InterfaceC0687Ja T[] tArr, @InterfaceC0687Ja T[] tArr2) {
        if (tArr == tArr2) {
            return true;
        }
        if (tArr == 0 || tArr2 == 0 || tArr.length != tArr2.length) {
            return false;
        }
        int length = tArr.length;
        for (int i = 0; i < length; i++) {
            Object[] objArr = tArr[i];
            Object[] objArr2 = tArr2[i];
            if (objArr != objArr2) {
                if (objArr == 0 || objArr2 == 0) {
                    return false;
                }
                if ((objArr instanceof Object[]) && (objArr2 instanceof Object[])) {
                    if (!OooO0oO(objArr, objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof byte[]) && (objArr2 instanceof byte[])) {
                    if (!Arrays.equals((byte[]) objArr, (byte[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof short[]) && (objArr2 instanceof short[])) {
                    if (!Arrays.equals((short[]) objArr, (short[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof int[]) && (objArr2 instanceof int[])) {
                    if (!Arrays.equals((int[]) objArr, (int[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof long[]) && (objArr2 instanceof long[])) {
                    if (!Arrays.equals((long[]) objArr, (long[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof float[]) && (objArr2 instanceof float[])) {
                    if (!Arrays.equals((float[]) objArr, (float[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof double[]) && (objArr2 instanceof double[])) {
                    if (!Arrays.equals((double[]) objArr, (double[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof char[]) && (objArr2 instanceof char[])) {
                    if (!Arrays.equals((char[]) objArr, (char[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof boolean[]) && (objArr2 instanceof boolean[])) {
                    if (!Arrays.equals((boolean[]) objArr, (boolean[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof C1667gD) && (objArr2 instanceof C1667gD)) {
                    if (!ZC.o0000O0O(((C1667gD) objArr).OooOo0(), ((C1667gD) objArr2).OooOo0())) {
                        return false;
                    }
                } else if ((objArr instanceof ND) && (objArr2 instanceof ND)) {
                    if (!ZC.o0000oO(((ND) objArr).OooOo0(), ((ND) objArr2).OooOo0())) {
                        return false;
                    }
                } else if ((objArr instanceof C5008qD) && (objArr2 instanceof C5008qD)) {
                    if (!ZC.o0000O0(((C5008qD) objArr).OooOo0(), ((C5008qD) objArr2).OooOo0())) {
                        return false;
                    }
                } else if ((objArr instanceof C5457xD) && (objArr2 instanceof C5457xD)) {
                    if (!ZC.o000OO(((C5457xD) objArr).OooOo0(), ((C5457xD) objArr2).OooOo0())) {
                        return false;
                    }
                } else if (!C4897ooooo0.OooO0oO(objArr, objArr2)) {
                    return false;
                }
            }
        }
        return true;
    }

    @InterfaceC4821oooOooO0(name = "contentDeepToString")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC5299ui
    public static final <T> String OooO0oo(@InterfaceC0687Ja T[] tArr) {
        if (tArr == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder((C0555Ek.OooOoo0(tArr.length, 429496729) * 5) + 2);
        OooO(tArr, sb, new ArrayList());
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC1993ka
    public static final <T> List<T> OooOO0(@InterfaceC1993ka T[][] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        int length = 0;
        for (T[] tArr2 : tArr) {
            length += tArr2.length;
        }
        ArrayList arrayList = new ArrayList(length);
        for (T[] tArr3 : tArr) {
            C3115o0oooo.o00oO0o(arrayList, tArr3);
        }
        return arrayList;
    }

    /* JADX WARN: Incorrect types in method signature: <C:[Ljava/lang/Object;:TR;R:Ljava/lang/Object;>(TC;Lcom/ninja/engine/oo0OO00o<+TR;>;)TR; */
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final Object OooOO0O(Object[] objArr, InterfaceC4236oo0OO00o interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "defaultValue");
        return objArr.length == 0 ? interfaceC4236oo0OO00o.OooOO0O() : objArr;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final boolean OooOO0o(Object[] objArr) {
        return objArr == null || objArr.length == 0;
    }

    @InterfaceC1993ka
    public static final <T, R> C1996kd<List<T>, List<R>> OooOOO0(@InterfaceC1993ka C1996kd<? extends T, ? extends R>[] c1996kdArr) {
        C4897ooooo0.OooOOOo(c1996kdArr, "<this>");
        ArrayList arrayList = new ArrayList(c1996kdArr.length);
        ArrayList arrayList2 = new ArrayList(c1996kdArr.length);
        for (C1996kd<? extends T, ? extends R> c1996kd : c1996kdArr) {
            arrayList.add(c1996kd.OooO0o0());
            arrayList2.add(c1996kd.OooO0o());
        }
        return MB.OooO00o(arrayList, arrayList2);
    }
}
