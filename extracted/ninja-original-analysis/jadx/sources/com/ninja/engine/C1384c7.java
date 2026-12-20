package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ninja.engine.c7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1384c7 extends androidx.constraintlayout.widget.OooO0OO implements InterfaceC1457d7 {
    public boolean OooOoo;
    public boolean OooOooO;
    public float OooOooo;
    public View[] Oooo000;

    public C1384c7(Context context) {
        super(context);
        this.OooOoo = false;
        this.OooOooO = false;
    }

    public boolean OooO() {
        return false;
    }

    @Override // com.ninja.engine.InterfaceC1457d7
    public boolean OooO0O0() {
        return this.OooOoo;
    }

    @Override // com.ninja.engine.InterfaceC1457d7
    public boolean OooO0OO() {
        return this.OooOooO;
    }

    @Override // androidx.constraintlayout.widget.OooO0OO
    public void OooOoO(AttributeSet attributeSet) {
        super.OooOoO(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOOoOo);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOOoo) {
                    this.OooOoo = typedArrayObtainStyledAttributes.getBoolean(index, this.OooOoo);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOOoo0) {
                    this.OooOooO = typedArrayObtainStyledAttributes.getBoolean(index, this.OooOooO);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // com.ninja.engine.InterfaceC2538o00oOoo
    public float getProgress() {
        return this.OooOooo;
    }

    @Override // com.ninja.engine.InterfaceC2538o00oOoo
    public void setProgress(float f) {
        this.OooOooo = f;
        int i = 0;
        if (this.OooOo00 > 0) {
            this.Oooo000 = OooOo((ConstraintLayout) getParent());
            while (i < this.OooOo00) {
                Oooo0o0(this.Oooo000[i], f);
                i++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i < childCount) {
            View childAt = viewGroup.getChildAt(i);
            if (!(childAt instanceof C1384c7)) {
                Oooo0o0(childAt, f);
            }
            i++;
        }
    }

    public C1384c7(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOoo = false;
        this.OooOooO = false;
        OooOoO(attributeSet);
    }

    public C1384c7(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOoo = false;
        this.OooOooO = false;
        OooOoO(attributeSet);
    }

    @Override // com.ninja.engine.InterfaceC1457d7
    public void OooO0o(Canvas canvas) {
    }

    @Override // com.ninja.engine.InterfaceC1457d7
    public void OooO0oO(Canvas canvas) {
    }

    @Override // com.ninja.engine.InterfaceC1457d7
    public void OooO0oo(C2092m7 c2092m7) {
    }

    public void OooO00o(C2092m7 c2092m7, HashMap<View, Z6> map) {
    }

    @Override // com.ninja.engine.C2092m7.OooOO0O
    public void OooO0Oo(C2092m7 c2092m7, int i) {
    }

    public void Oooo0o0(View view, float f) {
    }

    @Override // com.ninja.engine.C2092m7.OooOO0O
    public void OooOO0(C2092m7 c2092m7, int i, int i2) {
    }

    @Override // com.ninja.engine.C2092m7.OooOO0O
    public void OooO0o0(C2092m7 c2092m7, int i, boolean z, float f) {
    }

    @Override // com.ninja.engine.C2092m7.OooOO0O
    public void OooOO0O(C2092m7 c2092m7, int i, int i2, float f) {
    }
}
