package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;

/* JADX INFO: renamed from: com.ninja.engine.o000O0O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2280o000O0O0 extends Drawable {
    public final ActionBarContainer OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.o000O0O0$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        public static void OooO00o(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }
    }

    public C2280o000O0O0(ActionBarContainer actionBarContainer) {
        this.OooO00o = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@InterfaceC1485da Canvas canvas) {
        ActionBarContainer actionBarContainer = this.OooO00o;
        if (actionBarContainer.OooOoO) {
            Drawable drawable = actionBarContainer.OooOoO0;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.OooOo0o;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        ActionBarContainer actionBarContainer2 = this.OooO00o;
        Drawable drawable3 = actionBarContainer2.OooOo;
        if (drawable3 == null || !actionBarContainer2.OooOoOO) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC1300am(21)
    public void getOutline(@InterfaceC1485da Outline outline) {
        Drawable drawable;
        ActionBarContainer actionBarContainer = this.OooO00o;
        if (!actionBarContainer.OooOoO) {
            drawable = actionBarContainer.OooOo0o;
            if (drawable == null) {
                return;
            }
        } else if (actionBarContainer.OooOoO0 == null) {
            return;
        } else {
            drawable = actionBarContainer.OooOo0o;
        }
        OooO00o.OooO00o(drawable, outline);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
