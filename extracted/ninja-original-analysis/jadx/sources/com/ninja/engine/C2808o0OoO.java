package com.ninja.engine;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.o0OoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2808o0OoO {

    /* JADX INFO: renamed from: com.ninja.engine.o0OoO$OooO00o */
    @InterfaceC1300am(33)
    public static class OooO00o {
        public static <T> T OooO00o(@InterfaceC1485da Bundle bundle, @InterfaceC0711Ka String str, @InterfaceC1485da Class<T> cls) {
            return (T) bundle.getParcelable(str, cls);
        }

        public static <T> T[] OooO0O0(@InterfaceC1485da Bundle bundle, @InterfaceC0711Ka String str, @InterfaceC1485da Class<T> cls) {
            return (T[]) bundle.getParcelableArray(str, cls);
        }

        public static <T> ArrayList<T> OooO0OO(@InterfaceC1485da Bundle bundle, @InterfaceC0711Ka String str, @InterfaceC1485da Class<? extends T> cls) {
            return bundle.getParcelableArrayList(str, cls);
        }

        public static <T extends Serializable> T OooO0Oo(@InterfaceC1485da Bundle bundle, @InterfaceC0711Ka String str, @InterfaceC1485da Class<T> cls) {
            return (T) bundle.getSerializable(str, cls);
        }

        public static <T> SparseArray<T> OooO0o0(@InterfaceC1485da Bundle bundle, @InterfaceC0711Ka String str, @InterfaceC1485da Class<? extends T> cls) {
            return bundle.getSparseParcelableArray(str, cls);
        }
    }

    @InterfaceC0698Jl(expression = "bundle.getBinder(key)")
    @InterfaceC0711Ka
    @Deprecated
    public static IBinder OooO00o(@InterfaceC1485da Bundle bundle, @InterfaceC0711Ka String str) {
        return bundle.getBinder(str);
    }

    @InterfaceC0711Ka
    public static <T> T OooO0O0(@InterfaceC1485da Bundle bundle, @InterfaceC0711Ka String str, @InterfaceC1485da Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return (T) OooO00o.OooO00o(bundle, str, cls);
        }
        T t = (T) bundle.getParcelable(str);
        if (cls.isInstance(t)) {
            return t;
        }
        return null;
    }

    @InterfaceC0711Ka
    @SuppressLint({"ArrayReturn", "NullableCollection"})
    public static Parcelable[] OooO0OO(@InterfaceC1485da Bundle bundle, @InterfaceC0711Ka String str, @InterfaceC1485da Class<? extends Parcelable> cls) {
        return Build.VERSION.SDK_INT >= 34 ? (Parcelable[]) OooO00o.OooO0O0(bundle, str, cls) : bundle.getParcelableArray(str);
    }

    @InterfaceC0711Ka
    @SuppressLint({"ConcreteCollection", "NullableCollection"})
    public static <T> ArrayList<T> OooO0Oo(@InterfaceC1485da Bundle bundle, @InterfaceC0711Ka String str, @InterfaceC1485da Class<? extends T> cls) {
        return Build.VERSION.SDK_INT >= 34 ? OooO00o.OooO0OO(bundle, str, cls) : bundle.getParcelableArrayList(str);
    }

    @InterfaceC0711Ka
    public static <T> SparseArray<T> OooO0o(@InterfaceC1485da Bundle bundle, @InterfaceC0711Ka String str, @InterfaceC1485da Class<? extends T> cls) {
        return Build.VERSION.SDK_INT >= 34 ? OooO00o.OooO0o0(bundle, str, cls) : bundle.getSparseParcelableArray(str);
    }

    @InterfaceC0711Ka
    public static <T extends Serializable> T OooO0o0(@InterfaceC1485da Bundle bundle, @InterfaceC0711Ka String str, @InterfaceC1485da Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return (T) OooO00o.OooO0Oo(bundle, str, cls);
        }
        T t = (T) bundle.getSerializable(str);
        if (cls.isInstance(t)) {
            return t;
        }
        return null;
    }

    @InterfaceC0698Jl(expression = "bundle.putBinder(key, binder)")
    @Deprecated
    public static void OooO0oO(@InterfaceC1485da Bundle bundle, @InterfaceC0711Ka String str, @InterfaceC0711Ka IBinder iBinder) {
        bundle.putBinder(str, iBinder);
    }
}
