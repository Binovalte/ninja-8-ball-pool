package com.ninja.engine;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class OH extends AbstractC5271uB {
    public static final String OooO00o = "android:visibilityPropagation:visibility";
    public static final String OooO0O0 = "android:visibilityPropagation:center";
    public static final String[] OooO0OO = {OooO00o, OooO0O0};

    public static int OooO0Oo(@InterfaceC0711Ka DB db, int i) {
        int[] iArr;
        if (db == null || (iArr = (int[]) db.OooO00o.get(OooO0O0)) == null) {
            return -1;
        }
        return iArr[i];
    }

    @Override // com.ninja.engine.AbstractC5271uB
    public void OooO00o(@InterfaceC1485da DB db) {
        View view = db.OooO0O0;
        Integer numValueOf = (Integer) db.OooO00o.get(KH.o0ooOOo);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(view.getVisibility());
        }
        db.OooO00o.put(OooO00o, numValueOf);
        int[] iArr = {iRound, 0};
        view.getLocationOnScreen(iArr);
        int iRound = iArr[0] + Math.round(view.getTranslationX());
        iArr[0] = iRound + (view.getWidth() / 2);
        int iRound2 = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = iRound2;
        iArr[1] = iRound2 + (view.getHeight() / 2);
        db.OooO00o.put(OooO0O0, iArr);
    }

    @Override // com.ninja.engine.AbstractC5271uB
    @InterfaceC0711Ka
    public String[] OooO0O0() {
        return OooO0OO;
    }

    public int OooO0o(@InterfaceC0711Ka DB db) {
        return OooO0Oo(db, 0);
    }

    public int OooO0o0(@InterfaceC0711Ka DB db) {
        Integer num;
        if (db == null || (num = (Integer) db.OooO00o.get(OooO00o)) == null) {
            return 8;
        }
        return num.intValue();
    }

    public int OooO0oO(@InterfaceC0711Ka DB db) {
        return OooO0Oo(db, 1);
    }
}
