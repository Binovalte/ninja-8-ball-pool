package com.ninja.engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class OO000O implements OO000O0 {
    public final Locale[] OooO00o;

    @InterfaceC1485da
    public final String OooO0O0;
    public static final Locale[] OooO0OO = new Locale[0];
    public static final Locale OooO0Oo = new Locale("en", "XA");
    public static final Locale OooO0o0 = new Locale("ar", "XB");
    public static final Locale OooO0o = oO0000OO.OooO0O0("en-Latn");

    @InterfaceC1300am(21)
    public static class OooO00o {
        public static String OooO00o(Locale locale) {
            return locale.getScript();
        }
    }

    public OO000O(@InterfaceC1485da Locale... localeArr) {
        String string;
        if (localeArr.length == 0) {
            this.OooO00o = OooO0OO;
            string = "";
        } else {
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < localeArr.length; i++) {
                Locale locale = localeArr[i];
                if (locale == null) {
                    throw new NullPointerException("list[" + i + "] is null");
                }
                if (!hashSet.contains(locale)) {
                    Locale locale2 = (Locale) locale.clone();
                    arrayList.add(locale2);
                    OooOO0O(sb, locale2);
                    if (i < localeArr.length - 1) {
                        sb.append(',');
                    }
                    hashSet.add(locale2);
                }
            }
            this.OooO00o = (Locale[]) arrayList.toArray(new Locale[0]);
            string = sb.toString();
        }
        this.OooO0O0 = string;
    }

    public static boolean OooO(Locale locale) {
        return OooO0Oo.equals(locale) || OooO0o0.equals(locale);
    }

    public static String OooO0oo(Locale locale) {
        String strOooO00o = OooO00o.OooO00o(locale);
        return !strOooO00o.isEmpty() ? strOooO00o : "";
    }

    @InterfaceC4663ooOoOooO(from = 0, to = 1)
    public static int OooOO0(Locale locale, Locale locale2) {
        if (locale.equals(locale2)) {
            return 1;
        }
        if (!locale.getLanguage().equals(locale2.getLanguage()) || OooO(locale) || OooO(locale2)) {
            return 0;
        }
        String strOooO0oo = OooO0oo(locale);
        if (!strOooO0oo.isEmpty()) {
            return strOooO0oo.equals(OooO0oo(locale2)) ? 1 : 0;
        }
        String country = locale.getCountry();
        return (country.isEmpty() || country.equals(locale2.getCountry())) ? 1 : 0;
    }

    @PH
    public static void OooOO0O(StringBuilder sb, Locale locale) {
        sb.append(locale.getLanguage());
        String country = locale.getCountry();
        if (country == null || country.isEmpty()) {
            return;
        }
        sb.append('-');
        sb.append(locale.getCountry());
    }

    @Override // com.ninja.engine.OO000O0
    public int OooO00o(Locale locale) {
        int i = 0;
        while (true) {
            Locale[] localeArr = this.OooO00o;
            if (i >= localeArr.length) {
                return -1;
            }
            if (localeArr[i].equals(locale)) {
                return i;
            }
            i++;
        }
    }

    @Override // com.ninja.engine.OO000O0
    public String OooO0O0() {
        return this.OooO0O0;
    }

    @Override // com.ninja.engine.OO000O0
    @InterfaceC0711Ka
    public Object OooO0OO() {
        return null;
    }

    @Override // com.ninja.engine.OO000O0
    public Locale OooO0Oo(@InterfaceC1485da String[] strArr) {
        return OooO0o0(Arrays.asList(strArr), false);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001e  */
    public final int OooO0o(Collection<String> collection, boolean z) {
        int iOooO0oO;
        Locale[] localeArr = this.OooO00o;
        if (localeArr.length == 1) {
            return 0;
        }
        if (localeArr.length == 0) {
            return -1;
        }
        if (z) {
            iOooO0oO = OooO0oO(OooO0o);
            if (iOooO0oO == 0) {
                return 0;
            }
            if (iOooO0oO >= Integer.MAX_VALUE) {
                iOooO0oO = Integer.MAX_VALUE;
            }
        } else {
            iOooO0oO = Integer.MAX_VALUE;
        }
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            int iOooO0oO2 = OooO0oO(oO0000OO.OooO0O0(it.next()));
            if (iOooO0oO2 == 0) {
                return 0;
            }
            if (iOooO0oO2 < iOooO0oO) {
                iOooO0oO = iOooO0oO2;
            }
        }
        if (iOooO0oO == Integer.MAX_VALUE) {
            return 0;
        }
        return iOooO0oO;
    }

    public final Locale OooO0o0(Collection<String> collection, boolean z) {
        int iOooO0o = OooO0o(collection, z);
        if (iOooO0o == -1) {
            return null;
        }
        return this.OooO00o[iOooO0o];
    }

    public final int OooO0oO(Locale locale) {
        int i = 0;
        while (true) {
            Locale[] localeArr = this.OooO00o;
            if (i >= localeArr.length) {
                return Integer.MAX_VALUE;
            }
            if (OooOO0(locale, localeArr[i]) > 0) {
                return i;
            }
            i++;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OO000O)) {
            return false;
        }
        Locale[] localeArr = ((OO000O) obj).OooO00o;
        if (this.OooO00o.length != localeArr.length) {
            return false;
        }
        int i = 0;
        while (true) {
            Locale[] localeArr2 = this.OooO00o;
            if (i >= localeArr2.length) {
                return true;
            }
            if (!localeArr2[i].equals(localeArr[i])) {
                return false;
            }
            i++;
        }
    }

    @Override // com.ninja.engine.OO000O0
    public Locale get(int i) {
        if (i >= 0) {
            Locale[] localeArr = this.OooO00o;
            if (i < localeArr.length) {
                return localeArr[i];
            }
        }
        return null;
    }

    public int hashCode() {
        int iHashCode = 1;
        for (Locale locale : this.OooO00o) {
            iHashCode = (iHashCode * 31) + locale.hashCode();
        }
        return iHashCode;
    }

    @Override // com.ninja.engine.OO000O0
    public boolean isEmpty() {
        return this.OooO00o.length == 0;
    }

    @Override // com.ninja.engine.OO000O0
    public int size() {
        return this.OooO00o.length;
    }

    @InterfaceC1485da
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        int i = 0;
        while (true) {
            Locale[] localeArr = this.OooO00o;
            if (i >= localeArr.length) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(localeArr[i]);
            if (i < this.OooO00o.length - 1) {
                sb.append(',');
            }
            i++;
        }
    }
}
