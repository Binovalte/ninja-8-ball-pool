package com.ninja.engine;

import android.graphics.Matrix;
import android.graphics.Shader;

/* JADX INFO: renamed from: com.ninja.engine.Dq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0528Dq {
    public static final void OooO00o(@InterfaceC1993ka Shader shader, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Matrix, C1736hE> interfaceC4234oo0OO00) {
        Matrix matrix = new Matrix();
        shader.getLocalMatrix(matrix);
        interfaceC4234oo0OO00.OooOoO(matrix);
        shader.setLocalMatrix(matrix);
    }
}
