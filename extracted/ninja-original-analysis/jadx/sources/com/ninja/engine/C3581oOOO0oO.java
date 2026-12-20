package com.ninja.engine;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.ninja.engine.oOOO0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(19)
public class C3581oOOO0oO {
    public static final String OooO00o = "DocumentFile";
    public static final int OooO0O0 = 512;

    public static boolean OooO(Context context, Uri uri) {
        return "vnd.android.document/directory".equals(OooO0oO(context, uri));
    }

    public static boolean OooO00o(Context context, Uri uri) {
        return context.checkCallingOrSelfUriPermission(uri, 1) == 0 && !TextUtils.isEmpty(OooO0oO(context, uri));
    }

    public static boolean OooO0O0(Context context, Uri uri) {
        if (context.checkCallingOrSelfUriPermission(uri, 2) != 0) {
            return false;
        }
        String strOooO0oO = OooO0oO(context, uri);
        int iOooOOO = OooOOO(context, uri, "flags", 0);
        if (TextUtils.isEmpty(strOooO0oO)) {
            return false;
        }
        if ((iOooOOO & 4) != 0) {
            return true;
        }
        if (!"vnd.android.document/directory".equals(strOooO0oO) || (iOooOOO & 8) == 0) {
            return (TextUtils.isEmpty(strOooO0oO) || (iOooOOO & 2) == 0) ? false : true;
        }
        return true;
    }

    public static void OooO0OO(@InterfaceC0711Ka AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static boolean OooO0Oo(Context context, Uri uri) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = context.getContentResolver().query(uri, new String[]{"document_id"}, null, null, null);
            return cursorQuery.getCount() > 0;
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append("Failed query: ");
            sb.append(e);
            return false;
        } finally {
            OooO0OO(cursorQuery);
        }
    }

    @InterfaceC0711Ka
    public static String OooO0o(Context context, Uri uri) {
        return OooOOOo(context, uri, "_display_name", null);
    }

    public static long OooO0o0(Context context, Uri uri) {
        return OooOOOO(context, uri, "flags", 0L);
    }

    @InterfaceC0711Ka
    public static String OooO0oO(Context context, Uri uri) {
        return OooOOOo(context, uri, "mime_type", null);
    }

    @InterfaceC0711Ka
    public static String OooO0oo(Context context, Uri uri) {
        String strOooO0oO = OooO0oO(context, uri);
        if ("vnd.android.document/directory".equals(strOooO0oO)) {
            return null;
        }
        return strOooO0oO;
    }

    public static boolean OooOO0(Context context, Uri uri) {
        String strOooO0oO = OooO0oO(context, uri);
        return ("vnd.android.document/directory".equals(strOooO0oO) || TextUtils.isEmpty(strOooO0oO)) ? false : true;
    }

    public static boolean OooOO0O(Context context, Uri uri) {
        return DocumentsContract.isDocumentUri(context, uri) && (OooO0o0(context, uri) & 512) != 0;
    }

    public static long OooOO0o(Context context, Uri uri) {
        return OooOOOO(context, uri, "last_modified", 0L);
    }

    public static int OooOOO(Context context, Uri uri, String str, int i) {
        return (int) OooOOOO(context, uri, str, i);
    }

    public static long OooOOO0(Context context, Uri uri) {
        return OooOOOO(context, uri, "_size", 0L);
    }

    public static long OooOOOO(Context context, Uri uri, String str, long j) {
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, new String[]{str}, null, null, null);
            return (!cursorQuery.moveToFirst() || cursorQuery.isNull(0)) ? j : cursorQuery.getLong(0);
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append("Failed query: ");
            sb.append(e);
            return j;
        } finally {
            OooO0OO(cursorQuery);
        }
    }

    @InterfaceC0711Ka
    public static String OooOOOo(Context context, Uri uri, String str, @InterfaceC0711Ka String str2) {
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, new String[]{str}, null, null, null);
            return (!cursorQuery.moveToFirst() || cursorQuery.isNull(0)) ? str2 : cursorQuery.getString(0);
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append("Failed query: ");
            sb.append(e);
            return str2;
        } finally {
            OooO0OO(cursorQuery);
        }
    }
}
