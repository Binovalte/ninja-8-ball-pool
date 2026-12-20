package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0O00o0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4821oooOooO0(name = "AutoCloseableKt")
public final class C2620o0O00o0o {
    @InterfaceC5048qt(version = "1.2")
    @InterfaceC5299ui
    public static final void OooO00o(@InterfaceC0687Ja AutoCloseable autoCloseable, @InterfaceC0687Ja Throwable th) throws Exception {
        if (autoCloseable != null) {
            if (th == null) {
                autoCloseable.close();
                return;
            }
            try {
                autoCloseable.close();
            } catch (Throwable th2) {
                C3844oOoOOOO0.OooO00o(th, th2);
            }
        }
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final <T extends AutoCloseable, R> R OooO0O0(T t, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) throws Exception {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        try {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(t);
            C4631ooOoO000.OooO0Oo(1);
            OooO00o(t, null);
            C4631ooOoO000.OooO0OO(1);
            return rOooOoO;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C4631ooOoO000.OooO0Oo(1);
                OooO00o(t, th);
                C4631ooOoO000.OooO0OO(1);
                throw th2;
            }
        }
    }
}
