package com.ninja.engine;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.zH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public class C5597zH extends C5343vH {
    public static boolean OooO = true;
    public static boolean OooOO0 = true;
    public static boolean OooOO0O = true;

    /* JADX INFO: renamed from: com.ninja.engine.zH$OooO00o */
    @InterfaceC1300am(29)
    public static class OooO00o {
        @InterfaceC3578oOOO0o0
        public static void OooO00o(View view, Matrix matrix) {
            view.setAnimationMatrix(matrix);
        }

        @InterfaceC3578oOOO0o0
        public static void OooO0O0(View view, Matrix matrix) {
            view.transformMatrixToGlobal(matrix);
        }

        @InterfaceC3578oOOO0o0
        public static void OooO0OO(View view, Matrix matrix) {
            view.transformMatrixToLocal(matrix);
        }
    }

    @Override // com.ninja.engine.C5343vH
    @SuppressLint({"NewApi"})
    public void OooO(@InterfaceC1485da View view, @InterfaceC1485da Matrix matrix) {
        if (OooOO0) {
            try {
                OooO00o.OooO0O0(view, matrix);
            } catch (NoSuchMethodError unused) {
                OooOO0 = false;
            }
        }
    }

    @Override // com.ninja.engine.C5343vH
    @SuppressLint({"NewApi"})
    public void OooO0o0(@InterfaceC1485da View view, @InterfaceC0711Ka Matrix matrix) {
        if (OooO) {
            try {
                OooO00o.OooO00o(view, matrix);
            } catch (NoSuchMethodError unused) {
                OooO = false;
            }
        }
    }

    @Override // com.ninja.engine.C5343vH
    @SuppressLint({"NewApi"})
    public void OooOO0(@InterfaceC1485da View view, @InterfaceC1485da Matrix matrix) {
        if (OooOO0O) {
            try {
                OooO00o.OooO0OO(view, matrix);
            } catch (NoSuchMethodError unused) {
                OooOO0O = false;
            }
        }
    }
}
