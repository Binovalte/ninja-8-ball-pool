package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import com.ninja.engine.JH;

/* JADX INFO: loaded from: classes.dex */
public abstract class OooOOOO extends OooO0OO {
    public boolean OooOoo;
    public boolean OooOooO;

    public OooOOOO(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.OooO0OO
    public void OooOOoo(ConstraintLayout constraintLayout) {
        OooOOo(constraintLayout);
    }

    @Override // androidx.constraintlayout.widget.OooO0OO
    public void OooOoO(AttributeSet attributeSet) {
        super.OooOoO(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, OooOO0O.OooO0OO.o000OOO);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == OooOO0O.OooO0OO.o000OoOO) {
                    this.OooOoo = true;
                } else if (index == OooOO0O.OooO0OO.o000o0oO) {
                    this.OooOooO = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.OooO0OO, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.OooOoo || this.OooOooO) {
            ViewParent parent = getParent();
            if (parent instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) parent;
                int visibility = getVisibility();
                float elevation = getElevation();
                for (int i = 0; i < this.OooOo00; i++) {
                    View viewOooOo0o = constraintLayout.OooOo0o(this.OooOOoo[i]);
                    if (viewOooOo0o != null) {
                        if (this.OooOoo) {
                            viewOooOo0o.setVisibility(visibility);
                        }
                        if (this.OooOooO && elevation > 0.0f) {
                            viewOooOo0o.setTranslationZ(viewOooOo0o.getTranslationZ() + elevation);
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        OooOOo0();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        OooOOo0();
    }

    public OooOOOO(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public OooOOOO(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void Oooo0o0(JH jh, int i, int i2) {
    }
}
