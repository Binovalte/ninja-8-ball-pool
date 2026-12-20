package com.ninja.engine;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes.dex */
public final class N5 implements G6<Uri, File> {
    public final Context OooO00o;

    public N5(Context context) {
        this.OooO00o = context;
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public G6.OooO00o<File> OooO0O0(@InterfaceC1485da Uri uri, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        return new G6.OooO00o<>(new C4015ob(uri), new OooO0O0(this.OooO00o, uri));
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO00o(@InterfaceC1485da Uri uri) {
        return Q5.OooO0OO(uri);
    }

    public static final class OooO00o implements H6<Uri, File> {
        public final Context OooO00o;

        public OooO00o(Context context) {
            this.OooO00o = context;
        }

        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<Uri, File> OooO0o0(B7 b7) {
            return new N5(this.OooO00o);
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }

    public static class OooO0O0 implements InterfaceC3414oO0oOo0<File> {
        public static final String[] OooOo0 = {"_data"};
        public final Context OooOOoo;
        public final Uri OooOo00;

        public OooO0O0(Context context, Uri uri) {
            this.OooOOoo = context;
            this.OooOo00 = uri;
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        @InterfaceC1485da
        public Class<File> OooO00o() {
            return File.class;
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        @InterfaceC1485da
        public EnumC3413oO0oOo OooO0Oo() {
            return EnumC3413oO0oOo.LOCAL;
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void OooO0o(@InterfaceC1485da EnumC0594Gh enumC0594Gh, @InterfaceC1485da InterfaceC3414oO0oOo0.OooO00o<? super File> oooO00o) {
            Cursor cursorQuery = this.OooOOoo.getContentResolver().query(this.OooOo00, OooOo0, null, null, null);
            String string = null;
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                    cursorQuery.close();
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            if (!TextUtils.isEmpty(string)) {
                oooO00o.OooO0o0(new File(string));
                return;
            }
            oooO00o.OooO0OO(new FileNotFoundException("Failed to find file path for: " + this.OooOo00));
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void OooO0O0() {
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void cancel() {
        }
    }
}
