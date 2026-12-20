package com.ninja.engine;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.bA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1325bA {
    public static final C4386oo0ooo0 OooO0OO = new C4386oo0ooo0();
    public Map<String, Object> OooO00o;
    public final C1325bA OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.bA$OooO0O0 */
    public class OooO0O0 implements Map.Entry<String, Object> {
        public final String OooOOoo;
        public final Object OooOo00;

        public OooO0O0(String str, Object obj) {
            this.OooOOoo = str;
            this.OooOo00 = obj;
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public String getKey() {
            return this.OooOOoo;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.OooOo00;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("TOML entry values cannot be changed.");
        }
    }

    public C1325bA() {
        this(null);
    }

    public Date OooO(String str) {
        return (Date) OooO0o(str);
    }

    public boolean OooO00o(String str) {
        return OooO0o(str) != null;
    }

    public boolean OooO0O0(String str) {
        Object objOooO0o = OooO0o(str);
        return (objOooO0o == null || (objOooO0o instanceof Map) || (objOooO0o instanceof List)) ? false : true;
    }

    public boolean OooO0OO(String str) {
        Object objOooO0o = OooO0o(str);
        return objOooO0o != null && (objOooO0o instanceof Map);
    }

    public boolean OooO0Oo(String str) {
        Object objOooO0o = OooO0o(str);
        return objOooO0o != null && (objOooO0o instanceof List);
    }

    public final Object OooO0o(String str) {
        if (this.OooO00o.containsKey(str)) {
            return this.OooO00o.get(str);
        }
        Object map = new HashMap(this.OooO00o);
        for (O00000.OooO00o oooO00o : O00000.OooO0O0(str)) {
            if (oooO00o.OooO0O0 == -1 && (map instanceof Map)) {
                Map map2 = (Map) map;
                if (map2.containsKey(oooO00o.OooO0OO)) {
                    return map2.get(oooO00o.OooO0OO);
                }
            }
            map = ((Map) map).get(oooO00o.OooO00o);
            int i = oooO00o.OooO0O0;
            if (i > -1 && map != null) {
                List list = (List) map;
                if (i >= list.size()) {
                    return null;
                }
                map = list.get(oooO00o.OooO0O0);
            }
            if (map == null) {
                C1325bA c1325bA = this.OooO0O0;
                if (c1325bA != null) {
                    return c1325bA.OooO0o(str);
                }
                return null;
            }
        }
        return map;
    }

    public Set<Map.Entry<String, Object>> OooO0o0() {
        OooO0O0 oooO0O0;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry<String, Object> entry : this.OooO00o.entrySet()) {
            Class<?> cls = entry.getValue().getClass();
            if (Map.class.isAssignableFrom(cls)) {
                oooO0O0 = new OooO0O0(entry.getKey(), OooOOoo(entry.getKey()));
            } else if (List.class.isAssignableFrom(cls)) {
                List list = (List) entry.getValue();
                if (list.isEmpty() || !(list.get(0) instanceof Map)) {
                    linkedHashSet.add(new OooO0O0(entry.getKey(), list));
                } else {
                    oooO0O0 = new OooO0O0(entry.getKey(), OooOo00(entry.getKey()));
                }
            } else {
                oooO0O0 = new OooO0O0(entry.getKey(), entry.getValue());
            }
            linkedHashSet.add(oooO0O0);
        }
        return linkedHashSet;
    }

    public Boolean OooO0oO(String str) {
        return (Boolean) OooO0o(str);
    }

    public Boolean OooO0oo(String str, Boolean bool) {
        Boolean boolOooO0oO = OooO0oO(str);
        return boolOooO0oO == null ? bool : boolOooO0oO;
    }

    public Date OooOO0(String str, Date date) {
        Date dateOooO = OooO(str);
        return dateOooO == null ? date : dateOooO;
    }

    public Double OooOO0O(String str) {
        return (Double) OooO0o(str);
    }

    public Double OooOO0o(String str, Double d) {
        Double dOooOO0O = OooOO0O(str);
        return dOooOO0O == null ? d : dOooOO0O;
    }

    public <T> List<T> OooOOO(String str, List<T> list) {
        List<T> listOooOOO0 = OooOOO0(str);
        return listOooOOO0 != null ? listOooOOO0 : list;
    }

    public <T> List<T> OooOOO0(String str) {
        return (List) OooO0o(str);
    }

    public Long OooOOOO(String str) {
        return (Long) OooO0o(str);
    }

    public Long OooOOOo(String str, Long l) {
        Long lOooOOOO = OooOOOO(str);
        return lOooOOOO == null ? l : lOooOOOO;
    }

    public String OooOOo(String str, String str2) {
        String strOooOOo0 = OooOOo0(str);
        return strOooOOo0 == null ? str2 : strOooOOo0;
    }

    public String OooOOo0(String str) {
        return (String) OooO0o(str);
    }

    public C1325bA OooOOoo(String str) {
        Map map = (Map) OooO0o(str);
        if (map != null) {
            return new C1325bA(null, map);
        }
        return null;
    }

    public C1325bA OooOo(InputStream inputStream) {
        return OooOoO0(new InputStreamReader(inputStream));
    }

    public boolean OooOo0() {
        return this.OooO00o.isEmpty();
    }

    public List<C1325bA> OooOo00(String str) {
        List list = (List) OooO0o(str);
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C1325bA(null, (Map) it.next()));
        }
        return arrayList;
    }

    public C1325bA OooOo0O(C1325bA c1325bA) {
        this.OooO00o = c1325bA.OooO00o;
        return this;
    }

    public C1325bA OooOo0o(File file) {
        try {
            return OooOoO0(new InputStreamReader(new FileInputStream(file), "UTF8"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public C1325bA OooOoO(String str) throws IllegalStateException {
        C1362bn c1362bnOooO00o = C1389cA.OooO00o(str);
        if (c1362bnOooO00o.OooO00o.OooO0o0()) {
            throw new IllegalStateException(c1362bnOooO00o.OooO00o.toString());
        }
        this.OooO00o = c1362bnOooO00o.OooO0O0();
        return this;
    }

    public C1325bA OooOoO0(Reader reader) throws Throwable {
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(reader);
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                    sb.append('\n');
                }
                OooOoO(sb.toString());
                try {
                    bufferedReader2.close();
                } catch (IOException unused) {
                }
                return this;
            } catch (IOException e) {
                e = e;
                throw new RuntimeException(e);
            } catch (Throwable th) {
                th = th;
                bufferedReader = bufferedReader2;
                try {
                    bufferedReader.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
        }
    }

    public <T> T OooOoOO(Class<T> cls) {
        C4386oo0ooo0 c4386oo0ooo0 = OooO0OO;
        AbstractC4789oooOOOoo abstractC4789oooOOOooOooo000 = c4386oo0ooo0.Oooo000(OooOoo0());
        return cls == AbstractC4789oooOOOoo.class ? cls.cast(abstractC4789oooOOOooOooo000) : (T) c4386oo0ooo0.OooO(abstractC4789oooOOOooOooo000, cls);
    }

    public Map<String, Object> OooOoo0() {
        HashMap map = new HashMap(this.OooO00o);
        C1325bA c1325bA = this.OooO0O0;
        if (c1325bA != null) {
            for (Map.Entry<String, Object> entry : c1325bA.OooO00o.entrySet()) {
                if (!map.containsKey(entry.getKey())) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
        }
        return map;
    }

    public C1325bA(C1325bA c1325bA) {
        this(c1325bA, new HashMap());
    }

    public C1325bA(C1325bA c1325bA, Map<String, Object> map) {
        new HashMap();
        this.OooO00o = map;
        this.OooO0O0 = c1325bA;
    }
}
