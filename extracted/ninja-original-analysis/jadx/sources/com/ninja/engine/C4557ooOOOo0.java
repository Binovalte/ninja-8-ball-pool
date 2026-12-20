package com.ninja.engine;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.net.Uri;

/* JADX INFO: renamed from: com.ninja.engine.ooOOOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ClassVerificationFailure"})
public final class C4557ooOOOo0 {
    @InterfaceC1300am(26)
    @InterfaceC1993ka
    public static final Icon OooO00o(@InterfaceC1993ka Bitmap bitmap) {
        return Icon.createWithAdaptiveBitmap(bitmap);
    }

    @InterfaceC1300am(26)
    @InterfaceC1993ka
    public static final Icon OooO0O0(@InterfaceC1993ka Bitmap bitmap) {
        return Icon.createWithBitmap(bitmap);
    }

    @InterfaceC1300am(26)
    @InterfaceC1993ka
    public static final Icon OooO0OO(@InterfaceC1993ka Uri uri) {
        return Icon.createWithContentUri(uri);
    }

    @InterfaceC1300am(26)
    @InterfaceC1993ka
    public static final Icon OooO0Oo(@InterfaceC1993ka byte[] bArr) {
        return Icon.createWithData(bArr, 0, bArr.length);
    }
}
