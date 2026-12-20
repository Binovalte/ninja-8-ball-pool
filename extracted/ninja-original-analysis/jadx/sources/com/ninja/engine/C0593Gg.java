package com.ninja.engine;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.Gg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0593Gg {
    public final Map<C0622Hg, Integer> OooO00o;
    public final List<C0622Hg> OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;

    public C0593Gg(Map<C0622Hg, Integer> map) {
        this.OooO00o = map;
        this.OooO0O0 = new ArrayList(map.keySet());
        Iterator<Integer> it = map.values().iterator();
        while (it.hasNext()) {
            this.OooO0OO += it.next().intValue();
        }
    }

    public int OooO00o() {
        return this.OooO0OO;
    }

    public boolean OooO0O0() {
        return this.OooO0OO == 0;
    }

    public C0622Hg OooO0OO() {
        C0622Hg c0622Hg = this.OooO0O0.get(this.OooO0Oo);
        Integer num = this.OooO00o.get(c0622Hg);
        if (num.intValue() == 1) {
            this.OooO00o.remove(c0622Hg);
            this.OooO0O0.remove(this.OooO0Oo);
        } else {
            this.OooO00o.put(c0622Hg, Integer.valueOf(num.intValue() - 1));
        }
        this.OooO0OO--;
        this.OooO0Oo = this.OooO0O0.isEmpty() ? 0 : (this.OooO0Oo + 1) % this.OooO0O0.size();
        return c0622Hg;
    }
}
