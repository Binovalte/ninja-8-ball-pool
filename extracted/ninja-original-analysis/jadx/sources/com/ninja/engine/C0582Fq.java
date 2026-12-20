package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: renamed from: com.ninja.engine.Fq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C0582Fq {
    public static final int OooO = 68;
    public static final int OooOO0 = 20;
    public static final int OooOO0O = 0;

    @InterfaceC1485da
    public final Paint OooO00o;

    @InterfaceC1485da
    public final Paint OooO0O0;

    @InterfaceC1485da
    public final Paint OooO0OO;
    public int OooO0Oo;
    public int OooO0o;
    public int OooO0o0;
    public final Path OooO0oO;
    public final Paint OooO0oo;
    public static final int[] OooOO0o = new int[3];
    public static final float[] OooOOO0 = {0.0f, 0.5f, 1.0f};
    public static final int[] OooOOO = new int[4];
    public static final float[] OooOOOO = {0.0f, 0.0f, 0.5f, 1.0f};

    public C0582Fq() {
        this(C1864jG.OooOoO0);
    }

    public void OooO00o(@InterfaceC1485da Canvas canvas, @InterfaceC0711Ka Matrix matrix, @InterfaceC1485da RectF rectF, int i, float f, float f2) {
        boolean z = f2 < 0.0f;
        Path path = this.OooO0oO;
        if (z) {
            int[] iArr = OooOOO;
            iArr[0] = 0;
            iArr[1] = this.OooO0o;
            iArr[2] = this.OooO0o0;
            iArr[3] = this.OooO0Oo;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f, f2);
            path.close();
            float f3 = -i;
            rectF.inset(f3, f3);
            int[] iArr2 = OooOOO;
            iArr2[0] = 0;
            iArr2[1] = this.OooO0Oo;
            iArr2[2] = this.OooO0o0;
            iArr2[3] = this.OooO0o;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f4 = 1.0f - (i / fWidth);
        float[] fArr = OooOOOO;
        fArr[1] = f4;
        fArr[2] = ((1.0f - f4) / 2.0f) + f4;
        this.OooO0O0.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, OooOOO, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.OooO0oo);
        }
        canvas.drawArc(rectF, f, f2, true, this.OooO0O0);
        canvas.restore();
    }

    public void OooO0O0(@InterfaceC1485da Canvas canvas, @InterfaceC0711Ka Matrix matrix, @InterfaceC1485da RectF rectF, int i) {
        rectF.bottom += i;
        rectF.offset(0.0f, -i);
        int[] iArr = OooOO0o;
        iArr[0] = this.OooO0o;
        iArr[1] = this.OooO0o0;
        iArr[2] = this.OooO0Oo;
        Paint paint = this.OooO0OO;
        float f = rectF.left;
        paint.setShader(new LinearGradient(f, rectF.top, f, rectF.bottom, iArr, OooOOO0, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.OooO0OO);
        canvas.restore();
    }

    public void OooO0OO(@InterfaceC1485da Canvas canvas, @InterfaceC0711Ka Matrix matrix, @InterfaceC1485da RectF rectF, int i, float f, float f2, @InterfaceC1485da float[] fArr) {
        if (f2 > 0.0f) {
            f += f2;
            f2 = -f2;
        }
        OooO00o(canvas, matrix, rectF, i, f, f2);
        Path path = this.OooO0oO;
        path.rewind();
        path.moveTo(fArr[0], fArr[1]);
        path.arcTo(rectF, f, f2);
        path.close();
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        canvas.drawPath(path, this.OooO0oo);
        canvas.drawPath(path, this.OooO00o);
        canvas.restore();
    }

    @InterfaceC1485da
    public Paint OooO0Oo() {
        return this.OooO00o;
    }

    public void OooO0o0(int i) {
        this.OooO0Oo = C3179oO000o0o.OooOooO(i, 68);
        this.OooO0o0 = C3179oO000o0o.OooOooO(i, 20);
        this.OooO0o = C3179oO000o0o.OooOooO(i, 0);
        this.OooO00o.setColor(this.OooO0Oo);
    }

    public C0582Fq(int i) {
        this.OooO0oO = new Path();
        Paint paint = new Paint();
        this.OooO0oo = paint;
        this.OooO00o = new Paint();
        OooO0o0(i);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.OooO0O0 = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.OooO0OO = new Paint(paint2);
    }
}
