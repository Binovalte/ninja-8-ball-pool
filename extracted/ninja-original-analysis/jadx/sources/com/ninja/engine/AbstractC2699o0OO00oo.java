package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.o0OO00oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2699o0OO00oo implements InterfaceC3646oOOOooO0, o0OO00OO.OooO0O0, InterfaceC4916oooooo0O {
    public static final int OooOoO = 2;
    public static final int OooOoOO = 16;
    public static final int OooOoo = 19;
    public static final int OooOoo0 = 1;
    public final RectF OooO;
    public final Path OooO00o = new Path();
    public final Matrix OooO0O0 = new Matrix();
    public final Paint OooO0OO = new O000o0oO(1);
    public final Paint OooO0Oo;
    public final Paint OooO0o;
    public final Paint OooO0o0;
    public final Paint OooO0oO;
    public final RectF OooO0oo;
    public final RectF OooOO0;
    public final RectF OooOO0O;
    public final String OooOO0o;
    public final C1937k OooOOO;
    public final Matrix OooOOO0;
    public final O00O00 OooOOOO;

    @InterfaceC0711Ka
    public Y0 OooOOOo;

    @InterfaceC0711Ka
    public AbstractC2699o0OO00oo OooOOo;

    @InterfaceC0711Ka
    public C4044oo0000OO OooOOo0;

    @InterfaceC0711Ka
    public AbstractC2699o0OO00oo OooOOoo;
    public boolean OooOo;
    public final List<o0OO00OO<?, ?>> OooOo0;
    public List<AbstractC2699o0OO00oo> OooOo00;
    public final DA OooOo0O;
    public boolean OooOo0o;

    @InterfaceC0711Ka
    public Paint OooOoO0;

    /* JADX INFO: renamed from: com.ninja.engine.o0OO00oo$OooO00o */
    public class OooO00o implements o0OO00OO.OooO0O0 {
        public OooO00o() {
        }

        @Override // com.ninja.engine.o0OO00OO.OooO0O0
        public void OooO00o() {
            AbstractC2699o0OO00oo abstractC2699o0OO00oo = AbstractC2699o0OO00oo.this;
            abstractC2699o0OO00oo.Oooo0O0(abstractC2699o0OO00oo.OooOOo0.OooOOOo() == 1.0f);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OO00oo$OooO0O0 */
    public static /* synthetic */ class OooO0O0 {
        public static final /* synthetic */ int[] OooO00o;
        public static final /* synthetic */ int[] OooO0O0;

        static {
            int[] iArr = new int[V0.OooO00o.values().length];
            OooO0O0 = iArr;
            try {
                iArr[V0.OooO00o.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO0O0[V0.OooO00o.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO0O0[V0.OooO00o.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO0O0[V0.OooO00o.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[O00O00.OooO00o.values().length];
            OooO00o = iArr2;
            try {
                iArr2[O00O00.OooO00o.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                OooO00o[O00O00.OooO00o.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                OooO00o[O00O00.OooO00o.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                OooO00o[O00O00.OooO00o.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                OooO00o[O00O00.OooO00o.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                OooO00o[O00O00.OooO00o.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                OooO00o[O00O00.OooO00o.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public AbstractC2699o0OO00oo(C1937k c1937k, O00O00 o00o00) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.OooO0Oo = new O000o0oO(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.OooO0o0 = new O000o0oO(1, mode2);
        O000o0oO o000o0oO = new O000o0oO(1);
        this.OooO0o = o000o0oO;
        this.OooO0oO = new O000o0oO(PorterDuff.Mode.CLEAR);
        this.OooO0oo = new RectF();
        this.OooO = new RectF();
        this.OooOO0 = new RectF();
        this.OooOO0O = new RectF();
        this.OooOOO0 = new Matrix();
        this.OooOo0 = new ArrayList();
        this.OooOo0o = true;
        this.OooOOO = c1937k;
        this.OooOOOO = o00o00;
        this.OooOO0o = o00o00.OooO0oO() + "#draw";
        o000o0oO.setXfermode(o00o00.OooO0o() == O00O00.OooO0O0.INVERT ? new PorterDuffXfermode(mode2) : new PorterDuffXfermode(mode));
        DA daOooO0O0 = o00o00.OooOo0().OooO0O0();
        this.OooOo0O = daOooO0O0;
        daOooO0O0.OooO0O0(this);
        if (o00o00.OooO0o0() != null && !o00o00.OooO0o0().isEmpty()) {
            Y0 y0 = new Y0(o00o00.OooO0o0());
            this.OooOOOo = y0;
            Iterator<o0OO00OO<C0759Lq, Path>> it = y0.OooO00o().iterator();
            while (it.hasNext()) {
                it.next().OooO00o(this);
            }
            for (o0OO00OO<Integer, Integer> o0oo00oo : this.OooOOOo.OooO0OO()) {
                OooOO0(o0oo00oo);
                o0oo00oo.OooO00o(this);
            }
        }
        Oooo0OO();
    }

    @InterfaceC0711Ka
    public static AbstractC2699o0OO00oo OooOo0O(O00O00 o00o00, C1937k c1937k, C1517e c1517e) {
        switch (OooO0O0.OooO00o[o00o00.OooO0Oo().ordinal()]) {
            case 1:
                return new C1059Sq(c1937k, o00o00);
            case 2:
                return new C3318oO0OOoOo(c1937k, o00o00, c1517e.OooOOOO(o00o00.OooOO0O()), c1517e);
            case 3:
                return new C1308au(c1937k, o00o00);
            case 4:
                return new C4591ooOOoo00(c1937k, o00o00);
            case 5:
                return new C0616Ha(c1937k, o00o00);
            case 6:
                return new Iy(c1937k, o00o00);
            default:
                C3487oOO00oo0.OooO0o0("Unknown layer type " + o00o00.OooO0Oo());
                return null;
        }
    }

    @Override // com.ninja.engine.o0OO00OO.OooO0O0
    public void OooO00o() {
        OooOoo0();
    }

    @Override // com.ninja.engine.InterfaceC3646oOOOooO0
    @InterfaceC2877o0o000O0
    public void OooO0OO(RectF rectF, Matrix matrix, boolean z) {
        this.OooO0oo.set(0.0f, 0.0f, 0.0f, 0.0f);
        OooOOoo();
        this.OooOOO0.set(matrix);
        if (z) {
            List<AbstractC2699o0OO00oo> list = this.OooOo00;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.OooOOO0.preConcat(this.OooOo00.get(size).OooOo0O.OooO0o());
                }
            } else {
                AbstractC2699o0OO00oo abstractC2699o0OO00oo = this.OooOOoo;
                if (abstractC2699o0OO00oo != null) {
                    this.OooOOO0.preConcat(abstractC2699o0OO00oo.OooOo0O.OooO0o());
                }
            }
        }
        this.OooOOO0.preConcat(this.OooOo0O.OooO0o());
    }

    @Override // com.ninja.engine.InterfaceC3646oOOOooO0
    public void OooO0o(Canvas canvas, Matrix matrix, int i) {
        Paint paint;
        O0000O00.OooO00o(this.OooOO0o);
        if (!this.OooOo0o || this.OooOOOO.OooOo0O()) {
            O0000O00.OooO0O0(this.OooOO0o);
            return;
        }
        OooOOoo();
        O0000O00.OooO00o("Layer#parentMatrix");
        this.OooO0O0.reset();
        this.OooO0O0.set(matrix);
        for (int size = this.OooOo00.size() - 1; size >= 0; size--) {
            this.OooO0O0.preConcat(this.OooOo00.get(size).OooOo0O.OooO0o());
        }
        O0000O00.OooO0O0("Layer#parentMatrix");
        int iIntValue = (int) ((((i / 255.0f) * (this.OooOo0O.OooO0oo() == null ? 100 : this.OooOo0O.OooO0oo().OooO0oo().intValue())) / 100.0f) * 255.0f);
        if (!OooOoO0() && !OooOo()) {
            this.OooO0O0.preConcat(this.OooOo0O.OooO0o());
            O0000O00.OooO00o("Layer#drawLayer");
            OooOo0(canvas, this.OooO0O0, iIntValue);
            O0000O00.OooO0O0("Layer#drawLayer");
            OooOoo(O0000O00.OooO0O0(this.OooOO0o));
            return;
        }
        O0000O00.OooO00o("Layer#computeBounds");
        OooO0OO(this.OooO0oo, this.OooO0O0, false);
        OooOoOO(this.OooO0oo, matrix);
        this.OooO0O0.preConcat(this.OooOo0O.OooO0o());
        OooOoO(this.OooO0oo, this.OooO0O0);
        if (!this.OooO0oo.intersect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight())) {
            this.OooO0oo.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        O0000O00.OooO0O0("Layer#computeBounds");
        if (this.OooO0oo.width() >= 1.0f && this.OooO0oo.height() >= 1.0f) {
            O0000O00.OooO00o("Layer#saveLayer");
            this.OooO0OO.setAlpha(255);
            C1862jF.OooOOO(canvas, this.OooO0oo, this.OooO0OO);
            O0000O00.OooO0O0("Layer#saveLayer");
            OooOo00(canvas);
            O0000O00.OooO00o("Layer#drawLayer");
            OooOo0(canvas, this.OooO0O0, iIntValue);
            O0000O00.OooO0O0("Layer#drawLayer");
            if (OooOo()) {
                OooOOOo(canvas, this.OooO0O0);
            }
            if (OooOoO0()) {
                O0000O00.OooO00o("Layer#drawMatte");
                O0000O00.OooO00o("Layer#saveLayer");
                C1862jF.OooOOOO(canvas, this.OooO0oo, this.OooO0o, 19);
                O0000O00.OooO0O0("Layer#saveLayer");
                OooOo00(canvas);
                this.OooOOo.OooO0o(canvas, matrix, iIntValue);
                O0000O00.OooO00o("Layer#restoreLayer");
                canvas.restore();
                O0000O00.OooO0O0("Layer#restoreLayer");
                O0000O00.OooO0O0("Layer#drawMatte");
            }
            O0000O00.OooO00o("Layer#restoreLayer");
            canvas.restore();
            O0000O00.OooO0O0("Layer#restoreLayer");
        }
        if (this.OooOo && (paint = this.OooOoO0) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.OooOoO0.setColor(-251901);
            this.OooOoO0.setStrokeWidth(4.0f);
            canvas.drawRect(this.OooO0oo, this.OooOoO0);
            this.OooOoO0.setStyle(Paint.Style.FILL);
            this.OooOoO0.setColor(1357638635);
            canvas.drawRect(this.OooO0oo, this.OooOoO0);
        }
        OooOoo(O0000O00.OooO0O0(this.OooOO0o));
    }

    @InterfaceC2877o0o000O0
    public <T> void OooO0o0(T t, @InterfaceC0711Ka F<T> f) {
        this.OooOo0O.OooO0OO(t, f);
    }

    @Override // com.ninja.engine.InterfaceC4916oooooo0O
    public void OooO0oo(C4914oooooo0 c4914oooooo0, int i, List<C4914oooooo0> list, C4914oooooo0 c4914oooooo1) {
        AbstractC2699o0OO00oo abstractC2699o0OO00oo = this.OooOOo;
        if (abstractC2699o0OO00oo != null) {
            C4914oooooo0 c4914oooooo0OooO00o = c4914oooooo1.OooO00o(abstractC2699o0OO00oo.getName());
            if (c4914oooooo0.OooO0OO(this.OooOOo.getName(), i)) {
                list.add(c4914oooooo0OooO00o.OooOO0(this.OooOOo));
            }
            if (c4914oooooo0.OooO(getName(), i)) {
                this.OooOOo.OooOooo(c4914oooooo0, c4914oooooo0.OooO0o0(this.OooOOo.getName(), i) + i, list, c4914oooooo0OooO00o);
            }
        }
        if (c4914oooooo0.OooO0oo(getName(), i)) {
            if (!"__container".equals(getName())) {
                c4914oooooo1 = c4914oooooo1.OooO00o(getName());
                if (c4914oooooo0.OooO0OO(getName(), i)) {
                    list.add(c4914oooooo1.OooOO0(this));
                }
            }
            if (c4914oooooo0.OooO(getName(), i)) {
                OooOooo(c4914oooooo0, i + c4914oooooo0.OooO0o0(getName(), i), list, c4914oooooo1);
            }
        }
    }

    public void OooOO0(@InterfaceC0711Ka o0OO00OO<?, ?> o0oo00oo) {
        if (o0oo00oo == null) {
            return;
        }
        this.OooOo0.add(o0oo00oo);
    }

    public final void OooOO0O(Canvas canvas, Matrix matrix, V0 v0, o0OO00OO<C0759Lq, Path> o0oo00oo, o0OO00OO<Integer, Integer> o0oo00oo2) {
        this.OooO00o.set(o0oo00oo.OooO0oo());
        this.OooO00o.transform(matrix);
        this.OooO0OO.setAlpha((int) (o0oo00oo2.OooO0oo().intValue() * 2.55f));
        canvas.drawPath(this.OooO00o, this.OooO0OO);
    }

    public final void OooOO0o(Canvas canvas, Matrix matrix, V0 v0, o0OO00OO<C0759Lq, Path> o0oo00oo, o0OO00OO<Integer, Integer> o0oo00oo2) {
        C1862jF.OooOOO(canvas, this.OooO0oo, this.OooO0Oo);
        this.OooO00o.set(o0oo00oo.OooO0oo());
        this.OooO00o.transform(matrix);
        this.OooO0OO.setAlpha((int) (o0oo00oo2.OooO0oo().intValue() * 2.55f));
        canvas.drawPath(this.OooO00o, this.OooO0OO);
        canvas.restore();
    }

    public final void OooOOO(Canvas canvas, Matrix matrix, V0 v0, o0OO00OO<C0759Lq, Path> o0oo00oo, o0OO00OO<Integer, Integer> o0oo00oo2) {
        C1862jF.OooOOO(canvas, this.OooO0oo, this.OooO0Oo);
        canvas.drawRect(this.OooO0oo, this.OooO0OO);
        this.OooO0o0.setAlpha((int) (o0oo00oo2.OooO0oo().intValue() * 2.55f));
        this.OooO00o.set(o0oo00oo.OooO0oo());
        this.OooO00o.transform(matrix);
        canvas.drawPath(this.OooO00o, this.OooO0o0);
        canvas.restore();
    }

    public final void OooOOO0(Canvas canvas, Matrix matrix, V0 v0, o0OO00OO<C0759Lq, Path> o0oo00oo, o0OO00OO<Integer, Integer> o0oo00oo2) {
        C1862jF.OooOOO(canvas, this.OooO0oo, this.OooO0OO);
        canvas.drawRect(this.OooO0oo, this.OooO0OO);
        this.OooO00o.set(o0oo00oo.OooO0oo());
        this.OooO00o.transform(matrix);
        this.OooO0OO.setAlpha((int) (o0oo00oo2.OooO0oo().intValue() * 2.55f));
        canvas.drawPath(this.OooO00o, this.OooO0o0);
        canvas.restore();
    }

    public final void OooOOOO(Canvas canvas, Matrix matrix, V0 v0, o0OO00OO<C0759Lq, Path> o0oo00oo, o0OO00OO<Integer, Integer> o0oo00oo2) {
        C1862jF.OooOOO(canvas, this.OooO0oo, this.OooO0o0);
        canvas.drawRect(this.OooO0oo, this.OooO0OO);
        this.OooO0o0.setAlpha((int) (o0oo00oo2.OooO0oo().intValue() * 2.55f));
        this.OooO00o.set(o0oo00oo.OooO0oo());
        this.OooO00o.transform(matrix);
        canvas.drawPath(this.OooO00o, this.OooO0o0);
        canvas.restore();
    }

    public final void OooOOOo(Canvas canvas, Matrix matrix) {
        O0000O00.OooO00o("Layer#saveLayer");
        C1862jF.OooOOOO(canvas, this.OooO0oo, this.OooO0Oo, 19);
        if (Build.VERSION.SDK_INT < 28) {
            OooOo00(canvas);
        }
        O0000O00.OooO0O0("Layer#saveLayer");
        for (int i = 0; i < this.OooOOOo.OooO0O0().size(); i++) {
            V0 v0 = this.OooOOOo.OooO0O0().get(i);
            o0OO00OO<C0759Lq, Path> o0oo00oo = this.OooOOOo.OooO00o().get(i);
            o0OO00OO<Integer, Integer> o0oo00oo2 = this.OooOOOo.OooO0OO().get(i);
            int i2 = OooO0O0.OooO0O0[v0.OooO00o().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i == 0) {
                        this.OooO0OO.setColor(C1864jG.OooOoO0);
                        this.OooO0OO.setAlpha(255);
                        canvas.drawRect(this.OooO0oo, this.OooO0OO);
                    }
                    if (v0.OooO0Oo()) {
                        OooOOOO(canvas, matrix, v0, o0oo00oo, o0oo00oo2);
                    } else {
                        OooOOo0(canvas, matrix, v0, o0oo00oo, o0oo00oo2);
                    }
                } else if (i2 != 3) {
                    if (i2 == 4) {
                        if (v0.OooO0Oo()) {
                            OooOOO0(canvas, matrix, v0, o0oo00oo, o0oo00oo2);
                        } else {
                            OooOO0O(canvas, matrix, v0, o0oo00oo, o0oo00oo2);
                        }
                    }
                } else if (v0.OooO0Oo()) {
                    OooOOO(canvas, matrix, v0, o0oo00oo, o0oo00oo2);
                } else {
                    OooOO0o(canvas, matrix, v0, o0oo00oo, o0oo00oo2);
                }
            } else if (OooOOo()) {
                this.OooO0OO.setAlpha(255);
                canvas.drawRect(this.OooO0oo, this.OooO0OO);
            }
        }
        O0000O00.OooO00o("Layer#restoreLayer");
        canvas.restore();
        O0000O00.OooO0O0("Layer#restoreLayer");
    }

    public final boolean OooOOo() {
        if (this.OooOOOo.OooO00o().isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.OooOOOo.OooO0O0().size(); i++) {
            if (this.OooOOOo.OooO0O0().get(i).OooO00o() != V0.OooO00o.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    public final void OooOOo0(Canvas canvas, Matrix matrix, V0 v0, o0OO00OO<C0759Lq, Path> o0oo00oo, o0OO00OO<Integer, Integer> o0oo00oo2) {
        this.OooO00o.set(o0oo00oo.OooO0oo());
        this.OooO00o.transform(matrix);
        canvas.drawPath(this.OooO00o, this.OooO0o0);
    }

    public final void OooOOoo() {
        if (this.OooOo00 != null) {
            return;
        }
        if (this.OooOOoo == null) {
            this.OooOo00 = Collections.emptyList();
            return;
        }
        this.OooOo00 = new ArrayList();
        for (AbstractC2699o0OO00oo abstractC2699o0OO00oo = this.OooOOoo; abstractC2699o0OO00oo != null; abstractC2699o0OO00oo = abstractC2699o0OO00oo.OooOOoo) {
            this.OooOo00.add(abstractC2699o0OO00oo);
        }
    }

    public boolean OooOo() {
        Y0 y0 = this.OooOOOo;
        return (y0 == null || y0.OooO00o().isEmpty()) ? false : true;
    }

    public abstract void OooOo0(Canvas canvas, Matrix matrix, int i);

    public final void OooOo00(Canvas canvas) {
        O0000O00.OooO00o("Layer#clearLayer");
        RectF rectF = this.OooO0oo;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.OooO0oO);
        O0000O00.OooO0O0("Layer#clearLayer");
    }

    public O00O00 OooOo0o() {
        return this.OooOOOO;
    }

    public final void OooOoO(RectF rectF, Matrix matrix) {
        this.OooO.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (OooOo()) {
            int size = this.OooOOOo.OooO0O0().size();
            for (int i = 0; i < size; i++) {
                V0 v0 = this.OooOOOo.OooO0O0().get(i);
                this.OooO00o.set(this.OooOOOo.OooO00o().get(i).OooO0oo());
                this.OooO00o.transform(matrix);
                int i2 = OooO0O0.OooO0O0[v0.OooO00o().ordinal()];
                if (i2 == 1 || i2 == 2) {
                    return;
                }
                if ((i2 == 3 || i2 == 4) && v0.OooO0Oo()) {
                    return;
                }
                this.OooO00o.computeBounds(this.OooOO0O, false);
                RectF rectF2 = this.OooO;
                if (i == 0) {
                    rectF2.set(this.OooOO0O);
                } else {
                    rectF2.set(Math.min(rectF2.left, this.OooOO0O.left), Math.min(this.OooO.top, this.OooOO0O.top), Math.max(this.OooO.right, this.OooOO0O.right), Math.max(this.OooO.bottom, this.OooOO0O.bottom));
                }
            }
            if (rectF.intersect(this.OooO)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public boolean OooOoO0() {
        return this.OooOOo != null;
    }

    public final void OooOoOO(RectF rectF, Matrix matrix) {
        if (OooOoO0() && this.OooOOOO.OooO0o() != O00O00.OooO0O0.INVERT) {
            this.OooOO0.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.OooOOo.OooO0OO(this.OooOO0, matrix, true);
            if (rectF.intersect(this.OooOO0)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public final void OooOoo(float f) {
        this.OooOOO.OooOo().OooOOO().OooO0o0(this.OooOOOO.OooO0oO(), f);
    }

    public final void OooOoo0() {
        this.OooOOO.invalidateSelf();
    }

    public void OooOooO(o0OO00OO<?, ?> o0oo00oo) {
        this.OooOo0.remove(o0oo00oo);
    }

    public void Oooo0(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        this.OooOo0O.OooOO0(f);
        if (this.OooOOOo != null) {
            for (int i = 0; i < this.OooOOOo.OooO00o().size(); i++) {
                this.OooOOOo.OooO00o().get(i).OooOOO0(f);
            }
        }
        if (this.OooOOOO.OooOo00() != 0.0f) {
            f /= this.OooOOOO.OooOo00();
        }
        C4044oo0000OO c4044oo0000OO = this.OooOOo0;
        if (c4044oo0000OO != null) {
            c4044oo0000OO.OooOOO0(f / this.OooOOOO.OooOo00());
        }
        AbstractC2699o0OO00oo abstractC2699o0OO00oo = this.OooOOo;
        if (abstractC2699o0OO00oo != null) {
            this.OooOOo.Oooo0(abstractC2699o0OO00oo.OooOOOO.OooOo00() * f);
        }
        for (int i2 = 0; i2 < this.OooOo0.size(); i2++) {
            this.OooOo0.get(i2).OooOOO0(f);
        }
    }

    public void Oooo000(@InterfaceC0711Ka AbstractC2699o0OO00oo abstractC2699o0OO00oo) {
        this.OooOOo = abstractC2699o0OO00oo;
    }

    public void Oooo00O(boolean z) {
        if (z && this.OooOoO0 == null) {
            this.OooOoO0 = new O000o0oO();
        }
        this.OooOo = z;
    }

    public void Oooo00o(@InterfaceC0711Ka AbstractC2699o0OO00oo abstractC2699o0OO00oo) {
        this.OooOOoo = abstractC2699o0OO00oo;
    }

    public final void Oooo0O0(boolean z) {
        if (z != this.OooOo0o) {
            this.OooOo0o = z;
            OooOoo0();
        }
    }

    public final void Oooo0OO() {
        if (this.OooOOOO.OooO0OO().isEmpty()) {
            Oooo0O0(true);
            return;
        }
        C4044oo0000OO c4044oo0000OO = new C4044oo0000OO(this.OooOOOO.OooO0OO());
        this.OooOOo0 = c4044oo0000OO;
        c4044oo0000OO.OooOO0o();
        this.OooOOo0.OooO00o(new OooO00o());
        Oooo0O0(this.OooOOo0.OooO0oo().floatValue() == 1.0f);
        OooOO0(this.OooOOo0);
    }

    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public String getName() {
        return this.OooOOOO.OooO0oO();
    }

    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public void OooO0O0(List<InterfaceC3253oO00ooO0> list, List<InterfaceC3253oO00ooO0> list2) {
    }

    public void OooOooo(C4914oooooo0 c4914oooooo0, int i, List<C4914oooooo0> list, C4914oooooo0 c4914oooooo1) {
    }
}
