package com.ninja.engine;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.OperationCanceledException;

/* JADX INFO: renamed from: com.ninja.engine.oO0O0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3273oO0O0O {
    @InterfaceC0711Ka
    public static Cursor OooO00o(@InterfaceC1485da ContentResolver contentResolver, @InterfaceC1485da Uri uri, @InterfaceC0711Ka String[] strArr, @InterfaceC0711Ka String str, @InterfaceC0711Ka String[] strArr2, @InterfaceC0711Ka String str2, @InterfaceC0711Ka CancellationSignal cancellationSignal) throws Exception {
        try {
            return contentResolver.query(uri, strArr, str, strArr2, str2, cancellationSignal);
        } catch (Exception e) {
            if (e instanceof OperationCanceledException) {
                throw new C5031qc();
            }
            throw e;
        }
    }

    @InterfaceC0711Ka
    @Deprecated
    public static Cursor OooO0O0(@InterfaceC1485da ContentResolver contentResolver, @InterfaceC1485da Uri uri, @InterfaceC0711Ka String[] strArr, @InterfaceC0711Ka String str, @InterfaceC0711Ka String[] strArr2, @InterfaceC0711Ka String str2, @InterfaceC0711Ka C2905o0o00oo0 c2905o0o00oo0) {
        return OooO00o(contentResolver, uri, strArr, str, strArr2, str2, c2905o0o00oo0 != null ? (CancellationSignal) c2905o0o00oo0.OooO0O0() : null);
    }
}
