package com.ninja.engine;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.ooO0O0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4440ooO0O0oO {
    public static final Map<OooO0O0, String> OooO0o;
    public static final Map<C3353oO0OoooO.OooO0o, String> OooO0o0;
    public final String OooO00o;
    public OooO00o OooO0O0;
    public String OooO0OO;
    public Map<String, String> OooO0Oo;

    /* JADX INFO: renamed from: com.ninja.engine.ooO0O0oO$OooO00o */
    public static final class OooO00o {
        public final String OooO00o;

        public OooO00o(String str) {
            this.OooO00o = str;
        }

        public String toString() {
            return this.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooO0O0oO$OooO0O0 */
    public enum OooO0O0 {
        VERTICAL_GUIDELINE,
        HORIZONTAL_GUIDELINE,
        VERTICAL_CHAIN,
        HORIZONTAL_CHAIN,
        BARRIER
    }

    static {
        HashMap map = new HashMap();
        OooO0o0 = map;
        map.put(C3353oO0OoooO.OooO0o.LEFT, "'left'");
        map.put(C3353oO0OoooO.OooO0o.RIGHT, "'right'");
        map.put(C3353oO0OoooO.OooO0o.TOP, "'top'");
        map.put(C3353oO0OoooO.OooO0o.BOTTOM, "'bottom'");
        map.put(C3353oO0OoooO.OooO0o.START, "'start'");
        map.put(C3353oO0OoooO.OooO0o.END, "'end'");
        map.put(C3353oO0OoooO.OooO0o.BASELINE, "'baseline'");
        HashMap map2 = new HashMap();
        OooO0o = map2;
        map2.put(OooO0O0.VERTICAL_GUIDELINE, "vGuideline");
        map2.put(OooO0O0.HORIZONTAL_GUIDELINE, "hGuideline");
        map2.put(OooO0O0.VERTICAL_CHAIN, "vChain");
        map2.put(OooO0O0.HORIZONTAL_CHAIN, "hChain");
        map2.put(OooO0O0.BARRIER, "barrier");
    }

    public C4440ooO0O0oO(String str, OooO00o oooO00o) {
        this.OooO0O0 = null;
        this.OooO0Oo = new HashMap();
        this.OooO00o = str;
        this.OooO0O0 = oooO00o;
    }

    public static void OooO0o(String[] strArr) {
        System.out.println(new C2675o0O0oo0("abc", "['a1', 'b2']").toString());
    }

    public void OooO00o(Map<String, String> map, StringBuilder sb) {
        if (map.isEmpty()) {
            return;
        }
        for (String str : map.keySet()) {
            sb.append(str);
            sb.append(":");
            sb.append(map.get(str));
            sb.append(",\n");
        }
    }

    public Map<String, String> OooO0O0() {
        String str = this.OooO0OO;
        if (str == null || str.length() == 0) {
            return null;
        }
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder();
        String string = "";
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.OooO0OO.length(); i3++) {
            char cCharAt = this.OooO0OO.charAt(i3);
            if (cCharAt == ':') {
                string = sb.toString();
                sb.setLength(0);
            } else if (cCharAt == ',' && i == 0 && i2 == 0) {
                map.put(string, sb.toString());
                sb.setLength(0);
                string = "";
            } else if (cCharAt != ' ') {
                if (cCharAt == '[') {
                    i++;
                } else if (cCharAt == ']') {
                    i--;
                } else if (cCharAt == '{') {
                    i2++;
                } else if (cCharAt == '}') {
                    i2--;
                }
                sb.append(cCharAt);
            }
        }
        map.put(string, sb.toString());
        return map;
    }

    public String OooO0OO() {
        return this.OooO0OO;
    }

    public String OooO0Oo() {
        return this.OooO00o;
    }

    public OooO00o OooO0o0() {
        return this.OooO0O0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.OooO00o + ":{\n");
        if (this.OooO0O0 != null) {
            sb.append("type:'");
            sb.append(this.OooO0O0.toString());
            sb.append("',\n");
        }
        Map<String, String> map = this.OooO0Oo;
        if (map != null) {
            OooO00o(map, sb);
        }
        sb.append("},\n");
        return sb.toString();
    }

    public C4440ooO0O0oO(String str, OooO00o oooO00o, String str2) {
        this.OooO0O0 = null;
        this.OooO0Oo = new HashMap();
        this.OooO00o = str;
        this.OooO0O0 = oooO00o;
        this.OooO0OO = str2;
        this.OooO0Oo = OooO0O0();
    }
}
