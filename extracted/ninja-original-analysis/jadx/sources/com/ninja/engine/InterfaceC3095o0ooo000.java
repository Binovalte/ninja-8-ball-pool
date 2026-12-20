package com.ninja.engine;

import java.lang.Comparable;

/* JADX INFO: renamed from: com.ninja.engine.o0ooo000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.1")
public interface InterfaceC3095o0ooo000<T extends Comparable<? super T>> extends InterfaceC3096o0ooo00O<T> {

    /* JADX INFO: renamed from: com.ninja.engine.o0ooo000$OooO00o */
    public static final class OooO00o {
        public static <T extends Comparable<? super T>> boolean OooO00o(@InterfaceC1993ka InterfaceC3095o0ooo000<T> interfaceC3095o0ooo000, @InterfaceC1993ka T t) {
            C4897ooooo0.OooOOOo(t, "value");
            return interfaceC3095o0ooo000.OooO0OO(interfaceC3095o0ooo000.OooO0O0(), t) && interfaceC3095o0ooo000.OooO0OO(t, interfaceC3095o0ooo000.OooO0oO());
        }

        public static <T extends Comparable<? super T>> boolean OooO0O0(@InterfaceC1993ka InterfaceC3095o0ooo000<T> interfaceC3095o0ooo000) {
            return !interfaceC3095o0ooo000.OooO0OO(interfaceC3095o0ooo000.OooO0O0(), interfaceC3095o0ooo000.OooO0oO());
        }
    }

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    boolean OooO00o(@InterfaceC1993ka T t);

    boolean OooO0OO(@InterfaceC1993ka T t, @InterfaceC1993ka T t2);

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    boolean isEmpty();
}
