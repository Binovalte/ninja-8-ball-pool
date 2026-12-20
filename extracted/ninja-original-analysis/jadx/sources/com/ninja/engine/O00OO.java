package com.ninja.engine;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class O00OO implements InterfaceC4434ooO0O0O {
    public final Map<String, List<O00O0OOO>> OooO0OO;
    public volatile Map<String, String> OooO0Oo;

    public static final class OooO00o {
        public static final String OooO0Oo = "User-Agent";
        public static final Map<String, List<O00O0OOO>> OooO0o;
        public static final String OooO0o0;
        public boolean OooO00o = true;
        public Map<String, List<O00O0OOO>> OooO0O0 = OooO0o;
        public boolean OooO0OO = true;

        static {
            String strOooO0oO = OooO0oO();
            OooO0o0 = strOooO0oO;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strOooO0oO)) {
                map.put("User-Agent", Collections.singletonList(new OooO0O0(strOooO0oO)));
            }
            OooO0o = Collections.unmodifiableMap(map);
        }

        @PH
        public static String OooO0oO() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i = 0; i < length; i++) {
                char cCharAt = property.charAt(i);
                if ((cCharAt <= 31 && cCharAt != '\t') || cCharAt >= 127) {
                    cCharAt = '?';
                }
                sb.append(cCharAt);
            }
            return sb.toString();
        }

        public OooO00o OooO(@InterfaceC1485da String str, @InterfaceC0711Ka String str2) {
            return OooO0oo(str, str2 == null ? null : new OooO0O0(str2));
        }

        public OooO00o OooO00o(@InterfaceC1485da String str, @InterfaceC1485da O00O0OOO o00o0ooo) {
            if (this.OooO0OO && "User-Agent".equalsIgnoreCase(str)) {
                return OooO0oo(str, o00o0ooo);
            }
            OooO0o0();
            OooO0o(str).add(o00o0ooo);
            return this;
        }

        public OooO00o OooO0O0(@InterfaceC1485da String str, @InterfaceC1485da String str2) {
            return OooO00o(str, new OooO0O0(str2));
        }

        public O00OO OooO0OO() {
            this.OooO00o = true;
            return new O00OO(this.OooO0O0);
        }

        public final Map<String, List<O00O0OOO>> OooO0Oo() {
            HashMap map = new HashMap(this.OooO0O0.size());
            for (Map.Entry<String, List<O00O0OOO>> entry : this.OooO0O0.entrySet()) {
                map.put(entry.getKey(), new ArrayList(entry.getValue()));
            }
            return map;
        }

        public final List<O00O0OOO> OooO0o(String str) {
            List<O00O0OOO> list = this.OooO0O0.get(str);
            if (list != null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            this.OooO0O0.put(str, arrayList);
            return arrayList;
        }

        public final void OooO0o0() {
            if (this.OooO00o) {
                this.OooO00o = false;
                this.OooO0O0 = OooO0Oo();
            }
        }

        public OooO00o OooO0oo(@InterfaceC1485da String str, @InterfaceC0711Ka O00O0OOO o00o0ooo) {
            OooO0o0();
            if (o00o0ooo == null) {
                this.OooO0O0.remove(str);
            } else {
                List<O00O0OOO> listOooO0o = OooO0o(str);
                listOooO0o.clear();
                listOooO0o.add(o00o0ooo);
            }
            if (this.OooO0OO && "User-Agent".equalsIgnoreCase(str)) {
                this.OooO0OO = false;
            }
            return this;
        }
    }

    public static final class OooO0O0 implements O00O0OOO {

        @InterfaceC1485da
        public final String OooO00o;

        public OooO0O0(@InterfaceC1485da String str) {
            this.OooO00o = str;
        }

        @Override // com.ninja.engine.O00O0OOO
        public String OooO00o() {
            return this.OooO00o;
        }

        public boolean equals(Object obj) {
            if (obj instanceof OooO0O0) {
                return this.OooO00o.equals(((OooO0O0) obj).OooO00o);
            }
            return false;
        }

        public int hashCode() {
            return this.OooO00o.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.OooO00o + "'}";
        }
    }

    public O00OO(Map<String, List<O00O0OOO>> map) {
        this.OooO0OO = Collections.unmodifiableMap(map);
    }

    @Override // com.ninja.engine.InterfaceC4434ooO0O0O
    public Map<String, String> OooO00o() {
        if (this.OooO0Oo == null) {
            synchronized (this) {
                try {
                    if (this.OooO0Oo == null) {
                        this.OooO0Oo = Collections.unmodifiableMap(OooO0OO());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.OooO0Oo;
    }

    @InterfaceC1485da
    public final String OooO0O0(@InterfaceC1485da List<O00O0OOO> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String strOooO00o = list.get(i).OooO00o();
            if (!TextUtils.isEmpty(strOooO00o)) {
                sb.append(strOooO00o);
                if (i != list.size() - 1) {
                    sb.append(',');
                }
            }
        }
        return sb.toString();
    }

    public final Map<String, String> OooO0OO() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<O00O0OOO>> entry : this.OooO0OO.entrySet()) {
            String strOooO0O0 = OooO0O0(entry.getValue());
            if (!TextUtils.isEmpty(strOooO0O0)) {
                map.put(entry.getKey(), strOooO0O0);
            }
        }
        return map;
    }

    public boolean equals(Object obj) {
        if (obj instanceof O00OO) {
            return this.OooO0OO.equals(((O00OO) obj).OooO0OO);
        }
        return false;
    }

    public int hashCode() {
        return this.OooO0OO.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.OooO0OO + '}';
    }
}
