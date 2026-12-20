package com.ninja.engine;

import java.lang.Comparable;

/* JADX INFO: renamed from: com.ninja.engine.o0ooo00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC3096o0ooo00O<T extends Comparable<? super T>> {

    /* JADX INFO: renamed from: com.ninja.engine.o0ooo00O$OooO00o */
    public static final class OooO00o {
        public static <T extends Comparable<? super T>> boolean OooO00o(@InterfaceC1993ka InterfaceC3096o0ooo00O<T> interfaceC3096o0ooo00O, @InterfaceC1993ka T t) {
            C4897ooooo0.OooOOOo(t, "value");
            return t.compareTo(interfaceC3096o0ooo00O.OooO0O0()) >= 0 && t.compareTo(interfaceC3096o0ooo00O.OooO0oO()) <= 0;
        }

        public static <T extends Comparable<? super T>> boolean OooO0O0(@InterfaceC1993ka InterfaceC3096o0ooo00O<T> interfaceC3096o0ooo00O) {
            return interfaceC3096o0ooo00O.OooO0O0().compareTo(interfaceC3096o0ooo00O.OooO0oO()) > 0;
        }
    }

    boolean OooO00o(@InterfaceC1993ka T t);

    @InterfaceC1993ka
    T OooO0O0();

    @InterfaceC1993ka
    T OooO0oO();

    boolean isEmpty();
}
