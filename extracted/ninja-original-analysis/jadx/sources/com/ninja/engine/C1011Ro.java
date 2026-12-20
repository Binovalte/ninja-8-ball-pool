package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.ninja.engine.Ro, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C1011Ro extends FrameLayout {

    @InterfaceC0711Ka
    public Drawable OooOOoo;
    public boolean OooOo;
    public Rect OooOo0;
    public Rect OooOo00;
    public boolean OooOo0O;
    public boolean OooOo0o;
    public boolean OooOoO0;

    /* JADX INFO: renamed from: com.ninja.engine.Ro$OooO00o */
    public class OooO00o implements InterfaceC0567Fb {
        public OooO00o() {
        }

        @Override // com.ninja.engine.InterfaceC0567Fb
        public C2109mJ OooO00o(View view, @InterfaceC1485da C2109mJ c2109mJ) {
            C1011Ro c1011Ro = C1011Ro.this;
            if (c1011Ro.OooOo00 == null) {
                c1011Ro.OooOo00 = new Rect();
            }
            C1011Ro.this.OooOo00.set(c2109mJ.OooOOOo(), c2109mJ.OooOOo(), c2109mJ.OooOOo0(), c2109mJ.OooOOOO());
            C1011Ro.this.OooO0oo(c2109mJ);
            C1011Ro.this.setWillNotDraw(!c2109mJ.OooOo0o() || C1011Ro.this.OooOOoo == null);
            C1864jG.o000Oo0(C1011Ro.this);
            return c2109mJ.OooO0OO();
        }
    }

    public C1011Ro(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void draw(@InterfaceC1485da Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.OooOo00 == null || this.OooOOoo == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (this.OooOo0O) {
            this.OooOo0.set(0, 0, width, this.OooOo00.top);
            this.OooOOoo.setBounds(this.OooOo0);
            this.OooOOoo.draw(canvas);
        }
        if (this.OooOo0o) {
            this.OooOo0.set(0, height - this.OooOo00.bottom, width, height);
            this.OooOOoo.setBounds(this.OooOo0);
            this.OooOOoo.draw(canvas);
        }
        if (this.OooOo) {
            Rect rect = this.OooOo0;
            Rect rect2 = this.OooOo00;
            rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
            this.OooOOoo.setBounds(this.OooOo0);
            this.OooOOoo.draw(canvas);
        }
        if (this.OooOoO0) {
            Rect rect3 = this.OooOo0;
            Rect rect4 = this.OooOo00;
            rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
            this.OooOOoo.setBounds(this.OooOo0);
            this.OooOOoo.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z) {
        this.OooOo0o = z;
    }

    public void setDrawLeftInsetForeground(boolean z) {
        this.OooOo = z;
    }

    public void setDrawRightInsetForeground(boolean z) {
        this.OooOoO0 = z;
    }

    public void setDrawTopInsetForeground(boolean z) {
        this.OooOo0O = z;
    }

    public void setScrimInsetForeground(@InterfaceC0711Ka Drawable drawable) {
        this.OooOOoo = drawable;
    }

    public C1011Ro(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C1011Ro(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOo0 = new Rect();
        this.OooOo0O = true;
        this.OooOo0o = true;
        this.OooOo = true;
        this.OooOoO0 = true;
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context, attributeSet, C1293ak.OooOOOO.oOoOoO0O, i, C1293ak.OooOOO.o0oooO0O, new int[0]);
        this.OooOOoo = typedArrayOooOO0O.getDrawable(C1293ak.OooOOOO.oOooooOO);
        typedArrayOooOO0O.recycle();
        setWillNotDraw(true);
        C1864jG.o000oo0o(this, new OooO00o());
    }

    public void OooO0oo(C2109mJ c2109mJ) {
    }
}
