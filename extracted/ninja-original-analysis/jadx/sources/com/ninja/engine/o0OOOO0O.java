package com.ninja.engine;

import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class o0OOOO0O {

    public interface OooO00o<D> {
        @InterfaceC1485da
        @InterfaceC5202t0
        C3081o0ooOO00<D> OooO00o(int i, @InterfaceC0711Ka Bundle bundle);

        @InterfaceC5202t0
        void OooO0O0(@InterfaceC1485da C3081o0ooOO00<D> c3081o0ooOO00);

        @InterfaceC5202t0
        void OooO0OO(@InterfaceC1485da C3081o0ooOO00<D> c3081o0ooOO00, D d);
    }

    public static void OooO0OO(boolean z) {
        O0oOOOO.OooO0Oo = z;
    }

    @InterfaceC1485da
    public static <T extends O0O000O & GG> o0OOOO0O OooO0Oo(@InterfaceC1485da T t) {
        return new O0oOOOO(t, t.OooOo00());
    }

    @InterfaceC1485da
    @InterfaceC5202t0
    public abstract <D> C3081o0ooOO00<D> OooO(int i, @InterfaceC0711Ka Bundle bundle, @InterfaceC1485da OooO00o<D> oooO00o);

    @InterfaceC5202t0
    public abstract void OooO00o(int i);

    @Deprecated
    public abstract void OooO0O0(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public boolean OooO0o() {
        return false;
    }

    @InterfaceC0711Ka
    public abstract <D> C3081o0ooOO00<D> OooO0o0(int i);

    @InterfaceC1485da
    @InterfaceC5202t0
    public abstract <D> C3081o0ooOO00<D> OooO0oO(int i, @InterfaceC0711Ka Bundle bundle, @InterfaceC1485da OooO00o<D> oooO00o);

    public abstract void OooO0oo();
}
