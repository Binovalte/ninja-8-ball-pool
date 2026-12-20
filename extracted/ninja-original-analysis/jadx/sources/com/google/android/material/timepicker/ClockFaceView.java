package com.google.android.material.timepicker;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.ninja.engine.C0918OoooOOo;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1795i5;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.C2503o00o0o0O;
import com.ninja.engine.C5301uk;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1513dw;
import com.ninja.engine.InterfaceC4054oo000OO;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class ClockFaceView extends C5301uk implements ClockHandView.OooO0OO {
    public static final String o0OOO0o = "";
    public static final float o0ooOOo = 0.001f;
    public static final int o0ooOoO = 12;
    public final Rect Oooooo;
    public final ClockHandView Oooooo0;
    public final RectF OoooooO;
    public final Rect Ooooooo;
    public final int[] o00O0O;
    public final float[] o00Oo0;
    public final int o00Ooo;
    public final int o00o0O;
    public float o00oO0O;
    public String[] o00oO0o;
    public final int o00ooo;
    public final SparseArray<TextView> o0OoOo0;
    public final ColorStateList o0ooOO0;
    public final int oo000o;
    public final C0918OoooOOo ooOO;

    public class OooO00o implements ViewTreeObserver.OnPreDrawListener {
        public OooO00o() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.OoooO00(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.Oooooo0.OooOO0()) - ClockFaceView.this.o00Ooo);
            return true;
        }
    }

    public class OooO0O0 extends C0918OoooOOo {
        public OooO0O0() {
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
            super.OooO0oO(view, c2247o0000OOO);
            int iIntValue = ((Integer) view.getTag(C1293ak.C1297OooO0oo.o00O0Oo)).intValue();
            if (iIntValue > 0) {
                c2247o0000OOO.o000oo0O((View) ClockFaceView.this.o0OoOo0.get(iIntValue - 1));
            }
            c2247o0000OOO.o0000ooO(C2247o0000OOO.C2250OooO0oO.OooOO0(0, 1, iIntValue, 1, false, view.isSelected()));
            c2247o0000OOO.o0000oOo(true);
            c2247o0000OOO.OooO0O0(C2247o0000OOO.OooO00o.OooOO0);
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public boolean OooOO0(View view, int i, Bundle bundle) {
            if (i != 16) {
                return super.OooOO0(view, i, bundle);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.Oooooo);
            float fCenterX = ClockFaceView.this.Oooooo.centerX();
            float fCenterY = ClockFaceView.this.Oooooo.centerY();
            ClockFaceView.this.Oooooo0.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
            ClockFaceView.this.Oooooo0.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
            return true;
        }
    }

    public ClockFaceView(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public static float Ooooo0o(float f, float f2, float f3) {
        return Math.max(Math.max(f, f2), f3);
    }

    public void OooO0OO(String[] strArr, @InterfaceC1513dw int i) {
        this.o00oO0o = strArr;
        OooooOO(i);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.OooO0OO
    public void OooO0Oo(float f, boolean z) {
        if (Math.abs(this.o00oO0O - f) > 0.001f) {
            this.o00oO0O = f;
            OoooOo0();
        }
    }

    public void OooO0o0(@InterfaceC4054oo000OO(from = 0.0d, to = 360.0d) float f) {
        this.Oooooo0.OooOOo0(f);
        OoooOo0();
    }

    @Override // com.ninja.engine.C5301uk
    public void OoooO00(int i) {
        if (i != Oooo()) {
            super.OoooO00(i);
            this.Oooooo0.OooOOOO(Oooo());
        }
    }

    @Override // com.ninja.engine.C5301uk
    public void OoooO0O() {
        super.OoooO0O();
        for (int i = 0; i < this.o0OoOo0.size(); i++) {
            this.o0OoOo0.get(i).setVisibility(0);
        }
    }

    public final void OoooOo0() {
        RectF rectFOooO0o = this.Oooooo0.OooO0o();
        TextView textViewOoooo00 = Ooooo00(rectFOooO0o);
        for (int i = 0; i < this.o0OoOo0.size(); i++) {
            TextView textView = this.o0OoOo0.get(i);
            if (textView != null) {
                textView.setSelected(textView == textViewOoooo00);
                textView.getPaint().setShader(OoooOoo(rectFOooO0o, textView));
                textView.invalidate();
            }
        }
    }

    public int OoooOoO() {
        return this.Oooooo0.OooO0o0();
    }

    @InterfaceC0711Ka
    public final RadialGradient OoooOoo(RectF rectF, TextView textView) {
        textView.getHitRect(this.Oooooo);
        this.OoooooO.set(this.Oooooo);
        textView.getLineBounds(0, this.Ooooooo);
        RectF rectF2 = this.OoooooO;
        Rect rect = this.Ooooooo;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.OoooooO)) {
            return new RadialGradient(rectF.centerX() - this.OoooooO.left, rectF.centerY() - this.OoooooO.top, rectF.width() * 0.5f, this.o00O0O, this.o00Oo0, Shader.TileMode.CLAMP);
        }
        return null;
    }

    @InterfaceC0711Ka
    public final TextView Ooooo00(RectF rectF) {
        float f = Float.MAX_VALUE;
        TextView textView = null;
        for (int i = 0; i < this.o0OoOo0.size(); i++) {
            TextView textView2 = this.o0OoOo0.get(i);
            if (textView2 != null) {
                textView2.getHitRect(this.Oooooo);
                this.OoooooO.set(this.Oooooo);
                this.OoooooO.union(rectF);
                float fWidth = this.OoooooO.width() * this.OoooooO.height();
                if (fWidth < f) {
                    textView = textView2;
                    f = fWidth;
                }
            }
        }
        return textView;
    }

    public void OooooO0(int i) {
        this.Oooooo0.OooOOOo(i);
    }

    public final void OooooOO(@InterfaceC1513dw int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.o0OoOo0.size();
        boolean z = false;
        for (int i2 = 0; i2 < Math.max(this.o00oO0o.length, size); i2++) {
            TextView textView = this.o0OoOo0.get(i2);
            if (i2 >= this.o00oO0o.length) {
                removeView(textView);
                this.o0OoOo0.remove(i2);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(C1293ak.OooOO0O.OooooOO, (ViewGroup) this, false);
                    this.o0OoOo0.put(i2, textView);
                    addView(textView);
                }
                textView.setText(this.o00oO0o[i2]);
                textView.setTag(C1293ak.C1297OooO0oo.o00O0Oo, Integer.valueOf(i2));
                int i3 = (i2 / 12) + 1;
                textView.setTag(C1293ak.C1297OooO0oo.o00O00o, Integer.valueOf(i3));
                if (i3 > 1) {
                    z = true;
                }
                C1864jG.o000OOO(textView, this.ooOO);
                textView.setTextColor(this.o0ooOO0);
                if (i != 0) {
                    textView.setContentDescription(getResources().getString(i, this.o00oO0o[i2]));
                }
            }
        }
        this.Oooooo0.OooOo00(z);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@InterfaceC1485da AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C2247o0000OOO.o000oooO(accessibilityNodeInfo).o0000oo0(C2247o0000OOO.OooO0o.OooO0oo(1, this.o00oO0o.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        OoooOo0();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i, int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iOoooo0o = (int) (this.oo000o / Ooooo0o(this.o00o0O / displayMetrics.heightPixels, this.o00ooo / displayMetrics.widthPixels, 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iOoooo0o, 1073741824);
        setMeasuredDimension(iOoooo0o, iOoooo0o);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    public ClockFaceView(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o0o0OoO0);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Oooooo = new Rect();
        this.OoooooO = new RectF();
        this.Ooooooo = new Rect();
        this.o0OoOo0 = new SparseArray<>();
        this.o00Oo0 = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1293ak.OooOOOO.o0O0o00, i, C1293ak.OooOOO.oO0oOoo0);
        Resources resources = getResources();
        ColorStateList colorStateListOooO00o = C1795i5.OooO00o(context, typedArrayObtainStyledAttributes, C1293ak.OooOOOO.o0O0o00o);
        this.o0ooOO0 = colorStateListOooO00o;
        LayoutInflater.from(context).inflate(C1293ak.OooOO0O.OooooOo, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(C1293ak.C1297OooO0oo.o00O00o0);
        this.Oooooo0 = clockHandView;
        this.o00Ooo = resources.getDimensionPixelSize(C1293ak.OooO0o.o0OOoO0o);
        int colorForState = colorStateListOooO00o.getColorForState(new int[]{R.attr.state_selected}, colorStateListOooO00o.getDefaultColor());
        this.o00O0O = new int[]{colorForState, colorForState, colorStateListOooO00o.getDefaultColor()};
        clockHandView.OooO0O0(this);
        int defaultColor = C2503o00o0o0O.OooO00o(context, C1293ak.C1295OooO0o0.o0o00ooo).getDefaultColor();
        ColorStateList colorStateListOooO00o2 = C1795i5.OooO00o(context, typedArrayObtainStyledAttributes, C1293ak.OooOOOO.o0O0o00O);
        setBackgroundColor(colorStateListOooO00o2 != null ? colorStateListOooO00o2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new OooO00o());
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.ooOO = new OooO0O0();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        OooO0OO(strArr, 0);
        this.o00o0O = resources.getDimensionPixelSize(C1293ak.OooO0o.o0ooOOOO);
        this.o00ooo = resources.getDimensionPixelSize(C1293ak.OooO0o.o0oOo000);
        this.oo000o = resources.getDimensionPixelSize(C1293ak.OooO0o.o0OOoo0O);
    }
}
