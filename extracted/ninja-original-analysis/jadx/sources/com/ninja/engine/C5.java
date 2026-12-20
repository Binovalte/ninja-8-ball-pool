package com.ninja.engine;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* JADX INFO: loaded from: classes.dex */
public class C5 implements TypeEvaluator<Matrix> {
    public final float[] OooO00o = new float[9];
    public final float[] OooO0O0 = new float[9];
    public final Matrix OooO0OO = new Matrix();

    @Override // android.animation.TypeEvaluator
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public Matrix evaluate(float f, @InterfaceC1485da Matrix matrix, @InterfaceC1485da Matrix matrix2) {
        matrix.getValues(this.OooO00o);
        matrix2.getValues(this.OooO0O0);
        for (int i = 0; i < 9; i++) {
            float[] fArr = this.OooO0O0;
            float f2 = fArr[i];
            float f3 = this.OooO00o[i];
            fArr[i] = f3 + ((f2 - f3) * f);
        }
        this.OooO0OO.setValues(this.OooO0O0);
        return this.OooO0OO;
    }
}
