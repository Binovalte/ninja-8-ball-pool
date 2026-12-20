package com.ninja.engine;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.iK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public class C1810iK extends C1742hK {
    public static final String OooOoO = "WrappedDrawableApi21";
    public static Method OooOoOO;

    public C1810iK(Drawable drawable) {
        super(drawable);
        OooO0oO();
    }

    @Override // com.ninja.engine.C1742hK
    public boolean OooO0OO() {
        if (Build.VERSION.SDK_INT != 21) {
            return false;
        }
        Drawable drawable = this.OooOo;
        return (drawable instanceof GradientDrawable) || (drawable instanceof DrawableContainer) || (drawable instanceof InsetDrawable) || (drawable instanceof RippleDrawable);
    }

    public final void OooO0oO() {
        if (OooOoOO == null) {
            try {
                OooOoOO = Drawable.class.getDeclaredMethod("isProjected", null);
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC1485da
    public Rect getDirtyBounds() {
        return this.OooOo.getDirtyBounds();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(@InterfaceC1485da Outline outline) {
        this.OooOo.getOutline(outline);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isProjected() {
        Method method;
        Drawable drawable = this.OooOo;
        if (drawable == null || (method = OooOoOO) == null) {
            return false;
        }
        try {
            return ((Boolean) method.invoke(drawable, null)).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        this.OooOo.setHotspot(f, f2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        this.OooOo.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // com.ninja.engine.C1742hK, android.graphics.drawable.Drawable
    public boolean setState(@InterfaceC1485da int[] iArr) {
        if (!super.setState(iArr)) {
            return false;
        }
        invalidateSelf();
        return true;
    }

    @Override // com.ninja.engine.C1742hK, android.graphics.drawable.Drawable, com.ninja.engine.Oz
    public void setTint(int i) {
        if (OooO0OO()) {
            super.setTint(i);
        } else {
            this.OooOo.setTint(i);
        }
    }

    @Override // com.ninja.engine.C1742hK, android.graphics.drawable.Drawable, com.ninja.engine.Oz
    public void setTintList(ColorStateList colorStateList) {
        if (OooO0OO()) {
            super.setTintList(colorStateList);
        } else {
            this.OooOo.setTintList(colorStateList);
        }
    }

    @Override // com.ninja.engine.C1742hK, android.graphics.drawable.Drawable, com.ninja.engine.Oz
    public void setTintMode(@InterfaceC1485da PorterDuff.Mode mode) {
        if (OooO0OO()) {
            super.setTintMode(mode);
        } else {
            this.OooOo.setTintMode(mode);
        }
    }

    public C1810iK(C1880jK c1880jK, Resources resources) {
        super(c1880jK, resources);
        OooO0oO();
    }
}
