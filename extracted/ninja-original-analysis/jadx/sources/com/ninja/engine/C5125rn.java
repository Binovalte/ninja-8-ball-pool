package com.ninja.engine;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.ninja.engine.rn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C5125rn extends Drawable implements InterfaceC1436cr, Oz {
    public OooO0O0 OooOOoo;

    /* JADX INFO: renamed from: com.ninja.engine.rn$OooO0O0 */
    public static final class OooO0O0 extends Drawable.ConstantState {

        @InterfaceC1485da
        public C1851j5 OooO00o;
        public boolean OooO0O0;

        public OooO0O0(C1851j5 c1851j5) {
            this.OooO00o = c1851j5;
            this.OooO0O0 = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C5125rn newDrawable() {
            return new C5125rn(new OooO0O0(this));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        public OooO0O0(@InterfaceC1485da OooO0O0 oooO0O0) {
            this.OooO00o = (C1851j5) oooO0O0.OooO00o.getConstantState().newDrawable();
            this.OooO0O0 = oooO0O0.OooO0O0;
        }
    }

    public C5125rn(OooO0O0 oooO0O0) {
        this.OooOOoo = oooO0O0;
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public C5125rn mutate() {
        this.OooOOoo = new OooO0O0(this.OooOOoo);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        OooO0O0 oooO0O0 = this.OooOOoo;
        if (oooO0O0.OooO0O0) {
            oooO0O0.OooO00o.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC0711Ka
    public Drawable.ConstantState getConstantState() {
        return this.OooOOoo;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.OooOOoo.OooO00o.getOpacity();
    }

    @Override // com.ninja.engine.InterfaceC1436cr
    @InterfaceC1485da
    public C0668Iq getShapeAppearanceModel() {
        return this.OooOOoo.OooO00o.getShapeAppearanceModel();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(@InterfaceC1485da Rect rect) {
        super.onBoundsChange(rect);
        this.OooOOoo.OooO00o.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(@InterfaceC1485da int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        if (this.OooOOoo.OooO00o.setState(iArr)) {
            zOnStateChange = true;
        }
        boolean zOooO0o = C5184sn.OooO0o(iArr);
        OooO0O0 oooO0O0 = this.OooOOoo;
        if (oooO0O0.OooO0O0 == zOooO0o) {
            return zOnStateChange;
        }
        oooO0O0.OooO0O0 = zOooO0o;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.OooOOoo.OooO00o.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@InterfaceC0711Ka ColorFilter colorFilter) {
        this.OooOOoo.OooO00o.setColorFilter(colorFilter);
    }

    @Override // com.ninja.engine.InterfaceC1436cr
    public void setShapeAppearanceModel(@InterfaceC1485da C0668Iq c0668Iq) {
        this.OooOOoo.OooO00o.setShapeAppearanceModel(c0668Iq);
    }

    @Override // android.graphics.drawable.Drawable, com.ninja.engine.Oz
    public void setTint(@InterfaceC3158oO0000O int i) {
        this.OooOOoo.OooO00o.setTint(i);
    }

    @Override // android.graphics.drawable.Drawable, com.ninja.engine.Oz
    public void setTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOOoo.OooO00o.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable, com.ninja.engine.Oz
    public void setTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        this.OooOOoo.OooO00o.setTintMode(mode);
    }

    public C5125rn(C0668Iq c0668Iq) {
        this(new OooO0O0(new C1851j5(c0668Iq)));
    }
}
