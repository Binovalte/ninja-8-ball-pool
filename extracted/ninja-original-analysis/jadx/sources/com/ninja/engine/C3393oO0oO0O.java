package com.ninja.engine;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.oO0oO0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3393oO0oO0O extends C1851j5 {

    @InterfaceC1485da
    public OooO0O0 OoooOOO;

    /* JADX INFO: renamed from: com.ninja.engine.oO0oO0O$OooO0OO */
    public static class OooO0OO extends C3393oO0oO0O {
        public Paint OoooOOo;
        public int OoooOo0;

        public OooO0OO(@InterfaceC1485da OooO0O0 oooO0O0) {
            super(oooO0O0);
        }

        @Override // com.ninja.engine.C1851j5
        public void OooOo00(@InterfaceC1485da Canvas canvas) {
            super.OooOo00(canvas);
            canvas.drawRect(this.OoooOOO.OooOo0o, o0000OO0());
        }

        @Override // com.ninja.engine.C1851j5, android.graphics.drawable.Drawable
        public void draw(@InterfaceC1485da Canvas canvas) {
            o0000OOO(canvas);
            super.draw(canvas);
            o0000OO(canvas);
        }

        public final void o0000OO(@InterfaceC1485da Canvas canvas) {
            if (o0000Oo0(getCallback())) {
                return;
            }
            canvas.restoreToCount(this.OoooOo0);
        }

        public final Paint o0000OO0() {
            if (this.OoooOOo == null) {
                Paint paint = new Paint(1);
                this.OoooOOo = paint;
                paint.setStyle(Paint.Style.FILL_AND_STROKE);
                this.OoooOOo.setColor(-1);
                this.OoooOOo.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            }
            return this.OoooOOo;
        }

        public final void o0000OOO(@InterfaceC1485da Canvas canvas) {
            Drawable.Callback callback = getCallback();
            if (!o0000Oo0(callback)) {
                o0000OOo(canvas);
                return;
            }
            View view = (View) callback;
            if (view.getLayerType() != 2) {
                view.setLayerType(2, null);
            }
        }

        public final void o0000OOo(@InterfaceC1485da Canvas canvas) {
            this.OoooOo0 = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        }

        public final boolean o0000Oo0(Drawable.Callback callback) {
            return callback instanceof View;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0oO0O$OooO0Oo, reason: case insensitive filesystem */
    @TargetApi(18)
    public static class C3394OooO0Oo extends C3393oO0oO0O {
        public C3394OooO0Oo(@InterfaceC1485da OooO0O0 oooO0O0) {
            super(oooO0O0);
        }

        @Override // com.ninja.engine.C1851j5
        public void OooOo00(@InterfaceC1485da Canvas canvas) {
            if (this.OoooOOO.OooOo0o.isEmpty()) {
                super.OooOo00(canvas);
                return;
            }
            canvas.save();
            if (Build.VERSION.SDK_INT >= 26) {
                canvas.clipOutRect(this.OoooOOO.OooOo0o);
            } else {
                canvas.clipRect(this.OoooOOO.OooOo0o, Region.Op.DIFFERENCE);
            }
            super.OooOo00(canvas);
            canvas.restore();
        }
    }

    public C3393oO0oO0O(@InterfaceC1485da OooO0O0 oooO0O0) {
        super(oooO0O0);
        this.OoooOOO = oooO0O0;
    }

    public static C3393oO0oO0O o0000oO(@InterfaceC0711Ka C0668Iq c0668Iq) {
        if (c0668Iq == null) {
            c0668Iq = new C0668Iq();
        }
        return o0000oo(new OooO0O0(c0668Iq, new RectF()));
    }

    public static C3393oO0oO0O o0000oo(@InterfaceC1485da OooO0O0 oooO0O0) {
        return new C3394OooO0Oo(oooO0O0);
    }

    @Override // com.ninja.engine.C1851j5, android.graphics.drawable.Drawable
    @InterfaceC1485da
    public Drawable mutate() {
        this.OoooOOO = new OooO0O0(this.OoooOOO);
        return this;
    }

    public void o0000O(@InterfaceC1485da RectF rectF) {
        o000OO(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public boolean o0000O0() {
        return !this.OoooOOO.OooOo0o.isEmpty();
    }

    public void o0000O0O() {
        o000OO(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public void o000OO(float f, float f2, float f3, float f4) {
        if (f == this.OoooOOO.OooOo0o.left && f2 == this.OoooOOO.OooOo0o.top && f3 == this.OoooOOO.OooOo0o.right && f4 == this.OoooOOO.OooOo0o.bottom) {
            return;
        }
        this.OoooOOO.OooOo0o.set(f, f2, f3, f4);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0oO0O$OooO0O0 */
    public static final class OooO0O0 extends C1851j5.C1852OooO0Oo {

        @InterfaceC1485da
        public final RectF OooOo0o;

        public OooO0O0(@InterfaceC1485da OooO0O0 oooO0O0) {
            super(oooO0O0);
            this.OooOo0o = oooO0O0.OooOo0o;
        }

        @Override // com.ninja.engine.C1851j5.C1852OooO0Oo, android.graphics.drawable.Drawable.ConstantState
        @InterfaceC1485da
        public Drawable newDrawable() {
            C3393oO0oO0O c3393oO0oO0OO0000oo = C3393oO0oO0O.o0000oo(this);
            c3393oO0oO0OO0000oo.invalidateSelf();
            return c3393oO0oO0OO0000oo;
        }

        public OooO0O0(@InterfaceC1485da C0668Iq c0668Iq, @InterfaceC1485da RectF rectF) {
            super(c0668Iq, null);
            this.OooOo0o = rectF;
        }
    }
}
