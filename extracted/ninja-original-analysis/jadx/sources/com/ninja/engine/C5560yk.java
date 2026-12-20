package com.ninja.engine;

import android.annotation.SuppressLint;
import android.util.Range;

/* JADX INFO: renamed from: com.ninja.engine.yk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ClassVerificationFailure"})
public final class C5560yk {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.yk$OooO00o */
    public static final class OooO00o<T> implements InterfaceC3096o0ooo00O<T> {
        public final /* synthetic */ Range<T> OooOOoo;

        public OooO00o(Range<T> range) {
            this.OooOOoo = range;
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)Z */
        @Override // com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
        public boolean OooO00o(Comparable comparable) {
            return InterfaceC3096o0ooo00O.OooO00o.OooO00o(this, comparable);
        }

        /* JADX WARN: Incorrect return type in method signature: ()TT; */
        @Override // com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
        public Comparable OooO0O0() {
            return this.OooOOoo.getLower();
        }

        /* JADX WARN: Incorrect return type in method signature: ()TT; */
        @Override // com.ninja.engine.InterfaceC3096o0ooo00O
        public Comparable OooO0oO() {
            return this.OooOOoo.getUpper();
        }

        @Override // com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
        public boolean isEmpty() {
            return InterfaceC3096o0ooo00O.OooO00o.OooO0O0(this);
        }
    }

    @InterfaceC1300am(21)
    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> Range<T> OooO00o(@InterfaceC1993ka Range<T> range, @InterfaceC1993ka Range<T> range2) {
        return range.intersect(range2);
    }

    @InterfaceC1300am(21)
    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> Range<T> OooO0O0(@InterfaceC1993ka Range<T> range, @InterfaceC1993ka Range<T> range2) {
        return range.extend(range2);
    }

    @InterfaceC1300am(21)
    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> Range<T> OooO0OO(@InterfaceC1993ka Range<T> range, @InterfaceC1993ka T t) {
        return range.extend(t);
    }

    @InterfaceC1300am(21)
    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> Range<T> OooO0Oo(@InterfaceC1993ka T t, @InterfaceC1993ka T t2) {
        return new Range<>(t, t2);
    }

    @InterfaceC1300am(21)
    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> Range<T> OooO0o(@InterfaceC1993ka InterfaceC3096o0ooo00O<T> interfaceC3096o0ooo00O) {
        return new Range<>(interfaceC3096o0ooo00O.OooO0O0(), interfaceC3096o0ooo00O.OooO0oO());
    }

    @InterfaceC1300am(21)
    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> InterfaceC3096o0ooo00O<T> OooO0o0(@InterfaceC1993ka Range<T> range) {
        return new OooO00o(range);
    }
}
