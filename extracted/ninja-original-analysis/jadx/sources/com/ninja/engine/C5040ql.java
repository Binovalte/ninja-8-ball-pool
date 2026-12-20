package com.ninja.engine;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* JADX INFO: renamed from: com.ninja.engine.ql, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nRegex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Regex.kt\nkotlin/text/RegexKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,397:1\n1789#2,3:398\n*S KotlinDebug\n*F\n+ 1 Regex.kt\nkotlin/text/RegexKt\n*L\n19#1:398,3\n*E\n"})
public final class C5040ql {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.ql$OooO00o */
    @InterfaceC1585eu({"SMAP\nRegex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Regex.kt\nkotlin/text/RegexKt$fromInt$1$1\n*L\n1#1,397:1\n*E\n"})
    public static final class OooO00o<T> extends O000OO0O implements InterfaceC4234oo0OO00<T, Boolean> {
        public final /* synthetic */ int OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(int i) {
            super(1);
            this.OooOo00 = i;
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)Ljava/lang/Boolean; */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Boolean OooOoO(Enum r3) {
            InterfaceC3992oOoooO0 interfaceC3992oOoooO0 = (InterfaceC3992oOoooO0) r3;
            return Boolean.valueOf((this.OooOo00 & interfaceC3992oOoooO0.OooO0OO()) == interfaceC3992oOoooO0.getValue());
        }
    }

    public static final C4661ooOoOoo OooO(MatchResult matchResult) {
        return C0555Ek.o000o00o(matchResult.start(), matchResult.end());
    }

    public static final InterfaceC1723h1 OooO0o(Matcher matcher, int i, CharSequence charSequence) {
        if (matcher.find(i)) {
            return new C1791i1(matcher, charSequence);
        }
        return null;
    }

    public static final /* synthetic */ <T extends Enum<T> & InterfaceC3992oOoooO0> Set<T> OooO0oO(int i) {
        C4897ooooo0.OooOoO0(4, C3854oOoOOo0o.o00o0ooo);
        EnumSet enumSetAllOf = EnumSet.allOf(Enum.class);
        C4897ooooo0.OooOOO0(enumSetAllOf);
        C4897ooooo0.OooOo0o();
        C3115o0oooo.o0000O00(enumSetAllOf, new OooO00o(i));
        Set<T> setUnmodifiableSet = Collections.unmodifiableSet(enumSetAllOf);
        C4897ooooo0.OooOOOO(setUnmodifiableSet, "unmodifiableSet(...)");
        return setUnmodifiableSet;
    }

    public static final InterfaceC1723h1 OooO0oo(Matcher matcher, CharSequence charSequence) {
        if (matcher.matches()) {
            return new C1791i1(matcher, charSequence);
        }
        return null;
    }

    public static final C4661ooOoOoo OooOO0(MatchResult matchResult, int i) {
        return C0555Ek.o000o00o(matchResult.start(i), matchResult.end(i));
    }

    public static final int OooOO0O(Iterable<? extends InterfaceC3992oOoooO0> iterable) {
        Iterator<? extends InterfaceC3992oOoooO0> it = iterable.iterator();
        int value = 0;
        while (it.hasNext()) {
            value |= it.next().getValue();
        }
        return value;
    }
}
