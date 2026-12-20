package com.ninja.engine;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.DocumentsContract;
import java.io.FileNotFoundException;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oOOO0ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3586oOOO0ooo {
    public static final String OooO00o = "tree";

    /* JADX INFO: renamed from: com.ninja.engine.oOOO0ooo$OooO00o */
    public static final class OooO00o {
        public static final int OooO00o = 512;
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOO0ooo$OooO0O0 */
    @InterfaceC1300am(21)
    public static class OooO0O0 {
        public static Uri OooO00o(String str, String str2) {
            return DocumentsContract.buildChildDocumentsUri(str, str2);
        }

        public static Uri OooO0O0(Uri uri, String str) {
            return DocumentsContract.buildChildDocumentsUriUsingTree(uri, str);
        }

        public static Uri OooO0OO(Uri uri, String str) {
            return DocumentsContract.buildDocumentUriUsingTree(uri, str);
        }

        public static Uri OooO0Oo(String str, String str2) {
            return DocumentsContract.buildTreeDocumentUri(str, str2);
        }

        public static String OooO0o(Uri uri) {
            return DocumentsContract.getTreeDocumentId(uri);
        }

        public static Uri OooO0o0(ContentResolver contentResolver, Uri uri, String str, String str2) throws FileNotFoundException {
            return DocumentsContract.createDocument(contentResolver, uri, str, str2);
        }

        public static Uri OooO0oO(@InterfaceC1485da ContentResolver contentResolver, @InterfaceC1485da Uri uri, @InterfaceC1485da String str) throws FileNotFoundException {
            return DocumentsContract.renameDocument(contentResolver, uri, str);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOO0ooo$OooO0OO */
    @InterfaceC1300am(24)
    public static class OooO0OO {
        public static boolean OooO00o(@InterfaceC1485da Uri uri) {
            return DocumentsContract.isTreeUri(uri);
        }

        public static boolean OooO0O0(ContentResolver contentResolver, Uri uri, Uri uri2) throws FileNotFoundException {
            return DocumentsContract.removeDocument(contentResolver, uri, uri2);
        }
    }

    public static boolean OooO(@InterfaceC1485da Context context, @InterfaceC0711Ka Uri uri) {
        return DocumentsContract.isDocumentUri(context, uri);
    }

    @InterfaceC0711Ka
    public static Uri OooO00o(@InterfaceC1485da String str, @InterfaceC0711Ka String str2) {
        return OooO0O0.OooO00o(str, str2);
    }

    @InterfaceC0711Ka
    public static Uri OooO0O0(@InterfaceC1485da Uri uri, @InterfaceC1485da String str) {
        return OooO0O0.OooO0O0(uri, str);
    }

    @InterfaceC0711Ka
    public static Uri OooO0OO(@InterfaceC1485da String str, @InterfaceC1485da String str2) {
        return DocumentsContract.buildDocumentUri(str, str2);
    }

    @InterfaceC0711Ka
    public static Uri OooO0Oo(@InterfaceC1485da Uri uri, @InterfaceC1485da String str) {
        return OooO0O0.OooO0OO(uri, str);
    }

    @InterfaceC0711Ka
    public static Uri OooO0o(@InterfaceC1485da ContentResolver contentResolver, @InterfaceC1485da Uri uri, @InterfaceC1485da String str, @InterfaceC1485da String str2) throws FileNotFoundException {
        return OooO0O0.OooO0o0(contentResolver, uri, str, str2);
    }

    @InterfaceC0711Ka
    public static Uri OooO0o0(@InterfaceC1485da String str, @InterfaceC1485da String str2) {
        return OooO0O0.OooO0Oo(str, str2);
    }

    @InterfaceC0711Ka
    public static String OooO0oO(@InterfaceC1485da Uri uri) {
        return DocumentsContract.getDocumentId(uri);
    }

    @InterfaceC0711Ka
    public static String OooO0oo(@InterfaceC1485da Uri uri) {
        return OooO0O0.OooO0o(uri);
    }

    public static boolean OooOO0(@InterfaceC1485da Uri uri) {
        if (Build.VERSION.SDK_INT >= 24) {
            return OooO0OO.OooO00o(uri);
        }
        List<String> pathSegments = uri.getPathSegments();
        return pathSegments.size() >= 2 && OooO00o.equals(pathSegments.get(0));
    }

    public static boolean OooOO0O(@InterfaceC1485da ContentResolver contentResolver, @InterfaceC1485da Uri uri, @InterfaceC1485da Uri uri2) throws FileNotFoundException {
        return Build.VERSION.SDK_INT >= 24 ? OooO0OO.OooO0O0(contentResolver, uri, uri2) : DocumentsContract.deleteDocument(contentResolver, uri);
    }

    @InterfaceC0711Ka
    public static Uri OooOO0o(@InterfaceC1485da ContentResolver contentResolver, @InterfaceC1485da Uri uri, @InterfaceC1485da String str) throws FileNotFoundException {
        return OooO0O0.OooO0oO(contentResolver, uri, str);
    }
}
