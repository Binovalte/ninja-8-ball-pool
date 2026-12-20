package com.ninja.engine;

import android.text.TextUtils;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.o0OO000o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2692o0OO000o<Model> implements G6<Model, InputStream> {
    public final G6<C4334oo0o0oo0, InputStream> OooO00o;

    @InterfaceC0711Ka
    public final F6<Model, C4334oo0o0oo0> OooO0O0;

    public AbstractC2692o0OO000o(G6<C4334oo0o0oo0, InputStream> g6) {
        this(g6, null);
    }

    public static List<InterfaceC4889ooooOoO> OooO0OO(Collection<String> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(new C4334oo0o0oo0(it.next()));
        }
        return arrayList;
    }

    @Override // com.ninja.engine.G6
    @InterfaceC0711Ka
    public G6.OooO00o<InputStream> OooO0O0(@InterfaceC1485da Model model, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        F6<Model, C4334oo0o0oo0> f6 = this.OooO0O0;
        C4334oo0o0oo0 c4334oo0o0oo0OooO0O0 = f6 != null ? f6.OooO0O0(model, i, i2) : null;
        if (c4334oo0o0oo0OooO0O0 == null) {
            String strOooO0o = OooO0o(model, i, i2, c0466Bc);
            if (TextUtils.isEmpty(strOooO0o)) {
                return null;
            }
            C4334oo0o0oo0 c4334oo0o0oo0 = new C4334oo0o0oo0(strOooO0o, OooO0o0(model, i, i2, c0466Bc));
            F6<Model, C4334oo0o0oo0> f7 = this.OooO0O0;
            if (f7 != null) {
                f7.OooO0OO(model, i, i2, c4334oo0o0oo0);
            }
            c4334oo0o0oo0OooO0O0 = c4334oo0o0oo0;
        }
        List<String> listOooO0Oo = OooO0Oo(model, i, i2, c0466Bc);
        G6.OooO00o<InputStream> oooO00oOooO0O0 = this.OooO00o.OooO0O0(c4334oo0o0oo0OooO0O0, i, i2, c0466Bc);
        return (oooO00oOooO0O0 == null || listOooO0Oo.isEmpty()) ? oooO00oOooO0O0 : new G6.OooO00o<>(oooO00oOooO0O0.OooO00o, OooO0OO(listOooO0Oo), oooO00oOooO0O0.OooO0OO);
    }

    public List<String> OooO0Oo(Model model, int i, int i2, C0466Bc c0466Bc) {
        return Collections.emptyList();
    }

    public abstract String OooO0o(Model model, int i, int i2, C0466Bc c0466Bc);

    @InterfaceC0711Ka
    public InterfaceC4434ooO0O0O OooO0o0(Model model, int i, int i2, C0466Bc c0466Bc) {
        return InterfaceC4434ooO0O0O.OooO0O0;
    }

    public AbstractC2692o0OO000o(G6<C4334oo0o0oo0, InputStream> g6, @InterfaceC0711Ka F6<Model, C4334oo0o0oo0> f6) {
        this.OooO00o = g6;
        this.OooO0O0 = f6;
    }
}
