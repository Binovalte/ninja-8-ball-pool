package com.ninja.engine;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.ninja.engine.hK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1742hK extends Drawable implements Drawable.Callback, InterfaceC1674gK, Oz {
    public static final PorterDuff.Mode OooOoO0 = PorterDuff.Mode.SRC_IN;
    public int OooOOoo;
    public Drawable OooOo;
    public boolean OooOo0;
    public PorterDuff.Mode OooOo00;
    public C1880jK OooOo0O;
    public boolean OooOo0o;

    public C1742hK(@InterfaceC0711Ka Drawable drawable) {
        this.OooOo0O = OooO0Oo();
        OooO00o(drawable);
    }

    @Override // com.ninja.engine.InterfaceC1674gK
    public final void OooO00o(Drawable drawable) {
        Drawable drawable2 = this.OooOo;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.OooOo = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            C1880jK c1880jK = this.OooOo0O;
            if (c1880jK != null) {
                c1880jK.OooO0O0 = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    @Override // com.ninja.engine.InterfaceC1674gK
    public final Drawable OooO0O0() {
        return this.OooOo;
    }

    public boolean OooO0OO() {
        return true;
    }

    @InterfaceC1485da
    public final C1880jK OooO0Oo() {
        return new C1880jK(this.OooOo0O);
    }

    public final boolean OooO0o(int[] iArr) {
        if (!OooO0OO()) {
            return false;
        }
        C1880jK c1880jK = this.OooOo0O;
        ColorStateList colorStateList = c1880jK.OooO0OO;
        PorterDuff.Mode mode = c1880jK.OooO0Oo;
        if (colorStateList == null || mode == null) {
            this.OooOo0 = false;
            clearColorFilter();
        } else {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!this.OooOo0 || colorForState != this.OooOOoo || mode != this.OooOo00) {
                setColorFilter(colorForState, mode);
                this.OooOOoo = colorForState;
                this.OooOo00 = mode;
                this.OooOo0 = true;
                return true;
            }
        }
        return false;
    }

    public final void OooO0o0(@InterfaceC0711Ka Resources resources) {
        Drawable.ConstantState constantState;
        C1880jK c1880jK = this.OooOo0O;
        if (c1880jK == null || (constantState = c1880jK.OooO0O0) == null) {
            return;
        }
        OooO00o(constantState.newDrawable(resources));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@InterfaceC1485da Canvas canvas) {
        this.OooOo.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        C1880jK c1880jK = this.OooOo0O;
        return changingConfigurations | (c1880jK != null ? c1880jK.getChangingConfigurations() : 0) | this.OooOo.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC0711Ka
    public Drawable.ConstantState getConstantState() {
        C1880jK c1880jK = this.OooOo0O;
        if (c1880jK == null || !c1880jK.OooO00o()) {
            return null;
        }
        this.OooOo0O.OooO00o = getChangingConfigurations();
        return this.OooOo0O;
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC1485da
    public Drawable getCurrent() {
        return this.OooOo.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.OooOo.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.OooOo.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC1300am(23)
    public int getLayoutDirection() {
        return C3603oOOOOoO.OooO0o(this.OooOo);
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.OooOo.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.OooOo.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.OooOo.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@InterfaceC1485da Rect rect) {
        return this.OooOo.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC1485da
    public int[] getState() {
        return this.OooOo.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        return this.OooOo.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@InterfaceC1485da Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return C3603oOOOOoO.OooO0oo(this.OooOo);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        C1880jK c1880jK;
        ColorStateList colorStateList = (!OooO0OO() || (c1880jK = this.OooOo0O) == null) ? null : c1880jK.OooO0OO;
        return (colorStateList != null && colorStateList.isStateful()) || this.OooOo.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.OooOo.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC1485da
    public Drawable mutate() {
        if (!this.OooOo0o && super.mutate() == this) {
            this.OooOo0O = OooO0Oo();
            Drawable drawable = this.OooOo;
            if (drawable != null) {
                drawable.mutate();
            }
            C1880jK c1880jK = this.OooOo0O;
            if (c1880jK != null) {
                Drawable drawable2 = this.OooOo;
                c1880jK.OooO0O0 = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.OooOo0o = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.OooOo;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC1300am(23)
    public boolean onLayoutDirectionChanged(int i) {
        return C3603oOOOOoO.OooOOO0(this.OooOo, i);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        return this.OooOo.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@InterfaceC1485da Drawable drawable, @InterfaceC1485da Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.OooOo.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        C3603oOOOOoO.OooOO0(this.OooOo, z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i) {
        this.OooOo.setChangingConfigurations(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.OooOo.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.OooOo.setDither(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.OooOo.setFilterBitmap(z);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(@InterfaceC1485da int[] iArr) {
        return OooO0o(iArr) || this.OooOo.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, com.ninja.engine.Oz
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, com.ninja.engine.Oz
    public void setTintList(ColorStateList colorStateList) {
        this.OooOo0O.OooO0OO = colorStateList;
        OooO0o(getState());
    }

    @Override // android.graphics.drawable.Drawable, com.ninja.engine.Oz
    public void setTintMode(@InterfaceC1485da PorterDuff.Mode mode) {
        this.OooOo0O.OooO0Oo = mode;
        OooO0o(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2) || this.OooOo.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@InterfaceC1485da Drawable drawable, @InterfaceC1485da Runnable runnable) {
        unscheduleSelf(runnable);
    }

    public C1742hK(@InterfaceC1485da C1880jK c1880jK, @InterfaceC0711Ka Resources resources) {
        this.OooOo0O = c1880jK;
        OooO0o0(resources);
    }
}
