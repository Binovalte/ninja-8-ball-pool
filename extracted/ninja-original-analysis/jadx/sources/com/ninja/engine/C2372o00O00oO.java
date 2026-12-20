package com.ninja.engine;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.o00O00oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2372o00O00oO implements InterfaceC2377o00O0O0o<PointF, PointF> {
    public final C2366o00O000o OooO00o;
    public final C2366o00O000o OooO0O0;

    public C2372o00O00oO(C2366o00O000o c2366o00O000o, C2366o00O000o c2366o00O000o2) {
        this.OooO00o = c2366o00O000o;
        this.OooO0O0 = c2366o00O000o2;
    }

    @Override // com.ninja.engine.InterfaceC2377o00O0O0o
    public o0OO00OO<PointF, PointF> OooO00o() {
        return new C0486Bu(this.OooO00o.OooO00o(), this.OooO0O0.OooO00o());
    }

    @Override // com.ninja.engine.InterfaceC2377o00O0O0o
    public List<O0<PointF>> OooO0O0() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // com.ninja.engine.InterfaceC2377o00O0O0o
    public boolean OooO0OO() {
        return this.OooO00o.OooO0OO() && this.OooO0O0.OooO0OO();
    }
}
