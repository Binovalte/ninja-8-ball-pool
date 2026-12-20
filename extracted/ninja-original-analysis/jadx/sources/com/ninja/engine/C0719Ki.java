package com.ninja.engine;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.ninja.engine.Ki, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(29)
public final class C0719Ki<DataT> implements G6<Uri, DataT> {
    public final Context OooO00o;
    public final G6<File, DataT> OooO0O0;
    public final G6<Uri, DataT> OooO0OO;
    public final Class<DataT> OooO0Oo;

    /* JADX INFO: renamed from: com.ninja.engine.Ki$OooO0O0 */
    @InterfaceC1300am(29)
    public static final class OooO0O0 extends OooO00o<ParcelFileDescriptor> {
        public OooO0O0(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ki$OooO0OO */
    @InterfaceC1300am(29)
    public static final class OooO0OO extends OooO00o<InputStream> {
        public OooO0OO(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ki$OooO0Oo, reason: case insensitive filesystem */
    public static final class C0720OooO0Oo<DataT> implements InterfaceC3414oO0oOo0<DataT> {
        public static final String[] OooOoo = {"_data"};
        public final Context OooOOoo;
        public final int OooOo;
        public final G6<Uri, DataT> OooOo0;
        public final G6<File, DataT> OooOo00;
        public final Uri OooOo0O;
        public final int OooOo0o;
        public final Class<DataT> OooOoO;
        public final C0466Bc OooOoO0;
        public volatile boolean OooOoOO;

        @InterfaceC0711Ka
        public volatile InterfaceC3414oO0oOo0<DataT> OooOoo0;

        public C0720OooO0Oo(Context context, G6<File, DataT> g6, G6<Uri, DataT> g7, Uri uri, int i, int i2, C0466Bc c0466Bc, Class<DataT> cls) {
            this.OooOOoo = context.getApplicationContext();
            this.OooOo00 = g6;
            this.OooOo0 = g7;
            this.OooOo0O = uri;
            this.OooOo0o = i;
            this.OooOo = i2;
            this.OooOoO0 = c0466Bc;
            this.OooOoO = cls;
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        @InterfaceC1485da
        public Class<DataT> OooO00o() {
            return this.OooOoO;
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void OooO0O0() {
            InterfaceC3414oO0oOo0<DataT> interfaceC3414oO0oOo0 = this.OooOoo0;
            if (interfaceC3414oO0oOo0 != null) {
                interfaceC3414oO0oOo0.OooO0O0();
            }
        }

        @InterfaceC0711Ka
        public final G6.OooO00o<DataT> OooO0OO() throws FileNotFoundException {
            if (Environment.isExternalStorageLegacy()) {
                return this.OooOo00.OooO0O0(OooO0oo(this.OooOo0O), this.OooOo0o, this.OooOo, this.OooOoO0);
            }
            if (Q5.OooO00o(this.OooOo0O)) {
                return this.OooOo0.OooO0O0(this.OooOo0O, this.OooOo0o, this.OooOo, this.OooOoO0);
            }
            return this.OooOo0.OooO0O0(OooO0oO() ? MediaStore.setRequireOriginal(this.OooOo0O) : this.OooOo0O, this.OooOo0o, this.OooOo, this.OooOoO0);
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        @InterfaceC1485da
        public EnumC3413oO0oOo OooO0Oo() {
            return EnumC3413oO0oOo.LOCAL;
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void OooO0o(@InterfaceC1485da EnumC0594Gh enumC0594Gh, @InterfaceC1485da InterfaceC3414oO0oOo0.OooO00o<? super DataT> oooO00o) {
            try {
                InterfaceC3414oO0oOo0<DataT> interfaceC3414oO0oOo0OooO0o0 = OooO0o0();
                if (interfaceC3414oO0oOo0OooO0o0 == null) {
                    oooO00o.OooO0OO(new IllegalArgumentException("Failed to build fetcher for: " + this.OooOo0O));
                    return;
                }
                this.OooOoo0 = interfaceC3414oO0oOo0OooO0o0;
                if (this.OooOoOO) {
                    cancel();
                } else {
                    interfaceC3414oO0oOo0OooO0o0.OooO0o(enumC0594Gh, oooO00o);
                }
            } catch (FileNotFoundException e) {
                oooO00o.OooO0OO(e);
            }
        }

        @InterfaceC0711Ka
        public final InterfaceC3414oO0oOo0<DataT> OooO0o0() throws FileNotFoundException {
            G6.OooO00o<DataT> oooO00oOooO0OO = OooO0OO();
            if (oooO00oOooO0OO != null) {
                return oooO00oOooO0OO.OooO0OO;
            }
            return null;
        }

        public final boolean OooO0oO() {
            return this.OooOOoo.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        @InterfaceC1485da
        public final File OooO0oo(Uri uri) throws FileNotFoundException {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.OooOOoo.getContentResolver().query(uri, OooOoo, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    cursorQuery.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void cancel() {
            this.OooOoOO = true;
            InterfaceC3414oO0oOo0<DataT> interfaceC3414oO0oOo0 = this.OooOoo0;
            if (interfaceC3414oO0oOo0 != null) {
                interfaceC3414oO0oOo0.cancel();
            }
        }
    }

    public C0719Ki(Context context, G6<File, DataT> g6, G6<Uri, DataT> g7, Class<DataT> cls) {
        this.OooO00o = context.getApplicationContext();
        this.OooO0O0 = g6;
        this.OooO0OO = g7;
        this.OooO0Oo = cls;
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public G6.OooO00o<DataT> OooO0O0(@InterfaceC1485da Uri uri, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        return new G6.OooO00o<>(new C4015ob(uri), new C0720OooO0Oo(this.OooO00o, this.OooO0O0, this.OooO0OO, uri, i, i2, c0466Bc, this.OooO0Oo));
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO00o(@InterfaceC1485da Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && Q5.OooO0OO(uri);
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ki$OooO00o */
    public static abstract class OooO00o<DataT> implements H6<Uri, DataT> {
        public final Context OooO00o;
        public final Class<DataT> OooO0O0;

        public OooO00o(Context context, Class<DataT> cls) {
            this.OooO00o = context;
            this.OooO0O0 = cls;
        }

        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public final G6<Uri, DataT> OooO0o0(@InterfaceC1485da B7 b7) {
            return new C0719Ki(this.OooO00o, b7.OooO0Oo(File.class, this.OooO0O0), b7.OooO0Oo(Uri.class, this.OooO0O0), this.OooO0O0);
        }

        @Override // com.ninja.engine.H6
        public final void OooO0Oo() {
        }
    }
}
