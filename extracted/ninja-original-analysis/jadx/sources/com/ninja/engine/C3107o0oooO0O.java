package com.ninja.engine;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.o0oooO0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nCollectionToArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionToArray.kt\nkotlin/jvm/internal/CollectionToArray\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,88:1\n63#1,22:89\n63#1,22:111\n26#2:133\n*S KotlinDebug\n*F\n+ 1 CollectionToArray.kt\nkotlin/jvm/internal/CollectionToArray\n*L\n22#1:89,22\n37#1:111,22\n14#1:133\n*E\n"})
@InterfaceC4821oooOooO0(name = "CollectionToArray")
public final class C3107o0oooO0O {

    @InterfaceC1993ka
    public static final Object[] OooO00o = new Object[0];
    public static final int OooO0O0 = 2147483645;

    @InterfaceC4821oooOooO0(name = "toArray")
    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(message = "This function will be made internal in a future release")
    @InterfaceC3490oOO0O(warningSince = "1.9")
    public static final Object[] OooO00o(@InterfaceC1993ka Collection<?> collection) {
        C4897ooooo0.OooOOOo(collection, "collection");
        int size = collection.size();
        if (size != 0) {
            Iterator<?> it = collection.iterator();
            if (it.hasNext()) {
                Object[] objArrCopyOf = new Object[size];
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    objArrCopyOf[i] = it.next();
                    if (i2 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = OooO0O0;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                        C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(...)");
                    } else if (!it.hasNext()) {
                        Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i2);
                        C4897ooooo0.OooOOOO(objArrCopyOf2, "copyOf(...)");
                        return objArrCopyOf2;
                    }
                    i = i2;
                }
            }
        }
        return OooO00o;
    }

    @InterfaceC4821oooOooO0(name = "toArray")
    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(message = "This function will be made internal in a future release")
    @InterfaceC3490oOO0O(warningSince = "1.9")
    public static final Object[] OooO0O0(@InterfaceC1993ka Collection<?> collection, @InterfaceC0687Ja Object[] objArr) {
        Object[] objArrCopyOf;
        C4897ooooo0.OooOOOo(collection, "collection");
        objArr.getClass();
        int size = collection.size();
        int i = 0;
        if (size == 0) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        Iterator<?> it = collection.iterator();
        if (!it.hasNext()) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        if (size <= objArr.length) {
            objArrCopyOf = objArr;
        } else {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
            C4897ooooo0.OooOOO(objNewInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf = (Object[]) objNewInstance;
        }
        while (true) {
            int i2 = i + 1;
            objArrCopyOf[i] = it.next();
            if (i2 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i3 = ((i2 * 3) + 1) >>> 1;
                if (i3 <= i2) {
                    i3 = OooO0O0;
                    if (i2 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(...)");
            } else if (!it.hasNext()) {
                if (objArrCopyOf == objArr) {
                    objArr[i2] = null;
                    return objArr;
                }
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i2);
                C4897ooooo0.OooOOOO(objArrCopyOf2, "copyOf(...)");
                return objArrCopyOf2;
            }
            i = i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0006  */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public static final Object[] OooO0OO(Collection<?> collection, InterfaceC4236oo0OO00o<Object[]> interfaceC4236oo0OO00o, InterfaceC4234oo0OO00<? super Integer, Object[]> interfaceC4234oo0OO00, InterfaceC4244oo0OO0oo<? super Object[], ? super Integer, Object[]> interfaceC4244oo0OO0oo) {
        Object[] objArrOoooo00;
        int size = collection.size();
        if (size == 0) {
            objArrOoooo00 = interfaceC4236oo0OO00o.OooOO0O();
        } else {
            Iterator<?> it = collection.iterator();
            if (it.hasNext()) {
                Object[] objArrOooOoO = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(size));
                int i = 0;
                ?? CopyOf = objArrOooOoO;
                while (true) {
                    int i2 = i + 1;
                    CopyOf[i] = it.next();
                    if (i2 >= CopyOf.length) {
                        if (!it.hasNext()) {
                            return CopyOf;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = OooO0O0;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        CopyOf = Arrays.copyOf((Object[]) CopyOf, i3);
                        C4897ooooo0.OooOOOO(CopyOf, "copyOf(...)");
                    } else if (!it.hasNext()) {
                        objArrOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(CopyOf, Integer.valueOf(i2));
                    }
                    i = i2;
                    CopyOf = CopyOf;
                }
            } else {
                objArrOoooo00 = interfaceC4236oo0OO00o.OooOO0O();
            }
        }
        return objArrOoooo00;
    }
}
