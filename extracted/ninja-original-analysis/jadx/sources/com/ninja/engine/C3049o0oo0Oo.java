package com.ninja.engine;

import android.graphics.Rect;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.ninja.engine.o0oo0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3049o0oo0Oo extends OH {
    public float OooO0Oo = 3.0f;

    public static float OooO0oo(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }

    public void OooO(float f) {
        if (f == 0.0f) {
            throw new IllegalArgumentException("propagationSpeed may not be 0");
        }
        this.OooO0Oo = f;
    }

    @Override // com.ninja.engine.AbstractC5271uB
    public long OooO0OO(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da VA va, @InterfaceC0711Ka DB db, @InterfaceC0711Ka DB db2) {
        int i;
        int iRound;
        int iCenterX;
        if (db == null && db2 == null) {
            return 0L;
        }
        if (db2 == null || OooO0o0(db) == 0) {
            i = -1;
        } else {
            db = db2;
            i = 1;
        }
        int iOooO0o = OooO0o(db);
        int iOooO0oO = OooO0oO(db);
        Rect rectOoooO0O = va.OoooO0O();
        if (rectOoooO0O != null) {
            iCenterX = rectOoooO0O.centerX();
            iRound = rectOoooO0O.centerY();
        } else {
            int[] iArr = new int[2];
            viewGroup.getLocationOnScreen(iArr);
            int iRound2 = Math.round(iArr[0] + (viewGroup.getWidth() / 2) + viewGroup.getTranslationX());
            iRound = Math.round(iArr[1] + (viewGroup.getHeight() / 2) + viewGroup.getTranslationY());
            iCenterX = iRound2;
        }
        float fOooO0oo = OooO0oo(iOooO0o, iOooO0oO, iCenterX, iRound) / OooO0oo(0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight());
        long jOoooO0 = va.OoooO0();
        if (jOoooO0 < 0) {
            jOoooO0 = 300;
        }
        return Math.round(((jOoooO0 * ((long) i)) / this.OooO0Oo) * fOooO0oo);
    }
}
