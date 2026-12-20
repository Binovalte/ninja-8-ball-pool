package com.ninja.engine;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.ninja.engine.nz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2224nz implements InterfaceC3414oO0oOo0<InputStream> {
    public static final String OooOo0O = "MediaStoreThumbFetcher";
    public final Uri OooOOoo;
    public InputStream OooOo0;
    public final C5137rz OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.nz$OooO00o */
    public static class OooO00o implements InterfaceC4992pz {
        public static final String[] OooO0O0 = {"_data"};
        public static final String OooO0OO = "kind = 1 AND image_id = ?";
        public final ContentResolver OooO00o;

        public OooO00o(ContentResolver contentResolver) {
            this.OooO00o = contentResolver;
        }

        @Override // com.ninja.engine.InterfaceC4992pz
        public Cursor OooO00o(Uri uri) {
            return this.OooO00o.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, OooO0O0, OooO0OO, new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.nz$OooO0O0 */
    public static class OooO0O0 implements InterfaceC4992pz {
        public static final String[] OooO0O0 = {"_data"};
        public static final String OooO0OO = "kind = 1 AND video_id = ?";
        public final ContentResolver OooO00o;

        public OooO0O0(ContentResolver contentResolver) {
            this.OooO00o = contentResolver;
        }

        @Override // com.ninja.engine.InterfaceC4992pz
        public Cursor OooO00o(Uri uri) {
            return this.OooO00o.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, OooO0O0, OooO0OO, new String[]{uri.getLastPathSegment()}, null);
        }
    }

    @PH
    public C2224nz(Uri uri, C5137rz c5137rz) {
        this.OooOOoo = uri;
        this.OooOo00 = c5137rz;
    }

    public static C2224nz OooO0OO(Context context, Uri uri, InterfaceC4992pz interfaceC4992pz) {
        return new C2224nz(uri, new C5137rz(com.bumptech.glide.OooO00o.OooO0o0(context).OooOOO().OooO0oO(), interfaceC4992pz, com.bumptech.glide.OooO00o.OooO0o0(context).OooO0oO(), context.getContentResolver()));
    }

    public static C2224nz OooO0o0(Context context, Uri uri) {
        return OooO0OO(context, uri, new OooO00o(context.getContentResolver()));
    }

    public static C2224nz OooO0oO(Context context, Uri uri) {
        return OooO0OO(context, uri, new OooO0O0(context.getContentResolver()));
    }

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0
    @InterfaceC1485da
    public Class<InputStream> OooO00o() {
        return InputStream.class;
    }

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0
    public void OooO0O0() {
        InputStream inputStream = this.OooOo0;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0
    @InterfaceC1485da
    public EnumC3413oO0oOo OooO0Oo() {
        return EnumC3413oO0oOo.LOCAL;
    }

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0
    public void OooO0o(@InterfaceC1485da EnumC0594Gh enumC0594Gh, @InterfaceC1485da InterfaceC3414oO0oOo0.OooO00o<? super InputStream> oooO00o) throws Throwable {
        try {
            InputStream inputStreamOooO0oo = OooO0oo();
            this.OooOo0 = inputStreamOooO0oo;
            oooO00o.OooO0o0(inputStreamOooO0oo);
        } catch (FileNotFoundException e) {
            Log.isLoggable(OooOo0O, 3);
            oooO00o.OooO0OO(e);
        }
    }

    public final InputStream OooO0oo() throws Throwable {
        InputStream inputStreamOooO0Oo = this.OooOo00.OooO0Oo(this.OooOOoo);
        int iOooO00o = inputStreamOooO0Oo != null ? this.OooOo00.OooO00o(this.OooOOoo) : -1;
        return iOooO00o != -1 ? new C3860oOoOOoOO(inputStreamOooO0Oo, iOooO00o) : inputStreamOooO0Oo;
    }

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0
    public void cancel() {
    }
}
