package com.ninja.engine;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C5444x0 {
    public static final String OooO0O0 = "ManifestParser";
    public static final String OooO0OO = "GlideModule";
    public final Context OooO00o;

    public C5444x0(Context context) {
        this.OooO00o = context;
    }

    public static InterfaceC4323oo0o0OoO OooO0OO(String str) {
        try {
            Class<?> cls = Class.forName(str);
            Object objNewInstance = null;
            try {
                objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                OooO0Oo(cls, e);
            }
            if (objNewInstance instanceof InterfaceC4323oo0o0OoO) {
                return (InterfaceC4323oo0o0OoO) objNewInstance;
            }
            throw new RuntimeException("Expected instanceof GlideModule, but found: " + objNewInstance);
        } catch (ClassNotFoundException e2) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e2);
        }
    }

    public static void OooO0Oo(Class<?> cls, Exception exc) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, exc);
    }

    @InterfaceC0711Ka
    public final ApplicationInfo OooO00o() throws PackageManager.NameNotFoundException {
        return this.OooO00o.getPackageManager().getApplicationInfo(this.OooO00o.getPackageName(), 128);
    }

    public List<InterfaceC4323oo0o0OoO> OooO0O0() {
        Log.isLoggable(OooO0O0, 3);
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfoOooO00o = OooO00o();
            if (applicationInfoOooO00o != null && applicationInfoOooO00o.metaData != null) {
                if (Log.isLoggable(OooO0O0, 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Got app info metadata: ");
                    sb.append(applicationInfoOooO00o.metaData);
                }
                for (String str : applicationInfoOooO00o.metaData.keySet()) {
                    if (OooO0OO.equals(applicationInfoOooO00o.metaData.get(str))) {
                        arrayList.add(OooO0OO(str));
                        if (Log.isLoggable(OooO0O0, 3)) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Loaded Glide module: ");
                            sb2.append(str);
                        }
                    }
                }
                Log.isLoggable(OooO0O0, 3);
                return arrayList;
            }
            Log.isLoggable(OooO0O0, 3);
            return arrayList;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.isLoggable(OooO0O0, 6);
        }
    }
}
