package com.ninja.engine;

import android.content.Context;
import android.os.Build;
import android.telephony.mbms.ServiceInfo;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class H5 {

    @InterfaceC1300am(28)
    public static class OooO00o {
        public static CharSequence OooO00o(Context context, ServiceInfo serviceInfo) {
            Set<Locale> namedContentLocales = serviceInfo.getNamedContentLocales();
            if (namedContentLocales.isEmpty()) {
                return null;
            }
            String[] strArr = new String[namedContentLocales.size()];
            Iterator<Locale> it = serviceInfo.getNamedContentLocales().iterator();
            int i = 0;
            while (it.hasNext()) {
                strArr[i] = it.next().toLanguageTag();
                i++;
            }
            Locale firstMatch = context.getResources().getConfiguration().getLocales().getFirstMatch(strArr);
            if (firstMatch == null) {
                return null;
            }
            return serviceInfo.getNameForLocale(firstMatch);
        }
    }

    @InterfaceC0711Ka
    public static CharSequence OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da ServiceInfo serviceInfo) {
        if (Build.VERSION.SDK_INT >= 28) {
            return OooO00o.OooO00o(context, serviceInfo);
        }
        return null;
    }
}
