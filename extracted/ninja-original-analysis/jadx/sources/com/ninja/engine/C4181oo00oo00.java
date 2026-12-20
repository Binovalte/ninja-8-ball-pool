package com.ninja.engine;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.C0197OooO0Oo;

/* JADX INFO: renamed from: com.ninja.engine.oo00oo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C4181oo00oo00 extends C0197OooO0Oo {

    @InterfaceC0711Ka
    public Drawable OoooO;
    public final Rect OoooOO0;
    public int OoooOOO;
    public boolean OoooOOo;
    public boolean OoooOo0;
    public final Rect o000oOoO;

    public C4181oo00oo00(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void draw(@InterfaceC1485da Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.OoooO;
        if (drawable != null) {
            if (this.OoooOo0) {
                this.OoooOo0 = false;
                Rect rect = this.OoooOO0;
                Rect rect2 = this.o000oOoO;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.OoooOOo) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.OoooOOO, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    @InterfaceC1300am(21)
    @TargetApi(21)
    public void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.OoooO;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.OoooO;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.OoooO.setState(getDrawableState());
    }

    @Override // android.view.View
    @InterfaceC0711Ka
    public Drawable getForeground() {
        return this.OoooO;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.OoooOOO;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.OoooO;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.C0197OooO0Oo, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.OoooOo0 = z | this.OoooOo0;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.OoooOo0 = true;
    }

    @Override // android.view.View
    public void setForeground(@InterfaceC0711Ka Drawable drawable) {
        Drawable drawable2 = this.OoooO;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.OoooO);
            }
            this.OoooO = drawable;
            this.OoooOo0 = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.OoooOOO == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i) {
        if (this.OoooOOO != i) {
            if ((8388615 & i) == 0) {
                i |= C4373oo0oo0oo.OooO0O0;
            }
            if ((i & C2517o00oO00O.OooOOOO) == 0) {
                i |= 48;
            }
            this.OoooOOO = i;
            if (i == 119 && this.OoooO != null) {
                this.OoooO.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.OoooO;
    }

    public C4181oo00oo00(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C4181oo00oo00(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OoooOO0 = new Rect();
        this.o000oOoO = new Rect();
        this.OoooOOO = 119;
        this.OoooOOo = true;
        this.OoooOo0 = false;
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context, attributeSet, C1293ak.OooOOOO.oO00o0O0, i, 0, new int[0]);
        this.OoooOOO = typedArrayOooOO0O.getInt(C1293ak.OooOOOO.oO0OOOOo, this.OoooOOO);
        Drawable drawable = typedArrayOooOO0O.getDrawable(C1293ak.OooOOOO.oO00o0O);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.OoooOOo = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oO00o0OO, true);
        typedArrayOooOO0O.recycle();
    }
}
