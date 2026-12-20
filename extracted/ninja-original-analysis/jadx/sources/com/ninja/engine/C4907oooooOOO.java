package com.ninja.engine;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oooooOOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4907oooooOOO {
    public ArrayList<O000000> OooO00o = new ArrayList<>();

    public void OooO00o(O000000 o000000) {
        this.OooO00o.add(o000000);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.OooO00o.isEmpty()) {
            sb.append("keyFrames:{\n");
            Iterator<O000000> it = this.OooO00o.iterator();
            while (it.hasNext()) {
                sb.append(it.next().toString());
            }
            sb.append("},\n");
        }
        return sb.toString();
    }
}
