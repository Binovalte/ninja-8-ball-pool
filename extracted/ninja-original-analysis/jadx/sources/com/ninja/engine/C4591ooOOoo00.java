package com.ninja.engine;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: renamed from: com.ninja.engine.ooOOoo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4591ooOOoo00 extends AbstractC2699o0OO00oo {
    public final Paint OooOooO;
    public final Rect OooOooo;
    public final Rect Oooo000;

    @InterfaceC0711Ka
    public o0OO00OO<ColorFilter, ColorFilter> Oooo00O;

    public C4591ooOOoo00(C1937k c1937k, O00O00 o00o00) {
        super(c1937k, o00o00);
        this.OooOooO = new O000o0oO(3);
        this.OooOooo = new Rect();
        this.Oooo000 = new Rect();
    }

    @Override // com.ninja.engine.AbstractC2699o0OO00oo, com.ninja.engine.InterfaceC3646oOOOooO0
    public void OooO0OO(RectF rectF, Matrix matrix, boolean z) {
        super.OooO0OO(rectF, matrix, z);
        Bitmap bitmapOooo0o0 = Oooo0o0();
        if (bitmapOooo0o0 != null) {
            rectF.set(0.0f, 0.0f, bitmapOooo0o0.getWidth() * C1862jF.OooO0o0(), bitmapOooo0o0.getHeight() * C1862jF.OooO0o0());
            this.OooOOO0.mapRect(rectF);
        }
    }

    @Override // com.ninja.engine.AbstractC2699o0OO00oo, com.ninja.engine.InterfaceC4916oooooo0O
    public <T> void OooO0o0(T t, @InterfaceC0711Ka F<T> f) {
        super.OooO0o0(t, f);
        if (t == InterfaceC5509y.OooOooo) {
            this.Oooo00O = f == null ? null : new C5595zF(f);
        }
    }

    @Override // com.ninja.engine.AbstractC2699o0OO00oo
    public void OooOo0(@InterfaceC1485da Canvas canvas, Matrix matrix, int i) {
        Bitmap bitmapOooo0o0 = Oooo0o0();
        if (bitmapOooo0o0 == null || bitmapOooo0o0.isRecycled()) {
            return;
        }
        float fOooO0o0 = C1862jF.OooO0o0();
        this.OooOooO.setAlpha(i);
        o0OO00OO<ColorFilter, ColorFilter> o0oo00oo = this.Oooo00O;
        if (o0oo00oo != null) {
            this.OooOooO.setColorFilter(o0oo00oo.OooO0oo());
        }
        canvas.save();
        canvas.concat(matrix);
        this.OooOooo.set(0, 0, bitmapOooo0o0.getWidth(), bitmapOooo0o0.getHeight());
        this.Oooo000.set(0, 0, (int) (bitmapOooo0o0.getWidth() * fOooO0o0), (int) (bitmapOooo0o0.getHeight() * fOooO0o0));
        canvas.drawBitmap(bitmapOooo0o0, this.OooOooo, this.Oooo000, this.OooOooO);
        canvas.restore();
    }

    @InterfaceC0711Ka
    public final Bitmap Oooo0o0() {
        return this.OooOOO.OooOoo0(this.OooOOOO.OooOO0O());
    }
}
