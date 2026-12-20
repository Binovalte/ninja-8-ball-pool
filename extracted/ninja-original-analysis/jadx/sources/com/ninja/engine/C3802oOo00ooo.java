package com.ninja.engine;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oOo00ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3802oOo00ooo {
    public final String OooO00o;
    public ArrayList<C3353oO0OoooO> OooO0O0 = new ArrayList<>();
    public ArrayList<C4440ooO0O0oO> OooO0OO = new ArrayList<>();

    public C3802oOo00ooo(String str) {
        this.OooO00o = str;
    }

    public void OooO00o(C3353oO0OoooO c3353oO0OoooO) {
        this.OooO0O0.add(c3353oO0OoooO);
    }

    public void OooO0O0(C4440ooO0O0oO c4440ooO0O0oO) {
        this.OooO0OO.add(c4440ooO0O0oO);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.OooO00o + ":{\n");
        if (!this.OooO0O0.isEmpty()) {
            Iterator<C3353oO0OoooO> it = this.OooO0O0.iterator();
            while (it.hasNext()) {
                sb.append(it.next().toString());
            }
        }
        if (!this.OooO0OO.isEmpty()) {
            Iterator<C4440ooO0O0oO> it2 = this.OooO0OO.iterator();
            while (it2.hasNext()) {
                sb.append(it2.next().toString());
            }
        }
        sb.append("},\n");
        return sb.toString();
    }
}
