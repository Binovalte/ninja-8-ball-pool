package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.ninja.engine.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1451d1 extends FrameLayout implements InterfaceC1253a1, InterfaceC1436cr {
    public static final int OooOoO0 = -1;
    public float OooOOoo;

    @InterfaceC0711Ka
    public Boolean OooOo;

    @InterfaceC0711Ka
    public InterfaceC0993Rb OooOo0;
    public final RectF OooOo00;

    @InterfaceC1485da
    public C0668Iq OooOo0O;
    public final AbstractC1506dr OooOo0o;

    public C1451d1(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public static /* synthetic */ InterfaceC3335oO0OoO00 OooO0Oo(InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00) {
        return interfaceC3335oO0OoO00 instanceof C0876OooOOoo ? C3063o0oo0oo0.OooO0O0((C0876OooOOoo) interfaceC3335oO0OoO00) : interfaceC3335oO0OoO00;
    }

    public final /* synthetic */ void OooO0OO(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public final void OooO0o() {
        if (this.OooOOoo != -1.0f) {
            float fOooO0O0 = C2399o00O0oOo.OooO0O0(0.0f, getWidth() / 2.0f, 0.0f, 1.0f, this.OooOOoo);
            setMaskRectF(new RectF(fOooO0O0, 0.0f, getWidth() - fOooO0O0, getHeight()));
        }
    }

    public final void OooO0o0() {
        this.OooOo0o.OooO0o(this, this.OooOo00);
        InterfaceC0993Rb interfaceC0993Rb = this.OooOo0;
        if (interfaceC0993Rb != null) {
            interfaceC0993Rb.OooO00o(this.OooOo00);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.OooOo0o.OooO0o0(canvas, new C2906o0o00ooO.OooO00o() { // from class: com.ninja.engine.c1
            @Override // com.ninja.engine.C2906o0o00ooO.OooO00o
            public final void OooO00o(Canvas canvas2) {
                this.OooO00o.OooO0OO(canvas2);
            }
        });
    }

    @Override // android.view.View
    public void getFocusedRect(Rect rect) {
        RectF rectF = this.OooOo00;
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    @Override // com.ninja.engine.InterfaceC1253a1
    @InterfaceC1485da
    public RectF getMaskRectF() {
        return this.OooOo00;
    }

    @Override // com.ninja.engine.InterfaceC1253a1
    @Deprecated
    public float getMaskXPercentage() {
        return this.OooOOoo;
    }

    @Override // com.ninja.engine.InterfaceC1436cr
    @InterfaceC1485da
    public C0668Iq getShapeAppearanceModel() {
        return this.OooOo0O;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Boolean bool = this.OooOo;
        if (bool != null) {
            this.OooOo0o.OooO0oo(this, bool.booleanValue());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.OooOo = Boolean.valueOf(this.OooOo0o.OooO0OO());
        this.OooOo0o.OooO0oo(this, true);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.OooOOoo != -1.0f) {
            OooO0o();
        }
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.OooOo00.isEmpty() && motionEvent.getAction() == 0) {
            if (!this.OooOo00.contains(motionEvent.getX(), motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @PH
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void setForceCompatClipping(boolean z) {
        this.OooOo0o.OooO0oo(this, z);
    }

    @Override // com.ninja.engine.InterfaceC1253a1
    public void setMaskRectF(@InterfaceC1485da RectF rectF) {
        this.OooOo00.set(rectF);
        OooO0o0();
    }

    @Override // com.ninja.engine.InterfaceC1253a1
    @Deprecated
    public void setMaskXPercentage(float f) {
        float fOooO0Oo = B5.OooO0Oo(f, 0.0f, 1.0f);
        if (this.OooOOoo != fOooO0Oo) {
            this.OooOOoo = fOooO0Oo;
            OooO0o();
        }
    }

    @Override // com.ninja.engine.InterfaceC1253a1
    public void setOnMaskChangedListener(@InterfaceC0711Ka InterfaceC0993Rb interfaceC0993Rb) {
        this.OooOo0 = interfaceC0993Rb;
    }

    @Override // com.ninja.engine.InterfaceC1436cr
    public void setShapeAppearanceModel(@InterfaceC1485da C0668Iq c0668Iq) {
        C0668Iq c0668IqOooOoO0 = c0668Iq.OooOoO0(new C0668Iq.OooO0OO() { // from class: com.ninja.engine.b1
            @Override // com.ninja.engine.C0668Iq.OooO0OO
            public final InterfaceC3335oO0OoO00 OooO00o(InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00) {
                return C1451d1.OooO0Oo(interfaceC3335oO0OoO00);
            }
        });
        this.OooOo0O = c0668IqOooOoO0;
        this.OooOo0o.OooO0oO(this, c0668IqOooOoO0);
    }

    public C1451d1(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C1451d1(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOOoo = -1.0f;
        this.OooOo00 = new RectF();
        this.OooOo0o = AbstractC1506dr.OooO00o(this);
        this.OooOo = null;
        setShapeAppearanceModel(C0668Iq.OooO0o(context, attributeSet, i, 0, 0).OooOOO0());
    }
}
