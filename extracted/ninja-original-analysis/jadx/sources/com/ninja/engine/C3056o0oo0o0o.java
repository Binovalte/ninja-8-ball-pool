package com.ninja.engine;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: com.ninja.engine.o0oo0o0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3056o0oo0o0o {
    public static final boolean OooOO0O = false;
    public static final int OooOO0o = 0;
    public static final int OooOOO = 2;
    public static final int OooOOO0 = 1;
    public static final int OooOOOO = 2;
    public boolean OooO;
    public final OooO00o OooO00o;

    @InterfaceC1485da
    public final View OooO0O0;

    @InterfaceC1485da
    public final Path OooO0OO;

    @InterfaceC1485da
    public final Paint OooO0Oo;

    @InterfaceC0711Ka
    public InterfaceC3059o0oo0oOo.C3061OooO0o0 OooO0o;

    @InterfaceC1485da
    public final Paint OooO0o0;

    @InterfaceC0711Ka
    public Drawable OooO0oO;
    public Paint OooO0oo;
    public boolean OooOO0;

    /* JADX INFO: renamed from: com.ninja.engine.o0oo0o0o$OooO00o */
    public interface OooO00o {
        void OooO0OO(Canvas canvas);

        boolean OooO0Oo();
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oo0o0o$OooO0O0 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0O0 {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3056o0oo0o0o(OooO00o oooO00o) {
        this.OooO00o = oooO00o;
        View view = (View) oooO00o;
        this.OooO0O0 = view;
        view.setWillNotDraw(false);
        this.OooO0OO = new Path();
        this.OooO0Oo = new Paint(7);
        Paint paint = new Paint(1);
        this.OooO0o0 = paint;
        paint.setColor(0);
    }

    public final float OooO(@InterfaceC1485da InterfaceC3059o0oo0oOo.C3061OooO0o0 c3061OooO0o0) {
        return A5.OooO0O0(c3061OooO0o0.OooO00o, c3061OooO0o0.OooO0O0, 0.0f, 0.0f, this.OooO0O0.getWidth(), this.OooO0O0.getHeight());
    }

    public void OooO00o() {
        if (OooOOOO == 0) {
            this.OooO = true;
            this.OooOO0 = false;
            this.OooO0O0.buildDrawingCache();
            Bitmap drawingCache = this.OooO0O0.getDrawingCache();
            if (drawingCache == null && this.OooO0O0.getWidth() != 0 && this.OooO0O0.getHeight() != 0) {
                drawingCache = Bitmap.createBitmap(this.OooO0O0.getWidth(), this.OooO0O0.getHeight(), Bitmap.Config.ARGB_8888);
                this.OooO0O0.draw(new Canvas(drawingCache));
            }
            if (drawingCache != null) {
                Paint paint = this.OooO0Oo;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(drawingCache, tileMode, tileMode));
            }
            this.OooO = false;
            this.OooOO0 = true;
        }
    }

    public void OooO0O0() {
        if (OooOOOO == 0) {
            this.OooOO0 = false;
            this.OooO0O0.destroyDrawingCache();
            this.OooO0Oo.setShader(null);
            this.OooO0O0.invalidate();
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    public void OooO0OO(@InterfaceC1485da Canvas canvas) {
        if (OooOOOo()) {
            int i = OooOOOO;
            if (i == 0) {
                InterfaceC3059o0oo0oOo.C3061OooO0o0 c3061OooO0o0 = this.OooO0o;
                canvas.drawCircle(c3061OooO0o0.OooO00o, c3061OooO0o0.OooO0O0, c3061OooO0o0.OooO0OO, this.OooO0Oo);
                if (OooOOo()) {
                    InterfaceC3059o0oo0oOo.C3061OooO0o0 c3061OooO0o1 = this.OooO0o;
                    canvas.drawCircle(c3061OooO0o1.OooO00o, c3061OooO0o1.OooO0O0, c3061OooO0o1.OooO0OO, this.OooO0o0);
                }
            } else if (i == 1) {
                int iSave = canvas.save();
                canvas.clipPath(this.OooO0OO);
                this.OooO00o.OooO0OO(canvas);
                if (OooOOo()) {
                    canvas.drawRect(0.0f, 0.0f, this.OooO0O0.getWidth(), this.OooO0O0.getHeight(), this.OooO0o0);
                }
                canvas.restoreToCount(iSave);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("Unsupported strategy " + i);
                }
                this.OooO00o.OooO0OO(canvas);
                if (OooOOo()) {
                    canvas.drawRect(0.0f, 0.0f, this.OooO0O0.getWidth(), this.OooO0O0.getHeight(), this.OooO0o0);
                }
            }
        } else {
            this.OooO00o.OooO0OO(canvas);
            if (OooOOo()) {
                canvas.drawRect(0.0f, 0.0f, this.OooO0O0.getWidth(), this.OooO0O0.getHeight(), this.OooO0o0);
            }
        }
        OooO0o(canvas);
    }

    public final void OooO0Oo(@InterfaceC1485da Canvas canvas, int i, float f) {
        this.OooO0oo.setColor(i);
        this.OooO0oo.setStrokeWidth(f);
        InterfaceC3059o0oo0oOo.C3061OooO0o0 c3061OooO0o0 = this.OooO0o;
        canvas.drawCircle(c3061OooO0o0.OooO00o, c3061OooO0o0.OooO0O0, c3061OooO0o0.OooO0OO - (f / 2.0f), this.OooO0oo);
    }

    public final void OooO0o(@InterfaceC1485da Canvas canvas) {
        if (OooOOo0()) {
            Rect bounds = this.OooO0oO.getBounds();
            float fWidth = this.OooO0o.OooO00o - (bounds.width() / 2.0f);
            float fHeight = this.OooO0o.OooO0O0 - (bounds.height() / 2.0f);
            canvas.translate(fWidth, fHeight);
            this.OooO0oO.draw(canvas);
            canvas.translate(-fWidth, -fHeight);
        }
    }

    public final void OooO0o0(@InterfaceC1485da Canvas canvas) {
        this.OooO00o.OooO0OO(canvas);
        if (OooOOo()) {
            InterfaceC3059o0oo0oOo.C3061OooO0o0 c3061OooO0o0 = this.OooO0o;
            canvas.drawCircle(c3061OooO0o0.OooO00o, c3061OooO0o0.OooO0O0, c3061OooO0o0.OooO0OO, this.OooO0o0);
        }
        if (OooOOOo()) {
            OooO0Oo(canvas, C1864jG.OooOoO0, 10.0f);
            OooO0Oo(canvas, -65536, 5.0f);
        }
        OooO0o(canvas);
    }

    @InterfaceC0711Ka
    public Drawable OooO0oO() {
        return this.OooO0oO;
    }

    @InterfaceC3158oO0000O
    public int OooO0oo() {
        return this.OooO0o0.getColor();
    }

    @InterfaceC0711Ka
    public InterfaceC3059o0oo0oOo.C3061OooO0o0 OooOO0() {
        InterfaceC3059o0oo0oOo.C3061OooO0o0 c3061OooO0o0 = this.OooO0o;
        if (c3061OooO0o0 == null) {
            return null;
        }
        InterfaceC3059o0oo0oOo.C3061OooO0o0 c3061OooO0o1 = new InterfaceC3059o0oo0oOo.C3061OooO0o0(c3061OooO0o0);
        if (c3061OooO0o1.OooO00o()) {
            c3061OooO0o1.OooO0OO = OooO(c3061OooO0o1);
        }
        return c3061OooO0o1;
    }

    public final void OooOO0O() {
        if (OooOOOO == 1) {
            this.OooO0OO.rewind();
            InterfaceC3059o0oo0oOo.C3061OooO0o0 c3061OooO0o0 = this.OooO0o;
            if (c3061OooO0o0 != null) {
                this.OooO0OO.addCircle(c3061OooO0o0.OooO00o, c3061OooO0o0.OooO0O0, c3061OooO0o0.OooO0OO, Path.Direction.CW);
            }
        }
        this.OooO0O0.invalidate();
    }

    public boolean OooOO0o() {
        return this.OooO00o.OooO0Oo() && !OooOOOo();
    }

    public void OooOOO(@InterfaceC3158oO0000O int i) {
        this.OooO0o0.setColor(i);
        this.OooO0O0.invalidate();
    }

    public void OooOOO0(@InterfaceC0711Ka Drawable drawable) {
        this.OooO0oO = drawable;
        this.OooO0O0.invalidate();
    }

    public void OooOOOO(@InterfaceC0711Ka InterfaceC3059o0oo0oOo.C3061OooO0o0 c3061OooO0o0) {
        if (c3061OooO0o0 == null) {
            this.OooO0o = null;
        } else {
            InterfaceC3059o0oo0oOo.C3061OooO0o0 c3061OooO0o1 = this.OooO0o;
            if (c3061OooO0o1 == null) {
                this.OooO0o = new InterfaceC3059o0oo0oOo.C3061OooO0o0(c3061OooO0o0);
            } else {
                c3061OooO0o1.OooO0OO(c3061OooO0o0);
            }
            if (A5.OooO0o0(c3061OooO0o0.OooO0OO, OooO(c3061OooO0o0), 1.0E-4f)) {
                this.OooO0o.OooO0OO = Float.MAX_VALUE;
            }
        }
        OooOO0O();
    }

    public final boolean OooOOOo() {
        InterfaceC3059o0oo0oOo.C3061OooO0o0 c3061OooO0o0 = this.OooO0o;
        boolean z = c3061OooO0o0 == null || c3061OooO0o0.OooO00o();
        if (OooOOOO == 0) {
            return !z && this.OooOO0;
        }
        return !z;
    }

    public final boolean OooOOo() {
        return (this.OooO || Color.alpha(this.OooO0o0.getColor()) == 0) ? false : true;
    }

    public final boolean OooOOo0() {
        return (this.OooO || this.OooO0oO == null || this.OooO0o == null) ? false : true;
    }
}
