package com.ninja.engine;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public enum Ww {
    SURFACE_0(C1293ak.OooO0o.o0OO0oOO),
    SURFACE_1(C1293ak.OooO0o.o0OOoooO),
    SURFACE_2(C1293ak.OooO0o.o0OO0oOo),
    SURFACE_3(C1293ak.OooO0o.o0OO0oo0),
    SURFACE_4(C1293ak.OooO0o.o0OO0ooO),
    SURFACE_5(C1293ak.OooO0o.o0OO0ooo);

    public final int OooOOoo;

    Ww(int i) {
        this.OooOOoo = i;
    }

    @InterfaceC3158oO0000O
    public static int OooO0Oo(@InterfaceC1485da Context context, @InterfaceC3525oOO0oO00 float f) {
        return new C3734oOOoo00o(context).OooO0OO(H1.OooO0O0(context, C1293ak.OooO0OO.o00OoOO, 0), f);
    }

    @InterfaceC3158oO0000O
    public int OooO0OO(@InterfaceC1485da Context context) {
        return OooO0Oo(context, context.getResources().getDimension(this.OooOOoo));
    }
}
