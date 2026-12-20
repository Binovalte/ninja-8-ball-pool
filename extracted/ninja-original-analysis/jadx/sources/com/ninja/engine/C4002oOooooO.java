package com.ninja.engine;

import android.animation.TypeEvaluator;

/* JADX INFO: renamed from: com.ninja.engine.oOooooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4002oOooooO implements TypeEvaluator<float[]> {
    public float[] OooO00o;

    public C4002oOooooO(float[] fArr) {
        this.OooO00o = fArr;
    }

    @Override // android.animation.TypeEvaluator
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public float[] evaluate(float f, float[] fArr, float[] fArr2) {
        float[] fArr3 = this.OooO00o;
        if (fArr3 == null) {
            fArr3 = new float[fArr.length];
        }
        for (int i = 0; i < fArr3.length; i++) {
            float f2 = fArr[i];
            fArr3[i] = f2 + ((fArr2[i] - f2) * f);
        }
        return fArr3;
    }
}
