package com.ninja.engine;

import android.annotation.SuppressLint;
import android.util.Pair;

/* JADX INFO: renamed from: com.ninja.engine.md, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2129md {
    @SuppressLint({"UnknownNullness"})
    public static final <F, S> F OooO00o(@InterfaceC1993ka Pair<F, S> pair) {
        return (F) pair.first;
    }

    @SuppressLint({"UnknownNullness"})
    public static final <F, S> F OooO0O0(@InterfaceC1993ka C2060ld<F, S> c2060ld) {
        return c2060ld.OooO00o;
    }

    @SuppressLint({"UnknownNullness"})
    public static final <F, S> S OooO0OO(@InterfaceC1993ka Pair<F, S> pair) {
        return (S) pair.second;
    }

    @SuppressLint({"UnknownNullness"})
    public static final <F, S> S OooO0Oo(@InterfaceC1993ka C2060ld<F, S> c2060ld) {
        return c2060ld.OooO0O0;
    }

    @InterfaceC1993ka
    public static final <F, S> C2060ld<F, S> OooO0o(@InterfaceC1993ka C1996kd<? extends F, ? extends S> c1996kd) {
        return new C2060ld<>(c1996kd.OooO0o0(), c1996kd.OooO0o());
    }

    @InterfaceC1993ka
    public static final <F, S> Pair<F, S> OooO0o0(@InterfaceC1993ka C1996kd<? extends F, ? extends S> c1996kd) {
        return new Pair<>(c1996kd.OooO0o0(), c1996kd.OooO0o());
    }

    @InterfaceC1993ka
    public static final <F, S> C1996kd<F, S> OooO0oO(@InterfaceC1993ka Pair<F, S> pair) {
        return new C1996kd<>(pair.first, pair.second);
    }

    @InterfaceC1993ka
    public static final <F, S> C1996kd<F, S> OooO0oo(@InterfaceC1993ka C2060ld<F, S> c2060ld) {
        return new C1996kd<>(c2060ld.OooO00o, c2060ld.OooO0O0);
    }
}
