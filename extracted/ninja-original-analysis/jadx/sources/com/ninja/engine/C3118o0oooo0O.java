package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.o0oooo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3118o0oooo0O extends C3116o0oooo0 {
    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC4629ooOoO0
    public static final <T> Iterator<T> Oooooo(Iterator<? extends T> it) {
        C4897ooooo0.OooOOOo(it, "<this>");
        return it;
    }

    public static final <T> void Oooooo0(@InterfaceC1993ka Iterator<? extends T> it, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(it, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "operation");
        while (it.hasNext()) {
            interfaceC4234oo0OO00.OooOoO(it.next());
        }
    }

    @InterfaceC1993ka
    public static final <T> Iterator<C4615ooOo0Oo<T>> OoooooO(@InterfaceC1993ka Iterator<? extends T> it) {
        C4897ooooo0.OooOOOo(it, "<this>");
        return new C4618ooOo0Ooo(it);
    }
}
