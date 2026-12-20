package com.ninja.engine;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class o0OOO0O0 {
    public static final char OooO = 8207;
    public static final InterfaceC5257ty OooO0Oo;
    public static final char OooO0o = 8235;
    public static final char OooO0o0 = 8234;
    public static final char OooO0oO = 8236;
    public static final char OooO0oo = 8206;
    public static final String OooOO0;
    public static final String OooOO0O;
    public static final String OooOO0o = "";
    public static final int OooOOO = 2;
    public static final int OooOOO0 = 2;
    public static final o0OOO0O0 OooOOOO;
    public static final o0OOO0O0 OooOOOo;
    public static final int OooOOo = 0;
    public static final int OooOOo0 = -1;
    public static final int OooOOoo = 1;
    public final boolean OooO00o;
    public final int OooO0O0;
    public final InterfaceC5257ty OooO0OO;

    public static final class OooO00o {
        public boolean OooO00o;
        public int OooO0O0;
        public InterfaceC5257ty OooO0OO;

        public OooO00o() {
            OooO0OO(o0OOO0O0.OooOO0(Locale.getDefault()));
        }

        public static o0OOO0O0 OooO0O0(boolean z) {
            return z ? o0OOO0O0.OooOOOo : o0OOO0O0.OooOOOO;
        }

        public o0OOO0O0 OooO00o() {
            return (this.OooO0O0 == 2 && this.OooO0OO == o0OOO0O0.OooO0Oo) ? OooO0O0(this.OooO00o) : new o0OOO0O0(this.OooO00o, this.OooO0O0, this.OooO0OO);
        }

        public final void OooO0OO(boolean z) {
            this.OooO00o = z;
            this.OooO0OO = o0OOO0O0.OooO0Oo;
            this.OooO0O0 = 2;
        }

        public OooO00o OooO0Oo(InterfaceC5257ty interfaceC5257ty) {
            this.OooO0OO = interfaceC5257ty;
            return this;
        }

        public OooO00o OooO0o0(boolean z) {
            this.OooO0O0 = z ? this.OooO0O0 | 2 : this.OooO0O0 & (-3);
            return this;
        }

        public OooO00o(Locale locale) {
            OooO0OO(o0OOO0O0.OooOO0(locale));
        }

        public OooO00o(boolean z) {
            OooO0OO(z);
        }
    }

    public static class OooO0O0 {
        public static final int OooO0o = 1792;
        public static final byte[] OooO0oO = new byte[OooO0o];
        public final CharSequence OooO00o;
        public final boolean OooO0O0;
        public final int OooO0OO;
        public int OooO0Oo;
        public char OooO0o0;

        static {
            for (int i = 0; i < 1792; i++) {
                OooO0oO[i] = Character.getDirectionality(i);
            }
        }

        public OooO0O0(CharSequence charSequence, boolean z) {
            this.OooO00o = charSequence;
            this.OooO0O0 = z;
            this.OooO0OO = charSequence.length();
        }

        public static byte OooO0OO(char c) {
            return c < 1792 ? OooO0oO[c] : Character.getDirectionality(c);
        }

        public final byte OooO() {
            char cCharAt;
            int i = this.OooO0Oo;
            while (true) {
                int i2 = this.OooO0Oo;
                if (i2 >= this.OooO0OO) {
                    this.OooO0Oo = i;
                    this.OooO0o0 = KC.OooO0o0;
                    return Xv.OooOo;
                }
                CharSequence charSequence = this.OooO00o;
                this.OooO0Oo = i2 + 1;
                char cCharAt2 = charSequence.charAt(i2);
                this.OooO0o0 = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i3 = this.OooO0Oo;
                        if (i3 >= this.OooO0OO) {
                            break;
                        }
                        CharSequence charSequence2 = this.OooO00o;
                        this.OooO0Oo = i3 + 1;
                        cCharAt = charSequence2.charAt(i3);
                        this.OooO0o0 = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        public byte OooO00o() {
            char cCharAt = this.OooO00o.charAt(this.OooO0Oo - 1);
            this.OooO0o0 = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.OooO00o, this.OooO0Oo);
                this.OooO0Oo -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.OooO0Oo--;
            byte bOooO0OO = OooO0OO(this.OooO0o0);
            if (!this.OooO0O0) {
                return bOooO0OO;
            }
            char c = this.OooO0o0;
            if (c == '>') {
                return OooO0oo();
            }
            return c == ';' ? OooO0o() : bOooO0OO;
        }

        public byte OooO0O0() {
            char cCharAt = this.OooO00o.charAt(this.OooO0Oo);
            this.OooO0o0 = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.OooO00o, this.OooO0Oo);
                this.OooO0Oo += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.OooO0Oo++;
            byte bOooO0OO = OooO0OO(this.OooO0o0);
            if (!this.OooO0O0) {
                return bOooO0OO;
            }
            char c = this.OooO0o0;
            if (c == '<') {
                return OooO();
            }
            return c == '&' ? OooO0oO() : bOooO0OO;
        }

        public int OooO0Oo() {
            this.OooO0Oo = 0;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (this.OooO0Oo < this.OooO0OO && i == 0) {
                byte bOooO0O0 = OooO0O0();
                if (bOooO0O0 != 0) {
                    if (bOooO0O0 == 1 || bOooO0O0 == 2) {
                        if (i3 == 0) {
                            return 1;
                        }
                    } else if (bOooO0O0 != 9) {
                        switch (bOooO0O0) {
                            case 14:
                            case 15:
                                i3++;
                                i2 = -1;
                                continue;
                            case 16:
                            case 17:
                                i3++;
                                i2 = 1;
                                continue;
                            case 18:
                                i3--;
                                i2 = 0;
                                continue;
                        }
                    }
                } else if (i3 == 0) {
                    return -1;
                }
                i = i3;
            }
            if (i == 0) {
                return 0;
            }
            if (i2 != 0) {
                return i2;
            }
            while (this.OooO0Oo > 0) {
                switch (OooO00o()) {
                    case 14:
                    case 15:
                        if (i == i3) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i == i3) {
                            return 1;
                        }
                        break;
                    case 18:
                        i3++;
                        continue;
                    default:
                        continue;
                }
                i3--;
            }
            return 0;
        }

        public final byte OooO0o() {
            char cCharAt;
            int i = this.OooO0Oo;
            do {
                int i2 = this.OooO0Oo;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.OooO00o;
                int i3 = i2 - 1;
                this.OooO0Oo = i3;
                cCharAt = charSequence.charAt(i3);
                this.OooO0o0 = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.OooO0Oo = i;
            this.OooO0o0 = ';';
            return Xv.OooOo;
        }

        public int OooO0o0() {
            this.OooO0Oo = this.OooO0OO;
            int i = 0;
            int i2 = 0;
            while (this.OooO0Oo > 0) {
                byte bOooO00o = OooO00o();
                if (bOooO00o == 0) {
                    if (i == 0) {
                        return -1;
                    }
                    if (i2 == 0) {
                        i2 = i;
                    }
                } else if (bOooO00o == 1 || bOooO00o == 2) {
                    if (i == 0) {
                        return 1;
                    }
                    if (i2 == 0) {
                        i2 = i;
                    }
                } else if (bOooO00o != 9) {
                    switch (bOooO00o) {
                        case 14:
                        case 15:
                            if (i2 == i) {
                                return -1;
                            }
                            i--;
                            break;
                        case 16:
                        case 17:
                            if (i2 == i) {
                                return 1;
                            }
                            i--;
                            break;
                        case 18:
                            i++;
                            break;
                        default:
                            if (i2 == 0) {
                                i2 = i;
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
        }

        public final byte OooO0oO() {
            char cCharAt;
            do {
                int i = this.OooO0Oo;
                if (i >= this.OooO0OO) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.OooO00o;
                this.OooO0Oo = i + 1;
                cCharAt = charSequence.charAt(i);
                this.OooO0o0 = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        public final byte OooO0oo() {
            char cCharAt;
            int i = this.OooO0Oo;
            while (true) {
                int i2 = this.OooO0Oo;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.OooO00o;
                int i3 = i2 - 1;
                this.OooO0Oo = i3;
                char cCharAt2 = charSequence.charAt(i3);
                this.OooO0o0 = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i4 = this.OooO0Oo;
                        if (i4 <= 0) {
                            break;
                        }
                        CharSequence charSequence2 = this.OooO00o;
                        int i5 = i4 - 1;
                        this.OooO0Oo = i5;
                        cCharAt = charSequence2.charAt(i5);
                        this.OooO0o0 = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
            this.OooO0Oo = i;
            this.OooO0o0 = KC.OooO0o;
            return Xv.OooOo;
        }
    }

    static {
        InterfaceC5257ty interfaceC5257ty = C5320uy.OooO0OO;
        OooO0Oo = interfaceC5257ty;
        OooOO0 = Character.toString(OooO0oo);
        OooOO0O = Character.toString(OooO);
        OooOOOO = new o0OOO0O0(false, 2, interfaceC5257ty);
        OooOOOo = new o0OOO0O0(true, 2, interfaceC5257ty);
    }

    public o0OOO0O0(boolean z, int i, InterfaceC5257ty interfaceC5257ty) {
        this.OooO00o = z;
        this.OooO0O0 = i;
        this.OooO0OO = interfaceC5257ty;
    }

    public static int OooO00o(CharSequence charSequence) {
        return new OooO0O0(charSequence, false).OooO0Oo();
    }

    public static int OooO0O0(CharSequence charSequence) {
        return new OooO0O0(charSequence, false).OooO0o0();
    }

    public static o0OOO0O0 OooO0OO() {
        return new OooO00o().OooO00o();
    }

    public static o0OOO0O0 OooO0Oo(Locale locale) {
        return new OooO00o(locale).OooO00o();
    }

    public static o0OOO0O0 OooO0o0(boolean z) {
        return new OooO00o(z).OooO00o();
    }

    public static boolean OooOO0(Locale locale) {
        return Ly.OooO00o(locale) == 1;
    }

    public boolean OooO() {
        return this.OooO00o;
    }

    public boolean OooO0o() {
        return (this.OooO0O0 & 2) != 0;
    }

    public boolean OooO0oO(CharSequence charSequence) {
        return this.OooO0OO.OooO0O0(charSequence, 0, charSequence.length());
    }

    public boolean OooO0oo(String str) {
        return OooO0oO(str);
    }

    public final String OooOO0O(CharSequence charSequence, InterfaceC5257ty interfaceC5257ty) {
        boolean zOooO0O0 = interfaceC5257ty.OooO0O0(charSequence, 0, charSequence.length());
        if (!this.OooO00o && (zOooO0O0 || OooO0O0(charSequence) == 1)) {
            return OooOO0;
        }
        if (this.OooO00o) {
            return (!zOooO0O0 || OooO0O0(charSequence) == -1) ? OooOO0O : "";
        }
        return "";
    }

    public final String OooOO0o(CharSequence charSequence, InterfaceC5257ty interfaceC5257ty) {
        boolean zOooO0O0 = interfaceC5257ty.OooO0O0(charSequence, 0, charSequence.length());
        if (!this.OooO00o && (zOooO0O0 || OooO00o(charSequence) == 1)) {
            return OooOO0;
        }
        if (this.OooO00o) {
            return (!zOooO0O0 || OooO00o(charSequence) == -1) ? OooOO0O : "";
        }
        return "";
    }

    public CharSequence OooOOO(CharSequence charSequence, InterfaceC5257ty interfaceC5257ty) {
        return OooOOOO(charSequence, interfaceC5257ty, true);
    }

    public CharSequence OooOOO0(CharSequence charSequence) {
        return OooOOOO(charSequence, this.OooO0OO, true);
    }

    public CharSequence OooOOOO(CharSequence charSequence, InterfaceC5257ty interfaceC5257ty, boolean z) {
        if (charSequence == null) {
            return null;
        }
        boolean zOooO0O0 = interfaceC5257ty.OooO0O0(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (OooO0o() && z) {
            spannableStringBuilder.append((CharSequence) OooOO0o(charSequence, zOooO0O0 ? C5320uy.OooO0O0 : C5320uy.OooO00o));
        }
        if (zOooO0O0 != this.OooO00o) {
            spannableStringBuilder.append(zOooO0O0 ? OooO0o : OooO0o0);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append(OooO0oO);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z) {
            spannableStringBuilder.append((CharSequence) OooOO0O(charSequence, zOooO0O0 ? C5320uy.OooO0O0 : C5320uy.OooO00o));
        }
        return spannableStringBuilder;
    }

    public CharSequence OooOOOo(CharSequence charSequence, boolean z) {
        return OooOOOO(charSequence, this.OooO0OO, z);
    }

    public String OooOOo(String str, InterfaceC5257ty interfaceC5257ty) {
        return OooOOoo(str, interfaceC5257ty, true);
    }

    public String OooOOo0(String str) {
        return OooOOoo(str, this.OooO0OO, true);
    }

    public String OooOOoo(String str, InterfaceC5257ty interfaceC5257ty, boolean z) {
        if (str == null) {
            return null;
        }
        return OooOOOO(str, interfaceC5257ty, z).toString();
    }

    public String OooOo00(String str, boolean z) {
        return OooOOoo(str, this.OooO0OO, z);
    }
}
