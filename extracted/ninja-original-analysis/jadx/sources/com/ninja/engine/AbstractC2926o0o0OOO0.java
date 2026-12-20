package com.ninja.engine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.o0o0OOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2926o0o0OOO0 extends C4440ooO0O0oO {
    public static final Map<OooO0O0, String> OooO;
    public OooO0O0 OooO0oO;
    public ArrayList<C1770hl> OooO0oo;

    /* JADX INFO: renamed from: com.ninja.engine.o0o0OOO0$OooO00o */
    public class OooO00o {
        public final C3353oO0OoooO.OooO0o OooO00o;
        public int OooO0OO;
        public C3353oO0OoooO.OooO00o OooO0O0 = null;
        public int OooO0Oo = Integer.MIN_VALUE;

        public OooO00o(C3353oO0OoooO.OooO0o oooO0o) {
            this.OooO00o = oooO0o;
        }

        public void OooO00o(StringBuilder sb) {
            if (this.OooO0O0 != null) {
                sb.append(this.OooO00o.toString().toLowerCase());
                sb.append(":");
                sb.append(this);
                sb.append(",\n");
            }
        }

        public String OooO0O0() {
            return AbstractC2926o0o0OOO0.this.OooO00o;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("[");
            if (this.OooO0O0 != null) {
                sb.append("'");
                sb.append(this.OooO0O0.OooO0O0());
                sb.append("',");
                sb.append("'");
                sb.append(this.OooO0O0.OooO00o.toString().toLowerCase());
                sb.append("'");
            }
            if (this.OooO0OO != 0) {
                sb.append(",");
                sb.append(this.OooO0OO);
            }
            if (this.OooO0Oo != Integer.MIN_VALUE) {
                if (this.OooO0OO == 0) {
                    sb.append(",0,");
                } else {
                    sb.append(",");
                }
                sb.append(this.OooO0Oo);
            }
            sb.append("]");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o0OOO0$OooO0O0 */
    public enum OooO0O0 {
        PACKED,
        SPREAD,
        SPREAD_INSIDE
    }

    static {
        HashMap map = new HashMap();
        OooO = map;
        map.put(OooO0O0.SPREAD, "'spread'");
        map.put(OooO0O0.SPREAD_INSIDE, "'spread_inside'");
        map.put(OooO0O0.PACKED, "'packed'");
    }

    public AbstractC2926o0o0OOO0(String str) {
        super(str, new C4440ooO0O0oO.OooO00o(""));
        this.OooO0oO = null;
        this.OooO0oo = new ArrayList<>();
    }

    public OooO0O0 OooO() {
        return this.OooO0oO;
    }

    public AbstractC2926o0o0OOO0 OooO0oO(C1770hl c1770hl) {
        this.OooO0oo.add(c1770hl);
        this.OooO0Oo.put("contains", OooOO0());
        return this;
    }

    public AbstractC2926o0o0OOO0 OooO0oo(String str) {
        return OooO0oO(C1770hl.OooO0oO(str));
    }

    public String OooOO0() {
        if (this.OooO0oo.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder("[");
        Iterator<C1770hl> it = this.OooO0oo.iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
        }
        sb.append("]");
        return sb.toString();
    }

    public void OooOO0O(OooO0O0 oooO0O0) {
        this.OooO0oO = oooO0O0;
        this.OooO0Oo.put("style", OooO.get(oooO0O0));
    }
}
