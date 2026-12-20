package com.ninja.engine;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.ninja.engine.oOoooO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3993oOoooO00 extends Drawable {
    public final Matrix OooO00o;
    public final RectF OooO0O0;
    public final RectF OooO0OO;
    public Drawable OooO0Oo;
    public boolean OooO0o;
    public OooO00o OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.oOoooO00$OooO00o */
    public static final class OooO00o extends Drawable.ConstantState {
        public final Drawable.ConstantState OooO00o;
        public final int OooO0O0;
        public final int OooO0OO;

        public OooO00o(Drawable.ConstantState constantState, int i, int i2) {
            this.OooO00o = constantState;
            this.OooO0O0 = i;
            this.OooO0OO = i2;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @InterfaceC1485da
        public Drawable newDrawable() {
            return new C3993oOoooO00(this, this.OooO00o.newDrawable());
        }

        public OooO00o(OooO00o oooO00o) {
            this(oooO00o.OooO00o, oooO00o.OooO0O0, oooO00o.OooO0OO);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @InterfaceC1485da
        public Drawable newDrawable(Resources resources) {
            return new C3993oOoooO00(this, this.OooO00o.newDrawable(resources));
        }
    }

    public C3993oOoooO00(Drawable drawable, int i, int i2) {
        this(new OooO00o(drawable.getConstantState(), i, i2), drawable);
    }

    public final void OooO00o() {
        this.OooO00o.setRectToRect(this.OooO0O0, this.OooO0OO, Matrix.ScaleToFit.CENTER);
    }

    @Override // android.graphics.drawable.Drawable
    public void clearColorFilter() {
        this.OooO0Oo.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@InterfaceC1485da Canvas canvas) {
        canvas.save();
        canvas.concat(this.OooO00o);
        this.OooO0Oo.draw(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC1300am(19)
    public int getAlpha() {
        return this.OooO0Oo.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.Callback getCallback() {
        return this.OooO0Oo.getCallback();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return this.OooO0Oo.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.OooO0o0;
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC1485da
    public Drawable getCurrent() {
        return this.OooO0Oo.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.OooO0o0.OooO0OO;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.OooO0o0.OooO0O0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.OooO0Oo.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.OooO0Oo.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.OooO0Oo.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@InterfaceC1485da Rect rect) {
        return this.OooO0Oo.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        this.OooO0Oo.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC1485da
    public Drawable mutate() {
        if (!this.OooO0o && super.mutate() == this) {
            this.OooO0Oo = this.OooO0Oo.mutate();
            this.OooO0o0 = new OooO00o(this.OooO0o0);
            this.OooO0o = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(@InterfaceC1485da Runnable runnable, long j) {
        super.scheduleSelf(runnable, j);
        this.OooO0Oo.scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.OooO0Oo.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        this.OooO0OO.set(i, i2, i3, i4);
        OooO00o();
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i) {
        this.OooO0Oo.setChangingConfigurations(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(int i, @InterfaceC1485da PorterDuff.Mode mode) {
        this.OooO0Oo.setColorFilter(i, mode);
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated
    public void setDither(boolean z) {
        this.OooO0Oo.setDither(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.OooO0Oo.setFilterBitmap(z);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return this.OooO0Oo.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(@InterfaceC1485da Runnable runnable) {
        super.unscheduleSelf(runnable);
        this.OooO0Oo.unscheduleSelf(runnable);
    }

    public C3993oOoooO00(OooO00o oooO00o, Drawable drawable) {
        this.OooO0o0 = (OooO00o) C1760hh.OooO0o0(oooO00o);
        this.OooO0Oo = (Drawable) C1760hh.OooO0o0(drawable);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        this.OooO00o = new Matrix();
        this.OooO0O0 = new RectF(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        this.OooO0OO = new RectF();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(@InterfaceC1485da Rect rect) {
        super.setBounds(rect);
        this.OooO0OO.set(rect);
        OooO00o();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.OooO0Oo.setColorFilter(colorFilter);
    }
}
