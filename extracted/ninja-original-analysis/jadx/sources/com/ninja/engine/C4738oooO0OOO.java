package com.ninja.engine;

import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oooO0OOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C4738oooO0OOO extends C1691gg {

    /* JADX INFO: renamed from: com.ninja.engine.oooO0OOO$OooO00o */
    @InterfaceC1585eu({"SMAP\nJDK7PlatformImplementations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JDK7PlatformImplementations.kt\nkotlin/internal/jdk7/JDK7PlatformImplementations$ReflectSdkVersion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,38:1\n1#2:39\n*E\n"})
    public static final class OooO00o {

        @InterfaceC1993ka
        public static final OooO00o OooO00o = new OooO00o();

        @InterfaceC0687Ja
        @InterfaceC4816oooOoo0
        public static final Integer OooO0O0;

        static {
            Integer num;
            Integer num2 = null;
            try {
                Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                num = obj instanceof Integer ? (Integer) obj : null;
            } catch (Throwable unused) {
            }
            if (num != null && num.intValue() > 0) {
                num2 = num;
            }
            OooO0O0 = num2;
        }
    }

    private final boolean OooO0o0(int i) {
        Integer num = OooO00o.OooO0O0;
        return num == null || num.intValue() >= i;
    }

    @Override // com.ninja.engine.C1691gg
    public void OooO00o(@InterfaceC1993ka Throwable th, @InterfaceC1993ka Throwable th2) {
        C4897ooooo0.OooOOOo(th, "cause");
        C4897ooooo0.OooOOOo(th2, "exception");
        if (OooO0o0(19)) {
            th.addSuppressed(th2);
        } else {
            super.OooO00o(th, th2);
        }
    }

    @Override // com.ninja.engine.C1691gg
    @InterfaceC1993ka
    public List<Throwable> OooO0Oo(@InterfaceC1993ka Throwable th) {
        C4897ooooo0.OooOOOo(th, "exception");
        if (!OooO0o0(19)) {
            return super.OooO0Oo(th);
        }
        Throwable[] suppressed = th.getSuppressed();
        C4897ooooo0.OooOOOO(suppressed, "getSuppressed(...)");
        return C2602o0O000o0.OooOo00(suppressed);
    }
}
