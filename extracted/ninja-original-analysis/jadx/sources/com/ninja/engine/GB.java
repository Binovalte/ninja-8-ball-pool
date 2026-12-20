package com.ninja.engine;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public class GB extends AbstractC3582oOOO0oO0 {
    public Context OooO0OO;
    public Uri OooO0Oo;

    public GB(@InterfaceC0711Ka AbstractC3582oOOO0oO0 abstractC3582oOOO0oO0, Context context, Uri uri) {
        super(abstractC3582oOOO0oO0);
        this.OooO0OO = context;
        this.OooO0Oo = uri;
    }

    @InterfaceC0711Ka
    public static Uri OooOo(Context context, Uri uri, String str, String str2) {
        try {
            return DocumentsContract.createDocument(context.getContentResolver(), uri, str, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void OooOo0o(@InterfaceC0711Ka AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooO00o() {
        return C3581oOOO0oO.OooO00o(this.OooO0OO, this.OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooO0O0() {
        return C3581oOOO0oO.OooO0O0(this.OooO0OO, this.OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    @InterfaceC0711Ka
    public AbstractC3582oOOO0oO0 OooO0OO(String str) {
        Uri uriOooOo = OooOo(this.OooO0OO, this.OooO0Oo, "vnd.android.document/directory", str);
        if (uriOooOo != null) {
            return new GB(this, this.OooO0OO, uriOooOo);
        }
        return null;
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    @InterfaceC0711Ka
    public AbstractC3582oOOO0oO0 OooO0Oo(String str, String str2) {
        Uri uriOooOo = OooOo(this.OooO0OO, this.OooO0Oo, str, str2);
        if (uriOooOo != null) {
            return new GB(this, this.OooO0OO, uriOooOo);
        }
        return null;
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooO0o() {
        return C3581oOOO0oO.OooO0Oo(this.OooO0OO, this.OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooO0o0() {
        try {
            return DocumentsContract.deleteDocument(this.OooO0OO.getContentResolver(), this.OooO0Oo);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    @InterfaceC0711Ka
    public String OooOO0O() {
        return C3581oOOO0oO.OooO0o(this.OooO0OO, this.OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public Uri OooOOO() {
        return this.OooO0Oo;
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    @InterfaceC0711Ka
    public String OooOOO0() {
        return C3581oOOO0oO.OooO0oo(this.OooO0OO, this.OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooOOOO() {
        return C3581oOOO0oO.OooO(this.OooO0OO, this.OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooOOo() {
        return C3581oOOO0oO.OooOO0O(this.OooO0OO, this.OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooOOo0() {
        return C3581oOOO0oO.OooOO0(this.OooO0OO, this.OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public long OooOOoo() {
        return C3581oOOO0oO.OooOO0o(this.OooO0OO, this.OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public AbstractC3582oOOO0oO0[] OooOo0() {
        ContentResolver contentResolver = this.OooO0OO.getContentResolver();
        Uri uri = this.OooO0Oo;
        Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri));
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = contentResolver.query(uriBuildChildDocumentsUriUsingTree, new String[]{"document_id"}, null, null, null);
                while (cursorQuery.moveToNext()) {
                    arrayList.add(DocumentsContract.buildDocumentUriUsingTree(this.OooO0Oo, cursorQuery.getString(0)));
                }
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder();
                sb.append("Failed query: ");
                sb.append(e);
            }
            OooOo0o(cursorQuery);
            Uri[] uriArr = (Uri[]) arrayList.toArray(new Uri[arrayList.size()]);
            AbstractC3582oOOO0oO0[] abstractC3582oOOO0oO0Arr = new AbstractC3582oOOO0oO0[uriArr.length];
            for (int i = 0; i < uriArr.length; i++) {
                abstractC3582oOOO0oO0Arr[i] = new GB(this, this.OooO0OO, uriArr[i]);
            }
            return abstractC3582oOOO0oO0Arr;
        } catch (Throwable th) {
            OooOo0o(cursorQuery);
            throw th;
        }
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public long OooOo00() {
        return C3581oOOO0oO.OooOOO0(this.OooO0OO, this.OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooOo0O(String str) {
        try {
            Uri uriRenameDocument = DocumentsContract.renameDocument(this.OooO0OO.getContentResolver(), this.OooO0Oo, str);
            if (uriRenameDocument != null) {
                this.OooO0Oo = uriRenameDocument;
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
