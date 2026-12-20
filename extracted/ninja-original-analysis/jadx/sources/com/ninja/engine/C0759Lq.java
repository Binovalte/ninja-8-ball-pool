package com.ninja.engine;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.Lq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0759Lq {
    public final List<C3381oO0o0o0o> OooO00o;
    public PointF OooO0O0;
    public boolean OooO0OO;

    public C0759Lq() {
        this.OooO00o = new ArrayList();
    }

    public List<C3381oO0o0o0o> OooO00o() {
        return this.OooO00o;
    }

    public PointF OooO0O0() {
        return this.OooO0O0;
    }

    public void OooO0OO(C0759Lq c0759Lq, C0759Lq c0759Lq2, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        if (this.OooO0O0 == null) {
            this.OooO0O0 = new PointF();
        }
        this.OooO0OO = c0759Lq.OooO0Oo() || c0759Lq2.OooO0Oo();
        if (c0759Lq.OooO00o().size() != c0759Lq2.OooO00o().size()) {
            C3487oOO00oo0.OooO0o0("Curves must have the same number of control points. Shape 1: " + c0759Lq.OooO00o().size() + "\tShape 2: " + c0759Lq2.OooO00o().size());
        }
        int iMin = Math.min(c0759Lq.OooO00o().size(), c0759Lq2.OooO00o().size());
        if (this.OooO00o.size() < iMin) {
            for (int size = this.OooO00o.size(); size < iMin; size++) {
                this.OooO00o.add(new C3381oO0o0o0o());
            }
        } else if (this.OooO00o.size() > iMin) {
            for (int size2 = this.OooO00o.size() - 1; size2 >= iMin; size2--) {
                List<C3381oO0o0o0o> list = this.OooO00o;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFOooO0O0 = c0759Lq.OooO0O0();
        PointF pointFOooO0O1 = c0759Lq2.OooO0O0();
        OooO0o0(A6.OooOO0O(pointFOooO0O0.x, pointFOooO0O1.x, f), A6.OooOO0O(pointFOooO0O0.y, pointFOooO0O1.y, f));
        for (int size3 = this.OooO00o.size() - 1; size3 >= 0; size3--) {
            C3381oO0o0o0o c3381oO0o0o0o = c0759Lq.OooO00o().get(size3);
            C3381oO0o0o0o c3381oO0o0o0o2 = c0759Lq2.OooO00o().get(size3);
            PointF pointFOooO00o = c3381oO0o0o0o.OooO00o();
            PointF pointFOooO0O2 = c3381oO0o0o0o.OooO0O0();
            PointF pointFOooO0OO = c3381oO0o0o0o.OooO0OO();
            PointF pointFOooO00o2 = c3381oO0o0o0o2.OooO00o();
            PointF pointFOooO0O3 = c3381oO0o0o0o2.OooO0O0();
            PointF pointFOooO0OO2 = c3381oO0o0o0o2.OooO0OO();
            this.OooO00o.get(size3).OooO0Oo(A6.OooOO0O(pointFOooO00o.x, pointFOooO00o2.x, f), A6.OooOO0O(pointFOooO00o.y, pointFOooO00o2.y, f));
            this.OooO00o.get(size3).OooO0o0(A6.OooOO0O(pointFOooO0O2.x, pointFOooO0O3.x, f), A6.OooOO0O(pointFOooO0O2.y, pointFOooO0O3.y, f));
            this.OooO00o.get(size3).OooO0o(A6.OooOO0O(pointFOooO0OO.x, pointFOooO0OO2.x, f), A6.OooOO0O(pointFOooO0OO.y, pointFOooO0OO2.y, f));
        }
    }

    public boolean OooO0Oo() {
        return this.OooO0OO;
    }

    public final void OooO0o0(float f, float f2) {
        if (this.OooO0O0 == null) {
            this.OooO0O0 = new PointF();
        }
        this.OooO0O0.set(f, f2);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.OooO00o.size() + "closed=" + this.OooO0OO + '}';
    }

    public C0759Lq(PointF pointF, boolean z, List<C3381oO0o0o0o> list) {
        this.OooO0O0 = pointF;
        this.OooO0OO = z;
        this.OooO00o = new ArrayList(list);
    }
}
