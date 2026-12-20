package com.ninja.engine;

import android.os.PersistableBundle;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.Wf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nPersistableBundle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersistableBundle.kt\nandroidx/core/os/PersistableBundleKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,152:1\n13579#2,2:153\n*S KotlinDebug\n*F\n+ 1 PersistableBundle.kt\nandroidx/core/os/PersistableBundleKt\n*L\n34#1:153,2\n*E\n"})
public final class C1147Wf {
    @InterfaceC1300am(21)
    @InterfaceC1993ka
    public static final PersistableBundle OooO00o() {
        return C1098Uf.OooO00o(0);
    }

    @InterfaceC1300am(21)
    @InterfaceC1993ka
    public static final PersistableBundle OooO0O0(@InterfaceC1993ka C1996kd<String, ? extends Object>... c1996kdArr) {
        PersistableBundle persistableBundleOooO00o = C1098Uf.OooO00o(c1996kdArr.length);
        for (C1996kd<String, ? extends Object> c1996kd : c1996kdArr) {
            C1098Uf.OooO0O0(persistableBundleOooO00o, c1996kd.OooO00o(), c1996kd.OooO0O0());
        }
        return persistableBundleOooO00o;
    }

    @InterfaceC1300am(21)
    @InterfaceC1993ka
    public static final PersistableBundle OooO0OO(@InterfaceC1993ka Map<String, ? extends Object> map) {
        PersistableBundle persistableBundleOooO00o = C1098Uf.OooO00o(map.size());
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            C1098Uf.OooO0O0(persistableBundleOooO00o, entry.getKey(), entry.getValue());
        }
        return persistableBundleOooO00o;
    }
}
