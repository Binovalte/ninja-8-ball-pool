package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.hg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1759hg {

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final C1691gg OooO00o = new C4742oooO0OoO();

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC5299ui
    public static final boolean OooO00o(int i, int i2, int i3) {
        return O0000O.OooOoO0.OooOO0(i, i2, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC4629ooOoO0
    public static final /* synthetic */ <T> T OooO0O0(Object obj) throws ClassNotFoundException {
        try {
            C4897ooooo0.OooOoO0(1, C3854oOoOOo0o.o00o0ooo);
            return obj;
        } catch (ClassCastException e) {
            ClassLoader classLoader = obj.getClass().getClassLoader();
            C4897ooooo0.OooOoO0(4, C3854oOoOOo0o.o00o0ooo);
            ClassLoader classLoader2 = Object.class.getClassLoader();
            if (C4897ooooo0.OooO0oO(classLoader, classLoader2)) {
                throw e;
            }
            throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader + ", base type classloader: " + classLoader2, e);
        }
    }
}
