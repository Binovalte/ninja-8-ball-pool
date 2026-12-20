package com.ninja.engine;

import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: renamed from: com.ninja.engine.Bu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0486Bu extends o0OO00OO<PointF, PointF> {
    public final PointF OooO;
    public final PointF OooOO0;
    public final o0OO00OO<Float, Float> OooOO0O;
    public final o0OO00OO<Float, Float> OooOO0o;

    @InterfaceC0711Ka
    public F<Float> OooOOO;

    @InterfaceC0711Ka
    public F<Float> OooOOO0;

    public C0486Bu(o0OO00OO<Float, Float> o0oo00oo, o0OO00OO<Float, Float> o0oo00oo2) {
        super(Collections.emptyList());
        this.OooO = new PointF();
        this.OooOO0 = new PointF();
        this.OooOO0O = o0oo00oo;
        this.OooOO0o = o0oo00oo2;
        OooOOO0(OooO0o());
    }

    @Override // com.ninja.engine.o0OO00OO
    public void OooOOO0(float f) {
        this.OooOO0O.OooOOO0(f);
        this.OooOO0o.OooOOO0(f);
        this.OooO.set(this.OooOO0O.OooO0oo().floatValue(), this.OooOO0o.OooO0oo().floatValue());
        for (int i = 0; i < this.OooO00o.size(); i++) {
            this.OooO00o.get(i).OooO00o();
        }
    }

    @Override // com.ninja.engine.o0OO00OO
    /* JADX INFO: renamed from: OooOOOo, reason: merged with bridge method [inline-methods] */
    public PointF OooO0oo() {
        return OooO(null, 0.0f);
    }

    public void OooOOo(@InterfaceC0711Ka F<Float> f) {
        F<Float> f2 = this.OooOOO0;
        if (f2 != null) {
            f2.OooO0OO(null);
        }
        this.OooOOO0 = f;
        if (f != null) {
            f.OooO0OO(this);
        }
    }

    @Override // com.ninja.engine.o0OO00OO
    /* JADX INFO: renamed from: OooOOo0, reason: merged with bridge method [inline-methods] */
    public PointF OooO(O0<PointF> o0, float f) {
        Float fOooO0O0;
        O0<Float> o0OooO0O0;
        O0<Float> o0OooO0O1;
        Float fOooO0O1 = null;
        if (this.OooOOO0 == null || (o0OooO0O1 = this.OooOO0O.OooO0O0()) == null) {
            fOooO0O0 = null;
        } else {
            float fOooO0Oo = this.OooOO0O.OooO0Oo();
            Float f2 = o0OooO0O1.OooO0oo;
            F<Float> f3 = this.OooOOO0;
            float f4 = o0OooO0O1.OooO0oO;
            fOooO0O0 = f3.OooO0O0(f4, f2 == null ? f4 : f2.floatValue(), o0OooO0O1.OooO0O0, o0OooO0O1.OooO0OO, f, f, fOooO0Oo);
        }
        if (this.OooOOO != null && (o0OooO0O0 = this.OooOO0o.OooO0O0()) != null) {
            float fOooO0Oo2 = this.OooOO0o.OooO0Oo();
            Float f5 = o0OooO0O0.OooO0oo;
            F<Float> f6 = this.OooOOO;
            float f7 = o0OooO0O0.OooO0oO;
            fOooO0O1 = f6.OooO0O0(f7, f5 == null ? f7 : f5.floatValue(), o0OooO0O0.OooO0O0, o0OooO0O0.OooO0OO, f, f, fOooO0Oo2);
        }
        if (fOooO0O0 == null) {
            this.OooOO0.set(this.OooO.x, 0.0f);
        } else {
            this.OooOO0.set(fOooO0O0.floatValue(), 0.0f);
        }
        PointF pointF = this.OooOO0;
        pointF.set(pointF.x, fOooO0O1 == null ? this.OooO.y : fOooO0O1.floatValue());
        return this.OooOO0;
    }

    public void OooOOoo(@InterfaceC0711Ka F<Float> f) {
        F<Float> f2 = this.OooOOO;
        if (f2 != null) {
            f2.OooO0OO(null);
        }
        this.OooOOO = f;
        if (f != null) {
            f.OooO0OO(this);
        }
    }
}
