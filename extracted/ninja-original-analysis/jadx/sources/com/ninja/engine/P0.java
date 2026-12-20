package com.ninja.engine;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\n_Maps.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,594:1\n96#1,5:595\n111#1,5:600\n152#1,3:605\n143#1:608\n215#1:609\n216#1:611\n144#1:612\n215#1:613\n216#1:615\n1#2:610\n1#2:614\n1940#3,14:616\n1963#3,14:630\n2310#3,14:644\n2333#3,14:658\n1864#3,3:672\n*S KotlinDebug\n*F\n+ 1 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n76#1:595,5\n89#1:600,5\n125#1:605,3\n135#1:608\n135#1:609\n135#1:611\n135#1:612\n143#1:613\n143#1:615\n135#1:610\n230#1:616,14\n241#1:630,14\n390#1:644,14\n401#1:658,14\n574#1:672,3\n*E\n"})
public class P0 extends N0 {
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <K, V> Double o000(Map<? extends K, ? extends V> map, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO((Object) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO((Object) it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    public static final <K, V> boolean o0000(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        if (map.isEmpty()) {
            return true;
        }
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (!interfaceC4234oo0OO00.OooOoO(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC4629ooOoO0
    public static final <K, V, R> R o0000O(Map<? extends K, ? extends V> map, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        R rOooOoO;
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
            if (rOooOoO != null) {
                if (rOooOoO != null) {
                    return rOooOoO;
                }
                throw new NoSuchElementException("No element of the map was transformed to a non-null value.");
            }
        }
        rOooOoO = null;
        if (rOooOoO != null) {
            return rOooOoO;
        }
        throw new NoSuchElementException("No element of the map was transformed to a non-null value.");
    }

    @InterfaceC1993ka
    public static final <K, V> InterfaceC1367bq<Map.Entry<K, V>> o0000O0(@InterfaceC1993ka Map<? extends K, ? extends V> map) {
        C4897ooooo0.OooOOOo(map, "<this>");
        return C3124o0ooooo0.o000O0o0(map.entrySet());
    }

    public static final <K, V> boolean o0000O00(@InterfaceC1993ka Map<? extends K, ? extends V> map) {
        C4897ooooo0.OooOOOo(map, "<this>");
        return !map.isEmpty();
    }

    @InterfaceC4629ooOoO0
    public static final <K, V> int o0000O0O(Map<? extends K, ? extends V> map) {
        C4897ooooo0.OooOOOo(map, "<this>");
        return map.size();
    }

    @InterfaceC1993ka
    public static final <K, V, R> List<R> o0000OO(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            C3115o0oooo.oo000o(arrayList, interfaceC4234oo0OO00.OooOoO(it.next()));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC4629ooOoO0
    public static final <K, V, R> R o0000OO0(Map<? extends K, ? extends V> map, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
            if (rOooOoO != null) {
                return rOooOoO;
            }
        }
        return null;
    }

    @InterfaceC4821oooOooO0(name = "flatMapSequence")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    public static final <K, V, R> List<R> o0000OOO(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends InterfaceC1367bq<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            C3115o0oooo.o00ooo(arrayList, interfaceC4234oo0OO00.OooOoO(it.next()));
        }
        return arrayList;
    }

    @InterfaceC4821oooOooO0(name = "flatMapSequenceTo")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    public static final <K, V, R, C extends Collection<? super R>> C o0000OOo(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends InterfaceC1367bq<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            C3115o0oooo.o00ooo(c, interfaceC4234oo0OO00.OooOoO(it.next()));
        }
        return c;
    }

    @InterfaceC4467ooO0o000
    public static final <K, V> void o0000Oo(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            interfaceC4234oo0OO00.OooOoO(it.next());
        }
    }

    @InterfaceC1993ka
    public static final <K, V, R, C extends Collection<? super R>> C o0000Oo0(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            C3115o0oooo.oo000o(c, interfaceC4234oo0OO00.OooOoO(it.next()));
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <K, V, R> List<R> o0000OoO(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(interfaceC4234oo0OO00.OooOoO(it.next()));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <K, V, R extends Comparable<? super R>> Map.Entry<K, V> o0000o(Map<? extends K, ? extends V> map, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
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

    @InterfaceC1993ka
    public static final <K, V, R> List<R> o0000o0(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
            if (rOooOoO != null) {
                arrayList.add(rOooOoO);
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <K, V, R, C extends Collection<? super R>> C o0000o0O(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
            if (rOooOoO != null) {
                c.add(rOooOoO);
            }
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <K, V, R, C extends Collection<? super R>> C o0000o0o(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            c.add(interfaceC4234oo0OO00.OooOoO(it.next()));
        }
        return c;
    }

    @InterfaceC4629ooOoO0
    public static final <K, V> Iterable<Map.Entry<K, V>> o0000oO(Map<? extends K, ? extends V> map) {
        C4897ooooo0.OooOOOo(map, "<this>");
        return map.entrySet();
    }

    @InterfaceC4821oooOooO0(name = "maxByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4629ooOoO0
    public static final <K, V, R extends Comparable<? super R>> Map.Entry<K, V> o0000oO0(Map<? extends K, ? extends V> map, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Map.Entry<K, V> entry = (Object) it.next();
        if (it.hasNext()) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(entry);
            do {
                Map.Entry<K, V> entry2 = (Object) it.next();
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(entry2);
                if (rOooOoO.compareTo(rOooOoO2) < 0) {
                    entry = entry2;
                    rOooOoO = rOooOoO2;
                }
            } while (it.hasNext());
        }
        return entry;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <K, V> double o0000oOO(Map<? extends K, ? extends V> map, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO((Object) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO((Object) it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <K, V> float o0000oOo(Map<? extends K, ? extends V> map, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO((Object) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO((Object) it.next()).floatValue());
        }
        return fFloatValue;
    }

    public static final <K, V> boolean o0000oo(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        if (map.isEmpty()) {
            return false;
        }
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (interfaceC4234oo0OO00.OooOoO(it.next()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <K, V, R extends Comparable<? super R>> R o0000oo0(Map<? extends K, ? extends V> map, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO((Object) it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO((Object) it.next());
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <K, V, R extends Comparable<? super R>> R o0000ooO(Map<? extends K, ? extends V> map, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO((Object) it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO((Object) it.next());
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <K, V> Map.Entry<K, V> o000O(Map<? extends K, ? extends V> map, Comparator<? super Map.Entry<? extends K, ? extends V>> comparator) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return (Map.Entry) C3124o0ooooo0.o00Ooo0o(map.entrySet(), comparator);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <K, V> float o000O0(Map<? extends K, ? extends V> map, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO((Object) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO((Object) it.next()).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC4821oooOooO0(name = "minByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4629ooOoO0
    public static final <K, V, R extends Comparable<? super R>> Map.Entry<K, V> o000O00(Map<? extends K, ? extends V> map, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Map.Entry<K, V> entry = (Object) it.next();
        if (it.hasNext()) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(entry);
            do {
                Map.Entry<K, V> entry2 = (Object) it.next();
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(entry2);
                if (rOooOoO.compareTo(rOooOoO2) > 0) {
                    entry = entry2;
                    rOooOoO = rOooOoO2;
                }
            } while (it.hasNext());
        }
        return entry;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <K, V> Float o000O000(Map<? extends K, ? extends V> map, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO((Object) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO((Object) it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <K, V> double o000O00O(Map<? extends K, ? extends V> map, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO((Object) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO((Object) it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "maxWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4629ooOoO0
    public static final <K, V> Map.Entry<K, V> o000O0O(Map<? extends K, ? extends V> map, Comparator<? super Map.Entry<? extends K, ? extends V>> comparator) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return (Map.Entry) C3124o0ooooo0.o00Oo0oo(map.entrySet(), comparator);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <K, V> Double o000O0O0(Map<? extends K, ? extends V> map, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO((Object) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO((Object) it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <K, V, R extends Comparable<? super R>> R o000O0Oo(Map<? extends K, ? extends V> map, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO((Object) it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO((Object) it.next());
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <K, V, R> R o000O0o(Map<? extends K, ? extends V> map, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO((Object) it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO((Object) it.next());
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = (Object) rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <K, V> Float o000O0o0(Map<? extends K, ? extends V> map, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO((Object) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO((Object) it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <K, V, R> R o000O0oO(Map<? extends K, ? extends V> map, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO((Object) it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO((Object) it.next());
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <K, V, R> R o000O0oo(Map<? extends K, ? extends V> map, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO((Object) it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO((Object) it.next());
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = (Object) rOooOoO2;
            }
        }
        return rOooOoO;
    }

    public static final <K, V> int o000OO(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int i = 0;
        if (map.isEmpty()) {
            return 0;
        }
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (interfaceC4234oo0OO00.OooOoO(it.next()).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    @InterfaceC4821oooOooO0(name = "minWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4629ooOoO0
    public static final <K, V> Map.Entry<K, V> o000OO00(Map<? extends K, ? extends V> map, Comparator<? super Map.Entry<? extends K, ? extends V>> comparator) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return (Map.Entry) C3124o0ooooo0.o00OooO0(map.entrySet(), comparator);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <K, V, R extends Comparable<? super R>> R o000OO0O(Map<? extends K, ? extends V> map, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO((Object) it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO((Object) it.next());
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    public static final <K, V> boolean o000OO0o(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        if (map.isEmpty()) {
            return true;
        }
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (interfaceC4234oo0OO00.OooOoO(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <K, V, M extends Map<? extends K, ? extends V>> M o000OOO(@InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(m, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        Iterator<Map.Entry<K, V>> it = m.entrySet().iterator();
        while (it.hasNext()) {
            interfaceC4234oo0OO00.OooOoO(it.next());
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <K, V, M extends Map<? extends K, ? extends V>> M o000OOo0(@InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Map.Entry<? extends K, ? extends V>, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(m, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        Iterator<T> it = m.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            android.R.color colorVar = (Object) it.next();
            int i2 = i + 1;
            if (i < 0) {
                C3114o0oooOoO.OoooOoO();
            }
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), colorVar);
            i = i2;
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, V> List<C1996kd<K, V>> o000OOoO(@InterfaceC1993ka Map<? extends K, ? extends V> map) {
        C4897ooooo0.OooOOOo(map, "<this>");
        if (map.size() == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return C3114o0oooOoO.Oooo00o();
        }
        Map.Entry<? extends K, ? extends V> next = it.next();
        if (!it.hasNext()) {
            return C3112o0oooOo.OooOO0O(new C1996kd(next.getKey(), next.getValue()));
        }
        ArrayList arrayList = new ArrayList(map.size());
        arrayList.add(new C1996kd(next.getKey(), next.getValue()));
        do {
            Map.Entry<? extends K, ? extends V> next2 = it.next();
            arrayList.add(new C1996kd(next2.getKey(), next2.getValue()));
        } while (it.hasNext());
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <K, V, R extends Comparable<? super R>> Map.Entry<K, V> o000Oo0(Map<? extends K, ? extends V> map, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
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

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <K, V, R> R o000OoO(Map<? extends K, ? extends V> map, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO((Object) it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO((Object) it.next());
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <K, V> Map.Entry<K, V> o000Ooo(Map<? extends K, ? extends V> map, Comparator<? super Map.Entry<? extends K, ? extends V>> comparator) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return (Map.Entry) C3124o0ooooo0.o00Oo0oO(map.entrySet(), comparator);
    }

    public static final <K, V> boolean o0OoO0o(@InterfaceC1993ka Map<? extends K, ? extends V> map) {
        C4897ooooo0.OooOOOo(map, "<this>");
        return map.isEmpty();
    }
}
