package com.ninja.engine;

import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.hw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1785hw {
    @InterfaceC1993ka
    public static final <T extends Appendable> T OooO00o(@InterfaceC1993ka T t, @InterfaceC1993ka CharSequence... charSequenceArr) throws IOException {
        C4897ooooo0.OooOOOo(t, "<this>");
        C4897ooooo0.OooOOOo(charSequenceArr, "value");
        for (CharSequence charSequence : charSequenceArr) {
            t.append(charSequence);
        }
        return t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    public static <T> void OooO0O0(@InterfaceC1993ka Appendable appendable, T t, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super T, ? extends CharSequence> interfaceC4234oo0OO00) {
        CharSequence charSequenceValueOf;
        C4897ooooo0.OooOOOo(appendable, "<this>");
        if (interfaceC4234oo0OO00 == null) {
            if (!(t == 0 ? true : t instanceof CharSequence)) {
                if (t instanceof Character) {
                    appendable.append(((Character) t).charValue());
                    return;
                }
                charSequenceValueOf = String.valueOf((Object) t);
            }
            appendable.append(charSequenceValueOf);
        }
        t = (T) interfaceC4234oo0OO00.OooOoO(t);
        charSequenceValueOf = (CharSequence) t;
        appendable.append(charSequenceValueOf);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final Appendable OooO0OO(Appendable appendable) throws IOException {
        C4897ooooo0.OooOOOo(appendable, "<this>");
        Appendable appendableAppend = appendable.append('\n');
        C4897ooooo0.OooOOOO(appendableAppend, "append(...)");
        return appendableAppend;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final Appendable OooO0Oo(Appendable appendable, char c) throws IOException {
        C4897ooooo0.OooOOOo(appendable, "<this>");
        Appendable appendableAppend = appendable.append(c);
        C4897ooooo0.OooOOOO(appendableAppend, "append(...)");
        Appendable appendableAppend2 = appendableAppend.append('\n');
        C4897ooooo0.OooOOOO(appendableAppend2, "append(...)");
        return appendableAppend2;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T extends Appendable> T OooO0o(@InterfaceC1993ka T t, @InterfaceC1993ka CharSequence charSequence, int i, int i2) {
        C4897ooooo0.OooOOOo(t, "<this>");
        C4897ooooo0.OooOOOo(charSequence, "value");
        T t2 = (T) t.append(charSequence, i, i2);
        C4897ooooo0.OooOOO(t2, "null cannot be cast to non-null type T of kotlin.text.StringsKt__AppendableKt.appendRange");
        return t2;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final Appendable OooO0o0(Appendable appendable, CharSequence charSequence) throws IOException {
        C4897ooooo0.OooOOOo(appendable, "<this>");
        Appendable appendableAppend = appendable.append(charSequence);
        C4897ooooo0.OooOOOO(appendableAppend, "append(...)");
        Appendable appendableAppend2 = appendableAppend.append('\n');
        C4897ooooo0.OooOOOO(appendableAppend2, "append(...)");
        return appendableAppend2;
    }
}
