package com.ninja.engine;

import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.o0ooooO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3120o0ooooO0 extends C3115o0oooo {
    @InterfaceC1993ka
    public static final <T> List<T> o0000OOo(@InterfaceC1993ka List<? extends T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        return new C4033on(list);
    }

    public static final int o0000Oo(List<?> list, int i) {
        if (new C4661ooOoOoo(0, C3114o0oooOoO.Oooo0O0(list)).OooOOO0(i)) {
            return C3114o0oooOoO.Oooo0O0(list) - i;
        }
        throw new IndexOutOfBoundsException("Element index " + i + " must be in range [" + new C4661ooOoOoo(0, C3114o0oooOoO.Oooo0O0(list)) + "].");
    }

    @InterfaceC4821oooOooO0(name = "asReversedMutable")
    @InterfaceC1993ka
    public static final <T> List<T> o0000Oo0(@InterfaceC1993ka List<T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        return new C2212nn(list);
    }

    public static final int o0000OoO(List<?> list, int i) {
        return C3114o0oooOoO.Oooo0O0(list) - i;
    }

    public static final int o0000o0(List<?> list, int i) {
        if (new C4661ooOoOoo(0, list.size()).OooOOO0(i)) {
            return list.size() - i;
        }
        throw new IndexOutOfBoundsException("Position index " + i + " must be in range [" + new C4661ooOoOoo(0, list.size()) + "].");
    }
}
