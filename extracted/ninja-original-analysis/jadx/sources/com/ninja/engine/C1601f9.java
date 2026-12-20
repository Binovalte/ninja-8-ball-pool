package com.ninja.engine;

import android.content.Context;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.f9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C1601f9 extends Y8 {
    public C1601f9(@InterfaceC1485da Context context) {
        super(context);
    }

    @Override // com.ninja.engine.Y8
    @InterfaceC3522oOO0o0oo
    public int getItemDefaultMarginResId() {
        return C1293ak.OooO0o.o0o0OOo0;
    }

    @Override // com.ninja.engine.Y8
    @O00O00OO
    public int getItemLayoutResId() {
        return C1293ak.OooOO0O.o00000;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i2) == 0) {
            setMeasuredDimension(getMeasuredWidthAndState(), Math.max(getMeasuredHeight(), View.MeasureSpec.getSize(i2)));
        }
    }
}
