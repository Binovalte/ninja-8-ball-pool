package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: com.ninja.engine.oOOOoOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3633oOOOoOoO extends Drawable {
    public static final int OooOOO = 1;
    public static final int OooOOO0 = 0;
    public static final int OooOOOO = 2;
    public static final int OooOOOo = 3;
    public static final float OooOOo0 = (float) Math.toRadians(45.0d);
    public boolean OooO;
    public final Paint OooO00o;
    public float OooO0O0;
    public float OooO0OO;
    public float OooO0Oo;
    public boolean OooO0o;
    public float OooO0o0;
    public final Path OooO0oO;
    public final int OooO0oo;
    public float OooOO0;
    public float OooOO0O;
    public int OooOO0o;

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoOoO$OooO00o */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO00o {
    }

    public C3633oOOOoOoO(Context context) {
        Paint paint = new Paint();
        this.OooO00o = paint;
        this.OooO0oO = new Path();
        this.OooO = false;
        this.OooOO0o = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, C5554yj.OooOOO0.o00OOOO0, C5554yj.OooO0O0.o000O000, C5554yj.C5559OooOO0o.o000O00O);
        OooOOOo(typedArrayObtainStyledAttributes.getColor(C5554yj.OooOOO0.o00OOOo0, 0));
        OooOOOO(typedArrayObtainStyledAttributes.getDimension(C5554yj.OooOOO0.o00OOooO, 0.0f));
        OooOo00(typedArrayObtainStyledAttributes.getBoolean(C5554yj.OooOOO0.o00OOoo, true));
        OooOOo(Math.round(typedArrayObtainStyledAttributes.getDimension(C5554yj.OooOOO0.o00OOOoO, 0.0f)));
        this.OooO0oo = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5554yj.OooOOO0.o00OOOo, 0);
        this.OooO0OO = Math.round(typedArrayObtainStyledAttributes.getDimension(C5554yj.OooOOO0.oOooo0o, 0.0f));
        this.OooO0O0 = Math.round(typedArrayObtainStyledAttributes.getDimension(C5554yj.OooOOO0.o00OOOO, 0.0f));
        this.OooO0Oo = typedArrayObtainStyledAttributes.getDimension(C5554yj.OooOOO0.o00OOOOo, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float OooOO0O(float f, float f2, float f3) {
        return f + ((f2 - f) * f3);
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
    public float OooO() {
        return this.OooOO0;
    }

    public float OooO00o() {
        return this.OooO0O0;
    }

    public float OooO0O0() {
        return this.OooO0Oo;
    }

    public float OooO0OO() {
        return this.OooO0OO;
    }

    public float OooO0Oo() {
        return this.OooO00o.getStrokeWidth();
    }

    public int OooO0o() {
        return this.OooOO0o;
    }

    @InterfaceC3158oO0000O
    public int OooO0o0() {
        return this.OooO00o.getColor();
    }

    public float OooO0oO() {
        return this.OooO0o0;
    }

    public final Paint OooO0oo() {
        return this.OooO00o;
    }

    public boolean OooOO0() {
        return this.OooO0o;
    }

    public void OooOO0o(float f) {
        if (this.OooO0O0 != f) {
            this.OooO0O0 = f;
            invalidateSelf();
        }
    }

    public void OooOOO(float f) {
        if (this.OooO0OO != f) {
            this.OooO0OO = f;
            invalidateSelf();
        }
    }

    public void OooOOO0(float f) {
        if (this.OooO0Oo != f) {
            this.OooO0Oo = f;
            invalidateSelf();
        }
    }

    public void OooOOOO(float f) {
        if (this.OooO00o.getStrokeWidth() != f) {
            this.OooO00o.setStrokeWidth(f);
            this.OooOO0O = (float) (((double) (f / 2.0f)) * Math.cos(OooOOo0));
            invalidateSelf();
        }
    }

    public void OooOOOo(@InterfaceC3158oO0000O int i) {
        if (i != this.OooO00o.getColor()) {
            this.OooO00o.setColor(i);
            invalidateSelf();
        }
    }

    public void OooOOo(float f) {
        if (f != this.OooO0o0) {
            this.OooO0o0 = f;
            invalidateSelf();
        }
    }

    public void OooOOo0(int i) {
        if (i != this.OooOO0o) {
            this.OooOO0o = i;
            invalidateSelf();
        }
    }

    public void OooOOoo(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        if (this.OooOO0 != f) {
            this.OooOO0 = f;
            invalidateSelf();
        }
    }

    public void OooOo0(boolean z) {
        if (this.OooO != z) {
            this.OooO = z;
            invalidateSelf();
        }
    }

    public void OooOo00(boolean z) {
        if (this.OooO0o != z) {
            this.OooO0o = z;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@InterfaceC1485da Canvas canvas) {
        Rect bounds = getBounds();
        int i = this.OooOO0o;
        boolean z = false;
        if (i != 0 && (i == 1 || (i == 3 ? C3603oOOOOoO.OooO0o(this) == 0 : C3603oOOOOoO.OooO0o(this) == 1))) {
            z = true;
        }
        float f = this.OooO0O0;
        float fOooOO0O = OooOO0O(this.OooO0OO, (float) Math.sqrt(f * f * 2.0f), this.OooOO0);
        float fOooOO0O2 = OooOO0O(this.OooO0OO, this.OooO0Oo, this.OooOO0);
        float fRound = Math.round(OooOO0O(0.0f, this.OooOO0O, this.OooOO0));
        float fOooOO0O3 = OooOO0O(0.0f, OooOOo0, this.OooOO0);
        float fOooOO0O4 = OooOO0O(z ? 0.0f : -180.0f, z ? 180.0f : 0.0f, this.OooOO0);
        double d = fOooOO0O;
        double d2 = fOooOO0O3;
        boolean z2 = z;
        float fRound2 = Math.round(Math.cos(d2) * d);
        float fRound3 = Math.round(d * Math.sin(d2));
        this.OooO0oO.rewind();
        float fOooOO0O5 = OooOO0O(this.OooO0o0 + this.OooO00o.getStrokeWidth(), -this.OooOO0O, this.OooOO0);
        float f2 = (-fOooOO0O2) / 2.0f;
        this.OooO0oO.moveTo(f2 + fRound, 0.0f);
        this.OooO0oO.rLineTo(fOooOO0O2 - (fRound * 2.0f), 0.0f);
        this.OooO0oO.moveTo(f2, fOooOO0O5);
        this.OooO0oO.rLineTo(fRound2, fRound3);
        this.OooO0oO.moveTo(f2, -fOooOO0O5);
        this.OooO0oO.rLineTo(fRound2, -fRound3);
        this.OooO0oO.close();
        canvas.save();
        float strokeWidth = this.OooO00o.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth);
        float f3 = this.OooO0o0;
        canvas.translate(bounds.centerX(), ((((int) (fHeight - (2.0f * f3))) / 4) * 2) + (strokeWidth * 1.5f) + f3);
        if (this.OooO0o) {
            canvas.rotate(fOooOO0O4 * (this.OooO ^ z2 ? -1 : 1));
        } else if (z2) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.OooO0oO, this.OooO00o);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.OooO0oo;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.OooO0oo;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.OooO00o.getAlpha()) {
            this.OooO00o.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.OooO00o.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
