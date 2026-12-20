package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oO00ooOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3254oO00ooOO implements InterfaceC3646oOOOooO0, InterfaceC0515Dd, o0OO00OO.OooO0O0, InterfaceC4916oooooo0O {
    public final C1937k OooO;
    public Paint OooO00o;
    public RectF OooO0O0;
    public final Matrix OooO0OO;
    public final Path OooO0Oo;
    public final String OooO0o;
    public final RectF OooO0o0;
    public final boolean OooO0oO;
    public final List<InterfaceC3253oO00ooO0> OooO0oo;

    @InterfaceC0711Ka
    public List<InterfaceC0515Dd> OooOO0;

    @InterfaceC0711Ka
    public DA OooOO0O;

    public C3254oO00ooOO(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo, C0963Pq c0963Pq) {
        this(c1937k, abstractC2699o0OO00oo, c0963Pq.OooO0OO(), c0963Pq.OooO0Oo(), OooO0Oo(c1937k, abstractC2699o0OO00oo, c0963Pq.OooO0O0()), OooO(c0963Pq.OooO0O0()));
    }

    @InterfaceC0711Ka
    public static C2374o00O0O0 OooO(List<InterfaceC4563ooOOOoo0> list) {
        for (int i = 0; i < list.size(); i++) {
            InterfaceC4563ooOOOoo0 interfaceC4563ooOOOoo0 = list.get(i);
            if (interfaceC4563ooOOOoo0 instanceof C2374o00O0O0) {
                return (C2374o00O0O0) interfaceC4563ooOOOoo0;
            }
        }
        return null;
    }

    public static List<InterfaceC3253oO00ooO0> OooO0Oo(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo, List<InterfaceC4563ooOOOoo0> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            InterfaceC3253oO00ooO0 interfaceC3253oO00ooO0OooO00o = list.get(i).OooO00o(c1937k, abstractC2699o0OO00oo);
            if (interfaceC3253oO00ooO0OooO00o != null) {
                arrayList.add(interfaceC3253oO00ooO0OooO00o);
            }
        }
        return arrayList;
    }

    @Override // com.ninja.engine.o0OO00OO.OooO0O0
    public void OooO00o() {
        this.OooO.invalidateSelf();
    }

    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public void OooO0O0(List<InterfaceC3253oO00ooO0> list, List<InterfaceC3253oO00ooO0> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.OooO0oo.size());
        arrayList.addAll(list);
        for (int size = this.OooO0oo.size() - 1; size >= 0; size--) {
            InterfaceC3253oO00ooO0 interfaceC3253oO00ooO0 = this.OooO0oo.get(size);
            interfaceC3253oO00ooO0.OooO0O0(arrayList, this.OooO0oo.subList(0, size));
            arrayList.add(interfaceC3253oO00ooO0);
        }
    }

    @Override // com.ninja.engine.InterfaceC3646oOOOooO0
    public void OooO0OO(RectF rectF, Matrix matrix, boolean z) {
        this.OooO0OO.set(matrix);
        DA da = this.OooOO0O;
        if (da != null) {
            this.OooO0OO.preConcat(da.OooO0o());
        }
        this.OooO0o0.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.OooO0oo.size() - 1; size >= 0; size--) {
            InterfaceC3253oO00ooO0 interfaceC3253oO00ooO0 = this.OooO0oo.get(size);
            if (interfaceC3253oO00ooO0 instanceof InterfaceC3646oOOOooO0) {
                ((InterfaceC3646oOOOooO0) interfaceC3253oO00ooO0).OooO0OO(this.OooO0o0, this.OooO0OO, z);
                rectF.union(this.OooO0o0);
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC3646oOOOooO0
    public void OooO0o(Canvas canvas, Matrix matrix, int i) {
        if (this.OooO0oO) {
            return;
        }
        this.OooO0OO.set(matrix);
        DA da = this.OooOO0O;
        if (da != null) {
            this.OooO0OO.preConcat(da.OooO0o());
            i = (int) (((((this.OooOO0O.OooO0oo() == null ? 100 : this.OooOO0O.OooO0oo().OooO0oo().intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        boolean z = this.OooO.OoooO0O() && OooOO0o() && i != 255;
        if (z) {
            this.OooO0O0.set(0.0f, 0.0f, 0.0f, 0.0f);
            OooO0OO(this.OooO0O0, this.OooO0OO, true);
            this.OooO00o.setAlpha(i);
            C1862jF.OooOOO(canvas, this.OooO0O0, this.OooO00o);
        }
        if (z) {
            i = 255;
        }
        for (int size = this.OooO0oo.size() - 1; size >= 0; size--) {
            InterfaceC3253oO00ooO0 interfaceC3253oO00ooO0 = this.OooO0oo.get(size);
            if (interfaceC3253oO00ooO0 instanceof InterfaceC3646oOOOooO0) {
                ((InterfaceC3646oOOOooO0) interfaceC3253oO00ooO0).OooO0o(canvas, this.OooO0OO, i);
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    @Override // com.ninja.engine.InterfaceC4916oooooo0O
    public <T> void OooO0o0(T t, @InterfaceC0711Ka F<T> f) {
        DA da = this.OooOO0O;
        if (da != null) {
            da.OooO0OO(t, f);
        }
    }

    @Override // com.ninja.engine.InterfaceC0515Dd
    public Path OooO0oO() {
        this.OooO0OO.reset();
        DA da = this.OooOO0O;
        if (da != null) {
            this.OooO0OO.set(da.OooO0o());
        }
        this.OooO0Oo.reset();
        if (this.OooO0oO) {
            return this.OooO0Oo;
        }
        for (int size = this.OooO0oo.size() - 1; size >= 0; size--) {
            InterfaceC3253oO00ooO0 interfaceC3253oO00ooO0 = this.OooO0oo.get(size);
            if (interfaceC3253oO00ooO0 instanceof InterfaceC0515Dd) {
                this.OooO0Oo.addPath(((InterfaceC0515Dd) interfaceC3253oO00ooO0).OooO0oO(), this.OooO0OO);
            }
        }
        return this.OooO0Oo;
    }

    @Override // com.ninja.engine.InterfaceC4916oooooo0O
    public void OooO0oo(C4914oooooo0 c4914oooooo0, int i, List<C4914oooooo0> list, C4914oooooo0 c4914oooooo1) {
        if (c4914oooooo0.OooO0oo(getName(), i) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                c4914oooooo1 = c4914oooooo1.OooO00o(getName());
                if (c4914oooooo0.OooO0OO(getName(), i)) {
                    list.add(c4914oooooo1.OooOO0(this));
                }
            }
            if (c4914oooooo0.OooO(getName(), i)) {
                int iOooO0o0 = i + c4914oooooo0.OooO0o0(getName(), i);
                for (int i2 = 0; i2 < this.OooO0oo.size(); i2++) {
                    InterfaceC3253oO00ooO0 interfaceC3253oO00ooO0 = this.OooO0oo.get(i2);
                    if (interfaceC3253oO00ooO0 instanceof InterfaceC4916oooooo0O) {
                        ((InterfaceC4916oooooo0O) interfaceC3253oO00ooO0).OooO0oo(c4914oooooo0, iOooO0o0, list, c4914oooooo1);
                    }
                }
            }
        }
    }

    public List<InterfaceC0515Dd> OooOO0() {
        if (this.OooOO0 == null) {
            this.OooOO0 = new ArrayList();
            for (int i = 0; i < this.OooO0oo.size(); i++) {
                InterfaceC3253oO00ooO0 interfaceC3253oO00ooO0 = this.OooO0oo.get(i);
                if (interfaceC3253oO00ooO0 instanceof InterfaceC0515Dd) {
                    this.OooOO0.add((InterfaceC0515Dd) interfaceC3253oO00ooO0);
                }
            }
        }
        return this.OooOO0;
    }

    public Matrix OooOO0O() {
        DA da = this.OooOO0O;
        if (da != null) {
            return da.OooO0o();
        }
        this.OooO0OO.reset();
        return this.OooO0OO;
    }

    public final boolean OooOO0o() {
        int i = 0;
        for (int i2 = 0; i2 < this.OooO0oo.size(); i2++) {
            if ((this.OooO0oo.get(i2) instanceof InterfaceC3646oOOOooO0) && (i = i + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public String getName() {
        return this.OooO0o;
    }

    public C3254oO00ooOO(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo, String str, boolean z, List<InterfaceC3253oO00ooO0> list, @InterfaceC0711Ka C2374o00O0O0 c2374o00O0O0) {
        this.OooO00o = new O000o0oO();
        this.OooO0O0 = new RectF();
        this.OooO0OO = new Matrix();
        this.OooO0Oo = new Path();
        this.OooO0o0 = new RectF();
        this.OooO0o = str;
        this.OooO = c1937k;
        this.OooO0oO = z;
        this.OooO0oo = list;
        if (c2374o00O0O0 != null) {
            DA daOooO0O0 = c2374o00O0O0.OooO0O0();
            this.OooOO0O = daOooO0O0;
            daOooO0O0.OooO00o(abstractC2699o0OO00oo);
            this.OooOO0O.OooO0O0(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            InterfaceC3253oO00ooO0 interfaceC3253oO00ooO0 = list.get(size);
            if (interfaceC3253oO00ooO0 instanceof InterfaceC4376oo0ooO00) {
                arrayList.add((InterfaceC4376oo0ooO00) interfaceC3253oO00ooO0);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((InterfaceC4376oo0ooO00) arrayList.get(size2)).OooO0Oo(list.listIterator(list.size()));
        }
    }
}
