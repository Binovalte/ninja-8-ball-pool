package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2517o00oO00O;
import com.ninja.engine.C4373oo0oo0oo;
import com.ninja.engine.C5076rH;
import com.ninja.engine.C5333v7;
import com.ninja.engine.C5554yj;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC4361oo0oo;
import com.ninja.engine.Sz;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: androidx.appcompat.widget.OooO0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0197OooO0Oo extends ViewGroup {
    public static final int Oooo = 1;
    public static final int Oooo0 = 1;
    public static final int Oooo00o = 0;
    public static final int Oooo0O0 = 0;
    public static final int Oooo0OO = 1;
    public static final int Oooo0o = 4;
    public static final int Oooo0o0 = 2;
    public static final int Oooo0oO = 4;
    public static final int Oooo0oo = 0;
    public static final int OoooO0 = 3;
    public static final int OoooO00 = 2;
    public static final String OoooO0O = "androidx.appcompat.widget.LinearLayoutCompat";
    public boolean OooOOoo;
    public int OooOo;
    public int OooOo0;
    public int OooOo00;
    public int OooOo0O;
    public int OooOo0o;
    public boolean OooOoO;
    public float OooOoO0;
    public int[] OooOoOO;
    public Drawable OooOoo;
    public int[] OooOoo0;
    public int OooOooO;
    public int OooOooo;
    public int Oooo000;
    public int Oooo00O;

    /* JADX INFO: renamed from: androidx.appcompat.widget.OooO0Oo$OooO00o */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO00o {
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.OooO0Oo$OooO0O0 */
    public static class OooO0O0 extends LinearLayout.LayoutParams {
        public OooO0O0(int i, int i2) {
            super(i, i2);
        }

        public OooO0O0(int i, int i2, float f) {
            super(i, i2, f);
        }

        public OooO0O0(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public OooO0O0(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public OooO0O0(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.OooO0Oo$OooO0OO */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0OO {
    }

    public C0197OooO0Oo(@InterfaceC1485da Context context) {
        this(context, null);
    }

    private void OooOOO(int i, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        for (int i3 = 0; i3 < i; i3++) {
            View viewOooOo0 = OooOo0(i3);
            if (viewOooOo0.getVisibility() != 8) {
                OooO0O0 oooO0O0 = (OooO0O0) viewOooOo0.getLayoutParams();
                if (((LinearLayout.LayoutParams) oooO0O0).width == -1) {
                    int i4 = ((LinearLayout.LayoutParams) oooO0O0).height;
                    ((LinearLayout.LayoutParams) oooO0O0).height = viewOooOo0.getMeasuredHeight();
                    measureChildWithMargins(viewOooOo0, iMakeMeasureSpec, 0, i2, 0);
                    ((LinearLayout.LayoutParams) oooO0O0).height = i4;
                }
            }
        }
    }

    private void OooOooo(View view, int i, int i2, int i3, int i4) {
        view.layout(i, i2, i3 + i, i4 + i2);
    }

    public void OooO(Canvas canvas) {
        int right;
        int left;
        int paddingRight;
        int virtualChildCount = getVirtualChildCount();
        boolean zOooO0O0 = C5076rH.OooO0O0(this);
        for (int i = 0; i < virtualChildCount; i++) {
            View viewOooOo0 = OooOo0(i);
            if (viewOooOo0 != null && viewOooOo0.getVisibility() != 8 && OooOo0O(i)) {
                OooO0O0 oooO0O0 = (OooO0O0) viewOooOo0.getLayoutParams();
                OooOO0o(canvas, zOooO0O0 ? viewOooOo0.getRight() + ((LinearLayout.LayoutParams) oooO0O0).rightMargin : (viewOooOo0.getLeft() - ((LinearLayout.LayoutParams) oooO0O0).leftMargin) - this.OooOooO);
            }
        }
        if (OooOo0O(virtualChildCount)) {
            View viewOooOo1 = OooOo0(virtualChildCount - 1);
            if (viewOooOo1 != null) {
                OooO0O0 oooO0O1 = (OooO0O0) viewOooOo1.getLayoutParams();
                if (zOooO0O0) {
                    left = viewOooOo1.getLeft();
                    paddingRight = ((LinearLayout.LayoutParams) oooO0O1).leftMargin;
                    right = (left - paddingRight) - this.OooOooO;
                } else {
                    right = viewOooOo1.getRight() + ((LinearLayout.LayoutParams) oooO0O1).rightMargin;
                }
            } else if (zOooO0O0) {
                right = getPaddingLeft();
            } else {
                left = getWidth();
                paddingRight = getPaddingRight();
                right = (left - paddingRight) - this.OooOooO;
            }
            OooOO0o(canvas, right);
        }
    }

    public void OooOO0(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i = 0; i < virtualChildCount; i++) {
            View viewOooOo0 = OooOo0(i);
            if (viewOooOo0 != null && viewOooOo0.getVisibility() != 8 && OooOo0O(i)) {
                OooOO0O(canvas, (viewOooOo0.getTop() - ((LinearLayout.LayoutParams) ((OooO0O0) viewOooOo0.getLayoutParams())).topMargin) - this.OooOooo);
            }
        }
        if (OooOo0O(virtualChildCount)) {
            View viewOooOo1 = OooOo0(virtualChildCount - 1);
            OooOO0O(canvas, viewOooOo1 == null ? (getHeight() - getPaddingBottom()) - this.OooOooo : viewOooOo1.getBottom() + ((LinearLayout.LayoutParams) ((OooO0O0) viewOooOo1.getLayoutParams())).bottomMargin);
        }
    }

    public void OooOO0O(Canvas canvas, int i) {
        this.OooOoo.setBounds(getPaddingLeft() + this.Oooo00O, i, (getWidth() - getPaddingRight()) - this.Oooo00O, this.OooOooo + i);
        this.OooOoo.draw(canvas);
    }

    public void OooOO0o(Canvas canvas, int i) {
        this.OooOoo.setBounds(i, getPaddingTop() + this.Oooo00O, this.OooOooO + i, (getHeight() - getPaddingBottom()) - this.Oooo00O);
        this.OooOoo.draw(canvas);
    }

    public final void OooOOO0(int i, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        for (int i3 = 0; i3 < i; i3++) {
            View viewOooOo0 = OooOo0(i3);
            if (viewOooOo0.getVisibility() != 8) {
                OooO0O0 oooO0O0 = (OooO0O0) viewOooOo0.getLayoutParams();
                if (((LinearLayout.LayoutParams) oooO0O0).height == -1) {
                    int i4 = ((LinearLayout.LayoutParams) oooO0O0).width;
                    ((LinearLayout.LayoutParams) oooO0O0).width = viewOooOo0.getMeasuredWidth();
                    measureChildWithMargins(viewOooOo0, i2, 0, iMakeMeasureSpec, 0);
                    ((LinearLayout.LayoutParams) oooO0O0).width = i4;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: OooOOOO, reason: merged with bridge method [inline-methods] */
    public OooO0O0 generateDefaultLayoutParams() {
        int i = this.OooOo0O;
        if (i == 0) {
            return new OooO0O0(-2, -2);
        }
        if (i == 1) {
            return new OooO0O0(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: OooOOOo, reason: merged with bridge method [inline-methods] */
    public OooO0O0 generateLayoutParams(AttributeSet attributeSet) {
        return new OooO0O0(getContext(), attributeSet);
    }

    public int OooOOo(View view, int i) {
        return 0;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: OooOOo0, reason: merged with bridge method [inline-methods] */
    public OooO0O0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof OooO0O0) {
            return new OooO0O0((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new OooO0O0((ViewGroup.MarginLayoutParams) layoutParams) : new OooO0O0(layoutParams);
    }

    public int OooOOoo(View view) {
        return 0;
    }

    public boolean OooOo() {
        return this.OooOoO;
    }

    public View OooOo0(int i) {
        return getChildAt(i);
    }

    public int OooOo00(View view) {
        return 0;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public boolean OooOo0O(int i) {
        if (i == 0) {
            return (this.Oooo000 & 1) != 0;
        }
        if (i == getChildCount()) {
            return (this.Oooo000 & 4) != 0;
        }
        if ((this.Oooo000 & 2) == 0) {
            return false;
        }
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (getChildAt(i2).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    public boolean OooOo0o() {
        return this.OooOOoo;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009f  */
    public void OooOoO(int i, int i2, int i3, int i4) {
        int paddingTop;
        int i5;
        int i6;
        int paddingLeft = getPaddingLeft();
        int i7 = i3 - i;
        int paddingRight = i7 - getPaddingRight();
        int paddingRight2 = (i7 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i8 = this.OooOo0o;
        int i9 = i8 & C2517o00oO00O.OooOOOO;
        int i10 = i8 & C4373oo0oo0oo.OooO0Oo;
        if (i9 != 16) {
            paddingTop = i9 != 80 ? getPaddingTop() : ((getPaddingTop() + i4) - i2) - this.OooOo;
        } else {
            paddingTop = getPaddingTop() + (((i4 - i2) - this.OooOo) / 2);
        }
        int iOooOOo = 0;
        while (iOooOOo < virtualChildCount) {
            View viewOooOo0 = OooOo0(iOooOOo);
            if (viewOooOo0 == null) {
                paddingTop += OooOoo(iOooOOo);
            } else if (viewOooOo0.getVisibility() != 8) {
                int measuredWidth = viewOooOo0.getMeasuredWidth();
                int measuredHeight = viewOooOo0.getMeasuredHeight();
                OooO0O0 oooO0O0 = (OooO0O0) viewOooOo0.getLayoutParams();
                int i11 = ((LinearLayout.LayoutParams) oooO0O0).gravity;
                if (i11 < 0) {
                    i11 = i10;
                }
                int iOooO0Oo = C4373oo0oo0oo.OooO0Oo(i11, getLayoutDirection()) & 7;
                if (iOooO0Oo != 1) {
                    if (iOooO0Oo != 5) {
                        i6 = ((LinearLayout.LayoutParams) oooO0O0).leftMargin + paddingLeft;
                    } else {
                        i5 = paddingRight - measuredWidth;
                    }
                    int i12 = i6;
                    if (OooOo0O(iOooOOo)) {
                        paddingTop += this.OooOooo;
                    }
                    int i13 = paddingTop + ((LinearLayout.LayoutParams) oooO0O0).topMargin;
                    OooOooo(viewOooOo0, i12, i13 + OooOOoo(viewOooOo0), measuredWidth, measuredHeight);
                    int iOooOo00 = i13 + measuredHeight + ((LinearLayout.LayoutParams) oooO0O0).bottomMargin + OooOo00(viewOooOo0);
                    iOooOOo += OooOOo(viewOooOo0, iOooOOo);
                    paddingTop = iOooOo00;
                } else {
                    i5 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) oooO0O0).leftMargin;
                }
                i6 = i5 - ((LinearLayout.LayoutParams) oooO0O0).rightMargin;
                int i14 = i6;
                if (OooOo0O(iOooOOo)) {
                    paddingTop += this.OooOooo;
                }
                int i15 = paddingTop + ((LinearLayout.LayoutParams) oooO0O0).topMargin;
                OooOooo(viewOooOo0, i14, i15 + OooOOoo(viewOooOo0), measuredWidth, measuredHeight);
                int iOooOo01 = i15 + measuredHeight + ((LinearLayout.LayoutParams) oooO0O0).bottomMargin + OooOo00(viewOooOo0);
                iOooOOo += OooOOo(viewOooOo0, iOooOOo);
                paddingTop = iOooOo01;
            }
            iOooOOo++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:35:0x00be  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:48:0x0100  */
    public void OooOoO0(int i, int i2, int i3, int i4) {
        int paddingLeft;
        int i5;
        int i6;
        int i7;
        int baseline;
        int i8;
        int i9;
        int measuredHeight;
        boolean zOooO0O0 = C5076rH.OooO0O0(this);
        int paddingTop = getPaddingTop();
        int i10 = i4 - i2;
        int paddingBottom = i10 - getPaddingBottom();
        int paddingBottom2 = (i10 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i11 = this.OooOo0o;
        int i12 = i11 & C2517o00oO00O.OooOOOO;
        boolean z = this.OooOOoo;
        int[] iArr = this.OooOoOO;
        int[] iArr2 = this.OooOoo0;
        int iOooO0Oo = C4373oo0oo0oo.OooO0Oo(8388615 & i11, getLayoutDirection());
        if (iOooO0Oo != 1) {
            paddingLeft = iOooO0Oo != 5 ? getPaddingLeft() : ((getPaddingLeft() + i3) - i) - this.OooOo;
        } else {
            paddingLeft = getPaddingLeft() + (((i3 - i) - this.OooOo) / 2);
        }
        if (zOooO0O0) {
            i5 = virtualChildCount - 1;
            i6 = -1;
        } else {
            i5 = 0;
            i6 = 1;
        }
        int iOooOOo = 0;
        while (iOooOOo < virtualChildCount) {
            int i13 = i5 + (i6 * iOooOOo);
            View viewOooOo0 = OooOo0(i13);
            if (viewOooOo0 == null) {
                paddingLeft += OooOoo(i13);
            } else {
                if (viewOooOo0.getVisibility() != 8) {
                    int measuredWidth = viewOooOo0.getMeasuredWidth();
                    int measuredHeight2 = viewOooOo0.getMeasuredHeight();
                    OooO0O0 oooO0O0 = (OooO0O0) viewOooOo0.getLayoutParams();
                    int i14 = iOooOOo;
                    if (z) {
                        i7 = virtualChildCount;
                        baseline = ((LinearLayout.LayoutParams) oooO0O0).height != -1 ? viewOooOo0.getBaseline() : -1;
                        i8 = ((LinearLayout.LayoutParams) oooO0O0).gravity;
                        if (i8 < 0) {
                            i8 = i12;
                        }
                        i9 = i8 & C2517o00oO00O.OooOOOO;
                        if (i9 != 16) {
                            measuredHeight = ((((paddingBottom2 - measuredHeight2) / 2) + paddingTop) + ((LinearLayout.LayoutParams) oooO0O0).topMargin) - ((LinearLayout.LayoutParams) oooO0O0).bottomMargin;
                        } else if (i9 != 48) {
                            measuredHeight = ((LinearLayout.LayoutParams) oooO0O0).topMargin + paddingTop;
                            if (baseline != -1) {
                                measuredHeight += iArr[1] - baseline;
                            }
                        } else if (i9 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            measuredHeight = (paddingBottom - measuredHeight2) - ((LinearLayout.LayoutParams) oooO0O0).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight -= iArr2[2] - (viewOooOo0.getMeasuredHeight() - baseline);
                            }
                        }
                        if (OooOo0O(i13)) {
                            paddingLeft += this.OooOooO;
                        }
                        int i15 = ((LinearLayout.LayoutParams) oooO0O0).leftMargin + paddingLeft;
                        OooOooo(viewOooOo0, i15 + OooOOoo(viewOooOo0), measuredHeight, measuredWidth, measuredHeight2);
                        int iOooOo00 = i15 + measuredWidth + ((LinearLayout.LayoutParams) oooO0O0).rightMargin + OooOo00(viewOooOo0);
                        iOooOOo = i14 + OooOOo(viewOooOo0, i13);
                        paddingLeft = iOooOo00;
                    } else {
                        i7 = virtualChildCount;
                    }
                    i8 = ((LinearLayout.LayoutParams) oooO0O0).gravity;
                    if (i8 < 0) {
                        i8 = i12;
                    }
                    i9 = i8 & C2517o00oO00O.OooOOOO;
                    if (i9 != 16) {
                        measuredHeight = ((((paddingBottom2 - measuredHeight2) / 2) + paddingTop) + ((LinearLayout.LayoutParams) oooO0O0).topMargin) - ((LinearLayout.LayoutParams) oooO0O0).bottomMargin;
                    } else if (i9 != 48) {
                        measuredHeight = ((LinearLayout.LayoutParams) oooO0O0).topMargin + paddingTop;
                        if (baseline != -1) {
                            measuredHeight += iArr[1] - baseline;
                        }
                    } else if (i9 != 80) {
                        measuredHeight = paddingTop;
                    } else {
                        measuredHeight = (paddingBottom - measuredHeight2) - ((LinearLayout.LayoutParams) oooO0O0).bottomMargin;
                        if (baseline != -1) {
                            measuredHeight -= iArr2[2] - (viewOooOo0.getMeasuredHeight() - baseline);
                        }
                    }
                    if (OooOo0O(i13)) {
                        paddingLeft += this.OooOooO;
                    }
                    int i16 = ((LinearLayout.LayoutParams) oooO0O0).leftMargin + paddingLeft;
                    OooOooo(viewOooOo0, i16 + OooOOoo(viewOooOo0), measuredHeight, measuredWidth, measuredHeight2);
                    int iOooOo01 = i16 + measuredWidth + ((LinearLayout.LayoutParams) oooO0O0).rightMargin + OooOo00(viewOooOo0);
                    iOooOOo = i14 + OooOOo(viewOooOo0, i13);
                    paddingLeft = iOooOo01;
                }
                iOooOOo++;
                virtualChildCount = i7;
                i12 = i12;
                paddingTop = paddingTop;
            }
            i7 = virtualChildCount;
            iOooOOo++;
            virtualChildCount = i7;
            i12 = i12;
            paddingTop = paddingTop;
        }
    }

    public void OooOoOO(View view, int i, int i2, int i3, int i4, int i5) {
        measureChildWithMargins(view, i2, i3, i4, i5);
    }

    public int OooOoo(int i) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:169:0x03ad A[PHI: r3
      0x03ad: PHI (r3v31 int) = (r3v27 int), (r3v32 int) binds: [B:173:0x03be, B:167:0x03aa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:203:0x0446  */
    /* JADX WARN: Code duplicated, block: B:63:0x016d  */
    /* JADX WARN: Code duplicated, block: B:70:0x018f  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d8  */
    public void OooOoo0(int i, int i2) {
        int[] iArr;
        int iCombineMeasuredStates;
        int i3;
        int iMax;
        int i4;
        int i5;
        int baseline;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        boolean z2;
        View view;
        int iMax2;
        int i10;
        boolean z3;
        int i11;
        int measuredHeight;
        int iOooOOo;
        int baseline2;
        int i12;
        this.OooOo = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (this.OooOoOO == null || this.OooOoo0 == null) {
            this.OooOoOO = new int[4];
            this.OooOoo0 = new int[4];
        }
        int[] iArr2 = this.OooOoOO;
        int[] iArr3 = this.OooOoo0;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        iArr3[3] = -1;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        boolean z4 = this.OooOOoo;
        boolean z5 = this.OooOoO;
        int i13 = 1073741824;
        boolean z6 = mode == 1073741824;
        float f = 0.0f;
        int iOooOOo2 = 0;
        int iMax3 = 0;
        int iMax4 = 0;
        int iMax5 = 0;
        int iMax6 = 0;
        boolean z7 = false;
        int iCombineMeasuredStates2 = 0;
        boolean z8 = true;
        boolean z9 = false;
        while (true) {
            iArr = iArr3;
            if (iOooOOo2 >= virtualChildCount) {
                break;
            }
            View viewOooOo0 = OooOo0(iOooOOo2);
            if (viewOooOo0 == null) {
                this.OooOo += OooOoo(iOooOOo2);
            } else {
                if (viewOooOo0.getVisibility() == 8) {
                    iOooOOo2 += OooOOo(viewOooOo0, iOooOOo2);
                } else {
                    if (OooOo0O(iOooOOo2)) {
                        this.OooOo += this.OooOooO;
                    }
                    OooO0O0 oooO0O0 = (OooO0O0) viewOooOo0.getLayoutParams();
                    float f2 = ((LinearLayout.LayoutParams) oooO0O0).weight;
                    float f3 = f + f2;
                    if (mode == i13 && ((LinearLayout.LayoutParams) oooO0O0).width == 0 && f2 > 0.0f) {
                        int i14 = this.OooOo;
                        this.OooOo = z6 ? i14 + ((LinearLayout.LayoutParams) oooO0O0).leftMargin + ((LinearLayout.LayoutParams) oooO0O0).rightMargin : Math.max(i14, ((LinearLayout.LayoutParams) oooO0O0).leftMargin + i14 + ((LinearLayout.LayoutParams) oooO0O0).rightMargin);
                        if (z4) {
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                            viewOooOo0.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                            i9 = iOooOOo2;
                            z = z5;
                            z2 = z4;
                            view = viewOooOo0;
                        } else {
                            i9 = iOooOOo2;
                            z = z5;
                            z2 = z4;
                            view = viewOooOo0;
                            i10 = 1073741824;
                            z7 = true;
                        }
                        if (mode2 == i10 && ((LinearLayout.LayoutParams) oooO0O0).height == -1) {
                            z3 = true;
                            z9 = true;
                        } else {
                            z3 = false;
                        }
                        i11 = ((LinearLayout.LayoutParams) oooO0O0).topMargin + ((LinearLayout.LayoutParams) oooO0O0).bottomMargin;
                        measuredHeight = view.getMeasuredHeight() + i11;
                        iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, view.getMeasuredState());
                        if (z2 && (baseline2 = view.getBaseline()) != -1) {
                            i12 = ((LinearLayout.LayoutParams) oooO0O0).gravity;
                            if (i12 < 0) {
                                i12 = this.OooOo0o;
                            }
                            int i15 = (((i12 & C2517o00oO00O.OooOOOO) >> 4) & (-2)) >> 1;
                            iArr2[i15] = Math.max(iArr2[i15], baseline2);
                            iArr[i15] = Math.max(iArr[i15], measuredHeight - baseline2);
                        }
                        iMax4 = Math.max(iMax4, measuredHeight);
                        if (z8 || ((LinearLayout.LayoutParams) oooO0O0).height != -1) {
                            z8 = false;
                        } else {
                            z8 = true;
                        }
                        if (((LinearLayout.LayoutParams) oooO0O0).weight > 0.0f) {
                            if (!z3) {
                                i11 = measuredHeight;
                            }
                            iMax6 = Math.max(iMax6, i11);
                        } else {
                            int i16 = iMax6;
                            if (!z3) {
                                i11 = measuredHeight;
                            }
                            iMax5 = Math.max(iMax5, i11);
                            iMax6 = i16;
                        }
                        int i17 = i9;
                        iOooOOo = OooOOo(view, i17) + i17;
                        f = f3;
                    } else {
                        if (((LinearLayout.LayoutParams) oooO0O0).width != 0 || f2 <= 0.0f) {
                            i8 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) oooO0O0).width = -2;
                            i8 = 0;
                        }
                        i9 = iOooOOo2;
                        int i18 = i8;
                        z = z5;
                        z2 = z4;
                        OooOoOO(viewOooOo0, i9, i, f3 == 0.0f ? this.OooOo : 0, i2, 0);
                        if (i18 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) oooO0O0).width = i18;
                        }
                        int measuredWidth = viewOooOo0.getMeasuredWidth();
                        if (z6) {
                            view = viewOooOo0;
                            iMax2 = this.OooOo + ((LinearLayout.LayoutParams) oooO0O0).leftMargin + measuredWidth + ((LinearLayout.LayoutParams) oooO0O0).rightMargin + OooOo00(view);
                        } else {
                            view = viewOooOo0;
                            int i19 = this.OooOo;
                            iMax2 = Math.max(i19, i19 + measuredWidth + ((LinearLayout.LayoutParams) oooO0O0).leftMargin + ((LinearLayout.LayoutParams) oooO0O0).rightMargin + OooOo00(view));
                        }
                        this.OooOo = iMax2;
                        if (z) {
                            iMax3 = Math.max(measuredWidth, iMax3);
                        }
                    }
                    i10 = 1073741824;
                    if (mode2 == i10) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    i11 = ((LinearLayout.LayoutParams) oooO0O0).topMargin + ((LinearLayout.LayoutParams) oooO0O0).bottomMargin;
                    measuredHeight = view.getMeasuredHeight() + i11;
                    iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, view.getMeasuredState());
                    if (z2) {
                        i12 = ((LinearLayout.LayoutParams) oooO0O0).gravity;
                        if (i12 < 0) {
                            i12 = this.OooOo0o;
                        }
                        int i110 = (((i12 & C2517o00oO00O.OooOOOO) >> 4) & (-2)) >> 1;
                        iArr2[i110] = Math.max(iArr2[i110], baseline2);
                        iArr[i110] = Math.max(iArr[i110], measuredHeight - baseline2);
                    }
                    iMax4 = Math.max(iMax4, measuredHeight);
                    if (z8) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (((LinearLayout.LayoutParams) oooO0O0).weight > 0.0f) {
                        if (!z3) {
                            i11 = measuredHeight;
                        }
                        iMax6 = Math.max(iMax6, i11);
                    } else {
                        int i111 = iMax6;
                        if (!z3) {
                            i11 = measuredHeight;
                        }
                        iMax5 = Math.max(iMax5, i11);
                        iMax6 = i111;
                    }
                    int i112 = i9;
                    iOooOOo = OooOOo(view, i112) + i112;
                    f = f3;
                }
                iOooOOo2 = iOooOOo + 1;
                iArr3 = iArr;
                z5 = z;
                z4 = z2;
                i13 = 1073741824;
            }
            iOooOOo = iOooOOo2;
            z = z5;
            z2 = z4;
            iOooOOo2 = iOooOOo + 1;
            iArr3 = iArr;
            z5 = z;
            z4 = z2;
            i13 = 1073741824;
        }
        boolean z10 = z5;
        boolean z11 = z4;
        int i20 = iMax4;
        int i21 = iMax5;
        int i22 = iMax6;
        int i23 = iCombineMeasuredStates2;
        if (this.OooOo > 0 && OooOo0O(virtualChildCount)) {
            this.OooOo += this.OooOooO;
        }
        int i24 = iArr2[1];
        int iMax7 = (i24 == -1 && iArr2[0] == -1 && iArr2[2] == -1 && iArr2[3] == -1) ? i20 : Math.max(i20, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(i24, iArr2[2]))) + Math.max(iArr[3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
        if (z10 && (mode == Integer.MIN_VALUE || mode == 0)) {
            this.OooOo = 0;
            int iOooOOo3 = 0;
            while (iOooOOo3 < virtualChildCount) {
                View viewOooOo1 = OooOo0(iOooOOo3);
                if (viewOooOo1 == null) {
                    this.OooOo += OooOoo(iOooOOo3);
                } else if (viewOooOo1.getVisibility() == 8) {
                    iOooOOo3 += OooOOo(viewOooOo1, iOooOOo3);
                } else {
                    OooO0O0 oooO0O1 = (OooO0O0) viewOooOo1.getLayoutParams();
                    int i25 = this.OooOo;
                    if (z6) {
                        this.OooOo = i25 + ((LinearLayout.LayoutParams) oooO0O1).leftMargin + iMax3 + ((LinearLayout.LayoutParams) oooO0O1).rightMargin + OooOo00(viewOooOo1);
                    } else {
                        this.OooOo = Math.max(i25, i25 + iMax3 + ((LinearLayout.LayoutParams) oooO0O1).leftMargin + ((LinearLayout.LayoutParams) oooO0O1).rightMargin + OooOo00(viewOooOo1));
                    }
                    iOooOOo3++;
                    iMax7 = iMax7;
                }
                iOooOOo3++;
                iMax7 = iMax7;
            }
        }
        int iMax8 = iMax7;
        int paddingLeft = this.OooOo + getPaddingLeft() + getPaddingRight();
        this.OooOo = paddingLeft;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, 0);
        int i26 = (16777215 & iResolveSizeAndState) - this.OooOo;
        if (z7 || (i26 != 0 && f > 0.0f)) {
            float f4 = this.OooOoO0;
            if (f4 > 0.0f) {
                f = f4;
            }
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            this.OooOo = 0;
            int i27 = i21;
            iCombineMeasuredStates = i23;
            int iMax9 = -1;
            int i28 = 0;
            while (i28 < virtualChildCount) {
                View viewOooOo2 = OooOo0(i28);
                if (viewOooOo2 == null || viewOooOo2.getVisibility() == 8) {
                    i4 = i26;
                    virtualChildCount = virtualChildCount;
                } else {
                    OooO0O0 oooO0O2 = (OooO0O0) viewOooOo2.getLayoutParams();
                    float f5 = ((LinearLayout.LayoutParams) oooO0O2).weight;
                    if (f5 > 0.0f) {
                        int measuredWidth2 = (int) ((i26 * f5) / f);
                        float f6 = f - f5;
                        int i29 = i26 - measuredWidth2;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + ((LinearLayout.LayoutParams) oooO0O2).topMargin + ((LinearLayout.LayoutParams) oooO0O2).bottomMargin, ((LinearLayout.LayoutParams) oooO0O2).height);
                        if (((LinearLayout.LayoutParams) oooO0O2).width == 0) {
                            i7 = 1073741824;
                            if (mode == 1073741824) {
                                if (measuredWidth2 <= 0) {
                                    measuredWidth2 = 0;
                                }
                            }
                            viewOooOo2.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i7), childMeasureSpec);
                            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewOooOo2.getMeasuredState() & C1864jG.OooOoO0);
                            f = f6;
                            i4 = i29;
                        } else {
                            i7 = 1073741824;
                        }
                        measuredWidth2 = viewOooOo2.getMeasuredWidth() + measuredWidth2;
                        if (measuredWidth2 < 0) {
                            measuredWidth2 = 0;
                        }
                        viewOooOo2.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i7), childMeasureSpec);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewOooOo2.getMeasuredState() & C1864jG.OooOoO0);
                        f = f6;
                        i4 = i29;
                    } else {
                        i4 = i26;
                    }
                    int i30 = this.OooOo;
                    if (z6) {
                        this.OooOo = i30 + viewOooOo2.getMeasuredWidth() + ((LinearLayout.LayoutParams) oooO0O2).leftMargin + ((LinearLayout.LayoutParams) oooO0O2).rightMargin + OooOo00(viewOooOo2);
                    } else {
                        this.OooOo = Math.max(i30, viewOooOo2.getMeasuredWidth() + i30 + ((LinearLayout.LayoutParams) oooO0O2).leftMargin + ((LinearLayout.LayoutParams) oooO0O2).rightMargin + OooOo00(viewOooOo2));
                    }
                    boolean z12 = mode2 != 1073741824 && ((LinearLayout.LayoutParams) oooO0O2).height == -1;
                    int i31 = ((LinearLayout.LayoutParams) oooO0O2).topMargin + ((LinearLayout.LayoutParams) oooO0O2).bottomMargin;
                    int measuredHeight2 = viewOooOo2.getMeasuredHeight() + i31;
                    iMax9 = Math.max(iMax9, measuredHeight2);
                    if (!z12) {
                        i31 = measuredHeight2;
                    }
                    int iMax10 = Math.max(i27, i31);
                    if (z8) {
                        i5 = -1;
                        boolean z13 = ((LinearLayout.LayoutParams) oooO0O2).height == -1;
                        if (z11 && (baseline = viewOooOo2.getBaseline()) != i5) {
                            i6 = ((LinearLayout.LayoutParams) oooO0O2).gravity;
                            if (i6 < 0) {
                                i6 = this.OooOo0o;
                            }
                            int i32 = (((i6 & C2517o00oO00O.OooOOOO) >> 4) & (-2)) >> 1;
                            iArr2[i32] = Math.max(iArr2[i32], baseline);
                            iArr[i32] = Math.max(iArr[i32], measuredHeight2 - baseline);
                        }
                        z8 = z13;
                        i27 = iMax10;
                        f = f;
                    } else {
                        i5 = -1;
                    }
                    if (z11) {
                        i6 = ((LinearLayout.LayoutParams) oooO0O2).gravity;
                        if (i6 < 0) {
                            i6 = this.OooOo0o;
                        }
                        int i33 = (((i6 & C2517o00oO00O.OooOOOO) >> 4) & (-2)) >> 1;
                        iArr2[i33] = Math.max(iArr2[i33], baseline);
                        iArr[i33] = Math.max(iArr[i33], measuredHeight2 - baseline);
                    }
                    z8 = z13;
                    i27 = iMax10;
                    f = f;
                }
                i28++;
                i26 = i4;
                virtualChildCount = virtualChildCount;
            }
            i3 = virtualChildCount;
            this.OooOo += getPaddingLeft() + getPaddingRight();
            int i34 = iArr2[1];
            iMax8 = (i34 == -1 && iArr2[0] == -1 && iArr2[2] == -1 && iArr2[3] == -1) ? iMax9 : Math.max(iMax9, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(i34, iArr2[2]))) + Math.max(iArr[3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
            iMax = i27;
        } else {
            iMax = Math.max(i21, i22);
            if (z10 && mode != 1073741824) {
                for (int i35 = 0; i35 < virtualChildCount; i35++) {
                    View viewOooOo3 = OooOo0(i35);
                    if (viewOooOo3 != null && viewOooOo3.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((OooO0O0) viewOooOo3.getLayoutParams())).weight > 0.0f) {
                        viewOooOo3.measure(View.MeasureSpec.makeMeasureSpec(iMax3, 1073741824), View.MeasureSpec.makeMeasureSpec(viewOooOo3.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i3 = virtualChildCount;
            iCombineMeasuredStates = i23;
        }
        if (z8 || mode2 == 1073741824) {
            iMax = iMax8;
        }
        setMeasuredDimension(iResolveSizeAndState | ((-16777216) & iCombineMeasuredStates), View.resolveSizeAndState(Math.max(iMax + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, iCombineMeasuredStates << 16));
        if (z9) {
            OooOOO0(i3, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:132:0x02d3 A[PHI: r10
      0x02d3: PHI (r10v21 int) = (r10v19 int), (r10v22 int) binds: [B:136:0x02e4, B:130:0x02d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:152:0x0325  */
    public void OooOooO(int i, int i2) {
        int i3;
        int iCombineMeasuredStates;
        int iMax;
        int i4;
        int i5;
        int i6;
        boolean z;
        int i7;
        int iMax2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iMax3;
        int i14;
        View view;
        int iMax4;
        boolean z2;
        this.OooOo = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int i15 = this.OooOo00;
        boolean z3 = this.OooOoO;
        float f = 0.0f;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int iMax5 = 0;
        int i19 = 0;
        int iOooOOo = 0;
        boolean z4 = false;
        boolean z5 = true;
        boolean z6 = false;
        while (true) {
            int i20 = 8;
            int i21 = iMax5;
            if (iOooOOo >= virtualChildCount) {
                int i22 = i16;
                int i23 = i18;
                int i24 = i19;
                int i25 = mode2;
                int iMax6 = i17;
                int i26 = virtualChildCount;
                if (this.OooOo > 0) {
                    i3 = i26;
                    if (OooOo0O(i3)) {
                        this.OooOo += this.OooOooo;
                    }
                } else {
                    i3 = i26;
                }
                if (z3 && (i25 == Integer.MIN_VALUE || i25 == 0)) {
                    this.OooOo = 0;
                    int iOooOOo2 = 0;
                    while (iOooOOo2 < i3) {
                        View viewOooOo0 = OooOo0(iOooOOo2);
                        if (viewOooOo0 == null) {
                            iMax2 = this.OooOo + OooOoo(iOooOOo2);
                        } else {
                            if (viewOooOo0.getVisibility() == i20) {
                                iOooOOo2 += OooOOo(viewOooOo0, iOooOOo2);
                            } else {
                                OooO0O0 oooO0O0 = (OooO0O0) viewOooOo0.getLayoutParams();
                                int i27 = this.OooOo;
                                iMax2 = Math.max(i27, i27 + i23 + ((LinearLayout.LayoutParams) oooO0O0).topMargin + ((LinearLayout.LayoutParams) oooO0O0).bottomMargin + OooOo00(viewOooOo0));
                            }
                            iOooOOo2++;
                            i20 = 8;
                        }
                        this.OooOo = iMax2;
                        iOooOOo2++;
                        i20 = 8;
                    }
                }
                int paddingTop = this.OooOo + getPaddingTop() + getPaddingBottom();
                this.OooOo = paddingTop;
                int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, 0);
                int i28 = (16777215 & iResolveSizeAndState) - this.OooOo;
                if (z4 || (i28 != 0 && f > 0.0f)) {
                    float f2 = this.OooOoO0;
                    if (f2 > 0.0f) {
                        f = f2;
                    }
                    this.OooOo = 0;
                    int i29 = i28;
                    int i30 = i24;
                    iCombineMeasuredStates = i22;
                    int i31 = 0;
                    while (i31 < i3) {
                        View viewOooOo1 = OooOo0(i31);
                        if (viewOooOo1.getVisibility() == 8) {
                            i4 = i29;
                        } else {
                            OooO0O0 oooO0O1 = (OooO0O0) viewOooOo1.getLayoutParams();
                            float f3 = ((LinearLayout.LayoutParams) oooO0O1).weight;
                            if (f3 > 0.0f) {
                                int measuredHeight = (int) ((i29 * f3) / f);
                                float f4 = f - f3;
                                i4 = i29 - measuredHeight;
                                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + ((LinearLayout.LayoutParams) oooO0O1).leftMargin + ((LinearLayout.LayoutParams) oooO0O1).rightMargin, ((LinearLayout.LayoutParams) oooO0O1).width);
                                if (((LinearLayout.LayoutParams) oooO0O1).height == 0) {
                                    i7 = 1073741824;
                                    if (i25 == 1073741824) {
                                        if (measuredHeight <= 0) {
                                            measuredHeight = 0;
                                        }
                                    }
                                    viewOooOo1.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, i7));
                                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewOooOo1.getMeasuredState() & (-256));
                                    f = f4;
                                } else {
                                    i7 = 1073741824;
                                }
                                measuredHeight = viewOooOo1.getMeasuredHeight() + measuredHeight;
                                if (measuredHeight < 0) {
                                    measuredHeight = 0;
                                }
                                viewOooOo1.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, i7));
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewOooOo1.getMeasuredState() & (-256));
                                f = f4;
                            } else {
                                i4 = i29;
                            }
                            int i32 = ((LinearLayout.LayoutParams) oooO0O1).leftMargin + ((LinearLayout.LayoutParams) oooO0O1).rightMargin;
                            int measuredWidth = viewOooOo1.getMeasuredWidth() + i32;
                            iMax6 = Math.max(iMax6, measuredWidth);
                            float f5 = f;
                            if (mode != 1073741824) {
                                i5 = iCombineMeasuredStates;
                                i6 = -1;
                                if (((LinearLayout.LayoutParams) oooO0O1).width != -1) {
                                }
                                int iMax7 = Math.max(i30, i32);
                                if (z5 || ((LinearLayout.LayoutParams) oooO0O1).width != i6) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                int i33 = this.OooOo;
                                this.OooOo = Math.max(i33, viewOooOo1.getMeasuredHeight() + i33 + ((LinearLayout.LayoutParams) oooO0O1).topMargin + ((LinearLayout.LayoutParams) oooO0O1).bottomMargin + OooOo00(viewOooOo1));
                                z5 = z;
                                iCombineMeasuredStates = i5;
                                i30 = iMax7;
                                f = f5;
                            } else {
                                i5 = iCombineMeasuredStates;
                                i6 = -1;
                            }
                            i32 = measuredWidth;
                            int iMax8 = Math.max(i30, i32);
                            if (z5) {
                                z = false;
                            } else {
                                z = false;
                            }
                            int i34 = this.OooOo;
                            this.OooOo = Math.max(i34, viewOooOo1.getMeasuredHeight() + i34 + ((LinearLayout.LayoutParams) oooO0O1).topMargin + ((LinearLayout.LayoutParams) oooO0O1).bottomMargin + OooOo00(viewOooOo1));
                            z5 = z;
                            iCombineMeasuredStates = i5;
                            i30 = iMax8;
                            f = f5;
                        }
                        i31++;
                        i29 = i4;
                    }
                    this.OooOo += getPaddingTop() + getPaddingBottom();
                    iMax = i30;
                } else {
                    iMax = Math.max(i24, i21);
                    if (z3 && i25 != 1073741824) {
                        for (int i35 = 0; i35 < i3; i35++) {
                            View viewOooOo2 = OooOo0(i35);
                            if (viewOooOo2 != null && viewOooOo2.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((OooO0O0) viewOooOo2.getLayoutParams())).weight > 0.0f) {
                                viewOooOo2.measure(View.MeasureSpec.makeMeasureSpec(viewOooOo2.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i23, 1073741824));
                            }
                        }
                    }
                    iCombineMeasuredStates = i22;
                }
                if (z5 || mode == 1073741824) {
                    iMax = iMax6;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, iCombineMeasuredStates), iResolveSizeAndState);
                if (z6) {
                    OooOOO(i3, i2);
                    return;
                }
                return;
            }
            View viewOooOo3 = OooOo0(iOooOOo);
            if (viewOooOo3 == null) {
                this.OooOo += OooOoo(iOooOOo);
                i11 = mode2;
                iMax5 = i21;
                i13 = virtualChildCount;
            } else {
                int i36 = i16;
                if (viewOooOo3.getVisibility() == 8) {
                    iOooOOo += OooOOo(viewOooOo3, iOooOOo);
                    iMax5 = i21;
                    i16 = i36;
                    i13 = virtualChildCount;
                    i11 = mode2;
                } else {
                    if (OooOo0O(iOooOOo)) {
                        this.OooOo += this.OooOooo;
                    }
                    OooO0O0 oooO0O2 = (OooO0O0) viewOooOo3.getLayoutParams();
                    float f6 = ((LinearLayout.LayoutParams) oooO0O2).weight;
                    float f7 = f + f6;
                    if (mode2 == 1073741824 && ((LinearLayout.LayoutParams) oooO0O2).height == 0 && f6 > 0.0f) {
                        int i37 = this.OooOo;
                        this.OooOo = Math.max(i37, ((LinearLayout.LayoutParams) oooO0O2).topMargin + i37 + ((LinearLayout.LayoutParams) oooO0O2).bottomMargin);
                        iMax4 = i18;
                        view = viewOooOo3;
                        iMax3 = i19;
                        i9 = i36;
                        i10 = i17;
                        z4 = true;
                        i11 = mode2;
                        i12 = i21;
                        i13 = virtualChildCount;
                        i14 = iOooOOo;
                    } else {
                        int i38 = i17;
                        if (((LinearLayout.LayoutParams) oooO0O2).height != 0 || f6 <= 0.0f) {
                            i8 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) oooO0O2).height = -2;
                            i8 = 0;
                        }
                        i9 = i36;
                        int i39 = i8;
                        i10 = i38;
                        int i40 = i18;
                        i11 = mode2;
                        i12 = i21;
                        i13 = virtualChildCount;
                        iMax3 = i19;
                        i14 = iOooOOo;
                        OooOoOO(viewOooOo3, iOooOOo, i, 0, i2, f7 == 0.0f ? this.OooOo : 0);
                        if (i39 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) oooO0O2).height = i39;
                        }
                        int measuredHeight2 = viewOooOo3.getMeasuredHeight();
                        int i41 = this.OooOo;
                        view = viewOooOo3;
                        this.OooOo = Math.max(i41, i41 + measuredHeight2 + ((LinearLayout.LayoutParams) oooO0O2).topMargin + ((LinearLayout.LayoutParams) oooO0O2).bottomMargin + OooOo00(view));
                        iMax4 = z3 ? Math.max(measuredHeight2, i40) : i40;
                    }
                    if (i15 >= 0 && i15 == i14 + 1) {
                        this.OooOo0 = this.OooOo;
                    }
                    if (i14 < i15 && ((LinearLayout.LayoutParams) oooO0O2).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    if (mode == 1073741824 || ((LinearLayout.LayoutParams) oooO0O2).width != -1) {
                        z2 = false;
                    } else {
                        z2 = true;
                        z6 = true;
                    }
                    int i42 = ((LinearLayout.LayoutParams) oooO0O2).leftMargin + ((LinearLayout.LayoutParams) oooO0O2).rightMargin;
                    int measuredWidth2 = view.getMeasuredWidth() + i42;
                    int iMax9 = Math.max(i10, measuredWidth2);
                    int iCombineMeasuredStates2 = View.combineMeasuredStates(i9, view.getMeasuredState());
                    z5 = z5 && ((LinearLayout.LayoutParams) oooO0O2).width == -1;
                    if (((LinearLayout.LayoutParams) oooO0O2).weight > 0.0f) {
                        if (!z2) {
                            i42 = measuredWidth2;
                        }
                        iMax5 = Math.max(i12, i42);
                    } else {
                        if (!z2) {
                            i42 = measuredWidth2;
                        }
                        iMax3 = Math.max(iMax3, i42);
                        iMax5 = i12;
                    }
                    int iOooOOo3 = OooOOo(view, i14) + i14;
                    i18 = iMax4;
                    i17 = iMax9;
                    f = f7;
                    i19 = iMax3;
                    iOooOOo = iOooOOo3;
                    i16 = iCombineMeasuredStates2;
                }
            }
            iOooOOo++;
            virtualChildCount = i13;
            mode2 = i11;
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof OooO0O0;
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.OooOo00 < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.OooOo00;
        if (childCount <= i2) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i2);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.OooOo00 == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.OooOo0;
        if (this.OooOo0O == 1 && (i = this.OooOo0o & C2517o00oO00O.OooOOOO) != 48) {
            if (i == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.OooOo) / 2;
            } else if (i == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.OooOo;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((OooO0O0) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.OooOo00;
    }

    public Drawable getDividerDrawable() {
        return this.OooOoo;
    }

    public int getDividerPadding() {
        return this.Oooo00O;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int getDividerWidth() {
        return this.OooOooO;
    }

    @InterfaceC4361oo0oo
    public int getGravity() {
        return this.OooOo0o;
    }

    public int getOrientation() {
        return this.OooOo0O;
    }

    public int getShowDividers() {
        return this.Oooo000;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.OooOoO0;
    }

    @Override // android.view.View
    public void onDraw(@InterfaceC1485da Canvas canvas) {
        if (this.OooOoo == null) {
            return;
        }
        if (this.OooOo0O == 1) {
            OooOO0(canvas);
        } else {
            OooO(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(OoooO0O);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(OoooO0O);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.OooOo0O == 1) {
            OooOoO(i, i2, i3, i4);
        } else {
            OooOoO0(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.OooOo0O == 1) {
            OooOooO(i, i2);
        } else {
            OooOoo0(i, i2);
        }
    }

    public void setBaselineAligned(boolean z) {
        this.OooOOoo = z;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i >= 0 && i < getChildCount()) {
            this.OooOo00 = i;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + C5333v7.OooO0Oo);
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.OooOoo) {
            return;
        }
        this.OooOoo = drawable;
        if (drawable != null) {
            this.OooOooO = drawable.getIntrinsicWidth();
            this.OooOooo = drawable.getIntrinsicHeight();
        } else {
            this.OooOooO = 0;
            this.OooOooo = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i) {
        this.Oooo00O = i;
    }

    public void setGravity(@InterfaceC4361oo0oo int i) {
        if (this.OooOo0o != i) {
            if ((8388615 & i) == 0) {
                i |= C4373oo0oo0oo.OooO0O0;
            }
            if ((i & C2517o00oO00O.OooOOOO) == 0) {
                i |= 48;
            }
            this.OooOo0o = i;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & C4373oo0oo0oo.OooO0Oo;
        int i3 = this.OooOo0o;
        if ((8388615 & i3) != i2) {
            this.OooOo0o = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z) {
        this.OooOoO = z;
    }

    public void setOrientation(int i) {
        if (this.OooOo0O != i) {
            this.OooOo0O = i;
            requestLayout();
        }
    }

    public void setShowDividers(int i) {
        if (i != this.Oooo000) {
            requestLayout();
        }
        this.Oooo000 = i;
    }

    public void setVerticalGravity(int i) {
        int i2 = i & C2517o00oO00O.OooOOOO;
        int i3 = this.OooOo0o;
        if ((i3 & C2517o00oO00O.OooOOOO) != i2) {
            this.OooOo0o = i2 | (i3 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f) {
        this.OooOoO0 = Math.max(0.0f, f);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public C0197OooO0Oo(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C0197OooO0Oo(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOOoo = true;
        this.OooOo00 = -1;
        this.OooOo0 = 0;
        this.OooOo0o = 8388659;
        Sz szOooo00O = Sz.Oooo00O(context, attributeSet, C5554yj.OooOOO0.o00OOooo, i, 0);
        C1864jG.o0OoO0o(this, context, C5554yj.OooOOO0.o00OOooo, attributeSet, szOooo00O.OooOoo0(), i, 0);
        int iOooOOOO = szOooo00O.OooOOOO(C5554yj.OooOOO0.o00Oo000, -1);
        if (iOooOOOO >= 0) {
            setOrientation(iOooOOOO);
        }
        int iOooOOOO2 = szOooo00O.OooOOOO(C5554yj.OooOOO0.o00OoOoO, -1);
        if (iOooOOOO2 >= 0) {
            setGravity(iOooOOOO2);
        }
        boolean zOooO00o = szOooo00O.OooO00o(C5554yj.OooOOO0.o00Oo00, true);
        if (!zOooO00o) {
            setBaselineAligned(zOooO00o);
        }
        this.OooOoO0 = szOooo00O.OooOO0(C5554yj.OooOOO0.o00Oo0O0, -1.0f);
        this.OooOo00 = szOooo00O.OooOOOO(C5554yj.OooOOO0.o00Oo00o, -1);
        this.OooOoO = szOooo00O.OooO00o(C5554yj.OooOOO0.o00Oo0o0, false);
        setDividerDrawable(szOooo00O.OooO0oo(C5554yj.OooOOO0.o00Oo0O));
        this.Oooo000 = szOooo00O.OooOOOO(C5554yj.OooOOO0.o00Oo0o, 0);
        this.Oooo00O = szOooo00O.OooO0oO(C5554yj.OooOOO0.o00Oo0Oo, 0);
        szOooo00O.Oooo0();
    }
}
