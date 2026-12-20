package com.ninja.engine;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.r7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5066r7 {
    public ArrayList<C1801iB> OooO00o = new ArrayList<>();
    public ArrayList<C3802oOo00ooo> OooO0O0 = new ArrayList<>();

    public void OooO00o(C3802oOo00ooo c3802oOo00ooo) {
        this.OooO0O0.add(c3802oOo00ooo);
    }

    public void OooO0O0(C1801iB c1801iB) {
        this.OooO00o.add(c1801iB);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("{\n");
        if (!this.OooO00o.isEmpty()) {
            sb.append("Transitions:{\n");
            Iterator<C1801iB> it = this.OooO00o.iterator();
            while (it.hasNext()) {
                sb.append(it.next().toString());
            }
            sb.append("},\n");
        }
        if (!this.OooO0O0.isEmpty()) {
            sb.append("ConstraintSets:{\n");
            Iterator<C3802oOo00ooo> it2 = this.OooO0O0.iterator();
            while (it2.hasNext()) {
                sb.append(it2.next().toString());
            }
            sb.append("},\n");
        }
        sb.append("}\n");
        return sb.toString();
    }
}
