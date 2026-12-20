package com.ninja.engine;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.ninja.engine.oOoo0ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class EnumC3937oOoo0ooo implements InterfaceC3897oOoo {
    public static final EnumC3937oOoo0ooo OooOOoo;
    public static final /* synthetic */ EnumC3937oOoo0ooo[] OooOo;
    public static final EnumC3937oOoo0ooo OooOo0;
    public static final EnumC3937oOoo0ooo OooOo00;
    public static final EnumC3937oOoo0ooo OooOo0O;
    public static final EnumC3937oOoo0ooo OooOo0o;

    /* JADX INFO: renamed from: com.ninja.engine.oOoo0ooo$OooO00o */
    public static enum OooO00o extends EnumC3937oOoo0ooo {
        public OooO00o(String str, int i) {
            super(str, i, null);
        }

        @Override // com.ninja.engine.InterfaceC3897oOoo
        public String OooO0OO(Field field) {
            return field.getName();
        }
    }

    static {
        OooO00o oooO00o = new OooO00o("IDENTITY", 0);
        OooOOoo = oooO00o;
        EnumC3937oOoo0ooo enumC3937oOoo0ooo = new EnumC3937oOoo0ooo("UPPER_CAMEL_CASE", 1) { // from class: com.ninja.engine.oOoo0ooo.OooO0O0
            {
                OooO00o oooO00o2 = null;
            }

            @Override // com.ninja.engine.InterfaceC3897oOoo
            public String OooO0OO(Field field) {
                return EnumC3937oOoo0ooo.OooO0o(field.getName());
            }
        };
        OooOo00 = enumC3937oOoo0ooo;
        EnumC3937oOoo0ooo enumC3937oOoo0ooo2 = new EnumC3937oOoo0ooo("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: com.ninja.engine.oOoo0ooo.OooO0OO
            {
                OooO00o oooO00o2 = null;
            }

            @Override // com.ninja.engine.InterfaceC3897oOoo
            public String OooO0OO(Field field) {
                return EnumC3937oOoo0ooo.OooO0o(EnumC3937oOoo0ooo.OooO0o0(field.getName(), " "));
            }
        };
        OooOo0 = enumC3937oOoo0ooo2;
        EnumC3937oOoo0ooo enumC3937oOoo0ooo3 = new EnumC3937oOoo0ooo("LOWER_CASE_WITH_UNDERSCORES", 3) { // from class: com.ninja.engine.oOoo0ooo.OooO0Oo
            {
                OooO00o oooO00o2 = null;
            }

            @Override // com.ninja.engine.InterfaceC3897oOoo
            public String OooO0OO(Field field) {
                return EnumC3937oOoo0ooo.OooO0o0(field.getName(), "_").toLowerCase(Locale.ENGLISH);
            }
        };
        OooOo0O = enumC3937oOoo0ooo3;
        EnumC3937oOoo0ooo enumC3937oOoo0ooo4 = new EnumC3937oOoo0ooo("LOWER_CASE_WITH_DASHES", 4) { // from class: com.ninja.engine.oOoo0ooo.OooO0o0
            {
                OooO00o oooO00o2 = null;
            }

            @Override // com.ninja.engine.InterfaceC3897oOoo
            public String OooO0OO(Field field) {
                return EnumC3937oOoo0ooo.OooO0o0(field.getName(), "-").toLowerCase(Locale.ENGLISH);
            }
        };
        OooOo0o = enumC3937oOoo0ooo4;
        OooOo = new EnumC3937oOoo0ooo[]{oooO00o, enumC3937oOoo0ooo, enumC3937oOoo0ooo2, enumC3937oOoo0ooo3, enumC3937oOoo0ooo4};
    }

    public EnumC3937oOoo0ooo(String str, int i) {
        super(str, i);
    }

    public static String OooO0Oo(char c, String str, int i) {
        if (i >= str.length()) {
            return String.valueOf(c);
        }
        return c + str.substring(i);
    }

    public static String OooO0o(String str) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        char cCharAt = str.charAt(0);
        int length = str.length();
        while (i < length - 1 && !Character.isLetter(cCharAt)) {
            sb.append(cCharAt);
            i++;
            cCharAt = str.charAt(i);
        }
        if (Character.isUpperCase(cCharAt)) {
            return str;
        }
        sb.append(OooO0Oo(Character.toUpperCase(cCharAt), str, i + 1));
        return sb.toString();
    }

    public static String OooO0o0(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt) && sb.length() != 0) {
                sb.append(str2);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static EnumC3937oOoo0ooo valueOf(String str) {
        return (EnumC3937oOoo0ooo) Enum.valueOf(EnumC3937oOoo0ooo.class, str);
    }

    public static EnumC3937oOoo0ooo[] values() {
        return (EnumC3937oOoo0ooo[]) OooOo.clone();
    }

    public /* synthetic */ EnumC3937oOoo0ooo(String str, int i, OooO00o oooO00o) {
        this(str, i);
    }
}
