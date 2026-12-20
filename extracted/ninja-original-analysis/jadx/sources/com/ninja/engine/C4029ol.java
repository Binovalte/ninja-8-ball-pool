package com.ninja.engine;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.ninja.engine.ol, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nRegex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Regex.kt\nkotlin/text/Regex\n+ 2 Regex.kt\nkotlin/text/RegexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,397:1\n22#2,3:398\n1#3:401\n*S KotlinDebug\n*F\n+ 1 Regex.kt\nkotlin/text/Regex\n*L\n103#1:398,3\n*E\n"})
public final class C4029ol implements Serializable {

    @InterfaceC1993ka
    public static final OooO00o OooOo0 = new OooO00o(null);

    @InterfaceC1993ka
    public final Pattern OooOOoo;

    @InterfaceC0687Ja
    public Set<? extends EnumC5123rl> OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.ol$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final int OooO0O0(int i) {
            return (i & 2) != 0 ? i | 64 : i;
        }

        @InterfaceC1993ka
        public final String OooO0OO(@InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(str, "literal");
            String strQuote = Pattern.quote(str);
            C4897ooooo0.OooOOOO(strQuote, "quote(...)");
            return strQuote;
        }

        @InterfaceC1993ka
        public final String OooO0Oo(@InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(str, "literal");
            String strQuoteReplacement = Matcher.quoteReplacement(str);
            C4897ooooo0.OooOOOO(strQuoteReplacement, "quoteReplacement(...)");
            return strQuoteReplacement;
        }

        @InterfaceC1993ka
        public final C4029ol OooO0o0(@InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(str, "literal");
            return new C4029ol(str, EnumC5123rl.OooOo0o);
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ol$OooO0O0 */
    public static final class OooO0O0 implements Serializable {

        @InterfaceC1993ka
        public static final OooO00o OooOo0 = new OooO00o(null);
        public static final long OooOo0O = 0;

        @InterfaceC1993ka
        public final String OooOOoo;
        public final int OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.ol$OooO0O0$OooO00o */
        public static final class OooO00o {
            public OooO00o() {
            }

            public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
                this();
            }
        }

        public OooO0O0(@InterfaceC1993ka String str, int i) {
            C4897ooooo0.OooOOOo(str, "pattern");
            this.OooOOoo = str;
            this.OooOo00 = i;
        }

        public final int OooO00o() {
            return this.OooOo00;
        }

        @InterfaceC1993ka
        public final String OooO0O0() {
            return this.OooOOoo;
        }

        public final Object OooO0OO() {
            Pattern patternCompile = Pattern.compile(this.OooOOoo, this.OooOo00);
            C4897ooooo0.OooOOOO(patternCompile, "compile(...)");
            return new C4029ol(patternCompile);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ol$OooO0OO */
    public static final class OooO0OO extends O000OO0O implements InterfaceC4236oo0OO00o<InterfaceC1723h1> {
        public final /* synthetic */ CharSequence OooOo0;
        public final /* synthetic */ int OooOo0O;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(CharSequence charSequence, int i) {
            super(0);
            this.OooOo0 = charSequence;
            this.OooOo0O = i;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1723h1 OooOO0O() {
            return C4029ol.this.OooO0OO(this.OooOo0, this.OooOo0O);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ol$OooO0Oo, reason: case insensitive filesystem */
    public /* synthetic */ class C4030OooO0Oo extends C4260oo0OOooo implements InterfaceC4234oo0OO00<InterfaceC1723h1, InterfaceC1723h1> {
        public static final C4030OooO0Oo OooOoo0 = new C4030OooO0Oo();

        public C4030OooO0Oo() {
            super(1, InterfaceC1723h1.class, "next", "next()Lkotlin/text/MatchResult;", 0);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: o000OOo, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1723h1 OooOoO(@InterfaceC1993ka InterfaceC1723h1 interfaceC1723h1) {
            C4897ooooo0.OooOOOo(interfaceC1723h1, "p0");
            return interfaceC1723h1.next();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ol$OooO0o */
    @InterfaceC3445oO0oooO0(c = "kotlin.text.Regex$splitToSequence$1", f = "Regex.kt", i = {1, 1, 1}, l = {275, 283, 287}, m = "invokeSuspend", n = {"$this$sequence", "matcher", "splitCount"}, s = {"L$0", "L$1", "I$0"})
    public static final class OooO0o extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super String>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public Object OooOo0;
        public int OooOo0O;
        public int OooOo0o;
        public final /* synthetic */ CharSequence OooOoO;
        public final /* synthetic */ int OooOoOO;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0o(CharSequence charSequence, int i, InterfaceC3787oOo00OOO<? super OooO0o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO = charSequence;
            this.OooOoOO = i;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO0o oooO0o = C4029ol.this.new OooO0o(this.OooOoO, this.OooOoOO, interfaceC3787oOo00OOO);
            oooO0o.OooOo = obj;
            return oooO0o;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0070 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x007b  */
        /* JADX WARN: Code duplicated, block: B:27:0x009c A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x006e -> B:21:0x0071). Please report as a decompilation issue!!! */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            AbstractC1505dq abstractC1505dq;
            Matcher matcher;
            int i;
            String string;
            String string2;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = this.OooOo0o;
            if (i2 == 0) {
                C1301an.OooOOO(obj);
                AbstractC1505dq abstractC1505dq2 = (AbstractC1505dq) this.OooOo;
                Matcher matcher2 = C4029ol.this.OooOOoo.matcher(this.OooOoO);
                if (this.OooOoOO != 1 && matcher2.find()) {
                    int iEnd = 0;
                    abstractC1505dq = abstractC1505dq2;
                    matcher = matcher2;
                    i = 0;
                    string = this.OooOoO.subSequence(iEnd, matcher.start()).toString();
                    this.OooOo = abstractC1505dq;
                    this.OooOo0 = matcher;
                    this.OooOo0O = i;
                    this.OooOo0o = 2;
                    if (abstractC1505dq.OooO00o(string, this) == objOooOO0o) {
                        return objOooOO0o;
                    }
                    iEnd = matcher.end();
                    i++;
                    if (i != this.OooOoOO - 1) {
                    }
                    CharSequence charSequence = this.OooOoO;
                    string2 = charSequence.subSequence(iEnd, charSequence.length()).toString();
                    this.OooOo = null;
                    this.OooOo0 = null;
                    this.OooOo0o = 3;
                    if (abstractC1505dq.OooO00o(string2, this) == objOooOO0o) {
                        return objOooOO0o;
                    }
                    return C1736hE.OooO00o;
                }
                String string3 = this.OooOoO.toString();
                this.OooOo0o = 1;
                if (abstractC1505dq2.OooO00o(string3, this) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i2 != 1) {
                    if (i2 == 2) {
                        i = this.OooOo0O;
                        Matcher matcher3 = (Matcher) this.OooOo0;
                        abstractC1505dq = (AbstractC1505dq) this.OooOo;
                        C1301an.OooOOO(obj);
                        matcher = matcher3;
                        iEnd = matcher.end();
                        i++;
                        if (i != this.OooOoOO - 1 || !matcher.find()) {
                            CharSequence charSequence2 = this.OooOoO;
                            string2 = charSequence2.subSequence(iEnd, charSequence2.length()).toString();
                            this.OooOo = null;
                            this.OooOo0 = null;
                            this.OooOo0o = 3;
                            if (abstractC1505dq.OooO00o(string2, this) == objOooOO0o) {
                                return objOooOO0o;
                            }
                        }
                        string = this.OooOoO.subSequence(iEnd, matcher.start()).toString();
                        this.OooOo = abstractC1505dq;
                        this.OooOo0 = matcher;
                        this.OooOo0O = i;
                        this.OooOo0o = 2;
                        if (abstractC1505dq.OooO00o(string, this) == objOooOO0o) {
                            return objOooOO0o;
                        }
                        iEnd = matcher.end();
                        i++;
                        if (i != this.OooOoOO - 1) {
                        }
                        CharSequence charSequence3 = this.OooOoO;
                        string2 = charSequence3.subSequence(iEnd, charSequence3.length()).toString();
                        this.OooOo = null;
                        this.OooOo0 = null;
                        this.OooOo0o = 3;
                        if (abstractC1505dq.OooO00o(string2, this) == objOooOO0o) {
                            return objOooOO0o;
                        }
                    } else {
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C1301an.OooOOO(obj);
                    }
                    return C1736hE.OooO00o;
                }
                C1301an.OooOOO(obj);
            }
            return C1736hE.OooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka AbstractC1505dq<? super String> abstractC1505dq, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO0o) OooOooo(abstractC1505dq, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ol$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nRegex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Regex.kt\nkotlin/text/RegexKt$fromInt$1$1\n*L\n1#1,397:1\n*E\n"})
    public static final class C4031OooO0o0 extends O000OO0O implements InterfaceC4234oo0OO00<EnumC5123rl, Boolean> {
        public final /* synthetic */ int OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4031OooO0o0(int i) {
            super(1);
            this.OooOo00 = i;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Boolean OooOoO(EnumC5123rl enumC5123rl) {
            EnumC5123rl enumC5123rl2 = enumC5123rl;
            return Boolean.valueOf((this.OooOo00 & enumC5123rl2.OooO0OO()) == enumC5123rl2.getValue());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C4029ol(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "pattern");
        Pattern patternCompile = Pattern.compile(str);
        C4897ooooo0.OooOOOO(patternCompile, "compile(...)");
        this(patternCompile);
    }

    public static /* synthetic */ InterfaceC1723h1 OooO0Oo(C4029ol c4029ol, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return c4029ol.OooO0OO(charSequence, i);
    }

    public static /* synthetic */ InterfaceC1367bq OooO0o(C4029ol c4029ol, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return c4029ol.OooO0o0(charSequence, i);
    }

    public static /* synthetic */ List OooOOo0(C4029ol c4029ol, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return c4029ol.OooOOOo(charSequence, i);
    }

    public static /* synthetic */ InterfaceC1367bq OooOOoo(C4029ol c4029ol, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return c4029ol.OooOOo(charSequence, i);
    }

    @InterfaceC5048qt(version = "1.7")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public final InterfaceC1723h1 OooO(@InterfaceC1993ka CharSequence charSequence, int i) {
        C4897ooooo0.OooOOOo(charSequence, "input");
        Matcher matcherRegion = this.OooOOoo.matcher(charSequence).useAnchoringBounds(false).useTransparentBounds(true).region(i, charSequence.length());
        if (!matcherRegion.lookingAt()) {
            return null;
        }
        C4897ooooo0.OooOOO0(matcherRegion);
        return new C1791i1(matcherRegion, charSequence);
    }

    public final boolean OooO0O0(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "input");
        return this.OooOOoo.matcher(charSequence).find();
    }

    @InterfaceC0687Ja
    public final InterfaceC1723h1 OooO0OO(@InterfaceC1993ka CharSequence charSequence, int i) {
        C4897ooooo0.OooOOOo(charSequence, "input");
        Matcher matcher = this.OooOOoo.matcher(charSequence);
        C4897ooooo0.OooOOOO(matcher, "matcher(...)");
        return C5040ql.OooO0o(matcher, i, charSequence);
    }

    @InterfaceC1993ka
    public final InterfaceC1367bq<InterfaceC1723h1> OooO0o0(@InterfaceC1993ka CharSequence charSequence, int i) {
        C4897ooooo0.OooOOOo(charSequence, "input");
        if (i >= 0 && i <= charSequence.length()) {
            return C1775hq.OooOOO0(new OooO0OO(charSequence, i), C4030OooO0Oo.OooOoo0);
        }
        throw new IndexOutOfBoundsException("Start index out of bounds: " + i + ", input length: " + charSequence.length());
    }

    @InterfaceC1993ka
    public final Set<EnumC5123rl> OooO0oO() {
        Set set = this.OooOo00;
        if (set != null) {
            return set;
        }
        int iFlags = this.OooOOoo.flags();
        EnumSet enumSetAllOf = EnumSet.allOf(EnumC5123rl.class);
        C4897ooooo0.OooOOO0(enumSetAllOf);
        C3115o0oooo.o0000O00(enumSetAllOf, new C4031OooO0o0(iFlags));
        Set<EnumC5123rl> setUnmodifiableSet = Collections.unmodifiableSet(enumSetAllOf);
        C4897ooooo0.OooOOOO(setUnmodifiableSet, "unmodifiableSet(...)");
        this.OooOo00 = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    @InterfaceC1993ka
    public final String OooO0oo() {
        String strPattern = this.OooOOoo.pattern();
        C4897ooooo0.OooOOOO(strPattern, "pattern(...)");
        return strPattern;
    }

    @InterfaceC0687Ja
    public final InterfaceC1723h1 OooOO0(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "input");
        Matcher matcher = this.OooOOoo.matcher(charSequence);
        C4897ooooo0.OooOOOO(matcher, "matcher(...)");
        return C5040ql.OooO0oo(matcher, charSequence);
    }

    public final boolean OooOO0O(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "input");
        return this.OooOOoo.matcher(charSequence).matches();
    }

    @InterfaceC5048qt(version = "1.7")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public final boolean OooOO0o(@InterfaceC1993ka CharSequence charSequence, int i) {
        C4897ooooo0.OooOOOo(charSequence, "input");
        return this.OooOOoo.matcher(charSequence).useAnchoringBounds(false).useTransparentBounds(true).region(i, charSequence.length()).lookingAt();
    }

    @InterfaceC1993ka
    public final String OooOOO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(charSequence, "input");
        C4897ooooo0.OooOOOo(str, "replacement");
        String strReplaceAll = this.OooOOoo.matcher(charSequence).replaceAll(str);
        C4897ooooo0.OooOOOO(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    @InterfaceC1993ka
    public final String OooOOO0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC1723h1, ? extends CharSequence> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "input");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        int iIntValue = 0;
        InterfaceC1723h1 interfaceC1723h1OooO0Oo = OooO0Oo(this, charSequence, 0, 2, null);
        if (interfaceC1723h1OooO0Oo == null) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append(charSequence, iIntValue, interfaceC1723h1OooO0Oo.OooO0Oo().OooO0O0().intValue());
            sb.append(interfaceC4234oo0OO00.OooOoO(interfaceC1723h1OooO0Oo));
            iIntValue = interfaceC1723h1OooO0Oo.OooO0Oo().OooO0oO().intValue() + 1;
            interfaceC1723h1OooO0Oo = interfaceC1723h1OooO0Oo.next();
            if (iIntValue >= length) {
                break;
            }
        } while (interfaceC1723h1OooO0Oo != null);
        if (iIntValue < length) {
            sb.append(charSequence, iIntValue, length);
        }
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC1993ka
    public final String OooOOOO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(charSequence, "input");
        C4897ooooo0.OooOOOo(str, "replacement");
        String strReplaceFirst = this.OooOOoo.matcher(charSequence).replaceFirst(str);
        C4897ooooo0.OooOOOO(strReplaceFirst, "replaceFirst(...)");
        return strReplaceFirst;
    }

    @InterfaceC1993ka
    public final List<String> OooOOOo(@InterfaceC1993ka CharSequence charSequence, int i) {
        C4897ooooo0.OooOOOo(charSequence, "input");
        C5051qw.o00o0O0O(i);
        Matcher matcher = this.OooOOoo.matcher(charSequence);
        if (i == 1 || !matcher.find()) {
            return C3112o0oooOo.OooOO0O(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(i > 0 ? C0555Ek.OooOoo0(i, 10) : 10);
        int i2 = i - 1;
        int iEnd = 0;
        do {
            arrayList.add(charSequence.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i2 >= 0 && arrayList.size() == i2) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(iEnd, charSequence.length()).toString());
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public final InterfaceC1367bq<String> OooOOo(@InterfaceC1993ka CharSequence charSequence, int i) {
        C4897ooooo0.OooOOOo(charSequence, "input");
        C5051qw.o00o0O0O(i);
        return C1639fq.OooO0O0(new OooO0o(charSequence, i, null));
    }

    public final Object OooOo0() {
        String strPattern = this.OooOOoo.pattern();
        C4897ooooo0.OooOOOO(strPattern, "pattern(...)");
        return new OooO0O0(strPattern, this.OooOOoo.flags());
    }

    @InterfaceC1993ka
    public final Pattern OooOo00() {
        return this.OooOOoo;
    }

    @InterfaceC1993ka
    public String toString() {
        String string = this.OooOOoo.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C4029ol(@InterfaceC1993ka String str, @InterfaceC1993ka EnumC5123rl enumC5123rl) {
        C4897ooooo0.OooOOOo(str, "pattern");
        C4897ooooo0.OooOOOo(enumC5123rl, "option");
        Pattern patternCompile = Pattern.compile(str, OooOo0.OooO0O0(enumC5123rl.getValue()));
        C4897ooooo0.OooOOOO(patternCompile, "compile(...)");
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C4029ol(@InterfaceC1993ka String str, @InterfaceC1993ka Set<? extends EnumC5123rl> set) {
        C4897ooooo0.OooOOOo(str, "pattern");
        C4897ooooo0.OooOOOo(set, "options");
        Pattern patternCompile = Pattern.compile(str, OooOo0.OooO0O0(C5040ql.OooOO0O(set)));
        C4897ooooo0.OooOOOO(patternCompile, "compile(...)");
        this(patternCompile);
    }

    @InterfaceC5299ui
    public C4029ol(@InterfaceC1993ka Pattern pattern) {
        C4897ooooo0.OooOOOo(pattern, "nativePattern");
        this.OooOOoo = pattern;
    }
}
