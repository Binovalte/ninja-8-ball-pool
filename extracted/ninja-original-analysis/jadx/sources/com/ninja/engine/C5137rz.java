package com.ninja.engine;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.rz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5137rz {
    public static final String OooO0o = "ThumbStreamOpener";
    public static final C3954oOooO0oo OooO0oO = new C3954oOooO0oo();
    public final C3954oOooO0oo OooO00o;
    public final InterfaceC4992pz OooO0O0;
    public final InterfaceC2573o00oooOO OooO0OO;
    public final ContentResolver OooO0Oo;
    public final List<ImageHeaderParser> OooO0o0;

    public C5137rz(List<ImageHeaderParser> list, C3954oOooO0oo c3954oOooO0oo, InterfaceC4992pz interfaceC4992pz, InterfaceC2573o00oooOO interfaceC2573o00oooOO, ContentResolver contentResolver) {
        this.OooO00o = c3954oOooO0oo;
        this.OooO0O0 = interfaceC4992pz;
        this.OooO0OO = interfaceC2573o00oooOO;
        this.OooO0Oo = contentResolver;
        this.OooO0o0 = list;
    }

    public int OooO00o(Uri uri) {
        InputStream inputStreamOpenInputStream = null;
        try {
            inputStreamOpenInputStream = this.OooO0Oo.openInputStream(uri);
            return com.bumptech.glide.load.OooO00o.OooO0O0(this.OooO0o0, inputStreamOpenInputStream, this.OooO0OO);
        } catch (IOException | NullPointerException unused) {
            if (Log.isLoggable(OooO0o, 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Failed to open uri: ");
                sb.append(uri);
            }
            if (inputStreamOpenInputStream == null) {
                return -1;
            }
            try {
                return -1;
            } catch (IOException unused2) {
                return -1;
            }
        } finally {
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException unused3) {
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    @InterfaceC0711Ka
    public final String OooO0O0(@InterfaceC1485da Uri uri) throws Throwable {
        Cursor cursorOooO00o;
        Cursor cursor = null;
        try {
            cursorOooO00o = this.OooO0O0.OooO00o(uri);
            if (cursorOooO00o != null) {
                try {
                    try {
                        if (cursorOooO00o.moveToFirst()) {
                            String string = cursorOooO00o.getString(0);
                            cursorOooO00o.close();
                            return string;
                        }
                    } catch (SecurityException unused) {
                        if (Log.isLoggable(OooO0o, 3)) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("Failed to query for thumbnail for Uri: ");
                            sb.append(uri);
                        }
                        if (cursorOooO00o != null) {
                            cursorOooO00o.close();
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorOooO00o;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorOooO00o != null) {
                cursorOooO00o.close();
            }
            return null;
        } catch (SecurityException unused2) {
            cursorOooO00o = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final boolean OooO0OO(File file) {
        return this.OooO00o.OooO00o(file) && 0 < this.OooO00o.OooO0OO(file);
    }

    public InputStream OooO0Oo(Uri uri) throws Throwable {
        String strOooO0O0 = OooO0O0(uri);
        if (TextUtils.isEmpty(strOooO0O0)) {
            return null;
        }
        File fileOooO0O0 = this.OooO00o.OooO0O0(strOooO0O0);
        if (!OooO0OO(fileOooO0O0)) {
            return null;
        }
        Uri uriFromFile = Uri.fromFile(fileOooO0O0);
        try {
            return this.OooO0Oo.openInputStream(uriFromFile);
        } catch (NullPointerException e) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e));
        }
    }

    public C5137rz(List<ImageHeaderParser> list, InterfaceC4992pz interfaceC4992pz, InterfaceC2573o00oooOO interfaceC2573o00oooOO, ContentResolver contentResolver) {
        this(list, OooO0oO, interfaceC4992pz, interfaceC2573o00oooOO, contentResolver);
    }
}
