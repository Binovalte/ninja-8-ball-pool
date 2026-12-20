package com.ninja.engine;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class OO0<T> implements InterfaceC3414oO0oOo0<T> {
    public static final String OooOo0O = "LocalUriFetcher";
    public final Uri OooOOoo;
    public T OooOo0;
    public final ContentResolver OooOo00;

    public OO0(ContentResolver contentResolver, Uri uri) {
        this.OooOo00 = contentResolver;
        this.OooOOoo = uri;
    }

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0
    public void OooO0O0() {
        T t = this.OooOo0;
        if (t != null) {
            try {
                OooO0OO(t);
            } catch (IOException unused) {
            }
        }
    }

    public abstract void OooO0OO(T t) throws IOException;

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0
    @InterfaceC1485da
    public EnumC3413oO0oOo OooO0Oo() {
        return EnumC3413oO0oOo.LOCAL;
    }

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0
    public final void OooO0o(@InterfaceC1485da EnumC0594Gh enumC0594Gh, @InterfaceC1485da InterfaceC3414oO0oOo0.OooO00o<? super T> oooO00o) {
        try {
            T tOooO0o0 = OooO0o0(this.OooOOoo, this.OooOo00);
            this.OooOo0 = tOooO0o0;
            oooO00o.OooO0o0(tOooO0o0);
        } catch (FileNotFoundException e) {
            Log.isLoggable(OooOo0O, 3);
            oooO00o.OooO0OO(e);
        }
    }

    public abstract T OooO0o0(Uri uri, ContentResolver contentResolver) throws FileNotFoundException;

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0
    public void cancel() {
    }
}
