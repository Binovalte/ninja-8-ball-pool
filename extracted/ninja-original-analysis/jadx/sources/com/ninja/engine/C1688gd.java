package com.ninja.engine;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: com.ninja.engine.gd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1688gd extends C1756hd {
    public static final String OoooOoo = "PagerTabStrip";
    public static final int Ooooo00 = 3;
    public static final int Ooooo0o = 6;
    public static final int OooooO0 = 16;
    public static final int OooooOO = 32;
    public static final int OooooOo = 64;
    public static final int Oooooo = 32;
    public static final int Oooooo0 = 1;
    public int Oooo;
    public int Oooo0OO;
    public int Oooo0o;
    public int Oooo0o0;
    public int Oooo0oO;
    public int Oooo0oo;
    public boolean OoooO;
    public final Rect OoooO0;
    public final Paint OoooO00;
    public int OoooO0O;
    public boolean OoooOO0;
    public boolean OoooOOO;
    public float OoooOOo;
    public float OoooOo0;
    public int OoooOoO;
    public int o000oOoO;

    /* JADX INFO: renamed from: com.ninja.engine.gd$OooO00o */
    public class OooO00o implements View.OnClickListener {
        public OooO00o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NG ng = C1688gd.this.OooOOoo;
            ng.setCurrentItem(ng.getCurrentItem() - 1);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.gd$OooO0O0 */
    public class OooO0O0 implements View.OnClickListener {
        public OooO0O0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NG ng = C1688gd.this.OooOOoo;
            ng.setCurrentItem(ng.getCurrentItem() + 1);
        }
    }

    public C1688gd(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @Override // com.ninja.engine.C1756hd
    public void OooO0Oo(int i, float f, boolean z) {
        Rect rect = this.OoooO0;
        int height = getHeight();
        int left = this.OooOo0.getLeft() - this.Oooo;
        int right = this.OooOo0.getRight() + this.Oooo;
        int i2 = height - this.Oooo0o0;
        rect.set(left, i2, right, height);
        super.OooO0Oo(i, f, z);
        this.OoooO0O = (int) (Math.abs(f - 0.5f) * 2.0f * 255.0f);
        rect.union(this.OooOo0.getLeft() - this.Oooo, i2, this.OooOo0.getRight() + this.Oooo, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.OoooO;
    }

    @Override // com.ninja.engine.C1756hd
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.Oooo0oo);
    }

    @InterfaceC3158oO0000O
    public int getTabIndicatorColor() {
        return this.Oooo0OO;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int left = this.OooOo0.getLeft() - this.Oooo;
        int right = this.OooOo0.getRight() + this.Oooo;
        int i = height - this.Oooo0o0;
        this.OoooO00.setColor((this.OoooO0O << 24) | (this.Oooo0OO & C1864jG.OooOo));
        float f = height;
        canvas.drawRect(left, i, right, f, this.OoooO00);
        if (this.OoooO) {
            this.OoooO00.setColor((this.Oooo0OO & C1864jG.OooOo) | C1864jG.OooOoO0);
            canvas.drawRect(getPaddingLeft(), height - this.o000oOoO, getWidth() - getPaddingRight(), f, this.OoooO00);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        NG ng;
        int currentItem;
        int action = motionEvent.getAction();
        if (action != 0 && this.OoooOOO) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (action == 0) {
            this.OoooOOo = x;
            this.OoooOo0 = y;
            this.OoooOOO = false;
        } else if (action == 1) {
            if (x < this.OooOo0.getLeft() - this.Oooo) {
                ng = this.OooOOoo;
                currentItem = ng.getCurrentItem() - 1;
            } else if (x > this.OooOo0.getRight() + this.Oooo) {
                ng = this.OooOOoo;
                currentItem = ng.getCurrentItem() + 1;
            }
            ng.setCurrentItem(currentItem);
        } else if (action == 2 && (Math.abs(x - this.OoooOOo) > this.OoooOoO || Math.abs(y - this.OoooOo0) > this.OoooOoO)) {
            this.OoooOOO = true;
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(@InterfaceC3158oO0000O int i) {
        super.setBackgroundColor(i);
        if (this.OoooOO0) {
            return;
        }
        this.OoooO = (i & C1864jG.OooOoO0) == 0;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (this.OoooOO0) {
            return;
        }
        this.OoooO = drawable == null;
    }

    @Override // android.view.View
    public void setBackgroundResource(@InterfaceC3612oOOOo00 int i) {
        super.setBackgroundResource(i);
        if (this.OoooOO0) {
            return;
        }
        this.OoooO = i == 0;
    }

    public void setDrawFullUnderline(boolean z) {
        this.OoooO = z;
        this.OoooOO0 = true;
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        int i5 = this.Oooo0o;
        if (i4 < i5) {
            i4 = i5;
        }
        super.setPadding(i, i2, i3, i4);
    }

    public void setTabIndicatorColor(@InterfaceC3158oO0000O int i) {
        this.Oooo0OO = i;
        this.OoooO00.setColor(i);
        invalidate();
    }

    public void setTabIndicatorColorResource(@InterfaceC4555ooOOOOoo int i) {
        setTabIndicatorColor(C3284oO0O0oO.OooO0oO(getContext(), i));
    }

    @Override // com.ninja.engine.C1756hd
    public void setTextSpacing(int i) {
        int i2 = this.Oooo0oO;
        if (i < i2) {
            i = i2;
        }
        super.setTextSpacing(i);
    }

    public C1688gd(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.OoooO00 = paint;
        this.OoooO0 = new Rect();
        this.OoooO0O = 255;
        this.OoooO = false;
        this.OoooOO0 = false;
        int i = this.Oooo000;
        this.Oooo0OO = i;
        paint.setColor(i);
        float f = context.getResources().getDisplayMetrics().density;
        this.Oooo0o0 = (int) ((3.0f * f) + 0.5f);
        this.Oooo0o = (int) ((6.0f * f) + 0.5f);
        this.Oooo0oO = (int) (64.0f * f);
        this.Oooo = (int) ((16.0f * f) + 0.5f);
        this.o000oOoO = (int) ((1.0f * f) + 0.5f);
        this.Oooo0oo = (int) ((f * 32.0f) + 0.5f);
        this.OoooOoO = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.OooOo00.setFocusable(true);
        this.OooOo00.setOnClickListener(new OooO00o());
        this.OooOo0O.setFocusable(true);
        this.OooOo0O.setOnClickListener(new OooO0O0());
        if (getBackground() == null) {
            this.OoooO = true;
        }
    }
}
