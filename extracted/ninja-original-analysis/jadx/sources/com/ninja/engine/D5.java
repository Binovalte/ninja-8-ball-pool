package com.ninja.engine;

import android.graphics.Matrix;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nMatrix.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Matrix.kt\nandroidx/core/graphics/MatrixKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n1#2:49\n*E\n"})
public final class D5 {
    @InterfaceC1993ka
    public static final Matrix OooO00o(float f, float f2, float f3) {
        Matrix matrix = new Matrix();
        matrix.setRotate(f, f2, f3);
        return matrix;
    }

    public static /* synthetic */ Matrix OooO0O0(float f, float f2, float f3, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        return OooO00o(f, f2, f3);
    }

    @InterfaceC1993ka
    public static final Matrix OooO0OO(float f, float f2) {
        Matrix matrix = new Matrix();
        matrix.setScale(f, f2);
        return matrix;
    }

    public static /* synthetic */ Matrix OooO0Oo(float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            f2 = 1.0f;
        }
        return OooO0OO(f, f2);
    }

    @InterfaceC1993ka
    public static final Matrix OooO0o(float f, float f2) {
        Matrix matrix = new Matrix();
        matrix.setTranslate(f, f2);
        return matrix;
    }

    @InterfaceC1993ka
    public static final Matrix OooO0o0(@InterfaceC1993ka Matrix matrix, @InterfaceC1993ka Matrix matrix2) {
        Matrix matrix3 = new Matrix(matrix);
        matrix3.preConcat(matrix2);
        return matrix3;
    }

    public static /* synthetic */ Matrix OooO0oO(float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        return OooO0o(f, f2);
    }

    @InterfaceC1993ka
    public static final float[] OooO0oo(@InterfaceC1993ka Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        return fArr;
    }
}
