package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.ninja.engine.C1699gk;
import com.ninja.engine.C2912o0o0O00O;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2909o0o0O0;
import com.ninja.engine.InterfaceC2915o0o0O0O0;
import com.ninja.engine.InterfaceC3158oO0000O;
import com.ninja.engine.InterfaceC5553yi;

/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {
    public static final int[] OooOoO = {R.attr.colorBackground};
    public static final InterfaceC2915o0o0O0O0 OooOoOO;
    public boolean OooOOoo;
    public final Rect OooOo;
    public int OooOo0;
    public boolean OooOo00;
    public int OooOo0O;
    public final Rect OooOo0o;
    public final InterfaceC2909o0o0O0 OooOoO0;

    public class OooO00o implements InterfaceC2909o0o0O0 {
        public Drawable OooO00o;

        public OooO00o() {
        }

        @Override // com.ninja.engine.InterfaceC2909o0o0O0
        public void OooO00o(int i, int i2, int i3, int i4) {
            CardView.this.OooOo.set(i, i2, i3, i4);
            CardView cardView = CardView.this;
            Rect rect = cardView.OooOo0o;
            CardView.super.setPadding(i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
        }

        @Override // com.ninja.engine.InterfaceC2909o0o0O0
        public void OooO0O0(int i, int i2) {
            CardView cardView = CardView.this;
            if (i > cardView.OooOo0) {
                CardView.super.setMinimumWidth(i);
            }
            CardView cardView2 = CardView.this;
            if (i2 > cardView2.OooOo0O) {
                CardView.super.setMinimumHeight(i2);
            }
        }

        @Override // com.ninja.engine.InterfaceC2909o0o0O0
        public void OooO0OO(Drawable drawable) {
            this.OooO00o = drawable;
            CardView.this.setBackgroundDrawable(drawable);
        }

        @Override // com.ninja.engine.InterfaceC2909o0o0O0
        public boolean OooO0Oo() {
            return CardView.this.getPreventCornerOverlap();
        }

        @Override // com.ninja.engine.InterfaceC2909o0o0O0
        public Drawable OooO0o() {
            return this.OooO00o;
        }

        @Override // com.ninja.engine.InterfaceC2909o0o0O0
        public boolean OooO0o0() {
            return CardView.this.getUseCompatPadding();
        }

        @Override // com.ninja.engine.InterfaceC2909o0o0O0
        public View OooO0oO() {
            return CardView.this;
        }
    }

    static {
        C2912o0o0O00O c2912o0o0O00O = new C2912o0o0O00O();
        OooOoOO = c2912o0o0O00O;
        c2912o0o0O00O.OooO0oo();
    }

    public CardView(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public void OooO0oo(@InterfaceC5553yi int i, @InterfaceC5553yi int i2, @InterfaceC5553yi int i3, @InterfaceC5553yi int i4) {
        this.OooOo0o.set(i, i2, i3, i4);
        OooOoOO.OooOO0o(this.OooOoO0);
    }

    @InterfaceC1485da
    public ColorStateList getCardBackgroundColor() {
        return OooOoOO.OooO0o(this.OooOoO0);
    }

    public float getCardElevation() {
        return OooOoOO.OooOO0(this.OooOoO0);
    }

    @InterfaceC5553yi
    public int getContentPaddingBottom() {
        return this.OooOo0o.bottom;
    }

    @InterfaceC5553yi
    public int getContentPaddingLeft() {
        return this.OooOo0o.left;
    }

    @InterfaceC5553yi
    public int getContentPaddingRight() {
        return this.OooOo0o.right;
    }

    @InterfaceC5553yi
    public int getContentPaddingTop() {
        return this.OooOo0o.top;
    }

    public float getMaxCardElevation() {
        return OooOoOO.OooO0oO(this.OooOoO0);
    }

    public boolean getPreventCornerOverlap() {
        return this.OooOo00;
    }

    public float getRadius() {
        return OooOoOO.OooOOO(this.OooOoO0);
    }

    public boolean getUseCompatPadding() {
        return this.OooOOoo;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        InterfaceC2915o0o0O0O0 interfaceC2915o0o0O0O0 = OooOoOO;
        if (!(interfaceC2915o0o0O0O0 instanceof C2912o0o0O00O)) {
            int mode = View.MeasureSpec.getMode(i);
            if (mode == Integer.MIN_VALUE || mode == 1073741824) {
                i = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(interfaceC2915o0o0O0O0.OooO0Oo(this.OooOoO0)), View.MeasureSpec.getSize(i)), mode);
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(interfaceC2915o0o0O0O0.OooO0OO(this.OooOoO0)), View.MeasureSpec.getSize(i2)), mode2);
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(@InterfaceC3158oO0000O int i) {
        OooOoOO.OooOO0O(this.OooOoO0, ColorStateList.valueOf(i));
    }

    public void setCardElevation(float f) {
        OooOoOO.OooO0o0(this.OooOoO0, f);
    }

    public void setMaxCardElevation(float f) {
        OooOoOO.OooO(this.OooOoO0, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        this.OooOo0O = i;
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        this.OooOo0 = i;
        super.setMinimumWidth(i);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.OooOo00) {
            this.OooOo00 = z;
            OooOoOO.OooO00o(this.OooOoO0);
        }
    }

    public void setRadius(float f) {
        OooOoOO.OooOOO0(this.OooOoO0, f);
    }

    public void setUseCompatPadding(boolean z) {
        if (this.OooOOoo != z) {
            this.OooOOoo = z;
            OooOoOO.OooOOOO(this.OooOoO0);
        }
    }

    public CardView(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1699gk.OooO00o.OooO0oO);
    }

    public void setCardBackgroundColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        OooOoOO.OooOO0O(this.OooOoO0, colorStateList);
    }

    public CardView(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        Resources resources;
        int i2;
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i);
        Rect rect = new Rect();
        this.OooOo0o = rect;
        this.OooOo = new Rect();
        OooO00o oooO00o = new OooO00o();
        this.OooOoO0 = oooO00o;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1699gk.C1701OooO0o0.OooO00o, i, C1699gk.C1700OooO0Oo.OooO0O0);
        if (typedArrayObtainStyledAttributes.hasValue(C1699gk.C1701OooO0o0.OooO0Oo)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(C1699gk.C1701OooO0o0.OooO0Oo);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(OooOoO);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            if (fArr[2] > 0.5f) {
                resources = getResources();
                i2 = C1699gk.OooO0O0.OooO0O0;
            } else {
                resources = getResources();
                i2 = C1699gk.OooO0O0.OooO00o;
            }
            colorStateListValueOf = ColorStateList.valueOf(resources.getColor(i2));
        }
        ColorStateList colorStateList = colorStateListValueOf;
        float dimension = typedArrayObtainStyledAttributes.getDimension(C1699gk.C1701OooO0o0.OooO0o0, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(C1699gk.C1701OooO0o0.OooO0o, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(C1699gk.C1701OooO0o0.OooO0oO, 0.0f);
        this.OooOOoo = typedArrayObtainStyledAttributes.getBoolean(C1699gk.C1701OooO0o0.OooO, false);
        this.OooOo00 = typedArrayObtainStyledAttributes.getBoolean(C1699gk.C1701OooO0o0.OooO0oo, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1699gk.C1701OooO0o0.OooOO0, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1699gk.C1701OooO0o0.OooOO0o, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1699gk.C1701OooO0o0.OooOOO, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1699gk.C1701OooO0o0.OooOOO0, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1699gk.C1701OooO0o0.OooOO0O, dimensionPixelSize);
        float f = dimension2 > dimension3 ? dimension2 : dimension3;
        this.OooOo0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1699gk.C1701OooO0o0.OooO0O0, 0);
        this.OooOo0O = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1699gk.C1701OooO0o0.OooO0OO, 0);
        typedArrayObtainStyledAttributes.recycle();
        OooOoOO.OooO0O0(oooO00o, context, colorStateList, dimension, dimension2, f);
    }
}
