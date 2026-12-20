package com.ninja.engine;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: renamed from: com.ninja.engine.o0O000Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nArraysJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,61:1\n26#2:62\n*S KotlinDebug\n*F\n+ 1 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n18#1:62\n*E\n"})
public class C2584o0O000Oo {
    @InterfaceC1993ka
    public static final <T> T[] OooO00o(@InterfaceC1993ka T[] tArr, int i) {
        C4897ooooo0.OooOOOo(tArr, InterfaceC1967kC.OooO0O0.OooO0oo);
        Object objNewInstance = Array.newInstance(tArr.getClass().getComponentType(), i);
        C4897ooooo0.OooOOO(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
        return (T[]) ((Object[]) objNewInstance);
    }

    @InterfaceC4821oooOooO0(name = "contentDeepHashCode")
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC5299ui
    public static final <T> int OooO0O0(@InterfaceC0687Ja T[] tArr) {
        return Arrays.deepHashCode(tArr);
    }

    @InterfaceC5048qt(version = "1.3")
    public static final void OooO0OO(int i, int i2) {
        if (i <= i2) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i + ") is greater than size (" + i2 + ").");
    }

    public static final /* synthetic */ <T> T[] OooO0Oo(T[] tArr) {
        if (tArr != null) {
            return tArr;
        }
        C4897ooooo0.OooOoO0(0, "T?");
        return (T[]) new Object[0];
    }

    public static final /* synthetic */ <T> T[] OooO0o(Collection<? extends T> collection) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOoO0(0, "T?");
        return (T[]) collection.toArray(new Object[0]);
    }

    @InterfaceC4629ooOoO0
    public static final String OooO0o0(byte[] bArr, Charset charset) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        return new String(bArr, charset);
    }
}
