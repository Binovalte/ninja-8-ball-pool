package com.app.framework.proxy;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.app.framework.BlackBoxCore;
import com.app.framework.entity.AppConfig;
import com.app.framework.utils.compat.BundleCompat;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: loaded from: classes.dex */
public class ProxyContentProvider extends ContentProvider {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    public static class P0 extends ProxyContentProvider {
    }

    public static class P1 extends ProxyContentProvider {
    }

    public static class P10 extends ProxyContentProvider {
    }

    public static class P11 extends ProxyContentProvider {
    }

    public static class P12 extends ProxyContentProvider {
    }

    public static class P13 extends ProxyContentProvider {
    }

    public static class P14 extends ProxyContentProvider {
    }

    public static class P15 extends ProxyContentProvider {
    }

    public static class P16 extends ProxyContentProvider {
    }

    public static class P17 extends ProxyContentProvider {
    }

    public static class P18 extends ProxyContentProvider {
    }

    public static class P19 extends ProxyContentProvider {
    }

    public static class P2 extends ProxyContentProvider {
    }

    public static class P20 extends ProxyContentProvider {
    }

    public static class P21 extends ProxyContentProvider {
    }

    public static class P22 extends ProxyContentProvider {
    }

    public static class P23 extends ProxyContentProvider {
    }

    public static class P24 extends ProxyContentProvider {
    }

    public static class P25 extends ProxyContentProvider {
    }

    public static class P26 extends ProxyContentProvider {
    }

    public static class P27 extends ProxyContentProvider {
    }

    public static class P28 extends ProxyContentProvider {
    }

    public static class P29 extends ProxyContentProvider {
    }

    public static class P3 extends ProxyContentProvider {
    }

    public static class P30 extends ProxyContentProvider {
    }

    public static class P31 extends ProxyContentProvider {
    }

    public static class P32 extends ProxyContentProvider {
    }

    public static class P33 extends ProxyContentProvider {
    }

    public static class P34 extends ProxyContentProvider {
    }

    public static class P35 extends ProxyContentProvider {
    }

    public static class P36 extends ProxyContentProvider {
    }

    public static class P37 extends ProxyContentProvider {
    }

    public static class P38 extends ProxyContentProvider {
    }

    public static class P39 extends ProxyContentProvider {
    }

    public static class P4 extends ProxyContentProvider {
    }

    public static class P40 extends ProxyContentProvider {
    }

    public static class P41 extends ProxyContentProvider {
    }

    public static class P42 extends ProxyContentProvider {
    }

    public static class P43 extends ProxyContentProvider {
    }

    public static class P44 extends ProxyContentProvider {
    }

    public static class P45 extends ProxyContentProvider {
    }

    public static class P46 extends ProxyContentProvider {
    }

    public static class P47 extends ProxyContentProvider {
    }

    public static class P48 extends ProxyContentProvider {
    }

    public static class P49 extends ProxyContentProvider {
    }

    public static class P5 extends ProxyContentProvider {
    }

    public static class P6 extends ProxyContentProvider {
    }

    public static class P7 extends ProxyContentProvider {
    }

    public static class P8 extends ProxyContentProvider {
    }

    public static class P9 extends ProxyContentProvider {
    }

    @Override // android.content.ContentProvider
    @InterfaceC0711Ka
    public Bundle call(@InterfaceC1485da String str, @InterfaceC0711Ka String str2, @InterfaceC0711Ka Bundle bundle) {
        if (!str.equals("_Black_|_init_process_")) {
            return super.call(str, str2, bundle);
        }
        bundle.setClassLoader(AppConfig.class.getClassLoader());
        BlackBoxCore.currentActivityThread().initProcess((AppConfig) bundle.getParcelable(AppConfig.KEY));
        Bundle bundle2 = new Bundle();
        BundleCompat.putBinder(bundle2, "_Black_|_client_", BlackBoxCore.currentActivityThread());
        return bundle2;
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
        return false;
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
