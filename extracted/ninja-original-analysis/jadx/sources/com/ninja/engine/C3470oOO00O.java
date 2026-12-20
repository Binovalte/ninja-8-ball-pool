package com.ninja.engine;

import android.graphics.PointF;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oOO00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3470oOO00O implements InterfaceC2377o00O0O0o<PointF, PointF> {
    public final List<O0<PointF>> OooO00o;

    public C3470oOO00O() {
        this.OooO00o = Collections.singletonList(new O0(new PointF(0.0f, 0.0f)));
    }

    @Override // com.ninja.engine.InterfaceC2377o00O0O0o
    public o0OO00OO<PointF, PointF> OooO00o() {
        return this.OooO00o.get(0).OooO0oo() ? new C2201ng(this.OooO00o) : new C0653Id(this.OooO00o);
    }

    @Override // com.ninja.engine.InterfaceC2377o00O0O0o
    public List<O0<PointF>> OooO0O0() {
        return this.OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC2377o00O0O0o
    public boolean OooO0OO() {
        return this.OooO00o.size() == 1 && this.OooO00o.get(0).OooO0oo();
    }

    public C3470oOO00O(List<O0<PointF>> list) {
        this.OooO00o = list;
    }
}
