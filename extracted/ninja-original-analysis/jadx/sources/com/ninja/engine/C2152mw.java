package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.mw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2152mw extends C2080lw {
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.WARNING, message = "Use append(value: Any?) instead", replaceWith = @InterfaceC0661Il(expression = "append(value = obj)", imports = {}))
    @InterfaceC4629ooOoO0
    public static final StringBuilder Oooooo(StringBuilder sb, Object obj) {
        C4897ooooo0.OooOOOo(sb, "<this>");
        sb.append(obj);
        C4897ooooo0.OooOOOO(sb, "append(...)");
        return sb;
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Use appendRange instead.", replaceWith = @InterfaceC0661Il(expression = "this.appendRange(str, offset, offset + len)", imports = {}))
    @InterfaceC4629ooOoO0
    public static final StringBuilder OoooooO(StringBuilder sb, char[] cArr, int i, int i2) {
        C4897ooooo0.OooOOOo(sb, "<this>");
        C4897ooooo0.OooOOOo(cArr, "str");
        throw new C1895ja(null, 1, null);
    }

    @InterfaceC1993ka
    public static final StringBuilder Ooooooo(@InterfaceC1993ka StringBuilder sb, @InterfaceC1993ka Object... objArr) {
        C4897ooooo0.OooOOOo(sb, "<this>");
        C4897ooooo0.OooOOOo(objArr, "value");
        for (Object obj : objArr) {
            sb.append(obj);
        }
        return sb;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final StringBuilder o00O0O(StringBuilder sb, char c) {
        C4897ooooo0.OooOOOo(sb, "<this>");
        sb.append(c);
        C4897ooooo0.OooOOOO(sb, "append(...)");
        sb.append('\n');
        C4897ooooo0.OooOOOO(sb, "append(...)");
        return sb;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final StringBuilder o00Oo0(StringBuilder sb, CharSequence charSequence) {
        C4897ooooo0.OooOOOo(sb, "<this>");
        sb.append(charSequence);
        C4897ooooo0.OooOOOO(sb, "append(...)");
        sb.append('\n');
        C4897ooooo0.OooOOOO(sb, "append(...)");
        return sb;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final StringBuilder o00Ooo(StringBuilder sb, Object obj) {
        C4897ooooo0.OooOOOo(sb, "<this>");
        sb.append(obj);
        C4897ooooo0.OooOOOO(sb, "append(...)");
        sb.append('\n');
        C4897ooooo0.OooOOOO(sb, "append(...)");
        return sb;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final StringBuilder o00o0O(StringBuilder sb, String str) {
        C4897ooooo0.OooOOOo(sb, "<this>");
        sb.append(str);
        C4897ooooo0.OooOOOO(sb, "append(...)");
        sb.append('\n');
        C4897ooooo0.OooOOOO(sb, "append(...)");
        return sb;
    }

    @InterfaceC4629ooOoO0
    public static final String o00oO0O(InterfaceC4234oo0OO00<? super StringBuilder, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "builderAction");
        StringBuilder sb = new StringBuilder();
        interfaceC4234oo0OO00.OooOoO(sb);
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final String o00oO0o(int i, InterfaceC4234oo0OO00<? super StringBuilder, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "builderAction");
        StringBuilder sb = new StringBuilder(i);
        interfaceC4234oo0OO00.OooOoO(sb);
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final StringBuilder o00ooo(StringBuilder sb, boolean z) {
        C4897ooooo0.OooOOOo(sb, "<this>");
        sb.append(z);
        C4897ooooo0.OooOOOO(sb, "append(...)");
        sb.append('\n');
        C4897ooooo0.OooOOOO(sb, "append(...)");
        return sb;
    }

    @InterfaceC1993ka
    public static final StringBuilder o0OoOo0(@InterfaceC1993ka StringBuilder sb, @InterfaceC1993ka String... strArr) {
        C4897ooooo0.OooOOOo(sb, "<this>");
        C4897ooooo0.OooOOOo(strArr, "value");
        for (String str : strArr) {
            sb.append(str);
        }
        return sb;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final StringBuilder oo000o(StringBuilder sb, char[] cArr) {
        C4897ooooo0.OooOOOo(sb, "<this>");
        C4897ooooo0.OooOOOo(cArr, "value");
        sb.append(cArr);
        C4897ooooo0.OooOOOO(sb, "append(...)");
        sb.append('\n');
        C4897ooooo0.OooOOOO(sb, "append(...)");
        return sb;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final StringBuilder ooOO(StringBuilder sb) {
        C4897ooooo0.OooOOOo(sb, "<this>");
        sb.append('\n');
        C4897ooooo0.OooOOOO(sb, "append(...)");
        return sb;
    }
}
