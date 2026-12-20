package com.ninja.engine;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.wq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C5433wq extends C5375vq {
    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <E> Set<E> OooO(int i, @InterfaceC3084o0ooOOO0 InterfaceC4234oo0OO00<? super Set<E>, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "builderAction");
        Set setOooO0o0 = C5375vq.OooO0o0(i);
        interfaceC4234oo0OO00.OooOoO(setOooO0o0);
        return C5375vq.OooO00o(setOooO0o0);
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <E> Set<E> OooOO0(@InterfaceC3084o0ooOOO0 InterfaceC4234oo0OO00<? super Set<E>, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "builderAction");
        Set setOooO0Oo = C5375vq.OooO0Oo();
        interfaceC4234oo0OO00.OooOoO(setOooO0Oo);
        return C5375vq.OooO00o(setOooO0Oo);
    }

    @InterfaceC1993ka
    public static <T> Set<T> OooOO0O() {
        return C3759oOOoooO0.OooOOoo;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final <T> HashSet<T> OooOO0o() {
        return new HashSet<>();
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final <T> LinkedHashSet<T> OooOOO() {
        return new LinkedHashSet<>();
    }

    @InterfaceC1993ka
    public static final <T> HashSet<T> OooOOO0(@InterfaceC1993ka T... tArr) {
        C4897ooooo0.OooOOOo(tArr, "elements");
        return (HashSet) C2585o0O000o.oo0o00o(tArr, new HashSet(L0.OooOO0(tArr.length)));
    }

    @InterfaceC1993ka
    public static final <T> LinkedHashSet<T> OooOOOO(@InterfaceC1993ka T... tArr) {
        C4897ooooo0.OooOOOo(tArr, "elements");
        return (LinkedHashSet) C2585o0O000o.oo0o00o(tArr, new LinkedHashSet(L0.OooOO0(tArr.length)));
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final <T> Set<T> OooOOOo() {
        return new LinkedHashSet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <T> Set<T> OooOOo(@InterfaceC1993ka Set<? extends T> set) {
        C4897ooooo0.OooOOOo(set, "<this>");
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : C5375vq.OooO0o(set.iterator().next());
        }
        return OooOO0O();
    }

    @InterfaceC1993ka
    public static final <T> Set<T> OooOOo0(@InterfaceC1993ka T... tArr) {
        C4897ooooo0.OooOOOo(tArr, "elements");
        return (Set) C2585o0O000o.oo0o00o(tArr, new LinkedHashSet(L0.OooOO0(tArr.length)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC4629ooOoO0
    public static final <T> Set<T> OooOOoo(Set<? extends T> set) {
        return set == 0 ? OooOO0O() : set;
    }

    @InterfaceC1993ka
    public static final <T> Set<T> OooOo0(@InterfaceC1993ka T... tArr) {
        C4897ooooo0.OooOOOo(tArr, "elements");
        return tArr.length > 0 ? C2585o0O000o.oo0oo000(tArr) : OooOO0O();
    }

    @InterfaceC4629ooOoO0
    public static final <T> Set<T> OooOo00() {
        return OooOO0O();
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <T> Set<T> OooOo0O(@InterfaceC0687Ja T t) {
        return t != null ? C5375vq.OooO0o(t) : OooOO0O();
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <T> Set<T> OooOo0o(@InterfaceC1993ka T... tArr) {
        C4897ooooo0.OooOOOo(tArr, "elements");
        return (Set) C2585o0O000o.o0OoOOOo(tArr, new LinkedHashSet());
    }
}
