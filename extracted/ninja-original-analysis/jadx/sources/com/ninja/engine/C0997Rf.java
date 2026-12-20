package com.ninja.engine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.Rf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0997Rf {
    public boolean OooO00o = false;
    public final Set<OooO0O0> OooO0O0 = new C2578o00ooooo();
    public final Map<String, L5> OooO0OO = new HashMap();
    public final Comparator<C2060ld<String, Float>> OooO0Oo = new OooO00o();

    /* JADX INFO: renamed from: com.ninja.engine.Rf$OooO00o */
    public class OooO00o implements Comparator<C2060ld<String, Float>> {
        public OooO00o() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public int compare(C2060ld<String, Float> c2060ld, C2060ld<String, Float> c2060ld2) {
            float fFloatValue = c2060ld.OooO0O0.floatValue();
            float fFloatValue2 = c2060ld2.OooO0O0.floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Rf$OooO0O0 */
    public interface OooO0O0 {
        void OooO00o(float f);
    }

    public void OooO00o(OooO0O0 oooO0O0) {
        this.OooO0O0.add(oooO0O0);
    }

    public void OooO0O0() {
        this.OooO0OO.clear();
    }

    public List<C2060ld<String, Float>> OooO0OO() {
        if (!this.OooO00o) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(this.OooO0OO.size());
        for (Map.Entry<String, L5> entry : this.OooO0OO.entrySet()) {
            arrayList.add(new C2060ld(entry.getKey(), Float.valueOf(entry.getValue().OooO0O0())));
        }
        Collections.sort(arrayList, this.OooO0Oo);
        return arrayList;
    }

    public void OooO0Oo() {
        if (this.OooO00o) {
            List<C2060ld<String, Float>> listOooO0OO = OooO0OO();
            for (int i = 0; i < listOooO0OO.size(); i++) {
                C2060ld<String, Float> c2060ld = listOooO0OO.get(i);
                String.format("\t\t%30s:%.2f", c2060ld.OooO00o, c2060ld.OooO0O0);
            }
        }
    }

    public void OooO0o(OooO0O0 oooO0O0) {
        this.OooO0O0.remove(oooO0O0);
    }

    public void OooO0o0(String str, float f) {
        if (this.OooO00o) {
            L5 l5 = this.OooO0OO.get(str);
            if (l5 == null) {
                l5 = new L5();
                this.OooO0OO.put(str, l5);
            }
            l5.OooO00o(f);
            if (str.equals("__container")) {
                Iterator<OooO0O0> it = this.OooO0O0.iterator();
                while (it.hasNext()) {
                    it.next().OooO00o(f);
                }
            }
        }
    }

    public void OooO0oO(boolean z) {
        this.OooO00o = z;
    }
}
