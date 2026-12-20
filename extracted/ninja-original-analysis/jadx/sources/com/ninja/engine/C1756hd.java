package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.SingleLineTransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: renamed from: com.ninja.engine.hd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@NG.InterfaceC0794OooO0o0
public class C1756hd extends ViewGroup {
    public static final float Oooo0 = 0.6f;
    public static final int[] Oooo00O = {android.R.attr.textAppearance, android.R.attr.textSize, android.R.attr.textColor, android.R.attr.gravity};
    public static final int[] Oooo00o = {android.R.attr.textAllCaps};
    public static final int Oooo0O0 = 16;
    public NG OooOOoo;
    public float OooOo;
    public TextView OooOo0;
    public TextView OooOo00;
    public TextView OooOo0O;
    public int OooOo0o;
    public int OooOoO;
    public int OooOoO0;
    public boolean OooOoOO;
    public final OooO00o OooOoo;
    public boolean OooOoo0;
    public WeakReference<AbstractC1626fd> OooOooO;
    public int OooOooo;
    public int Oooo000;

    /* JADX INFO: renamed from: com.ninja.engine.hd$OooO00o */
    public class OooO00o extends DataSetObserver implements NG.OooOO0, NG.OooO {
        public int OooOOoo;

        public OooO00o() {
        }

        @Override // com.ninja.engine.NG.OooOO0
        public void OooO00o(int i, float f, int i2) {
            if (f > 0.5f) {
                i++;
            }
            C1756hd.this.OooO0Oo(i, f, false);
        }

        @Override // com.ninja.engine.NG.OooOO0
        public void OooO0O0(int i) {
            this.OooOOoo = i;
        }

        @Override // com.ninja.engine.NG.OooOO0
        public void OooO0OO(int i) {
            if (this.OooOOoo == 0) {
                C1756hd c1756hd = C1756hd.this;
                c1756hd.OooO0OO(c1756hd.OooOOoo.getCurrentItem(), C1756hd.this.OooOOoo.getAdapter());
                C1756hd c1756hd2 = C1756hd.this;
                float f = c1756hd2.OooOo;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                c1756hd2.OooO0Oo(c1756hd2.OooOOoo.getCurrentItem(), f, true);
            }
        }

        @Override // com.ninja.engine.NG.OooO
        public void OooO0Oo(NG ng, AbstractC1626fd abstractC1626fd, AbstractC1626fd abstractC1626fd2) {
            C1756hd.this.OooO0O0(abstractC1626fd, abstractC1626fd2);
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            C1756hd c1756hd = C1756hd.this;
            c1756hd.OooO0OO(c1756hd.OooOOoo.getCurrentItem(), C1756hd.this.OooOOoo.getAdapter());
            C1756hd c1756hd2 = C1756hd.this;
            float f = c1756hd2.OooOo;
            if (f < 0.0f) {
                f = 0.0f;
            }
            c1756hd2.OooO0Oo(c1756hd2.OooOOoo.getCurrentItem(), f, true);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.hd$OooO0O0 */
    public static class OooO0O0 extends SingleLineTransformationMethod {
        public Locale OooO00o;

        public OooO0O0(Context context) {
            this.OooO00o = context.getResources().getConfiguration().locale;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            if (transformation != null) {
                return transformation.toString().toUpperCase(this.OooO00o);
            }
            return null;
        }
    }

    public C1756hd(@InterfaceC1485da Context context) {
        this(context, null);
    }

    private static void setSingleLineAllCaps(TextView textView) {
        textView.setTransformationMethod(new OooO0O0(textView.getContext()));
    }

    public void OooO00o(int i, float f) {
        this.OooOo00.setTextSize(i, f);
        this.OooOo0.setTextSize(i, f);
        this.OooOo0O.setTextSize(i, f);
    }

    public void OooO0O0(AbstractC1626fd abstractC1626fd, AbstractC1626fd abstractC1626fd2) {
        if (abstractC1626fd != null) {
            abstractC1626fd.OooOo0(this.OooOoo);
            this.OooOooO = null;
        }
        if (abstractC1626fd2 != null) {
            abstractC1626fd2.OooOOO0(this.OooOoo);
            this.OooOooO = new WeakReference<>(abstractC1626fd2);
        }
        NG ng = this.OooOOoo;
        if (ng != null) {
            this.OooOo0o = -1;
            this.OooOo = -1.0f;
            OooO0OO(ng.getCurrentItem(), abstractC1626fd2);
            requestLayout();
        }
    }

    public void OooO0OO(int i, AbstractC1626fd abstractC1626fd) {
        int iOooO0o0 = abstractC1626fd != null ? abstractC1626fd.OooO0o0() : 0;
        this.OooOoOO = true;
        CharSequence charSequenceOooO0oO = null;
        this.OooOo00.setText((i < 1 || abstractC1626fd == null) ? null : abstractC1626fd.OooO0oO(i - 1));
        this.OooOo0.setText((abstractC1626fd == null || i >= iOooO0o0) ? null : abstractC1626fd.OooO0oO(i));
        int i2 = i + 1;
        if (i2 < iOooO0o0 && abstractC1626fd != null) {
            charSequenceOooO0oO = abstractC1626fd.OooO0oO(i2);
        }
        this.OooOo0O.setText(charSequenceOooO0oO);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        this.OooOo00.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.OooOo0.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.OooOo0O.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.OooOo0o = i;
        if (!this.OooOoo0) {
            OooO0Oo(i, this.OooOo, false);
        }
        this.OooOoOO = false;
    }

    public void OooO0Oo(int i, float f, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (i != this.OooOo0o) {
            OooO0OO(i, this.OooOOoo.getAdapter());
        } else if (!z && f == this.OooOo) {
            return;
        }
        this.OooOoo0 = true;
        int measuredWidth = this.OooOo00.getMeasuredWidth();
        int measuredWidth2 = this.OooOo0.getMeasuredWidth();
        int measuredWidth3 = this.OooOo0O.getMeasuredWidth();
        int i6 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i7 = paddingRight + i6;
        int i8 = (width - (paddingLeft + i6)) - i7;
        float f2 = 0.5f + f;
        if (f2 > 1.0f) {
            f2 -= 1.0f;
        }
        int i9 = ((width - i7) - ((int) (i8 * f2))) - i6;
        int i10 = measuredWidth2 + i9;
        int baseline = this.OooOo00.getBaseline();
        int baseline2 = this.OooOo0.getBaseline();
        int baseline3 = this.OooOo0O.getBaseline();
        int iMax = Math.max(Math.max(baseline, baseline2), baseline3);
        int i11 = iMax - baseline;
        int i12 = iMax - baseline2;
        int i13 = iMax - baseline3;
        int iMax2 = Math.max(Math.max(this.OooOo00.getMeasuredHeight() + i11, this.OooOo0.getMeasuredHeight() + i12), this.OooOo0O.getMeasuredHeight() + i13);
        int i14 = this.OooOoO & C2517o00oO00O.OooOOOO;
        if (i14 != 16) {
            if (i14 != 80) {
                i3 = i11 + paddingTop;
                i4 = i12 + paddingTop;
                i5 = paddingTop + i13;
            } else {
                i2 = (height - paddingBottom) - iMax2;
            }
            TextView textView = this.OooOo0;
            textView.layout(i9, i4, i10, textView.getMeasuredHeight() + i4);
            int iMin = Math.min(paddingLeft, (i9 - this.OooOoO0) - measuredWidth);
            TextView textView2 = this.OooOo00;
            textView2.layout(iMin, i3, measuredWidth + iMin, textView2.getMeasuredHeight() + i3);
            int iMax3 = Math.max((width - paddingRight) - measuredWidth3, i10 + this.OooOoO0);
            TextView textView3 = this.OooOo0O;
            textView3.layout(iMax3, i5, iMax3 + measuredWidth3, textView3.getMeasuredHeight() + i5);
            this.OooOo = f;
            this.OooOoo0 = false;
        }
        i2 = (((height - paddingTop) - paddingBottom) - iMax2) / 2;
        i3 = i11 + i2;
        i4 = i12 + i2;
        i5 = i2 + i13;
        TextView textView4 = this.OooOo0;
        textView4.layout(i9, i4, i10, textView4.getMeasuredHeight() + i4);
        int iMin2 = Math.min(paddingLeft, (i9 - this.OooOoO0) - measuredWidth);
        TextView textView5 = this.OooOo00;
        textView5.layout(iMin2, i3, measuredWidth + iMin2, textView5.getMeasuredHeight() + i3);
        int iMax4 = Math.max((width - paddingRight) - measuredWidth3, i10 + this.OooOoO0);
        TextView textView6 = this.OooOo0O;
        textView6.layout(iMax4, i5, iMax4 + measuredWidth3, textView6.getMeasuredHeight() + i5);
        this.OooOo = f;
        this.OooOoo0 = false;
    }

    public int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int getTextSpacing() {
        return this.OooOoO0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof NG)) {
            throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
        }
        NG ng = (NG) parent;
        AbstractC1626fd adapter = ng.getAdapter();
        ng.o000oOoO(this.OooOoo);
        ng.OooO0O0(this.OooOoo);
        this.OooOOoo = ng;
        WeakReference<AbstractC1626fd> weakReference = this.OooOooO;
        OooO0O0(weakReference != null ? weakReference.get() : null, adapter);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        NG ng = this.OooOOoo;
        if (ng != null) {
            OooO0O0(ng.getAdapter(), null);
            this.OooOOoo.o000oOoO(null);
            this.OooOOoo.Oooo0oO(this.OooOoo);
            this.OooOOoo = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.OooOOoo != null) {
            float f = this.OooOo;
            if (f < 0.0f) {
                f = 0.0f;
            }
            OooO0Oo(this.OooOo0o, f, true);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int iMax;
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException("Must measure with an exact width");
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingTop, -2);
        int size = View.MeasureSpec.getSize(i);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i, (int) (size * 0.2f), -2);
        this.OooOo00.measure(childMeasureSpec2, childMeasureSpec);
        this.OooOo0.measure(childMeasureSpec2, childMeasureSpec);
        this.OooOo0O.measure(childMeasureSpec2, childMeasureSpec);
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            iMax = View.MeasureSpec.getSize(i2);
        } else {
            iMax = Math.max(getMinHeight(), this.OooOo0.getMeasuredHeight() + paddingTop);
        }
        setMeasuredDimension(size, View.resolveSizeAndState(iMax, i2, this.OooOo0.getMeasuredState() << 16));
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.OooOoOO) {
            return;
        }
        super.requestLayout();
    }

    public void setGravity(int i) {
        this.OooOoO = i;
        requestLayout();
    }

    public void setNonPrimaryAlpha(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        int i = ((int) (f * 255.0f)) & 255;
        this.OooOooo = i;
        int i2 = (i << 24) | (this.Oooo000 & C1864jG.OooOo);
        this.OooOo00.setTextColor(i2);
        this.OooOo0O.setTextColor(i2);
    }

    public void setTextColor(@InterfaceC3158oO0000O int i) {
        this.Oooo000 = i;
        this.OooOo0.setTextColor(i);
        int i2 = (this.OooOooo << 24) | (this.Oooo000 & C1864jG.OooOo);
        this.OooOo00.setTextColor(i2);
        this.OooOo0O.setTextColor(i2);
    }

    public void setTextSpacing(int i) {
        this.OooOoO0 = i;
        requestLayout();
    }

    public C1756hd(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOo0o = -1;
        this.OooOo = -1.0f;
        this.OooOoo = new OooO00o();
        TextView textView = new TextView(context);
        this.OooOo00 = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.OooOo0 = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.OooOo0O = textView3;
        addView(textView3);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Oooo00O);
        boolean z = false;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Ny.OooOooO(this.OooOo00, resourceId);
            Ny.OooOooO(this.OooOo0, resourceId);
            Ny.OooOooO(this.OooOo0O, resourceId);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            OooO00o(0, dimensionPixelSize);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            int color = typedArrayObtainStyledAttributes.getColor(2, 0);
            this.OooOo00.setTextColor(color);
            this.OooOo0.setTextColor(color);
            this.OooOo0O.setTextColor(color);
        }
        this.OooOoO = typedArrayObtainStyledAttributes.getInteger(3, 80);
        typedArrayObtainStyledAttributes.recycle();
        this.Oooo000 = this.OooOo0.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        TextView textView4 = this.OooOo00;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView4.setEllipsize(truncateAt);
        this.OooOo0.setEllipsize(truncateAt);
        this.OooOo0O.setEllipsize(truncateAt);
        if (resourceId != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, Oooo00o);
            z = typedArrayObtainStyledAttributes2.getBoolean(0, false);
            typedArrayObtainStyledAttributes2.recycle();
        }
        TextView textView5 = this.OooOo00;
        if (z) {
            setSingleLineAllCaps(textView5);
            setSingleLineAllCaps(this.OooOo0);
            setSingleLineAllCaps(this.OooOo0O);
        } else {
            textView5.setSingleLine();
            this.OooOo0.setSingleLine();
            this.OooOo0O.setSingleLine();
        }
        this.OooOoO0 = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }
}
