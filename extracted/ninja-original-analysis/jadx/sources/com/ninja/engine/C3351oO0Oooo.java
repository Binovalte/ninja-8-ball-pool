package com.ninja.engine;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;

/* JADX INFO: renamed from: com.ninja.engine.oO0Oooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3351oO0Oooo {

    @InterfaceC1993ka
    public static final List<InterfaceC3347oO0OooO> OooO00o = C1911jq.o00O0o(C1775hq.OooO0o0(ServiceLoader.load(InterfaceC3347oO0OooO.class, InterfaceC3347oO0OooO.class.getClassLoader()).iterator()));

    public static final void OooO00o(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Throwable th) {
        Iterator<InterfaceC3347oO0OooO> it = OooO00o.iterator();
        while (it.hasNext()) {
            try {
                it.next().OoooOOO(interfaceC3333oO0OoO, th);
            } catch (Throwable th2) {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, C3361oO0o0000.OooO0OO(th, th2));
            }
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        try {
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            C3844oOoOOOO0.OooO00o(th, new C3514oOO0o0O0(interfaceC3333oO0OoO));
            C1241Zm.OooO0O0(C1736hE.OooO00o);
        } catch (Throwable th3) {
            C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
            C1241Zm.OooO0O0(C1301an.OooO00o(th3));
        }
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }
}
