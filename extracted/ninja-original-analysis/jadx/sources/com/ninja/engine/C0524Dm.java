package com.ninja.engine;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.Dm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0524Dm implements InterfaceC0478Bm<Uri, Drawable> {
    public static final int OooO = 0;
    public static final C5293uc<Resources.Theme> OooO0O0 = C5293uc.OooO0o("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme");
    public static final String OooO0OO = "android";
    public static final int OooO0Oo = 0;
    public static final int OooO0o = 0;
    public static final int OooO0o0 = 2;
    public static final int OooO0oO = 1;
    public static final int OooO0oo = 1;
    public final Context OooO00o;

    public C0524Dm(Context context) {
        this.OooO00o = context.getApplicationContext();
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    @InterfaceC0711Ka
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public InterfaceC5371vm<Drawable> OooO00o(@InterfaceC1485da Uri uri, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            Context contextOooO0Oo = OooO0Oo(uri, authority);
            int iOooO0oO = OooO0oO(contextOooO0Oo, uri);
            Resources.Theme theme = ((String) C1760hh.OooO0o0(authority)).equals(this.OooO00o.getPackageName()) ? (Resources.Theme) c0466Bc.OooO0OO(OooO0O0) : null;
            return C1560ea.OooO0o0(theme == null ? C3608oOOOOooO.OooO0O0(this.OooO00o, contextOooO0Oo, iOooO0oO) : C3608oOOOOooO.OooO00o(this.OooO00o, iOooO0oO, theme));
        }
        throw new IllegalStateException("Package name for " + uri + " is null or empty");
    }

    @InterfaceC1485da
    public final Context OooO0Oo(Uri uri, @InterfaceC1485da String str) {
        if (str.equals(this.OooO00o.getPackageName())) {
            return this.OooO00o;
        }
        try {
            return this.OooO00o.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            if (str.contains(this.OooO00o.getPackageName())) {
                return this.OooO00o;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e);
        }
    }

    @InterfaceC3612oOOOo00
    public final int OooO0o(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, OooO0OO);
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException("Failed to find resource id for: " + uri);
    }

    @InterfaceC3612oOOOo00
    public final int OooO0o0(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e);
        }
    }

    @InterfaceC3612oOOOo00
    public final int OooO0oO(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return OooO0o(context, uri);
        }
        if (pathSegments.size() == 1) {
            return OooO0o0(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    /* JADX INFO: renamed from: OooO0oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO0O0(@InterfaceC1485da Uri uri, @InterfaceC1485da C0466Bc c0466Bc) {
        String scheme = uri.getScheme();
        return scheme != null && scheme.equals("android.resource");
    }
}
