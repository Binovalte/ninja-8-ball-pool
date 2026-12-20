package com.ninja.engine;

import com.ninja.engine.AbstractC0506Cp;

/* JADX INFO: renamed from: com.ninja.engine.Dp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4818oooOoo0O
public final class C0527Dp<S extends AbstractC0506Cp<S>> {

    @InterfaceC0687Ja
    public final Object OooO00o;

    public /* synthetic */ C0527Dp(Object obj) {
        this.OooO00o = obj;
    }

    public static String OooO(Object obj) {
        return "SegmentOrClosed(value=" + obj + ')';
    }

    public static final /* synthetic */ C0527Dp OooO00o(Object obj) {
        return new C0527Dp(obj);
    }

    public static boolean OooO0OO(Object obj, Object obj2) {
        return (obj2 instanceof C0527Dp) && C4897ooooo0.OooO0oO(obj, ((C0527Dp) obj2).OooOO0());
    }

    public static final boolean OooO0Oo(Object obj, Object obj2) {
        return C4897ooooo0.OooO0oO(obj, obj2);
    }

    @InterfaceC1993ka
    public static final S OooO0o(Object obj) {
        if (obj == C3218oO00o0.OooO0O0) {
            throw new IllegalStateException("Does not contain segment".toString());
        }
        if (obj != null) {
            return (S) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
    }

    public static int OooO0oO(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static final boolean OooO0oo(Object obj) {
        return obj == C3218oO00o0.OooO0O0;
    }

    public final /* synthetic */ Object OooOO0() {
        return this.OooO00o;
    }

    public boolean equals(Object obj) {
        return OooO0OO(this.OooO00o, obj);
    }

    public int hashCode() {
        return OooO0oO(this.OooO00o);
    }

    public String toString() {
        return OooO(this.OooO00o);
    }

    @InterfaceC1993ka
    public static <S extends AbstractC0506Cp<S>> Object OooO0O0(@InterfaceC0687Ja Object obj) {
        return obj;
    }

    public static /* synthetic */ void OooO0o0() {
    }
}
