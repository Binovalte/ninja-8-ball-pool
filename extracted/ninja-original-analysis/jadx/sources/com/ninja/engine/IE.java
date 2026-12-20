package com.ninja.engine;

import android.net.Uri;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nUri.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Uri.kt\nandroidx/core/net/UriKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n1#2:47\n*E\n"})
public final class IE {
    @InterfaceC1993ka
    public static final File OooO00o(@InterfaceC1993ka Uri uri) {
        if (!C4897ooooo0.OooO0oO(uri.getScheme(), "file")) {
            throw new IllegalArgumentException(("Uri lacks 'file' scheme: " + uri).toString());
        }
        String path = uri.getPath();
        if (path != null) {
            return new File(path);
        }
        throw new IllegalArgumentException(("Uri path is null: " + uri).toString());
    }

    @InterfaceC1993ka
    public static final Uri OooO0O0(@InterfaceC1993ka File file) {
        return Uri.fromFile(file);
    }

    @InterfaceC1993ka
    public static final Uri OooO0OO(@InterfaceC1993ka String str) {
        return Uri.parse(str);
    }
}
