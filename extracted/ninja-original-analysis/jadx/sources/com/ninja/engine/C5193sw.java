package com.ninja.engine;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.sw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\n_Strings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,2486:1\n126#1,2:2487\n214#1,5:2489\n502#1,5:2495\n502#1,5:2500\n462#1:2505\n1183#1,2:2506\n463#1,2:2508\n1185#1:2510\n465#1:2511\n462#1:2512\n1183#1,2:2513\n463#1,2:2515\n1185#1:2517\n465#1:2518\n1183#1,3:2519\n492#1,2:2522\n492#1,2:2524\n750#1,4:2526\n719#1,4:2530\n735#1,4:2534\n782#1,4:2538\n882#1,5:2542\n923#1,3:2547\n926#1,3:2557\n941#1,3:2560\n944#1,3:2570\n1041#1,3:2587\n1011#1,4:2590\n1000#1:2594\n1183#1,2:2595\n1185#1:2598\n1001#1:2599\n1183#1,3:2600\n1032#1:2603\n1174#1:2604\n1175#1:2606\n1033#1:2607\n1174#1,2:2608\n1183#1,3:2610\n1982#1,2:2613\n1984#1,6:2616\n2006#1,2:2622\n2008#1,6:2625\n2431#1,6:2631\n2461#1,7:2637\n1#2:2494\n1#2:2597\n1#2:2605\n1#2:2615\n1#2:2624\n372#3,7:2550\n372#3,7:2563\n372#3,7:2573\n372#3,7:2580\n*S KotlinDebug\n*F\n+ 1 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n52#1:2487,2\n62#1:2489,5\n420#1:2495,5\n429#1:2500,5\n440#1:2505\n440#1:2506,2\n440#1:2508,2\n440#1:2510\n440#1:2511\n451#1:2512\n451#1:2513,2\n451#1:2515,2\n451#1:2517\n451#1:2518\n462#1:2519,3\n474#1:2522,2\n483#1:2524,2\n677#1:2526,4\n692#1:2530,4\n706#1:2534,4\n769#1:2538,4\n842#1:2542,5\n898#1:2547,3\n898#1:2557,3\n911#1:2560,3\n911#1:2570,3\n970#1:2587,3\n980#1:2590,4\n990#1:2594\n990#1:2595,2\n990#1:2598\n990#1:2599\n1000#1:2600,3\n1024#1:2603\n1024#1:2604\n1024#1:2606\n1024#1:2607\n1032#1:2608,2\n1786#1:2610,3\n2077#1:2613,2\n2077#1:2616,6\n2095#1:2622,2\n2095#1:2625,6\n2420#1:2631,6\n2448#1:2637,7\n990#1:2597\n1024#1:2605\n2077#1:2615\n2095#1:2624\n898#1:2550,7\n911#1:2563,7\n925#1:2573,7\n943#1:2580,7\n*E\n"})
public class C5193sw extends C5134rw {

    /* JADX INFO: renamed from: com.ninja.engine.sw$OooO00o */
    @InterfaceC1585eu({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,70:1\n2475#2:71\n*E\n"})
    public static final class OooO00o implements Iterable<Character>, InterfaceC4855oooo0o0o {
        public final /* synthetic */ CharSequence OooOOoo;

        public OooO00o(CharSequence charSequence) {
            this.OooOOoo = charSequence;
        }

        @Override // java.lang.Iterable
        @InterfaceC1993ka
        public Iterator<Character> iterator() {
            return C5051qw.o00OOO0O(this.OooOOoo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.sw$OooO0O0 */
    @InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,680:1\n2483#2:681\n*E\n"})
    public static final class OooO0O0 implements InterfaceC1367bq<Character> {
        public final /* synthetic */ CharSequence OooO00o;

        public OooO0O0(CharSequence charSequence) {
            this.OooO00o = charSequence;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<Character> iterator() {
            return C5051qw.o00OOO0O(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.sw$OooO0OO */
    public static final class OooO0OO extends O000OO0O implements InterfaceC4234oo0OO00<CharSequence, String> {
        public static final OooO0OO OooOo00 = new OooO0OO();

        public OooO0OO() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final String OooOoO(@InterfaceC1993ka CharSequence charSequence) {
            C4897ooooo0.OooOOOo(charSequence, "it");
            return charSequence.toString();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [K] */
    /* JADX INFO: renamed from: com.ninja.engine.sw$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\n_Strings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Strings.kt\nkotlin/text/StringsKt___StringsKt$groupingBy$1\n*L\n1#1,2486:1\n*E\n"})
    public static final class C5194OooO0Oo<K> implements InterfaceC4380oo0ooOOO<Character, K> {
        public final /* synthetic */ CharSequence OooO00o;
        public final /* synthetic */ InterfaceC4234oo0OO00<Character, K> OooO0O0;

        /* JADX WARN: Multi-variable type inference failed */
        public C5194OooO0Oo(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, ? extends K> interfaceC4234oo0OO00) {
            this.OooO00o = charSequence;
            this.OooO0O0 = interfaceC4234oo0OO00;
        }

        @Override // com.ninja.engine.InterfaceC4380oo0ooOOO
        public /* bridge */ /* synthetic */ Object OooO00o(Character ch) {
            return OooO0OO(ch.charValue());
        }

        @Override // com.ninja.engine.InterfaceC4380oo0ooOOO
        @InterfaceC1993ka
        public Iterator<Character> OooO0O0() {
            return C5051qw.o00OOO0O(this.OooO00o);
        }

        public K OooO0OO(char c) {
            return this.OooO0O0.OooOoO(Character.valueOf(c));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.sw$OooO0o */
    public static final class OooO0o extends O000OO0O implements InterfaceC4234oo0OO00<CharSequence, String> {
        public static final OooO0o OooOo00 = new OooO0o();

        public OooO0o() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final String OooOoO(@InterfaceC1993ka CharSequence charSequence) {
            C4897ooooo0.OooOOOo(charSequence, "it");
            return charSequence.toString();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.sw$OooO0o0, reason: case insensitive filesystem */
    public static final class C5195OooO0o0 extends O000OO0O implements InterfaceC4234oo0OO00<CharSequence, String> {
        public static final C5195OooO0o0 OooOo00 = new C5195OooO0o0();

        public C5195OooO0o0() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final String OooOoO(@InterfaceC1993ka CharSequence charSequence) {
            C4897ooooo0.OooOOOo(charSequence, "it");
            return charSequence.toString();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.sw$OooO0oO, reason: case insensitive filesystem */
    public static final class C5196OooO0oO<R> extends O000OO0O implements InterfaceC4234oo0OO00<Integer, R> {
        public final /* synthetic */ CharSequence OooOo0;
        public final /* synthetic */ int OooOo00;
        public final /* synthetic */ InterfaceC4234oo0OO00<CharSequence, R> OooOo0O;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C5196OooO0oO(int i, CharSequence charSequence, InterfaceC4234oo0OO00<? super CharSequence, ? extends R> interfaceC4234oo0OO00) {
            super(1);
            this.OooOo00 = i;
            this.OooOo0 = charSequence;
            this.OooOo0O = interfaceC4234oo0OO00;
        }

        public final R OooO0OO(int i) {
            int length = this.OooOo00 + i;
            if (length < 0 || length > this.OooOo0.length()) {
                length = this.OooOo0.length();
            }
            return this.OooOo0O.OooOoO(this.OooOo0.subSequence(i, length));
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ Object OooOoO(Integer num) {
            return OooO0OO(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.sw$OooO0oo, reason: case insensitive filesystem */
    public static final class C5197OooO0oo extends O000OO0O implements InterfaceC4236oo0OO00o<Iterator<? extends Character>> {
        public final /* synthetic */ CharSequence OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5197OooO0oo(CharSequence charSequence) {
            super(0);
            this.OooOo00 = charSequence;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Iterator<Character> OooOO0O() {
            return C5051qw.o00OOO0O(this.OooOo00);
        }
    }

    @InterfaceC1993ka
    public static final <K, M extends Map<? super K, ? super Character>> M o0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            m.put(interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt)), Character.valueOf(cCharAt));
        }
        return m;
    }

    public static final boolean o00ooo0o(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int i = 0; i < charSequence.length(); i++) {
            if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean o00oooO(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return !(charSequence.length() == 0);
    }

    public static final boolean o00oooOO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int i = 0; i < charSequence.length(); i++) {
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1993ka
    public static final Iterable<Character> o00oooOo(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return ((charSequence instanceof String) && charSequence.length() == 0) ? C3114o0oooOoO.Oooo00o() : new OooO00o(charSequence);
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00oooo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(charSequence.length()), 16));
        for (int i = 0; i < charSequence.length(); i++) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i)));
            linkedHashMap.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final InterfaceC1367bq<Character> o00oooo0(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return ((charSequence instanceof String) && charSequence.length() == 0) ? C1775hq.OooO0oO() : new OooO0O0(charSequence);
    }

    @InterfaceC1993ka
    public static final <K> Map<K, Character> o00ooooO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(charSequence.length()), 16));
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt)), Character.valueOf(cCharAt));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00ooooo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(charSequence.length()), 16));
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt)), interfaceC4234oo0OO01.OooOoO(Character.valueOf(cCharAt)));
        }
        return linkedHashMap;
    }

    @InterfaceC4821oooOooO0(name = "minWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final char o0O(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka Comparator<? super Character> comparator) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        char cCharAt = charSequence.charAt(0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            char cCharAt2 = charSequence.charAt(it.OooO0O0());
            if (comparator.compare(Character.valueOf(cCharAt), Character.valueOf(cCharAt2)) > 0) {
                cCharAt = cCharAt2;
            }
        }
        return cCharAt;
    }

    @InterfaceC1993ka
    public static final CharSequence o0O00(@InterfaceC1993ka CharSequence charSequence, int i) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        if (i >= 0) {
            return o0OOOO00(charSequence, C0555Ek.OooOo0(charSequence.length() - i, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static final <V, M extends Map<? super Character, ? super V>> M o0O000(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            m.put(Character.valueOf(cCharAt), interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt)));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o0O00000(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            m.put(interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt)), interfaceC4234oo0OO01.OooOoO(Character.valueOf(cCharAt)));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o0O0000O(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (int i = 0; i < charSequence.length(); i++) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i)));
            m.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static final <V> Map<Character, V> o0O0000o(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(C0555Ek.OooOoo0(charSequence.length(), 128)), 16));
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            linkedHashMap.put(Character.valueOf(cCharAt), interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt)));
        }
        return linkedHashMap;
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final List<String> o0O000O(@InterfaceC1993ka CharSequence charSequence, int i) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return o0OOOo0o(charSequence, i, i, true);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final InterfaceC1367bq<String> o0O000Oo(@InterfaceC1993ka CharSequence charSequence, int i) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return o0OoOoOO(charSequence, i, OooO0OO.OooOo00);
    }

    public static final int o0O000o(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int i = 0;
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i2))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    @InterfaceC4629ooOoO0
    public static final int o0O000o0(CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return charSequence.length();
    }

    @InterfaceC1993ka
    public static String o0O000oo(@InterfaceC1993ka String str, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        if (i >= 0) {
            String strSubstring = str.substring(C0555Ek.OooOoo0(i, str.length()));
            C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final CharSequence o0O00O(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i))).booleanValue()) {
                return charSequence.subSequence(i, charSequence.length());
            }
        }
        return "";
    }

    @InterfaceC1993ka
    public static String o0O00O0(@InterfaceC1993ka String str, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        if (i >= 0) {
            return o0OOOO0(str, C0555Ek.OooOo0(str.length() - i, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final String o0O00O0o(@InterfaceC1993ka String str, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO00O0oo0 = C5051qw.o00O0oo0(str); -1 < iO00O0oo0; iO00O0oo0--) {
            if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(str.charAt(iO00O0oo0))).booleanValue()) {
                String strSubstring = str.substring(0, iO00O0oo0 + 1);
                C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        return "";
    }

    @InterfaceC1993ka
    public static final String o0O00OO(@InterfaceC1993ka String str, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(str.charAt(i))).booleanValue()) {
                String strSubstring = str.substring(i);
                C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        return "";
    }

    @InterfaceC4629ooOoO0
    public static final char o0O00OOO(CharSequence charSequence, int i, InterfaceC4234oo0OO00<? super Integer, Character> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > C5051qw.o00O0oo0(charSequence)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).charValue() : charSequence.charAt(i);
    }

    @InterfaceC4629ooOoO0
    public static final Character o0O00Oo(CharSequence charSequence, int i) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return o0O0Oo0O(charSequence, i);
    }

    @InterfaceC1993ka
    public static final String o0O00OoO(@InterfaceC1993ka String str, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt)).booleanValue()) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC1993ka
    public static final CharSequence o0O00Ooo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Character, Boolean> interfaceC4244oo0OO0oo) throws IOException {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            char cCharAt = charSequence.charAt(i);
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Character.valueOf(cCharAt)).booleanValue()) {
                sb.append(cCharAt);
            }
            i++;
            i2 = i3;
        }
        return sb;
    }

    @InterfaceC1993ka
    public static final String o0O00o(@InterfaceC1993ka String str, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt)).booleanValue()) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC1993ka
    public static final String o0O00o00(@InterfaceC1993ka String str, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Character, Boolean> interfaceC4244oo0OO0oo) throws IOException {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Character.valueOf(cCharAt)).booleanValue()) {
                sb.append(cCharAt);
            }
            i++;
            i2 = i3;
        }
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC1993ka
    public static final <C extends Appendable> C o0O00o0O(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Character, Boolean> interfaceC4244oo0OO0oo) throws IOException {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            char cCharAt = charSequence.charAt(i);
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Character.valueOf(cCharAt)).booleanValue()) {
                c.append(cCharAt);
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    @InterfaceC1993ka
    public static final CharSequence o0O00o0o(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt)).booleanValue()) {
                sb.append(cCharAt);
            }
        }
        return sb;
    }

    @InterfaceC1993ka
    public static final <C extends Appendable> C o0O00oO0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt)).booleanValue()) {
                c.append(cCharAt);
            }
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <C extends Appendable> C o0O0O0O(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = charSequence.charAt(i);
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt)).booleanValue()) {
                c.append(cCharAt);
            }
        }
        return c;
    }

    public static final char o0O0O0Oo(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(0);
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC4629ooOoO0
    public static final <R> R o0O0O0o(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        R rOooOoO;
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (int i = 0; i < charSequence.length(); i++) {
            rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i)));
            if (rOooOoO != null) {
                if (rOooOoO != null) {
                    return rOooOoO;
                }
                throw new NoSuchElementException("No element of the char sequence was transformed to a non-null value.");
            }
        }
        rOooOoO = null;
        if (rOooOoO != null) {
            return rOooOoO;
        }
        throw new NoSuchElementException("No element of the char sequence was transformed to a non-null value.");
    }

    public static final char o0O0O0o0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt)).booleanValue()) {
                return cCharAt;
            }
        }
        throw new NoSuchElementException("Char sequence contains no character matching the predicate.");
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC4629ooOoO0
    public static final <R> R o0O0O0oO(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (int i = 0; i < charSequence.length(); i++) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i)));
            if (rOooOoO != null) {
                return rOooOoO;
            }
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Character o0O0O0oo(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(0));
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterableTo")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o0O0OO(CharSequence charSequence, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super Character, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            C3115o0oooo.oo000o(c, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Character.valueOf(charSequence.charAt(i))));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <R> List<R> o0O0OO0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < charSequence.length(); i++) {
            C3115o0oooo.oo000o(arrayList, interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i))));
        }
        return arrayList;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterable")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0O0OO0O(CharSequence charSequence, InterfaceC4244oo0OO0oo<? super Integer, ? super Character, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            C3115o0oooo.oo000o(arrayList, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Character.valueOf(charSequence.charAt(i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    public static final <R> R o0O0OOO(@InterfaceC1993ka CharSequence charSequence, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super Character, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (int i = 0; i < charSequence.length(); i++) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Character.valueOf(charSequence.charAt(i)));
        }
        return r;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C o0O0OOO0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (int i = 0; i < charSequence.length(); i++) {
            C3115o0oooo.oo000o(c, interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i))));
        }
        return c;
    }

    public static final <R> R o0O0OOOo(@InterfaceC1993ka CharSequence charSequence, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Character, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            R r2 = r;
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i2), r2, Character.valueOf(charSequence.charAt(i)));
            i++;
            i2++;
        }
        return r;
    }

    public static final <R> R o0O0OOo(@InterfaceC1993ka CharSequence charSequence, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Character, ? super R, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (int iO00O0oo0 = C5051qw.o00O0oo0(charSequence); iO00O0oo0 >= 0; iO00O0oo0--) {
            r = interfaceC4244oo0OO0oo.Ooooo00(Character.valueOf(charSequence.charAt(iO00O0oo0)), r);
        }
        return r;
    }

    public static final <R> R o0O0OOoO(@InterfaceC1993ka CharSequence charSequence, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Character, ? super R, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        for (int iO00O0oo0 = C5051qw.o00O0oo0(charSequence); iO00O0oo0 >= 0; iO00O0oo0--) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iO00O0oo0), Character.valueOf(charSequence.charAt(iO00O0oo0)), r);
        }
        return r;
    }

    public static final void o0O0OOoo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        for (int i = 0; i < charSequence.length(); i++) {
            interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i)));
        }
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, List<V>> o0O0Oo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt));
            List<V> arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            arrayList.add(interfaceC4234oo0OO01.OooOoO(Character.valueOf(cCharAt)));
        }
        return linkedHashMap;
    }

    @InterfaceC4629ooOoO0
    public static final char o0O0Oo0(CharSequence charSequence, int i, InterfaceC4234oo0OO00<? super Integer, Character> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > C5051qw.o00O0oo0(charSequence)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).charValue() : charSequence.charAt(i);
    }

    @InterfaceC0687Ja
    public static final Character o0O0Oo0O(@InterfaceC1993ka CharSequence charSequence, int i) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        if (i < 0 || i > C5051qw.o00O0oo0(charSequence)) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(i));
    }

    @InterfaceC1993ka
    public static final <K> Map<K, List<Character>> o0O0Oo0o(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt));
            Object arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(Character.valueOf(cCharAt));
        }
        return linkedHashMap;
    }

    public static final int o0O0OoO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i))).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, List<V>>> M o0O0OoO0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(interfaceC4234oo0OO01.OooOoO(Character.valueOf(cCharAt)));
        }
        return m;
    }

    public static final int o0O0OoOo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = charSequence.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(length))).booleanValue()) {
                    return length;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return -1;
    }

    public static final char o0O0Ooo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = charSequence.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                char cCharAt = charSequence.charAt(length);
                if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt)).booleanValue()) {
                    return cCharAt;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        throw new NoSuchElementException("Char sequence contains no character matching the predicate.");
    }

    public static char o0O0Ooo0(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(C5051qw.o00O0oo0(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    @InterfaceC0687Ja
    public static final Character o0O0OooO(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(charSequence.length() - 1));
    }

    @InterfaceC1993ka
    public static final <K, M extends Map<? super K, List<Character>>> M o0O0Oooo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(Character.valueOf(cCharAt));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C o0O0o0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Character, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            int i3 = i2 + 1;
            R rOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Character.valueOf(charSequence.charAt(i)));
            if (rOoooo00 != null) {
                c.add(rOoooo00);
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <R> List<R> o0O0o00(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList(charSequence.length());
        for (int i = 0; i < charSequence.length(); i++) {
            arrayList.add(interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i))));
        }
        return arrayList;
    }

    @InterfaceC0687Ja
    public static final Character o0O0o000(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = charSequence.length() - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i = length - 1;
            char cCharAt = charSequence.charAt(length);
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt)).booleanValue()) {
                return Character.valueOf(cCharAt);
            }
            if (i < 0) {
                return null;
            }
            length = i;
        }
    }

    @InterfaceC1993ka
    public static final <R> List<R> o0O0o00O(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Character, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList(charSequence.length());
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Character.valueOf(charSequence.charAt(i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<R> o0O0o00o(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Character, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            int i3 = i2 + 1;
            R rOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Character.valueOf(charSequence.charAt(i)));
            if (rOoooo00 != null) {
                arrayList.add(rOoooo00);
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C o0O0o0O(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Character, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            c.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Character.valueOf(charSequence.charAt(i))));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <R> List<R> o0O0o0OO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < charSequence.length(); i++) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i)));
            if (rOooOoO != null) {
                arrayList.add(rOooOoO);
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C o0O0o0Oo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (int i = 0; i < charSequence.length(); i++) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i)));
            if (rOooOoO != null) {
                c.add(rOooOoO);
            }
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <R extends Comparable<? super R>> Character o0O0o0o(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int iO00O0oo0 = C5051qw.o00O0oo0(charSequence);
        if (iO00O0oo0 == 0) {
            return Character.valueOf(cCharAt);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO00O0oo0).iterator();
        while (it.hasNext()) {
            char cCharAt2 = charSequence.charAt(it.OooO0O0());
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                cCharAt = cCharAt2;
                rOooOoO = rOooOoO2;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C o0O0o0o0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (int i = 0; i < charSequence.length(); i++) {
            c.add(interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i))));
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double o0O0o0oO(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(0))).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(it.OooO0O0()))).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final float o0O0o0oo(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(0))).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(it.OooO0O0()))).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R o0O0oO(CharSequence charSequence, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(it.OooO0O0())));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Double o0O0oO0(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(0))).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(it.OooO0O0()))).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Float o0O0oO0O(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(0))).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(it.OooO0O0()))).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R o0O0oO0o(CharSequence charSequence, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(it.OooO0O0())));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final char o0O0oOO(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        char cCharAt = charSequence.charAt(0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            char cCharAt2 = charSequence.charAt(it.OooO0O0());
            if (C4897ooooo0.OooOo00(cCharAt, cCharAt2) < 0) {
                cCharAt = cCharAt2;
            }
        }
        return cCharAt;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Character o0O0oOO0(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            char cCharAt2 = charSequence.charAt(it.OooO0O0());
            if (C4897ooooo0.OooOo00(cCharAt, cCharAt2) < 0) {
                cCharAt = cCharAt2;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @InterfaceC4821oooOooO0(name = "maxWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final char o0O0oOOO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka Comparator<? super Character> comparator) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        char cCharAt = charSequence.charAt(0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            char cCharAt2 = charSequence.charAt(it.OooO0O0());
            if (comparator.compare(Character.valueOf(cCharAt), Character.valueOf(cCharAt2)) < 0) {
                cCharAt = cCharAt2;
            }
        }
        return cCharAt;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double o0O0oOo(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(0))).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(it.OooO0O0()))).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <R extends Comparable<? super R>> Character o0O0oOo0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int iO00O0oo0 = C5051qw.o00O0oo0(charSequence);
        if (iO00O0oo0 == 0) {
            return Character.valueOf(cCharAt);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO00O0oo0).iterator();
        while (it.hasNext()) {
            char cCharAt2 = charSequence.charAt(it.OooO0O0());
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                cCharAt = cCharAt2;
                rOooOoO = rOooOoO2;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final float o0O0oOoO(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(0))).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(it.OooO0O0()))).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R o0O0oOoo(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(it.OooO0O0())));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Double o0O0oo(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(0))).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(it.OooO0O0()))).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R o0O0oo0(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(it.OooO0O0())));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Character o0O0oo00(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka Comparator<? super Character> comparator) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            char cCharAt2 = charSequence.charAt(it.OooO0O0());
            if (comparator.compare(Character.valueOf(cCharAt), Character.valueOf(cCharAt2)) < 0) {
                cCharAt = cCharAt2;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R o0O0oo0O(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(it.OooO0O0())));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC4629ooOoO0
    public static final Character o0O0oo0o(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = charSequence.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                char cCharAt = charSequence.charAt(length);
                if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt)).booleanValue()) {
                    return Character.valueOf(cCharAt);
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Float o0O0ooO0(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(0))).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(it.OooO0O0()))).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R o0O0ooOO(CharSequence charSequence, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(it.OooO0O0())));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Character o0O0ooo(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            char cCharAt2 = charSequence.charAt(it.OooO0O0());
            if (C4897ooooo0.OooOo00(cCharAt, cCharAt2) > 0) {
                cCharAt = cCharAt2;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R o0O0ooo0(CharSequence charSequence, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(it.OooO0O0())));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final char o0O0oooO(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        char cCharAt = charSequence.charAt(0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            char cCharAt2 = charSequence.charAt(it.OooO0O0());
            if (C4897ooooo0.OooOo00(cCharAt, cCharAt2) > 0) {
                cCharAt = cCharAt2;
            }
        }
        return cCharAt;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Character o0O0oooo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka Comparator<? super Character> comparator) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            char cCharAt2 = charSequence.charAt(it.OooO0O0());
            if (comparator.compare(Character.valueOf(cCharAt), Character.valueOf(cCharAt2)) > 0) {
                cCharAt = cCharAt2;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @InterfaceC0687Ja
    public static final Character o0OO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Character chValueOf = null;
        boolean z = false;
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt)).booleanValue()) {
                if (z) {
                    return null;
                }
                chValueOf = Character.valueOf(cCharAt);
                z = true;
            }
        }
        if (z) {
            return chValueOf;
        }
        return null;
    }

    public static final char o0OO0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Character, ? super Character, Character> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (charSequence.length() == 0) {
            throw new UnsupportedOperationException("Empty char sequence can't be reduced.");
        }
        char cCharAt = charSequence.charAt(0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            cCharAt = interfaceC4244oo0OO0oo.Ooooo00(Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(it.OooO0O0()))).charValue();
        }
        return cCharAt;
    }

    public static final boolean o0OO000(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return charSequence.length() == 0;
    }

    public static final boolean o0OO000o(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int i = 0; i < charSequence.length(); i++) {
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC1993ka
    public static final C1996kd<CharSequence, CharSequence> o0OO00OO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt)).booleanValue()) {
                sb.append(cCharAt);
            } else {
                sb2.append(cCharAt);
            }
        }
        return new C1996kd<>(sb, sb2);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final char o0OO00Oo(CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return o0OO00o0(charSequence, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Character o0OO00o(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(abstractC5369vk.OooOOO0(charSequence.length())));
    }

    @InterfaceC5048qt(version = "1.3")
    public static final char o0OO00o0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (charSequence.length() != 0) {
            return charSequence.charAt(abstractC5369vk.OooOOO0(charSequence.length()));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    @InterfaceC1993ka
    public static final C1996kd<String, String> o0OO00oo(@InterfaceC1993ka String str, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt)).booleanValue()) {
                sb.append(cCharAt);
            } else {
                sb2.append(cCharAt);
            }
        }
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        String string2 = sb2.toString();
        C4897ooooo0.OooOOOO(string2, "toString(...)");
        return new C1996kd<>(string, string2);
    }

    public static final char o0OO0O0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Character, ? super Character, Character> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (charSequence.length() == 0) {
            throw new UnsupportedOperationException("Empty char sequence can't be reduced.");
        }
        char cCharAt = charSequence.charAt(0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            cCharAt = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(iOooO0O0))).charValue();
        }
        return cCharAt;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Character o0OO0O0O(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Character, ? super Character, Character> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            cCharAt = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(iOooO0O0))).charValue();
        }
        return Character.valueOf(cCharAt);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Character o0OO0OoO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Character, ? super Character, Character> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            cCharAt = interfaceC4244oo0OO0oo.Ooooo00(Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(it.OooO0O0()))).charValue();
        }
        return Character.valueOf(cCharAt);
    }

    public static final char o0OO0Ooo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Character, ? super Character, Character> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO00O0oo0 = C5051qw.o00O0oo0(charSequence);
        if (iO00O0oo0 < 0) {
            throw new UnsupportedOperationException("Empty char sequence can't be reduced.");
        }
        char cCharAt = charSequence.charAt(iO00O0oo0);
        for (int i = iO00O0oo0 - 1; i >= 0; i--) {
            cCharAt = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Character.valueOf(charSequence.charAt(i)), Character.valueOf(cCharAt)).charValue();
        }
        return cCharAt;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <R> List<R> o0OO0o(@InterfaceC1993ka CharSequence charSequence, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super Character, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (charSequence.length() == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(charSequence.length() + 1);
        arrayList.add(r);
        for (int i = 0; i < charSequence.length(); i++) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Character.valueOf(charSequence.charAt(i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Character o0OO0o0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Character, ? super Character, Character> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO00O0oo0 = C5051qw.o00O0oo0(charSequence);
        if (iO00O0oo0 < 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(iO00O0oo0);
        for (int i = iO00O0oo0 - 1; i >= 0; i--) {
            cCharAt = interfaceC4244oo0OO0oo.Ooooo00(Character.valueOf(charSequence.charAt(i)), Character.valueOf(cCharAt)).charValue();
        }
        return Character.valueOf(cCharAt);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Character o0OO0o00(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Character, ? super Character, Character> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO00O0oo0 = C5051qw.o00O0oo0(charSequence);
        if (iO00O0oo0 < 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(iO00O0oo0);
        for (int i = iO00O0oo0 - 1; i >= 0; i--) {
            cCharAt = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Character.valueOf(charSequence.charAt(i)), Character.valueOf(cCharAt)).charValue();
        }
        return Character.valueOf(cCharAt);
    }

    @InterfaceC1993ka
    public static final CharSequence o0OO0o0O(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        StringBuilder sbReverse = new StringBuilder(charSequence).reverse();
        C4897ooooo0.OooOOOO(sbReverse, "reverse(...)");
        return sbReverse;
    }

    @InterfaceC4629ooOoO0
    public static final String o0OO0o0o(String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return o0OO0o0O(str).toString();
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final List<Character> o0OO0oO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Character, ? super Character, Character> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (charSequence.length() == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        char cCharAt = charSequence.charAt(0);
        ArrayList arrayList = new ArrayList(charSequence.length());
        arrayList.add(Character.valueOf(cCharAt));
        int length = charSequence.length();
        int i = 1;
        while (i < length) {
            Character chOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i)));
            char cCharValue = chOoooo00.charValue();
            arrayList.add(chOoooo00);
            i++;
            cCharAt = cCharValue;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <R> List<R> o0OO0oO0(@InterfaceC1993ka CharSequence charSequence, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Character, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (charSequence.length() == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(charSequence.length() + 1);
        arrayList.add(r);
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, Character.valueOf(charSequence.charAt(i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final List<Character> o0OO0oOO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Character, ? super Character, Character> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (charSequence.length() == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        char cCharAt = charSequence.charAt(0);
        ArrayList arrayList = new ArrayList(charSequence.length());
        arrayList.add(Character.valueOf(cCharAt));
        int length = charSequence.length();
        int i = 1;
        while (i < length) {
            Character chOooOo0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i)));
            char cCharValue = chOooOo0o.charValue();
            arrayList.add(chOooOo0o);
            i++;
            cCharAt = cCharValue;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <R> List<R> o0OO0oOo(@InterfaceC1993ka CharSequence charSequence, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Character, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (charSequence.length() == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(charSequence.length() + 1);
        arrayList.add(r);
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, Character.valueOf(charSequence.charAt(i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    public static final char o0OO0oo0(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        int length = charSequence.length();
        if (length == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (length == 1) {
            return charSequence.charAt(0);
        }
        throw new IllegalArgumentException("Char sequence has more than one element.");
    }

    public static final char o0OO0ooO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Character chValueOf = null;
        boolean z = false;
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt)).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Char sequence contains more than one matching element.");
                }
                chValueOf = Character.valueOf(cCharAt);
                z = true;
            }
        }
        if (!z) {
            throw new NoSuchElementException("Char sequence contains no character matching the predicate.");
        }
        C4897ooooo0.OooOOO(chValueOf, "null cannot be cast to non-null type kotlin.Char");
        return chValueOf.charValue();
    }

    @InterfaceC0687Ja
    public static final Character o0OO0ooo(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        if (charSequence.length() == 1) {
            return Character.valueOf(charSequence.charAt(0));
        }
        return null;
    }

    @InterfaceC1993ka
    public static final String o0OOO0(@InterfaceC1993ka String str, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? "" : C5051qw.o00oO00o(str, c4661ooOoOoo);
    }

    @InterfaceC1993ka
    public static final CharSequence o0OOO00(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? "" : C5051qw.o00o(charSequence, c4661ooOoOoo);
    }

    @InterfaceC1993ka
    public static final CharSequence o0OOO00o(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka Iterable<Integer> iterable) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(iterable, "indices");
        int iOoooo00 = C3117o0oooo00.Ooooo00(iterable, 10);
        if (iOoooo00 == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(iOoooo00);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(charSequence.charAt(it.next().intValue()));
        }
        return sb;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final int o0OOO0O(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iIntValue = 0;
        for (int i = 0; i < charSequence.length(); i++) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i))).intValue();
        }
        return iIntValue;
    }

    @InterfaceC4629ooOoO0
    public static final String o0OOO0O0(String str, Iterable<Integer> iterable) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(iterable, "indices");
        return o0OOO00o(str, iterable).toString();
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final double o0OOO0OO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        double dDoubleValue = 0.0d;
        for (int i = 0; i < charSequence.length(); i++) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i))).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfDouble")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double o0OOO0Oo(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        double dDoubleValue = 0.0d;
        for (int i = 0; i < charSequence.length(); i++) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i))).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfInt")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final int o0OOO0o0(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iIntValue = 0;
        for (int i = 0; i < charSequence.length(); i++) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i))).intValue();
        }
        return iIntValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfLong")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final long o0OOO0oO(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, Long> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jLongValue = 0;
        for (int i = 0; i < charSequence.length(); i++) {
            jLongValue += interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i))).longValue();
        }
        return jLongValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUInt")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final int o0OOO0oo(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOO0o = C4948pD.OooOO0o(0);
        for (int i = 0; i < charSequence.length(); i++) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i))).ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC1993ka
    public static final String o0OOOO(@InterfaceC1993ka String str, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        if (i >= 0) {
            int length = str.length();
            String strSubstring = str.substring(length - C0555Ek.OooOoo0(i, length));
            C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final String o0OOOO0(@InterfaceC1993ka String str, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        if (i >= 0) {
            String strSubstring = str.substring(0, C0555Ek.OooOoo0(i, str.length()));
            C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final CharSequence o0OOOO00(@InterfaceC1993ka CharSequence charSequence, int i) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        if (i >= 0) {
            return charSequence.subSequence(0, C0555Ek.OooOoo0(i, charSequence.length()));
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final CharSequence o0OOOO0o(@InterfaceC1993ka CharSequence charSequence, int i) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        if (i >= 0) {
            int length = charSequence.length();
            return charSequence.subSequence(length - C0555Ek.OooOoo0(i, length), length);
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final String o0OOOOO(@InterfaceC1993ka String str, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO00O0oo0 = C5051qw.o00O0oo0(str); -1 < iO00O0oo0; iO00O0oo0--) {
            if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(str.charAt(iO00O0oo0))).booleanValue()) {
                String strSubstring = str.substring(iO00O0oo0 + 1);
                C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        return str;
    }

    @InterfaceC1993ka
    public static final CharSequence o0OOOOO0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        int length;
        int i;
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO00O0oo0 = C5051qw.o00O0oo0(charSequence); -1 < iO00O0oo0; iO00O0oo0--) {
            if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(iO00O0oo0))).booleanValue()) {
                i = iO00O0oo0 + 1;
                length = charSequence.length();
                return charSequence.subSequence(i, length);
            }
        }
        length = charSequence.length();
        i = 0;
        return charSequence.subSequence(i, length);
    }

    @InterfaceC1993ka
    public static final CharSequence o0OOOOOO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i))).booleanValue()) {
                return charSequence.subSequence(0, i);
            }
        }
        return charSequence.subSequence(0, charSequence.length());
    }

    @InterfaceC1993ka
    public static final String o0OOOOOo(@InterfaceC1993ka String str, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(str.charAt(i))).booleanValue()) {
                String strSubstring = str.substring(0, i);
                C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        return str;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Character>> C o0OOOOo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka C c) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        for (int i = 0; i < charSequence.length(); i++) {
            c.add(Character.valueOf(charSequence.charAt(i)));
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "sumOfULong")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final long o0OOOOoO(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, C5399wD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jOooOO0o = C5399wD.OooOO0o(0L);
        for (int i = 0; i < charSequence.length(); i++) {
            jOooOO0o = C5399wD.OooOO0o(jOooOO0o + interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i))).ooOO());
        }
        return jOooOO0o;
    }

    @InterfaceC1993ka
    public static final HashSet<Character> o0OOOOoo(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return (HashSet) o0OOOOo(charSequence, new HashSet(L0.OooOO0(C0555Ek.OooOoo0(charSequence.length(), 128))));
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <R> List<R> o0OOOo(@InterfaceC1993ka CharSequence charSequence, int i, int i2, boolean z, @InterfaceC1993ka InterfaceC4234oo0OO00<? super CharSequence, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        C0821Nt.OooO00o(i, i2);
        int length = charSequence.length();
        int i3 = 0;
        ArrayList arrayList = new ArrayList((length / i2) + (length % i2 == 0 ? 0 : 1));
        while (i3 >= 0 && i3 < length) {
            int i4 = i3 + i;
            if (i4 < 0 || i4 > length) {
                if (!z) {
                    break;
                }
                i4 = length;
            }
            arrayList.add(interfaceC4234oo0OO00.OooOoO(charSequence.subSequence(i3, i4)));
            i3 += i2;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Character> o0OOOo0(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return (List) o0OOOOo(charSequence, new ArrayList(charSequence.length()));
    }

    @InterfaceC1993ka
    public static final List<Character> o0OOOo00(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        int length = charSequence.length();
        if (length != 0) {
            return length != 1 ? o0OOOo0(charSequence) : C3112o0oooOo.OooOO0O(Character.valueOf(charSequence.charAt(0)));
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC1993ka
    public static final Set<Character> o0OOOo0O(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        int length = charSequence.length();
        if (length != 0) {
            return length != 1 ? (Set) o0OOOOo(charSequence, new LinkedHashSet(L0.OooOO0(C0555Ek.OooOoo0(charSequence.length(), 128)))) : C5375vq.OooO0o(Character.valueOf(charSequence.charAt(0)));
        }
        return C5433wq.OooOO0O();
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final List<String> o0OOOo0o(@InterfaceC1993ka CharSequence charSequence, int i, int i2, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return o0OOOo(charSequence, i, i2, z, C5195OooO0o0.OooOo00);
    }

    public static /* synthetic */ List o0OOOoO(CharSequence charSequence, int i, int i2, boolean z, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return o0OOOo(charSequence, i, i2, z, interfaceC4234oo0OO00);
    }

    public static /* synthetic */ List o0OOOoO0(CharSequence charSequence, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return o0OOOo0o(charSequence, i, i2, z);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final InterfaceC1367bq<String> o0OOOoOo(@InterfaceC1993ka CharSequence charSequence, int i, int i2, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return o0OOOoo0(charSequence, i, i2, z, OooO0o.OooOo00);
    }

    public static /* synthetic */ InterfaceC1367bq o0OOOoo(CharSequence charSequence, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return o0OOOoOo(charSequence, i, i2, z);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <R> InterfaceC1367bq<R> o0OOOoo0(@InterfaceC1993ka CharSequence charSequence, int i, int i2, boolean z, @InterfaceC1993ka InterfaceC4234oo0OO00<? super CharSequence, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        C0821Nt.OooO00o(i, i2);
        return C1911jq.o0000oOo(C3124o0ooooo0.o000O0o0(C0555Ek.o000O0oO(z ? C5051qw.o00O0oOo(charSequence) : C0555Ek.o000o00o(0, (charSequence.length() - i) + 1), i2)), new C5196OooO0oO(i, charSequence, interfaceC4234oo0OO00));
    }

    public static /* synthetic */ InterfaceC1367bq o0OOOooO(CharSequence charSequence, int i, int i2, boolean z, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return o0OOOoo0(charSequence, i, i2, z, interfaceC4234oo0OO00);
    }

    @InterfaceC1993ka
    public static final Iterable<C4615ooOo0Oo<Character>> o0OOOooo(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return new C4617ooOo0OoO(new C5197OooO0oo(charSequence));
    }

    @InterfaceC1993ka
    public static final <V> List<V> o0OOo00(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Character, ? super Character, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(charSequence2, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(charSequence.length(), charSequence2.length());
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Character.valueOf(charSequence.charAt(i)), Character.valueOf(charSequence2.charAt(i))));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<C1996kd<Character, Character>> o0OOo000(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(charSequence2, "other");
        int iMin = Math.min(charSequence.length(), charSequence2.length());
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(MB.OooO00o(Character.valueOf(charSequence.charAt(i)), Character.valueOf(charSequence2.charAt(i))));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final List<C1996kd<Character, Character>> o0OOo00O(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        int length = charSequence.length() - 1;
        if (length < 1) {
            return C3114o0oooOoO.Oooo00o();
        }
        ArrayList arrayList = new ArrayList(length);
        int i = 0;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            i++;
            arrayList.add(MB.OooO00o(Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i))));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <R> List<R> o0OOo00o(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Character, ? super Character, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = charSequence.length() - 1;
        if (length < 1) {
            return C3114o0oooOoO.Oooo00o();
        }
        ArrayList arrayList = new ArrayList(length);
        int i = 0;
        while (i < length) {
            Character chValueOf = Character.valueOf(charSequence.charAt(i));
            i++;
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(chValueOf, Character.valueOf(charSequence.charAt(i))));
        }
        return arrayList;
    }

    public static final char o0OOooO0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Character, ? super Character, Character> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO00O0oo0 = C5051qw.o00O0oo0(charSequence);
        if (iO00O0oo0 < 0) {
            throw new UnsupportedOperationException("Empty char sequence can't be reduced.");
        }
        char cCharAt = charSequence.charAt(iO00O0oo0);
        for (int i = iO00O0oo0 - 1; i >= 0; i--) {
            cCharAt = interfaceC4244oo0OO0oo.Ooooo00(Character.valueOf(charSequence.charAt(i)), Character.valueOf(cCharAt)).charValue();
        }
        return cCharAt;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <R> List<R> o0OOoooO(@InterfaceC1993ka CharSequence charSequence, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super Character, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (charSequence.length() == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(charSequence.length() + 1);
        arrayList.add(r);
        for (int i = 0; i < charSequence.length(); i++) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Character.valueOf(charSequence.charAt(i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final CharSequence o0OoO00O(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO00O0oo0 = C5051qw.o00O0oo0(charSequence); -1 < iO00O0oo0; iO00O0oo0--) {
            if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(iO00O0oo0))).booleanValue()) {
                return charSequence.subSequence(0, iO00O0oo0 + 1);
            }
        }
        return "";
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final Character o0OoOoO(CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return o0OO00o(charSequence, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <R> InterfaceC1367bq<R> o0OoOoOO(@InterfaceC1993ka CharSequence charSequence, int i, @InterfaceC1993ka InterfaceC4234oo0OO00<? super CharSequence, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        return o0OOOoo0(charSequence, i, i, true, interfaceC4234oo0OO00);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <R> List<R> o0OoOoOo(@InterfaceC1993ka CharSequence charSequence, int i, @InterfaceC1993ka InterfaceC4234oo0OO00<? super CharSequence, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        return o0OOOo(charSequence, i, i, true, interfaceC4234oo0OO00);
    }

    public static final void o0OooO0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Character, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Character.valueOf(charSequence.charAt(i)));
            i++;
            i2++;
        }
    }

    @InterfaceC4629ooOoO0
    public static final Character o0oO0O0o(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt)).booleanValue()) {
                return Character.valueOf(cCharAt);
            }
        }
        return null;
    }

    @InterfaceC1993ka
    public static final CharSequence o0oO0Ooo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        StringBuilder sb = new StringBuilder();
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = charSequence.charAt(i);
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt)).booleanValue()) {
                sb.append(cCharAt);
            }
        }
        return sb;
    }

    @InterfaceC4821oooOooO0(name = "maxByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <R extends Comparable<? super R>> char o0oOo0O0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        char cCharAt = charSequence.charAt(0);
        int iO00O0oo0 = C5051qw.o00O0oo0(charSequence);
        if (iO00O0oo0 == 0) {
            return cCharAt;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO00O0oo0).iterator();
        while (it.hasNext()) {
            char cCharAt2 = charSequence.charAt(it.OooO0O0());
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                cCharAt = cCharAt2;
                rOooOoO = rOooOoO2;
            }
        }
        return cCharAt;
    }

    @InterfaceC0687Ja
    public static final Character o0ooO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt)).booleanValue()) {
                return Character.valueOf(cCharAt);
            }
        }
        return null;
    }

    @InterfaceC1993ka
    public static final CharSequence o0ooOoOO(@InterfaceC1993ka CharSequence charSequence, int i) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        if (i >= 0) {
            return charSequence.subSequence(C0555Ek.OooOoo0(i, charSequence.length()), charSequence.length());
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <K> InterfaceC4380oo0ooOOO<Character, K> oo0OOoo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        return new C5194OooO0Oo(charSequence, interfaceC4234oo0OO00);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <S extends CharSequence> S oo0oO0(@InterfaceC1993ka S s, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(s, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        for (int i = 0; i < s.length(); i++) {
            interfaceC4234oo0OO00.OooOoO(Character.valueOf(s.charAt(i)));
        }
        return s;
    }

    @InterfaceC4821oooOooO0(name = "minByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <R extends Comparable<? super R>> char oo0oOOo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        char cCharAt = charSequence.charAt(0);
        int iO00O0oo0 = C5051qw.o00O0oo0(charSequence);
        if (iO00O0oo0 == 0) {
            return cCharAt;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO00O0oo0).iterator();
        while (it.hasNext()) {
            char cCharAt2 = charSequence.charAt(it.OooO0O0());
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                cCharAt = cCharAt2;
                rOooOoO = rOooOoO2;
            }
        }
        return cCharAt;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <S extends CharSequence> S oo0ooO(@InterfaceC1993ka S s, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Character, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(s, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int i = 0;
        int i2 = 0;
        while (i < s.length()) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Character.valueOf(s.charAt(i)));
            i++;
            i2++;
        }
        return s;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oooOO0(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C5051qw.o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(it.OooO0O0())));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }
}
