package com.ninja.engine;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.o0ooO0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4821oooOooO0(name = "CloseableKt")
public final class C3078o0ooO0oo {
    @InterfaceC5048qt(version = "1.1")
    @InterfaceC5299ui
    public static final void OooO00o(@InterfaceC0687Ja Closeable closeable, @InterfaceC0687Ja Throwable th) throws IOException {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                C3844oOoOOOO0.OooO00o(th, th2);
            }
        }
    }

    @InterfaceC4629ooOoO0
    public static final <T extends Closeable, R> R OooO0O0(T t, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        try {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(t);
            C4631ooOoO000.OooO0Oo(1);
            if (C1759hg.OooO00o(1, 1, 0)) {
                OooO00o(t, null);
            } else if (t != null) {
                t.close();
            }
            C4631ooOoO000.OooO0OO(1);
            return rOooOoO;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C4631ooOoO000.OooO0Oo(1);
                if (C1759hg.OooO00o(1, 1, 0)) {
                    OooO00o(t, th);
                } else if (t != null) {
                    try {
                        t.close();
                    } catch (Throwable unused) {
                    }
                }
                C4631ooOoO000.OooO0OO(1);
                throw th2;
            }
        }
    }
}
