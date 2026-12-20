package com.ninja.engine;

import android.content.ContentValues;

/* JADX INFO: renamed from: com.ninja.engine.oO0O0OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3275oO0O0OO {
    @InterfaceC1993ka
    public static final ContentValues OooO00o(@InterfaceC1993ka C1996kd<String, ? extends Object>... c1996kdArr) {
        ContentValues contentValues = new ContentValues(c1996kdArr.length);
        for (C1996kd<String, ? extends Object> c1996kd : c1996kdArr) {
            String strOooO00o = c1996kd.OooO00o();
            Object objOooO0O0 = c1996kd.OooO0O0();
            if (objOooO0O0 == null) {
                contentValues.putNull(strOooO00o);
            } else if (objOooO0O0 instanceof String) {
                contentValues.put(strOooO00o, (String) objOooO0O0);
            } else if (objOooO0O0 instanceof Integer) {
                contentValues.put(strOooO00o, (Integer) objOooO0O0);
            } else if (objOooO0O0 instanceof Long) {
                contentValues.put(strOooO00o, (Long) objOooO0O0);
            } else if (objOooO0O0 instanceof Boolean) {
                contentValues.put(strOooO00o, (Boolean) objOooO0O0);
            } else if (objOooO0O0 instanceof Float) {
                contentValues.put(strOooO00o, (Float) objOooO0O0);
            } else if (objOooO0O0 instanceof Double) {
                contentValues.put(strOooO00o, (Double) objOooO0O0);
            } else if (objOooO0O0 instanceof byte[]) {
                contentValues.put(strOooO00o, (byte[]) objOooO0O0);
            } else if (objOooO0O0 instanceof Byte) {
                contentValues.put(strOooO00o, (Byte) objOooO0O0);
            } else {
                if (!(objOooO0O0 instanceof Short)) {
                    throw new IllegalArgumentException("Illegal value type " + objOooO0O0.getClass().getCanonicalName() + " for key \"" + strOooO00o + KC.OooO0O0);
                }
                contentValues.put(strOooO00o, (Short) objOooO0O0);
            }
        }
        return contentValues;
    }
}
