package com.ninja.engine;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.Km, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0724Km<DataT> implements G6<Uri, DataT> {
    public static final int OooO0OO = 0;
    public static final String OooO0Oo = "ResourceUriLoader";
    public final Context OooO00o;
    public final G6<Integer, DataT> OooO0O0;

    public C0724Km(Context context, G6<Integer, DataT> g6) {
        this.OooO00o = context.getApplicationContext();
        this.OooO0O0 = g6;
    }

    public static H6<Uri, InputStream> OooO0o(Context context) {
        return new OooO0O0(context);
    }

    public static H6<Uri, AssetFileDescriptor> OooO0o0(Context context) {
        return new OooO00o(context);
    }

    @Override // com.ninja.engine.G6
    @InterfaceC0711Ka
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public G6.OooO00o<DataT> OooO0O0(@InterfaceC1485da Uri uri, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 1) {
            return OooO0oO(uri, i, i2, c0466Bc);
        }
        if (pathSegments.size() == 2) {
            return OooO0oo(uri, i, i2, c0466Bc);
        }
        if (!Log.isLoggable(OooO0Oo, 5)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Failed to parse resource uri: ");
        sb.append(uri);
        return null;
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO00o(@InterfaceC1485da Uri uri) {
        return "android.resource".equals(uri.getScheme()) && this.OooO00o.getPackageName().equals(uri.getAuthority());
    }

    @InterfaceC0711Ka
    public final G6.OooO00o<DataT> OooO0oO(@InterfaceC1485da Uri uri, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        try {
            int i3 = Integer.parseInt(uri.getPathSegments().get(0));
            if (i3 != 0) {
                return this.OooO0O0.OooO0O0(Integer.valueOf(i3), i, i2, c0466Bc);
            }
            if (Log.isLoggable(OooO0Oo, 5)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Failed to parse a valid non-0 resource id from: ");
                sb.append(uri);
            }
            return null;
        } catch (NumberFormatException unused) {
            if (Log.isLoggable(OooO0Oo, 5)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Failed to parse resource id from: ");
                sb2.append(uri);
            }
            return null;
        }
    }

    @InterfaceC0711Ka
    public final G6.OooO00o<DataT> OooO0oo(@InterfaceC1485da Uri uri, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        List<String> pathSegments = uri.getPathSegments();
        String str = pathSegments.get(0);
        int identifier = this.OooO00o.getResources().getIdentifier(pathSegments.get(1), str, this.OooO00o.getPackageName());
        if (identifier != 0) {
            return this.OooO0O0.OooO0O0(Integer.valueOf(identifier), i, i2, c0466Bc);
        }
        if (!Log.isLoggable(OooO0Oo, 5)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Failed to find resource id for: ");
        sb.append(uri);
        return null;
    }

    /* JADX INFO: renamed from: com.ninja.engine.Km$OooO00o */
    public static final class OooO00o implements H6<Uri, AssetFileDescriptor> {
        public final Context OooO00o;

        public OooO00o(Context context) {
            this.OooO00o = context;
        }

        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<Uri, AssetFileDescriptor> OooO0o0(@InterfaceC1485da B7 b7) {
            return new C0724Km(this.OooO00o, b7.OooO0Oo(Integer.class, AssetFileDescriptor.class));
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Km$OooO0O0 */
    public static final class OooO0O0 implements H6<Uri, InputStream> {
        public final Context OooO00o;

        public OooO0O0(Context context) {
            this.OooO00o = context;
        }

        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<Uri, InputStream> OooO0o0(@InterfaceC1485da B7 b7) {
            return new C0724Km(this.OooO00o, b7.OooO0Oo(Integer.class, InputStream.class));
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }
}
