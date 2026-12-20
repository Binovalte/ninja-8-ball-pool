package com.ninja.engine;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: renamed from: com.ninja.engine.cw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1441cw<Data> implements G6<String, Data> {
    public final G6<Uri, Data> OooO00o;

    public C1441cw(G6<Uri, Data> g6) {
        this.OooO00o = g6;
    }

    public static Uri OooO0o(String str) {
        return Uri.fromFile(new File(str));
    }

    @InterfaceC0711Ka
    public static Uri OooO0o0(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) != '/') {
            Uri uri = Uri.parse(str);
            if (uri.getScheme() != null) {
                return uri;
            }
        }
        return OooO0o(str);
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public G6.OooO00o<Data> OooO0O0(@InterfaceC1485da String str, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        Uri uriOooO0o0 = OooO0o0(str);
        if (uriOooO0o0 == null || !this.OooO00o.OooO00o(uriOooO0o0)) {
            return null;
        }
        return this.OooO00o.OooO0O0(uriOooO0o0, i, i2, c0466Bc);
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO00o(@InterfaceC1485da String str) {
        return true;
    }

    /* JADX INFO: renamed from: com.ninja.engine.cw$OooO00o */
    public static final class OooO00o implements H6<String, AssetFileDescriptor> {
        @Override // com.ninja.engine.H6
        public G6<String, AssetFileDescriptor> OooO0o0(@InterfaceC1485da B7 b7) {
            return new C1441cw(b7.OooO0Oo(Uri.class, AssetFileDescriptor.class));
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.cw$OooO0O0 */
    public static class OooO0O0 implements H6<String, ParcelFileDescriptor> {
        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<String, ParcelFileDescriptor> OooO0o0(@InterfaceC1485da B7 b7) {
            return new C1441cw(b7.OooO0Oo(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.cw$OooO0OO */
    public static class OooO0OO implements H6<String, InputStream> {
        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<String, InputStream> OooO0o0(@InterfaceC1485da B7 b7) {
            return new C1441cw(b7.OooO0Oo(Uri.class, InputStream.class));
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }
}
