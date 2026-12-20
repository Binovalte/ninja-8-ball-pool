package com.ninja.engine;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(29)
public class EH extends DH {
    @Override // com.ninja.engine.C5597zH, com.ninja.engine.C5343vH
    public void OooO(@InterfaceC1485da View view, @InterfaceC1485da Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // com.ninja.engine.C5343vH
    public float OooO0OO(@InterfaceC1485da View view) {
        return view.getTransitionAlpha();
    }

    @Override // com.ninja.engine.BH, com.ninja.engine.C5343vH
    public void OooO0o(@InterfaceC1485da View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // com.ninja.engine.C5597zH, com.ninja.engine.C5343vH
    public void OooO0o0(@InterfaceC1485da View view, @InterfaceC0711Ka Matrix matrix) {
        view.setAnimationMatrix(matrix);
    }

    @Override // com.ninja.engine.C5343vH
    public void OooO0oO(@InterfaceC1485da View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // com.ninja.engine.DH, com.ninja.engine.C5343vH
    public void OooO0oo(@InterfaceC1485da View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // com.ninja.engine.C5597zH, com.ninja.engine.C5343vH
    public void OooOO0(@InterfaceC1485da View view, @InterfaceC1485da Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
