package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.lh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nPreconditions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Preconditions.kt\nkotlin/PreconditionsKt__PreconditionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,144:1\n1#2:145\n*E\n"})
public class C2064lh extends C2000kh {
    @InterfaceC4629ooOoO0
    public static final void OooO(boolean z, InterfaceC4236oo0OO00o<? extends Object> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "lazyMessage");
        if (!z) {
            throw new IllegalArgumentException(interfaceC4236oo0OO00o.OooOO0O().toString());
        }
    }

    @InterfaceC4629ooOoO0
    public static final void OooO0OO(boolean z) {
        if (!z) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    @InterfaceC4629ooOoO0
    public static final void OooO0Oo(boolean z, InterfaceC4236oo0OO00o<? extends Object> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "lazyMessage");
        if (!z) {
            throw new IllegalStateException(interfaceC4236oo0OO00o.OooOO0O().toString());
        }
    }

    @InterfaceC4629ooOoO0
    public static final <T> T OooO0o(T t, InterfaceC4236oo0OO00o<? extends Object> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "lazyMessage");
        if (t != null) {
            return t;
        }
        throw new IllegalStateException(interfaceC4236oo0OO00o.OooOO0O().toString());
    }

    @InterfaceC4629ooOoO0
    public static final <T> T OooO0o0(T t) {
        if (t != null) {
            return t;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    @InterfaceC4629ooOoO0
    public static final Void OooO0oO(Object obj) {
        C4897ooooo0.OooOOOo(obj, "message");
        throw new IllegalStateException(obj.toString());
    }

    @InterfaceC4629ooOoO0
    public static final void OooO0oo(boolean z) {
        if (!z) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    @InterfaceC4629ooOoO0
    public static final <T> T OooOO0(T t) {
        if (t != null) {
            return t;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    @InterfaceC4629ooOoO0
    public static final <T> T OooOO0O(T t, InterfaceC4236oo0OO00o<? extends Object> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "lazyMessage");
        if (t != null) {
            return t;
        }
        throw new IllegalArgumentException(interfaceC4236oo0OO00o.OooOO0O().toString());
    }
}
