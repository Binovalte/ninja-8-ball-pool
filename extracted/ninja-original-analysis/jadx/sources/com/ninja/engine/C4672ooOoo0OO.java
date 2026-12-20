package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.ooOoo0OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4672ooOoo0OO {

    @SuppressLint({"ActionValue"})
    public static final String OooO00o = "android.intent.action.CREATE_REMINDER";
    public static final String OooO0O0 = "android.intent.extra.HTML_TEXT";
    public static final String OooO0OO = "android.intent.extra.START_PLAYBACK";

    @SuppressLint({"ActionValue"})
    public static final String OooO0Oo = "android.intent.extra.TIME";
    public static final String OooO0o0 = "android.intent.category.LEANBACK_LAUNCHER";

    /* JADX INFO: renamed from: com.ninja.engine.ooOoo0OO$OooO00o */
    @InterfaceC1300am(33)
    public static class OooO00o {
        public static <T> T[] OooO00o(@InterfaceC1485da Intent intent, @InterfaceC0711Ka String str, @InterfaceC1485da Class<T> cls) {
            return (T[]) intent.getParcelableArrayExtra(str, cls);
        }

        public static <T> ArrayList<T> OooO0O0(@InterfaceC1485da Intent intent, @InterfaceC0711Ka String str, @InterfaceC1485da Class<? extends T> cls) {
            return intent.getParcelableArrayListExtra(str, cls);
        }

        public static <T> T OooO0OO(@InterfaceC1485da Intent intent, @InterfaceC0711Ka String str, @InterfaceC1485da Class<T> cls) {
            return (T) intent.getParcelableExtra(str, cls);
        }

        public static <T extends Serializable> T OooO0Oo(@InterfaceC1485da Intent intent, @InterfaceC0711Ka String str, @InterfaceC1485da Class<T> cls) {
            return (T) intent.getSerializableExtra(str, cls);
        }
    }

    @InterfaceC1485da
    public static Intent OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da String str) {
        if (!C1351bd.OooO00o(context.getPackageManager())) {
            throw new UnsupportedOperationException("Unused App Restriction features are not available on this device");
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.fromParts("package", str, null));
        }
        Intent data = new Intent(C1351bd.OooO0O0).setData(Uri.fromParts("package", str, null));
        return i >= 30 ? data : data.setPackage((String) C1827ih.OooOO0o(C1351bd.OooO0O0(context.getPackageManager())));
    }

    @InterfaceC0711Ka
    @SuppressLint({"ArrayReturn", "NullableCollection"})
    public static Parcelable[] OooO0O0(@InterfaceC1485da Intent intent, @InterfaceC0711Ka String str, @InterfaceC1485da Class<? extends Parcelable> cls) {
        return Build.VERSION.SDK_INT >= 34 ? (Parcelable[]) OooO00o.OooO00o(intent, str, cls) : intent.getParcelableArrayExtra(str);
    }

    @InterfaceC0711Ka
    @SuppressLint({"ConcreteCollection", "NullableCollection"})
    public static <T> ArrayList<T> OooO0OO(@InterfaceC1485da Intent intent, @InterfaceC0711Ka String str, @InterfaceC1485da Class<? extends T> cls) {
        return Build.VERSION.SDK_INT >= 34 ? OooO00o.OooO0O0(intent, str, cls) : intent.getParcelableArrayListExtra(str);
    }

    @InterfaceC0711Ka
    public static <T> T OooO0Oo(@InterfaceC1485da Intent intent, @InterfaceC0711Ka String str, @InterfaceC1485da Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return (T) OooO00o.OooO0OO(intent, str, cls);
        }
        T t = (T) intent.getParcelableExtra(str);
        if (cls.isInstance(t)) {
            return t;
        }
        return null;
    }

    @InterfaceC1485da
    public static Intent OooO0o(@InterfaceC1485da String str, @InterfaceC1485da String str2) {
        return Intent.makeMainSelectorActivity(str, str2);
    }

    @InterfaceC0711Ka
    public static <T extends Serializable> T OooO0o0(@InterfaceC1485da Intent intent, @InterfaceC0711Ka String str, @InterfaceC1485da Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return (T) OooO00o.OooO0Oo(intent, str, cls);
        }
        T t = (T) intent.getSerializableExtra(str);
        if (cls.isInstance(t)) {
            return t;
        }
        return null;
    }
}
