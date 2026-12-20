package com.ninja.engine;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class oO000000 {
    public static final String OooO00o = "configuration-app";
    public static final String OooO0O0 = "language";
    public static final String OooO0OO = "language_user_set";

    public static Context OooO00o(Context context) {
        return OooO0o(context, OooO0Oo(OooO0O0(context)));
    }

    public static String OooO0O0(Context context) {
        String string;
        SharedPreferences sharedPreferences = context.getSharedPreferences(OooO00o, 0);
        if (sharedPreferences.getBoolean(OooO0OO, false) && (string = sharedPreferences.getString(OooO0O0, null)) != null) {
            return string;
        }
        String strOooO0OO = OooO0OO();
        sharedPreferences.edit().putString(OooO0O0, strOooO0OO).apply();
        return strOooO0OO;
    }

    public static String OooO0OO() {
        String language = Locale.getDefault().getLanguage();
        language.hashCode();
        switch (language) {
            case "ar":
                return "Arabic";
            case "hi":
                return "Hindi";
            case "ku":
                return "Kurdish";
            case "ru":
                return "Russian";
            case "tr":
                return "Turkish";
            case "zh":
                return "Chinese";
            case "ckb":
                return "Kurdish";
            default:
                return "English";
        }
    }

    public static Locale OooO0Oo(String str) {
        if (str == null) {
            return Locale.ENGLISH;
        }
        switch (str) {
            case "Chinese":
                return Locale.SIMPLIFIED_CHINESE;
            case "Russian":
                return new Locale("ru");
            case "Hindi":
                return new Locale("hi");
            case "Turkish":
                return new Locale("tr");
            case "Kurdish":
                return new Locale("ckb");
            case "Arabic":
                return new Locale("ar");
            default:
                return Locale.ENGLISH;
        }
    }

    public static Context OooO0o(Context context, Locale locale) {
        Locale.setDefault(locale);
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        int i = Build.VERSION.SDK_INT;
        configuration.setLocale(locale);
        if (i < 24) {
            return context.createConfigurationContext(configuration);
        }
        OO00000.OooO00o();
        configuration.setLocales(Oo0000.OooO00o(new Locale[]{locale}));
        return context.createConfigurationContext(configuration);
    }

    public static void OooO0o0(Context context, String str) {
        context.getSharedPreferences(OooO00o, 0).edit().putString(OooO0O0, str).putBoolean(OooO0OO, true).apply();
    }
}
