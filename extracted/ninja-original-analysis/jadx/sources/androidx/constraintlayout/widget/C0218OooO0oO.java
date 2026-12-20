package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.OooO0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0218OooO0oO extends ViewGroup {
    public static final String OooOo00 = "Constraints";
    public OooO0o OooOOoo;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.OooO0oO$OooO00o */
    public static class OooO00o extends ConstraintLayout.OooO0O0 {
        public boolean o0000O;
        public float o0000OO;
        public float o0000OO0;
        public float o0000OOO;
        public float o0000OOo;
        public float o0000Oo;
        public float o0000Oo0;
        public float o0000OoO;
        public float o0000o;
        public float o0000o0;
        public float o0000o0O;
        public float o0000o0o;
        public float o000OO;

        public OooO00o(int i, int i2) {
            super(i, i2);
            this.o000OO = 1.0f;
            this.o0000O = false;
            this.o0000OO0 = 0.0f;
            this.o0000OO = 0.0f;
            this.o0000OOO = 0.0f;
            this.o0000OOo = 0.0f;
            this.o0000Oo0 = 1.0f;
            this.o0000Oo = 1.0f;
            this.o0000OoO = 0.0f;
            this.o0000o0 = 0.0f;
            this.o0000o0O = 0.0f;
            this.o0000o0o = 0.0f;
            this.o0000o = 0.0f;
        }

        public OooO00o(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.o000OO = 1.0f;
            this.o0000O = false;
            this.o0000OO0 = 0.0f;
            this.o0000OO = 0.0f;
            this.o0000OOO = 0.0f;
            this.o0000OOo = 0.0f;
            this.o0000Oo0 = 1.0f;
            this.o0000Oo = 1.0f;
            this.o0000OoO = 0.0f;
            this.o0000o0 = 0.0f;
            this.o0000o0O = 0.0f;
            this.o0000o0o = 0.0f;
            this.o0000o = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, OooOO0O.OooO0OO.o00oooOO);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == OooOO0O.OooO0OO.o0O000o) {
                    this.o000OO = typedArrayObtainStyledAttributes.getFloat(index, this.o000OO);
                } else if (index == OooOO0O.OooO0OO.o0O00Ooo) {
                    this.o0000OO0 = typedArrayObtainStyledAttributes.getFloat(index, this.o0000OO0);
                    this.o0000O = true;
                } else if (index == OooOO0O.OooO0OO.o0O00OO) {
                    this.o0000OOO = typedArrayObtainStyledAttributes.getFloat(index, this.o0000OOO);
                } else if (index == OooOO0O.OooO0OO.o0O00OOO) {
                    this.o0000OOo = typedArrayObtainStyledAttributes.getFloat(index, this.o0000OOo);
                } else if (index == OooOO0O.OooO0OO.o0O00O) {
                    this.o0000OO = typedArrayObtainStyledAttributes.getFloat(index, this.o0000OO);
                } else if (index == OooOO0O.OooO0OO.o0OoO00O) {
                    this.o0000Oo0 = typedArrayObtainStyledAttributes.getFloat(index, this.o0000Oo0);
                } else if (index == OooOO0O.OooO0OO.o0O00O0o) {
                    this.o0000Oo = typedArrayObtainStyledAttributes.getFloat(index, this.o0000Oo);
                } else if (index == OooOO0O.OooO0OO.o0ooOoOO) {
                    this.o0000OoO = typedArrayObtainStyledAttributes.getFloat(index, this.o0000OoO);
                } else if (index == OooOO0O.OooO0OO.o0O000oo) {
                    this.o0000o0 = typedArrayObtainStyledAttributes.getFloat(index, this.o0000o0);
                } else if (index == OooOO0O.OooO0OO.o0O00) {
                    this.o0000o0O = typedArrayObtainStyledAttributes.getFloat(index, this.o0000o0O);
                } else if (index == OooOO0O.OooO0OO.o0O00O0) {
                    this.o0000o0o = typedArrayObtainStyledAttributes.getFloat(index, this.o0000o0o);
                } else if (index == OooOO0O.OooO0OO.o0O00OoO) {
                    this.o0000o = typedArrayObtainStyledAttributes.getFloat(index, this.o0000o);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public OooO00o(OooO00o oooO00o) {
            super(oooO00o);
            this.o000OO = 1.0f;
            this.o0000O = false;
            this.o0000OO0 = 0.0f;
            this.o0000OO = 0.0f;
            this.o0000OOO = 0.0f;
            this.o0000OOo = 0.0f;
            this.o0000Oo0 = 1.0f;
            this.o0000Oo = 1.0f;
            this.o0000OoO = 0.0f;
            this.o0000o0 = 0.0f;
            this.o0000o0O = 0.0f;
            this.o0000o0o = 0.0f;
            this.o0000o = 0.0f;
        }
    }

    public C0218OooO0oO(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public OooO00o generateDefaultLayoutParams() {
        return new OooO00o(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public OooO00o generateLayoutParams(AttributeSet attributeSet) {
        return new OooO00o(getContext(), attributeSet);
    }

    public final void OooO0OO() {
    }

    public OooO0o getConstraintSet() {
        if (this.OooOOoo == null) {
            this.OooOOoo = new OooO0o();
        }
        this.OooOOoo.Oooo0O0(this);
        return this.OooOOoo;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public C0218OooO0oO(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        OooO0OO();
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.OooO0O0(layoutParams);
    }

    public C0218OooO0oO(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        OooO0OO();
        super.setVisibility(8);
    }
}
