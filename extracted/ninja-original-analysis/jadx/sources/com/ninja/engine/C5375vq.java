package com.ninja.engine;

import java.util.Collections;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.ninja.engine.vq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C5375vq {
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC5299ui
    public static <E> Set<E> OooO00o(@InterfaceC1993ka Set<E> set) {
        C4897ooooo0.OooOOOo(set, "builder");
        return ((C5045qq) set).OooO0O0();
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    @InterfaceC5299ui
    public static final <E> Set<E> OooO0O0(int i, InterfaceC4234oo0OO00<? super Set<E>, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "builderAction");
        Set setOooO0o0 = OooO0o0(i);
        interfaceC4234oo0OO00.OooOoO(setOooO0o0);
        return OooO00o(setOooO0o0);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    @InterfaceC5299ui
    public static final <E> Set<E> OooO0OO(InterfaceC4234oo0OO00<? super Set<E>, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "builderAction");
        Set setOooO0Oo = OooO0Oo();
        interfaceC4234oo0OO00.OooOoO(setOooO0Oo);
        return OooO00o(setOooO0Oo);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC5299ui
    public static final <E> Set<E> OooO0Oo() {
        return new C5045qq();
    }

    @InterfaceC1993ka
    public static <T> Set<T> OooO0o(T t) {
        Set<T> setSingleton = Collections.singleton(t);
        C4897ooooo0.OooOOOO(setSingleton, "singleton(...)");
        return setSingleton;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC5299ui
    public static <E> Set<E> OooO0o0(int i) {
        return new C5045qq(i);
    }

    @InterfaceC1993ka
    public static final <T> TreeSet<T> OooO0oO(@InterfaceC1993ka Comparator<? super T> comparator, @InterfaceC1993ka T... tArr) {
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(tArr, "elements");
        return (TreeSet) C2585o0O000o.oo0o00o(tArr, new TreeSet(comparator));
    }

    @InterfaceC1993ka
    public static final <T> TreeSet<T> OooO0oo(@InterfaceC1993ka T... tArr) {
        C4897ooooo0.OooOOOo(tArr, "elements");
        return (TreeSet) C2585o0O000o.oo0o00o(tArr, new TreeSet());
    }
}
