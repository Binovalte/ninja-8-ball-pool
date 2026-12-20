package com.ninja.engine;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nDebugMetadata.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugMetadata.kt\nkotlin/coroutines/jvm/internal/ModuleNameRetriever\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"})
public final class O6 {

    @InterfaceC1993ka
    public static final O6 OooO00o = new O6();

    @InterfaceC1993ka
    public static final OooO00o OooO0O0 = new OooO00o(null, null, null);

    @InterfaceC0687Ja
    public static OooO00o OooO0OO;

    public static final class OooO00o {

        @InterfaceC0687Ja
        @InterfaceC4816oooOoo0
        public final Method OooO00o;

        @InterfaceC0687Ja
        @InterfaceC4816oooOoo0
        public final Method OooO0O0;

        @InterfaceC0687Ja
        @InterfaceC4816oooOoo0
        public final Method OooO0OO;

        public OooO00o(@InterfaceC0687Ja Method method, @InterfaceC0687Ja Method method2, @InterfaceC0687Ja Method method3) {
            this.OooO00o = method;
            this.OooO0O0 = method2;
            this.OooO0OO = method3;
        }
    }

    public final OooO00o OooO00o(AbstractC2685o0O0oooo abstractC2685o0O0oooo) {
        try {
            OooO00o oooO00o = new OooO00o(Class.class.getDeclaredMethod("getModule", null), abstractC2685o0O0oooo.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), abstractC2685o0O0oooo.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
            OooO0OO = oooO00o;
            return oooO00o;
        } catch (Exception unused) {
            OooO00o oooO00o2 = OooO0O0;
            OooO0OO = oooO00o2;
            return oooO00o2;
        }
    }

    @InterfaceC0687Ja
    public final String OooO0O0(@InterfaceC1993ka AbstractC2685o0O0oooo abstractC2685o0O0oooo) {
        C4897ooooo0.OooOOOo(abstractC2685o0O0oooo, "continuation");
        OooO00o OooO00o2 = OooO0OO;
        if (OooO00o2 == null) {
            OooO00o2 = OooO00o(abstractC2685o0O0oooo);
        }
        if (OooO00o2 == OooO0O0) {
            return null;
        }
        Method method = OooO00o2.OooO00o;
        Object objInvoke = method != null ? method.invoke(abstractC2685o0O0oooo.getClass(), null) : null;
        if (objInvoke == null) {
            return null;
        }
        Method method2 = OooO00o2.OooO0O0;
        Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, null) : null;
        if (objInvoke2 == null) {
            return null;
        }
        Method method3 = OooO00o2.OooO0OO;
        Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
        if (objInvoke3 instanceof String) {
            return (String) objInvoke3;
        }
        return null;
    }
}
