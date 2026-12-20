package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.oo0ooO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4375oo0ooO0 extends androidx.constraintlayout.widget.OooOOOO {
    public static final String OoooOoO = "Grid";
    public static final int OoooOoo = 1;
    public static final int Ooooo00 = 0;
    public static final boolean Ooooo0o = false;
    public final int OooOooo;
    public String Oooo;
    public int Oooo0;
    public final int Oooo000;
    public View[] Oooo00O;
    public ConstraintLayout Oooo00o;
    public int Oooo0O0;
    public int Oooo0OO;
    public String Oooo0o;
    public int Oooo0o0;
    public String Oooo0oO;
    public String Oooo0oo;
    public int OoooO;
    public float OoooO0;
    public float OoooO00;
    public int OoooO0O;
    public boolean OoooOO0;
    public boolean[][] OoooOOO;
    public Set<Integer> OoooOOo;
    public int[] OoooOo0;
    public boolean o000oOoO;

    public C4375oo0ooO0(Context context) {
        super(context);
        this.OooOooo = 50;
        this.Oooo000 = 50;
        this.OoooO = 0;
        this.OoooOOo = new HashSet();
    }

    private int getNextPosition() {
        boolean z = false;
        int i = 0;
        while (!z) {
            i = this.OoooO;
            if (i >= this.Oooo0 * this.Oooo0OO) {
                return -1;
            }
            int iOoooO = OoooO(i);
            int iOoooO0O = OoooO0O(this.OoooO);
            boolean[] zArr = this.OoooOOO[iOoooO];
            if (zArr[iOoooO0O]) {
                zArr[iOoooO0O] = false;
                z = true;
            }
            this.OoooO++;
        }
        return i;
    }

    @Override // androidx.constraintlayout.widget.OooOOOO, androidx.constraintlayout.widget.OooO0OO
    public void OooOoO(AttributeSet attributeSet) {
        super.OooOoO(attributeSet);
        this.OooOo0o = true;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOO0O0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOO0oo) {
                    this.Oooo0O0 = typedArrayObtainStyledAttributes.getInteger(index, 0);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOO0OO) {
                    this.Oooo0o0 = typedArrayObtainStyledAttributes.getInteger(index, 0);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOO00) {
                    this.Oooo0o = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOOoO) {
                    this.Oooo0oO = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOO0oO) {
                    this.Oooo0oo = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOO0O) {
                    this.Oooo = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOO0o0) {
                    this.OoooO0O = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOO0Oo) {
                    this.OoooO00 = typedArrayObtainStyledAttributes.getDimension(index, 0.0f);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOO) {
                    this.OoooO0 = typedArrayObtainStyledAttributes.getDimension(index, 0.0f);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOO0o) {
                    this.OoooOO0 = typedArrayObtainStyledAttributes.getBoolean(index, false);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOO0) {
                    this.o000oOoO = typedArrayObtainStyledAttributes.getBoolean(index, false);
                }
            }
            Oooooo0();
            OoooOOO();
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void Oooo(View view) {
        ConstraintLayout.OooO0O0 oooO0O0Ooooo00 = Ooooo00(view);
        oooO0O0Ooooo00.Oooo0o = -1.0f;
        oooO0O0Ooooo00.OooOO0 = -1;
        oooO0O0Ooooo00.OooO = -1;
        oooO0O0Ooooo00.OooOO0O = -1;
        oooO0O0Ooooo00.OooOO0o = -1;
        ((ViewGroup.MarginLayoutParams) oooO0O0Ooooo00).topMargin = -1;
        view.setLayoutParams(oooO0O0Ooooo00);
    }

    public final boolean Oooo0o() {
        View[] viewArrOooOo = OooOo(this.Oooo00o);
        for (int i = 0; i < this.OooOo00; i++) {
            if (!this.OoooOOo.contains(Integer.valueOf(this.OooOOoo[i]))) {
                int nextPosition = getNextPosition();
                int iOoooO = OoooO(nextPosition);
                int iOoooO0O = OoooO0O(nextPosition);
                if (nextPosition == -1) {
                    return false;
                }
                OoooO00(viewArrOooOo[i], iOoooO, iOoooO0O, 1, 1);
            }
        }
        return true;
    }

    public final void Oooo0oO() {
        int iMax = Math.max(this.Oooo0, this.Oooo0OO);
        View[] viewArr = this.Oooo00O;
        int i = 0;
        if (viewArr == null) {
            this.Oooo00O = new View[iMax];
            int i2 = 0;
            while (true) {
                View[] viewArr2 = this.Oooo00O;
                if (i2 >= viewArr2.length) {
                    break;
                }
                viewArr2[i2] = OoooOoo();
                i2++;
            }
        } else if (iMax != viewArr.length) {
            View[] viewArr3 = new View[iMax];
            for (int i3 = 0; i3 < iMax; i3++) {
                View[] viewArr4 = this.Oooo00O;
                if (i3 < viewArr4.length) {
                    viewArr3[i3] = viewArr4[i3];
                } else {
                    viewArr3[i3] = OoooOoo();
                }
            }
            int i4 = iMax;
            while (true) {
                View[] viewArr5 = this.Oooo00O;
                if (i4 >= viewArr5.length) {
                    break;
                }
                this.Oooo00o.removeView(viewArr5[i4]);
                i4++;
            }
            this.Oooo00O = viewArr3;
        }
        this.OoooOo0 = new int[iMax];
        while (true) {
            View[] viewArr6 = this.Oooo00O;
            if (i >= viewArr6.length) {
                OooooOo();
                OooooOO();
                return;
            } else {
                this.OoooOo0[i] = viewArr6[i].getId();
                i++;
            }
        }
    }

    public final void Oooo0oo(View view) {
        ConstraintLayout.OooO0O0 oooO0O0Ooooo00 = Ooooo00(view);
        oooO0O0Ooooo00.Oooo0o0 = -1.0f;
        oooO0O0Ooooo00.OooO0o = -1;
        oooO0O0Ooooo00.OooO0o0 = -1;
        oooO0O0Ooooo00.OooO0oO = -1;
        oooO0O0Ooooo00.OooO0oo = -1;
        ((ViewGroup.MarginLayoutParams) oooO0O0Ooooo00).leftMargin = -1;
        view.setLayoutParams(oooO0O0Ooooo00);
    }

    public final int OoooO(int i) {
        return this.OoooO0O == 1 ? i % this.Oooo0 : i / this.Oooo0OO;
    }

    public final boolean OoooO0(boolean z) {
        int[][] iArrOoooo0o;
        int[][] iArrOoooo0o2;
        if (this.Oooo00o == null || this.Oooo0 < 1 || this.Oooo0OO < 1) {
            return false;
        }
        if (z) {
            for (int i = 0; i < this.OoooOOO.length; i++) {
                int i2 = 0;
                while (true) {
                    boolean[][] zArr = this.OoooOOO;
                    if (i2 < zArr[0].length) {
                        zArr[i][i2] = true;
                        i2++;
                    }
                }
            }
            this.OoooOOo.clear();
        }
        this.OoooO = 0;
        Oooo0oO();
        String str = this.Oooo0oO;
        boolean zOoooOO0 = (str == null || str.trim().isEmpty() || (iArrOoooo0o2 = Ooooo0o(this.Oooo0oO)) == null) ? true : OoooOO0(iArrOoooo0o2) & true;
        String str2 = this.Oooo0o;
        if (str2 != null && !str2.trim().isEmpty() && (iArrOoooo0o = Ooooo0o(this.Oooo0o)) != null) {
            zOoooOO0 &= o000oOoO(this.OooOOoo, iArrOoooo0o);
        }
        return (zOoooOO0 && Oooo0o()) || !this.OoooOO0;
    }

    public final void OoooO00(View view, int i, int i2, int i3, int i4) {
        ConstraintLayout.OooO0O0 oooO0O0Ooooo00 = Ooooo00(view);
        int[] iArr = this.OoooOo0;
        oooO0O0Ooooo00.OooO0o0 = iArr[i2];
        oooO0O0Ooooo00.OooO = iArr[i];
        oooO0O0Ooooo00.OooO0oo = iArr[(i2 + i4) - 1];
        oooO0O0Ooooo00.OooOO0o = iArr[(i + i3) - 1];
        view.setLayoutParams(oooO0O0Ooooo00);
    }

    public final int OoooO0O(int i) {
        return this.OoooO0O == 1 ? i / this.Oooo0 : i % this.Oooo0OO;
    }

    public final boolean OoooOO0(int[][] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            int iOoooO = OoooO(iArr[i][0]);
            int iOoooO0O = OoooO0O(iArr[i][0]);
            int[] iArr2 = iArr[i];
            if (!OoooOOo(iOoooO, iOoooO0O, iArr2[1], iArr2[2])) {
                return false;
            }
        }
        return true;
    }

    public final void OoooOOO() {
        boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, this.Oooo0, this.Oooo0OO);
        this.OoooOOO = zArr;
        for (boolean[] zArr2 : zArr) {
            Arrays.fill(zArr2, true);
        }
    }

    public final boolean OoooOOo(int i, int i2, int i3, int i4) {
        for (int i5 = i; i5 < i + i3; i5++) {
            for (int i6 = i2; i6 < i2 + i4; i6++) {
                boolean[][] zArr = this.OoooOOO;
                if (i5 < zArr.length && i6 < zArr[0].length) {
                    boolean[] zArr2 = zArr[i5];
                    if (zArr2[i6]) {
                        zArr2[i6] = false;
                    }
                }
                return false;
            }
        }
        return true;
    }

    public final boolean OoooOo0(CharSequence charSequence) {
        return true;
    }

    public final boolean OoooOoO(String str) {
        return true;
    }

    public final View OoooOoo() {
        View view = new View(getContext());
        view.setId(View.generateViewId());
        view.setVisibility(4);
        this.Oooo00o.addView(view, new ConstraintLayout.OooO0O0(0, 0));
        return view;
    }

    public final ConstraintLayout.OooO0O0 Ooooo00(View view) {
        return (ConstraintLayout.OooO0O0) view.getLayoutParams();
    }

    public final int[][] Ooooo0o(String str) {
        if (!OoooOo0(str)) {
            return null;
        }
        String[] strArrSplit = str.split(",");
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, strArrSplit.length, 3);
        for (int i = 0; i < strArrSplit.length; i++) {
            String[] strArrSplit2 = strArrSplit[i].trim().split(":");
            String[] strArrSplit3 = strArrSplit2[1].split("x");
            iArr[i][0] = Integer.parseInt(strArrSplit2[0]);
            iArr[i][1] = Integer.parseInt(strArrSplit3[0]);
            iArr[i][2] = Integer.parseInt(strArrSplit3[1]);
        }
        return iArr;
    }

    public final float[] OooooO0(int i, String str) {
        float[] fArr = null;
        if (str != null && !str.trim().isEmpty()) {
            String[] strArrSplit = str.split(",");
            if (strArrSplit.length != i) {
                return null;
            }
            fArr = new float[i];
            for (int i2 = 0; i2 < i; i2++) {
                fArr[i2] = Float.parseFloat(strArrSplit[i2].trim());
            }
        }
        return fArr;
    }

    public final void OooooOO() {
        int i;
        int id = getId();
        int iMax = Math.max(this.Oooo0, this.Oooo0OO);
        float[] fArrOooooO0 = OooooO0(this.Oooo0OO, this.Oooo);
        int i2 = 0;
        ConstraintLayout.OooO0O0 oooO0O0Ooooo00 = Ooooo00(this.Oooo00O[0]);
        if (this.Oooo0OO == 1) {
            Oooo0oo(this.Oooo00O[0]);
            oooO0O0Ooooo00.OooO0o0 = id;
            oooO0O0Ooooo00.OooO0oo = id;
            this.Oooo00O[0].setLayoutParams(oooO0O0Ooooo00);
            return;
        }
        while (true) {
            i = this.Oooo0OO;
            if (i2 >= i) {
                break;
            }
            ConstraintLayout.OooO0O0 oooO0O0Ooooo01 = Ooooo00(this.Oooo00O[i2]);
            Oooo0oo(this.Oooo00O[i2]);
            if (fArrOooooO0 != null) {
                oooO0O0Ooooo01.Oooo0o0 = fArrOooooO0[i2];
            }
            if (i2 > 0) {
                oooO0O0Ooooo01.OooO0o = this.OoooOo0[i2 - 1];
            } else {
                oooO0O0Ooooo01.OooO0o0 = id;
            }
            if (i2 < this.Oooo0OO - 1) {
                oooO0O0Ooooo01.OooO0oO = this.OoooOo0[i2 + 1];
            } else {
                oooO0O0Ooooo01.OooO0oo = id;
            }
            if (i2 > 0) {
                ((ViewGroup.MarginLayoutParams) oooO0O0Ooooo01).leftMargin = (int) this.OoooO00;
            }
            this.Oooo00O[i2].setLayoutParams(oooO0O0Ooooo01);
            i2++;
        }
        while (i < iMax) {
            ConstraintLayout.OooO0O0 oooO0O0Ooooo02 = Ooooo00(this.Oooo00O[i]);
            Oooo0oo(this.Oooo00O[i]);
            oooO0O0Ooooo02.OooO0o0 = id;
            oooO0O0Ooooo02.OooO0oo = id;
            this.Oooo00O[i].setLayoutParams(oooO0O0Ooooo02);
            i++;
        }
    }

    public final void OooooOo() {
        int i;
        int id = getId();
        int iMax = Math.max(this.Oooo0, this.Oooo0OO);
        float[] fArrOooooO0 = OooooO0(this.Oooo0, this.Oooo0oo);
        int i2 = 0;
        if (this.Oooo0 == 1) {
            ConstraintLayout.OooO0O0 oooO0O0Ooooo00 = Ooooo00(this.Oooo00O[0]);
            Oooo(this.Oooo00O[0]);
            oooO0O0Ooooo00.OooO = id;
            oooO0O0Ooooo00.OooOO0o = id;
            this.Oooo00O[0].setLayoutParams(oooO0O0Ooooo00);
            return;
        }
        while (true) {
            i = this.Oooo0;
            if (i2 >= i) {
                break;
            }
            ConstraintLayout.OooO0O0 oooO0O0Ooooo01 = Ooooo00(this.Oooo00O[i2]);
            Oooo(this.Oooo00O[i2]);
            if (fArrOooooO0 != null) {
                oooO0O0Ooooo01.Oooo0o = fArrOooooO0[i2];
            }
            if (i2 > 0) {
                oooO0O0Ooooo01.OooOO0 = this.OoooOo0[i2 - 1];
            } else {
                oooO0O0Ooooo01.OooO = id;
            }
            if (i2 < this.Oooo0 - 1) {
                oooO0O0Ooooo01.OooOO0O = this.OoooOo0[i2 + 1];
            } else {
                oooO0O0Ooooo01.OooOO0o = id;
            }
            if (i2 > 0) {
                ((ViewGroup.MarginLayoutParams) oooO0O0Ooooo01).topMargin = (int) this.OoooO00;
            }
            this.Oooo00O[i2].setLayoutParams(oooO0O0Ooooo01);
            i2++;
        }
        while (i < iMax) {
            ConstraintLayout.OooO0O0 oooO0O0Ooooo02 = Ooooo00(this.Oooo00O[i]);
            Oooo(this.Oooo00O[i]);
            oooO0O0Ooooo02.OooO = id;
            oooO0O0Ooooo02.OooOO0o = id;
            this.Oooo00O[i].setLayoutParams(oooO0O0Ooooo02);
            i++;
        }
    }

    public final void Oooooo0() {
        int i;
        int iSqrt = this.Oooo0O0;
        if (iSqrt == 0 || (i = this.Oooo0o0) == 0) {
            int i2 = this.Oooo0o0;
            if (i2 > 0) {
                this.Oooo0OO = i2;
                this.Oooo0 = ((this.OooOo00 + i2) - 1) / i2;
                return;
            } else {
                if (iSqrt <= 0) {
                    iSqrt = (int) (Math.sqrt(this.OooOo00) + 1.5d);
                }
                this.Oooo0 = iSqrt;
                i = ((this.OooOo00 + iSqrt) - 1) / iSqrt;
            }
        } else {
            this.Oooo0 = iSqrt;
        }
        this.Oooo0OO = i;
    }

    public String getColumnWeights() {
        return this.Oooo;
    }

    public int getColumns() {
        return this.Oooo0o0;
    }

    public float getHorizontalGaps() {
        return this.OoooO00;
    }

    public int getOrientation() {
        return this.OoooO0O;
    }

    public String getRowWeights() {
        return this.Oooo0oo;
    }

    public int getRows() {
        return this.Oooo0O0;
    }

    public String getSkips() {
        return this.Oooo0oO;
    }

    public String getSpans() {
        return this.Oooo0o;
    }

    public float getVerticalGaps() {
        return this.OoooO0;
    }

    public final boolean o000oOoO(int[] iArr, int[][] iArr2) {
        View[] viewArrOooOo = OooOo(this.Oooo00o);
        for (int i = 0; i < iArr2.length; i++) {
            int iOoooO = OoooO(iArr2[i][0]);
            int iOoooO0O = OoooO0O(iArr2[i][0]);
            int[] iArr3 = iArr2[i];
            if (!OoooOOo(iOoooO, iOoooO0O, iArr3[1], iArr3[2])) {
                return false;
            }
            View view = viewArrOooOo[i];
            int[] iArr4 = iArr2[i];
            OoooO00(view, iOoooO, iOoooO0O, iArr4[1], iArr4[2]);
            this.OoooOOo.add(Integer.valueOf(iArr[i]));
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.OooOOOO, androidx.constraintlayout.widget.OooO0OO, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Oooo00o = (ConstraintLayout) getParent();
        OoooO0(false);
    }

    @Override // androidx.constraintlayout.widget.OooO0OO, android.view.View
    public void onDraw(@InterfaceC1485da Canvas canvas) {
        super.onDraw(canvas);
        if (isInEditMode()) {
            Paint paint = new Paint();
            paint.setColor(-65536);
            paint.setStyle(Paint.Style.STROKE);
            int top = getTop();
            int left = getLeft();
            int bottom = getBottom();
            int right = getRight();
            View[] viewArr = this.Oooo00O;
            int length = viewArr.length;
            int i = 0;
            while (i < length) {
                View view = viewArr[i];
                int left2 = view.getLeft() - left;
                int top2 = view.getTop() - top;
                int right2 = view.getRight() - left;
                int bottom2 = view.getBottom() - top;
                canvas.drawRect(left2, 0.0f, right2, bottom - top, paint);
                canvas.drawRect(0.0f, top2, right - left, bottom2, paint);
                i++;
                top = top;
            }
        }
    }

    public void setColumnWeights(String str) {
        if (OoooOoO(str)) {
            String str2 = this.Oooo;
            if (str2 == null || !str2.equals(str)) {
                this.Oooo = str;
                OoooO0(true);
                invalidate();
            }
        }
    }

    public void setColumns(int i) {
        if (i <= 50 && this.Oooo0o0 != i) {
            this.Oooo0o0 = i;
            Oooooo0();
            OoooOOO();
            OoooO0(false);
            invalidate();
        }
    }

    public void setHorizontalGaps(float f) {
        if (f >= 0.0f && this.OoooO00 != f) {
            this.OoooO00 = f;
            OoooO0(true);
            invalidate();
        }
    }

    public void setOrientation(int i) {
        if ((i == 0 || i == 1) && this.OoooO0O != i) {
            this.OoooO0O = i;
            OoooO0(true);
            invalidate();
        }
    }

    public void setRowWeights(String str) {
        if (OoooOoO(str)) {
            String str2 = this.Oooo0oo;
            if (str2 == null || !str2.equals(str)) {
                this.Oooo0oo = str;
                OoooO0(true);
                invalidate();
            }
        }
    }

    public void setRows(int i) {
        if (i <= 50 && this.Oooo0O0 != i) {
            this.Oooo0O0 = i;
            Oooooo0();
            OoooOOO();
            OoooO0(false);
            invalidate();
        }
    }

    public void setSkips(String str) {
        if (OoooOo0(str)) {
            String str2 = this.Oooo0oO;
            if (str2 == null || !str2.equals(str)) {
                this.Oooo0oO = str;
                OoooO0(true);
                invalidate();
            }
        }
    }

    public void setSpans(CharSequence charSequence) {
        if (OoooOo0(charSequence)) {
            String str = this.Oooo0o;
            if (str == null || !str.contentEquals(charSequence)) {
                this.Oooo0o = charSequence.toString();
                OoooO0(true);
                invalidate();
            }
        }
    }

    public void setVerticalGaps(float f) {
        if (f >= 0.0f && this.OoooO0 != f) {
            this.OoooO0 = f;
            OoooO0(true);
            invalidate();
        }
    }

    public C4375oo0ooO0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOooo = 50;
        this.Oooo000 = 50;
        this.OoooO = 0;
        this.OoooOOo = new HashSet();
    }

    public C4375oo0ooO0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOooo = 50;
        this.Oooo000 = 50;
        this.OoooO = 0;
        this.OoooOOo = new HashSet();
    }
}
