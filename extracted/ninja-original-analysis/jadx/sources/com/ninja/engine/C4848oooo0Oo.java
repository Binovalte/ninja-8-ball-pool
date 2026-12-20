package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oooo0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nKClasses.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KClasses.kt\nkotlin/reflect/KClasses\n+ 2 KClassesImpl.kt\nkotlin/reflect/KClassesImplKt\n*L\n1#1,48:1\n9#2:49\n*S KotlinDebug\n*F\n+ 1 KClasses.kt\nkotlin/reflect/KClasses\n*L\n26#1:49\n*E\n"})
@InterfaceC4821oooOooO0(name = "KClasses")
public final class C4848oooo0Oo {
    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    @G
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T> T OooO00o(@InterfaceC1993ka InterfaceC4849oooo0Oo0<T> interfaceC4849oooo0Oo0, @InterfaceC0687Ja Object obj) {
        C4897ooooo0.OooOOOo(interfaceC4849oooo0Oo0, "<this>");
        if (interfaceC4849oooo0Oo0.OooooOo(obj)) {
            C4897ooooo0.OooOOO(obj, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
            return obj;
        }
        throw new ClassCastException("Value cannot be cast to " + interfaceC4849oooo0Oo0.OooOO0o());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC0687Ja
    @G
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T> T OooO0O0(@InterfaceC1993ka InterfaceC4849oooo0Oo0<T> interfaceC4849oooo0Oo0, @InterfaceC0687Ja Object obj) {
        C4897ooooo0.OooOOOo(interfaceC4849oooo0Oo0, "<this>");
        if (!interfaceC4849oooo0Oo0.OooooOo(obj)) {
            return null;
        }
        C4897ooooo0.OooOOO(obj, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.safeCast");
        return obj;
    }
}
