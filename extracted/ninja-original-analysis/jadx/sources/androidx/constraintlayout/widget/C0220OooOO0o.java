package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.ninja.engine.C2092m7;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.OooOO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0220OooOO0o extends View implements OooOOO0.OooO00o {
    public int OooOOoo;
    public int OooOo0;
    public boolean OooOo00;
    public boolean OooOo0O;

    public C0220OooOO0o(Context context) {
        super(context);
        this.OooOOoo = -1;
        this.OooOo00 = false;
        this.OooOo0 = 0;
        this.OooOo0O = true;
        super.setVisibility(8);
        OooO0OO(null);
    }

    @Override // androidx.constraintlayout.widget.OooOOO0.OooO00o
    public void OooO00o(int i, int i2, int i3) {
        setGuidelineBegin(i2);
        int id = getId();
        if (id > 0 && (getParent() instanceof C2092m7)) {
            C2092m7 c2092m7 = (C2092m7) getParent();
            int currentState = c2092m7.getCurrentState();
            int i4 = this.OooOo0;
            if (i4 != 0) {
                currentState = i4;
            }
            int i5 = 0;
            if (!this.OooOo00) {
                if (!this.OooOo0O) {
                    OooO0O0(i2, id, c2092m7, currentState);
                    return;
                }
                int[] constraintSetIds = c2092m7.getConstraintSetIds();
                while (i5 < constraintSetIds.length) {
                    OooO0O0(i2, id, c2092m7, constraintSetIds[i5]);
                    i5++;
                }
                return;
            }
            if (this.OooOo0O) {
                int[] constraintSetIds2 = c2092m7.getConstraintSetIds();
                while (i5 < constraintSetIds2.length) {
                    int i6 = constraintSetIds2[i5];
                    if (i6 != currentState) {
                        OooO0O0(i2, id, c2092m7, i6);
                    }
                    i5++;
                }
            }
            OooO0o oooO0oOo000o = c2092m7.oo000o(currentState);
            oooO0oOo000o.o0000o0o(id, i2);
            c2092m7.o000Ooo(currentState, oooO0oOo000o, 1000);
        }
    }

    public final void OooO0O0(int i, int i2, C2092m7 c2092m7, int i3) {
        OooO0o oooO0oO000000o = c2092m7.o000000o(i3);
        oooO0oO000000o.o0000o0o(i2, i);
        c2092m7.o000O0o(i3, oooO0oO000000o);
    }

    public final void OooO0OO(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, OooOO0O.OooO0OO.o00Oo0o0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == OooOO0O.OooO0OO.o0oOO) {
                    this.OooOOoo = typedArrayObtainStyledAttributes.getResourceId(index, this.OooOOoo);
                } else if (index == OooOO0O.OooO0OO.o00Oo0o) {
                    this.OooOo00 = typedArrayObtainStyledAttributes.getBoolean(index, this.OooOo00);
                } else if (index == OooOO0O.OooO0OO.o00Oo0oo) {
                    this.OooOo0 = typedArrayObtainStyledAttributes.getResourceId(index, this.OooOo0);
                } else if (index == OooOO0O.OooO0OO.o00Oo0oO) {
                    this.OooOo0O = typedArrayObtainStyledAttributes.getBoolean(index, this.OooOo0O);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.OooOOoo != -1) {
            ConstraintLayout.getSharedValues().OooO00o(this.OooOOoo, this);
        }
    }

    public boolean OooO0Oo() {
        return this.OooOo00;
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(@InterfaceC1485da Canvas canvas) {
    }

    public int getApplyToConstraintSetId() {
        return this.OooOo0;
    }

    public int getAttributeId() {
        return this.OooOOoo;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setAnimateChange(boolean z) {
        this.OooOo00 = z;
    }

    public void setApplyToConstraintSetId(int i) {
        this.OooOo0 = i;
    }

    public void setAttributeId(int i) {
        OooOOO0 sharedValues = ConstraintLayout.getSharedValues();
        int i2 = this.OooOOoo;
        if (i2 != -1) {
            sharedValues.OooO0o0(i2, this);
        }
        this.OooOOoo = i;
        if (i != -1) {
            sharedValues.OooO00o(i, this);
        }
    }

    public void setGuidelineBegin(int i) {
        ConstraintLayout.OooO0O0 oooO0O0 = (ConstraintLayout.OooO0O0) getLayoutParams();
        oooO0O0.OooO00o = i;
        setLayoutParams(oooO0O0);
    }

    public void setGuidelineEnd(int i) {
        ConstraintLayout.OooO0O0 oooO0O0 = (ConstraintLayout.OooO0O0) getLayoutParams();
        oooO0O0.OooO0O0 = i;
        setLayoutParams(oooO0O0);
    }

    public void setGuidelinePercent(float f) {
        ConstraintLayout.OooO0O0 oooO0O0 = (ConstraintLayout.OooO0O0) getLayoutParams();
        oooO0O0.OooO0OO = f;
        setLayoutParams(oooO0O0);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }

    public C0220OooOO0o(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOOoo = -1;
        this.OooOo00 = false;
        this.OooOo0 = 0;
        this.OooOo0O = true;
        super.setVisibility(8);
        OooO0OO(attributeSet);
    }

    public C0220OooOO0o(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOOoo = -1;
        this.OooOo00 = false;
        this.OooOo0 = 0;
        this.OooOo0O = true;
        super.setVisibility(8);
        OooO0OO(attributeSet);
    }

    public C0220OooOO0o(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.OooOOoo = -1;
        this.OooOo00 = false;
        this.OooOo0 = 0;
        this.OooOo0O = true;
        super.setVisibility(8);
        OooO0OO(attributeSet);
    }
}
