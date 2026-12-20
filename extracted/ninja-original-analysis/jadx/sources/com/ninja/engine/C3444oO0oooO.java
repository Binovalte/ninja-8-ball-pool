package com.ninja.engine;

import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.oO0oooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nDebugMetadata.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugMetadata.kt\nkotlin/coroutines/jvm/internal/DebugMetadataKt\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,134:1\n37#2,2:135\n*S KotlinDebug\n*F\n+ 1 DebugMetadata.kt\nkotlin/coroutines/jvm/internal/DebugMetadataKt\n*L\n131#1:135,2\n*E\n"})
public final class C3444oO0oooO {
    public static final int OooO00o = 1;

    public static final void OooO00o(int i, int i2) {
        if (i2 <= i) {
            return;
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i + ", got " + i2 + ". Please update the Kotlin standard library.").toString());
    }

    public static final InterfaceC3445oO0oooO0 OooO0O0(AbstractC2685o0O0oooo abstractC2685o0O0oooo) {
        return (InterfaceC3445oO0oooO0) abstractC2685o0O0oooo.getClass().getAnnotation(InterfaceC3445oO0oooO0.class);
    }

    public static final int OooO0OO(AbstractC2685o0O0oooo abstractC2685o0O0oooo) {
        try {
            Field declaredField = abstractC2685o0O0oooo.getClass().getDeclaredField(C0441Aa.OooOO0O);
            declaredField.setAccessible(true);
            Object obj = declaredField.get(abstractC2685o0O0oooo);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    @InterfaceC4821oooOooO0(name = "getSpilledVariableFieldMapping")
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC0687Ja
    public static final String[] OooO0Oo(@InterfaceC1993ka AbstractC2685o0O0oooo abstractC2685o0O0oooo) {
        C4897ooooo0.OooOOOo(abstractC2685o0O0oooo, "<this>");
        InterfaceC3445oO0oooO0 interfaceC3445oO0oooO0OooO0O0 = OooO0O0(abstractC2685o0O0oooo);
        if (interfaceC3445oO0oooO0OooO0O0 == null) {
            return null;
        }
        OooO00o(1, interfaceC3445oO0oooO0OooO0O0.v());
        ArrayList arrayList = new ArrayList();
        int iOooO0OO = OooO0OO(abstractC2685o0O0oooo);
        int[] iArrI = interfaceC3445oO0oooO0OooO0O0.i();
        int length = iArrI.length;
        for (int i = 0; i < length; i++) {
            if (iArrI[i] == iOooO0OO) {
                arrayList.add(interfaceC3445oO0oooO0OooO0O0.s()[i]);
                arrayList.add(interfaceC3445oO0oooO0OooO0O0.n()[i]);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    @InterfaceC4821oooOooO0(name = "getStackTraceElement")
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC0687Ja
    public static final StackTraceElement OooO0o0(@InterfaceC1993ka AbstractC2685o0O0oooo abstractC2685o0O0oooo) {
        String strC;
        C4897ooooo0.OooOOOo(abstractC2685o0O0oooo, "<this>");
        InterfaceC3445oO0oooO0 interfaceC3445oO0oooO0OooO0O0 = OooO0O0(abstractC2685o0O0oooo);
        if (interfaceC3445oO0oooO0OooO0O0 == null) {
            return null;
        }
        OooO00o(1, interfaceC3445oO0oooO0OooO0O0.v());
        int iOooO0OO = OooO0OO(abstractC2685o0O0oooo);
        int i = iOooO0OO < 0 ? -1 : interfaceC3445oO0oooO0OooO0O0.l()[iOooO0OO];
        String strOooO0O0 = O6.OooO00o.OooO0O0(abstractC2685o0O0oooo);
        if (strOooO0O0 == null) {
            strC = interfaceC3445oO0oooO0OooO0O0.c();
        } else {
            strC = strOooO0O0 + '/' + interfaceC3445oO0oooO0OooO0O0.c();
        }
        return new StackTraceElement(strC, interfaceC3445oO0oooO0OooO0O0.m(), interfaceC3445oO0oooO0OooO0O0.f(), i);
    }
}
