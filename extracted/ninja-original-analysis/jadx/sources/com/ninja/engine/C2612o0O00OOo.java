package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: renamed from: com.ninja.engine.o0O00OOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2612o0O00OOo extends AbstractC3645oOOOooO<O0o0ooo> {
    public float OooO0O0;
    public float OooO0OO;
    public float OooO0Oo;

    @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
    public float OooO0o;
    public boolean OooO0o0;

    public C2612o0O00OOo(@InterfaceC1485da O0o0ooo o0o0ooo) {
        super(o0o0ooo);
        this.OooO0O0 = 300.0f;
    }

    public final void OooO(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Paint paint, @InterfaceC1485da PointF pointF, float f, float f2) {
        OooOO0(canvas, paint, pointF, null, f, f2);
    }

    @Override // com.ninja.engine.AbstractC3645oOOOooO
    public void OooO00o(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Rect rect, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f, boolean z, boolean z2) {
        this.OooO0O0 = rect.width();
        float f2 = ((O0o0ooo) this.OooO00o).OooO00o;
        canvas.translate(rect.left + (rect.width() / 2.0f), rect.top + (rect.height() / 2.0f) + Math.max(0.0f, (rect.height() - f2) / 2.0f));
        if (((O0o0ooo) this.OooO00o).OooOO0) {
            canvas.scale(-1.0f, 1.0f);
        }
        float f3 = this.OooO0O0 / 2.0f;
        float f4 = f2 / 2.0f;
        canvas.clipRect(-f3, -f4, f3, f4);
        S s = this.OooO00o;
        this.OooO0o0 = ((O0o0ooo) s).OooO00o / 2 == ((O0o0ooo) s).OooO0O0;
        this.OooO0OO = ((O0o0ooo) s).OooO00o * f;
        this.OooO0Oo = Math.min(((O0o0ooo) s).OooO00o / 2, ((O0o0ooo) s).OooO0O0) * f;
        if (z || z2) {
            if ((z && ((O0o0ooo) this.OooO00o).OooO0o0 == 2) || (z2 && ((O0o0ooo) this.OooO00o).OooO0o == 1)) {
                canvas.scale(1.0f, -1.0f);
            }
            if (z || (z2 && ((O0o0ooo) this.OooO00o).OooO0o != 3)) {
                canvas.translate(0.0f, (((O0o0ooo) this.OooO00o).OooO00o * (1.0f - f)) / 2.0f);
            }
        }
        if (z2 && ((O0o0ooo) this.OooO00o).OooO0o == 3) {
            this.OooO0o = f;
        } else {
            this.OooO0o = 1.0f;
        }
    }

    @Override // com.ninja.engine.AbstractC3645oOOOooO
    public void OooO0O0(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Paint paint, @InterfaceC3158oO0000O int i, @InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i2) {
        int iOooO00o = H1.OooO00o(i, i2);
        if (((O0o0ooo) this.OooO00o).OooOO0O <= 0 || iOooO00o == 0) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(iOooO00o);
        PointF pointF = new PointF((this.OooO0O0 / 2.0f) - (this.OooO0OO / 2.0f), 0.0f);
        S s = this.OooO00o;
        OooO(canvas, paint, pointF, ((O0o0ooo) s).OooOO0O, ((O0o0ooo) s).OooOO0O);
    }

    @Override // com.ninja.engine.AbstractC3645oOOOooO
    public void OooO0OO(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Paint paint, @InterfaceC1485da AbstractC3645oOOOooO.OooO00o oooO00o, int i) {
        int iOooO00o = H1.OooO00o(oooO00o.OooO0OO, i);
        float f = oooO00o.OooO00o;
        float f2 = oooO00o.OooO0O0;
        int i2 = oooO00o.OooO0Oo;
        OooO0oo(canvas, paint, f, f2, iOooO00o, i2, i2);
    }

    @Override // com.ninja.engine.AbstractC3645oOOOooO
    public void OooO0Oo(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Paint paint, float f, float f2, int i, int i2, @InterfaceC5553yi int i3) {
        OooO0oo(canvas, paint, f, f2, H1.OooO00o(i, i2), i3, i3);
    }

    @Override // com.ninja.engine.AbstractC3645oOOOooO
    public int OooO0o() {
        return -1;
    }

    @Override // com.ninja.engine.AbstractC3645oOOOooO
    public int OooO0o0() {
        return ((O0o0ooo) this.OooO00o).OooO00o;
    }

    public final void OooO0oo(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Paint paint, float f, float f2, @InterfaceC3158oO0000O int i, @InterfaceC5553yi int i2, @InterfaceC5553yi int i3) {
        float fOooO0Oo = B5.OooO0Oo(f, 0.0f, 1.0f);
        float fOooO0Oo2 = B5.OooO0Oo(f2, 0.0f, 1.0f);
        float fOooO0o = A5.OooO0o(1.0f - this.OooO0o, 1.0f, fOooO0Oo);
        float fOooO0o2 = A5.OooO0o(1.0f - this.OooO0o, 1.0f, fOooO0Oo2);
        int iOooO0Oo = (int) ((i2 * B5.OooO0Oo(fOooO0o, 0.0f, 0.01f)) / 0.01f);
        int iOooO0Oo2 = (int) ((i3 * (1.0f - B5.OooO0Oo(fOooO0o2, 0.99f, 1.0f))) / 0.01f);
        float f3 = this.OooO0O0;
        int i4 = (int) ((fOooO0o * f3) + iOooO0Oo);
        int i5 = (int) ((fOooO0o2 * f3) - iOooO0Oo2);
        float f4 = (-f3) / 2.0f;
        if (i4 <= i5) {
            float f5 = this.OooO0Oo;
            float f6 = i4 + f5;
            float f7 = i5 - f5;
            float f8 = f5 * 2.0f;
            paint.setColor(i);
            paint.setAntiAlias(true);
            paint.setStrokeWidth(this.OooO0OO);
            if (f6 >= f7) {
                OooOO0(canvas, paint, new PointF(f6 + f4, 0.0f), new PointF(f7 + f4, 0.0f), f8, this.OooO0OO);
                return;
            }
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(this.OooO0o0 ? Paint.Cap.ROUND : Paint.Cap.BUTT);
            float f9 = f6 + f4;
            float f10 = f7 + f4;
            canvas.drawLine(f9, 0.0f, f10, 0.0f, paint);
            if (this.OooO0o0 || this.OooO0Oo <= 0.0f) {
                return;
            }
            paint.setStyle(Paint.Style.FILL);
            if (f6 > 0.0f) {
                OooO(canvas, paint, new PointF(f9, 0.0f), f8, this.OooO0OO);
            }
            if (f7 < this.OooO0O0) {
                OooO(canvas, paint, new PointF(f10, 0.0f), f8, this.OooO0OO);
            }
        }
    }

    public final void OooOO0(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Paint paint, @InterfaceC1485da PointF pointF, @InterfaceC0711Ka PointF pointF2, float f, float f2) {
        float fMin = Math.min(f2, this.OooO0OO);
        float f3 = f / 2.0f;
        float fMin2 = Math.min(f3, (this.OooO0Oo * fMin) / this.OooO0OO);
        RectF rectF = new RectF((-f) / 2.0f, (-fMin) / 2.0f, f3, fMin / 2.0f);
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        if (pointF2 != null) {
            canvas.translate(pointF2.x, pointF2.y);
            Path path = new Path();
            path.addRoundRect(rectF, fMin2, fMin2, Path.Direction.CCW);
            canvas.clipPath(path);
            canvas.translate(-pointF2.x, -pointF2.y);
        }
        canvas.translate(pointF.x, pointF.y);
        canvas.drawRoundRect(rectF, fMin2, fMin2, paint);
        canvas.restore();
    }
}
