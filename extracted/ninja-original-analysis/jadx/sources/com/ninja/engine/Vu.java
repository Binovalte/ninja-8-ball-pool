package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public class Vu {
    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final <T> T OooO(T t, InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
            return t;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC4629ooOoO0
    public static final Void OooO00o() {
        throw new C1895ja(null, 1, 0 == true ? 1 : 0);
    }

    @InterfaceC4629ooOoO0
    public static final Void OooO0O0(String str) {
        C4897ooooo0.OooOOOo(str, "reason");
        throw new C1895ja("An operation is not implemented: " + str);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final <T> T OooO0OO(T t, InterfaceC4234oo0OO00<? super T, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        interfaceC4234oo0OO00.OooOoO(t);
        return t;
    }

    @InterfaceC4629ooOoO0
    public static final <T> T OooO0Oo(T t, InterfaceC4234oo0OO00<? super T, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        interfaceC4234oo0OO00.OooOoO(t);
        return t;
    }

    @InterfaceC4629ooOoO0
    public static final void OooO0o(int i, InterfaceC4234oo0OO00<? super Integer, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i2));
        }
    }

    @InterfaceC4629ooOoO0
    public static final <T, R> R OooO0o0(T t, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        return interfaceC4234oo0OO00.OooOoO(t);
    }

    @InterfaceC4629ooOoO0
    public static final <R> R OooO0oO(InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "block");
        return interfaceC4236oo0OO00o.OooOO0O();
    }

    @InterfaceC4629ooOoO0
    public static final <T, R> R OooO0oo(T t, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        return interfaceC4234oo0OO00.OooOoO(t);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final <T> T OooOO0(T t, InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
            return null;
        }
        return t;
    }

    @InterfaceC4629ooOoO0
    public static final <T, R> R OooOO0O(T t, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        return interfaceC4234oo0OO00.OooOoO(t);
    }
}
