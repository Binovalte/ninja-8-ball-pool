package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: com.ninja.engine.Gl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0599Gl implements InterfaceC3646oOOOooO0, InterfaceC0515Dd, InterfaceC4376oo0ooO00, o0OO00OO.OooO0O0, InterfaceC4917oooooo0o {
    public final DA OooO;
    public final Matrix OooO00o = new Matrix();
    public final Path OooO0O0 = new Path();
    public final C1937k OooO0OO;
    public final AbstractC2699o0OO00oo OooO0Oo;
    public final boolean OooO0o;
    public final String OooO0o0;
    public final o0OO00OO<Float, Float> OooO0oO;
    public final o0OO00OO<Float, Float> OooO0oo;
    public C3254oO00ooOO OooOO0;

    public C0599Gl(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo, C0577Fl c0577Fl) {
        this.OooO0OO = c1937k;
        this.OooO0Oo = abstractC2699o0OO00oo;
        this.OooO0o0 = c0577Fl.OooO0OO();
        this.OooO0o = c0577Fl.OooO0o();
        o0OO00OO<Float, Float> o0oo00ooOooO00o = c0577Fl.OooO0O0().OooO00o();
        this.OooO0oO = o0oo00ooOooO00o;
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o);
        o0oo00ooOooO00o.OooO00o(this);
        o0OO00OO<Float, Float> o0oo00ooOooO00o2 = c0577Fl.OooO0Oo().OooO00o();
        this.OooO0oo = o0oo00ooOooO00o2;
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o2);
        o0oo00ooOooO00o2.OooO00o(this);
        DA daOooO0O0 = c0577Fl.OooO0o0().OooO0O0();
        this.OooO = daOooO0O0;
        daOooO0O0.OooO00o(abstractC2699o0OO00oo);
        daOooO0O0.OooO0O0(this);
    }

    @Override // com.ninja.engine.o0OO00OO.OooO0O0
    public void OooO00o() {
        this.OooO0OO.invalidateSelf();
    }

    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public void OooO0O0(List<InterfaceC3253oO00ooO0> list, List<InterfaceC3253oO00ooO0> list2) {
        this.OooOO0.OooO0O0(list, list2);
    }

    @Override // com.ninja.engine.InterfaceC3646oOOOooO0
    public void OooO0OO(RectF rectF, Matrix matrix, boolean z) {
        this.OooOO0.OooO0OO(rectF, matrix, z);
    }

    @Override // com.ninja.engine.InterfaceC4376oo0ooO00
    public void OooO0Oo(ListIterator<InterfaceC3253oO00ooO0> listIterator) {
        if (this.OooOO0 != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.OooOO0 = new C3254oO00ooOO(this.OooO0OO, this.OooO0Oo, "Repeater", this.OooO0o, arrayList, null);
    }

    @Override // com.ninja.engine.InterfaceC3646oOOOooO0
    public void OooO0o(Canvas canvas, Matrix matrix, int i) {
        float fFloatValue = this.OooO0oO.OooO0oo().floatValue();
        float fFloatValue2 = this.OooO0oo.OooO0oo().floatValue();
        float fFloatValue3 = this.OooO.OooO().OooO0oo().floatValue() / 100.0f;
        float fFloatValue4 = this.OooO.OooO0o0().OooO0oo().floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            this.OooO00o.set(matrix);
            float f = i2;
            this.OooO00o.preConcat(this.OooO.OooO0oO(f + fFloatValue2));
            this.OooOO0.OooO0o(canvas, this.OooO00o, (int) (i * A6.OooOO0O(fFloatValue3, fFloatValue4, f / fFloatValue)));
        }
    }

    @Override // com.ninja.engine.InterfaceC4916oooooo0O
    public <T> void OooO0o0(T t, @InterfaceC0711Ka F<T> f) {
        o0OO00OO<Float, Float> o0oo00oo;
        if (this.OooO.OooO0OO(t, f)) {
            return;
        }
        if (t == InterfaceC5509y.OooOOoo) {
            o0oo00oo = this.OooO0oO;
        } else if (t != InterfaceC5509y.OooOo00) {
            return;
        } else {
            o0oo00oo = this.OooO0oo;
        }
        o0oo00oo.OooOOO(f);
    }

    @Override // com.ninja.engine.InterfaceC0515Dd
    public Path OooO0oO() {
        Path pathOooO0oO = this.OooOO0.OooO0oO();
        this.OooO0O0.reset();
        float fFloatValue = this.OooO0oO.OooO0oo().floatValue();
        float fFloatValue2 = this.OooO0oo.OooO0oo().floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            this.OooO00o.set(this.OooO.OooO0oO(i + fFloatValue2));
            this.OooO0O0.addPath(pathOooO0oO, this.OooO00o);
        }
        return this.OooO0O0;
    }

    @Override // com.ninja.engine.InterfaceC4916oooooo0O
    public void OooO0oo(C4914oooooo0 c4914oooooo0, int i, List<C4914oooooo0> list, C4914oooooo0 c4914oooooo1) {
        A6.OooOOO0(c4914oooooo0, i, list, c4914oooooo1, this);
    }

    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public String getName() {
        return this.OooO0o0;
    }
}
