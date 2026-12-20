package com.ninja.engine;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.o0O0oo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2675o0O0oo0 extends C4440ooO0O0oO {
    public ArrayList<C1770hl> OooO;
    public C3353oO0OoooO.OooO0o OooO0oO;
    public int OooO0oo;

    public C2675o0O0oo0(String str) {
        super(str, new C4440ooO0O0oO.OooO00o(C4440ooO0O0oO.OooO0o.get(C4440ooO0O0oO.OooO0O0.BARRIER)));
        this.OooO0oO = null;
        this.OooO0oo = Integer.MIN_VALUE;
        this.OooO = new ArrayList<>();
    }

    public C3353oO0OoooO.OooO0o OooO() {
        return this.OooO0oO;
    }

    public C2675o0O0oo0 OooO0oO(C1770hl c1770hl) {
        this.OooO.add(c1770hl);
        this.OooO0Oo.put("contains", OooOO0O());
        return this;
    }

    public C2675o0O0oo0 OooO0oo(String str) {
        return OooO0oO(C1770hl.OooO0oO(str));
    }

    public int OooOO0() {
        return this.OooO0oo;
    }

    public String OooOO0O() {
        if (this.OooO.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder("[");
        Iterator<C1770hl> it = this.OooO.iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
        }
        sb.append("]");
        return sb.toString();
    }

    public void OooOO0o(C3353oO0OoooO.OooO0o oooO0o) {
        this.OooO0oO = oooO0o;
        this.OooO0Oo.put("direction", C4440ooO0O0oO.OooO0o0.get(oooO0o));
    }

    public void OooOOO0(int i) {
        this.OooO0oo = i;
        this.OooO0Oo.put("margin", String.valueOf(i));
    }

    public C2675o0O0oo0(String str, String str2) {
        super(str, new C4440ooO0O0oO.OooO00o(C4440ooO0O0oO.OooO0o.get(C4440ooO0O0oO.OooO0O0.BARRIER)), str2);
        this.OooO0oO = null;
        this.OooO0oo = Integer.MIN_VALUE;
        this.OooO = new ArrayList<>();
        Map<String, String> mapOooO0O0 = OooO0O0();
        this.OooO0Oo = mapOooO0O0;
        if (mapOooO0O0.containsKey("contains")) {
            C1770hl.OooO00o(this.OooO0Oo.get("contains"), this.OooO);
        }
    }
}
