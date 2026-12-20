package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0oOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC2968o0oOo {
    UNASSIGNED(0, "Cn"),
    UPPERCASE_LETTER(1, "Lu"),
    LOWERCASE_LETTER(2, "Ll"),
    TITLECASE_LETTER(3, "Lt"),
    MODIFIER_LETTER(4, "Lm"),
    OTHER_LETTER(5, "Lo"),
    NON_SPACING_MARK(6, "Mn"),
    ENCLOSING_MARK(7, "Me"),
    COMBINING_SPACING_MARK(8, "Mc"),
    DECIMAL_DIGIT_NUMBER(9, "Nd"),
    LETTER_NUMBER(10, "Nl"),
    OTHER_NUMBER(11, "No"),
    SPACE_SEPARATOR(12, "Zs"),
    LINE_SEPARATOR(13, "Zl"),
    PARAGRAPH_SEPARATOR(14, "Zp"),
    CONTROL(15, "Cc"),
    FORMAT(16, "Cf"),
    PRIVATE_USE(18, "Co"),
    SURROGATE(19, "Cs"),
    DASH_PUNCTUATION(20, "Pd"),
    START_PUNCTUATION(21, "Ps"),
    END_PUNCTUATION(22, "Pe"),
    CONNECTOR_PUNCTUATION(23, "Pc"),
    OTHER_PUNCTUATION(24, "Po"),
    MATH_SYMBOL(25, "Sm"),
    CURRENCY_SYMBOL(26, "Sc"),
    MODIFIER_SYMBOL(27, "Sk"),
    OTHER_SYMBOL(28, "So"),
    INITIAL_QUOTE_PUNCTUATION(29, "Pi"),
    FINAL_QUOTE_PUNCTUATION(30, "Pf");

    public final int OooOOoo;

    @InterfaceC1993ka
    public final String OooOo00;
    public static final /* synthetic */ InterfaceC3804oOo0O000 OoooOoo = C3805oOo0O00O.OooO0OO(OooO0OO());

    @InterfaceC1993ka
    public static final OooO00o OooOo0 = new OooO00o(null);

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        @InterfaceC1993ka
        public final EnumC2968o0oOo OooO00o(int i) {
            InterfaceC3804oOo0O000<EnumC2968o0oOo> interfaceC3804oOo0O000OooO0o;
            if (new C4661ooOoOoo(0, 16).OooOOO0(i)) {
                interfaceC3804oOo0O000OooO0o = EnumC2968o0oOo.OooO0o();
            } else {
                if (!new C4661ooOoOoo(18, 30).OooOOO0(i)) {
                    throw new IllegalArgumentException("Category #" + i + " is not defined.");
                }
                interfaceC3804oOo0O000OooO0o = EnumC2968o0oOo.OooO0o();
                i--;
            }
            return interfaceC3804oOo0O000OooO0o.get(i);
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    EnumC2968o0oOo(int i, String str) {
        this.OooOOoo = i;
        this.OooOo00 = str;
    }

    @InterfaceC1993ka
    public static InterfaceC3804oOo0O000<EnumC2968o0oOo> OooO0o() {
        return OoooOoo;
    }

    public final boolean OooO0Oo(char c) {
        return Character.getType(c) == this.OooOOoo;
    }

    @InterfaceC1993ka
    public final String OooO0o0() {
        return this.OooOo00;
    }

    public final int OooO0oo() {
        return this.OooOOoo;
    }
}
