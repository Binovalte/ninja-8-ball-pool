package com.ninja.engine;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.ninja.engine.Vs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1140Vs extends OH {
    public float OooO0Oo = 3.0f;
    public int OooO0o0 = 80;

    public final int OooO(ViewGroup viewGroup) {
        int i = this.OooO0o0;
        return (i == 3 || i == 5 || i == 8388611 || i == 8388613) ? viewGroup.getWidth() : viewGroup.getHeight();
    }

    @Override // com.ninja.engine.AbstractC5271uB
    public long OooO0OO(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da VA va, @InterfaceC0711Ka DB db, @InterfaceC0711Ka DB db2) {
        int i;
        int iCenterX;
        int iCenterY;
        DB db3 = db;
        if (db3 == null && db2 == null) {
            return 0L;
        }
        Rect rectOoooO0O = va.OoooO0O();
        if (db2 == null || OooO0o0(db3) == 0) {
            i = -1;
        } else {
            db3 = db2;
            i = 1;
        }
        int iOooO0o = OooO0o(db3);
        int iOooO0oO = OooO0oO(db3);
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        int iRound = iArr[0] + Math.round(viewGroup.getTranslationX());
        int iRound2 = iArr[1] + Math.round(viewGroup.getTranslationY());
        int width = iRound + viewGroup.getWidth();
        int height = iRound2 + viewGroup.getHeight();
        if (rectOoooO0O != null) {
            iCenterX = rectOoooO0O.centerX();
            iCenterY = rectOoooO0O.centerY();
        } else {
            iCenterX = (iRound + width) / 2;
            iCenterY = (iRound2 + height) / 2;
        }
        float fOooO0oo = OooO0oo(viewGroup, iOooO0o, iOooO0oO, iCenterX, iCenterY, iRound, iRound2, width, height) / OooO(viewGroup);
        long jOoooO0 = va.OoooO0();
        if (jOoooO0 < 0) {
            jOoooO0 = 300;
        }
        return Math.round(((jOoooO0 * ((long) i)) / this.OooO0Oo) * fOooO0oo);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    public final int OooO0oo(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = this.OooO0o0;
        if (i9 == 8388611) {
            if (view.getLayoutDirection() == 1) {
                i9 = 5;
            } else {
                i9 = 3;
            }
        } else if (i9 == 8388613) {
            if (view.getLayoutDirection() == 1) {
                i9 = 3;
            } else {
                i9 = 5;
            }
        }
        if (i9 == 3) {
            return Math.abs(i4 - i2) + (i7 - i);
        }
        if (i9 == 5) {
            return Math.abs(i4 - i2) + (i - i5);
        }
        if (i9 == 48) {
            return Math.abs(i3 - i) + (i8 - i2);
        }
        if (i9 != 80) {
            return 0;
        }
        return Math.abs(i3 - i) + (i2 - i6);
    }

    public void OooOO0(float f) {
        if (f == 0.0f) {
            throw new IllegalArgumentException("propagationSpeed may not be 0");
        }
        this.OooO0Oo = f;
    }

    public void OooOO0O(int i) {
        this.OooO0o0 = i;
    }
}
