package com.ninja.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;

/* JADX INFO: renamed from: com.ninja.engine.o00o0Ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2500o00o0Ooo extends RatingBar {
    public final C2495o00o0OOO OooOOoo;

    public C2500o00o0Ooo(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Bitmap bitmapOooO0O0 = this.OooOOoo.OooO0O0();
        if (bitmapOooO0O0 != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmapOooO0O0.getWidth() * getNumStars(), i, 0), getMeasuredHeight());
        }
    }

    public C2500o00o0Ooo(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C5554yj.OooO0O0.o00O0);
    }

    public C2500o00o0Ooo(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Ty.OooO00o(this, getContext());
        C2495o00o0OOO c2495o00o0OOO = new C2495o00o0OOO(this);
        this.OooOOoo = c2495o00o0OOO;
        c2495o00o0OOO.OooO0OO(attributeSet, i);
    }
}
