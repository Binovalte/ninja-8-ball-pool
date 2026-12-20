package com.ninja.engine;

import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.lu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nSparseArrayCompat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SparseArrayCompat.kt\nandroidx/collection/SparseArrayCompatKt\n*L\n1#1,535:1\n244#1,6:536\n244#1,6:542\n353#1,40:548\n353#1,40:588\n459#1,9:628\n*S KotlinDebug\n*F\n+ 1 SparseArrayCompat.kt\nandroidx/collection/SparseArrayCompatKt\n*L\n255#1:536,6\n260#1:542,6\n397#1:548,40\n405#1:588,40\n477#1:628,9\n*E\n"})
public final class C2078lu {

    @InterfaceC1993ka
    public static final Object OooO00o = new Object();

    public static final <E> int OooO(@InterfaceC1993ka C2015ku<E> c2015ku, int i) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        if (c2015ku.OooOOoo) {
            OooOoO(c2015ku);
        }
        return C4554ooOOOOoO.OooO00o(c2015ku.OooOo00, c2015ku.OooOo0O, i);
    }

    public static final <E> void OooO0OO(@InterfaceC1993ka C2015ku<E> c2015ku, int i, E e) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        int i2 = c2015ku.OooOo0O;
        if (i2 != 0 && i <= c2015ku.OooOo00[i2 - 1]) {
            c2015ku.OooOo0(i, e);
            return;
        }
        if (c2015ku.OooOOoo && i2 >= c2015ku.OooOo00.length) {
            OooOoO(c2015ku);
        }
        int i3 = c2015ku.OooOo0O;
        if (i3 >= c2015ku.OooOo00.length) {
            int iOooO0o0 = C4554ooOOOOoO.OooO0o0(i3 + 1);
            int[] iArrCopyOf = Arrays.copyOf(c2015ku.OooOo00, iOooO0o0);
            C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(this, newSize)");
            c2015ku.OooOo00 = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(c2015ku.OooOo0, iOooO0o0);
            C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(this, newSize)");
            c2015ku.OooOo0 = objArrCopyOf;
        }
        c2015ku.OooOo00[i3] = i;
        c2015ku.OooOo0[i3] = e;
        c2015ku.OooOo0O = i3 + 1;
    }

    public static final <E> void OooO0Oo(@InterfaceC1993ka C2015ku<E> c2015ku) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        int i = c2015ku.OooOo0O;
        Object[] objArr = c2015ku.OooOo0;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        c2015ku.OooOo0O = 0;
        c2015ku.OooOOoo = false;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    public static final <E> boolean OooO0o(@InterfaceC1993ka C2015ku<E> c2015ku, E e) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        if (c2015ku.OooOOoo) {
            OooOoO(c2015ku);
        }
        int i = c2015ku.OooOo0O;
        int i2 = 0;
        while (i2 < i) {
            if (c2015ku.OooOo0[i2] == e) {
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

    public static final <E> boolean OooO0o0(@InterfaceC1993ka C2015ku<E> c2015ku, int i) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        return c2015ku.OooOOOo(i) >= 0;
    }

    @InterfaceC0687Ja
    public static final <E> E OooO0oO(@InterfaceC1993ka C2015ku<E> c2015ku, int i) {
        E e;
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        int iOooO00o = C4554ooOOOOoO.OooO00o(c2015ku.OooOo00, c2015ku.OooOo0O, i);
        if (iOooO00o < 0 || (e = (E) c2015ku.OooOo0[iOooO00o]) == OooO00o) {
            return null;
        }
        return e;
    }

    public static final <E> E OooO0oo(@InterfaceC1993ka C2015ku<E> c2015ku, int i, E e) {
        E e2;
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        int iOooO00o = C4554ooOOOOoO.OooO00o(c2015ku.OooOo00, c2015ku.OooOo0O, i);
        return (iOooO00o < 0 || (e2 = (E) c2015ku.OooOo0[iOooO00o]) == OooO00o) ? e : e2;
    }

    public static final <E> int OooOO0(@InterfaceC1993ka C2015ku<E> c2015ku, E e) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        if (c2015ku.OooOOoo) {
            OooOoO(c2015ku);
        }
        int i = c2015ku.OooOo0O;
        for (int i2 = 0; i2 < i; i2++) {
            if (c2015ku.OooOo0[i2] == e) {
                return i2;
            }
        }
        return -1;
    }

    public static final <E> boolean OooOO0O(@InterfaceC1993ka C2015ku<E> c2015ku) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        return c2015ku.Oooo000() == 0;
    }

    public static final <E> int OooOO0o(@InterfaceC1993ka C2015ku<E> c2015ku, int i) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        if (c2015ku.OooOOoo) {
            OooOoO(c2015ku);
        }
        return c2015ku.OooOo00[i];
    }

    public static final <E> void OooOOO(@InterfaceC1993ka C2015ku<E> c2015ku, @InterfaceC1993ka C2015ku<? extends E> c2015ku2) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        C4897ooooo0.OooOOOo(c2015ku2, "other");
        int iOooo000 = c2015ku2.Oooo000();
        for (int i = 0; i < iOooo000; i++) {
            int iOooOo00 = c2015ku2.OooOo00(i);
            E eOooo00O = c2015ku2.Oooo00O(i);
            int iOooO00o = C4554ooOOOOoO.OooO00o(c2015ku.OooOo00, c2015ku.OooOo0O, iOooOo00);
            if (iOooO00o >= 0) {
                c2015ku.OooOo0[iOooO00o] = eOooo00O;
            } else {
                int i2 = ~iOooO00o;
                if (i2 >= c2015ku.OooOo0O || c2015ku.OooOo0[i2] != OooO00o) {
                    if (c2015ku.OooOOoo && c2015ku.OooOo0O >= c2015ku.OooOo00.length) {
                        OooOoO(c2015ku);
                        i2 = ~C4554ooOOOOoO.OooO00o(c2015ku.OooOo00, c2015ku.OooOo0O, iOooOo00);
                    }
                    int i3 = c2015ku.OooOo0O;
                    if (i3 >= c2015ku.OooOo00.length) {
                        int iOooO0o0 = C4554ooOOOOoO.OooO0o0(i3 + 1);
                        int[] iArrCopyOf = Arrays.copyOf(c2015ku.OooOo00, iOooO0o0);
                        C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(this, newSize)");
                        c2015ku.OooOo00 = iArrCopyOf;
                        Object[] objArrCopyOf = Arrays.copyOf(c2015ku.OooOo0, iOooO0o0);
                        C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(this, newSize)");
                        c2015ku.OooOo0 = objArrCopyOf;
                    }
                    int i4 = c2015ku.OooOo0O;
                    if (i4 - i2 != 0) {
                        int[] iArr = c2015ku.OooOo00;
                        int i5 = i2 + 1;
                        C2602o0O000o0.o0OO00O(iArr, iArr, i5, i2, i4);
                        Object[] objArr = c2015ku.OooOo0;
                        C2602o0O000o0.o0O0O00(objArr, objArr, i5, i2, c2015ku.OooOo0O);
                    }
                    c2015ku.OooOo00[i2] = iOooOo00;
                    c2015ku.OooOo0[i2] = eOooo00O;
                    c2015ku.OooOo0O++;
                } else {
                    c2015ku.OooOo00[i2] = iOooOo00;
                    c2015ku.OooOo0[i2] = eOooo00O;
                }
            }
        }
    }

    public static final <E> void OooOOO0(@InterfaceC1993ka C2015ku<E> c2015ku, int i, E e) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        int iOooO00o = C4554ooOOOOoO.OooO00o(c2015ku.OooOo00, c2015ku.OooOo0O, i);
        if (iOooO00o >= 0) {
            c2015ku.OooOo0[iOooO00o] = e;
            return;
        }
        int i2 = ~iOooO00o;
        if (i2 < c2015ku.OooOo0O && c2015ku.OooOo0[i2] == OooO00o) {
            c2015ku.OooOo00[i2] = i;
            c2015ku.OooOo0[i2] = e;
            return;
        }
        if (c2015ku.OooOOoo && c2015ku.OooOo0O >= c2015ku.OooOo00.length) {
            OooOoO(c2015ku);
            i2 = ~C4554ooOOOOoO.OooO00o(c2015ku.OooOo00, c2015ku.OooOo0O, i);
        }
        int i3 = c2015ku.OooOo0O;
        if (i3 >= c2015ku.OooOo00.length) {
            int iOooO0o0 = C4554ooOOOOoO.OooO0o0(i3 + 1);
            int[] iArrCopyOf = Arrays.copyOf(c2015ku.OooOo00, iOooO0o0);
            C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(this, newSize)");
            c2015ku.OooOo00 = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(c2015ku.OooOo0, iOooO0o0);
            C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(this, newSize)");
            c2015ku.OooOo0 = objArrCopyOf;
        }
        int i4 = c2015ku.OooOo0O;
        if (i4 - i2 != 0) {
            int[] iArr = c2015ku.OooOo00;
            int i5 = i2 + 1;
            C2602o0O000o0.o0OO00O(iArr, iArr, i5, i2, i4);
            Object[] objArr = c2015ku.OooOo0;
            C2602o0O000o0.o0O0O00(objArr, objArr, i5, i2, c2015ku.OooOo0O);
        }
        c2015ku.OooOo00[i2] = i;
        c2015ku.OooOo0[i2] = e;
        c2015ku.OooOo0O++;
    }

    @InterfaceC0687Ja
    public static final <E> E OooOOOO(@InterfaceC1993ka C2015ku<E> c2015ku, int i, E e) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        E e2 = (E) OooO0oO(c2015ku, i);
        if (e2 == null) {
            int iOooO00o = C4554ooOOOOoO.OooO00o(c2015ku.OooOo00, c2015ku.OooOo0O, i);
            if (iOooO00o >= 0) {
                c2015ku.OooOo0[iOooO00o] = e;
            } else {
                int i2 = ~iOooO00o;
                if (i2 >= c2015ku.OooOo0O || c2015ku.OooOo0[i2] != OooO00o) {
                    if (c2015ku.OooOOoo && c2015ku.OooOo0O >= c2015ku.OooOo00.length) {
                        OooOoO(c2015ku);
                        i2 = ~C4554ooOOOOoO.OooO00o(c2015ku.OooOo00, c2015ku.OooOo0O, i);
                    }
                    int i3 = c2015ku.OooOo0O;
                    if (i3 >= c2015ku.OooOo00.length) {
                        int iOooO0o0 = C4554ooOOOOoO.OooO0o0(i3 + 1);
                        int[] iArrCopyOf = Arrays.copyOf(c2015ku.OooOo00, iOooO0o0);
                        C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(this, newSize)");
                        c2015ku.OooOo00 = iArrCopyOf;
                        Object[] objArrCopyOf = Arrays.copyOf(c2015ku.OooOo0, iOooO0o0);
                        C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(this, newSize)");
                        c2015ku.OooOo0 = objArrCopyOf;
                    }
                    int i4 = c2015ku.OooOo0O;
                    if (i4 - i2 != 0) {
                        int[] iArr = c2015ku.OooOo00;
                        int i5 = i2 + 1;
                        C2602o0O000o0.o0OO00O(iArr, iArr, i5, i2, i4);
                        Object[] objArr = c2015ku.OooOo0;
                        C2602o0O000o0.o0O0O00(objArr, objArr, i5, i2, c2015ku.OooOo0O);
                    }
                    c2015ku.OooOo00[i2] = i;
                    c2015ku.OooOo0[i2] = e;
                    c2015ku.OooOo0O++;
                } else {
                    c2015ku.OooOo00[i2] = i;
                    c2015ku.OooOo0[i2] = e;
                }
            }
        }
        return e2;
    }

    public static final <E> void OooOOOo(@InterfaceC1993ka C2015ku<E> c2015ku, int i) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        int iOooO00o = C4554ooOOOOoO.OooO00o(c2015ku.OooOo00, c2015ku.OooOo0O, i);
        if (iOooO00o >= 0) {
            Object[] objArr = c2015ku.OooOo0;
            Object obj = objArr[iOooO00o];
            Object obj2 = OooO00o;
            if (obj != obj2) {
                objArr[iOooO00o] = obj2;
                c2015ku.OooOOoo = true;
            }
        }
    }

    public static final <E> void OooOOo(@InterfaceC1993ka C2015ku<E> c2015ku, int i) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        if (c2015ku.OooOo0[i] != OooO00o) {
            c2015ku.OooOo0[i] = OooO00o;
            c2015ku.OooOOoo = true;
        }
    }

    public static final <E> boolean OooOOo0(@InterfaceC1993ka C2015ku<E> c2015ku, int i, @InterfaceC0687Ja Object obj) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        int iOooOOOo = c2015ku.OooOOOo(i);
        if (iOooOOOo < 0 || !C4897ooooo0.OooO0oO(obj, c2015ku.Oooo00O(iOooOOOo))) {
            return false;
        }
        c2015ku.OooOoOO(iOooOOOo);
        return true;
    }

    public static final <E> void OooOOoo(@InterfaceC1993ka C2015ku<E> c2015ku, int i, int i2) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        int iMin = Math.min(i2, i + i2);
        while (i < iMin) {
            c2015ku.OooOoOO(i);
            i++;
        }
    }

    @InterfaceC1993ka
    public static final <E> String OooOo(@InterfaceC1993ka C2015ku<E> c2015ku) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        if (c2015ku.Oooo000() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(c2015ku.OooOo0O * 28);
        sb.append('{');
        int i = c2015ku.OooOo0O;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(c2015ku.OooOo00(i2));
            sb.append('=');
            E eOooo00O = c2015ku.Oooo00O(i2);
            if (eOooo00O != c2015ku) {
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

    public static final <E> boolean OooOo0(@InterfaceC1993ka C2015ku<E> c2015ku, int i, E e, E e2) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        int iOooOOOo = c2015ku.OooOOOo(i);
        if (iOooOOOo < 0 || !C4897ooooo0.OooO0oO(c2015ku.OooOo0[iOooOOOo], e)) {
            return false;
        }
        c2015ku.OooOo0[iOooOOOo] = e2;
        return true;
    }

    @InterfaceC0687Ja
    public static final <E> E OooOo00(@InterfaceC1993ka C2015ku<E> c2015ku, int i, E e) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        int iOooOOOo = c2015ku.OooOOOo(i);
        if (iOooOOOo < 0) {
            return null;
        }
        Object[] objArr = c2015ku.OooOo0;
        E e2 = (E) objArr[iOooOOOo];
        objArr[iOooOOOo] = e;
        return e2;
    }

    public static final <E> void OooOo0O(@InterfaceC1993ka C2015ku<E> c2015ku, int i, E e) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        if (c2015ku.OooOOoo) {
            OooOoO(c2015ku);
        }
        c2015ku.OooOo0[i] = e;
    }

    public static final <E> int OooOo0o(@InterfaceC1993ka C2015ku<E> c2015ku) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        if (c2015ku.OooOOoo) {
            OooOoO(c2015ku);
        }
        return c2015ku.OooOo0O;
    }

    public static final <E> void OooOoO(C2015ku<E> c2015ku) {
        int i = c2015ku.OooOo0O;
        int[] iArr = c2015ku.OooOo00;
        Object[] objArr = c2015ku.OooOo0;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != OooO00o) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        c2015ku.OooOOoo = false;
        c2015ku.OooOo0O = i2;
    }

    public static final <E> E OooOoO0(@InterfaceC1993ka C2015ku<E> c2015ku, int i) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        if (c2015ku.OooOOoo) {
            OooOoO(c2015ku);
        }
        return (E) c2015ku.OooOo0[i];
    }

    public static final <E, T extends E> T OooOoOO(C2015ku<E> c2015ku, int i, T t) {
        T t2;
        int iOooO00o = C4554ooOOOOoO.OooO00o(c2015ku.OooOo00, c2015ku.OooOo0O, i);
        return (iOooO00o < 0 || (t2 = (T) c2015ku.OooOo0[iOooO00o]) == OooO00o) ? t : t2;
    }
}
