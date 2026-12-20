package com.ninja.engine;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: renamed from: com.ninja.engine.Un, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1106Un {
    public static final <T> T OooO00o(@InterfaceC1993ka SQLiteDatabase sQLiteDatabase, boolean z, @InterfaceC1993ka InterfaceC4234oo0OO00<? super SQLiteDatabase, ? extends T> interfaceC4234oo0OO00) {
        if (z) {
            sQLiteDatabase.beginTransaction();
        } else {
            sQLiteDatabase.beginTransactionNonExclusive();
        }
        try {
            T tOooOoO = interfaceC4234oo0OO00.OooOoO(sQLiteDatabase);
            sQLiteDatabase.setTransactionSuccessful();
            return tOooOoO;
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            sQLiteDatabase.endTransaction();
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static /* synthetic */ Object OooO0O0(SQLiteDatabase sQLiteDatabase, boolean z, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if (z) {
            sQLiteDatabase.beginTransaction();
        } else {
            sQLiteDatabase.beginTransactionNonExclusive();
        }
        try {
            Object objOooOoO = interfaceC4234oo0OO00.OooOoO(sQLiteDatabase);
            sQLiteDatabase.setTransactionSuccessful();
            return objOooOoO;
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            sQLiteDatabase.endTransaction();
            C4631ooOoO000.OooO0OO(1);
        }
    }
}
