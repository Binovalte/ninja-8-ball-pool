package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.jz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nThread.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Thread.kt\nkotlin/concurrent/ThreadsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
@InterfaceC4821oooOooO0(name = "ThreadsKt")
public final class C1936jz {

    /* JADX INFO: renamed from: com.ninja.engine.jz$OooO00o */
    public static final class OooO00o extends Thread {
        public final /* synthetic */ InterfaceC4236oo0OO00o<C1736hE> OooOOoo;

        public OooO00o(InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
            this.OooOOoo = interfaceC4236oo0OO00o;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.OooOOoo.OooOO0O();
        }
    }

    @InterfaceC4629ooOoO0
    public static final <T> T OooO00o(ThreadLocal<T> threadLocal, InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(threadLocal, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "default");
        T t = threadLocal.get();
        if (t != null) {
            return t;
        }
        T tOooOO0O = interfaceC4236oo0OO00o.OooOO0O();
        threadLocal.set(tOooOO0O);
        return tOooOO0O;
    }

    @InterfaceC1993ka
    public static final Thread OooO0O0(boolean z, boolean z2, @InterfaceC0687Ja ClassLoader classLoader, @InterfaceC0687Ja String str, int i, @InterfaceC1993ka InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "block");
        OooO00o oooO00o = new OooO00o(interfaceC4236oo0OO00o);
        if (z2) {
            oooO00o.setDaemon(true);
        }
        if (i > 0) {
            oooO00o.setPriority(i);
        }
        if (str != null) {
            oooO00o.setName(str);
        }
        if (classLoader != null) {
            oooO00o.setContextClassLoader(classLoader);
        }
        if (z) {
            oooO00o.start();
        }
        return oooO00o;
    }
}
