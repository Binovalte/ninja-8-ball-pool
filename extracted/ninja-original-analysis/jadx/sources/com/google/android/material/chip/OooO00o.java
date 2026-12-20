package com.google.android.material.chip;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1795i5;
import com.ninja.engine.C1851j5;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2503o00o0o0O;
import com.ninja.engine.C2906o0o00ooO;
import com.ninja.engine.C3179oO000o0o;
import com.ninja.engine.C3603oOOOOoO;
import com.ninja.engine.C3630oOOOoOOo;
import com.ninja.engine.C4991py;
import com.ninja.engine.C5013qH;
import com.ninja.engine.C5146s7;
import com.ninja.engine.C5184sn;
import com.ninja.engine.C5383vy;
import com.ninja.engine.EK;
import com.ninja.engine.H1;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1513dw;
import com.ninja.engine.InterfaceC2405o00OO000;
import com.ninja.engine.InterfaceC2615o0O00Ooo;
import com.ninja.engine.InterfaceC2770o0OOooO;
import com.ninja.engine.InterfaceC3158oO0000O;
import com.ninja.engine.InterfaceC3522oOO0o0oo;
import com.ninja.engine.InterfaceC3525oOO0oO00;
import com.ninja.engine.InterfaceC3612oOOOo00;
import com.ninja.engine.InterfaceC4555ooOOOOoo;
import com.ninja.engine.InterfaceC5439ww;
import com.ninja.engine.InterfaceC5553yi;
import com.ninja.engine.Oz;
import com.ninja.engine.Ry;
import com.ninja.engine.o0OOO0O0;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class OooO00o extends C1851j5 implements Oz, Drawable.Callback, C5383vy.OooO0O0 {
    public static final boolean o0000o0o = false;
    public static final String o0000oO0 = "http://schemas.android.com/apk/res-auto";
    public static final int o0000oOO = 24;

    @InterfaceC0711Ka
    public ColorStateList OoooOOO;

    @InterfaceC0711Ka
    public ColorStateList OoooOOo;
    public float OoooOo0;
    public float OoooOoO;

    @InterfaceC0711Ka
    public ColorStateList OoooOoo;
    public float Ooooo00;

    @InterfaceC0711Ka
    public ColorStateList Ooooo0o;

    @InterfaceC0711Ka
    public CharSequence OooooO0;
    public boolean OooooOO;

    @InterfaceC0711Ka
    public Drawable OooooOo;
    public float Oooooo;

    @InterfaceC0711Ka
    public ColorStateList Oooooo0;
    public boolean OoooooO;
    public boolean Ooooooo;

    @InterfaceC3158oO0000O
    public int o0000;
    public final Paint.FontMetrics o00000;

    @InterfaceC1485da
    public final Context o000000;
    public final Paint o000000O;

    @InterfaceC0711Ka
    public final Paint o000000o;
    public final PointF o00000O;
    public final RectF o00000O0;
    public final Path o00000OO;

    @InterfaceC1485da
    public final C5383vy o00000Oo;

    @InterfaceC3158oO0000O
    public int o00000o0;

    @InterfaceC3158oO0000O
    public int o00000oO;

    @InterfaceC3158oO0000O
    public int o00000oo;

    @InterfaceC0711Ka
    public ColorStateList o0000O;
    public int o0000O0;

    @InterfaceC3158oO0000O
    public int o0000O00;

    @InterfaceC0711Ka
    public ColorFilter o0000O0O;
    public int[] o0000OO;

    @InterfaceC0711Ka
    public PorterDuff.Mode o0000OO0;
    public boolean o0000OOO;

    @InterfaceC0711Ka
    public ColorStateList o0000OOo;
    public TextUtils.TruncateAt o0000Oo;

    @InterfaceC1485da
    public WeakReference<InterfaceC0050OooO00o> o0000Oo0;
    public boolean o0000OoO;

    @InterfaceC3158oO0000O
    public int o0000Ooo;
    public int o0000o0;
    public boolean o0000o0O;

    @InterfaceC3158oO0000O
    public int o0000oO;
    public boolean o0000oo;

    @InterfaceC0711Ka
    public PorterDuffColorFilter o000OO;
    public float o000OOo;

    @InterfaceC0711Ka
    public ColorStateList o00O0O;
    public float o00Oo0;

    @InterfaceC0711Ka
    public CharSequence o00Ooo;
    public boolean o00o0O;

    @InterfaceC0711Ka
    public C5146s7 o00oO0O;

    @InterfaceC0711Ka
    public ColorStateList o00oO0o;
    public boolean o00ooo;
    public float o0O0O00;
    public float o0OO00O;
    public float o0OOO0o;
    public float o0Oo0oo;

    @InterfaceC0711Ka
    public Drawable o0OoOo0;

    @InterfaceC0711Ka
    public C5146s7 o0ooOO0;
    public float o0ooOOo;
    public float o0ooOoO;

    @InterfaceC0711Ka
    public Drawable oo000o;
    public float oo0o0Oo;

    @InterfaceC0711Ka
    public Drawable ooOO;
    public static final int[] o0000o = {R.attr.state_enabled};
    public static final ShapeDrawable o0000oOo = new ShapeDrawable(new OvalShape());

    /* JADX INFO: renamed from: com.google.android.material.chip.OooO00o$OooO00o, reason: collision with other inner class name */
    public interface InterfaceC0050OooO00o {
        void OooO00o();
    }

    public OooO00o(@InterfaceC1485da Context context, AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2) {
        super(context, attributeSet, i, i2);
        this.OoooOoO = -1.0f;
        this.o000000O = new Paint(1);
        this.o00000 = new Paint.FontMetrics();
        this.o00000O0 = new RectF();
        this.o00000O = new PointF();
        this.o00000OO = new Path();
        this.o0000O0 = 255;
        this.o0000OO0 = PorterDuff.Mode.SRC_IN;
        this.o0000Oo0 = new WeakReference<>(null);
        OoooOoo(context);
        this.o000000 = context;
        C5383vy c5383vy = new C5383vy(this);
        this.o00000Oo = c5383vy;
        this.OooooO0 = "";
        c5383vy.OooO0oO().density = context.getResources().getDisplayMetrics().density;
        this.o000000o = null;
        int[] iArr = o0000o;
        setState(iArr);
        o00O0oo0(iArr);
        this.o0000OoO = true;
        if (C5184sn.OooO00o) {
            o0000oOo.setTint(-1);
        }
    }

    @InterfaceC1485da
    public static OooO00o o0000Oo(@InterfaceC1485da Context context, @EK int i) {
        AttributeSet attributeSetOooOO0O = C3630oOOOoOOo.OooOO0O(context, i, "chip");
        int styleAttribute = attributeSetOooOO0O.getStyleAttribute();
        if (styleAttribute == 0) {
            styleAttribute = C1293ak.OooOOO.oO0Oo0O;
        }
        return o0000Oo0(context, attributeSetOooOO0O, C1293ak.OooO0OO.o00O00o0, styleAttribute);
    }

    @InterfaceC1485da
    public static OooO00o o0000Oo0(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2) {
        OooO00o oooO00o = new OooO00o(context, attributeSet, i, i2);
        oooO00o.o000oo0O(attributeSet, i, i2);
        return oooO00o;
    }

    public static boolean o000o00o(@InterfaceC0711Ka int[] iArr, @InterfaceC2615o0O00Ooo int i) {
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static boolean o000oOoo(@InterfaceC0711Ka ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean o000oo0(@InterfaceC0711Ka C4991py c4991py) {
        return (c4991py == null || c4991py.OooO() == null || !c4991py.OooO().isStateful()) ? false : true;
    }

    public static boolean o000oo00(@InterfaceC0711Ka Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    @Override // com.ninja.engine.C5383vy.OooO0O0
    public void OooO00o() {
        o000oo0o();
        invalidateSelf();
    }

    @Override // com.ninja.engine.C1851j5, android.graphics.drawable.Drawable
    public void draw(@InterfaceC1485da Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i = this.o0000O0;
        int iOooO00o = i < 255 ? C2906o0o00ooO.OooO00o(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, i) : 0;
        o0000o(canvas, bounds);
        o0000o0(canvas, bounds);
        if (this.o0000o0O) {
            super.draw(canvas);
        }
        o0000o0o(canvas, bounds);
        o0000oOO(canvas, bounds);
        o0000o0O(canvas, bounds);
        o0000OoO(canvas, bounds);
        if (this.o0000OoO) {
            o0000oo0(canvas, bounds);
        }
        o0000oO0(canvas, bounds);
        o0000oOo(canvas, bounds);
        if (this.o0000O0 < 255) {
            canvas.restoreToCount(iOooO00o);
        }
    }

    @Override // com.ninja.engine.C1851j5, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.o0000O0;
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC0711Ka
    public ColorFilter getColorFilter() {
        return this.o0000O0O;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.OoooOo0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.o0ooOOo + o0000oO() + this.o0Oo0oo + this.o00000Oo.OooO0oo(o000Ooo0().toString()) + this.o0OO00O + o0000O() + this.o000OOo), this.o0000o0);
    }

    @Override // com.ninja.engine.C1851j5, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // com.ninja.engine.C1851j5, android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(@InterfaceC1485da Outline outline) {
        if (this.o0000o0O) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.OoooOoO);
        } else {
            outline.setRoundRect(bounds, this.OoooOoO);
        }
        outline.setAlpha(getAlpha() / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@InterfaceC1485da Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // com.ninja.engine.C1851j5, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return o000oOoo(this.OoooOOO) || o000oOoo(this.OoooOOo) || o000oOoo(this.OoooOoo) || (this.o0000OOO && o000oOoo(this.o0000OOo)) || o000oo0(this.o00000Oo.OooO0o0()) || o0000OOo() || o000oo00(this.OooooOo) || o000oo00(this.oo000o) || o000oOoo(this.o0000O);
    }

    public void o00(@InterfaceC4555ooOOOOoo int i) {
        o000oooo(C2503o00o0o0O.OooO00o(this.o000000, i));
    }

    @InterfaceC0711Ka
    public ColorStateList o000() {
        return this.o00oO0o;
    }

    public float o0000O() {
        if (o00Oo00()) {
            return this.oo0o0Oo + this.o00Oo0 + this.o0O0O00;
        }
        return 0.0f;
    }

    public final void o0000O0(@InterfaceC1485da Rect rect, @InterfaceC1485da RectF rectF) {
        rectF.set(rect);
        if (o00Oo00()) {
            float f = this.o000OOo + this.o0O0O00 + this.o00Oo0 + this.oo0o0Oo + this.o0OO00O;
            if (C3603oOOOOoO.OooO0o(this) == 0) {
                rectF.right = rect.right - f;
            } else {
                rectF.left = rect.left + f;
            }
        }
    }

    public final void o0000O00(@InterfaceC0711Ka Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        C3603oOOOOoO.OooOOO0(drawable, C3603oOOOOoO.OooO0o(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.o0OoOo0) {
            if (drawable.isStateful()) {
                drawable.setState(o000OO00());
            }
            C3603oOOOOoO.OooOOOO(drawable, this.o00O0O);
            return;
        }
        Drawable drawable2 = this.OooooOo;
        if (drawable == drawable2 && this.OoooooO) {
            C3603oOOOOoO.OooOOOO(drawable2, this.Oooooo0);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    public final void o0000O0O(@InterfaceC1485da Rect rect, @InterfaceC1485da RectF rectF) {
        rectF.setEmpty();
        if (o00Oo00()) {
            float f = this.o000OOo + this.o0O0O00;
            if (C3603oOOOOoO.OooO0o(this) == 0) {
                float f2 = rect.right - f;
                rectF.right = f2;
                rectF.left = f2 - this.o00Oo0;
            } else {
                float f3 = rect.left + f;
                rectF.left = f3;
                rectF.right = f3 + this.o00Oo0;
            }
            float fExactCenterY = rect.exactCenterY();
            float f4 = this.o00Oo0;
            float f5 = fExactCenterY - (f4 / 2.0f);
            rectF.top = f5;
            rectF.bottom = f5 + f4;
        }
    }

    public final float o0000OO() {
        this.o00000Oo.OooO0oO().getFontMetrics(this.o00000);
        Paint.FontMetrics fontMetrics = this.o00000;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    public final void o0000OO0(@InterfaceC1485da Rect rect, @InterfaceC1485da RectF rectF) {
        rectF.setEmpty();
        if (this.OooooO0 != null) {
            float fO0000oO = this.o0ooOOo + o0000oO() + this.o0Oo0oo;
            float fO0000O = this.o000OOo + o0000O() + this.o0OO00O;
            if (C3603oOOOOoO.OooO0o(this) == 0) {
                rectF.left = rect.left + fO0000oO;
                rectF.right = rect.right - fO0000O;
            } else {
                rectF.left = rect.left + fO0000O;
                rectF.right = rect.right - fO0000oO;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    @InterfaceC1485da
    public Paint.Align o0000OOO(@InterfaceC1485da Rect rect, @InterfaceC1485da PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.OooooO0 != null) {
            float fO0000oO = this.o0ooOOo + o0000oO() + this.o0Oo0oo;
            if (C3603oOOOOoO.OooO0o(this) == 0) {
                pointF.x = rect.left + fO0000oO;
            } else {
                pointF.x = rect.right - fO0000oO;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - o0000OO();
        }
        return align;
    }

    public final boolean o0000OOo() {
        return this.o00ooo && this.oo000o != null && this.o00o0O;
    }

    public final void o0000OoO(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Rect rect) {
        if (o00OoOoO()) {
            o0000oo(rect, this.o00000O0);
            RectF rectF = this.o00000O0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.oo000o.setBounds(0, 0, (int) this.o00000O0.width(), (int) this.o00000O0.height());
            this.oo000o.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    public final void o0000o(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Rect rect) {
        if (this.o0000o0O) {
            return;
        }
        this.o000000O.setColor(this.o00000o0);
        this.o000000O.setStyle(Paint.Style.FILL);
        this.o00000O0.set(rect);
        canvas.drawRoundRect(this.o00000O0, o000OoO(), o000OoO(), this.o000000O);
    }

    public final void o0000o0(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Rect rect) {
        if (this.o0000o0O) {
            return;
        }
        this.o000000O.setColor(this.o0000Ooo);
        this.o000000O.setStyle(Paint.Style.FILL);
        this.o000000O.setColorFilter(o000o00());
        this.o00000O0.set(rect);
        canvas.drawRoundRect(this.o00000O0, o000OoO(), o000OoO(), this.o000000O);
    }

    public final void o0000o0O(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Rect rect) {
        if (o00Oo000()) {
            o0000oo(rect, this.o00000O0);
            RectF rectF = this.o00000O0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.OooooOo.setBounds(0, 0, (int) this.o00000O0.width(), (int) this.o00000O0.height());
            this.OooooOo.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    public final void o0000o0o(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Rect rect) {
        if (this.Ooooo00 <= 0.0f || this.o0000o0O) {
            return;
        }
        this.o000000O.setColor(this.o00000oo);
        this.o000000O.setStyle(Paint.Style.STROKE);
        if (!this.o0000o0O) {
            this.o000000O.setColorFilter(o000o00());
        }
        RectF rectF = this.o00000O0;
        float f = rect.left;
        float f2 = this.Ooooo00;
        rectF.set(f + (f2 / 2.0f), rect.top + (f2 / 2.0f), rect.right - (f2 / 2.0f), rect.bottom - (f2 / 2.0f));
        float f3 = this.OoooOoO - (this.Ooooo00 / 2.0f);
        canvas.drawRoundRect(this.o00000O0, f3, f3, this.o000000O);
    }

    public float o0000oO() {
        if (o00Oo000() || o00OoOoO()) {
            return this.o0ooOoO + o000OOo0() + this.o0OOO0o;
        }
        return 0.0f;
    }

    public final void o0000oO0(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Rect rect) {
        Drawable drawable;
        if (o00Oo00()) {
            o0000O0O(rect, this.o00000O0);
            RectF rectF = this.o00000O0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.o0OoOo0.setBounds(0, 0, (int) this.o00000O0.width(), (int) this.o00000O0.height());
            if (C5184sn.OooO00o) {
                this.ooOO.setBounds(this.o0OoOo0.getBounds());
                this.ooOO.jumpToCurrentState();
                drawable = this.ooOO;
            } else {
                drawable = this.o0OoOo0;
            }
            drawable.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    public final void o0000oOO(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Rect rect) {
        this.o000000O.setColor(this.o0000);
        this.o000000O.setStyle(Paint.Style.FILL);
        this.o00000O0.set(rect);
        if (!this.o0000o0O) {
            canvas.drawRoundRect(this.o00000O0, o000OoO(), o000OoO(), this.o000000O);
        } else {
            OooO0oo(new RectF(rect), this.o00000OO);
            super.OooOOo(canvas, this.o000000O, this.o00000OO, OooOo0o());
        }
    }

    public final void o0000oOo(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Rect rect) {
        Paint paint = this.o000000o;
        if (paint != null) {
            paint.setColor(C3179oO000o0o.OooOooO(C1864jG.OooOoO0, 127));
            canvas.drawRect(rect, this.o000000o);
            if (o00Oo000() || o00OoOoO()) {
                o0000oo(rect, this.o00000O0);
                canvas.drawRect(this.o00000O0, this.o000000o);
            }
            if (this.OooooO0 != null) {
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.o000000o);
            }
            if (o00Oo00()) {
                o0000O0O(rect, this.o00000O0);
                canvas.drawRect(this.o00000O0, this.o000000o);
            }
            this.o000000o.setColor(C3179oO000o0o.OooOooO(-65536, 127));
            o0000O0(rect, this.o00000O0);
            canvas.drawRect(this.o00000O0, this.o000000o);
            this.o000000o.setColor(C3179oO000o0o.OooOooO(-16711936, 127));
            o000OO(rect, this.o00000O0);
            canvas.drawRect(this.o00000O0, this.o000000o);
        }
    }

    public final void o0000oo(@InterfaceC1485da Rect rect, @InterfaceC1485da RectF rectF) {
        rectF.setEmpty();
        if (o00Oo000() || o00OoOoO()) {
            float f = this.o0ooOOo + this.o0ooOoO;
            float fO000OOo0 = o000OOo0();
            if (C3603oOOOOoO.OooO0o(this) == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + fO000OOo0;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - fO000OOo0;
            }
            float fO000OOO = o000OOO();
            float fExactCenterY = rect.exactCenterY() - (fO000OOO / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fO000OOO;
        }
    }

    public final void o0000oo0(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Rect rect) {
        if (this.OooooO0 != null) {
            Paint.Align alignO0000OOO = o0000OOO(rect, this.o00000O);
            o0000OO0(rect, this.o00000O0);
            if (this.o00000Oo.OooO0o0() != null) {
                this.o00000Oo.OooO0oO().drawableState = getState();
                this.o00000Oo.OooOOOO(this.o000000);
            }
            this.o00000Oo.OooO0oO().setTextAlign(alignO0000OOO);
            int iSave = 0;
            boolean z = Math.round(this.o00000Oo.OooO0oo(o000Ooo0().toString())) > Math.round(this.o00000O0.width());
            if (z) {
                iSave = canvas.save();
                canvas.clipRect(this.o00000O0);
            }
            CharSequence charSequenceEllipsize = this.OooooO0;
            if (z && this.o0000Oo != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.o00000Oo.OooO0oO(), this.o00000O0.width(), this.o0000Oo);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.o00000O;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.o00000Oo.OooO0oO());
            if (z) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @InterfaceC0711Ka
    public Drawable o0000ooO() {
        return this.oo000o;
    }

    public float o000O() {
        return this.oo0o0Oo;
    }

    @InterfaceC0711Ka
    public ColorStateList o000O0() {
        return this.OoooOoo;
    }

    public float o000O00() {
        return this.OoooOo0;
    }

    @InterfaceC0711Ka
    public ColorStateList o000O000() {
        return this.OoooOOo;
    }

    public float o000O00O() {
        return this.o0ooOOo;
    }

    public float o000O0O() {
        return this.Oooooo;
    }

    @InterfaceC0711Ka
    public Drawable o000O0O0() {
        Drawable drawable = this.o0OoOo0;
        if (drawable != null) {
            return C3603oOOOOoO.OooOOo0(drawable);
        }
        return null;
    }

    public float o000O0Oo() {
        return this.Ooooo00;
    }

    public float o000O0o() {
        return this.o000OOo;
    }

    @InterfaceC0711Ka
    public CharSequence o000O0o0() {
        return this.o00Ooo;
    }

    public float o000O0oO() {
        return this.o0O0O00;
    }

    public float o000O0oo() {
        return this.o00Oo0;
    }

    public final void o000OO(@InterfaceC1485da Rect rect, @InterfaceC1485da RectF rectF) {
        rectF.setEmpty();
        if (o00Oo00()) {
            float f = this.o000OOo + this.o0O0O00 + this.o00Oo0 + this.oo0o0Oo + this.o0OO00O;
            if (C3603oOOOOoO.OooO0o(this) == 0) {
                float f2 = rect.right;
                rectF.right = f2;
                rectF.left = f2 - f;
            } else {
                int i = rect.left;
                rectF.left = i;
                rectF.right = i + f;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    @InterfaceC1485da
    public int[] o000OO00() {
        return this.o0000OO;
    }

    public void o000OO0O(@InterfaceC1485da RectF rectF) {
        o0000O0(getBounds(), rectF);
    }

    public void o000OO0o(@InterfaceC1485da RectF rectF) {
        o000OO(getBounds(), rectF);
    }

    public final float o000OOO() {
        Drawable drawable = this.o0000oo ? this.oo000o : this.OooooOo;
        float fCeil = this.Oooooo;
        if (fCeil <= 0.0f && drawable != null) {
            fCeil = (float) Math.ceil(C5013qH.OooO(this.o000000, 24));
            if (drawable.getIntrinsicHeight() <= fCeil) {
                return drawable.getIntrinsicHeight();
            }
        }
        return fCeil;
    }

    public final float o000OOo0() {
        Drawable drawable = this.o0000oo ? this.oo000o : this.OooooOo;
        float f = this.Oooooo;
        return (f > 0.0f || drawable == null) ? f : drawable.getIntrinsicWidth();
    }

    public TextUtils.TruncateAt o000OOoO() {
        return this.o0000Oo;
    }

    @InterfaceC5553yi
    public int o000Oo() {
        return this.o0000o0;
    }

    @InterfaceC0711Ka
    public ColorStateList o000Oo0() {
        return this.Oooooo0;
    }

    @InterfaceC0711Ka
    public C5146s7 o000Oo00() {
        return this.o0ooOO0;
    }

    public float o000Oo0O() {
        return this.o0OOO0o;
    }

    public float o000Oo0o() {
        return this.o0ooOoO;
    }

    public float o000OoO() {
        return this.o0000o0O ? OoooO() : this.OoooOoO;
    }

    @InterfaceC0711Ka
    public ColorStateList o000OoOO() {
        return this.Ooooo0o;
    }

    @InterfaceC0711Ka
    public C5146s7 o000OoOo() {
        return this.o00oO0O;
    }

    @InterfaceC0711Ka
    public Drawable o000Ooo() {
        Drawable drawable = this.OooooOo;
        if (drawable != null) {
            return C3603oOOOOoO.OooOOo0(drawable);
        }
        return null;
    }

    @InterfaceC0711Ka
    public CharSequence o000Ooo0() {
        return this.OooooO0;
    }

    @InterfaceC0711Ka
    public C4991py o000OooO() {
        return this.o00000Oo.OooO0o0();
    }

    public float o000Oooo() {
        return this.o0OO00O;
    }

    @InterfaceC0711Ka
    public final ColorFilter o000o00() {
        ColorFilter colorFilter = this.o0000O0O;
        return colorFilter != null ? colorFilter : this.o000OO;
    }

    public float o000o000() {
        return this.o0Oo0oo;
    }

    public boolean o000o00O() {
        return this.o0000OOO;
    }

    public boolean o000o0O() {
        return this.o00ooo;
    }

    @Deprecated
    public boolean o000o0O0() {
        return o000o0O();
    }

    @Deprecated
    public boolean o000o0OO() {
        return o000o0Oo();
    }

    public boolean o000o0Oo() {
        return this.OooooOO;
    }

    public boolean o000o0o() {
        return o000oo00(this.o0OoOo0);
    }

    @Deprecated
    public boolean o000o0o0() {
        return o000o0oO();
    }

    public boolean o000o0oO() {
        return this.Ooooooo;
    }

    public boolean o000o0oo() {
        return this.o0000o0O;
    }

    public final boolean o000oo(@InterfaceC1485da int[] iArr, @InterfaceC1485da int[] iArr2) {
        boolean z;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.OoooOOO;
        int iOooOO0o = OooOO0o(colorStateList != null ? colorStateList.getColorForState(iArr, this.o00000o0) : 0);
        boolean state = true;
        if (this.o00000o0 != iOooOO0o) {
            this.o00000o0 = iOooOO0o;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.OoooOOo;
        int iOooOO0o2 = OooOO0o(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.o0000Ooo) : 0);
        if (this.o0000Ooo != iOooOO0o2) {
            this.o0000Ooo = iOooOO0o2;
            zOnStateChange = true;
        }
        int iOooOOoo = H1.OooOOoo(iOooOO0o, iOooOO0o2);
        if ((this.o00000oO != iOooOOoo) | (OooOoO() == null)) {
            this.o00000oO = iOooOOoo;
            o00o0O(ColorStateList.valueOf(iOooOOoo));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.OoooOoo;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.o00000oo) : 0;
        if (this.o00000oo != colorForState) {
            this.o00000oo = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.o0000OOo == null || !C5184sn.OooO0o(iArr)) ? 0 : this.o0000OOo.getColorForState(iArr, this.o0000);
        if (this.o0000 != colorForState2) {
            this.o0000 = colorForState2;
            if (this.o0000OOO) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.o00000Oo.OooO0o0() == null || this.o00000Oo.OooO0o0().OooO() == null) ? 0 : this.o00000Oo.OooO0o0().OooO().getColorForState(iArr, this.o0000O00);
        if (this.o0000O00 != colorForState3) {
            this.o0000O00 = colorForState3;
            zOnStateChange = true;
        }
        boolean z2 = o000o00o(getState(), R.attr.state_checked) && this.o00o0O;
        if (this.o0000oo == z2 || this.oo000o == null) {
            z = false;
        } else {
            float fO0000oO = o0000oO();
            this.o0000oo = z2;
            if (fO0000oO != o0000oO()) {
                zOnStateChange = true;
                z = true;
            } else {
                zOnStateChange = true;
                z = false;
            }
        }
        ColorStateList colorStateList4 = this.o0000O;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.o0000oO) : 0;
        if (this.o0000oO != colorForState4) {
            this.o0000oO = colorForState4;
            this.o000OO = C3630oOOOoOOo.OooOOOO(this, this.o0000O, this.o0000OO0);
        } else {
            state = zOnStateChange;
        }
        if (o000oo00(this.OooooOo)) {
            state |= this.OooooOo.setState(iArr);
        }
        if (o000oo00(this.oo000o)) {
            state |= this.oo000o.setState(iArr);
        }
        if (o000oo00(this.o0OoOo0)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.o0OoOo0.setState(iArr3);
        }
        if (C5184sn.OooO00o && o000oo00(this.ooOO)) {
            state |= this.ooOO.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z) {
            o000oo0o();
        }
        return state;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:45:0x0186  */
    public final void o000oo0O(@InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2) {
        TextUtils.TruncateAt truncateAt;
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(this.o000000, attributeSet, C1293ak.OooOOOO.o0OoOoOo, i, i2, new int[0]);
        this.o0000o0O = typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o0O0OOo);
        o00O0Oo(C1795i5.OooO00o(this.o000000, typedArrayOooOO0O, C1293ak.OooOOOO.o0O0oo0o));
        o00oOoo(C1795i5.OooO00o(this.o000000, typedArrayOooOO0O, C1293ak.OooOOOO.o0O00OO));
        o00O0O0o(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0O00o0o, 0.0f));
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o0O00OOO)) {
            o00O000o(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0O00OOO, 0.0f));
        }
        o00O0OOO(C1795i5.OooO00o(this.o000000, typedArrayOooOO0O, C1293ak.OooOOOO.o0O0O0O));
        o00O0Oo0(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0oO0O0o, 0.0f));
        o00OO0oo(C1795i5.OooO00o(this.o000000, typedArrayOooOO0O, C1293ak.OooOOOO.o0O0OOOo));
        o00OOO0O(typedArrayOooOO0O.getText(C1293ak.OooOOOO.o0O000oo));
        C4991py c4991pyOooO0oo = C1795i5.OooO0oo(this.o000000, typedArrayOooOO0O, C1293ak.OooOOOO.o0O000Oo);
        c4991pyOooO0oo.OooOO0o(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0OoOoOO, c4991pyOooO0oo.OooOO0()));
        if (Build.VERSION.SDK_INT < 23) {
            c4991pyOooO0oo.OooOO0O(C1795i5.OooO00o(this.o000000, typedArrayOooOO0O, C1293ak.OooOOOO.o0O000o0));
        }
        o0o0Oo(c4991pyOooO0oo);
        int i3 = typedArrayOooOO0O.getInt(C1293ak.OooOOOO.o0O000o, 0);
        if (i3 == 1) {
            truncateAt = TextUtils.TruncateAt.START;
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    truncateAt = TextUtils.TruncateAt.END;
                }
                o00O0O0O(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0O00o0O, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
                    o00O0O0O(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0O00OoO, false));
                }
                o00O00OO(C1795i5.OooO0o0(this.o000000, typedArrayOooOO0O, C1293ak.OooOOOO.o0oO0Ooo));
                if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o0O00o00)) {
                    o00O0(C1795i5.OooO00o(this.o000000, typedArrayOooOO0O, C1293ak.OooOOOO.o0O00o00));
                }
                o00O00oO(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0O00Ooo, -1.0f));
                o00OO000(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0O0OO0, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
                    o00OO000(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0O0O0o0, false));
                }
                o00O0OoO(C1795i5.OooO0o0(this.o000000, typedArrayOooOO0O, C1293ak.OooOOOO.o0O0O0Oo));
                o00O0oo(C1795i5.OooO00o(this.o000000, typedArrayOooOO0O, C1293ak.OooOOOO.o0ooO));
                o00O0o(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0O0O0oO, 0.0f));
                o000ooO0(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0O00, false));
                o0O0ooO(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0O00O, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
                    o0O0ooO(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0OoO00O, false));
                }
                o000ooOO(C1795i5.OooO0o0(this.o000000, typedArrayOooOO0O, C1293ak.OooOOOO.o0O00O0));
                if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o0O00O0o)) {
                    o000oooo(C1795i5.OooO00o(this.o000000, typedArrayOooOO0O, C1293ak.OooOOOO.o0O00O0o));
                }
                o00OOO00(C5146s7.OooO0OO(this.o000000, typedArrayOooOO0O, C1293ak.OooOOOO.o0O0OOoo));
                o00OO0(C5146s7.OooO0OO(this.o000000, typedArrayOooOO0O, C1293ak.OooOOOO.o0O0OO));
                oo0o0O0(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0O00oO0, 0.0f));
                o00OO0o0(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0O0OOO, 0.0f));
                o00OO0O(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0O0OOO0, 0.0f));
                o00OOOoO(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0O0Oo0, 0.0f));
                o00OOOOo(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0OooO0, 0.0f));
                o00O0oOO(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0O0O0oo, 0.0f));
                o00O0o0(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0O0O0o, 0.0f));
                o00O00O(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0O00Oo, 0.0f));
                o00OO0oO(typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.o0ooOoOO, Integer.MAX_VALUE));
                typedArrayOooOO0O.recycle();
            }
            truncateAt = TextUtils.TruncateAt.MIDDLE;
        }
        o00OO00o(truncateAt);
        o00O0O0O(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0O00o0O, false));
        if (attributeSet != null) {
            o00O0O0O(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0O00OoO, false));
        }
        o00O00OO(C1795i5.OooO0o0(this.o000000, typedArrayOooOO0O, C1293ak.OooOOOO.o0oO0Ooo));
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o0O00o00)) {
            o00O0(C1795i5.OooO00o(this.o000000, typedArrayOooOO0O, C1293ak.OooOOOO.o0O00o00));
        }
        o00O00oO(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0O00Ooo, -1.0f));
        o00OO000(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0O0OO0, false));
        if (attributeSet != null) {
            o00OO000(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0O0O0o0, false));
        }
        o00O0OoO(C1795i5.OooO0o0(this.o000000, typedArrayOooOO0O, C1293ak.OooOOOO.o0O0O0Oo));
        o00O0oo(C1795i5.OooO00o(this.o000000, typedArrayOooOO0O, C1293ak.OooOOOO.o0ooO));
        o00O0o(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0O0O0oO, 0.0f));
        o000ooO0(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0O00, false));
        o0O0ooO(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0O00O, false));
        if (attributeSet != null) {
            o0O0ooO(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0OoO00O, false));
        }
        o000ooOO(C1795i5.OooO0o0(this.o000000, typedArrayOooOO0O, C1293ak.OooOOOO.o0O00O0));
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o0O00O0o)) {
            o000oooo(C1795i5.OooO00o(this.o000000, typedArrayOooOO0O, C1293ak.OooOOOO.o0O00O0o));
        }
        o00OOO00(C5146s7.OooO0OO(this.o000000, typedArrayOooOO0O, C1293ak.OooOOOO.o0O0OOoo));
        o00OO0(C5146s7.OooO0OO(this.o000000, typedArrayOooOO0O, C1293ak.OooOOOO.o0O0OO));
        oo0o0O0(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0O00oO0, 0.0f));
        o00OO0o0(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0O0OOO, 0.0f));
        o00OO0O(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0O0OOO0, 0.0f));
        o00OOOoO(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0O0Oo0, 0.0f));
        o00OOOOo(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0OooO0, 0.0f));
        o00O0oOO(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0O0O0oo, 0.0f));
        o00O0o0(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0O0O0o, 0.0f));
        o00O00O(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0O00Oo, 0.0f));
        o00OO0oO(typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.o0ooOoOO, Integer.MAX_VALUE));
        typedArrayOooOO0O.recycle();
    }

    public void o000oo0o() {
        InterfaceC0050OooO00o interfaceC0050OooO00o = this.o0000Oo0.get();
        if (interfaceC0050OooO00o != null) {
            interfaceC0050OooO00o.OooO00o();
        }
    }

    public void o000ooO(@InterfaceC2770o0OOooO int i) {
        o000ooO0(this.o000000.getResources().getBoolean(i));
    }

    public void o000ooO0(boolean z) {
        if (this.o00o0O != z) {
            this.o00o0O = z;
            float fO0000oO = o0000oO();
            if (!z && this.o0000oo) {
                this.o0000oo = false;
            }
            float fO0000oO2 = o0000oO();
            invalidateSelf();
            if (fO0000oO != fO0000oO2) {
                o000oo0o();
            }
        }
    }

    public void o000ooOO(@InterfaceC0711Ka Drawable drawable) {
        if (this.oo000o != drawable) {
            float fO0000oO = o0000oO();
            this.oo000o = drawable;
            float fO0000oO2 = o0000oO();
            o00Oo00o(this.oo000o);
            o0000O00(this.oo000o);
            invalidateSelf();
            if (fO0000oO != fO0000oO2) {
                o000oo0o();
            }
        }
    }

    @Deprecated
    public void o000ooo(@InterfaceC2770o0OOooO int i) {
        o0O0ooO(this.o000000.getResources().getBoolean(i));
    }

    @Deprecated
    public void o000ooo0(boolean z) {
        o0O0ooO(z);
    }

    public void o000oooO(@InterfaceC3612oOOOo00 int i) {
        o000ooOO(C2503o00o0o0O.OooO0O0(this.o000000, i));
    }

    public void o000oooo(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.o00oO0o != colorStateList) {
            this.o00oO0o = colorStateList;
            if (o0000OOo()) {
                C3603oOOOOoO.OooOOOO(this.oo000o, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void o00O(@InterfaceC2770o0OOooO int i) {
        o00OO000(this.o000000.getResources().getBoolean(i));
    }

    public void o00O0(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OoooooO = true;
        if (this.Oooooo0 != colorStateList) {
            this.Oooooo0 = colorStateList;
            if (o00Oo000()) {
                C3603oOOOOoO.OooOOOO(this.OooooOo, colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Deprecated
    public void o00O00(@InterfaceC3522oOO0o0oo int i) {
        o00O000o(this.o000000.getResources().getDimension(i));
    }

    public void o00O000(@InterfaceC4555ooOOOOoo int i) {
        o00oOoo(C2503o00o0o0O.OooO00o(this.o000000, i));
    }

    public void o00O0000(@InterfaceC2770o0OOooO int i) {
        o0O0ooO(this.o000000.getResources().getBoolean(i));
    }

    @Deprecated
    public void o00O000o(float f) {
        if (this.OoooOoO != f) {
            this.OoooOoO = f;
            setShapeAppearanceModel(getShapeAppearanceModel().OooOo0o(f));
        }
    }

    public void o00O00O(float f) {
        if (this.o000OOo != f) {
            this.o000OOo = f;
            invalidateSelf();
            o000oo0o();
        }
    }

    public void o00O00OO(@InterfaceC0711Ka Drawable drawable) {
        Drawable drawableO000Ooo = o000Ooo();
        if (drawableO000Ooo != drawable) {
            float fO0000oO = o0000oO();
            this.OooooOo = drawable != null ? C3603oOOOOoO.OooOOo(drawable).mutate() : null;
            float fO0000oO2 = o0000oO();
            o00Oo00o(drawableO000Ooo);
            if (o00Oo000()) {
                o0000O00(this.OooooOo);
            }
            invalidateSelf();
            if (fO0000oO != fO0000oO2) {
                o000oo0o();
            }
        }
    }

    @Deprecated
    public void o00O00Oo(boolean z) {
        o00O0O0O(z);
    }

    public void o00O00o(@InterfaceC3612oOOOo00 int i) {
        o00O00OO(C2503o00o0o0O.OooO0O0(this.o000000, i));
    }

    @Deprecated
    public void o00O00o0(@InterfaceC2770o0OOooO int i) {
        o00O0O0(i);
    }

    public void o00O00oO(float f) {
        if (this.Oooooo != f) {
            float fO0000oO = o0000oO();
            this.Oooooo = f;
            float fO0000oO2 = o0000oO();
            invalidateSelf();
            if (fO0000oO != fO0000oO2) {
                o000oo0o();
            }
        }
    }

    public void o00O0O0(@InterfaceC2770o0OOooO int i) {
        o00O0O0O(this.o000000.getResources().getBoolean(i));
    }

    public void o00O0O00(@InterfaceC4555ooOOOOoo int i) {
        o00O0(C2503o00o0o0O.OooO00o(this.o000000, i));
    }

    public void o00O0O0O(boolean z) {
        if (this.OooooOO != z) {
            boolean zO00Oo000 = o00Oo000();
            this.OooooOO = z;
            boolean zO00Oo001 = o00Oo000();
            if (zO00Oo000 != zO00Oo001) {
                if (zO00Oo001) {
                    o0000O00(this.OooooOo);
                } else {
                    o00Oo00o(this.OooooOo);
                }
                invalidateSelf();
                o000oo0o();
            }
        }
    }

    public void o00O0O0o(float f) {
        if (this.OoooOo0 != f) {
            this.OoooOo0 = f;
            invalidateSelf();
            o000oo0o();
        }
    }

    public void o00O0OO(@InterfaceC3522oOO0o0oo int i) {
        oo0o0O0(this.o000000.getResources().getDimension(i));
    }

    public void o00O0OO0(@InterfaceC3522oOO0o0oo int i) {
        o00O0O0o(this.o000000.getResources().getDimension(i));
    }

    public void o00O0OOO(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.OoooOoo != colorStateList) {
            this.OoooOoo = colorStateList;
            if (this.o0000o0O) {
                o00000(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void o00O0OOo(@InterfaceC4555ooOOOOoo int i) {
        o00O0OOO(C2503o00o0o0O.OooO00o(this.o000000, i));
    }

    public final void o00O0Oo(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.OoooOOO != colorStateList) {
            this.OoooOOO = colorStateList;
            onStateChange(getState());
        }
    }

    public void o00O0Oo0(float f) {
        if (this.Ooooo00 != f) {
            this.Ooooo00 = f;
            this.o000000O.setStrokeWidth(f);
            if (this.o0000o0O) {
                super.o00000OO(f);
            }
            invalidateSelf();
        }
    }

    public void o00O0OoO(@InterfaceC0711Ka Drawable drawable) {
        Drawable drawableO000O0O0 = o000O0O0();
        if (drawableO000O0O0 != drawable) {
            float fO0000O = o0000O();
            this.o0OoOo0 = drawable != null ? C3603oOOOOoO.OooOOo(drawable).mutate() : null;
            if (C5184sn.OooO00o) {
                o00Oo0O();
            }
            float fO0000O2 = o0000O();
            o00Oo00o(drawableO000O0O0);
            if (o00Oo00()) {
                o0000O00(this.o0OoOo0);
            }
            invalidateSelf();
            if (fO0000O != fO0000O2) {
                o000oo0o();
            }
        }
    }

    public void o00O0Ooo(@InterfaceC0711Ka CharSequence charSequence) {
        if (this.o00Ooo != charSequence) {
            this.o00Ooo = o0OOO0O0.OooO0OO().OooOOO0(charSequence);
            invalidateSelf();
        }
    }

    public void o00O0o(float f) {
        if (this.o00Oo0 != f) {
            this.o00Oo0 = f;
            invalidateSelf();
            if (o00Oo00()) {
                o000oo0o();
            }
        }
    }

    public void o00O0o0(float f) {
        if (this.o0O0O00 != f) {
            this.o0O0O00 = f;
            invalidateSelf();
            if (o00Oo00()) {
                o000oo0o();
            }
        }
    }

    @Deprecated
    public void o00O0o00(boolean z) {
        o00OO000(z);
    }

    public void o00O0o0O(@InterfaceC3522oOO0o0oo int i) {
        o00O0o0(this.o000000.getResources().getDimension(i));
    }

    public void o00O0o0o(@InterfaceC3612oOOOo00 int i) {
        o00O0OoO(C2503o00o0o0O.OooO0O0(this.o000000, i));
    }

    public void o00O0oO(@InterfaceC3522oOO0o0oo int i) {
        o00O0o(this.o000000.getResources().getDimension(i));
    }

    public void o00O0oOO(float f) {
        if (this.oo0o0Oo != f) {
            this.oo0o0Oo = f;
            invalidateSelf();
            if (o00Oo00()) {
                o000oo0o();
            }
        }
    }

    public void o00O0oOo(@InterfaceC3522oOO0o0oo int i) {
        o00O0oOO(this.o000000.getResources().getDimension(i));
    }

    public void o00O0oo(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.o00O0O != colorStateList) {
            this.o00O0O = colorStateList;
            if (o00Oo00()) {
                C3603oOOOOoO.OooOOOO(this.o0OoOo0, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public boolean o00O0oo0(@InterfaceC1485da int[] iArr) {
        if (Arrays.equals(this.o0000OO, iArr)) {
            return false;
        }
        this.o0000OO = iArr;
        if (o00Oo00()) {
            return o000oo(getState(), iArr);
        }
        return false;
    }

    public void o00O0ooo(@InterfaceC4555ooOOOOoo int i) {
        o00O0oo(C2503o00o0o0O.OooO00o(this.o000000, i));
    }

    public void o00OO(boolean z) {
        this.o0000OoO = z;
    }

    public void o00OO0(@InterfaceC0711Ka C5146s7 c5146s7) {
        this.o0ooOO0 = c5146s7;
    }

    public void o00OO000(boolean z) {
        if (this.Ooooooo != z) {
            boolean zO00Oo00 = o00Oo00();
            this.Ooooooo = z;
            boolean zO00Oo01 = o00Oo00();
            if (zO00Oo00 != zO00Oo01) {
                if (zO00Oo01) {
                    o0000O00(this.o0OoOo0);
                } else {
                    o00Oo00o(this.o0OoOo0);
                }
                invalidateSelf();
                o000oo0o();
            }
        }
    }

    public void o00OO00O(@InterfaceC0711Ka InterfaceC0050OooO00o interfaceC0050OooO00o) {
        this.o0000Oo0 = new WeakReference<>(interfaceC0050OooO00o);
    }

    public void o00OO00o(@InterfaceC0711Ka TextUtils.TruncateAt truncateAt) {
        this.o0000Oo = truncateAt;
    }

    public void o00OO0O(float f) {
        if (this.o0OOO0o != f) {
            float fO0000oO = o0000oO();
            this.o0OOO0o = f;
            float fO0000oO2 = o0000oO();
            invalidateSelf();
            if (fO0000oO != fO0000oO2) {
                o000oo0o();
            }
        }
    }

    public void o00OO0O0(@InterfaceC2405o00OO000 int i) {
        o00OO0(C5146s7.OooO0Oo(this.o000000, i));
    }

    public void o00OO0OO(@InterfaceC3522oOO0o0oo int i) {
        o00OO0O(this.o000000.getResources().getDimension(i));
    }

    public void o00OO0o(@InterfaceC3522oOO0o0oo int i) {
        o00OO0o0(this.o000000.getResources().getDimension(i));
    }

    public void o00OO0o0(float f) {
        if (this.o0ooOoO != f) {
            float fO0000oO = o0000oO();
            this.o0ooOoO = f;
            float fO0000oO2 = o0000oO();
            invalidateSelf();
            if (fO0000oO != fO0000oO2) {
                o000oo0o();
            }
        }
    }

    public void o00OO0oO(@InterfaceC5553yi int i) {
        this.o0000o0 = i;
    }

    public void o00OO0oo(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.Ooooo0o != colorStateList) {
            this.Ooooo0o = colorStateList;
            o00Oo0O0();
            onStateChange(getState());
        }
    }

    public void o00OOO(@InterfaceC5439ww int i) {
        o0o0Oo(new C4991py(this.o000000, i));
    }

    public void o00OOO0(@InterfaceC2405o00OO000 int i) {
        o00OOO00(C5146s7.OooO0Oo(this.o000000, i));
    }

    public void o00OOO00(@InterfaceC0711Ka C5146s7 c5146s7) {
        this.o00oO0O = c5146s7;
    }

    public void o00OOO0O(@InterfaceC0711Ka CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.OooooO0, charSequence)) {
            return;
        }
        this.OooooO0 = charSequence;
        this.o00000Oo.OooOOO(true);
        invalidateSelf();
        o000oo0o();
    }

    public void o00OOOO(@InterfaceC0711Ka ColorStateList colorStateList) {
        C4991py c4991pyO000OooO = o000OooO();
        if (c4991pyO000OooO != null) {
            c4991pyO000OooO.OooOO0O(colorStateList);
            invalidateSelf();
        }
    }

    public void o00OOOO0(@InterfaceC3158oO0000O int i) {
        o00OOOO(ColorStateList.valueOf(i));
    }

    public void o00OOOOo(float f) {
        if (this.o0OO00O != f) {
            this.o0OO00O = f;
            invalidateSelf();
            o000oo0o();
        }
    }

    public void o00OOOo(@InterfaceC3525oOO0oO00 float f) {
        C4991py c4991pyO000OooO = o000OooO();
        if (c4991pyO000OooO != null) {
            c4991pyO000OooO.OooOO0o(f);
            this.o00000Oo.OooO0oO().setTextSize(f);
            OooO00o();
        }
    }

    public void o00OOOo0(@InterfaceC1513dw int i) {
        o00OOO0O(this.o000000.getResources().getString(i));
    }

    public void o00OOOoO(float f) {
        if (this.o0Oo0oo != f) {
            this.o0Oo0oo = f;
            invalidateSelf();
            o000oo0o();
        }
    }

    public void o00OOoo(@InterfaceC3522oOO0o0oo int i) {
        o00OOOoO(this.o000000.getResources().getDimension(i));
    }

    public void o00OOooO(boolean z) {
        if (this.o0000OOO != z) {
            this.o0000OOO = z;
            o00Oo0O0();
            onStateChange(getState());
        }
    }

    public boolean o00OOooo() {
        return this.o0000OoO;
    }

    public final boolean o00Oo00() {
        return this.Ooooooo && this.o0OoOo0 != null;
    }

    public final boolean o00Oo000() {
        return this.OooooOO && this.OooooOo != null;
    }

    public final void o00Oo00o(@InterfaceC0711Ka Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    @TargetApi(21)
    public final void o00Oo0O() {
        this.ooOO = new RippleDrawable(C5184sn.OooO0o0(o000OoOO()), this.o0OoOo0, o0000oOo);
    }

    public final void o00Oo0O0() {
        this.o0000OOo = this.o0000OOO ? C5184sn.OooO0o0(this.Ooooo0o) : null;
    }

    public final boolean o00OoOoO() {
        return this.o00ooo && this.oo000o != null && this.o0000oo;
    }

    @Deprecated
    public void o00oOOo(@InterfaceC2770o0OOooO int i) {
        o00O(i);
    }

    public void o00oOoo(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.OoooOOo != colorStateList) {
            this.OoooOOo = colorStateList;
            onStateChange(getState());
        }
    }

    public void o0O0ooO(boolean z) {
        if (this.o00ooo != z) {
            boolean zO00OoOoO = o00OoOoO();
            this.o00ooo = z;
            boolean zO00OoOoO2 = o00OoOoO();
            if (zO00OoOoO != zO00OoOoO2) {
                if (zO00OoOoO2) {
                    o0000O00(this.oo000o);
                } else {
                    o00Oo00o(this.oo000o);
                }
                invalidateSelf();
                o000oo0o();
            }
        }
    }

    @InterfaceC0711Ka
    public ColorStateList o0OoO0o() {
        return this.o00O0O;
    }

    public void o0o0Oo(@InterfaceC0711Ka C4991py c4991py) {
        this.o00000Oo.OooOO0o(c4991py, this.o000000);
    }

    public void oOO00O(@InterfaceC3522oOO0o0oo int i) {
        o00O00O(this.o000000.getResources().getDimension(i));
    }

    public void oOooo0o(@InterfaceC3522oOO0o0oo int i) {
        o00OOOOo(this.o000000.getResources().getDimension(i));
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (o00Oo000()) {
            zOnLayoutDirectionChanged |= C3603oOOOOoO.OooOOO0(this.OooooOo, i);
        }
        if (o00OoOoO()) {
            zOnLayoutDirectionChanged |= C3603oOOOOoO.OooOOO0(this.oo000o, i);
        }
        if (o00Oo00()) {
            zOnLayoutDirectionChanged |= C3603oOOOOoO.OooOOO0(this.o0OoOo0, i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        if (o00Oo000()) {
            zOnLevelChange |= this.OooooOo.setLevel(i);
        }
        if (o00OoOoO()) {
            zOnLevelChange |= this.oo000o.setLevel(i);
        }
        if (o00Oo00()) {
            zOnLevelChange |= this.o0OoOo0.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // com.ninja.engine.C1851j5, android.graphics.drawable.Drawable, com.ninja.engine.C5383vy.OooO0O0
    public boolean onStateChange(@InterfaceC1485da int[] iArr) {
        if (this.o0000o0O) {
            super.onStateChange(iArr);
        }
        return o000oo(iArr, o000OO00());
    }

    public void oo00o(@InterfaceC3522oOO0o0oo int i) {
        o00O00oO(this.o000000.getResources().getDimension(i));
    }

    public void oo0O(@InterfaceC4555ooOOOOoo int i) {
        o00OO0oo(C2503o00o0o0O.OooO00o(this.o000000, i));
    }

    public void oo0o0O0(float f) {
        if (this.o0ooOOo != f) {
            this.o0ooOOo = f;
            invalidateSelf();
            o000oo0o();
        }
    }

    public void oo0oOO0(@InterfaceC3522oOO0o0oo int i) {
        o00O0Oo0(this.o000000.getResources().getDimension(i));
    }

    public boolean oooo00o() {
        return this.o00o0O;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@InterfaceC1485da Drawable drawable, @InterfaceC1485da Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // com.ninja.engine.C1851j5, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.o0000O0 != i) {
            this.o0000O0 = i;
            invalidateSelf();
        }
    }

    @Override // com.ninja.engine.C1851j5, android.graphics.drawable.Drawable
    public void setColorFilter(@InterfaceC0711Ka ColorFilter colorFilter) {
        if (this.o0000O0O != colorFilter) {
            this.o0000O0O = colorFilter;
            invalidateSelf();
        }
    }

    @Override // com.ninja.engine.C1851j5, android.graphics.drawable.Drawable, com.ninja.engine.Oz
    public void setTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.o0000O != colorStateList) {
            this.o0000O = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // com.ninja.engine.C1851j5, android.graphics.drawable.Drawable, com.ninja.engine.Oz
    public void setTintMode(@InterfaceC1485da PorterDuff.Mode mode) {
        if (this.o0000OO0 != mode) {
            this.o0000OO0 = mode;
            this.o000OO = C3630oOOOoOOo.OooOOOO(this, this.o0000O, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (o00Oo000()) {
            visible |= this.OooooOo.setVisible(z, z2);
        }
        if (o00OoOoO()) {
            visible |= this.oo000o.setVisible(z, z2);
        }
        if (o00Oo00()) {
            visible |= this.o0OoOo0.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@InterfaceC1485da Drawable drawable, @InterfaceC1485da Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }
}
