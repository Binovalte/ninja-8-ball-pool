package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.az, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5299ui
public final class C1313az implements InterfaceC3333oO0OoO.OooO0OO<Yy<?>> {

    @InterfaceC1993ka
    public final ThreadLocal<?> OooOOoo;

    public C1313az(@InterfaceC1993ka ThreadLocal<?> threadLocal) {
        this.OooOOoo = threadLocal;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ C1313az OooO0OO(C1313az c1313az, ThreadLocal threadLocal, int i, Object obj) {
        if ((i & 1) != 0) {
            threadLocal = c1313az.OooOOoo;
        }
        return c1313az.OooO0O0(threadLocal);
    }

    public final ThreadLocal<?> OooO00o() {
        return this.OooOOoo;
    }

    @InterfaceC1993ka
    public final C1313az OooO0O0(@InterfaceC1993ka ThreadLocal<?> threadLocal) {
        return new C1313az(threadLocal);
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1313az) && C4897ooooo0.OooO0oO(this.OooOOoo, ((C1313az) obj).OooOOoo);
    }

    public int hashCode() {
        return this.OooOOoo.hashCode();
    }

    @InterfaceC1993ka
    public String toString() {
        return "ThreadLocalKey(threadLocal=" + this.OooOOoo + ')';
    }
}
