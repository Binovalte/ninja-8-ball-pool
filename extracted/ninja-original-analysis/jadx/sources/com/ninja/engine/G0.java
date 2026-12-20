package com.ninja.engine;

import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class G0 implements DF {
    public static final DF OooO00o = new G0();
    public static final Pattern OooO0O0 = Pattern.compile("^.*[^A-Za-z\\d_-].*$");

    public static boolean OooO0O0(Map<?, ?> map, C2046lK c2046lK) {
        Iterator<?> it = map.keySet().iterator();
        while (it.hasNext()) {
            Object obj = map.get(it.next());
            if (obj != null) {
                DF dfOooO00o = EF.OooO00o.OooO00o(obj);
                if (dfOooO00o.OooO0OO() || dfOooO00o == C5486xh.OooO00o) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String OooO0Oo(Object obj) {
        String string = obj.toString();
        if (!OooO0O0.matcher(string).matches()) {
            return string;
        }
        return "\"" + string + "\"";
    }

    @Override // com.ninja.engine.DF
    public void OooO00o(Object obj, C2046lK c2046lK) {
        DF dfOooO00o;
        Map map = (Map) obj;
        if (OooO0O0(map, c2046lK)) {
            c2046lK.OooOOO();
        }
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                DF dfOooO00o2 = EF.OooO00o.OooO00o(value);
                if (dfOooO00o2.OooO0OO()) {
                    c2046lK.OooO0o0();
                } else if (dfOooO00o2 == C5486xh.OooO00o) {
                    c2046lK.OooO0oo(key.toString());
                }
                c2046lK.OooOO0O(OooO0Oo(key)).OooOO0O(" = ");
                dfOooO00o2.OooO00o(value, c2046lK);
                c2046lK.OooOO0('\n');
            }
        }
        for (Object obj2 : map.keySet()) {
            Object obj3 = map.get(obj2);
            if (obj3 != null && ((dfOooO00o = EF.OooO00o.OooO00o(obj3)) == this || dfOooO00o == C5292ub.OooO00o || dfOooO00o == Jx.OooO00o)) {
                dfOooO00o.OooO00o(obj3, c2046lK.OooO0o(OooO0Oo(obj2)));
            }
        }
    }

    @Override // com.ninja.engine.DF
    public boolean OooO0OO() {
        return false;
    }

    @Override // com.ninja.engine.DF
    public boolean OooO0o0(Object obj) {
        return obj instanceof Map;
    }
}
