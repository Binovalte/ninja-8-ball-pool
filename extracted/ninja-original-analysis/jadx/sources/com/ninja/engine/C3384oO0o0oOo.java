package com.ninja.engine;

import android.database.Cursor;

/* JADX INFO: renamed from: com.ninja.engine.oO0o0oOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3384oO0o0oOo {
    @InterfaceC0687Ja
    public static final byte[] OooO00o(@InterfaceC1993ka Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return cursor.getBlob(i);
    }

    @InterfaceC0687Ja
    public static final Double OooO0O0(@InterfaceC1993ka Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return Double.valueOf(cursor.getDouble(i));
    }

    @InterfaceC0687Ja
    public static final Float OooO0OO(@InterfaceC1993ka Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return Float.valueOf(cursor.getFloat(i));
    }

    @InterfaceC0687Ja
    public static final Integer OooO0Oo(@InterfaceC1993ka Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return Integer.valueOf(cursor.getInt(i));
    }

    @InterfaceC0687Ja
    public static final Short OooO0o(@InterfaceC1993ka Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return Short.valueOf(cursor.getShort(i));
    }

    @InterfaceC0687Ja
    public static final Long OooO0o0(@InterfaceC1993ka Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i));
    }

    @InterfaceC0687Ja
    public static final String OooO0oO(@InterfaceC1993ka Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return cursor.getString(i);
    }
}
