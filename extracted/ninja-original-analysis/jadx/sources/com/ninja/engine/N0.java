package com.ninja.engine;

import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class N0 extends M0 {
    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxByOrNull(selector)", imports = {}))
    @InterfaceC4629ooOoO0
    public static final /* synthetic */ <K, V, R extends Comparable<? super R>> Map.Entry<K, V> o00000o0(Map<? extends K, ? extends V> map, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        Map.Entry<K, V> entry;
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<K, V> entry2 = (Object) it.next();
            if (it.hasNext()) {
                R rOooOoO = interfaceC4234oo0OO00.OooOoO(entry2);
                do {
                    Map.Entry<K, V> entry3 = (Object) it.next();
                    R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(entry3);
                    if (rOooOoO.compareTo(rOooOoO2) < 0) {
                        entry2 = entry3;
                        rOooOoO = rOooOoO2;
                    }
                } while (it.hasNext());
            }
            entry = entry2;
        } else {
            entry = null;
        }
        return entry;
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <K, V, R extends Comparable<? super R>> Map.Entry<K, V> o00000oO(Map<? extends K, ? extends V> map, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        Map.Entry<K, V> entry;
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<K, V> entry2 = (Object) it.next();
            if (it.hasNext()) {
                R rOooOoO = interfaceC4234oo0OO00.OooOoO(entry2);
                do {
                    Map.Entry<K, V> entry3 = (Object) it.next();
                    R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(entry3);
                    if (rOooOoO.compareTo(rOooOoO2) > 0) {
                        entry2 = entry3;
                        rOooOoO = rOooOoO2;
                    }
                } while (it.hasNext());
            }
            entry = entry2;
        } else {
            entry = null;
        }
        return entry;
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Map.Entry o00000oo(Map map, Comparator comparator) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return (Map.Entry) C3124o0ooooo0.o00Ooo0o(map.entrySet(), comparator);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @InterfaceC4629ooOoO0
    public static final /* synthetic */ <K, V> Map.Entry<K, V> o0000Ooo(Map<? extends K, ? extends V> map, Comparator<? super Map.Entry<? extends K, ? extends V>> comparator) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return (Map.Entry) C3124o0ooooo0.o00Oo0oO(map.entrySet(), comparator);
    }
}
