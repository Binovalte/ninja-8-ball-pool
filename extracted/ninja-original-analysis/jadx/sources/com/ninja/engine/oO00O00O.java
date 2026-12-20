package com.ninja.engine;

import android.os.LocaleList;
import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(24)
public final class oO00O00O {
    public static oO0000OO OooO00o(oO0000OO oo0000oo, oO0000OO oo0000oo2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = 0;
        while (i < oo0000oo.OooOO0o() + oo0000oo2.OooOO0o()) {
            Locale localeOooO0Oo = i < oo0000oo.OooOO0o() ? oo0000oo.OooO0Oo(i) : oo0000oo2.OooO0Oo(i - oo0000oo.OooOO0o());
            if (localeOooO0Oo != null) {
                linkedHashSet.add(localeOooO0Oo);
            }
            i++;
        }
        return oO0000OO.OooO00o((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    public static oO0000OO OooO0O0(LocaleList localeList, LocaleList localeList2) {
        return (localeList == null || localeList.isEmpty()) ? oO0000OO.OooO0oO() : OooO00o(oO0000OO.OooOOOO(localeList), oO0000OO.OooOOOO(localeList2));
    }

    public static oO0000OO OooO0OO(oO0000OO oo0000oo, oO0000OO oo0000oo2) {
        return (oo0000oo == null || oo0000oo.OooOO0()) ? oO0000OO.OooO0oO() : OooO00o(oo0000oo, oo0000oo2);
    }
}
