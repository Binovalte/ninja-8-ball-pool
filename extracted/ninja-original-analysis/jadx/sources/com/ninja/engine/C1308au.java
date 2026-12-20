package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: renamed from: com.ninja.engine.au, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1308au extends AbstractC2699o0OO00oo {
    public final RectF OooOooO;
    public final Paint OooOooo;

    @InterfaceC0711Ka
    public o0OO00OO<ColorFilter, ColorFilter> Oooo0;
    public final float[] Oooo000;
    public final Path Oooo00O;
    public final O00O00 Oooo00o;

    public C1308au(C1937k c1937k, O00O00 o00o00) {
        super(c1937k, o00o00);
        this.OooOooO = new RectF();
        O000o0oO o000o0oO = new O000o0oO();
        this.OooOooo = o000o0oO;
        this.Oooo000 = new float[8];
        this.Oooo00O = new Path();
        this.Oooo00o = o00o00;
        o000o0oO.setAlpha(0);
        o000o0oO.setStyle(Paint.Style.FILL);
        o000o0oO.setColor(o00o00.OooOOO0());
    }

    @Override // com.ninja.engine.AbstractC2699o0OO00oo, com.ninja.engine.InterfaceC3646oOOOooO0
    public void OooO0OO(RectF rectF, Matrix matrix, boolean z) {
        super.OooO0OO(rectF, matrix, z);
        this.OooOooO.set(0.0f, 0.0f, this.Oooo00o.OooOOOO(), this.Oooo00o.OooOOO());
        this.OooOOO0.mapRect(this.OooOooO);
        rectF.set(this.OooOooO);
    }

    @Override // com.ninja.engine.AbstractC2699o0OO00oo, com.ninja.engine.InterfaceC4916oooooo0O
    public <T> void OooO0o0(T t, @InterfaceC0711Ka F<T> f) {
        super.OooO0o0(t, f);
        if (t == InterfaceC5509y.OooOooo) {
            this.Oooo0 = f == null ? null : new C5595zF(f);
        }
    }

    @Override // com.ninja.engine.AbstractC2699o0OO00oo
    public void OooOo0(Canvas canvas, Matrix matrix, int i) {
        int iAlpha = Color.alpha(this.Oooo00o.OooOOO0());
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((i / 255.0f) * (((iAlpha / 255.0f) * (this.OooOo0O.OooO0oo() == null ? 100 : this.OooOo0O.OooO0oo().OooO0oo().intValue())) / 100.0f) * 255.0f);
        this.OooOooo.setAlpha(iIntValue);
        o0OO00OO<ColorFilter, ColorFilter> o0oo00oo = this.Oooo0;
        if (o0oo00oo != null) {
            this.OooOooo.setColorFilter(o0oo00oo.OooO0oo());
        }
        if (iIntValue > 0) {
            float[] fArr = this.Oooo000;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.Oooo00o.OooOOOO();
            float[] fArr2 = this.Oooo000;
            fArr2[3] = 0.0f;
            fArr2[4] = this.Oooo00o.OooOOOO();
            this.Oooo000[5] = this.Oooo00o.OooOOO();
            float[] fArr3 = this.Oooo000;
            fArr3[6] = 0.0f;
            fArr3[7] = this.Oooo00o.OooOOO();
            matrix.mapPoints(this.Oooo000);
            this.Oooo00O.reset();
            Path path = this.Oooo00O;
            float[] fArr4 = this.Oooo000;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.Oooo00O;
            float[] fArr5 = this.Oooo000;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.Oooo00O;
            float[] fArr6 = this.Oooo000;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.Oooo00O;
            float[] fArr7 = this.Oooo000;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.Oooo00O;
            float[] fArr8 = this.Oooo000;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.Oooo00O.close();
            canvas.drawPath(this.Oooo00O, this.OooOooo);
        }
    }
}
