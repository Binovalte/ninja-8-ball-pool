package com.app.framework.core.system;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import com.app.framework.utils.compat.BundleCompat;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class SystemCallProvider extends ContentProvider {
    public static final String TAG = "SystemCallProvider";

    private boolean initSystem() {
        try {
            BlackBoxSystem.getSystem().startup();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.content.ContentProvider
    @InterfaceC0711Ka
    public Bundle call(@InterfaceC1485da String str, @InterfaceC0711Ka String str2, @InterfaceC0711Ka Bundle bundle) {
        IBinder service;
        try {
            Objects.toString(bundle);
            if (!"VM".equals(str)) {
                return super.call(str, str2, bundle);
            }
            Bundle bundle2 = new Bundle();
            if (bundle != null && (service = ServiceManager.getService(bundle.getString("_B_|_server_name_"))) != null) {
                BundleCompat.putBinder(bundle2, "_B_|_server_", service);
            }
            return bundle2;
        } catch (Exception e) {
            Bundle bundle3 = new Bundle();
            bundle3.putString("error", e.getMessage());
            return bundle3;
        }
    }

    @Override // android.content.ContentProvider
    public int delete(@InterfaceC1485da Uri uri, @InterfaceC0711Ka String str, @InterfaceC0711Ka String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @InterfaceC0711Ka
    public String getType(@InterfaceC1485da Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @InterfaceC0711Ka
    public Uri insert(@InterfaceC1485da Uri uri, @InterfaceC0711Ka ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        try {
            return initSystem();
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.content.ContentProvider
    @InterfaceC0711Ka
    public Cursor query(@InterfaceC1485da Uri uri, @InterfaceC0711Ka String[] strArr, @InterfaceC0711Ka String str, @InterfaceC0711Ka String[] strArr2, @InterfaceC0711Ka String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@InterfaceC1485da Uri uri, @InterfaceC0711Ka ContentValues contentValues, @InterfaceC0711Ka String str, @InterfaceC0711Ka String[] strArr) {
        return 0;
    }
}
