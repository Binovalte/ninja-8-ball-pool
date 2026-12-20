package com.ninja.engine;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: renamed from: com.ninja.engine.ie, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1825ie {

    /* JADX INFO: renamed from: com.ninja.engine.ie$OooO00o */
    @InterfaceC1300am(26)
    public static class OooO00o {
        public static float[] OooO00o(Path path, float f) {
            return path.approximate(f);
        }
    }

    @InterfaceC1300am(26)
    @InterfaceC1485da
    public static Collection<C1227Zd> OooO00o(@InterfaceC1485da Path path) {
        return OooO0O0(path, 0.5f);
    }

    @InterfaceC1300am(26)
    @InterfaceC1485da
    public static Collection<C1227Zd> OooO0O0(@InterfaceC1485da Path path, @InterfaceC4054oo000OO(from = 0.0d) float f) {
        float[] fArrOooO00o = OooO00o.OooO00o(path, f);
        int length = fArrOooO00o.length / 3;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 1; i < length; i++) {
            int i2 = i * 3;
            int i3 = (i - 1) * 3;
            float f2 = fArrOooO00o[i2];
            float f3 = fArrOooO00o[i2 + 1];
            float f4 = fArrOooO00o[i2 + 2];
            float f5 = fArrOooO00o[i3];
            float f6 = fArrOooO00o[i3 + 1];
            float f7 = fArrOooO00o[i3 + 2];
            if (f2 != f5 && (f3 != f6 || f4 != f7)) {
                arrayList.add(new C1227Zd(new PointF(f6, f7), f5, new PointF(f3, f4), f2));
            }
        }
        return arrayList;
    }
}
