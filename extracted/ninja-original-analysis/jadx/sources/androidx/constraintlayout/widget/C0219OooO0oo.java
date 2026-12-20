package androidx.constraintlayout.widget;

import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.OooO0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0219OooO0oo extends OooO0OO {
    public C0219OooO0oo(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.OooO0OO
    public void OooOOoo(ConstraintLayout constraintLayout) {
        OooOOo(constraintLayout);
    }

    @Override // androidx.constraintlayout.widget.OooO0OO
    public void OooOoO(AttributeSet attributeSet) {
        super.OooOoO(attributeSet);
        this.OooOo0o = false;
    }

    @Override // androidx.constraintlayout.widget.OooO0OO
    public void Oooo000(ConstraintLayout constraintLayout) {
        ConstraintLayout.OooO0O0 oooO0O0 = (ConstraintLayout.OooO0O0) getLayoutParams();
        oooO0O0.o0ooOOo.o000o0o(0);
        oooO0O0.o0ooOOo.o000O0O0(0);
    }

    @Override // androidx.constraintlayout.widget.OooO0OO, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        OooOOo0();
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

    public C0219OooO0oo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public C0219OooO0oo(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
