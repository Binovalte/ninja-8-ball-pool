package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import com.ninja.engine.C2673o0O0oOoo;
import com.ninja.engine.C3242oO00oOO;
import com.ninja.engine.C3243oO00oOO0;
import com.ninja.engine.C4447ooO0OOO0;

/* JADX INFO: loaded from: classes.dex */
public class OooO00o extends OooO0OO {
    public static final int Oooo0 = 3;
    public static final int Oooo000 = 0;
    public static final int Oooo00O = 2;
    public static final int Oooo00o = 1;
    public static final int Oooo0O0 = 5;
    public static final int Oooo0OO = 6;
    public int OooOoo;
    public int OooOooO;
    public C2673o0O0oOoo OooOooo;

    public OooO00o(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // androidx.constraintlayout.widget.OooO0OO
    public void OooOoO(AttributeSet attributeSet) {
        super.OooOoO(attributeSet);
        this.OooOooo = new C2673o0O0oOoo();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, OooOO0O.OooO0OO.o000OOO);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == OooOO0O.OooO0OO.o000oo0) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == OooOO0O.OooO0OO.o000oo00) {
                    this.OooOooo.o00O0000(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == OooOO0O.OooO0OO.o000oo0O) {
                    this.OooOooo.o00oOoo(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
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
        if (c4447ooO0OOO0 instanceof C2673o0O0oOoo) {
            C2673o0O0oOoo c2673o0O0oOoo = (C2673o0O0oOoo) c4447ooO0OOO0;
            Oooo0o(c2673o0O0oOoo, oooO00o.OooO0o0.Oooooo, ((C3242oO00oOO) c4447ooO0OOO0.OoooOO0()).o00O0OO());
            c2673o0O0oOoo.o00O0000(oooO00o.OooO0o0.o00o0O);
            c2673o0O0oOoo.o00oOoo(oooO00o.OooO0o0.OoooooO);
        }
    }

    @Override // androidx.constraintlayout.widget.OooO0OO
    public void OooOooO(C3243oO00oOO0 c3243oO00oOO0, boolean z) {
        Oooo0o(c3243oO00oOO0, this.OooOoo, z);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0011  */
    public final void Oooo0o(C3243oO00oOO0 c3243oO00oOO0, int i, boolean z) {
        this.OooOooO = i;
        if (z) {
            int i2 = this.OooOoo;
            if (i2 == 5) {
                this.OooOooO = 1;
            } else if (i2 == 6) {
                this.OooOooO = 0;
            }
        } else {
            int i3 = this.OooOoo;
            if (i3 == 5) {
                this.OooOooO = 0;
            } else if (i3 == 6) {
                this.OooOooO = 1;
            }
        }
        if (c3243oO00oOO0 instanceof C2673o0O0oOoo) {
            ((C2673o0O0oOoo) c3243oO00oOO0).o0O0ooO(this.OooOooO);
        }
    }

    @Deprecated
    public boolean Oooo0o0() {
        return this.OooOooo.o000ooo0();
    }

    public boolean getAllowsGoneWidget() {
        return this.OooOooo.o000ooo0();
    }

    public int getMargin() {
        return this.OooOooo.o000oooO();
    }

    public int getType() {
        return this.OooOoo;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.OooOooo.o00O0000(z);
    }

    public void setDpMargin(int i) {
        this.OooOooo.o00oOoo((int) ((i * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i) {
        this.OooOooo.o00oOoo(i);
    }

    public void setType(int i) {
        this.OooOoo = i;
    }

    public OooO00o(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public OooO00o(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        super.setVisibility(8);
    }
}
