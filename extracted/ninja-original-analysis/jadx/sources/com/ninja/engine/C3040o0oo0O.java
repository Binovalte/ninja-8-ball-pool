package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: renamed from: com.ninja.engine.o0oo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3040o0oo0O extends AbstractC3645oOOOooO<C3048o0oo0OOo> {
    public static final float OooO0oO = 0.01f;
    public float OooO0O0;
    public float OooO0OO;
    public float OooO0Oo;

    @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
    public float OooO0o;
    public boolean OooO0o0;

    public C3040o0oo0O(@InterfaceC1485da C3048o0oo0OOo c3048o0oo0OOo) {
        super(c3048o0oo0OOo);
    }

    public final void OooO(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Paint paint, float f, float f2, float f3) {
        OooOO0(canvas, paint, f, f2, f3, 1.0f);
    }

    @Override // com.ninja.engine.AbstractC3645oOOOooO
    public void OooO00o(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Rect rect, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f, boolean z, boolean z2) {
        float f2;
        float fWidth = rect.width() / OooO0o();
        float fHeight = rect.height() / OooO0o0();
        S s = this.OooO00o;
        float f3 = (((C3048o0oo0OOo) s).OooO0oo / 2.0f) + ((C3048o0oo0OOo) s).OooO;
        canvas.translate((f3 * fWidth) + rect.left, (f3 * fHeight) + rect.top);
        canvas.rotate(-90.0f);
        canvas.scale(fWidth, fHeight);
        if (((C3048o0oo0OOo) this.OooO00o).OooOO0 != 0) {
            canvas.scale(1.0f, -1.0f);
        }
        float f4 = -f3;
        canvas.clipRect(f4, f4, f3, f3);
        S s2 = this.OooO00o;
        this.OooO0o0 = ((C3048o0oo0OOo) s2).OooO00o / 2 <= ((C3048o0oo0OOo) s2).OooO0O0;
        this.OooO0O0 = ((C3048o0oo0OOo) s2).OooO00o * f;
        this.OooO0OO = Math.min(((C3048o0oo0OOo) s2).OooO00o / 2, ((C3048o0oo0OOo) s2).OooO0O0) * f;
        S s3 = this.OooO00o;
        float f5 = (((C3048o0oo0OOo) s3).OooO0oo - ((C3048o0oo0OOo) s3).OooO00o) / 2.0f;
        this.OooO0Oo = f5;
        if (z || z2) {
            if ((z && ((C3048o0oo0OOo) s3).OooO0o0 == 2) || (z2 && ((C3048o0oo0OOo) s3).OooO0o == 1)) {
                f2 = f5 + (((1.0f - f) * ((C3048o0oo0OOo) s3).OooO00o) / 2.0f);
            } else if ((z && ((C3048o0oo0OOo) s3).OooO0o0 == 1) || (z2 && ((C3048o0oo0OOo) s3).OooO0o == 2)) {
                f2 = f5 - (((1.0f - f) * ((C3048o0oo0OOo) s3).OooO00o) / 2.0f);
            }
            this.OooO0Oo = f2;
        }
        if (z2 && ((C3048o0oo0OOo) s3).OooO0o == 3) {
            this.OooO0o = f;
        } else {
            this.OooO0o = 1.0f;
        }
    }

    @Override // com.ninja.engine.AbstractC3645oOOOooO
    public void OooO0OO(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Paint paint, @InterfaceC1485da AbstractC3645oOOOooO.OooO00o oooO00o, @InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i) {
        int iOooO00o = H1.OooO00o(oooO00o.OooO0OO, i);
        float f = oooO00o.OooO00o;
        float f2 = oooO00o.OooO0O0;
        int i2 = oooO00o.OooO0Oo;
        OooO0oo(canvas, paint, f, f2, iOooO00o, i2, i2);
    }

    @Override // com.ninja.engine.AbstractC3645oOOOooO
    public void OooO0Oo(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Paint paint, float f, float f2, @InterfaceC3158oO0000O int i, @InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i2, int i3) {
        OooO0oo(canvas, paint, f, f2, H1.OooO00o(i, i2), i3, i3);
    }

    @Override // com.ninja.engine.AbstractC3645oOOOooO
    public int OooO0o() {
        return OooOO0O();
    }

    @Override // com.ninja.engine.AbstractC3645oOOOooO
    public int OooO0o0() {
        return OooOO0O();
    }

    public final void OooO0oo(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Paint paint, float f, float f2, @InterfaceC3158oO0000O int i, @InterfaceC5553yi int i2, @InterfaceC5553yi int i3) {
        float f3 = f2 >= f ? f2 - f : (f2 + 1.0f) - f;
        float f4 = f % 1.0f;
        if (this.OooO0o < 1.0f) {
            float f5 = f4 + f3;
            if (f5 > 1.0f) {
                OooO0oo(canvas, paint, f4, 1.0f, i, i2, 0);
                OooO0oo(canvas, paint, 1.0f, f5, i, 0, i3);
                return;
            }
        }
        float degrees = (float) Math.toDegrees(this.OooO0OO / this.OooO0Oo);
        if (f4 == 0.0f && f3 >= 0.99f) {
            f3 += ((f3 - 0.99f) * ((degrees * 2.0f) / 360.0f)) / 0.01f;
        }
        float fOooO0o = A5.OooO0o(1.0f - this.OooO0o, 1.0f, f4);
        float fOooO0o2 = A5.OooO0o(0.0f, this.OooO0o, f3);
        float degrees2 = (float) Math.toDegrees(i2 / this.OooO0Oo);
        float degrees3 = ((fOooO0o2 * 360.0f) - degrees2) - ((float) Math.toDegrees(i3 / this.OooO0Oo));
        float f6 = (fOooO0o * 360.0f) + degrees2;
        if (degrees3 <= 0.0f) {
            return;
        }
        paint.setAntiAlias(true);
        paint.setColor(i);
        paint.setStrokeWidth(this.OooO0O0);
        float f7 = degrees * 2.0f;
        if (degrees3 < f7) {
            float f8 = degrees3 / f7;
            paint.setStyle(Paint.Style.FILL);
            OooOO0(canvas, paint, f6 + (degrees * f8), this.OooO0OO * 2.0f, this.OooO0O0, f8);
            return;
        }
        float f9 = this.OooO0Oo;
        RectF rectF = new RectF(-f9, -f9, f9, f9);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(this.OooO0o0 ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        float f10 = f6 + degrees;
        canvas.drawArc(rectF, f10, degrees3 - f7, false, paint);
        if (this.OooO0o0 || this.OooO0OO <= 0.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        OooO(canvas, paint, f10, this.OooO0OO * 2.0f, this.OooO0O0);
        OooO(canvas, paint, (f6 + degrees3) - degrees, this.OooO0OO * 2.0f, this.OooO0O0);
    }

    public final void OooOO0(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Paint paint, float f, float f2, float f3, float f4) {
        float fMin = (int) Math.min(f3, this.OooO0O0);
        float f5 = f2 / 2.0f;
        float fMin2 = Math.min(f5, (this.OooO0OO * fMin) / this.OooO0O0);
        RectF rectF = new RectF((-fMin) / 2.0f, (-f2) / 2.0f, fMin / 2.0f, f5);
        canvas.save();
        double d = f;
        canvas.translate((float) (((double) this.OooO0Oo) * Math.cos(Math.toRadians(d))), (float) (((double) this.OooO0Oo) * Math.sin(Math.toRadians(d))));
        canvas.rotate(f);
        canvas.scale(f4, f4);
        canvas.drawRoundRect(rectF, fMin2, fMin2, paint);
        canvas.restore();
    }

    public final int OooOO0O() {
        S s = this.OooO00o;
        return ((C3048o0oo0OOo) s).OooO0oo + (((C3048o0oo0OOo) s).OooO * 2);
    }

    @Override // com.ninja.engine.AbstractC3645oOOOooO
    public void OooO0O0(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Paint paint, @InterfaceC3158oO0000O int i, @InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i2) {
    }
}
