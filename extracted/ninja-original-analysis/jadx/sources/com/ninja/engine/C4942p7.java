package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.p7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4942p7 extends androidx.constraintlayout.widget.OooOOOO {
    public static final String Oooo000 = "MotionPlaceholder";
    public C1566eg OooOooo;

    public C4942p7(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.OooOOOO, androidx.constraintlayout.widget.OooO0OO
    public void OooOoO(AttributeSet attributeSet) {
        super.OooOoO(attributeSet);
        this.OooOo0O = new C1566eg();
        Oooo0OO();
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

    public C4942p7(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public C4942p7(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public C4942p7(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
    }

    @Override // androidx.constraintlayout.widget.OooO0OO
    public void Oooo0O0(C3242oO00oOO c3242oO00oOO, InterfaceC4444ooO0OO0O interfaceC4444ooO0OO0O, SparseArray<C3243oO00oOO0> sparseArray) {
    }
}
