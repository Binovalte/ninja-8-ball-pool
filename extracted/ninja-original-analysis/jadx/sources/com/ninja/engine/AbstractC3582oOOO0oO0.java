package com.ninja.engine;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import java.io.File;

/* JADX INFO: renamed from: com.ninja.engine.oOOO0oO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3582oOOO0oO0 {
    public static final String OooO0O0 = "DocumentFile";

    @InterfaceC0711Ka
    public final AbstractC3582oOOO0oO0 OooO00o;

    public AbstractC3582oOOO0oO0(@InterfaceC0711Ka AbstractC3582oOOO0oO0 abstractC3582oOOO0oO0) {
        this.OooO00o = abstractC3582oOOO0oO0;
    }

    @InterfaceC0711Ka
    public static AbstractC3582oOOO0oO0 OooO(@InterfaceC1485da Context context, @InterfaceC1485da Uri uri) {
        return new C5190st(null, context, uri);
    }

    @InterfaceC1485da
    public static AbstractC3582oOOO0oO0 OooO0oo(@InterfaceC1485da File file) {
        return new C0576Fk(null, file);
    }

    @InterfaceC0711Ka
    public static AbstractC3582oOOO0oO0 OooOO0(@InterfaceC1485da Context context, @InterfaceC1485da Uri uri) {
        return new GB(null, context, DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri)));
    }

    public static boolean OooOOOo(@InterfaceC1485da Context context, @InterfaceC0711Ka Uri uri) {
        return DocumentsContract.isDocumentUri(context, uri);
    }

    public abstract boolean OooO00o();

    public abstract boolean OooO0O0();

    @InterfaceC0711Ka
    public abstract AbstractC3582oOOO0oO0 OooO0OO(@InterfaceC1485da String str);

    @InterfaceC0711Ka
    public abstract AbstractC3582oOOO0oO0 OooO0Oo(@InterfaceC1485da String str, @InterfaceC1485da String str2);

    public abstract boolean OooO0o();

    public abstract boolean OooO0o0();

    @InterfaceC0711Ka
    public AbstractC3582oOOO0oO0 OooO0oO(@InterfaceC1485da String str) {
        for (AbstractC3582oOOO0oO0 abstractC3582oOOO0oO0 : OooOo0()) {
            if (str.equals(abstractC3582oOOO0oO0.OooOO0O())) {
                return abstractC3582oOOO0oO0;
            }
        }
        return null;
    }

    @InterfaceC0711Ka
    public abstract String OooOO0O();

    @InterfaceC0711Ka
    public AbstractC3582oOOO0oO0 OooOO0o() {
        return this.OooO00o;
    }

    @InterfaceC1485da
    public abstract Uri OooOOO();

    @InterfaceC0711Ka
    public abstract String OooOOO0();

    public abstract boolean OooOOOO();

    public abstract boolean OooOOo();

    public abstract boolean OooOOo0();

    public abstract long OooOOoo();

    @InterfaceC1485da
    public abstract AbstractC3582oOOO0oO0[] OooOo0();

    public abstract long OooOo00();

    public abstract boolean OooOo0O(@InterfaceC1485da String str);
}
