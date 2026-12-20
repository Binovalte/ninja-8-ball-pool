package com.ninja.engine;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.zc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5613zc {
    @InterfaceC5048qt(version = "1.8")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T> InterfaceC1367bq<T> OooO00o(@InterfaceC1993ka Optional<? extends T> optional) {
        C4897ooooo0.OooOOOo(optional, "<this>");
        return optional.isPresent() ? C1775hq.OooOOo0(optional.get()) : C1775hq.OooO0oO();
    }

    @InterfaceC5048qt(version = "1.8")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T> T OooO0O0(@InterfaceC1993ka Optional<? extends T> optional, T t) {
        C4897ooooo0.OooOOOo(optional, "<this>");
        return optional.isPresent() ? (T) optional.get() : t;
    }

    @InterfaceC5048qt(version = "1.8")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T> T OooO0OO(@InterfaceC1993ka Optional<? extends T> optional, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(optional, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "defaultValue");
        return optional.isPresent() ? (T) optional.get() : interfaceC4236oo0OO00o.OooOO0O();
    }

    @InterfaceC5048qt(version = "1.8")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T> T OooO0Oo(@InterfaceC1993ka Optional<T> optional) {
        C4897ooooo0.OooOOOo(optional, "<this>");
        return (T) optional.orElse(null);
    }

    @InterfaceC5048qt(version = "1.8")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T> List<T> OooO0o(@InterfaceC1993ka Optional<? extends T> optional) {
        C4897ooooo0.OooOOOo(optional, "<this>");
        return optional.isPresent() ? C3112o0oooOo.OooOO0O(optional.get()) : C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC5048qt(version = "1.8")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T, C extends Collection<? super T>> C OooO0o0(@InterfaceC1993ka Optional<T> optional, @InterfaceC1993ka C c) {
        C4897ooooo0.OooOOOo(optional, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        if (optional.isPresent()) {
            Object obj = optional.get();
            C4897ooooo0.OooOOOO(obj, "get(...)");
            c.add(obj);
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.8")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T> Set<T> OooO0oO(@InterfaceC1993ka Optional<? extends T> optional) {
        C4897ooooo0.OooOOOo(optional, "<this>");
        return optional.isPresent() ? C5375vq.OooO0o(optional.get()) : C5433wq.OooOO0O();
    }
}
