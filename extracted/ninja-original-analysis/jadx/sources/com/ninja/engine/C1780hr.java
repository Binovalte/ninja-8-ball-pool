package com.ninja.engine;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: renamed from: com.ninja.engine.hr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1780hr extends C2477o00o0 implements InterfaceC1436cr {
    public static final int Oooo0oO = C1293ak.OooOOO.oO0oO0oO;
    public static final int Oooo0oo = Integer.MIN_VALUE;
    public final RectF OooOo;
    public final C0703Jq OooOo0O;
    public final RectF OooOo0o;
    public final Paint OooOoO;
    public final Paint OooOoO0;
    public final Path OooOoOO;

    @InterfaceC0711Ka
    public C1851j5 OooOoo;

    @InterfaceC0711Ka
    public ColorStateList OooOoo0;
    public C0668Iq OooOooO;

    @InterfaceC3525oOO0oO00
    public float OooOooo;

    @InterfaceC3525oOO0oO00
    public int Oooo0;
    public Path Oooo000;

    @InterfaceC3525oOO0oO00
    public int Oooo00O;

    @InterfaceC3525oOO0oO00
    public int Oooo00o;

    @InterfaceC3525oOO0oO00
    public int Oooo0O0;

    @InterfaceC3525oOO0oO00
    public int Oooo0OO;
    public boolean Oooo0o;

    @InterfaceC3525oOO0oO00
    public int Oooo0o0;

    /* JADX INFO: renamed from: com.ninja.engine.hr$OooO00o */
    @TargetApi(21)
    public class OooO00o extends ViewOutlineProvider {
        public final Rect OooO00o = new Rect();

        public OooO00o() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (C1780hr.this.OooOooO == null) {
                return;
            }
            if (C1780hr.this.OooOoo == null) {
                C1780hr.this.OooOoo = new C1851j5(C1780hr.this.OooOooO);
            }
            C1780hr.this.OooOo0o.round(this.OooO00o);
            C1780hr.this.OooOoo.setBounds(this.OooO00o);
            C1780hr.this.OooOoo.getOutline(outline);
        }
    }

    public C1780hr(Context context) {
        this(context, null, 0);
    }

    private boolean OooO() {
        return getLayoutDirection() == 1;
    }

    public final void OooO0oO(Canvas canvas) {
        if (this.OooOoo0 == null) {
            return;
        }
        this.OooOoO0.setStrokeWidth(this.OooOooo);
        int colorForState = this.OooOoo0.getColorForState(getDrawableState(), this.OooOoo0.getDefaultColor());
        if (this.OooOooo <= 0.0f || colorForState == 0) {
            return;
        }
        this.OooOoO0.setColor(colorForState);
        canvas.drawPath(this.OooOoOO, this.OooOoO0);
    }

    public final boolean OooO0oo() {
        return (this.Oooo0OO == Integer.MIN_VALUE && this.Oooo0o0 == Integer.MIN_VALUE) ? false : true;
    }

    public void OooOO0(@InterfaceC3525oOO0oO00 int i, @InterfaceC3525oOO0oO00 int i2, @InterfaceC3525oOO0oO00 int i3, @InterfaceC3525oOO0oO00 int i4) {
        this.Oooo0OO = Integer.MIN_VALUE;
        this.Oooo0o0 = Integer.MIN_VALUE;
        super.setPadding((super.getPaddingLeft() - this.Oooo00O) + i, (super.getPaddingTop() - this.Oooo00o) + i2, (super.getPaddingRight() - this.Oooo0) + i3, (super.getPaddingBottom() - this.Oooo0O0) + i4);
        this.Oooo00O = i;
        this.Oooo00o = i2;
        this.Oooo0 = i3;
        this.Oooo0O0 = i4;
    }

    @InterfaceC1300am(17)
    public void OooOO0O(@InterfaceC3525oOO0oO00 int i, @InterfaceC3525oOO0oO00 int i2, @InterfaceC3525oOO0oO00 int i3, @InterfaceC3525oOO0oO00 int i4) {
        super.setPaddingRelative((super.getPaddingStart() - getContentPaddingStart()) + i, (super.getPaddingTop() - this.Oooo00o) + i2, (super.getPaddingEnd() - getContentPaddingEnd()) + i3, (super.getPaddingBottom() - this.Oooo0O0) + i4);
        this.Oooo00O = OooO() ? i3 : i;
        this.Oooo00o = i2;
        if (!OooO()) {
            i = i3;
        }
        this.Oooo0 = i;
        this.Oooo0O0 = i4;
    }

    public final void OooOO0o(int i, int i2) {
        this.OooOo0o.set(getPaddingLeft(), getPaddingTop(), i - getPaddingRight(), i2 - getPaddingBottom());
        this.OooOo0O.OooO0Oo(this.OooOooO, 1.0f, this.OooOo0o, this.OooOoOO);
        this.Oooo000.rewind();
        this.Oooo000.addPath(this.OooOoOO);
        this.OooOo.set(0.0f, 0.0f, i, i2);
        this.Oooo000.addRect(this.OooOo, Path.Direction.CCW);
    }

    @InterfaceC3525oOO0oO00
    public int getContentPaddingBottom() {
        return this.Oooo0O0;
    }

    @InterfaceC3525oOO0oO00
    public final int getContentPaddingEnd() {
        int i = this.Oooo0o0;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        return OooO() ? this.Oooo00O : this.Oooo0;
    }

    @InterfaceC3525oOO0oO00
    public int getContentPaddingLeft() {
        int i;
        int i2;
        if (OooO0oo()) {
            if (OooO() && (i2 = this.Oooo0o0) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!OooO() && (i = this.Oooo0OO) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.Oooo00O;
    }

    @InterfaceC3525oOO0oO00
    public int getContentPaddingRight() {
        int i;
        int i2;
        if (OooO0oo()) {
            if (OooO() && (i2 = this.Oooo0OO) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!OooO() && (i = this.Oooo0o0) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.Oooo0;
    }

    @InterfaceC3525oOO0oO00
    public final int getContentPaddingStart() {
        int i = this.Oooo0OO;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        return OooO() ? this.Oooo0 : this.Oooo00O;
    }

    @InterfaceC3525oOO0oO00
    public int getContentPaddingTop() {
        return this.Oooo00o;
    }

    @Override // android.view.View
    @InterfaceC3525oOO0oO00
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    @InterfaceC3525oOO0oO00
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    @InterfaceC3525oOO0oO00
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    @InterfaceC3525oOO0oO00
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    @InterfaceC3525oOO0oO00
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    @InterfaceC3525oOO0oO00
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    @Override // com.ninja.engine.InterfaceC1436cr
    @InterfaceC1485da
    public C0668Iq getShapeAppearanceModel() {
        return this.OooOooO;
    }

    @InterfaceC0711Ka
    public ColorStateList getStrokeColor() {
        return this.OooOoo0;
    }

    @InterfaceC3525oOO0oO00
    public float getStrokeWidth() {
        return this.OooOooo;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.Oooo000, this.OooOoO);
        OooO0oO(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.Oooo0o && isLayoutDirectionResolved()) {
            this.Oooo0o = true;
            if (isPaddingRelative() || OooO0oo()) {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            } else {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        OooOO0o(i, i2);
    }

    @Override // android.view.View
    public void setPadding(@InterfaceC3525oOO0oO00 int i, @InterfaceC3525oOO0oO00 int i2, @InterfaceC3525oOO0oO00 int i3, @InterfaceC3525oOO0oO00 int i4) {
        super.setPadding(i + getContentPaddingLeft(), i2 + getContentPaddingTop(), i3 + getContentPaddingRight(), i4 + getContentPaddingBottom());
    }

    @Override // android.view.View
    public void setPaddingRelative(@InterfaceC3525oOO0oO00 int i, @InterfaceC3525oOO0oO00 int i2, @InterfaceC3525oOO0oO00 int i3, @InterfaceC3525oOO0oO00 int i4) {
        super.setPaddingRelative(i + getContentPaddingStart(), i2 + getContentPaddingTop(), i3 + getContentPaddingEnd(), i4 + getContentPaddingBottom());
    }

    @Override // com.ninja.engine.InterfaceC1436cr
    public void setShapeAppearanceModel(@InterfaceC1485da C0668Iq c0668Iq) {
        this.OooOooO = c0668Iq;
        C1851j5 c1851j5 = this.OooOoo;
        if (c1851j5 != null) {
            c1851j5.setShapeAppearanceModel(c0668Iq);
        }
        OooOO0o(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOoo0 = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(@InterfaceC4555ooOOOOoo int i) {
        setStrokeColor(C2503o00o0o0O.OooO00o(getContext(), i));
    }

    public void setStrokeWidth(@InterfaceC3525oOO0oO00 float f) {
        if (this.OooOooo != f) {
            this.OooOooo = f;
            invalidate();
        }
    }

    public void setStrokeWidthResource(@InterfaceC3522oOO0o0oo int i) {
        setStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public C1780hr(Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1780hr(Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        int i2 = Oooo0oO;
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        this.OooOo0O = C0703Jq.OooOO0O();
        this.OooOoOO = new Path();
        this.Oooo0o = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.OooOoO = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.OooOo0o = new RectF();
        this.OooOo = new RectF();
        this.Oooo000 = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C1293ak.OooOOOO.oOooO00, i, i2);
        setLayerType(2, null);
        this.OooOoo0 = C1795i5.OooO00o(context2, typedArrayObtainStyledAttributes, C1293ak.OooOOOO.oOooO0oo);
        this.OooOooo = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.oOooO, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.oOooO00O, 0);
        this.Oooo00O = dimensionPixelSize;
        this.Oooo00o = dimensionPixelSize;
        this.Oooo0 = dimensionPixelSize;
        this.Oooo0O0 = dimensionPixelSize;
        this.Oooo00O = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.oOooO0O0, dimensionPixelSize);
        this.Oooo00o = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.oOooO0o0, dimensionPixelSize);
        this.Oooo0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.oOooO0OO, dimensionPixelSize);
        this.Oooo0O0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.oOooO00o, dimensionPixelSize);
        this.Oooo0OO = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.oOooO0Oo, Integer.MIN_VALUE);
        this.Oooo0o0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.oOooO0, Integer.MIN_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.OooOoO0 = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.OooOooO = C0668Iq.OooO0o0(context2, attributeSet, i, i2).OooOOO0();
        setOutlineProvider(new OooO00o());
    }
}
