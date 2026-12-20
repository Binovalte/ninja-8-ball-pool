package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.OooO0o;
import androidx.constraintlayout.widget.OooOO0O;
import androidx.constraintlayout.widget.OooOOOO;
import com.ninja.engine.C3243oO00oOO0;
import com.ninja.engine.C4067oo000oO0;
import com.ninja.engine.C4447ooO0OOO0;
import com.ninja.engine.JH;

/* JADX INFO: loaded from: classes.dex */
public class Flow extends OooOOOO {
    public static final int Oooo = 1;
    public static final int Oooo0 = 0;
    public static final String Oooo000 = "Flow";
    public static final int Oooo00O = 0;
    public static final int Oooo00o = 1;
    public static final int Oooo0O0 = 1;
    public static final int Oooo0OO = 2;
    public static final int Oooo0o = 1;
    public static final int Oooo0o0 = 0;
    public static final int Oooo0oO = 2;
    public static final int Oooo0oo = 0;
    public static final int OoooO = 2;
    public static final int OoooO0 = 0;
    public static final int OoooO00 = 2;
    public static final int OoooO0O = 1;
    public static final int OoooOO0 = 3;
    public C4067oo000oO0 OooOooo;

    public Flow(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.OooOOOO, androidx.constraintlayout.widget.OooO0OO
    public void OooOoO(AttributeSet attributeSet) {
        super.OooOoO(attributeSet);
        this.OooOooo = new C4067oo000oO0();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, OooOO0O.OooO0OO.o000OOO);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == OooOO0O.OooO0OO.o000OOo0) {
                    this.OooOooo.o00OOO0(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == OooOO0O.OooO0OO.o000OOoO) {
                    this.OooOooo.o00O00OO(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == OooOO0O.OooO0OO.o000o0OO) {
                    this.OooOooo.oo00o(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == OooOO0O.OooO0OO.o000o0Oo) {
                    this.OooOooo.o00O00o0(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == OooOO0O.OooO0OO.o000Oo00) {
                    this.OooOooo.o00O00o(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == OooOO0O.OooO0OO.o000Oo0O) {
                    this.OooOooo.o00O0(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == OooOO0O.OooO0OO.o000Oo0o) {
                    this.OooOooo.o00O00oO(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == OooOO0O.OooO0OO.o000Oo) {
                    this.OooOooo.o00O00Oo(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == OooOO0O.OooO0OO.o00O0O0) {
                    this.OooOooo.o00OOOO(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == OooOO0O.OooO0OO.o00O00O) {
                    this.OooOooo.o00OO0o(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == OooOO0O.OooO0OO.o00O0O00) {
                    this.OooOooo.o00OOOO0(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == OooOO0O.OooO0OO.o00O0000) {
                    this.OooOooo.o00OO00o(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == OooOO0O.OooO0OO.o00O00OO) {
                    this.OooOooo.o00OO0oo(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == OooOO0O.OooO0OO.o00oOoo) {
                    this.OooOooo.o00OO0O0(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == OooOO0O.OooO0OO.o00O00o0) {
                    this.OooOooo.o00OO(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == OooOO0O.OooO0OO.o00O000o) {
                    this.OooOooo.o00OO0OO(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == OooOO0O.OooO0OO.o00) {
                    this.OooOooo.o00OO00O(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == OooOO0O.OooO0OO.oOO00O) {
                    this.OooOooo.o00OO0oO(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == OooOO0O.OooO0OO.o0O0ooO) {
                    this.OooOooo.o00OO0(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == OooOO0O.OooO0OO.o00O00Oo) {
                    this.OooOooo.oo0O(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == OooOO0O.OooO0OO.oo00o) {
                    this.OooOooo.o0o0Oo(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == OooOO0O.OooO0OO.o00O000) {
                    this.OooOooo.o00OO0O(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == OooOO0O.OooO0OO.o00O00oO) {
                    this.OooOooo.o00OOO0O(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == OooOO0O.OooO0OO.o00O00) {
                    this.OooOooo.o00OO0o0(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == OooOO0O.OooO0OO.o00O0) {
                    this.OooOooo.o00OOO(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == OooOO0O.OooO0OO.o00O00o) {
                    this.OooOooo.o00OOO00(typedArrayObtainStyledAttributes.getInt(index, -1));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.OooOo0O = this.OooOooo;
        Oooo0OO();
    }

    @Override // androidx.constraintlayout.widget.OooO0OO
    public void OooOoo0(OooO0o.OooO00o oooO00o, C4447ooO0OOO0 c4447ooO0OOO0, ConstraintLayout.OooO0O0 oooO0O0, SparseArray<C3243oO00oOO0> sparseArray) {
        super.OooOoo0(oooO00o, c4447ooO0OOO0, oooO0O0, sparseArray);
        if (c4447ooO0OOO0 instanceof C4067oo000oO0) {
            C4067oo000oO0 c4067oo000oO0 = (C4067oo000oO0) c4447ooO0OOO0;
            int i = oooO0O0.OoooOoO;
            if (i != -1) {
                c4067oo000oO0.o00OOO0(i);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.OooO0OO
    public void OooOooO(C3243oO00oOO0 c3243oO00oOO0, boolean z) {
        this.OooOooo.o000ooO(z);
    }

    @Override // androidx.constraintlayout.widget.OooOOOO
    public void Oooo0o0(JH jh, int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (jh == null) {
            setMeasuredDimension(0, 0);
        } else {
            jh.o00oOoo(mode, size, mode2, size2);
            setMeasuredDimension(jh.o000oooO(), jh.o000ooo());
        }
    }

    @Override // androidx.constraintlayout.widget.OooO0OO, android.view.View
    @SuppressLint({"WrongCall"})
    public void onMeasure(int i, int i2) {
        Oooo0o0(this.OooOooo, i, i2);
    }

    public void setFirstHorizontalBias(float f) {
        this.OooOooo.o00OO00O(f);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.OooOooo.o00OO00o(i);
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.OooOooo.o00OO0(f);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.OooOooo.o00OO0O0(i);
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.OooOooo.o00OO0O(i);
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.OooOooo.o00OO0OO(f);
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.OooOooo.o00OO0o0(i);
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.OooOooo.o00OO0o(i);
        requestLayout();
    }

    public void setLastHorizontalBias(float f) {
        this.OooOooo.o00OO0oO(f);
        requestLayout();
    }

    public void setLastHorizontalStyle(int i) {
        this.OooOooo.o00OO0oo(i);
        requestLayout();
    }

    public void setLastVerticalBias(float f) {
        this.OooOooo.oo0O(f);
        requestLayout();
    }

    public void setLastVerticalStyle(int i) {
        this.OooOooo.o00OO(i);
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.OooOooo.o00OOO00(i);
        requestLayout();
    }

    public void setOrientation(int i) {
        this.OooOooo.o00OOO0(i);
        requestLayout();
    }

    public void setPadding(int i) {
        this.OooOooo.o00O00OO(i);
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.OooOooo.o00O00Oo(i);
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.OooOooo.o00O00o(i);
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.OooOooo.o00O00oO(i);
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.OooOooo.o00O0(i);
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.OooOooo.o00OOO0O(i);
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.OooOooo.o0o0Oo(f);
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.OooOooo.o00OOO(i);
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.OooOooo.o00OOOO0(i);
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.OooOooo.o00OOOO(i);
        requestLayout();
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
