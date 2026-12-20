package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.an, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Result.kt\nkotlin/ResultKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,340:1\n1#2:341\n*E\n"})
public final class C1301an {
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final <T> Object OooO(Object obj, InterfaceC4234oo0OO00<? super T, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        if (C1241Zm.OooOO0(obj)) {
            interfaceC4234oo0OO00.OooOoO(obj);
        }
        return obj;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC5299ui
    public static final Object OooO00o(@InterfaceC1993ka Throwable th) {
        C4897ooooo0.OooOOOo(th, "exception");
        return new C1241Zm.OooO0O0(th);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final <R, T> R OooO0O0(Object obj, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00, InterfaceC4234oo0OO00<? super Throwable, ? extends R> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "onSuccess");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "onFailure");
        Throwable thOooO0o0 = C1241Zm.OooO0o0(obj);
        return thOooO0o0 == null ? interfaceC4234oo0OO00.OooOoO(obj) : interfaceC4234oo0OO01.OooOoO(thOooO0o0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final <R, T extends R> R OooO0OO(Object obj, R r) {
        return C1241Zm.OooO(obj) ? r : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final <R, T extends R> R OooO0Oo(Object obj, InterfaceC4234oo0OO00<? super Throwable, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "onFailure");
        Throwable thOooO0o0 = C1241Zm.OooO0o0(obj);
        return thOooO0o0 == null ? obj : interfaceC4234oo0OO00.OooOoO(thOooO0o0);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final <R, T> Object OooO0o(Object obj, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        if (C1241Zm.OooOO0(obj)) {
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            obj = interfaceC4234oo0OO00.OooOoO(obj);
        }
        return C1241Zm.OooO0O0(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final <T> T OooO0o0(Object obj) {
        OooOOO(obj);
        return obj;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final <R, T> Object OooO0oO(Object obj, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        if (C1241Zm.OooOO0(obj)) {
            try {
                C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                return C1241Zm.OooO0O0(interfaceC4234oo0OO00.OooOoO(obj));
            } catch (Throwable th) {
                C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
                obj = OooO00o(th);
            }
        }
        return C1241Zm.OooO0O0(obj);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final <T> Object OooO0oo(Object obj, InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        Throwable thOooO0o0 = C1241Zm.OooO0o0(obj);
        if (thOooO0o0 != null) {
            interfaceC4234oo0OO00.OooOoO(thOooO0o0);
        }
        return obj;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final <R, T extends R> Object OooOO0(Object obj, InterfaceC4234oo0OO00<? super Throwable, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Throwable thOooO0o0 = C1241Zm.OooO0o0(obj);
        if (thOooO0o0 == null) {
            return obj;
        }
        C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
        return C1241Zm.OooO0O0(interfaceC4234oo0OO00.OooOoO(thOooO0o0));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final <R, T extends R> Object OooOO0O(Object obj, InterfaceC4234oo0OO00<? super Throwable, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Throwable thOooO0o0 = C1241Zm.OooO0o0(obj);
        if (thOooO0o0 == null) {
            return obj;
        }
        try {
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            return C1241Zm.OooO0O0(interfaceC4234oo0OO00.OooOoO(thOooO0o0));
        } catch (Throwable th) {
            C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
            return C1241Zm.OooO0O0(OooO00o(th));
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final <R> Object OooOO0o(InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "block");
        try {
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            return C1241Zm.OooO0O0(interfaceC4236oo0OO00o.OooOO0O());
        } catch (Throwable th) {
            C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
            return C1241Zm.OooO0O0(OooO00o(th));
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC5299ui
    public static final void OooOOO(@InterfaceC1993ka Object obj) {
        if (obj instanceof C1241Zm.OooO0O0) {
            throw ((C1241Zm.OooO0O0) obj).OooOOoo;
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final <T, R> Object OooOOO0(T t, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        try {
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            return C1241Zm.OooO0O0(interfaceC4234oo0OO00.OooOoO(t));
        } catch (Throwable th) {
            C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
            return C1241Zm.OooO0O0(OooO00o(th));
        }
    }
}
