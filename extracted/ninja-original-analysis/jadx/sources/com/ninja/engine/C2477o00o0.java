package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.ninja.engine.o00o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2477o00o0 extends ImageView implements Tz, Xz {
    public final C3988oOooo0o OooOOoo;
    public boolean OooOo0;
    public final C2487o00o00oO OooOo00;

    public C2477o00o0(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooO0O0();
        }
        C2487o00o00oO c2487o00o00oO = this.OooOo00;
        if (c2487o00o00oO != null) {
            c2487o00o00oO.OooO0OO();
        }
    }

    @Override // com.ninja.engine.Tz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public ColorStateList getSupportBackgroundTintList() {
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            return c3988oOooo0o.OooO0OO();
        }
        return null;
    }

    @Override // com.ninja.engine.Tz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            return c3988oOooo0o.OooO0Oo();
        }
        return null;
    }

    @Override // com.ninja.engine.Xz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public ColorStateList getSupportImageTintList() {
        C2487o00o00oO c2487o00o00oO = this.OooOo00;
        if (c2487o00o00oO != null) {
            return c2487o00o00oO.OooO0Oo();
        }
        return null;
    }

    @Override // com.ninja.engine.Xz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public PorterDuff.Mode getSupportImageTintMode() {
        C2487o00o00oO c2487o00o00oO = this.OooOo00;
        if (c2487o00o00oO != null) {
            return c2487o00o00oO.OooO0o0();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.OooOo00.OooO0o() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@InterfaceC0711Ka Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooO0o(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@InterfaceC3612oOOOo00 int i) {
        super.setBackgroundResource(i);
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooO0oO(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C2487o00o00oO c2487o00o00oO = this.OooOo00;
        if (c2487o00o00oO != null) {
            c2487o00o00oO.OooO0OO();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@InterfaceC0711Ka Drawable drawable) {
        C2487o00o00oO c2487o00o00oO = this.OooOo00;
        if (c2487o00o00oO != null && drawable != null && !this.OooOo0) {
            c2487o00o00oO.OooO0oo(drawable);
        }
        super.setImageDrawable(drawable);
        C2487o00o00oO c2487o00o00oO2 = this.OooOo00;
        if (c2487o00o00oO2 != null) {
            c2487o00o00oO2.OooO0OO();
            if (this.OooOo0) {
                return;
            }
            this.OooOo00.OooO0O0();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.OooOo0 = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(@InterfaceC3612oOOOo00 int i) {
        C2487o00o00oO c2487o00o00oO = this.OooOo00;
        if (c2487o00o00oO != null) {
            c2487o00o00oO.OooO(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(@InterfaceC0711Ka Uri uri) {
        super.setImageURI(uri);
        C2487o00o00oO c2487o00o00oO = this.OooOo00;
        if (c2487o00o00oO != null) {
            c2487o00o00oO.OooO0OO();
        }
    }

    @Override // com.ninja.engine.Tz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooO(colorStateList);
        }
    }

    @Override // com.ninja.engine.Tz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooOO0(mode);
        }
    }

    @Override // com.ninja.engine.Xz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportImageTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        C2487o00o00oO c2487o00o00oO = this.OooOo00;
        if (c2487o00o00oO != null) {
            c2487o00o00oO.OooOO0O(colorStateList);
        }
    }

    @Override // com.ninja.engine.Xz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportImageTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        C2487o00o00oO c2487o00o00oO = this.OooOo00;
        if (c2487o00o00oO != null) {
            c2487o00o00oO.OooOO0o(mode);
        }
    }

    public C2477o00o0(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C2477o00o0(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(Pz.OooO0O0(context), attributeSet, i);
        this.OooOo0 = false;
        Ty.OooO00o(this, getContext());
        C3988oOooo0o c3988oOooo0o = new C3988oOooo0o(this);
        this.OooOOoo = c3988oOooo0o;
        c3988oOooo0o.OooO0o0(attributeSet, i);
        C2487o00o00oO c2487o00o00oO = new C2487o00o00oO(this);
        this.OooOo00 = c2487o00o00oO;
        c2487o00o00oO.OooO0oO(attributeSet, i);
    }
}
