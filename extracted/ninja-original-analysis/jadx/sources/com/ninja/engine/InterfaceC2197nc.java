package com.ninja.engine;

import java.lang.Comparable;

/* JADX INFO: renamed from: com.ninja.engine.nc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.9")
@InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
public interface InterfaceC2197nc<T extends Comparable<? super T>> {

    /* JADX INFO: renamed from: com.ninja.engine.nc$OooO00o */
    public static final class OooO00o {
        public static <T extends Comparable<? super T>> boolean OooO00o(@InterfaceC1993ka InterfaceC2197nc<T> interfaceC2197nc, @InterfaceC1993ka T t) {
            C4897ooooo0.OooOOOo(t, "value");
            return t.compareTo(interfaceC2197nc.OooO0O0()) >= 0 && t.compareTo(interfaceC2197nc.OooO0o0()) < 0;
        }

        public static <T extends Comparable<? super T>> boolean OooO0O0(@InterfaceC1993ka InterfaceC2197nc<T> interfaceC2197nc) {
            return interfaceC2197nc.OooO0O0().compareTo(interfaceC2197nc.OooO0o0()) >= 0;
        }
    }

    boolean OooO00o(@InterfaceC1993ka T t);

    @InterfaceC1993ka
    T OooO0O0();

    @InterfaceC1993ka
    T OooO0o0();

    boolean isEmpty();
}
