package com.ninja.engine;

import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.Mq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0788Mq implements AF<C0759Lq> {
    public static final C0788Mq OooO00o = new C0788Mq();
    public static final AbstractC4798oooOOoo0.OooO00o OooO0O0 = AbstractC4798oooOOoo0.OooO00o.OooO00o("c", "v", "i", "o");

    @Override // com.ninja.engine.AF
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public C0759Lq OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, float f) throws IOException {
        if (abstractC4798oooOOoo0.OooOoOO() == AbstractC4798oooOOoo0.OooO0O0.BEGIN_ARRAY) {
            abstractC4798oooOOoo0.OooO0O0();
        }
        abstractC4798oooOOoo0.OooO0OO();
        List<PointF> listOooO0o = null;
        List<PointF> listOooO0o2 = null;
        List<PointF> listOooO0o3 = null;
        boolean zOooOO0O = false;
        while (abstractC4798oooOOoo0.OooOO0()) {
            int iOooo0O0 = abstractC4798oooOOoo0.Oooo0O0(OooO0O0);
            if (iOooo0O0 == 0) {
                zOooOO0O = abstractC4798oooOOoo0.OooOO0O();
            } else if (iOooo0O0 == 1) {
                listOooO0o = C4808oooOoOO.OooO0o(abstractC4798oooOOoo0, f);
            } else if (iOooo0O0 == 2) {
                listOooO0o2 = C4808oooOoOO.OooO0o(abstractC4798oooOOoo0, f);
            } else if (iOooo0O0 != 3) {
                abstractC4798oooOOoo0.Oooo0OO();
                abstractC4798oooOOoo0.OoooO0O();
            } else {
                listOooO0o3 = C4808oooOoOO.OooO0o(abstractC4798oooOOoo0, f);
            }
        }
        abstractC4798oooOOoo0.OooO0o0();
        if (abstractC4798oooOOoo0.OooOoOO() == AbstractC4798oooOOoo0.OooO0O0.END_ARRAY) {
            abstractC4798oooOOoo0.OooO0Oo();
        }
        if (listOooO0o == null || listOooO0o2 == null || listOooO0o3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listOooO0o.isEmpty()) {
            return new C0759Lq(new PointF(), false, Collections.emptyList());
        }
        int size = listOooO0o.size();
        PointF pointF = listOooO0o.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i = 1; i < size; i++) {
            PointF pointF2 = listOooO0o.get(i);
            int i2 = i - 1;
            arrayList.add(new C3381oO0o0o0o(A6.OooO00o(listOooO0o.get(i2), listOooO0o3.get(i2)), A6.OooO00o(pointF2, listOooO0o2.get(i)), pointF2));
        }
        if (zOooOO0O) {
            PointF pointF3 = listOooO0o.get(0);
            int i3 = size - 1;
            arrayList.add(new C3381oO0o0o0o(A6.OooO00o(listOooO0o.get(i3), listOooO0o3.get(i3)), A6.OooO00o(pointF3, listOooO0o2.get(0)), pointF3));
        }
        return new C0759Lq(pointF, zOooOO0O, arrayList);
    }
}
