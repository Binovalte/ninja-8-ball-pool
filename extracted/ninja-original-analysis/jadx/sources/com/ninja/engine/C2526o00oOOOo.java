package com.ninja.engine;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.o00oOOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2526o00oOOOo implements InterfaceC3425oO0oo {
    public static final String OooO0O0 = "prdownloader";
    public final SQLiteDatabase OooO00o;

    public C2526o00oOOOo(Context context) {
        this.OooO00o = new C3417oO0oOoO(context).getWritableDatabase();
    }

    @Override // com.ninja.engine.InterfaceC3425oO0oo
    public void OooO00o(int i, long j, long j2) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(C3588oOOOO00.OooOOOO, Long.valueOf(j));
            contentValues.put(C3588oOOOO00.OooOOOo, Long.valueOf(j2));
            this.OooO00o.update(OooO0O0, contentValues, "id = ? ", new String[]{String.valueOf(i)});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ninja.engine.InterfaceC3425oO0oo
    public void OooO0O0(C3588oOOOO00 c3588oOOOO00) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(c3588oOOOO00.OooO0o0()));
            contentValues.put("url", c3588oOOOO00.OooO0oo());
            contentValues.put(C3588oOOOO00.OooOO0O, c3588oOOOO00.OooO0OO());
            contentValues.put(C3588oOOOO00.OooOO0o, c3588oOOOO00.OooO00o());
            contentValues.put(C3588oOOOO00.OooOOO0, c3588oOOOO00.OooO0Oo());
            contentValues.put(C3588oOOOO00.OooOOO, Long.valueOf(c3588oOOOO00.OooO0oO()));
            contentValues.put(C3588oOOOO00.OooOOOO, Long.valueOf(c3588oOOOO00.OooO0O0()));
            contentValues.put(C3588oOOOO00.OooOOOo, Long.valueOf(c3588oOOOO00.OooO0o()));
            this.OooO00o.insert(OooO0O0, null, contentValues);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ninja.engine.InterfaceC3425oO0oo
    public List<C3588oOOOO00> OooO0OO(int i) {
        ArrayList arrayList = new ArrayList();
        long j = ((long) (i * Gz.OooO0Oo)) * 1000;
        Cursor cursorRawQuery = null;
        try {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                cursorRawQuery = this.OooO00o.rawQuery("SELECT * FROM prdownloader WHERE last_modified_at <= " + jCurrentTimeMillis, null);
                if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                    do {
                        C3588oOOOO00 c3588oOOOO00 = new C3588oOOOO00();
                        c3588oOOOO00.OooOOO0(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("id")));
                        c3588oOOOO00.OooOOOo(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("url")));
                        c3588oOOOO00.OooOO0O(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(C3588oOOOO00.OooOO0O)));
                        c3588oOOOO00.OooO(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(C3588oOOOO00.OooOO0o)));
                        c3588oOOOO00.OooOO0o(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(C3588oOOOO00.OooOOO0)));
                        c3588oOOOO00.OooOOOO(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex(C3588oOOOO00.OooOOO)));
                        c3588oOOOO00.OooOO0(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex(C3588oOOOO00.OooOOOO)));
                        c3588oOOOO00.OooOOO(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex(C3588oOOOO00.OooOOOo)));
                        arrayList.add(c3588oOOOO00);
                    } while (cursorRawQuery.moveToNext());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return arrayList;
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC3425oO0oo
    public void OooO0Oo(C3588oOOOO00 c3588oOOOO00) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("url", c3588oOOOO00.OooO0oo());
            contentValues.put(C3588oOOOO00.OooOO0O, c3588oOOOO00.OooO0OO());
            contentValues.put(C3588oOOOO00.OooOO0o, c3588oOOOO00.OooO00o());
            contentValues.put(C3588oOOOO00.OooOOO0, c3588oOOOO00.OooO0Oo());
            contentValues.put(C3588oOOOO00.OooOOO, Long.valueOf(c3588oOOOO00.OooO0oO()));
            contentValues.put(C3588oOOOO00.OooOOOO, Long.valueOf(c3588oOOOO00.OooO0O0()));
            contentValues.put(C3588oOOOO00.OooOOOo, Long.valueOf(c3588oOOOO00.OooO0o()));
            this.OooO00o.update(OooO0O0, contentValues, "id = ? ", new String[]{String.valueOf(c3588oOOOO00.OooO0o0())});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.ninja.engine.oOOOO00] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    @Override // com.ninja.engine.InterfaceC3425oO0oo
    public C3588oOOOO00 OooO0o0(int i) throws Throwable {
        C3588oOOOO00 c3588oOOOO00;
        ?? r0 = 0;
        r0 = 0;
        r0 = 0;
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = this.OooO00o.rawQuery("SELECT * FROM prdownloader WHERE id = " + i, null);
                if (cursorRawQuery != null) {
                    try {
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                                c3588oOOOO00 = new C3588oOOOO00();
                                try {
                                    c3588oOOOO00.OooOOO0(i);
                                    c3588oOOOO00.OooOOOo(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("url")));
                                    c3588oOOOO00.OooOO0O(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(C3588oOOOO00.OooOO0O)));
                                    c3588oOOOO00.OooO(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(C3588oOOOO00.OooOO0o)));
                                    c3588oOOOO00.OooOO0o(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(C3588oOOOO00.OooOOO0)));
                                    c3588oOOOO00.OooOOOO(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex(C3588oOOOO00.OooOOO)));
                                    c3588oOOOO00.OooOO0(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex(C3588oOOOO00.OooOOOO)));
                                    c3588oOOOO00.OooOOO(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex(C3588oOOOO00.OooOOOo)));
                                    r0 = c3588oOOOO00;
                                } catch (Exception e) {
                                    e = e;
                                    cursor = cursorRawQuery;
                                    e.printStackTrace();
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    r0 = c3588oOOOO00;
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            c3588oOOOO00 = null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        r0 = cursorRawQuery;
                        if (r0 != 0) {
                            r0.close();
                        }
                        throw th;
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
            c3588oOOOO00 = null;
        }
        return r0;
    }

    @Override // com.ninja.engine.InterfaceC3425oO0oo
    public void clear() {
        try {
            this.OooO00o.delete(OooO0O0, null, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ninja.engine.InterfaceC3425oO0oo
    public void remove(int i) {
        try {
            this.OooO00o.execSQL("DELETE FROM prdownloader WHERE id = " + i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
