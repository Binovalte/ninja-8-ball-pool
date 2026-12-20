package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oO0OOoOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3318oO0OOoOo extends AbstractC2699o0OO00oo {

    @InterfaceC0711Ka
    public o0OO00OO<Float, Float> OooOooO;
    public final List<AbstractC2699o0OO00oo> OooOooo;

    @InterfaceC0711Ka
    public Boolean Oooo0;
    public final RectF Oooo000;
    public final RectF Oooo00O;
    public Paint Oooo00o;

    @InterfaceC0711Ka
    public Boolean Oooo0O0;

    /* JADX INFO: renamed from: com.ninja.engine.oO0OOoOo$OooO00o */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[O00O00.OooO0O0.values().length];
            OooO00o = iArr;
            try {
                iArr[O00O00.OooO0O0.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[O00O00.OooO0O0.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C3318oO0OOoOo(C1937k c1937k, O00O00 o00o00, List<O00O00> list, C1517e c1517e) {
        int i;
        AbstractC2699o0OO00oo abstractC2699o0OO00oo;
        super(c1937k, o00o00);
        this.OooOooo = new ArrayList();
        this.Oooo000 = new RectF();
        this.Oooo00O = new RectF();
        this.Oooo00o = new Paint();
        C2366o00O000o c2366o00O000oOooOOoo = o00o00.OooOOoo();
        if (c2366o00O000oOooOOoo != null) {
            o0OO00OO<Float, Float> o0oo00ooOooO00o = c2366o00O000oOooOOoo.OooO00o();
            this.OooOooO = o0oo00ooOooO00o;
            OooOO0(o0oo00ooOooO00o);
            this.OooOooO.OooO00o(this);
        } else {
            this.OooOooO = null;
        }
        C4579ooOOoO00 c4579ooOOoO00 = new C4579ooOOoO00(c1517e.OooOO0().size());
        int size = list.size() - 1;
        AbstractC2699o0OO00oo abstractC2699o0OO00oo2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            O00O00 o00o01 = list.get(size);
            AbstractC2699o0OO00oo abstractC2699o0OO00ooOooOo0O = AbstractC2699o0OO00oo.OooOo0O(o00o01, c1937k, c1517e);
            if (abstractC2699o0OO00ooOooOo0O != null) {
                c4579ooOOoO00.OooOo00(abstractC2699o0OO00ooOooOo0O.OooOo0o().OooO0O0(), abstractC2699o0OO00ooOooOo0O);
                if (abstractC2699o0OO00oo2 != null) {
                    abstractC2699o0OO00oo2.Oooo000(abstractC2699o0OO00ooOooOo0O);
                    abstractC2699o0OO00oo2 = null;
                } else {
                    this.OooOooo.add(0, abstractC2699o0OO00ooOooOo0O);
                    int i2 = OooO00o.OooO00o[o00o01.OooO0o().ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        abstractC2699o0OO00oo2 = abstractC2699o0OO00ooOooOo0O;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < c4579ooOOoO00.OooOooO(); i++) {
            AbstractC2699o0OO00oo abstractC2699o0OO00oo3 = (AbstractC2699o0OO00oo) c4579ooOOoO00.OooOO0(c4579ooOOoO00.OooOOoo(i));
            if (abstractC2699o0OO00oo3 != null && (abstractC2699o0OO00oo = (AbstractC2699o0OO00oo) c4579ooOOoO00.OooOO0(abstractC2699o0OO00oo3.OooOo0o().OooO0oo())) != null) {
                abstractC2699o0OO00oo3.Oooo00o(abstractC2699o0OO00oo);
            }
        }
    }

    @Override // com.ninja.engine.AbstractC2699o0OO00oo, com.ninja.engine.InterfaceC3646oOOOooO0
    public void OooO0OO(RectF rectF, Matrix matrix, boolean z) {
        super.OooO0OO(rectF, matrix, z);
        for (int size = this.OooOooo.size() - 1; size >= 0; size--) {
            this.Oooo000.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.OooOooo.get(size).OooO0OO(this.Oooo000, this.OooOOO0, true);
            rectF.union(this.Oooo000);
        }
    }

    @Override // com.ninja.engine.AbstractC2699o0OO00oo, com.ninja.engine.InterfaceC4916oooooo0O
    public <T> void OooO0o0(T t, @InterfaceC0711Ka F<T> f) {
        super.OooO0o0(t, f);
        if (t == InterfaceC5509y.OooOoo) {
            if (f == null) {
                o0OO00OO<Float, Float> o0oo00oo = this.OooOooO;
                if (o0oo00oo != null) {
                    o0oo00oo.OooOOO(null);
                    return;
                }
                return;
            }
            C5595zF c5595zF = new C5595zF(f);
            this.OooOooO = c5595zF;
            c5595zF.OooO00o(this);
            OooOO0(this.OooOooO);
        }
    }

    @Override // com.ninja.engine.AbstractC2699o0OO00oo
    public void OooOo0(Canvas canvas, Matrix matrix, int i) {
        O0000O00.OooO00o("CompositionLayer#draw");
        this.Oooo00O.set(0.0f, 0.0f, this.OooOOOO.OooOO0(), this.OooOOOO.OooO());
        matrix.mapRect(this.Oooo00O);
        boolean z = this.OooOOO.OoooO0O() && this.OooOooo.size() > 1 && i != 255;
        if (z) {
            this.Oooo00o.setAlpha(i);
            C1862jF.OooOOO(canvas, this.Oooo00O, this.Oooo00o);
        } else {
            canvas.save();
        }
        if (z) {
            i = 255;
        }
        for (int size = this.OooOooo.size() - 1; size >= 0; size--) {
            if (!this.Oooo00O.isEmpty() ? canvas.clipRect(this.Oooo00O) : true) {
                this.OooOooo.get(size).OooO0o(canvas, matrix, i);
            }
        }
        canvas.restore();
        O0000O00.OooO0O0("CompositionLayer#draw");
    }

    @Override // com.ninja.engine.AbstractC2699o0OO00oo
    public void OooOooo(C4914oooooo0 c4914oooooo0, int i, List<C4914oooooo0> list, C4914oooooo0 c4914oooooo1) {
        for (int i2 = 0; i2 < this.OooOooo.size(); i2++) {
            this.OooOooo.get(i2).OooO0oo(c4914oooooo0, i, list, c4914oooooo1);
        }
    }

    @Override // com.ninja.engine.AbstractC2699o0OO00oo
    public void Oooo0(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        super.Oooo0(f);
        if (this.OooOooO != null) {
            f = ((this.OooOooO.OooO0oo().floatValue() * this.OooOOOO.OooO00o().OooO0oo()) - this.OooOOOO.OooO00o().OooOOOo()) / (this.OooOOO.OooOo().OooO0o0() + 0.01f);
        }
        if (this.OooOooO == null) {
            f -= this.OooOOOO.OooOOOo();
        }
        if (this.OooOOOO.OooOo00() != 0.0f) {
            f /= this.OooOOOO.OooOo00();
        }
        for (int size = this.OooOooo.size() - 1; size >= 0; size--) {
            this.OooOooo.get(size).Oooo0(f);
        }
    }

    @Override // com.ninja.engine.AbstractC2699o0OO00oo
    public void Oooo00O(boolean z) {
        super.Oooo00O(z);
        Iterator<AbstractC2699o0OO00oo> it = this.OooOooo.iterator();
        while (it.hasNext()) {
            it.next().Oooo00O(z);
        }
    }

    public boolean Oooo0o() {
        if (this.Oooo0 == null) {
            if (!OooOoO0()) {
                for (int size = this.OooOooo.size() - 1; size >= 0; size--) {
                    if (!this.OooOooo.get(size).OooOoO0()) {
                    }
                }
                this.Oooo0 = Boolean.FALSE;
            }
            this.Oooo0 = Boolean.TRUE;
            return true;
        }
        return this.Oooo0.booleanValue();
    }

    public boolean Oooo0o0() {
        if (this.Oooo0O0 == null) {
            for (int size = this.OooOooo.size() - 1; size >= 0; size--) {
                AbstractC2699o0OO00oo abstractC2699o0OO00oo = this.OooOooo.get(size);
                if (abstractC2699o0OO00oo instanceof C1059Sq) {
                    if (abstractC2699o0OO00oo.OooOo()) {
                        this.Oooo0O0 = Boolean.TRUE;
                        return true;
                    }
                } else {
                    if ((abstractC2699o0OO00oo instanceof C3318oO0OOoOo) && ((C3318oO0OOoOo) abstractC2699o0OO00oo).Oooo0o0()) {
                        this.Oooo0O0 = Boolean.TRUE;
                        return true;
                    }
                }
            }
            this.Oooo0O0 = Boolean.FALSE;
        }
        return this.Oooo0O0.booleanValue();
    }
}
