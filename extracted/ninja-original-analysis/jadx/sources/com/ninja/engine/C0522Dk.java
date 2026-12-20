package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Dk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0522Dk {
    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T extends Comparable<? super T>> InterfaceC2197nc<T> OooO(@InterfaceC1993ka T t, @InterfaceC1993ka T t2) {
        C4897ooooo0.OooOOOo(t, "<this>");
        C4897ooooo0.OooOOOo(t2, "that");
        return new C3345oO0Ooo0O(t, t2);
    }

    public static final void OooO00o(boolean z, @InterfaceC1993ka Number number) {
        C4897ooooo0.OooOOOo(number, "step");
        if (z) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + number + '.');
    }

    /* JADX WARN: Incorrect types in method signature: <T:Ljava/lang/Object;R::Lcom/ninja/engine/o0ooo00O<TT;>;:Ljava/lang/Iterable<+TT;>;>(TR;TT;)Z */
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final boolean OooO0O0(InterfaceC3096o0ooo00O interfaceC3096o0ooo00O, Object obj) {
        C4897ooooo0.OooOOOo(interfaceC3096o0ooo00O, "<this>");
        return obj != null && interfaceC3096o0ooo00O.OooO00o((Comparable) obj);
    }

    /* JADX WARN: Incorrect types in method signature: <T:Ljava/lang/Object;R::Lcom/ninja/engine/nc<TT;>;:Ljava/lang/Iterable<+TT;>;>(TR;TT;)Z */
    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final boolean OooO0OO(InterfaceC2197nc interfaceC2197nc, Object obj) {
        C4897ooooo0.OooOOOo(interfaceC2197nc, "<this>");
        return obj != null && interfaceC2197nc.OooO00o((Comparable) obj);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final InterfaceC3095o0ooo000<Double> OooO0Oo(double d, double d2) {
        return new C3091o0ooOoo(d, d2);
    }

    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> InterfaceC3096o0ooo00O<T> OooO0o(@InterfaceC1993ka T t, @InterfaceC1993ka T t2) {
        C4897ooooo0.OooOOOo(t, "<this>");
        C4897ooooo0.OooOOOo(t2, "that");
        return new C3182oO000oOO(t, t2);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final InterfaceC3095o0ooo000<Float> OooO0o0(float f, float f2) {
        return new C3092o0ooOooo(f, f2);
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final InterfaceC2197nc<Double> OooO0oO(double d, double d2) {
        return new C2059lc(d, d2);
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final InterfaceC2197nc<Float> OooO0oo(float f, float f2) {
        return new C2128mc(f, f2);
    }
}
