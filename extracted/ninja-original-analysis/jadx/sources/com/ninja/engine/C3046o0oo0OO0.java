package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.o0oo0OO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3046o0oo0OO0 extends androidx.constraintlayout.widget.OooOOOO {
    public static int Oooo = 0;
    public static final String Oooo0oo = "CircularFlow";
    public static float OoooO00;
    public ConstraintLayout OooOooo;
    public int Oooo0;
    public int Oooo000;
    public float[] Oooo00O;
    public int[] Oooo00o;
    public int Oooo0O0;
    public String Oooo0OO;
    public Float Oooo0o;
    public String Oooo0o0;
    public Integer Oooo0oO;

    public C3046o0oo0OO0(Context context) {
        super(context);
    }

    public static int[] OoooO(int[] iArr, int i) {
        int[] iArr2 = new int[iArr.length - 1];
        int i2 = 0;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            if (i3 != i) {
                iArr2[i2] = iArr[i3];
                i2++;
            }
        }
        return iArr2;
    }

    public static float[] OoooO0O(float[] fArr, int i) {
        float[] fArr2 = new float[fArr.length - 1];
        int i2 = 0;
        for (int i3 = 0; i3 < fArr.length; i3++) {
            if (i3 != i) {
                fArr2[i2] = fArr[i3];
                i2++;
            }
        }
        return fArr2;
    }

    private void setAngles(String str) {
        if (str == null) {
            return;
        }
        int i = 0;
        this.Oooo0O0 = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                Oooo0o(str.substring(i).trim());
                return;
            } else {
                Oooo0o(str.substring(i, iIndexOf).trim());
                i = iIndexOf + 1;
            }
        }
    }

    private void setRadius(String str) {
        if (str == null) {
            return;
        }
        int i = 0;
        this.Oooo0 = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                Oooo0oO(str.substring(i).trim());
                return;
            } else {
                Oooo0oO(str.substring(i, iIndexOf).trim());
                i = iIndexOf + 1;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.OooOOOO, androidx.constraintlayout.widget.OooO0OO
    public void OooOoO(AttributeSet attributeSet) {
        super.OooOoO(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.OooOO0O.OooO0OO.o000OOO);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o000ooo0) {
                    this.Oooo000 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o000oo) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.Oooo0OO = string;
                    setAngles(string);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o000ooOO) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.Oooo0o0 = string2;
                    setRadius(string2);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o000ooO0) {
                    Float fValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, OoooO00));
                    this.Oooo0o = fValueOf;
                    setDefaultAngle(fValueOf.floatValue());
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o000ooO) {
                    Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, Oooo));
                    this.Oooo0oO = numValueOf;
                    setDefaultRadius(numValueOf.intValue());
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.OooO0OO
    public int OooOoo(View view) {
        int iOooOoo = super.OooOoo(view);
        if (iOooOoo == -1) {
            return iOooOoo;
        }
        androidx.constraintlayout.widget.OooO0o oooO0o = new androidx.constraintlayout.widget.OooO0o();
        oooO0o.Oooo00o(this.OooOooo);
        oooO0o.Oooo000(view.getId(), 8);
        oooO0o.OooOOo(this.OooOooo);
        float[] fArr = this.Oooo00O;
        if (iOooOoo < fArr.length) {
            this.Oooo00O = OoooO0(fArr, iOooOoo);
            this.Oooo0O0--;
        }
        int[] iArr = this.Oooo00o;
        if (iOooOoo < iArr.length) {
            this.Oooo00o = OoooOO0(iArr, iOooOoo);
            this.Oooo0--;
        }
        Oooo();
        return iOooOoo;
    }

    public final void Oooo() {
        this.OooOooo = (ConstraintLayout) getParent();
        for (int i = 0; i < this.OooOo00; i++) {
            View viewOooOo0o = this.OooOooo.OooOo0o(this.OooOOoo[i]);
            if (viewOooOo0o != null) {
                int i2 = Oooo;
                float f = OoooO00;
                int[] iArr = this.Oooo00o;
                if (iArr == null || i >= iArr.length) {
                    Integer num = this.Oooo0oO;
                    if (num == null || num.intValue() == -1) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Added radius to view with id: ");
                        sb.append(this.OooOoOO.get(Integer.valueOf(viewOooOo0o.getId())));
                    } else {
                        this.Oooo0++;
                        if (this.Oooo00o == null) {
                            this.Oooo00o = new int[1];
                        }
                        int[] radius = getRadius();
                        this.Oooo00o = radius;
                        radius[this.Oooo0 - 1] = i2;
                    }
                } else {
                    i2 = iArr[i];
                }
                float[] fArr = this.Oooo00O;
                if (fArr == null || i >= fArr.length) {
                    Float f2 = this.Oooo0o;
                    if (f2 == null || f2.floatValue() == -1.0f) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Added angle to view with id: ");
                        sb2.append(this.OooOoOO.get(Integer.valueOf(viewOooOo0o.getId())));
                    } else {
                        this.Oooo0O0++;
                        if (this.Oooo00O == null) {
                            this.Oooo00O = new float[1];
                        }
                        float[] angles = getAngles();
                        this.Oooo00O = angles;
                        angles[this.Oooo0O0 - 1] = f;
                    }
                } else {
                    f = fArr[i];
                }
                ConstraintLayout.OooO0O0 oooO0O0 = (ConstraintLayout.OooO0O0) viewOooOo0o.getLayoutParams();
                oooO0O0.OooOOo = f;
                oooO0O0.OooOOOo = this.Oooo000;
                oooO0O0.OooOOo0 = i2;
                viewOooOo0o.setLayoutParams(oooO0O0);
            }
        }
        OooOOo0();
    }

    public final void Oooo0o(String str) {
        float[] fArr;
        if (str == null || str.length() == 0 || this.OooOo0 == null || (fArr = this.Oooo00O) == null) {
            return;
        }
        if (this.Oooo0O0 + 1 > fArr.length) {
            this.Oooo00O = Arrays.copyOf(fArr, fArr.length + 1);
        }
        this.Oooo00O[this.Oooo0O0] = Integer.parseInt(str);
        this.Oooo0O0++;
    }

    public final void Oooo0oO(String str) {
        int[] iArr;
        if (str == null || str.length() == 0 || this.OooOo0 == null || (iArr = this.Oooo00o) == null) {
            return;
        }
        if (this.Oooo0 + 1 > iArr.length) {
            this.Oooo00o = Arrays.copyOf(iArr, iArr.length + 1);
        }
        this.Oooo00o[this.Oooo0] = (int) (Integer.parseInt(str) * this.OooOo0.getResources().getDisplayMetrics().density);
        this.Oooo0++;
    }

    public void Oooo0oo(View view, int i, float f) {
        if (OooOo00(view.getId())) {
            return;
        }
        OooOOOO(view);
        this.Oooo0O0++;
        float[] angles = getAngles();
        this.Oooo00O = angles;
        angles[this.Oooo0O0 - 1] = f;
        this.Oooo0++;
        int[] radius = getRadius();
        this.Oooo00o = radius;
        radius[this.Oooo0 - 1] = (int) (i * this.OooOo0.getResources().getDisplayMetrics().density);
        Oooo();
    }

    public final float[] OoooO0(float[] fArr, int i) {
        return (fArr == null || i < 0 || i >= this.Oooo0O0) ? fArr : OoooO0O(fArr, i);
    }

    public boolean OoooO00(View view) {
        return OooOo00(view.getId()) && OooOoO0(view.getId()) != -1;
    }

    public final int[] OoooOO0(int[] iArr, int i) {
        return (iArr == null || i < 0 || i >= this.Oooo0) ? iArr : OoooO(iArr, i);
    }

    public void OoooOOO(View view, int i) {
        if (!OoooO00(view)) {
            StringBuilder sb = new StringBuilder();
            sb.append("It was not possible to update radius to view with id: ");
            sb.append(view.getId());
            return;
        }
        int iOooOoO0 = OooOoO0(view.getId());
        if (iOooOoO0 > this.Oooo00o.length) {
            return;
        }
        int[] radius = getRadius();
        this.Oooo00o = radius;
        radius[iOooOoO0] = (int) (i * this.OooOo0.getResources().getDisplayMetrics().density);
        Oooo();
    }

    public void OoooOOo(View view, int i, float f) {
        if (!OoooO00(view)) {
            StringBuilder sb = new StringBuilder();
            sb.append("It was not possible to update radius and angle to view with id: ");
            sb.append(view.getId());
            return;
        }
        int iOooOoO0 = OooOoO0(view.getId());
        if (getAngles().length > iOooOoO0) {
            float[] angles = getAngles();
            this.Oooo00O = angles;
            angles[iOooOoO0] = f;
        }
        if (getRadius().length > iOooOoO0) {
            int[] radius = getRadius();
            this.Oooo00o = radius;
            radius[iOooOoO0] = (int) (i * this.OooOo0.getResources().getDisplayMetrics().density);
        }
        Oooo();
    }

    public float[] getAngles() {
        return Arrays.copyOf(this.Oooo00O, this.Oooo0O0);
    }

    public int[] getRadius() {
        return Arrays.copyOf(this.Oooo00o, this.Oooo0);
    }

    public void o000oOoO(View view, float f) {
        if (!OoooO00(view)) {
            StringBuilder sb = new StringBuilder();
            sb.append("It was not possible to update angle to view with id: ");
            sb.append(view.getId());
            return;
        }
        int iOooOoO0 = OooOoO0(view.getId());
        if (iOooOoO0 > this.Oooo00O.length) {
            return;
        }
        float[] angles = getAngles();
        this.Oooo00O = angles;
        angles[iOooOoO0] = f;
        Oooo();
    }

    @Override // androidx.constraintlayout.widget.OooOOOO, androidx.constraintlayout.widget.OooO0OO, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.Oooo0OO;
        if (str != null) {
            this.Oooo00O = new float[1];
            setAngles(str);
        }
        String str2 = this.Oooo0o0;
        if (str2 != null) {
            this.Oooo00o = new int[1];
            setRadius(str2);
        }
        Float f = this.Oooo0o;
        if (f != null) {
            setDefaultAngle(f.floatValue());
        }
        Integer num = this.Oooo0oO;
        if (num != null) {
            setDefaultRadius(num.intValue());
        }
        Oooo();
    }

    public void setDefaultAngle(float f) {
        OoooO00 = f;
    }

    public void setDefaultRadius(int i) {
        Oooo = i;
    }

    public C3046o0oo0OO0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public C3046o0oo0OO0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
