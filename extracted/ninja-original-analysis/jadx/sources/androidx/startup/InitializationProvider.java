package androidx.startup;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.ninja.engine.C1372bv;
import com.ninja.engine.C2529o00oOOoO;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: loaded from: classes.dex */
public class InitializationProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public final int delete(@InterfaceC1485da Uri uri, @InterfaceC0711Ka String str, @InterfaceC0711Ka String[] strArr) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    @InterfaceC0711Ka
    public final String getType(@InterfaceC1485da Uri uri) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    @InterfaceC0711Ka
    public final Uri insert(@InterfaceC1485da Uri uri, @InterfaceC0711Ka ContentValues contentValues) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        Context context = getContext();
        if (context == null) {
            throw new C1372bv("Context cannot be null");
        }
        if (context.getApplicationContext() == null) {
            return true;
        }
        C2529o00oOOoO.OooO0o0(context).OooO00o();
        return true;
    }

    @Override // android.content.ContentProvider
    @InterfaceC0711Ka
    public final Cursor query(@InterfaceC1485da Uri uri, @InterfaceC0711Ka String[] strArr, @InterfaceC0711Ka String str, @InterfaceC0711Ka String[] strArr2, @InterfaceC0711Ka String str2) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final int update(@InterfaceC1485da Uri uri, @InterfaceC0711Ka ContentValues contentValues, @InterfaceC0711Ka String str, @InterfaceC0711Ka String[] strArr) {
        throw new IllegalStateException("Not allowed.");
    }
}
